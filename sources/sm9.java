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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sm9 implements n6a, bk, dn9, xn9, cma, gz7, boc, mfa, iqa, s83, zsa, ymb, q6a, krc, WebMessageListenerBoundaryInterface, vh9, cia, t9 {
    public final /* synthetic */ byte a;
    public Object b;

    public sm9(View view) {
        this.a = (byte) 11;
        if (Build.VERSION.SDK_INT < 30) {
            this.b = new dk9((Object) view, (byte) 9);
            return;
        }
        lwa lwaVar = new lwa(view, (byte) 9);
        lwaVar.c = view;
        this.b = lwaVar;
    }

    public static int c0(CharSequence charSequence) {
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

    public static int j0(int i, String str) {
        int q0 = q0(i);
        int c0 = c0(str);
        return r0(c0) + c0 + q0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15 */
    public static void m0(CharSequence charSequence, ByteBuffer byteBuffer) {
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
                                    byteBuffer.put((byte) ((codePoint >>> 18) | dv7.O3));
                                    byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                    byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                    byteBuffer.put((byte) ((codePoint & 63) | 128));
                                    i2 = i3;
                                    i2++;
                                } else {
                                    i2 = i3;
                                }
                            }
                            c9d.d(39, i2 - 1, "Unpaired surrogate at index ");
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
                                    array[i] = (byte) ((codePoint2 >>> 18) | dv7.O3);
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

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        so9 so9Var = (so9) this.b;
        so9Var.w0(i, i2, z);
        pc7 pc7Var = so9Var.P0;
        if (pc7Var != null) {
            pc7Var.g();
            so9Var.P0 = null;
        }
    }

    @Override // cia
    public final /* bridge */ /* synthetic */ void B(vga vgaVar) {
    }

    @Override // cia
    public final /* bridge */ /* synthetic */ void C(vga vgaVar, boolean z) {
    }

    @Override // cia
    public final /* bridge */ /* synthetic */ void D(vga vgaVar, int i) {
    }

    @Override // xn9
    public final boolean E(yn9 yn9Var) {
        return false;
    }

    @Override // cma
    public final boolean F() {
        switch (this.a) {
            case 4:
                if (bm.F3()) {
                    ((dz9) this.b).J.k(0L, 33, null, null, null, null);
                    break;
                }
                break;
            default:
                ((StickersActivity) this.b).e0();
                break;
        }
        return true;
    }

    @Override // dn9
    public final pub F0() {
        yq9 yq9Var = ((ar9) this.b).H;
        if (yq9Var != null) {
            return ((fq9) yq9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override // iqa
    public final void H() {
        ((wz5) this.b).k();
    }

    @Override // s83
    public final long I(long j, long j2) {
        return 0L;
    }

    @Override // iqa
    public final c8 J(String str) {
        c8 g = ((wz5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override // cia
    public final /* bridge */ /* synthetic */ void K(vga vgaVar, int i) {
    }

    @Override // dn9
    public final void L0(CharSequence charSequence) {
        yq9 yq9Var = ((ar9) this.b).H;
        if (yq9Var != null) {
            fq9 fq9Var = (fq9) yq9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            fq9Var.a.B4(charSequence.toString());
        }
    }

    @Override // mfa
    public final void M() {
        qfa qfaVar = (qfa) this.b;
        HashMap hashMap = qfaVar.n;
        qfaVar.getNotificationCenter().k(dv7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override // krc
    public final void N(ArrayList arrayList) {
        erc ercVar = ((mrc) this.b).M;
        if (ercVar == null) {
            return;
        }
        ercVar.a(arrayList);
    }

    @Override // cia
    public final /* bridge */ /* synthetic */ void O(vga vgaVar, String str) {
    }

    @Override // cia
    public final void P(vga vgaVar, String str) {
        dz6 dz6Var;
        ek6 ek6Var = vrd.i;
        vrd vrdVar = (vrd) this.b;
        byte b = 1;
        ek6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(vrdVar.e));
        if (vrdVar.a.E && vrdVar.e == 2) {
            if (vrdVar.h == null) {
                ek6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                yh9 a = vrdVar.a();
                if (a == null) {
                    ek6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    ek6Var.b("resume SessionState to current session", new Object[0]);
                    hia hiaVar = vrdVar.h;
                    if (hiaVar != null && (dz6Var = hiaVar.a) != null) {
                        yh9.k.b("resume SessionState", new Object[0]);
                        o5f.e("Must be called from the main thread.");
                        if (a.w()) {
                            yh9.x(new nnd(a, dz6Var, b));
                        } else {
                            yh9.t();
                        }
                    }
                }
            }
        }
        vrdVar.c();
    }

    @Override // xn9
    public final void Q(Editable editable) {
        ((jt9) this.b).g();
    }

    @Override // s83
    public final boolean R() {
        return true;
    }

    @Override // mfa
    public final void S(Location location) {
        qfa qfaVar = (qfa) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = bm.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = bm.c0(location.getLongitude());
        HashMap hashMap = qfaVar.n;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            pa7 pa7Var = (pa7) ((Map.Entry) it.next()).getValue();
            qfaVar.q0(ofa.d(tL_messageMediaGeo, pa7.B0(pa7Var.k), pa7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override // xn9
    public final void T(yn9 yn9Var) {
        vl0 vl0Var;
        jt9 jt9Var = (jt9) this.b;
        ht9 ht9Var = jt9Var.s;
        if (ht9Var == null || (vl0Var = jt9Var.a) == null) {
            return;
        }
        jq9 jq9Var = ((qp9) ht9Var).a;
        ArrayList arrayList = jq9Var.u3;
        long j = vl0Var.t;
        if (j != 0) {
            int i = -1;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((vl0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                    i = i2;
                }
            }
            if (i >= 0) {
                wo9 wo9Var = jq9Var.S3;
                if (wo9Var != null) {
                    wo9Var.d();
                }
                vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                ArrayList arrayList2 = vl0Var.k;
                ArrayList arrayList3 = vl0Var2.k;
                arrayList3.addAll(arrayList2);
                if (!arrayList3.isEmpty()) {
                    bh4.v(1, arrayList3);
                }
                arrayList.add(i + 1, vl0Var2);
                jq9Var.A4();
                jq9Var.h3.O(false);
                wo9 wo9Var2 = jq9Var.S3;
                if (wo9Var2 != null) {
                    wo9Var2.h();
                }
                jq9Var.post(new dp9(jq9Var, vl0Var2, (byte) 26));
            }
        }
    }

    @Override // dn9
    public final oub T0() {
        return (ar9) this.b;
    }

    @Override // s83
    public final long U() {
        return 0L;
    }

    @Override // xn9
    public final boolean V(boolean z) {
        return false;
    }

    @Override // s83
    public final long X(long j) {
        return 1L;
    }

    @Override // iqa
    public final c8 Y(int i, Runnable runnable, String str, boolean z, boolean z2) {
        wz5 wz5Var = (wz5) this.b;
        int A = wz5Var.A();
        wz5Var.b(i, str, new ox6((Object) runnable, z2, (Object) wz5Var, (byte) 24), z);
        View z3 = wz5Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override // dn9
    public final vl0 Y0() {
        return ((ar9) this.b).a;
    }

    @Override // s83
    public final long Z(long j, long j2) {
        return 1L;
    }

    @Override // krc
    public final void a(float f) {
        mrc mrcVar = (mrc) this.b;
        View[] viewArr = mrcVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                mrcVar.G();
                mrcVar.h.put(mrcVar.f[1], viewArr[1]);
                mrcVar.removeView(viewArr[1]);
                mrcVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            mrcVar.A(mrcVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (mrcVar.E) {
            mrcVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            mrcVar.F(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            mrcVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            mrcVar.F(viewArr[0], r0.getMeasuredWidth() * f);
        }
        mrcVar.w(false);
    }

    @Override // vh9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 22:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                wgd wgdVar = (wgd) ((fhd) obj).k();
                wsb wsbVar = (wsb) this.b;
                Parcel c = wgdVar.c();
                agd.b(c, wsbVar);
                try {
                    wgdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 23:
                nhd nhdVar = (nhd) this.b;
                mhd mhdVar = new mhd((TaskCompletionSource) obj2);
                iid iidVar = (iid) ((ohd) obj).k();
                String str = nhdVar.l;
                Parcel e = iidVar.e();
                int i = thd.a;
                e.writeStrongBinder(mhdVar);
                e.writeString(str);
                iidVar.f(e, 2);
                return;
            case 24:
                ez5 ez5Var = (ez5) this.b;
                sjd sjdVar = (sjd) obj;
                sjdVar.getClass();
                jjd jjdVar = new jjd((TaskCompletionSource) obj2, b);
                try {
                    rqf rqfVar = (rqf) sjdVar.k();
                    Bundle B = sjdVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = wud.a;
                    obtain.writeInt(1);
                    ez5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(jjdVar);
                    try {
                        rqfVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th2) {
                        obtain.recycle();
                        throw th2;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    i9f.a(Status.h, Boolean.FALSE, jjdVar.c);
                    return;
                }
            case 25:
                hvf hvfVar = (hvf) obj;
                vkd vkdVar = (vkd) hvfVar.k();
                qsd qsdVar = ((xsd) this.b).l;
                Parcel R = vkdVar.R();
                fud.d(R, qsdVar);
                vkdVar.W(R, 18);
                vkd vkdVar2 = (vkd) hvfVar.k();
                vkdVar2.W(vkdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            default:
                y5f y5fVar = new y5f((TaskCompletionSource) obj2, b);
                lld lldVar = (lld) ((ajf) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R2 = lldVar.R();
                fud.d(R2, y5fVar);
                R2.writeStringArray(strArr);
                lldVar.W(R2, 6);
                return;
        }
    }

    @Override // krc
    public final boolean b() {
        mrc mrcVar = (mrc) this.b;
        return (mrcVar.y || mrcVar.I) ? false : true;
    }

    public final hja b0(JSONObject jSONObject) {
        yja pl2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            pl2Var = new kjf((byte) 17);
        } else {
            pl2Var = new pl2((byte) 26);
        }
        return pl2Var.z0((edf) this.b, jSONObject);
    }

    @Override // krc
    public final void c(int i, boolean z) {
        mrc mrcVar = (mrc) this.b;
        mrcVar.E = z;
        mrcVar.d = i;
        mrcVar.K(1);
        mrcVar.z(i, z);
        View[] viewArr = mrcVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                mrcVar.F(view2, measuredWidth);
            } else {
                mrcVar.F(view2, -measuredWidth);
            }
        }
    }

    @Override // dn9
    public final void d(yn9 yn9Var) {
        switch (this.a) {
            case 2:
                yq9 yq9Var = ((ar9) this.b).H;
                if (yq9Var != null) {
                    jq9 jq9Var = ((fq9) yq9Var).a;
                    jq9Var.p4(yn9Var);
                    jq9Var.q3.m(yn9Var, true);
                    break;
                }
                break;
            default:
                ht9 ht9Var = ((jt9) this.b).s;
                if (ht9Var != null) {
                    jq9 jq9Var2 = ((qp9) ht9Var).a;
                    jq9Var2.p4(yn9Var);
                    jq9Var2.q3.m(yn9Var, true);
                    break;
                }
                break;
        }
    }

    public final void d0(int i, String str) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        k0(i, 2);
        try {
            int r0 = r0(str.length());
            if (r0 != r0(str.length() * 3)) {
                h0(c0(str));
                m0(str, byteBuffer);
                return;
            }
            int position = byteBuffer.position();
            if (byteBuffer.remaining() < r0) {
                throw new wm2(position + r0, byteBuffer.limit());
            }
            byteBuffer.position(position + r0);
            m0(str, byteBuffer);
            int position2 = byteBuffer.position();
            byteBuffer.position(position);
            h0((position2 - position) - r0);
            byteBuffer.position(position2);
        } catch (BufferOverflowException e) {
            wm2 wm2Var = new wm2(byteBuffer.position(), byteBuffer.limit());
            wm2Var.initCause(e);
            throw wm2Var;
        }
    }

    @Override // dn9
    public final boolean d1() {
        yq9 yq9Var = ((ar9) this.b).H;
        return yq9Var != null && ((fq9) yq9Var).a.c5();
    }

    @Override // s83
    public final long e(long j) {
        return 0L;
    }

    public final void e0(int i, byte[] bArr) {
        k0(i, 2);
        h0(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() < length) {
            throw new wm2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(bArr, 0, length);
    }

    @Override // n6a
    public final void f(float f) {
        um9 um9Var = (um9) this.b;
        pa7 pa7Var = um9Var.Q;
        if (pa7Var == null) {
            return;
        }
        pa7Var.b0 = f;
        MediaController.z().k0(um9Var.Q, f);
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        switch (this.a) {
            case 5:
                yv5 I0 = bm.I0(sbdVar, false);
                j2a j2aVar = (j2a) this.b;
                j2aVar.w.setPadding(I0.a, I0.b, I0.c, I0.d);
                j2aVar.s.requestLayout();
                break;
            default:
                z1c z1cVar = (z1c) this.b;
                yv5 g = sbdVar.a.g(519);
                z1cVar.n = g;
                z1cVar.c.setPadding(g.a, g.b, g.c, g.d);
                z1cVar.b.requestLayout();
                break;
        }
        return sbd.b;
    }

    @Override // n6a
    public final void g(float f) {
        pa7 pa7Var = ((um9) this.b).Q;
        if (pa7Var == null) {
            return;
        }
        pa7Var.b0 = f;
    }

    public final void g0(int i) {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (!byteBuffer.hasRemaining()) {
            throw new wm2(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(b);
    }

    @Override // dn9
    public final void g2() {
        yq9 yq9Var = ((ar9) this.b).H;
        if (yq9Var != null) {
            ((fq9) yq9Var).a.d4();
        }
    }

    @Override // q6a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // xn9
    public final boolean h() {
        return false;
    }

    public final void h0(int i) {
        while ((i & (-128)) != 0) {
            g0((i & dv7.K1) | 128);
            i >>>= 7;
        }
        g0(i);
    }

    @Override // krc
    public final void i() {
        ((mrc) this.b).p();
    }

    @Override // q6a
    public final int i0() {
        return 0;
    }

    public final void k0(int i, int i2) {
        h0((i << 3) | i2);
    }

    @Override // dn9
    public final void k1(int i, int i2) {
        wo9 wo9Var;
        yq9 yq9Var = ((ar9) this.b).H;
        if (yq9Var == null || (wo9Var = ((fq9) yq9Var).a.S3) == null) {
            return;
        }
        wo9Var.f(i, i2);
    }

    @Override // cia
    public final void l(vga vgaVar, int i) {
        ek6 ek6Var = vrd.i;
        ek6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        vrd vrdVar = (vrd) this.b;
        byte b = vrdVar.e;
        if (b != 0) {
            if (vrdVar.h != null) {
                ek6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), vrdVar.h);
                Iterator it = new HashSet(vrdVar.b).iterator();
                while (it.hasNext()) {
                    u0f u0fVar = (u0f) it.next();
                    byte b2 = vrdVar.e;
                    switch (u0fVar.a) {
                        case 0:
                            a6f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            a6f a6fVar = (a6f) u0fVar.b;
                            a6fVar.c();
                            thf b3 = a6fVar.c.b(a6fVar.g);
                            hhf m = ihf.m(b3.d());
                            m.c();
                            ihf.v((ihf) m.b, b2);
                            b3.e((ihf) m.a());
                            a6fVar.a.a((vhf) b3.a(), 231);
                            a6fVar.i = false;
                            a6fVar.g = null;
                            break;
                    }
                }
            } else {
                ek6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            ek6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (vrdVar.e == 2) {
            return;
        }
        vrdVar.c();
    }

    @Override // zsa
    public final float l0() {
        int h;
        switch (this.a) {
            case 12:
                h = nh0.h(((y7b) this.b).c0);
                break;
            default:
                h = nh0.h(((gqb) this.b).c0);
                break;
        }
        return k10.d(9.66f, h, 0);
    }

    @Override // cia
    public final /* bridge */ /* synthetic */ void m(vga vgaVar) {
    }

    @Override // q6a
    public final void n(boolean z, float f) {
        dzb dzbVar = (dzb) this.b;
        dzbVar.n1 = f;
        dzbVar.p1();
    }

    public final void n0(long j) {
        while (((-128) & j) != 0) {
            g0((((int) j) & dv7.K1) | 128);
            j >>>= 7;
        }
        g0((int) j);
    }

    @Override // dn9
    public final void o() {
        ar9 ar9Var = (ar9) this.b;
        yq9 yq9Var = ar9Var.H;
        if (yq9Var != null) {
            ((fq9) yq9Var).a.a4(ar9Var.a);
        }
    }

    @Override // zsa
    public final int o0() {
        switch (this.a) {
            case 12:
                return ((y7b) this.b).d0;
            default:
                return ((gqb) this.b).d0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        oy oyVar;
        oy oyVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) yz0.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        wl8[] wl8VarArr = new wl8[ports.length];
        boolean z2 = false;
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            wl8 wl8Var = new wl8((byte) 27, z2);
            wl8Var.b = (WebMessagePortBoundaryInterface) yz0.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            wl8VarArr[i] = wl8Var;
        }
        if (j8d.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) yz0.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                oyVar = new oy(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    oyVar2 = null;
                    if (oyVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) yz0.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((f8d) this.b).j(webView, oyVar2, uri, z, (t06) jsReplyProxyBoundaryInterface.getOrCreatePeer(new gl(jsReplyProxyBoundaryInterface, (byte) 2)));
                        return;
                    }
                    return;
                }
                oyVar = new oy(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            oyVar = new oy(webMessageBoundaryInterface.getData());
        }
        oyVar2 = oyVar;
        if (oyVar2 == null) {
        }
    }

    @Override // boc
    public final void onRenderedFirstFrame() {
        bm.f3(new ku9(this, (byte) 17));
    }

    @Override // boc
    public final void onStateChanged(boolean z, int i) {
        h6a h6aVar = (h6a) this.b;
        if (i == 4) {
            h6aVar.dismiss();
        } else {
            bm.r(h6aVar.a0);
            bm.g3(h6aVar.a0, 16L);
        }
    }

    @Override // boc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // cia
    public final /* bridge */ /* synthetic */ void p(vga vgaVar, int i) {
    }

    @Override // t9
    public final void q(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        s9 s9Var = (s9) obj;
        Intent intent = s9Var.b;
        int i = tud.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.N;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = s9Var.a;
        if (i2 != -1 || i != 0) {
            tud.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // s83
    public final long r(long j, long j2) {
        return 0L;
    }

    @Override // cma
    public final void s() {
        switch (this.a) {
            case 4:
                break;
            default:
                ((StickersActivity) this.b).e0();
                break;
        }
    }

    @Override // xn9
    public final void t(yn9 yn9Var, int i, int i2) {
        ht9 ht9Var;
        pub textSelectionHelper;
        jt9 jt9Var = (jt9) this.b;
        if (jt9Var.x || i == i2 || (ht9Var = jt9Var.s) == null || (textSelectionHelper = ((qp9) ht9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        yn9Var.post(new q01((Object) this, (Object) yn9Var, i2, (Object) textSelectionHelper, i, (byte) 4));
    }

    @Override // s83
    public final long u(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // s83
    public final ua9 v(long j) {
        return (ua9) this.b;
    }

    @Override // zsa
    public final void x(boolean z) {
        switch (this.a) {
            case 12:
                y7b y7bVar = (y7b) this.b;
                nn0 nn0Var = y7bVar.Z;
                if (nn0Var != null) {
                    nn0Var.a(z, true);
                }
                o65 o65Var = y7bVar.s;
                if (o65Var != null) {
                    o65Var.invalidate();
                    break;
                }
                break;
            default:
                gqb gqbVar = (gqb) this.b;
                nn0 nn0Var2 = gqbVar.Z;
                if (nn0Var2 != null) {
                    nn0Var2.a(z, true);
                }
                o65 o65Var2 = gqbVar.s;
                if (o65Var2 != null) {
                    o65Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // xn9
    public final boolean y(yn9 yn9Var) {
        return false;
    }

    @Override // krc
    public final boolean z(int i) {
        erc ercVar = ((mrc) this.b).M;
        if (ercVar == null) {
            return false;
        }
        return ercVar.c(i);
    }

    @Override // dn9
    public final void z1() {
        yq9 yq9Var = ((ar9) this.b).H;
        if (yq9Var != null) {
            jq9 jq9Var = ((fq9) yq9Var).a;
            wo9 wo9Var = jq9Var.S3;
            if (wo9Var != null) {
                wo9Var.g();
            }
            jq9Var.q3.onContentChanged();
        }
    }

    @Override // boc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    private final void a0() {
    }

    @Override // xn9
    public final void G() {
    }

    @Override // krc
    public final void W() {
    }

    @Override // q6a
    public final void w() {
    }

    @Override // xn9
    public final void L(CharSequence charSequence) {
    }

    @Override // boc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // boc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // boc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public /* synthetic */ sm9(ae4 ae4Var, String[] strArr) {
        this.a = (byte) 28;
        this.b = strArr;
    }

    public /* synthetic */ sm9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public sm9(int i, byte[] bArr) {
        this.a = (byte) 29;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        this.b = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public sm9(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                break;
            default:
                this.b = new zrf((byte) 17);
                break;
        }
    }

    @Override // s83
    public final long j(long j, long j2) {
        return j2;
    }

    @Override // xn9
    public final void k(int i, int i2) {
    }

    @Override // boc
    public final void onError(doc docVar, Exception exc) {
    }

    @Override // boc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
