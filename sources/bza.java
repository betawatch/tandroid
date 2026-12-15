// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaExtractor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.WorkSource;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.Closeable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bza implements jhb, sd2, sz7, mob, nb4, oi9, pod, k64, OnCompleteListener, lyd, hkd, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public bza(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
            case 15:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = new p68();
                this.c = new dad();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void d(Object obj, Object obj2) {
        boolean z;
        iva ivaVar;
        m1e m1eVar;
        iva ivaVar2;
        vb4 vb4Var;
        oy oyVar = (oy) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        y2e y2eVar = (y2e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        y2eVar.getClass();
        oe6 j = oyVar.j();
        me6 me6Var = j.b;
        me6Var.getClass();
        d2f d2fVar = y2eVar.B;
        vb4[] vb4VarArr = d2fVar == null ? null : d2fVar.b;
        if (vb4VarArr != null) {
            int length = vb4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    vb4Var = null;
                    break;
                }
                vb4Var = vb4VarArr[r11];
                if ("location_updates_with_callback".equals(vb4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (vb4Var != null && vb4Var.b() >= 1) {
                z = true;
                ivaVar = y2eVar.G;
                synchronized (ivaVar) {
                    try {
                        try {
                            m1e m1eVar2 = (m1e) y2eVar.G.get(me6Var);
                            if (m1eVar2 == null || z) {
                                m1eVar = new m1e(oyVar);
                                y2eVar.G.put(me6Var, m1eVar);
                            } else {
                                m1eVar2.U(j);
                                m1eVar = m1eVar2;
                                m1eVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(me6Var.a);
                            String str = me6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                fif fifVar = (fif) y2eVar.k();
                                if (m1eVar2 == null) {
                                    m1eVar2 = null;
                                }
                                jzd jzdVar = new jzd(null, taskCompletionSource);
                                Parcel R = fifVar.R();
                                int i = yvd.a;
                                R.writeInt(1);
                                int r = c9f.r(R, 20293);
                                c9f.q(R, 1, 4);
                                R.writeInt(2);
                                c9f.f(R, 2, m1eVar2);
                                c9f.f(R, 3, m1eVar);
                                c9f.l(R, 6, sb2);
                                c9f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                yvd.c(R, jzdVar);
                                fifVar.V(R, 88);
                                ivaVar2 = ivaVar;
                            } else {
                                fif fifVar2 = (fif) y2eVar.k();
                                int i2 = locationRequest.a;
                                ivaVar2 = ivaVar;
                                long j2 = locationRequest.b;
                                long j3 = locationRequest.c;
                                long j4 = locationRequest.d;
                                long j5 = locationRequest.e;
                                int i3 = locationRequest.f;
                                float f = locationRequest.h;
                                boolean z2 = locationRequest.n;
                                long j6 = locationRequest.r;
                                int i4 = locationRequest.s;
                                int i5 = locationRequest.w;
                                String str2 = locationRequest.x;
                                boolean z3 = locationRequest.y;
                                WorkSource workSource = locationRequest.E;
                                j2e j2eVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                r3e r3eVar = new r3e(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), j2eVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                e0e e0eVar = new e0e(taskCompletionSource, m1eVar);
                                int i6 = m1e.c;
                                IInterface queryLocalInterface = m1eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface qmfVar = queryLocalInterface instanceof hqf ? (hqf) queryLocalInterface : new qmf(m1eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = e0eVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface cxeVar = queryLocalInterface2 instanceof m7f ? (m7f) queryLocalInterface2 : new cxe(e0eVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = fifVar2.R();
                                int i7 = yvd.a;
                                R2.writeInt(1);
                                int r2 = c9f.r(R2, 20293);
                                c9f.q(R2, 1, 4);
                                R2.writeInt(1);
                                c9f.k(R2, 2, r3eVar, 0);
                                c9f.f(R2, 5, qmfVar.asBinder());
                                c9f.f(R2, 6, cxeVar.asBinder());
                                c9f.l(R2, 8, sb2);
                                c9f.s(R2, r2);
                                fifVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = ivaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        ivaVar = y2eVar.G;
        synchronized (ivaVar) {
        }
    }

    public final void A(lwe lweVar, int i, long j) {
        try {
            g0f g0fVar = (g0f) ((r0f) this.b).g();
            g0fVar.b();
            r0f.p((r0f) g0fVar.b, i);
            r0f r0fVar = (r0f) g0fVar.a();
            this.b = r0fVar;
            if (j != 0) {
                g0f g0fVar2 = (g0f) r0fVar.g();
                g0fVar2.b();
                r0f.r((r0f) g0fVar2.b, j);
                r0fVar = (r0f) g0fVar2.a();
            }
            O(lweVar, r0fVar);
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // sd2
    public final /* synthetic */ boolean A1(xa7 xa7Var) {
        return ds1.a(xa7Var);
    }

    @Override // sd2
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override // sd2
    public final zvb B2() {
        return null;
    }

    public final void C(lwe lweVar, long j, boolean z) {
        try {
            zve zveVar = (zve) lweVar.g();
            l2f l2fVar = (l2f) lweVar.o().g();
            l2fVar.b();
            l3f.n((l3f) l2fVar.b, z);
            zveVar.b();
            lwe.r((lwe) zveVar.b, (l3f) l2fVar.a());
            lwe lweVar2 = (lwe) zveVar.a();
            r0f r0fVar = (r0f) this.b;
            if (j != 0) {
                g0f g0fVar = (g0f) r0fVar.g();
                g0fVar.b();
                r0f.r((r0f) g0fVar.b, j);
                r0fVar = (r0f) g0fVar.a();
            }
            O(lweVar2, r0fVar);
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // nb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(float f, int i) {
        boolean z;
        mdd mddVar = (mdd) this.c;
        boolean z2 = true;
        if ((mddVar.c() == 0.0f && mddVar.s == 2) || mddVar.s == 3) {
            mddVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = mddVar.x;
            int i3 = mddVar.w;
            if (i2 != i3) {
                mddVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                mddVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        mddVar.a();
    }

    @Override // sd2
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // sd2
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public final void H(lwe lweVar, int i, long j, boolean z) {
        try {
            g0f g0fVar = (g0f) ((r0f) this.b).g();
            g0fVar.b();
            r0f.p((r0f) g0fVar.b, i);
            this.b = (r0f) g0fVar.a();
            zve zveVar = (zve) lweVar.g();
            l2f l2fVar = (l2f) lweVar.o().g();
            l2fVar.b();
            l3f.n((l3f) l2fVar.b, z);
            zveVar.b();
            lwe.r((lwe) zveVar.b, (l3f) l2fVar.a());
            lwe lweVar2 = (lwe) zveVar.a();
            r0f r0fVar = (r0f) this.b;
            if (j != 0) {
                g0f g0fVar2 = (g0f) r0fVar.g();
                g0fVar2.b();
                r0f.r((r0f) g0fVar2.b, j);
                r0fVar = (r0f) g0fVar2.a();
            }
            O(lweVar2, r0fVar);
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // sd2
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    public final void I(bze bzeVar) {
        try {
            r3f t = z3f.t();
            t.c((r0f) this.b);
            t.b();
            z3f.p((z3f) t.b, bzeVar);
            ((w41) this.c).r((z3f) t.a());
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // sd2
    public final int I0() {
        return 0;
    }

    @Override // sd2
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    public final void L(f5f f5fVar) {
        try {
            w41 w41Var = (w41) this.c;
            r3f t = z3f.t();
            t.c((r0f) this.b);
            t.b();
            z3f.r((z3f) t.b, f5fVar);
            w41Var.r((z3f) t.a());
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void M(u5f u5fVar) {
        if (u5fVar == null) {
            return;
        }
        try {
            r3f t = z3f.t();
            t.c((r0f) this.b);
            t.b();
            z3f.s((z3f) t.b, u5fVar);
            ((w41) this.c).r((z3f) t.a());
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // sd2
    public final boolean M1() {
        return false;
    }

    @Override // sd2
    public final boolean N0(long j) {
        return ((mtb) this.c).s;
    }

    public final void O(lwe lweVar, r0f r0fVar) {
        if (lweVar == null) {
            return;
        }
        try {
            r3f t = z3f.t();
            t.c(r0fVar);
            t.b();
            z3f.n((z3f) t.b, lweVar);
            ((w41) this.c).r((z3f) t.a());
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // sd2
    public final boolean P() {
        return false;
    }

    @Override // sd2
    public final boolean R() {
        return false;
    }

    public final void S(lxe lxeVar, r0f r0fVar) {
        try {
            r3f t = z3f.t();
            t.c(r0fVar);
            t.b();
            z3f.o((z3f) t.b, lxeVar);
            ((w41) this.c).r((z3f) t.a());
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // sd2
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override // sd2
    public final int W() {
        return 0;
    }

    @Override // sd2
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sd2
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override // sd2
    public final um8 Y1() {
        return null;
    }

    @Override // k64
    public final /* bridge */ /* synthetic */ k64 a(Class cls, cz7 cz7Var) {
        ((HashMap) this.b).put(cls, cz7Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override // sd2
    public final qw1 a0() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // oi9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 12:
                gid gidVar = new gid((ne4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                xhd xhdVar = (xhd) ((wid) obj).k();
                fp fpVar = (fp) this.c;
                Parcel c = xhdVar.c();
                lhd.c(c, gidVar);
                lhd.b(c, fpVar);
                xhdVar.d(c, 1);
                return;
            case 16:
                d(obj, obj2);
                return;
            default:
                iud iudVar = (iud) this.b;
                String str = (String) this.c;
                rwf rwfVar = (rwf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                z6f.j("Not connected to device", iudVar.G == 2);
                hmd hmdVar = (hmd) rwfVar.k();
                Parcel R = hmdVar.R();
                R.writeString(str);
                hmdVar.W(R, 5);
                synchronized (iudVar.t) {
                    if (iudVar.q != null) {
                        taskCompletionSource.setException(p1e.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        iudVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // sd2
    public final boolean b() {
        return false;
    }

    @Override // sd2
    public final boolean b2(long j) {
        return ((mtb) this.c).r;
    }

    @Override // hkd
    public final void c(Bitmap bitmap) {
        jgc jgcVar = (jgc) this.b;
        jgcVar.c = bitmap;
        ikf ikfVar = (ikf) this.c;
        ikfVar.l = jgcVar;
        ikfVar.b();
    }

    public final View e(int i, int i2, int i3, int i4) {
        x22 x22Var = (x22) this.c;
        vqc vqcVar = (vqc) this.b;
        int h0 = vqcVar.h0();
        int O0 = vqcVar.O0();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View C1 = vqcVar.C1(i);
            int L = vqcVar.L(C1);
            int U1 = vqcVar.U1(C1);
            x22Var.b = h0;
            x22Var.c = O0;
            x22Var.d = L;
            x22Var.e = U1;
            if (i3 != 0) {
                x22Var.a = i3;
                if (x22Var.a()) {
                    return C1;
                }
            }
            if (i4 != 0) {
                x22Var.a = i4;
                if (x22Var.a()) {
                    view = C1;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override // sd2
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override // jhb
    public final String f() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override // sd2
    public final boolean f0() {
        return false;
    }

    @Override // sd2
    public final boolean f2(xa7 xa7Var) {
        return true;
    }

    @Override // pod
    public final void g(String str, long j, int i, bod bodVar, long j2, long j3) {
        ((iod) this.c).g = null;
        pod podVar = (pod) this.b;
        if (podVar != null) {
            podVar.g(str, j, i, bodVar, j2, j3);
        }
    }

    @Override // sd2
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override // pod
    public final void h(String str, long j, long j2, long j3) {
        pod podVar = (pod) this.b;
        if (podVar != null) {
            podVar.h(str, j, j2, j3);
        }
    }

    @Override // mob
    public final /* synthetic */ cob i(int i, int i2, byte[] bArr) {
        return ms9.c(this, bArr, i2);
    }

    public final String j(String str) {
        String str2 = (String) this.c;
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override // sd2
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sd2
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    public final boolean k() {
        z0d z0dVar = (z0d) this.c;
        return z0dVar.R0 > 0.0f || z0dVar.v0();
    }

    @Override // sd2
    public final boolean k0() {
        return false;
    }

    @Override // sd2
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(dad.b(r11, r6)) == false) goto L58;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // mob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(byte[] bArr, int i, int i2, lob lobVar, ew2 ew2Var) {
        fad fadVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        bza bzaVar = this;
        p68 p68Var = (p68) bzaVar.b;
        p68Var.L(i + i2, bArr);
        p68Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            mad.d(p68Var);
            while (!TextUtils.isEmpty(p68Var.n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z = false;
                int i4 = -1;
                int i5 = 0;
                char c2 = 65535;
                while (true) {
                    ?? r9 = 1;
                    if (c2 == 65535) {
                        i5 = p68Var.b;
                        String n = p68Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        p68Var.N(i5);
                        if (c2 == 0) {
                            e3f.b(new ym9(arrayList2), lobVar, ew2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(p68Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    ei6.j("A style block was found after the first cue.");
                                    return;
                                }
                                p68Var.n(StandardCharsets.UTF_8);
                                dad dadVar = (dad) bzaVar.c;
                                p68 p68Var2 = dadVar.a;
                                StringBuilder sb2 = dadVar.b;
                                sb2.setLength(0);
                                int i6 = p68Var.b;
                                while (!TextUtils.isEmpty(p68Var.n(StandardCharsets.UTF_8))) {
                                }
                                p68Var2.L(p68Var.b, p68Var.a);
                                p68Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    dad.c(p68Var2);
                                    if (p68Var2.a() >= 5 && "::cue".equals(p68Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = p68Var2.b;
                                        String b = dad.b(p68Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                p68Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = p68Var2.b;
                                                int i9 = p68Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) p68Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = p68Var2.y((i8 - 1) - p68Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(dad.b(p68Var2, sb2))) {
                                                ead eadVar = new ead();
                                                eadVar.a = "";
                                                eadVar.b = "";
                                                eadVar.c = Collections.EMPTY_SET;
                                                eadVar.d = "";
                                                eadVar.e = str2;
                                                eadVar.g = z;
                                                eadVar.i = z;
                                                eadVar.j = i4;
                                                eadVar.k = i4;
                                                eadVar.l = i4;
                                                eadVar.m = i4;
                                                eadVar.n = i4;
                                                eadVar.p = i4;
                                                eadVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = dad.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            eadVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = gmc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        eadVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        eadVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        eadVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        a7f.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        eadVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = p68Var2.b;
                                                    str5 = dad.b(p68Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        p68Var2.N(i11);
                                                        dad.c(p68Var2);
                                                        String a = dad.a(p68Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(dad.b(p68Var2, sb2))) {
                                                            dad.c(p68Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = p68Var2.b;
                                                                    String b2 = dad.b(p68Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        p68Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = p68Var2.b;
                                                                String b3 = dad.b(p68Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        p68Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    eadVar.f = oo2.a(sb, true);
                                                                    eadVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        eadVar.h = oo2.a(sb, true);
                                                                        eadVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                eadVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                eadVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            eadVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                eadVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            eadVar.e = f2e.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    eadVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = dad.d.matcher(f2e.c(sb));
                                                                                if (matcher2.matches()) {
                                                                                    String group2 = matcher2.group(2);
                                                                                    group2.getClass();
                                                                                    switch (group2.hashCode()) {
                                                                                        case 37:
                                                                                            if (group2.equals("%")) {
                                                                                                c = 0;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3240:
                                                                                            if (group2.equals("em")) {
                                                                                                c = 1;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3592:
                                                                                            if (group2.equals("px")) {
                                                                                                c = 2;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                    c = 65535;
                                                                                    switch (c) {
                                                                                        case 0:
                                                                                            r0 = 1;
                                                                                            eadVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            eadVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            eadVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            irb.a();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    eadVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    zpd.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            eadVar.l = 1;
                                                                        }
                                                                        z4 = r0;
                                                                        z3 = z5;
                                                                        z = false;
                                                                    }
                                                                }
                                                                r0 = i3;
                                                                z4 = r0;
                                                                z3 = z5;
                                                                z = false;
                                                            }
                                                            r0 = 1;
                                                            z4 = r0;
                                                            z3 = z5;
                                                            z = false;
                                                        }
                                                    }
                                                    r0 = z4;
                                                    z4 = r0;
                                                    z3 = z5;
                                                    z = false;
                                                }
                                                boolean z7 = z4;
                                                if ("}".equals(str5)) {
                                                    arrayList3.add(eadVar);
                                                }
                                                r9 = z7;
                                                z = false;
                                                i4 = -1;
                                                str2 = null;
                                            }
                                        }
                                    }
                                    str = str2;
                                    if (str == null) {
                                    }
                                }
                            } else if (c2 == 3) {
                                Pattern pattern = kad.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = p68Var.n(charset);
                                if (n2 == null) {
                                    fadVar = null;
                                } else {
                                    Pattern pattern2 = kad.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        fadVar = kad.d(null, matcher3, p68Var, arrayList);
                                    } else {
                                        fadVar = null;
                                        String n3 = p68Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                fadVar = kad.d(n2.trim(), matcher4, p68Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (fadVar != null) {
                                    arrayList2.add(fadVar);
                                }
                            }
                            bzaVar = this;
                        }
                    }
                }
            }
        } catch (s68 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // sd2
    public final boolean m() {
        return true;
    }

    @Override // jhb
    public final Closeable n(MediaExtractor mediaExtractor) {
        khb khbVar = new khb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(khbVar);
        return khbVar;
    }

    public final boolean o(View view) {
        x22 x22Var = (x22) this.c;
        vqc vqcVar = (vqc) this.b;
        int h0 = vqcVar.h0();
        int O0 = vqcVar.O0();
        int L = vqcVar.L(view);
        int U1 = vqcVar.U1(view);
        x22Var.b = h0;
        x22Var.c = O0;
        x22Var.d = L;
        x22Var.e = U1;
        x22Var.a = 24579;
        return x22Var.a();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        ze1 ze1Var;
        yrd yrdVar = (yrd) this.b;
        ze1 ze1Var2 = (ze1) this.c;
        l27 l27Var = yrdVar.b;
        zk6 zk6Var = yrd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            zk6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(zk6Var.a, zk6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
                boolean z3 = !z && ze1Var2.y;
                if (l27Var != null || (ze1Var = yrdVar.c) == null) {
                }
                boolean z4 = ze1Var.w;
                boolean z5 = ze1Var.s;
                m27 m27Var = new m27();
                if (Build.VERSION.SDK_INT >= 30) {
                    m27Var.b = z3;
                    m27Var.d = z4;
                    m27Var.c = z5;
                }
                l27.i(new n27(m27Var));
                Log.i(zk6Var.a, zk6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(yrdVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    gtd gtdVar = yrdVar.e;
                    z6f.h(gtdVar);
                    frd frdVar = new frd(gtdVar);
                    l27.b();
                    l27.c().f = frdVar;
                    okf.a(qgf.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(zk6Var.a, zk6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
        if (z) {
        }
        if (l27Var != null) {
        }
    }

    @Override // mob
    public final int p() {
        return 1;
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        fsc fscVar = (fsc) this.c;
        edd i = jrc.i(view, eddVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = fscVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            edd b = jrc.b(fscVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final int s(Context context, w55 w55Var) {
        z6f.h(context);
        z6f.h(w55Var);
        int i = 0;
        if (!w55Var.v()) {
            return 0;
        }
        int i2 = w55Var.i();
        int v = v(i2);
        if (v != -1) {
            return v;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i3 = 0;
            while (true) {
                if (i3 >= sparseIntArray.size()) {
                    i = -1;
                    break;
                }
                int keyAt = sparseIntArray.keyAt(i3);
                if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                    break;
                }
                i3++;
            }
            if (i == -1) {
                i = ((c65) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        py9 py9Var = (py9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : py9Var.d(bundle).onSuccessTask(kr3.d, old.a);
    }

    @Override // sd2
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    public final int v(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        mdd mddVar = (mdd) this.c;
        mddVar.c.a(f);
        mddVar.d.a(f);
        mddVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override // sd2
    public final boolean w2(int i) {
        return false;
    }

    @Override // sd2
    public final String x(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (((mtb) this.c).r || !TextUtils.isEmpty(trim)) {
            return trim;
        }
        return null;
    }

    public final void y(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new bp(status));
            }
        }
    }

    @Override // sd2
    public final boolean y2(yd2 yd2Var, xa7 xa7Var) {
        return false;
    }

    public final void z(lwe lweVar) {
        try {
            O(lweVar, (r0f) this.b);
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // sd2
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sd2
    public final boolean z1() {
        return false;
    }

    @Override // sd2
    public final void D0() {
    }

    @Override // sd2
    public final void Q1() {
    }

    @Override // sd2
    public final void k1() {
    }

    @Override // sd2
    public final void q() {
    }

    @Override // mob
    public final void reset() {
    }

    @Override // sd2
    public final void s2() {
    }

    @Override // sd2
    public final void u() {
    }

    @Override // sd2
    public final void z2() {
    }

    @Override // sd2
    public final void E(yd2 yd2Var) {
    }

    @Override // sd2
    public final void E1(ua7 ua7Var) {
    }

    @Override // sd2
    public final void E2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void K(yd2 yd2Var) {
    }

    @Override // sd2
    public final void L1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void R0(yd2 yd2Var) {
    }

    @Override // sd2
    public final void W1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void Z(yd2 yd2Var) {
    }

    @Override // sd2
    public final void a1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void b0(xa7 xa7Var) {
    }

    @Override // sd2
    public final void d2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void e0(int i) {
    }

    @Override // sd2
    public final void f1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void l0(xa7 xa7Var) {
    }

    @Override // sd2
    public final void n0(String str) {
    }

    @Override // sd2
    public final void n1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void p1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void r(yd2 yd2Var) {
    }

    @Override // sd2
    public final void s1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void t0(yd2 yd2Var) {
    }

    @Override // sd2
    public final void t2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void y1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override // sd2
    public final void G1(yd2 yd2Var, int i) {
    }

    @Override // sd2
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override // sd2
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sd2
    public final void a2(String str, String str2) {
    }

    @Override // sd2
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sd2
    public final void c2(yd2 yd2Var, ec8 ec8Var) {
    }

    @Override // sd2
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // sd2
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override // sd2
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    public /* synthetic */ bza(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // sd2
    public final void B(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // sd2
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // sd2
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // sd2
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override // sd2
    public final void b1(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void q2(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // sd2
    public final void w1(yd2 yd2Var, float f, float f2) {
    }

    @Override // sd2
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    public /* synthetic */ bza(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public bza(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 27:
                this.c = new AtomicLong(-1L);
                this.b = new ne4(context, ne4.o, new gub("mlkit:vision"), z55.c);
                break;
            default:
                z6f.h(context);
                Resources resources = context.getResources();
                this.b = resources;
                this.c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
                break;
        }
    }

    public bza(Context context, r0f r0fVar) {
        this.a = (byte) 19;
        w41 w41Var = new w41((byte) 12);
        try {
            ifc.b(context);
            w41Var.c = ifc.a().c(c71.e).a("PLAY_BILLING_LIBRARY", new l64("proto"), new ild());
        } catch (Throwable unused) {
            w41Var.b = true;
        }
        this.c = w41Var;
        this.b = r0fVar;
    }

    public bza(IBinder iBinder) {
        this.a = (byte) 26;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new p2e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public bza(pxd pxdVar) {
        this.a = (byte) 24;
        this.c = new v7f();
        this.b = pxdVar;
        ohf.M3();
    }

    public bza(c65 c65Var) {
        this.a = (byte) 11;
        this.b = new SparseIntArray();
        z6f.h(c65Var);
        this.c = c65Var;
    }

    public /* synthetic */ bza(byte b, boolean z) {
        this.a = b;
    }

    public bza(int i) {
        this.a = (byte) 0;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public bza(vqc vqcVar) {
        this.a = (byte) 4;
        this.b = vqcVar;
        x22 x22Var = new x22();
        x22Var.a = 0;
        this.c = x22Var;
    }

    public bza(fsc fscVar) {
        this.a = (byte) 5;
        this.c = fscVar;
        this.b = new Rect();
    }

    @Override // sd2
    public final void C0(yd2 yd2Var, float f, float f2, boolean z) {
    }

    @Override // sd2
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sd2
    public final void d0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // sd2
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // sd2
    public final void N(yd2 yd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // sd2
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // sd2
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // sd2
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // sd2
    public final void I1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
