// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.util.Log;
import android.webkit.WebView;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.InvocationHandler;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tld implements WebMessageListenerBoundaryInterface, ir9, ysa, u9, OnSuccessListener, wxd, OnCompleteListener {
    public final /* synthetic */ byte a;
    public Object b;

    public tld(int i, byte[] bArr) {
        this.a = (byte) 9;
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

    public static int n(int i, String str) {
        int t = t(i);
        int c = c(str);
        return u(c) + c + t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15 */
    public static void p(CharSequence charSequence, ByteBuffer byteBuffer) {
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
                                    byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                                    byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                    byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put((byte) ((codePoint & 63) | 128));
                                    i2 = i3;
                                    i2++;
                                } else {
                                    i2 = i3;
                                }
                            }
                            uod.d(39, i2 - 1, "Unpaired surrogate at index ");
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
                                    array[i] = (byte) ((codePoint2 >>> 18) | 240);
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

    public static int s(long j) {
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

    public static int t(int i) {
        return u(i << 3);
    }

    public static int u(int i) {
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

    @Override // ysa
    public final void a(rra rraVar, int i) {
        sr6 sr6Var = p6e.i;
        sr6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        p6e p6eVar = (p6e) this.b;
        byte b = p6eVar.e;
        if (b != 0) {
            if (p6eVar.h != null) {
                sr6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), p6eVar.h);
                Iterator it = new HashSet(p6eVar.b).iterator();
                while (it.hasNext()) {
                    mff mffVar = (mff) it.next();
                    byte b2 = p6eVar.e;
                    switch (mffVar.a) {
                        case 0:
                            skf.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            skf skfVar = (skf) mffVar.b;
                            skfVar.c();
                            kwf b3 = skfVar.c.b(skfVar.g);
                            yvf m = zvf.m(b3.d());
                            m.c();
                            zvf.v((zvf) m.b, b2);
                            b3.e((zvf) m.a());
                            skfVar.a.a((mwf) b3.a(), j38.H3);
                            skfVar.i = false;
                            skfVar.g = null;
                            break;
                    }
                }
            } else {
                sr6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            sr6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (p6eVar.e == 2) {
            return;
        }
        p6eVar.c();
    }

    @Override // ir9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 2:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                uvd uvdVar = (uvd) ((ewd) obj).k();
                q4c q4cVar = (q4c) this.b;
                Parcel c = uvdVar.c();
                yud.b(c, q4cVar);
                try {
                    uvdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 3:
                nwd nwdVar = (nwd) this.b;
                mwd mwdVar = new mwd((TaskCompletionSource) obj2);
                ixd ixdVar = (ixd) ((owd) obj).k();
                String str = nwdVar.l;
                Parcel e = ixdVar.e();
                int i = twd.a;
                e.writeStrongBinder(mwdVar);
                e.writeString(str);
                ixdVar.f(e, 2);
                return;
            case 4:
                o66 o66Var = (o66) this.b;
                syd sydVar = (syd) obj;
                sydVar.getClass();
                jyd jydVar = new jyd((TaskCompletionSource) obj2, b);
                try {
                    i5g i5gVar = (i5g) sydVar.k();
                    Bundle B = sydVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = r9e.a;
                    obtain.writeInt(1);
                    o66Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(jydVar);
                    try {
                        i5gVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th2) {
                        obtain.recycle();
                        throw th2;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    nof.a(Status.h, Boolean.FALSE, jydVar.c);
                    return;
                }
            case 5:
                x9g x9gVar = (x9g) obj;
                szd szdVar = (szd) x9gVar.k();
                k7e k7eVar = ((r7e) this.b).l;
                Parcel R = szdVar.R();
                a9e.d(R, k7eVar);
                szdVar.W(R, 18);
                szd szdVar2 = (szd) x9gVar.k();
                szdVar2.W(szdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            default:
                qkf qkfVar = new qkf((TaskCompletionSource) obj2, b);
                i0e i0eVar = (i0e) ((sxf) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R2 = i0eVar.R();
                a9e.d(R2, qkfVar);
                R2.writeStringArray(strArr);
                i0eVar.W(R2, 6);
                return;
        }
    }

    @Override // ysa
    public final /* bridge */ /* synthetic */ void b(rra rraVar) {
    }

    @Override // ysa
    public final /* bridge */ /* synthetic */ void d(rra rraVar, int i) {
    }

    @Override // ysa
    public final /* bridge */ /* synthetic */ void e(rra rraVar) {
    }

    @Override // ysa
    public final /* bridge */ /* synthetic */ void f(rra rraVar, boolean z) {
    }

    public final void g(int i, String str) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        o(i, 2);
        try {
            int u = u(str.length());
            if (u != u(str.length() * 3)) {
                m(c(str));
                p(str, byteBuffer);
                return;
            }
            int position = byteBuffer.position();
            if (byteBuffer.remaining() < u) {
                throw new np2(position + u, byteBuffer.limit());
            }
            byteBuffer.position(position + u);
            p(str, byteBuffer);
            int position2 = byteBuffer.position();
            byteBuffer.position(position);
            m((position2 - position) - u);
            byteBuffer.position(position2);
        } catch (BufferOverflowException e) {
            np2 np2Var = new np2(byteBuffer.position(), byteBuffer.limit());
            np2Var.initCause(e);
            throw np2Var;
        }
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // wxd
    public final void h(Bitmap bitmap) {
        sr6 sr6Var = w8g.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int b = (int) yz6.b(f, 9.0f, 16.0f, 0.5f);
            float f2 = (b - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, b, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((w8g) this.b).e(0, bitmap2);
    }

    public final void i(int i, byte[] bArr) {
        o(i, 2);
        m(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() < length) {
            throw new np2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(bArr, 0, length);
    }

    @Override // ysa
    public final /* bridge */ /* synthetic */ void j(rra rraVar, int i) {
    }

    @Override // ysa
    public final /* bridge */ /* synthetic */ void k(rra rraVar, int i) {
    }

    public final void l(int i) {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (!byteBuffer.hasRemaining()) {
            throw new np2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(b);
    }

    public final void m(int i) {
        while ((i & (-128)) != 0) {
            l((i & j38.K1) | 128);
            i >>>= 7;
        }
        l(i);
    }

    public final void o(int i, int i2) {
        m((i << 3) | i2);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        rg1.h((rg1) ((pyd) this.b).c, "launchApplication", task);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        tz tzVar;
        tz tzVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) m11.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        vld[] vldVarArr = new vld[ports.length];
        byte b = 0;
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            vld vldVar = new vld(b);
            vldVar.b = (WebMessagePortBoundaryInterface) m11.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            vldVarArr[i] = vldVar;
        }
        if (end.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) m11.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                tzVar = new tz(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    tzVar2 = null;
                    if (tzVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) m11.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((and) this.b).a(webView, tzVar2, uri, z, (f86) jsReplyProxyBoundaryInterface.getOrCreatePeer(new hm(jsReplyProxyBoundaryInterface, (byte) 2)));
                        return;
                    }
                    return;
                }
                tzVar = new tz(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            tzVar = new tz(webMessageBoundaryInterface.getData());
        }
        tzVar2 = tzVar;
        if (tzVar2 == null) {
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        wxf wxfVar;
        xtf b;
        ng1 ng1Var = (ng1) this.b;
        Bundle bundle = (Bundle) obj;
        if (vye.j) {
            Context context = ng1Var.a;
            hj4 hj4Var = ng1Var.f;
            vye vyeVar = new vye(context, hj4Var, ng1Var.c, ng1Var.j, ng1Var.g);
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
            String q = rl4.q(packageName, ".client_cast_analytics_data");
            vyeVar.h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0 ? (byte) 1 : (byte) 2;
            oqc.b(context);
            vyeVar.g = oqc.a().c(t81.e).a("CAST_SENDER_SDK", new ra4("proto"), o7g.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                vyeVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(q, 0);
            if (i != 0) {
                f4c b2 = g4c.b();
                b2.a = new tld(hj4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b2.c = new pg4[]{g7e.c};
                b2.b = false;
                b2.d = (char) 8426;
                Task e = hj4Var.e(0, b2.a());
                u8g u8gVar = new u8g();
                u8gVar.b = vyeVar;
                u8gVar.c = packageName;
                u8gVar.a = i;
                u8gVar.d = sharedPreferences;
                e.addOnSuccessListener(u8gVar);
            }
            if (z) {
                zkf.h(sharedPreferences);
                sr6 sr6Var = wxf.i;
                synchronized (wxf.class) {
                    wxfVar = wxf.k;
                    if (wxfVar == null) {
                        wxfVar = new wxf(sharedPreferences, vyeVar, packageName);
                        wxf.k = wxfVar;
                    }
                }
                String str = wxfVar.c;
                SharedPreferences sharedPreferences2 = wxfVar.b;
                HashSet hashSet = wxfVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = wxfVar.g;
                hashSet2.clear();
                wxfVar.h = 0L;
                String str2 = wxf.j;
                if (str2.equals(string) && str.equals(string2)) {
                    wxfVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                xtf b3 = wxf.b(str3.substring(41));
                                if (b3 != null) {
                                    hashSet2.add(b3);
                                    hashSet.add(b3);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b = wxf.b(str3.substring(41))) != null) {
                                hashSet.add(b);
                            }
                        }
                    }
                    wxfVar.c(hashSet3);
                    wxfVar.e.post(wxfVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    wxfVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                wxf.a(xtf.h);
            }
        }
    }

    @Override // u9
    public final void q(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = o9e.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.Q;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            o9e.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    public final void r(long j) {
        while (((-128) & j) != 0) {
            l((((int) j) & j38.K1) | 128);
            j >>>= 7;
        }
        l((int) j);
    }

    @Override // ysa
    public final /* bridge */ /* synthetic */ void w(rra rraVar, String str) {
    }

    @Override // ysa
    public final void z(rra rraVar, String str) {
        x67 x67Var;
        sr6 sr6Var = p6e.i;
        p6e p6eVar = (p6e) this.b;
        byte b = 1;
        sr6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(p6eVar.e));
        if (p6eVar.a.H && p6eVar.e == 2) {
            if (p6eVar.h == null) {
                sr6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                lr9 a = p6eVar.a();
                if (a == null) {
                    sr6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    sr6Var.b("resume SessionState to current session", new Object[0]);
                    dta dtaVar = p6eVar.h;
                    if (dtaVar != null && (x67Var = dtaVar.a) != null) {
                        lr9.k.b("resume SessionState", new Object[0]);
                        zkf.e("Must be called from the main thread.");
                        if (a.w()) {
                            lr9.x(new i2e(a, x67Var, b));
                        } else {
                            lr9.t();
                        }
                    }
                }
            }
        }
        p6eVar.c();
    }

    public /* synthetic */ tld(hj4 hj4Var, String[] strArr) {
        this.a = (byte) 8;
        this.b = strArr;
    }

    public /* synthetic */ tld(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
