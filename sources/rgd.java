// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class rgd implements rg9, hha, t9, OnSuccessListener, cid, OnCompleteListener {
    public final /* synthetic */ byte a;
    public Object b;

    public rgd(int i, byte[] bArr) {
        this.a = (byte) 6;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        this.b = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static int c(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && charSequence.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i2);
            if (charAt < 2048) {
                i3 += (127 - charAt) >>> 31;
                i2++;
            } else {
                int length2 = charSequence.length();
                while (i2 < length2) {
                    char charAt2 = charSequence.charAt(i2);
                    if (charAt2 < 2048) {
                        i += (127 - charAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i2) < 65536) {
                                StringBuilder sb = new StringBuilder(39);
                                sb.append("Unpaired surrogate at index ");
                                sb.append(i2);
                                throw new IllegalArgumentException(sb.toString());
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("UTF-8 length does not fit in int: ");
        sb2.append(i3 + 4294967296L);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static int q(int i, String str) {
        int v = v(i);
        int c = c(str);
        return w(c) + c + v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15 */
    public static void s(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i;
        char charAt;
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        char c = 57343;
        int i2 = 0;
        if (!byteBuffer.hasArray()) {
            int length = charSequence.length();
            while (i2 < length) {
                char charAt2 = charSequence.charAt(i2);
                char c2 = charAt2;
                if (charAt2 >= 128) {
                    if (charAt2 < 2048) {
                        byteBuffer.put((byte) ((charAt2 >>> 6) | 960));
                    } else {
                        if (charAt2 >= 55296 && 57343 >= charAt2) {
                            int i3 = i2 + 1;
                            if (i3 != charSequence.length()) {
                                char charAt3 = charSequence.charAt(i3);
                                if (Character.isSurrogatePair(charAt2, charAt3)) {
                                    int codePoint = Character.toCodePoint(charAt2, charAt3);
                                    byteBuffer.put((byte) ((codePoint >>> 18) | yt7.O3));
                                    byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                    byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put((byte) ((codePoint & 63) | 128));
                                    i2 = i3;
                                    i2++;
                                } else {
                                    i2 = i3;
                                }
                            }
                            i8d.d(39, i2 - 1, "Unpaired surrogate at index ");
                            return;
                        }
                        byteBuffer.put((byte) ((charAt2 >>> '\f') | 480));
                        byteBuffer.put((byte) (((charAt2 >>> 6) & 63) | 128));
                    }
                    c2 = (charAt2 & '?') | 128;
                }
                byteBuffer.put((byte) c2);
                i2++;
            }
            return;
        }
        try {
            byte[] array = byteBuffer.array();
            int arrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            int remaining = byteBuffer.remaining();
            int length2 = charSequence.length();
            int i4 = remaining + arrayOffset;
            while (i2 < length2) {
                int i5 = i2 + arrayOffset;
                if (i5 >= i4 || (charAt = charSequence.charAt(i2)) >= 128) {
                    break;
                }
                array[i5] = (byte) charAt;
                i2++;
            }
            if (i2 == length2) {
                i = arrayOffset + length2;
            } else {
                i = arrayOffset + i2;
                while (i2 < length2) {
                    char charAt4 = charSequence.charAt(i2);
                    if (charAt4 < 128 && i < i4) {
                        array[i] = (byte) charAt4;
                        i++;
                    } else if (charAt4 < 2048 && i <= i4 - 2) {
                        int i6 = i + 1;
                        array[i] = (byte) ((charAt4 >>> 6) | 960);
                        i += 2;
                        array[i6] = (byte) ((charAt4 & '?') | 128);
                    } else {
                        if ((charAt4 >= 55296 && c >= charAt4) || i > i4 - 3) {
                            if (i > i4 - 4) {
                                StringBuilder sb = new StringBuilder(37);
                                sb.append("Failed writing ");
                                sb.append(charAt4);
                                sb.append(" at index ");
                                sb.append(i);
                                throw new ArrayIndexOutOfBoundsException(sb.toString());
                            }
                            int i7 = i2 + 1;
                            if (i7 != charSequence.length()) {
                                char charAt5 = charSequence.charAt(i7);
                                if (Character.isSurrogatePair(charAt4, charAt5)) {
                                    int codePoint2 = Character.toCodePoint(charAt4, charAt5);
                                    array[i] = (byte) ((codePoint2 >>> 18) | yt7.O3);
                                    array[i + 1] = (byte) (((codePoint2 >>> 12) & 63) | 128);
                                    int i8 = i + 3;
                                    array[i + 2] = (byte) (((codePoint2 >>> 6) & 63) | 128);
                                    i += 4;
                                    array[i8] = (byte) ((codePoint2 & 63) | 128);
                                    i2 = i7;
                                } else {
                                    i2 = i7;
                                }
                            }
                            StringBuilder sb2 = new StringBuilder(39);
                            sb2.append("Unpaired surrogate at index ");
                            sb2.append(i2 - 1);
                            throw new IllegalArgumentException(sb2.toString());
                        }
                        array[i] = (byte) ((charAt4 >>> '\f') | 480);
                        int i9 = i + 2;
                        array[i + 1] = (byte) (((charAt4 >>> 6) & 63) | 128);
                        i += 3;
                        array[i9] = (byte) ((charAt4 & '?') | 128);
                    }
                    i2++;
                    c = 57343;
                }
            }
            byteBuffer.position(i - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e);
            throw bufferOverflowException;
        }
    }

    public static int u(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int v(int i) {
        return w(i << 3);
    }

    public static int w(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    @Override // hha
    public final void a(aga agaVar, int i) {
        zi6 zi6Var = drd.i;
        zi6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        drd drdVar = (drd) this.b;
        byte b = drdVar.e;
        if (b != 0) {
            if (drdVar.h != null) {
                zi6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), drdVar.h);
                Iterator it = new HashSet(drdVar.b).iterator();
                while (it.hasNext()) {
                    a0f a0fVar = (a0f) it.next();
                    byte b2 = drdVar.e;
                    switch (a0fVar.a) {
                        case 0:
                            g5f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            g5f g5fVar = (g5f) a0fVar.b;
                            g5fVar.c();
                            ahf b3 = g5fVar.c.b(g5fVar.g);
                            ogf m = pgf.m(b3.d());
                            m.c();
                            pgf.v((pgf) m.b, b2);
                            b3.e((pgf) m.a());
                            g5fVar.a.a((chf) b3.a(), 231);
                            g5fVar.i = false;
                            g5fVar.g = null;
                            break;
                    }
                }
            } else {
                zi6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            zi6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (drdVar.e == 2) {
            return;
        }
        drdVar.c();
    }

    @Override // rg9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 0:
                ugd ugdVar = (ugd) this.b;
                tgd tgdVar = new tgd((TaskCompletionSource) obj2);
                phd phdVar = (phd) ((vgd) obj).k();
                String str = ugdVar.l;
                Parcel e = phdVar.e();
                int i = ahd.a;
                e.writeStrongBinder(tgdVar);
                e.writeString(str);
                phdVar.f(e, 2);
                return;
            case 1:
                zx5 zx5Var = (zx5) this.b;
                zid zidVar = (zid) obj;
                zidVar.getClass();
                qid qidVar = new qid((TaskCompletionSource) obj2, b);
                try {
                    ypf ypfVar = (ypf) zidVar.k();
                    Bundle B = zidVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = eud.a;
                    obtain.writeInt(1);
                    zx5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(qidVar);
                    try {
                        ypfVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    n8f.a(Status.h, Boolean.FALSE, qidVar.c);
                    return;
                }
            case 2:
                ouf oufVar = (ouf) obj;
                ckd ckdVar = (ckd) oufVar.k();
                yrd yrdVar = ((fsd) this.b).l;
                Parcel R = ckdVar.R();
                ntd.d(R, yrdVar);
                ckdVar.W(R, 18);
                ckd ckdVar2 = (ckd) oufVar.k();
                ckdVar2.W(ckdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            default:
                e5f e5fVar = new e5f((TaskCompletionSource) obj2, b);
                skd skdVar = (skd) ((hif) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R2 = skdVar.R();
                ntd.d(R2, e5fVar);
                R2.writeStringArray(strArr);
                skdVar.W(R2, 6);
                return;
        }
    }

    @Override // hha
    public final /* bridge */ /* synthetic */ void b(aga agaVar) {
    }

    @Override // hha
    public final /* bridge */ /* synthetic */ void d(aga agaVar, int i) {
    }

    @Override // hha
    public final /* bridge */ /* synthetic */ void e(aga agaVar) {
    }

    @Override // hha
    public final /* bridge */ /* synthetic */ void f(aga agaVar, boolean z) {
    }

    @Override // hha
    public final /* bridge */ /* synthetic */ void g(aga agaVar, int i) {
    }

    @Override // cid
    public final void h(Bitmap bitmap) {
        zi6 zi6Var = mtf.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int d = (int) ez6.d(f, 9.0f, 16.0f, 0.5f);
            float f2 = (d - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, d, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((mtf) this.b).e(0, bitmap2);
    }

    public final void i(int i, String str) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        r(i, 2);
        try {
            int w = w(str.length());
            if (w != w(str.length() * 3)) {
                p(c(str));
                s(str, byteBuffer);
                return;
            }
            int position = byteBuffer.position();
            if (byteBuffer.remaining() < w) {
                throw new rm2(position + w, byteBuffer.limit());
            }
            byteBuffer.position(position + w);
            s(str, byteBuffer);
            int position2 = byteBuffer.position();
            byteBuffer.position(position);
            p((position2 - position) - w);
            byteBuffer.position(position2);
        } catch (BufferOverflowException e) {
            rm2 rm2Var = new rm2(byteBuffer.position(), byteBuffer.limit());
            rm2Var.initCause(e);
            throw rm2Var;
        }
    }

    @Override // t9
    public final void j(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        s9 s9Var = (s9) obj;
        Intent intent = s9Var.b;
        int i = bud.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.N;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = s9Var.a;
        if (i2 != -1 || i != 0) {
            bud.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // hha
    public final /* bridge */ /* synthetic */ void k(aga agaVar, int i) {
    }

    @Override // hha
    public final /* bridge */ /* synthetic */ void l(aga agaVar, String str) {
    }

    @Override // hha
    public final void m(aga agaVar, String str) {
        yx6 yx6Var;
        zi6 zi6Var = drd.i;
        drd drdVar = (drd) this.b;
        byte b = 1;
        zi6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(drdVar.e));
        if (drdVar.a.E && drdVar.e == 2) {
            if (drdVar.h == null) {
                zi6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                vg9 a = drdVar.a();
                if (a == null) {
                    zi6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    zi6Var.b("resume SessionState to current session", new Object[0]);
                    mha mhaVar = drdVar.h;
                    if (mhaVar != null && (yx6Var = mhaVar.a) != null) {
                        vg9.k.b("resume SessionState", new Object[0]);
                        r4f.e("Must be called from the main thread.");
                        if (a.w()) {
                            vg9.x(new umd(a, yx6Var, b));
                        } else {
                            vg9.t();
                        }
                    }
                }
            }
        }
        drdVar.c();
    }

    public final void n(int i, byte[] bArr) {
        r(i, 2);
        p(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() < length) {
            throw new rm2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(bArr, 0, length);
    }

    public final void o(int i) {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (!byteBuffer.hasRemaining()) {
            throw new rm2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(b);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        se1.h((se1) ((wid) this.b).c, "launchApplication", task);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        lif lifVar;
        nef b;
        oe1 oe1Var = (oe1) this.b;
        Bundle bundle = (Bundle) obj;
        if (jje.j) {
            Context context = oe1Var.a;
            wd4 wd4Var = oe1Var.f;
            jje jjeVar = new jje(context, wd4Var, oe1Var.c, oe1Var.j, oe1Var.g);
            int i = bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE") ? bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0) : (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) ? 1 : 0;
            boolean z = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
            if (i == 0) {
                if (!z) {
                    return;
                }
                i = 0;
                z = true;
            }
            String packageName = context.getPackageName();
            Locale locale = Locale.ROOT;
            String o = xg4.o(packageName, ".client_cast_analytics_data");
            jjeVar.h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0 ? (byte) 1 : (byte) 2;
            adc.b(context);
            jjeVar.g = adc.a().c(u61.e).a("CAST_SENDER_SDK", new v54("proto"), rif.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                jjeVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(o, 0);
            if (i != 0) {
                nrb b2 = orb.b();
                b2.a = new rgd(wd4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b2.c = new eb4[]{qrd.c};
                b2.b = false;
                b2.d = (char) 8426;
                wd4Var.e(0, b2.a()).addOnSuccessListener(new ktf(jjeVar, packageName, i, sharedPreferences));
            }
            if (z) {
                r4f.h(sharedPreferences);
                zi6 zi6Var = lif.i;
                synchronized (lif.class) {
                    lifVar = lif.k;
                    if (lifVar == null) {
                        lifVar = new lif(sharedPreferences, jjeVar, packageName);
                        lif.k = lifVar;
                    }
                }
                String str = lifVar.c;
                SharedPreferences sharedPreferences2 = lifVar.b;
                HashSet hashSet = lifVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = lifVar.g;
                hashSet2.clear();
                lifVar.h = 0L;
                String str2 = lif.j;
                if (str2.equals(string) && str.equals(string2)) {
                    lifVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                nef b3 = lif.b(str3.substring(41));
                                if (b3 != null) {
                                    hashSet2.add(b3);
                                    hashSet.add(b3);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b = lif.b(str3.substring(41))) != null) {
                                hashSet.add(b);
                            }
                        }
                    }
                    lifVar.c(hashSet3);
                    lifVar.e.post(lifVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    lifVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                lif.a(nef.h);
            }
        }
    }

    public final void p(int i) {
        while ((i & (-128)) != 0) {
            o((i & yt7.K1) | 128);
            i >>>= 7;
        }
        o(i);
    }

    public final void r(int i, int i2) {
        p((i << 3) | i2);
    }

    public final void t(long j) {
        while (((-128) & j) != 0) {
            o((((int) j) & yt7.K1) | 128);
            j >>>= 7;
        }
        o((int) j);
    }

    public /* synthetic */ rgd(wd4 wd4Var, String[] strArr) {
        this.a = (byte) 5;
        this.b = strArr;
    }

    public /* synthetic */ rgd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
