// default package

import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.InvocationHandler;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gh9 implements b1a, gj, rh9, li9, nga, it7, zhc, aaa, rka, s63, fna, bhb, e1a, klc, WebMessageListenerBoundaryInterface, ac9, pca, r9 {
    public final /* synthetic */ byte a;
    public Object b;

    public gh9(View view) {
        this.a = (byte) 11;
        if (Build.VERSION.SDK_INT < 30) {
            this.b = new us8((Object) view, (byte) 16);
            return;
        }
        oqa oqaVar = new oqa(view, (byte) 16);
        oqaVar.c = view;
        this.b = oqaVar;
    }

    public static int d0(CharSequence charSequence) {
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

    public static int l0(int i, String str) {
        int q0 = q0(i);
        int d0 = d0(str);
        return r0(d0) + d0 + q0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15 */
    public static void n0(CharSequence charSequence, ByteBuffer byteBuffer) {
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
                                    byteBuffer.put((byte) ((codePoint >>> 18) | ep7.O3));
                                    byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                    byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put((byte) ((codePoint & 63) | 128));
                                    i2 = i3;
                                    i2++;
                                } else {
                                    i2 = i3;
                                }
                            }
                            m6d.c(39, i2 - 1, "Unpaired surrogate at index ");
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
                                    array[i] = (byte) ((codePoint2 >>> 18) | ep7.O3);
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

    public static int p0(long j) {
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

    public static int q0(int i) {
        return r0(i << 3);
    }

    public static int r0(int i) {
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

    @Override // klc
    public final boolean A(int i) {
        elc elcVar = ((mlc) this.b).M;
        if (elcVar == null) {
            return false;
        }
        return elcVar.c(i);
    }

    @Override // pca
    public final /* bridge */ /* synthetic */ void B(iba ibaVar) {
    }

    @Override // rh9
    public final void B1() {
        ml9 ml9Var = ((ol9) this.b).H;
        if (ml9Var != null) {
            xk9 xk9Var = ((tk9) ml9Var).a;
            kj9 kj9Var = xk9Var.R3;
            if (kj9Var != null) {
                kj9Var.g();
            }
            xk9Var.p3.onContentChanged();
        }
    }

    @Override // pca
    public final /* bridge */ /* synthetic */ void C(iba ibaVar, boolean z) {
    }

    @Override // pca
    public final /* bridge */ /* synthetic */ void D(iba ibaVar, int i) {
    }

    @Override // nga
    public final boolean E() {
        switch (this.a) {
            case 4:
                if (gl.D3()) {
                    ((ot9) this.b).J.k(0L, 33, null, null, null, null);
                    break;
                }
                break;
            default:
                ((StickersActivity) this.b).c0();
                break;
        }
        return true;
    }

    @Override // rh9
    public final qob E0() {
        ml9 ml9Var = ((ol9) this.b).H;
        if (ml9Var != null) {
            return ((tk9) ml9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override // li9
    public final boolean F(mi9 mi9Var) {
        return false;
    }

    @Override // rka
    public final void H() {
        ((gv5) this.b).k();
    }

    @Override // s63
    public final long I(long j, long j2) {
        return 0L;
    }

    @Override // pca
    public final /* bridge */ /* synthetic */ void J(iba ibaVar, int i) {
    }

    @Override // rka
    public final a8 K(String str) {
        a8 g = ((gv5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override // klc
    public final void L(ArrayList arrayList) {
        elc elcVar = ((mlc) this.b).M;
        if (elcVar == null) {
            return;
        }
        elcVar.a(arrayList);
    }

    @Override // rh9
    public final void L0(CharSequence charSequence) {
        ml9 ml9Var = ((ol9) this.b).H;
        if (ml9Var != null) {
            tk9 tk9Var = (tk9) ml9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            tk9Var.a.x4(charSequence.toString());
        }
    }

    @Override // pca
    public final /* bridge */ /* synthetic */ void N(iba ibaVar, String str) {
    }

    @Override // aaa
    public final void O() {
        eaa eaaVar = (eaa) this.b;
        HashMap hashMap = eaaVar.n;
        eaaVar.getNotificationCenter().k(ep7.R0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override // pca
    public final void P(iba ibaVar, String str) {
        ou6 ou6Var;
        mf6 mf6Var = mld.i;
        mld mldVar = (mld) this.b;
        byte b = 1;
        mf6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(mldVar.e));
        if (mldVar.a.E && mldVar.e == 2) {
            if (mldVar.h == null) {
                mf6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                dc9 a = mldVar.a();
                if (a == null) {
                    mf6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    mf6Var.b("resume SessionState to current session", new Object[0]);
                    uca ucaVar = mldVar.h;
                    if (ucaVar != null && (ou6Var = ucaVar.a) != null) {
                        dc9.k.b("resume SessionState", new Object[0]);
                        vye.e("Must be called from the main thread.");
                        if (a.w()) {
                            dc9.x(new ehd(a, ou6Var, b));
                        } else {
                            dc9.t();
                        }
                    }
                }
            }
        }
        mldVar.c();
    }

    @Override // li9
    public final void Q(Editable editable) {
        ((xn9) this.b).g();
    }

    @Override // s63
    public final boolean R() {
        return true;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        switch (this.a) {
            case 5:
                lr5 I0 = gl.I0(i5dVar, false);
                ww9 ww9Var = (ww9) this.b;
                ww9Var.w.setPadding(I0.a, I0.b, I0.c, I0.d);
                ww9Var.s.requestLayout();
                break;
            default:
                bwb bwbVar = (bwb) this.b;
                lr5 g = i5dVar.a.g(519);
                bwbVar.n = g;
                bwbVar.c.setPadding(g.a, g.b, g.c, g.d);
                bwbVar.b.requestLayout();
                break;
        }
        return i5d.b;
    }

    @Override // rh9
    public final pob S0() {
        return (ol9) this.b;
    }

    @Override // aaa
    public final void T(Location location) {
        eaa eaaVar = (eaa) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = gl.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = gl.c0(location.getLongitude());
        HashMap hashMap = eaaVar.n;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            y57 y57Var = (y57) ((Map.Entry) it.next()).getValue();
            eaaVar.q0(caa.d(tL_messageMediaGeo, y57.B0(y57Var.k), y57Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override // li9
    public final void U(mi9 mi9Var) {
        mk0 mk0Var;
        xn9 xn9Var = (xn9) this.b;
        vn9 vn9Var = xn9Var.s;
        if (vn9Var == null || (mk0Var = xn9Var.a) == null) {
            return;
        }
        xk9 xk9Var = ((ek9) vn9Var).a;
        ArrayList arrayList = xk9Var.t3;
        long j = mk0Var.t;
        if (j != 0) {
            int i = -1;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((mk0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                    i = i2;
                }
            }
            if (i >= 0) {
                kj9 kj9Var = xk9Var.R3;
                if (kj9Var != null) {
                    kj9Var.d();
                }
                mk0 mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                ArrayList arrayList2 = mk0Var.k;
                ArrayList arrayList3 = mk0Var2.k;
                arrayList3.addAll(arrayList2);
                if (!arrayList3.isEmpty()) {
                    me4.v(1, arrayList3);
                }
                arrayList.add(i + 1, mk0Var2);
                xk9Var.w4();
                xk9Var.g3.O(false);
                kj9 kj9Var2 = xk9Var.R3;
                if (kj9Var2 != null) {
                    kj9Var2.h();
                }
                xk9Var.post(new rj9(xk9Var, mk0Var2, (byte) 26));
            }
        }
    }

    @Override // s63
    public final long V() {
        return 0L;
    }

    @Override // li9
    public final boolean W(boolean z) {
        return false;
    }

    @Override // rh9
    public final mk0 X0() {
        return ((ol9) this.b).a;
    }

    @Override // s63
    public final long Y(long j) {
        return 1L;
    }

    @Override // rka
    public final a8 Z(int i, Runnable runnable, String str, boolean z, boolean z2) {
        gv5 gv5Var = (gv5) this.b;
        int A = gv5Var.A();
        gv5Var.b(i, str, new zs6((Object) runnable, z2, (Object) gv5Var, (byte) 22), z);
        View z3 = gv5Var.z(A);
        if (z3 instanceof a8) {
            return (a8) z3;
        }
        return null;
    }

    @Override // klc
    public final void a(float f) {
        mlc mlcVar = (mlc) this.b;
        View[] viewArr = mlcVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                mlcVar.H();
                mlcVar.h.put(mlcVar.f[1], viewArr[1]);
                mlcVar.removeView(viewArr[1]);
                mlcVar.G(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            mlcVar.B(mlcVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (mlcVar.E) {
            mlcVar.G(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            mlcVar.G(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            mlcVar.G(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            mlcVar.G(viewArr[0], r0.getMeasuredWidth() * f);
        }
        mlcVar.y(false);
    }

    @Override // s63
    public final long a0(long j, long j2) {
        return 1L;
    }

    @Override // ac9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 22:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                oad oadVar = (oad) ((wad) obj).k();
                xmb xmbVar = (xmb) this.b;
                Parcel c = oadVar.c();
                s9d.b(c, xmbVar);
                try {
                    oadVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 23:
                ebd ebdVar = (ebd) this.b;
                dbd dbdVar = new dbd((TaskCompletionSource) obj2);
                zbd zbdVar = (zbd) ((fbd) obj).k();
                String str = ebdVar.l;
                Parcel e = zbdVar.e();
                int i = kbd.a;
                e.writeStrongBinder(dbdVar);
                e.writeString(str);
                zbdVar.f(e, 2);
                return;
            case 24:
                pu5 pu5Var = (pu5) this.b;
                kdd kddVar = (kdd) obj;
                kddVar.getClass();
                bdd bddVar = new bdd((TaskCompletionSource) obj2, b);
                try {
                    jkf jkfVar = (jkf) kddVar.k();
                    Bundle B = kddVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = ood.a;
                    obtain.writeInt(1);
                    pu5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(bddVar);
                    try {
                        jkfVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th2) {
                        obtain.recycle();
                        throw th2;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    u2f.a(Status.h, Boolean.FALSE, bddVar.c);
                    return;
                }
            case 25:
                yof yofVar = (yof) obj;
                ned nedVar = (ned) yofVar.k();
                hmd hmdVar = ((omd) this.b).l;
                Parcel R = nedVar.R();
                xnd.d(R, hmdVar);
                nedVar.W(R, 18);
                ned nedVar2 = (ned) yofVar.k();
                nedVar2.W(nedVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            default:
                qze qzeVar = new qze((TaskCompletionSource) obj2, b);
                dfd dfdVar = (dfd) ((scf) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R2 = dfdVar.R();
                xnd.d(R2, qzeVar);
                R2.writeStringArray(strArr);
                dfdVar.W(R2, 6);
                return;
        }
    }

    @Override // klc
    public final boolean b() {
        mlc mlcVar = (mlc) this.b;
        return (mlcVar.y || mlcVar.I) ? false : true;
    }

    @Override // klc
    public final void c(int i, boolean z) {
        mlc mlcVar = (mlc) this.b;
        mlcVar.E = z;
        mlcVar.d = i;
        mlcVar.L(1);
        mlcVar.A(i, z);
        View[] viewArr = mlcVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                mlcVar.G(view2, measuredWidth);
            } else {
                mlcVar.G(view2, -measuredWidth);
            }
        }
    }

    public final uda c0(JSONObject jSONObject) {
        lea zj2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            zj2Var = new cdf((byte) 17);
        } else {
            zj2Var = new zj2((byte) 26);
        }
        return zj2Var.v0((w6f) this.b, jSONObject);
    }

    @Override // klc
    public final void d() {
        ((mlc) this.b).q();
    }

    @Override // rh9
    public final boolean d1() {
        ml9 ml9Var = ((ol9) this.b).H;
        return ml9Var != null && ((tk9) ml9Var).a.Y4();
    }

    @Override // rh9, li9
    public final void e(mi9 mi9Var) {
        switch (this.a) {
            case 2:
                ml9 ml9Var = ((ol9) this.b).H;
                if (ml9Var != null) {
                    xk9 xk9Var = ((tk9) ml9Var).a;
                    xk9Var.l4(mi9Var);
                    xk9Var.p3.j(mi9Var, true);
                    break;
                }
                break;
            default:
                vn9 vn9Var = ((xn9) this.b).s;
                if (vn9Var != null) {
                    xk9 xk9Var2 = ((ek9) vn9Var).a;
                    xk9Var2.l4(mi9Var);
                    xk9Var2.p3.j(mi9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // fna
    public final float e0() {
        int f;
        switch (this.a) {
            case 12:
                f = eg0.f(((b2b) this.b).c0);
                break;
            default:
                f = eg0.f(((ikb) this.b).c0);
                break;
        }
        return b00.d(9.66f, f, 0);
    }

    @Override // s63
    public final long f(long j) {
        return 0L;
    }

    public final void f0(int i, String str) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        m0(i, 2);
        try {
            int r0 = r0(str.length());
            if (r0 != r0(str.length() * 3)) {
                k0(d0(str));
                n0(str, byteBuffer);
                return;
            }
            int position = byteBuffer.position();
            if (byteBuffer.remaining() < r0) {
                throw new fl2(position + r0, byteBuffer.limit());
            }
            byteBuffer.position(position + r0);
            n0(str, byteBuffer);
            int position2 = byteBuffer.position();
            byteBuffer.position(position);
            k0((position2 - position) - r0);
            byteBuffer.position(position2);
        } catch (BufferOverflowException e) {
            fl2 fl2Var = new fl2(byteBuffer.position(), byteBuffer.limit());
            fl2Var.initCause(e);
            throw fl2Var;
        }
    }

    @Override // rh9
    public final void f2() {
        ml9 ml9Var = ((ol9) this.b).H;
        if (ml9Var != null) {
            ((tk9) ml9Var).a.Z3();
        }
    }

    @Override // b1a
    public final void g(float f) {
        ih9 ih9Var = (ih9) this.b;
        y57 y57Var = ih9Var.Q;
        if (y57Var == null) {
            return;
        }
        y57Var.b0 = f;
        MediaController.z().l0(ih9Var.Q, f);
    }

    public final void g0(int i, byte[] bArr) {
        m0(i, 2);
        k0(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() < length) {
            throw new fl2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(bArr, 0, length);
    }

    @Override // e1a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // b1a
    public final void h(float f) {
        y57 y57Var = ((ih9) this.b).Q;
        if (y57Var == null) {
            return;
        }
        y57Var.b0 = f;
    }

    public final void h0(int i) {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (!byteBuffer.hasRemaining()) {
            throw new fl2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(b);
    }

    @Override // li9
    public final boolean i() {
        return false;
    }

    @Override // e1a
    public final int i0() {
        return 0;
    }

    @Override // fna
    public final int j0() {
        switch (this.a) {
            case 12:
                return ((b2b) this.b).d0;
            default:
                return ((ikb) this.b).d0;
        }
    }

    @Override // r9
    public final void k(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = lod.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.N;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            lod.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    public final void k0(int i) {
        while ((i & (-128)) != 0) {
            h0((i & ep7.K1) | 128);
            i >>>= 7;
        }
        h0(i);
    }

    @Override // pca
    public final void m(iba ibaVar, int i) {
        mf6 mf6Var = mld.i;
        mf6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        mld mldVar = (mld) this.b;
        byte b = mldVar.e;
        if (b != 0) {
            if (mldVar.h != null) {
                mf6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), mldVar.h);
                Iterator it = new HashSet(mldVar.b).iterator();
                while (it.hasNext()) {
                    mue mueVar = (mue) it.next();
                    byte b2 = mldVar.e;
                    switch (mueVar.a) {
                        case 0:
                            sze.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            sze szeVar = (sze) mueVar.b;
                            szeVar.c();
                            kbf b3 = szeVar.c.b(szeVar.g);
                            yaf m = zaf.m(b3.d());
                            m.c();
                            zaf.v((zaf) m.b, b2);
                            b3.e((zaf) m.a());
                            szeVar.a.a((mbf) b3.a(), ep7.G3);
                            szeVar.i = false;
                            szeVar.g = null;
                            break;
                    }
                }
            } else {
                mf6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            mf6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (mldVar.e == 2) {
            return;
        }
        mldVar.c();
    }

    public final void m0(int i, int i2) {
        k0((i << 3) | i2);
    }

    @Override // pca
    public final /* bridge */ /* synthetic */ void n(iba ibaVar) {
    }

    @Override // e1a
    public final void o(boolean z, float f) {
        ftb ftbVar = (ftb) this.b;
        ftbVar.n1 = f;
        ftbVar.o1();
    }

    public final void o0(long j) {
        while (((-128) & j) != 0) {
            h0((((int) j) & ep7.K1) | 128);
            j >>>= 7;
        }
        h0((int) j);
    }

    @Override // rh9
    public final void o1(int i, int i2) {
        kj9 kj9Var;
        ml9 ml9Var = ((ol9) this.b).H;
        if (ml9Var == null || (kj9Var = ((tk9) ml9Var).a.R3) == null) {
            return;
        }
        kj9Var.f(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        qx qxVar;
        qx qxVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) qy0.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        r29[] r29VarArr = new r29[ports.length];
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            r29 r29Var = new r29((byte) 23);
            r29Var.b = (WebMessagePortBoundaryInterface) qy0.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            r29VarArr[i] = r29Var;
        }
        if (z1d.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) qy0.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                qxVar = new qx(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    qxVar2 = null;
                    if (qxVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) qy0.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((v1d) this.b).k(webView, qxVar2, uri, z, (dw5) jsReplyProxyBoundaryInterface.getOrCreatePeer(new lk(jsReplyProxyBoundaryInterface, (byte) 2)));
                        return;
                    }
                    return;
                }
                qxVar = new qx(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            qxVar = new qx(webMessageBoundaryInterface.getData());
        }
        qxVar2 = qxVar;
        if (qxVar2 == null) {
        }
    }

    @Override // zhc
    public final void onRenderedFirstFrame() {
        gl.d3(new jz9(this, (byte) 3));
    }

    @Override // zhc
    public final void onStateChanged(boolean z, int i) {
        v0a v0aVar = (v0a) this.b;
        if (i == 4) {
            v0aVar.dismiss();
        } else {
            gl.r(v0aVar.a0);
            gl.e3(v0aVar.a0, 16L);
        }
    }

    @Override // zhc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // pca
    public final /* bridge */ /* synthetic */ void p(iba ibaVar, int i) {
    }

    @Override // rh9
    public final void q() {
        ol9 ol9Var = (ol9) this.b;
        ml9 ml9Var = ol9Var.H;
        if (ml9Var != null) {
            ((tk9) ml9Var).a.W3(ol9Var.a);
        }
    }

    @Override // s63
    public final long r(long j, long j2) {
        return 0L;
    }

    @Override // li9
    public final void s(mi9 mi9Var, int i, int i2) {
        vn9 vn9Var;
        qob textSelectionHelper;
        xn9 xn9Var = (xn9) this.b;
        if (xn9Var.x || i == i2 || (vn9Var = xn9Var.s) == null || (textSelectionHelper = ((ek9) vn9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        mi9Var.post(new iz0((Object) this, (Object) mi9Var, i2, (Object) textSelectionHelper, i, (byte) 4));
    }

    @Override // fna
    public final void t(boolean z) {
        switch (this.a) {
            case 12:
                b2b b2bVar = (b2b) this.b;
                fm0 fm0Var = b2bVar.Z;
                if (fm0Var != null) {
                    fm0Var.a(z, true);
                }
                i25 i25Var = b2bVar.s;
                if (i25Var != null) {
                    i25Var.invalidate();
                    break;
                }
                break;
            default:
                ikb ikbVar = (ikb) this.b;
                fm0 fm0Var2 = ikbVar.Z;
                if (fm0Var2 != null) {
                    fm0Var2.a(z, true);
                }
                i25 i25Var2 = ikbVar.s;
                if (i25Var2 != null) {
                    i25Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // nga
    public final void u() {
        switch (this.a) {
            case 4:
                break;
            default:
                ((StickersActivity) this.b).c0();
                break;
        }
    }

    @Override // s63
    public final long v(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // li9
    public final boolean w(mi9 mi9Var) {
        return false;
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        gj9 gj9Var = (gj9) this.b;
        gj9Var.u0(i, i2, z);
        x77 x77Var = gj9Var.P0;
        if (x77Var != null) {
            x77Var.g();
            gj9Var.P0 = null;
        }
    }

    @Override // s63
    public final v49 z(long j) {
        return (v49) this.b;
    }

    @Override // zhc
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    private final void b0() {
    }

    @Override // li9
    public final void G() {
    }

    @Override // klc
    public final void X() {
    }

    @Override // e1a
    public final void x() {
    }

    @Override // li9
    public final void M(CharSequence charSequence) {
    }

    @Override // zhc
    public final void onSeekFinished(tj tjVar) {
    }

    @Override // zhc
    public final void onSeekStarted(tj tjVar) {
    }

    @Override // zhc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public /* synthetic */ gh9(mb4 mb4Var, String[] strArr) {
        this.a = (byte) 28;
        this.b = strArr;
    }

    public /* synthetic */ gh9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public gh9(int i, byte[] bArr) {
        this.a = (byte) 29;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        this.b = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public gh9(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                break;
            default:
                this.b = new rlf((byte) 17);
                break;
        }
    }

    @Override // s63
    public final long j(long j, long j2) {
        return j2;
    }

    @Override // li9
    public final void l(int i, int i2) {
    }

    @Override // zhc
    public final void onError(bic bicVar, Exception exc) {
    }

    @Override // zhc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
