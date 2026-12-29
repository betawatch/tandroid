// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.media.MediaExtractor;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class uk9 implements wd6, vp9, wff, d79, ul0, rhb, id2, j8a, qr3, fpb, lc4, pj9, ifg, OnCompleteListener, dpg {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public uk9(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new r88();
                this.c = new x0g();
                break;
            case 17:
            default:
                this.b = new bu(0);
                this.c = new sp6();
                break;
            case 18:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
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
    private final void U(Object obj, Object obj2) {
        boolean z;
        qva qvaVar;
        esg esgVar;
        qva qvaVar2;
        tc4 tc4Var;
        cz czVar = (cz) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        qtg qtgVar = (qtg) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        qtgVar.getClass();
        ze6 j = czVar.j();
        xe6 xe6Var = j.b;
        xe6Var.getClass();
        ssh sshVar = qtgVar.B;
        tc4[] tc4VarArr = sshVar == null ? null : sshVar.b;
        if (tc4VarArr != null) {
            int length = tc4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    tc4Var = null;
                    break;
                }
                tc4Var = tc4VarArr[r11];
                if ("location_updates_with_callback".equals(tc4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (tc4Var != null && tc4Var.b() >= 1) {
                z = true;
                qvaVar = qtgVar.G;
                synchronized (qvaVar) {
                    try {
                        try {
                            esg esgVar2 = (esg) qtgVar.G.get(xe6Var);
                            if (esgVar2 == null || z) {
                                esgVar = new esg(czVar);
                                qtgVar.G.put(xe6Var, esgVar);
                            } else {
                                esgVar2.U(j);
                                esgVar = esgVar2;
                                esgVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(xe6Var.a);
                            String str = xe6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                u8i u8iVar = (u8i) qtgVar.k();
                                if (esgVar2 == null) {
                                    esgVar2 = null;
                                }
                                bqg bqgVar = new bqg(null, taskCompletionSource);
                                Parcel R = u8iVar.R();
                                int i = rmg.a;
                                R.writeInt(1);
                                int r = n0i.r(R, 20293);
                                n0i.q(R, 1, 4);
                                R.writeInt(2);
                                n0i.f(R, 2, esgVar2);
                                n0i.f(R, 3, esgVar);
                                n0i.l(R, 6, sb2);
                                n0i.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                rmg.c(R, bqgVar);
                                u8iVar.V(R, 88);
                                qvaVar2 = qvaVar;
                            } else {
                                u8i u8iVar2 = (u8i) qtgVar.k();
                                int i2 = locationRequest.a;
                                qvaVar2 = qvaVar;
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
                                WorkSource workSource = locationRequest.H;
                                atg atgVar = locationRequest.I;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                iug iugVar = new iug(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), atgVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                wqg wqgVar = new wqg(taskCompletionSource, esgVar);
                                int i6 = esg.c;
                                IInterface queryLocalInterface = esgVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface ediVar = queryLocalInterface instanceof vgi ? (vgi) queryLocalInterface : new edi(esgVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = wqgVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface rnhVar = queryLocalInterface2 instanceof byh ? (byh) queryLocalInterface2 : new rnh(wqgVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = u8iVar2.R();
                                int i7 = rmg.a;
                                R2.writeInt(1);
                                int r2 = n0i.r(R2, 20293);
                                n0i.q(R2, 1, 4);
                                R2.writeInt(1);
                                n0i.k(R2, 2, iugVar, 0);
                                n0i.f(R2, 5, ediVar.asBinder());
                                n0i.f(R2, 6, rnhVar.asBinder());
                                n0i.l(R2, 8, sb2);
                                n0i.s(R2, r2);
                                u8iVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = qvaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        qvaVar = qtgVar.G;
        synchronized (qvaVar) {
        }
    }

    @Override // id2
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        return false;
    }

    @Override // qr3
    public final void C(int i, String str) {
        ((sof) this.c).o((rr3) this.b, str, i);
    }

    @Override // id2
    public final boolean C0(long j) {
        return ((phe) this.c).s;
    }

    @Override // vp9
    public final void C1(wp9 wp9Var) {
        switch (this.a) {
            case 1:
                ((bp9) this.b).s();
                break;
        }
    }

    @Override // vp9
    public final void D(final wp9 wp9Var, final int i, final int i2) {
        yje z0;
        nr9 nr9Var;
        final yje textSelectionHelper;
        final int l;
        switch (this.a) {
            case 1:
                bp9 bp9Var = (bp9) this.b;
                if (!((cp9) this.c).d && i != i2 && (z0 = bp9Var.z0()) != null) {
                    if (!z0.w() || z0.W != bp9Var.E0()) {
                        wp9Var.post(new a11(this, wp9Var, i2, z0, bp9Var, i, (byte) 3));
                        break;
                    }
                }
                break;
            default:
                ov9 ov9Var = (ov9) this.c;
                if (!ov9Var.K && i != i2 && (nr9Var = ov9Var.I) != null && (textSelectionHelper = nr9Var.a.getTextSelectionHelper()) != null) {
                    if ((!textSelectionHelper.w() || textSelectionHelper.W != ov9Var) && (l = ov9Var.l(((rv9) this.b).b)) >= 0) {
                        ov9Var.post(new Runnable() { // from class: iv9
                            @Override // java.lang.Runnable
                            public final void run() {
                                ov9 ov9Var2 = (ov9) uk9.this.c;
                                wp9 wp9Var2 = wp9Var;
                                int length = wp9Var2.length();
                                int i3 = i2;
                                if (length < i3 || wp9Var2.getSelectionStart() == wp9Var2.getSelectionEnd() || !textSelectionHelper.i0(ov9Var2, l, i, i3)) {
                                    return;
                                }
                                ov9Var2.K = true;
                                wp9Var2.setSelection(i3);
                                ov9Var2.K = false;
                            }
                        });
                        break;
                    }
                }
                break;
        }
    }

    @Override // ul0
    public final we6 D0(byte[] bArr) {
        return e4.o(((ne) this.b).D0(bArr), new ew4(this, (byte) 2));
    }

    @Override // id2
    public final boolean E1() {
        return false;
    }

    public final ua9 F0(ci9 ci9Var, int i) {
        gif gifVar;
        ua9 ua9Var;
        bu buVar = (bu) this.b;
        int d = buVar.d(ci9Var);
        if (d >= 0 && (gifVar = (gif) buVar.i(d)) != null) {
            int i2 = gifVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                gifVar.a = i3;
                if (i == 4) {
                    ua9Var = gifVar.b;
                } else if (i == 8) {
                    ua9Var = gifVar.c;
                } else {
                    ej6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    buVar.g(d);
                    gifVar.a = 0;
                    gifVar.b = null;
                    gifVar.c = null;
                    gif.d.S(gifVar);
                }
                return ua9Var;
            }
        }
        return null;
    }

    @Override // vp9
    public final boolean F1(boolean z) {
        switch (this.a) {
            case 1:
                return false;
            default:
                return ((ov9) this.c).u((rv9) this.b, z);
        }
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        j4g j4gVar = (j4g) this.c;
        j4gVar.c.a(f);
        j4gVar.d.a(f);
        j4gVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override // qr3
    public final void I(String str) {
        rr3 rr3Var = (rr3) this.b;
        sof sofVar = (sof) this.c;
        if (rr3Var == sofVar.f) {
            sofVar.I(str);
        }
    }

    @Override // vp9
    public final void I0(CharSequence charSequence) {
        switch (this.a) {
            case 1:
                ((bp9) this.b).A0(charSequence);
                break;
            default:
                nr9 nr9Var = ((ov9) this.c).I;
                if (nr9Var != null && charSequence != null && charSequence.length() > 0) {
                    nr9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // id2
    public final boolean J() {
        return false;
    }

    public final void J0(ci9 ci9Var) {
        gif gifVar = (gif) ((bu) this.b).get(ci9Var);
        if (gifVar == null) {
            return;
        }
        gifVar.a &= -2;
    }

    @Override // wd6
    public final void K0() {
        ((vk9) this.b).g((wk9) this.c);
    }

    @Override // id2
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override // id2
    public final boolean L() {
        return false;
    }

    public final void L0(ci9 ci9Var) {
        bu buVar = (bu) this.b;
        sp6 sp6Var = (sp6) this.c;
        int m = sp6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (ci9Var == sp6Var.n(m)) {
                Object[] objArr = sp6Var.c;
                Object obj = objArr[m];
                Object obj2 = wgg.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    sp6Var.a = true;
                }
            } else {
                m--;
            }
        }
        gif gifVar = (gif) buVar.get(ci9Var);
        if (gifVar != null) {
            buVar.remove(ci9Var);
            gifVar.a = 0;
            gifVar.b = null;
            gifVar.c = null;
            gif.d.S(gifVar);
        }
    }

    @Override // vp9
    public final boolean M(wp9 wp9Var) {
        byte b = this.a;
        return false;
    }

    public final void M0(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new l3a((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 20));
        }
    }

    @Override // id2
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        return false;
    }

    @Override // id2
    public final int N() {
        return 0;
    }

    public final void N0(ahf ahfVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new jaf(this, ahfVar, (byte) 21));
        }
    }

    public final int O0(Context context, q75 q75Var) {
        ryh.h(context);
        ryh.h(q75Var);
        int i = 0;
        if (!q75Var.v()) {
            return 0;
        }
        int i2 = q75Var.i();
        int Q0 = Q0(i2);
        if (Q0 != -1) {
            return Q0;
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
                i = ((w75) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    @Override // id2
    public final int P(pd2 pd2Var) {
        return 0;
    }

    public final int Q0(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    @Override // id2
    public final hw1 R() {
        return null;
    }

    public final void R0(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new np(status));
            }
        }
    }

    @Override // id2
    public final go8 R1() {
        return null;
    }

    @Override // rhb
    public final Closeable T(MediaExtractor mediaExtractor) {
        shb shbVar = new shb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(shbVar);
        return shbVar;
    }

    @Override // id2
    public final boolean T1(long j) {
        return ((phe) this.c).r;
    }

    @Override // id2
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // lc4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V(float f, int i) {
        boolean z;
        j4g j4gVar = (j4g) this.c;
        boolean z2 = true;
        if ((j4gVar.c() == 0.0f && j4gVar.s == 2) || j4gVar.s == 3) {
            j4gVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = j4gVar.x;
            int i3 = j4gVar.w;
            if (i2 != i3) {
                j4gVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                j4gVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        j4gVar.a();
    }

    @Override // id2
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override // id2
    public final boolean X() {
        return false;
    }

    public final void X0(anh anhVar) {
        try {
            v1(anhVar, (grh) this.b);
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // id2
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override // id2
    public final CharacterStyle Y(pd2 pd2Var) {
        return null;
    }

    @Override // ul0
    public final we6 Z(c17 c17Var) {
        we6 Z = ((ne) this.b).Z(c17Var);
        if (Z == null) {
            return null;
        }
        return e4.o(Z, new ew4(this, (byte) 2));
    }

    public final void Z0(anh anhVar, int i, long j) {
        try {
            vqh vqhVar = (vqh) ((grh) this.b).g();
            vqhVar.b();
            grh.p((grh) vqhVar.b, i);
            grh grhVar = (grh) vqhVar.a();
            this.b = grhVar;
            if (j != 0) {
                vqh vqhVar2 = (vqh) grhVar.g();
                vqhVar2.b();
                grh.r((grh) vqhVar2.b, j);
                grhVar = (grh) vqhVar2.a();
            }
            v1(anhVar, grhVar);
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // id2
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    @Override // vp9
    public final void a(wp9 wp9Var) {
        switch (this.a) {
            case 1:
                ((bp9) this.b).a(wp9Var);
                break;
            default:
                nr9 nr9Var = ((ov9) this.c).I;
                if (nr9Var != null) {
                    fs9 fs9Var = nr9Var.a;
                    fs9Var.r4(wp9Var);
                    fs9Var.s3.L(wp9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // id2
    public final boolean a0() {
        return false;
    }

    @Override // id2
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pj9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 20:
                d9g d9gVar = new d9g((if4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                u8g u8gVar = (u8g) ((t9g) obj).k();
                rp rpVar = (rp) this.c;
                Parcel c = u8gVar.c();
                i8g.c(c, d9gVar);
                i8g.b(c, rpVar);
                u8gVar.d(c, 1);
                return;
            case 23:
                U(obj, obj2);
                return;
            default:
                alg algVar = (alg) this.b;
                String str = (String) this.c;
                fni fniVar = (fni) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                ryh.j("Not connected to device", algVar.G == 2);
                adg adgVar = (adg) fniVar.k();
                Parcel R = adgVar.R();
                R.writeString(str);
                adgVar.W(R, 5);
                synchronized (algVar.t) {
                    if (algVar.q != null) {
                        taskCompletionSource.setException(rsg.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        algVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // wd6
    public final void b() {
        ((vk9) this.b).b();
    }

    @Override // id2
    public final boolean c() {
        return false;
    }

    @Override // rhb
    public final boolean d() {
        return true;
    }

    @Override // j8a
    public final void e(r88 r88Var) {
        e5f e5fVar = (e5f) this.c;
        SparseArray sparseArray = e5fVar.h;
        pf1 pf1Var = (pf1) this.b;
        if (r88Var.A() != 0 || (r88Var.A() & 128) == 0) {
            return;
        }
        r88Var.O(6);
        int a = r88Var.a() / 4;
        for (int i = 0; i < a; i++) {
            r88Var.k(0, 4, pf1Var.b);
            pf1Var.l(0);
            int f = pf1Var.f(16);
            pf1Var.n(3);
            if (f == 0) {
                pf1Var.n(13);
            } else {
                int f2 = pf1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new k8a(new fs6(e5fVar, f2)));
                    e5fVar.n++;
                }
            }
        }
        if (e5fVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    public final void f0(ci9 ci9Var, ua9 ua9Var) {
        bu buVar = (bu) this.b;
        gif gifVar = (gif) buVar.get(ci9Var);
        if (gifVar == null) {
            gifVar = gif.a();
            buVar.put(ci9Var, gifVar);
        }
        gifVar.c = ua9Var;
        gifVar.a |= 8;
    }

    @Override // qr3
    public final void g(String str, String str2) {
        sof sofVar = (sof) this.c;
        rr3 rr3Var = (rr3) this.b;
        if (rr3Var != null && rr3Var == sofVar.K) {
            if (!str.isEmpty()) {
                sofVar.w(rr3Var, str);
            }
            ug4.b("VoiceLive: field: sent voice's last words in".concat(str2 != null ? " error=".concat(str2) : ""));
            sofVar.e(false);
            return;
        }
        if (!sofVar.Q) {
            if (rr3Var == sofVar.f) {
                sofVar.g(str, str2);
                return;
            }
            return;
        }
        if (rr3Var == sofVar.b0) {
            sofVar.b0 = null;
            if (!str.isEmpty()) {
                sofVar.w(rr3Var, str);
            }
            sofVar.c();
            ug4.b("VoiceLive: field: final words in (" + sofVar.S.size() + " words)");
            sofVar.p();
            return;
        }
        if (rr3Var != sofVar.f) {
            return;
        }
        ug4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            sofVar.w(rr3Var, str);
        }
        sofVar.f = null;
        if (p5i.a == sofVar) {
            p5i.a = null;
        }
        sofVar.d = null;
        sofVar.e = null;
        sofVar.c();
        sofVar.p();
    }

    @Override // id2
    public final boolean g2(int i) {
        return false;
    }

    @Override // e79
    public final Object get() {
        return new cla((bma) ((d79) this.b).get(), (bma) ((d79) this.c).get());
    }

    @Override // vp9
    public final boolean h() {
        switch (this.a) {
            case 1:
                return ((bp9) this.b).Z0();
            default:
                ov9 ov9Var = (ov9) this.c;
                nr9 nr9Var = ov9Var.I;
                if (nr9Var == null || ov9Var.a == null) {
                    return false;
                }
                return nr9Var.a.e5();
        }
    }

    @Override // id2
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    public final void h1(anh anhVar, long j, boolean z) {
        try {
            omh omhVar = (omh) anhVar.g();
            ath athVar = (ath) anhVar.o().g();
            athVar.b();
            auh.n((auh) athVar.b, z);
            omhVar.b();
            anh.r((anh) omhVar.b, (auh) athVar.a());
            anh anhVar2 = (anh) omhVar.a();
            grh grhVar = (grh) this.b;
            if (j != 0) {
                vqh vqhVar = (vqh) grhVar.g();
                vqhVar.b();
                grh.r((grh) vqhVar.b, j);
                grhVar = (grh) vqhVar.a();
            }
            v1(anhVar2, grhVar);
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // id2
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        return false;
    }

    @Override // qr3
    public final void i(String[] strArr, float[] fArr, int i) {
        rr3 rr3Var = (rr3) this.b;
        sof sofVar = (sof) this.c;
        if (rr3Var == sofVar.f) {
            String[] d = nq3.d(strArr, fArr, i);
            sofVar.P = d;
            vof vofVar = sofVar.h;
            if (vofVar != null) {
                vofVar.setDetected(d);
            }
            iof iofVar = sofVar.R;
            if (iofVar != null) {
                iofVar.setDetected(sofVar.P);
            }
        }
    }

    @Override // ifg
    public final void i0(String str, long j, int i, w2g w2gVar, long j2, long j3) {
        ((bfg) this.c).g = null;
        ifg ifgVar = (ifg) this.b;
        if (ifgVar != null) {
            ifgVar.i0(str, j, i, w2gVar, j2, j3);
        }
    }

    @Override // vp9
    public final void i1(Editable editable) {
        switch (this.a) {
            case 1:
                ((cp9) this.c).i();
                ((bp9) this.b).l1();
                break;
            default:
                ov9 ov9Var = (ov9) this.c;
                ikc ikcVar = ((rv9) this.b).b;
                if (ikcVar != null) {
                    dhe.d(ikcVar, editable);
                }
                ov9Var.w.requestLayout();
                nr9 nr9Var = ov9Var.I;
                if (nr9Var != null && ov9Var.a != null) {
                    nr9Var.a();
                    break;
                }
                break;
        }
    }

    @Override // id2
    public final boolean j() {
        return true;
    }

    @Override // qr3
    public final void k(float f) {
        rr3 rr3Var = (rr3) this.b;
        sof sofVar = (sof) this.c;
        if (rr3Var == sofVar.f) {
            sofVar.k(f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(x0g.b(r11, r6)) == false) goto L58;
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
    @Override // fpb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0(byte[] bArr, int i, int i2, epb epbVar, ov2 ov2Var) {
        z0g z0gVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        uk9 uk9Var = this;
        r88 r88Var = (r88) uk9Var.b;
        r88Var.L(i + i2, bArr);
        r88Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            g1g.d(r88Var);
            while (!TextUtils.isEmpty(r88Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = r88Var.b;
                        String n = r88Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        r88Var.N(i5);
                        if (c2 == 0) {
                            kuh.b(new cc7(arrayList2), epbVar, ov2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(r88Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    ej6.j("A style block was found after the first cue.");
                                    return;
                                }
                                r88Var.n(StandardCharsets.UTF_8);
                                x0g x0gVar = (x0g) uk9Var.c;
                                r88 r88Var2 = x0gVar.a;
                                StringBuilder sb2 = x0gVar.b;
                                sb2.setLength(0);
                                int i6 = r88Var.b;
                                while (!TextUtils.isEmpty(r88Var.n(StandardCharsets.UTF_8))) {
                                }
                                r88Var2.L(r88Var.b, r88Var.a);
                                r88Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    x0g.c(r88Var2);
                                    if (r88Var2.a() >= 5 && "::cue".equals(r88Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = r88Var2.b;
                                        String b = x0g.b(r88Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                r88Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = r88Var2.b;
                                                int i9 = r88Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) r88Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = r88Var2.y((i8 - 1) - r88Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(x0g.b(r88Var2, sb2))) {
                                                y0g y0gVar = new y0g();
                                                y0gVar.a = "";
                                                y0gVar.b = "";
                                                y0gVar.c = Collections.EMPTY_SET;
                                                y0gVar.d = "";
                                                y0gVar.e = str2;
                                                y0gVar.g = z;
                                                y0gVar.i = z;
                                                y0gVar.j = i4;
                                                y0gVar.k = i4;
                                                y0gVar.l = i4;
                                                y0gVar.m = i4;
                                                y0gVar.n = i4;
                                                y0gVar.p = i4;
                                                y0gVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = x0g.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            y0gVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = lbf.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        y0gVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        y0gVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        y0gVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        wyh.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        y0gVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = r88Var2.b;
                                                    str5 = x0g.b(r88Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        r88Var2.N(i11);
                                                        x0g.c(r88Var2);
                                                        String a = x0g.a(r88Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(x0g.b(r88Var2, sb2))) {
                                                            x0g.c(r88Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = r88Var2.b;
                                                                    String b2 = x0g.b(r88Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        r88Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = r88Var2.b;
                                                                String b3 = x0g.b(r88Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        r88Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    y0gVar.f = yn2.a(sb, true);
                                                                    y0gVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        y0gVar.h = yn2.a(sb, true);
                                                                        y0gVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                y0gVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                y0gVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            y0gVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                y0gVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            y0gVar.e = aug.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    y0gVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = x0g.d.matcher(aug.c(sb));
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
                                                                                            y0gVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            y0gVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            y0gVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            rfe.a();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    y0gVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    tgg.g("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            y0gVar.l = 1;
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
                                                    arrayList3.add(y0gVar);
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
                                Pattern pattern = e1g.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = r88Var.n(charset);
                                if (n2 == null) {
                                    z0gVar = null;
                                } else {
                                    Pattern pattern2 = e1g.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        z0gVar = e1g.d(null, matcher3, r88Var, arrayList);
                                    } else {
                                        z0gVar = null;
                                        String n3 = r88Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                z0gVar = e1g.d(n2.trim(), matcher4, r88Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (z0gVar != null) {
                                    arrayList2.add(z0gVar);
                                }
                            }
                            uk9Var = this;
                        }
                    }
                }
            }
        } catch (u88 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // id2
    public final zje k2() {
        return null;
    }

    @Override // qr3
    public final void l(String str) {
        ((sof) this.c).o((rr3) this.b, str, -1);
    }

    public final void l1(anh anhVar, int i, long j, boolean z) {
        try {
            vqh vqhVar = (vqh) ((grh) this.b).g();
            vqhVar.b();
            grh.p((grh) vqhVar.b, i);
            this.b = (grh) vqhVar.a();
            omh omhVar = (omh) anhVar.g();
            ath athVar = (ath) anhVar.o().g();
            athVar.b();
            auh.n((auh) athVar.b, z);
            omhVar.b();
            anh.r((anh) omhVar.b, (auh) athVar.a());
            anh anhVar2 = (anh) omhVar.a();
            grh grhVar = (grh) this.b;
            if (j != 0) {
                vqh vqhVar2 = (vqh) grhVar.g();
                vqhVar2.b();
                grh.r((grh) vqhVar2.b, j);
                grhVar = (grh) vqhVar2.a();
            }
            v1(anhVar2, grhVar);
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // rhb
    public final String m() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override // fpb
    public final int m0() {
        return 1;
    }

    @Override // id2
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        return false;
    }

    public final wy n0(ky3 ky3Var, Looper looper, vy vyVar, uy uyVar) {
        if (ky3.d(ky3Var.a)) {
            return new dia((fia) this.c, ky3Var.d);
        }
        kc3 kc3Var = (kc3) this.b;
        u07 u07Var = ky3Var.a;
        Context context = kc3Var.a;
        String a = l4i.a(context, u07Var);
        if (a != null && xn7.k(a)) {
            p07 p07Var = u07Var.b;
            p07Var.getClass();
            if (p07Var.h != -9223372036854775807L) {
                kf4 kf4Var = kc3Var.e;
                if (kf4Var == null) {
                    kf4Var = new kf4((Object) context, (Object) kc3Var.c, (byte) 9);
                    kc3Var.e = kf4Var;
                }
                return new ws5((Context) kf4Var.b, ky3Var, vyVar, (k93) kf4Var.c, uyVar.b);
            }
        }
        r94 r94Var = kc3Var.f;
        if (r94Var == null) {
            r94Var = new r94(context, kc3Var.b, kc3Var.d);
            kc3Var.f = r94Var;
        }
        Context context2 = r94Var.a;
        ky3Var.getClass();
        ud3 ud3Var = new ud3();
        synchronized (ud3Var) {
        }
        ud3Var.b();
        bf3 bf3Var = new bf3(context2, ud3Var);
        bf3Var.d = true;
        e43 e43Var = r94Var.b;
        int i = uyVar.a;
        xf3 xf3Var = r94Var.c;
        LogSessionId logSessionId = r94Var.d;
        we3 we3Var = (we3) r94Var.e.get();
        ua0 ua0Var = new ua0();
        ua0Var.c = context2;
        ua0Var.d = ky3Var;
        d57 d57Var = new d57((Object) e43Var, (byte) 16);
        ua0Var.e = d57Var;
        ua0Var.g = bf3Var;
        cg3 cg3Var = xf3Var.a;
        hg3 hg3Var = new hg3(context2);
        hg3Var.m(cg3Var);
        p94 p94Var = new p94(context2, new t94(ky3Var, d57Var, i, vyVar, logSessionId));
        wyh.q(!p94Var.A);
        p94Var.d = new ze3(bf3Var, (byte) 2);
        p94Var.d(hg3Var);
        p94Var.c(we3Var);
        wyh.q(!p94Var.A);
        looper.getClass();
        p94Var.i = looper;
        wyh.q(!p94Var.A);
        p94Var.v = ConnectionsManager.DEFAULT_DATACENTER_ID;
        wyh.q(!p94Var.A);
        p94Var.w = ConnectionsManager.DEFAULT_DATACENTER_ID;
        wyh.q(!p94Var.A);
        p94Var.x = ConnectionsManager.DEFAULT_DATACENTER_ID;
        wyh.q(!p94Var.A);
        p94Var.z = false;
        p94Var.b();
        fa4 a2 = p94Var.a();
        ua0Var.f = a2;
        a2.m.a(new s94(ua0Var, vyVar, (byte) 0));
        ua0Var.a = (byte) 0;
        ua0Var.b = -9223372036854775807L;
        return ua0Var;
    }

    @Override // id2
    public final boolean n1() {
        return false;
    }

    public final void o0(ub3 ub3Var) {
        synchronized (ub3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new kgf(this, ub3Var, (byte) 1));
        }
    }

    @Override // id2
    public final /* synthetic */ boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        cf1 cf1Var;
        oig oigVar = (oig) this.b;
        cf1 cf1Var2 = (cf1) this.c;
        x37 x37Var = oigVar.b;
        zl6 zl6Var = oig.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            zl6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(zl6Var.a, zl6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(cf1Var2.y)));
                boolean z3 = !z && cf1Var2.y;
                if (x37Var != null || (cf1Var = oigVar.c) == null) {
                }
                boolean z4 = cf1Var.w;
                boolean z5 = cf1Var.s;
                y37 y37Var = new y37();
                if (Build.VERSION.SDK_INT >= 30) {
                    y37Var.b = z3;
                    y37Var.d = z4;
                    y37Var.c = z5;
                }
                x37.i(new z37(y37Var));
                Log.i(zl6Var.a, zl6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(oigVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    xjg xjgVar = oigVar.e;
                    ryh.h(xjgVar);
                    xhg xhgVar = new xhg(xjgVar);
                    x37.b();
                    x37.c().f = xhgVar;
                    dbi.a(f7i.f0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(zl6Var.a, zl6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(cf1Var2.y)));
        if (z) {
        }
        if (x37Var != null) {
        }
    }

    @Override // wff
    public final void onError(yff yffVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.d0;
        if (i <= 0) {
            ug4.g(exc, true);
        } else {
            secretMediaViewer.d0 = i - 1;
            nm.i3(new po9(this, (File) this.b, (byte) 29), 100L);
        }
    }

    @Override // wff
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (secretMediaViewer.e0) {
            return;
        }
        secretMediaViewer.e0 = true;
        secretMediaViewer.e.invalidate();
    }

    @Override // wff
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        u7a u7aVar = secretMediaViewer.k1;
        if (secretMediaViewer.H == null || secretMediaViewer.j0 == null) {
            return;
        }
        nm.r(u7aVar);
        nm.h3(u7aVar);
        if (i == 4 || i == 1) {
            try {
                secretMediaViewer.b.getWindow().clearFlags(128);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } else {
            try {
                secretMediaViewer.b.getWindow().addFlags(128);
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
        if (i == 3 && secretMediaViewer.x.getVisibility() != 0) {
            secretMediaViewer.x.setVisibility(0);
        }
        if (secretMediaViewer.H.c0() && i != 4) {
            if (secretMediaViewer.I) {
                return;
            }
            secretMediaViewer.I = true;
        } else if (secretMediaViewer.I) {
            secretMediaViewer.I = false;
            if (i == 4) {
                secretMediaViewer.L = true;
                if (secretMediaViewer.M) {
                    secretMediaViewer.c(true, !secretMediaViewer.s1);
                } else {
                    secretMediaViewer.H.p0(0L, false);
                    secretMediaViewer.H.g0();
                }
            }
        }
    }

    @Override // wff
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // wff
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        ry ryVar = ((SecretMediaViewer) this.c).x;
        if (ryVar != null) {
            ryVar.a(i2 == 0 ? 1.0f : (i * f) / i2, 0);
        }
    }

    @Override // vp9
    public final boolean p0(wp9 wp9Var) {
        byte b = this.a;
        return false;
    }

    @Override // id2
    public final boolean p1(pd2 pd2Var, int i) {
        return false;
    }

    @Override // fpb
    public final /* synthetic */ vob q(int i, int i2, byte[] bArr) {
        return mob.e(this, bArr, i2);
    }

    @Override // vp9
    public final void q0() {
        byte b = this.a;
    }

    public final void q1(qph qphVar) {
        try {
            guh t = puh.t();
            t.c((grh) this.b);
            t.b();
            puh.p((puh) t.b, qphVar);
            ((f51) this.c).u((puh) t.a());
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void r1(uvh uvhVar) {
        try {
            f51 f51Var = (f51) this.c;
            guh t = puh.t();
            t.c((grh) this.b);
            t.b();
            puh.r((puh) t.b, uvhVar);
            f51Var.u((puh) t.a());
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // wd6
    public final boolean s() {
        return false;
    }

    public final String t0(String str) {
        String str2 = (String) this.c;
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final void u1(jwh jwhVar) {
        if (jwhVar == null) {
            return;
        }
        try {
            guh t = puh.t();
            t.c((grh) this.b);
            t.b();
            puh.s((puh) t.b, jwhVar);
            ((f51) this.c).u((puh) t.a());
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // ifg
    public final void v(String str, long j, long j2, long j3) {
        ifg ifgVar = (ifg) this.b;
        if (ifgVar != null) {
            ifgVar.v(str, j, j2, j3);
        }
    }

    @Override // id2
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final void v1(anh anhVar, grh grhVar) {
        if (anhVar == null) {
            return;
        }
        try {
            guh t = puh.t();
            t.c(grhVar);
            t.b();
            puh.n((puh) t.b, anhVar);
            ((f51) this.c).u((puh) t.a());
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // id2
    public final String w(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (((phe) this.c).r || !TextUtils.isEmpty(trim)) {
            return trim;
        }
        return null;
    }

    public final void w1(aoh aohVar, grh grhVar) {
        try {
            guh t = puh.t();
            t.c(grhVar);
            t.b();
            puh.o((puh) t.b, aohVar);
            ((f51) this.c).u((puh) t.a());
        } catch (Throwable th) {
            xmg.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // vp9
    public final void x(int i, int i2) {
        uq9 uq9Var;
        switch (this.a) {
            case 1:
                ((bp9) this.b).h1(i, i2);
                break;
            default:
                ov9 ov9Var = (ov9) this.c;
                nr9 nr9Var = ov9Var.I;
                if (nr9Var != null && ov9Var.a != null && (uq9Var = nr9Var.a.U3) != null) {
                    uq9Var.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // id2
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override // wd6
    public final boolean y(float f) {
        return false;
    }

    @Override // id2
    public final int y0() {
        return 0;
    }

    public final boolean z0() {
        wrf wrfVar = (wrf) this.c;
        return wrfVar.U0 > 0.0f || wrfVar.C0();
    }

    @Override // id2
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    @Override // wff
    public final void onRenderedFirstFrame(al alVar) {
    }

    private final void A0() {
    }

    private final void B0() {
    }

    @Override // wd6
    public final void B() {
    }

    @Override // id2
    public final void J1() {
    }

    @Override // id2
    public final void b1() {
    }

    @Override // id2
    public final void d2() {
    }

    @Override // id2
    public final void i2() {
    }

    @Override // id2
    public final void n() {
    }

    @Override // fpb
    public final void reset() {
    }

    @Override // id2
    public final void s0() {
    }

    @Override // id2
    public final void t() {
    }

    private final void E0(wp9 wp9Var) {
    }

    @Override // id2
    public final void A(pd2 pd2Var) {
    }

    @Override // id2
    public final void D1(pd2 pd2Var) {
    }

    @Override // id2
    public final void F(pd2 pd2Var) {
    }

    @Override // id2
    public final void H0(pd2 pd2Var) {
    }

    @Override // id2
    public final void O(pd2 pd2Var) {
    }

    @Override // id2
    public final void P1(pd2 pd2Var) {
    }

    @Override // id2
    public final void Q(pd2 pd2Var) {
    }

    @Override // id2
    public final void Q1(pd2 pd2Var) {
    }

    @Override // id2
    public final void S(dc7 dc7Var) {
    }

    @Override // id2
    public final void S0(pd2 pd2Var) {
    }

    @Override // id2
    public final void V1(pd2 pd2Var) {
    }

    @Override // id2
    public final void W(int i) {
    }

    @Override // id2
    public final void Y0(pd2 pd2Var) {
    }

    @Override // id2
    public final void c0(dc7 dc7Var) {
    }

    @Override // id2
    public final void c1(pd2 pd2Var) {
    }

    @Override // id2
    public final void d0(String str) {
    }

    @Override // id2
    public final void e1(pd2 pd2Var) {
    }

    @Override // id2
    public final void e2(pd2 pd2Var) {
    }

    @Override // id2
    public final void f1(pd2 pd2Var) {
    }

    @Override // id2
    public final void g0(pd2 pd2Var) {
    }

    @Override // id2
    public final void k1(pd2 pd2Var) {
    }

    @Override // id2
    public final void l2(pd2 pd2Var) {
    }

    @Override // wd6
    public final void o(boolean z) {
    }

    @Override // wff
    public final void onSeekFinished(al alVar) {
    }

    @Override // wff
    public final void onSeekStarted(al alVar) {
    }

    @Override // wff
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // id2
    public final void p(pd2 pd2Var) {
    }

    @Override // id2
    public final void t1(zb7 zb7Var) {
    }

    @Override // id2
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override // id2
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override // id2
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // id2
    public final void S1(String str, String str2) {
    }

    @Override // id2
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // id2
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override // id2
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // id2
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override // id2
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override // id2
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override // id2
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override // id2
    public final void x1(pd2 pd2Var, int i) {
    }

    public /* synthetic */ uk9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ uk9(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public uk9(Context context) {
        this.a = (byte) 9;
        ryh.h(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public uk9(Context context, grh grhVar) {
        this.a = (byte) 26;
        f51 f51Var = new f51((byte) 17);
        try {
            h4f.b(context);
            f51Var.c = h4f.a().c(k71.e).a("PLAY_BILLING_LIBRARY", new w64("proto"), new klf());
        } catch (Throwable unused) {
            f51Var.b = true;
        }
        this.c = f51Var;
        this.b = grhVar;
    }

    @Override // id2
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // id2
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // id2
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override // id2
    public final void T0(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void b2(pd2 pd2Var, float f, float f2) {
    }

    @Override // j8a
    public final void f(bre breVar, zb4 zb4Var, g5f g5fVar) {
    }

    @Override // id2
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override // id2
    public final void j1(pd2 pd2Var, float f, float f2) {
    }

    @Override // id2
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override // id2
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override // id2
    public final void z(pd2 pd2Var, float f, float f2) {
    }

    public uk9(w75 w75Var) {
        this.a = (byte) 19;
        this.b = new SparseIntArray();
        ryh.h(w75Var);
        this.c = w75Var;
    }

    public /* synthetic */ uk9(byte b, boolean z) {
        this.a = b;
    }

    public uk9(int i) {
        this.a = (byte) 7;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public uk9(Handler handler, lgf lgfVar) {
        this.a = (byte) 12;
        if (lgfVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = lgfVar;
    }

    public uk9(sof sofVar) {
        this.a = (byte) 14;
        this.c = sofVar;
    }

    public uk9(e5f e5fVar) {
        this.a = (byte) 11;
        this.c = e5fVar;
        this.b = new pf1(4, new byte[4]);
    }

    @Override // id2
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override // id2
    public final void W1(pd2 pd2Var, k2d k2dVar, float f, float f2) {
    }

    @Override // id2
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // id2
    public final void r0(pd2 pd2Var, float f, float f2, boolean z) {
    }

    @Override // id2
    public final void H(pd2 pd2Var, int i, float f, float f2, boolean z) {
    }

    @Override // id2
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // id2
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // id2
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f, float f2, boolean z) {
    }

    @Override // id2
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
