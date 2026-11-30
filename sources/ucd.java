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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ucd implements hd9, vda, r9, OnSuccessListener, fed, OnCompleteListener {
    public final /* synthetic */ byte a;
    public Object b;

    public ucd(int i, byte[] bArr) {
        this.a = (byte) 6;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        this.b = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static int a(CharSequence charSequence) {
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

    public static int o(int i, String str) {
        int v = v(i);
        int a = a(str);
        return w(a) + a + v;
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
                                    byteBuffer.put((byte) ((codePoint >>> 18) | lq7.O3));
                                    byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                    byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put((byte) ((codePoint & 63) | 128));
                                    i2 = i3;
                                    i2++;
                                } else {
                                    i2 = i3;
                                }
                            }
                            p4d.d(39, i2 - 1, "Unpaired surrogate at index ");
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
                                    array[i] = (byte) ((codePoint2 >>> 18) | lq7.O3);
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

    @Override // hd9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 0:
                xcd xcdVar = (xcd) this.b;
                wcd wcdVar = new wcd((TaskCompletionSource) obj2);
                sdd sddVar = (sdd) ((ycd) obj).k();
                String str = xcdVar.l;
                Parcel e = sddVar.e();
                int i = ddd.a;
                e.writeStrongBinder(wcdVar);
                e.writeString(str);
                sddVar.f(e, 2);
                return;
            case 1:
                sv5 sv5Var = (sv5) this.b;
                cfd cfdVar = (cfd) obj;
                cfdVar.getClass();
                ted tedVar = new ted((TaskCompletionSource) obj2, b);
                try {
                    bmf bmfVar = (bmf) cfdVar.k();
                    Bundle B = cfdVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = gqd.a;
                    obtain.writeInt(1);
                    sv5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(tedVar);
                    try {
                        bmfVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    n4f.a(Status.h, Boolean.FALSE, tedVar.c);
                    return;
                }
            case 2:
                qqf qqfVar = (qqf) obj;
                fgd fgdVar = (fgd) qqfVar.k();
                znd zndVar = ((god) this.b).l;
                Parcel R = fgdVar.R();
                ppd.d(R, zndVar);
                fgdVar.W(R, 18);
                fgd fgdVar2 = (fgd) qqfVar.k();
                fgdVar2.W(fgdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            default:
                j1f j1fVar = new j1f((TaskCompletionSource) obj2, b);
                vgd vgdVar = (vgd) ((kef) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R2 = vgdVar.R();
                ppd.d(R2, j1fVar);
                R2.writeStringArray(strArr);
                vgdVar.W(R2, 6);
                return;
        }
    }

    @Override // fed
    public final void b(Bitmap bitmap) {
        rg6 rg6Var = ppf.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int d = (int) uv6.d(f, 9.0f, 16.0f, 0.5f);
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
        ((ppf) this.b).e(0, bitmap2);
    }

    @Override // vda
    public final void c(oca ocaVar, int i) {
        rg6 rg6Var = end.i;
        rg6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        end endVar = (end) this.b;
        byte b = endVar.e;
        if (b != 0) {
            if (endVar.h != null) {
                rg6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), endVar.h);
                Iterator it = new HashSet(endVar.b).iterator();
                while (it.hasNext()) {
                    fwe fweVar = (fwe) it.next();
                    byte b2 = endVar.e;
                    switch (fweVar.a) {
                        case 0:
                            l1f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            l1f l1fVar = (l1f) fweVar.b;
                            l1fVar.c();
                            cdf b3 = l1fVar.c.b(l1fVar.g);
                            rcf m = scf.m(b3.d());
                            m.c();
                            scf.v((scf) m.b, b2);
                            b3.e((scf) m.a());
                            l1fVar.a.a((edf) b3.a(), lq7.G3);
                            l1fVar.i = false;
                            l1fVar.g = null;
                            break;
                    }
                }
            } else {
                rg6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            rg6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (endVar.e == 2) {
            return;
        }
        endVar.c();
    }

    @Override // vda
    public final /* bridge */ /* synthetic */ void d(oca ocaVar) {
    }

    @Override // vda
    public final /* bridge */ /* synthetic */ void e(oca ocaVar, int i) {
    }

    public final void f(int i, String str) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        r(i, 2);
        try {
            int w = w(str.length());
            if (w != w(str.length() * 3)) {
                n(a(str));
                s(str, byteBuffer);
                return;
            }
            int position = byteBuffer.position();
            if (byteBuffer.remaining() < w) {
                throw new gl2(position + w, byteBuffer.limit());
            }
            byteBuffer.position(position + w);
            s(str, byteBuffer);
            int position2 = byteBuffer.position();
            byteBuffer.position(position);
            n((position2 - position) - w);
            byteBuffer.position(position2);
        } catch (BufferOverflowException e) {
            gl2 gl2Var = new gl2(byteBuffer.position(), byteBuffer.limit());
            gl2Var.initCause(e);
            throw gl2Var;
        }
    }

    public final void g(int i, byte[] bArr) {
        r(i, 2);
        n(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() < length) {
            throw new gl2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(bArr, 0, length);
    }

    @Override // vda
    public final /* bridge */ /* synthetic */ void h(oca ocaVar) {
    }

    public final void i(int i) {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (!byteBuffer.hasRemaining()) {
            throw new gl2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(b);
    }

    @Override // vda
    public final /* bridge */ /* synthetic */ void j(oca ocaVar, boolean z) {
    }

    @Override // r9
    public final void k(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = dqd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.N;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            dqd.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // vda
    public final /* bridge */ /* synthetic */ void l(oca ocaVar, int i) {
    }

    @Override // vda
    public final /* bridge */ /* synthetic */ void m(oca ocaVar, int i) {
    }

    public final void n(int i) {
        while ((i & (-128)) != 0) {
            i((i & lq7.K1) | 128);
            i >>>= 7;
        }
        i(i);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        od1.h((od1) ((zed) this.b).c, "launchApplication", task);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        oef oefVar;
        qaf b;
        kd1 kd1Var = (kd1) this.b;
        Bundle bundle = (Bundle) obj;
        if (mfe.j) {
            Context context = kd1Var.a;
            sb4 sb4Var = kd1Var.f;
            mfe mfeVar = new mfe(context, sb4Var, kd1Var.c, kd1Var.j, kd1Var.g);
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
            String p = se4.p(packageName, ".client_cast_analytics_data");
            mfeVar.h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0 ? (byte) 1 : (byte) 2;
            f9c.b(context);
            mfeVar.g = f9c.a().c(r51.e).a("CAST_SENDER_SDK", new z34("proto"), uef.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                mfeVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(p, 0);
            if (i != 0) {
                tnb b2 = unb.b();
                b2.a = new ucd(sb4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b2.c = new l94[]{rnd.c};
                b2.b = false;
                b2.d = (char) 8426;
                sb4Var.e(0, b2.a()).addOnSuccessListener(new npf(mfeVar, packageName, i, sharedPreferences));
            }
            if (z) {
                r0f.h(sharedPreferences);
                rg6 rg6Var = oef.i;
                synchronized (oef.class) {
                    oefVar = oef.k;
                    if (oefVar == null) {
                        oefVar = new oef(sharedPreferences, mfeVar, packageName);
                        oef.k = oefVar;
                    }
                }
                String str = oefVar.c;
                SharedPreferences sharedPreferences2 = oefVar.b;
                HashSet hashSet = oefVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = oefVar.g;
                hashSet2.clear();
                oefVar.h = 0L;
                String str2 = oef.j;
                if (str2.equals(string) && str.equals(string2)) {
                    oefVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                qaf b3 = oef.b(str3.substring(41));
                                if (b3 != null) {
                                    hashSet2.add(b3);
                                    hashSet.add(b3);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b = oef.b(str3.substring(41))) != null) {
                                hashSet.add(b);
                            }
                        }
                    }
                    oefVar.c(hashSet3);
                    oefVar.e.post(oefVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    oefVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                oef.a(qaf.h);
            }
        }
    }

    @Override // vda
    public final /* bridge */ /* synthetic */ void p(oca ocaVar, String str) {
    }

    @Override // vda
    public final void q(oca ocaVar, String str) {
        qv6 qv6Var;
        rg6 rg6Var = end.i;
        end endVar = (end) this.b;
        byte b = 1;
        rg6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(endVar.e));
        if (endVar.a.E && endVar.e == 2) {
            if (endVar.h == null) {
                rg6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                kd9 a = endVar.a();
                if (a == null) {
                    rg6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    rg6Var.b("resume SessionState to current session", new Object[0]);
                    aea aeaVar = endVar.h;
                    if (aeaVar != null && (qv6Var = aeaVar.a) != null) {
                        kd9.k.b("resume SessionState", new Object[0]);
                        r0f.e("Must be called from the main thread.");
                        if (a.w()) {
                            kd9.x(new wid(a, qv6Var, b));
                        } else {
                            kd9.t();
                        }
                    }
                }
            }
        }
        endVar.c();
    }

    public final void r(int i, int i2) {
        n((i << 3) | i2);
    }

    public final void t(long j) {
        while (((-128) & j) != 0) {
            i((((int) j) & lq7.K1) | 128);
            j >>>= 7;
        }
        i((int) j);
    }

    public /* synthetic */ ucd(sb4 sb4Var, String[] strArr) {
        this.a = (byte) 5;
        this.b = strArr;
    }

    public /* synthetic */ ucd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
