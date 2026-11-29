// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ha9 implements wjc, zh9, fl9, ui9, j94, gic, jy9, m1a, jp5, iw4, e9, b98, kc9, OnSuccessListener, r9 {
    public final /* synthetic */ byte a;
    public Object b;

    public ha9(Context context) {
        boolean isEmpty;
        this.a = (byte) 15;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    isEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (isEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                j();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    @Override // wjc
    public final int A() {
        return ((ia9) this.b).F();
    }

    @Override // j94
    public final void B() {
        ((j94) this.b).B();
    }

    @Override // zh9
    public final void B1() {
        switch (this.a) {
            case 2:
                bl9 bl9Var = ((qh9) this.b).P;
                if (bl9Var != null) {
                    hl9 hl9Var = bl9Var.a;
                    uj9 uj9Var = hl9Var.R3;
                    if (uj9Var != null) {
                        uj9Var.g();
                    }
                    hl9Var.p3.onContentChanged();
                    break;
                }
                break;
            default:
                al9 al9Var = ((em9) this.b).O;
                if (al9Var != null) {
                    hl9 hl9Var2 = al9Var.a;
                    uj9 uj9Var2 = hl9Var2.R3;
                    if (uj9Var2 != null) {
                        uj9Var2.g();
                    }
                    hl9Var2.p3.onContentChanged();
                    break;
                }
                break;
        }
    }

    public final void C(gq9 gq9Var) {
        ds2 ds2Var = (ds2) this.b;
        ds2Var.a = gq9Var;
        Iterator it = ((LinkedList) ds2Var.b).iterator();
        while (it.hasNext()) {
            ((dad) it.next()).b();
        }
        ((LinkedList) ds2Var.b).clear();
    }

    @Override // jy9
    public final boolean C1(int i) {
        return i == ((aha) this.b).r;
    }

    @Override // jy9
    public final zj6 D0() {
        return null;
    }

    @Override // ui9
    public final boolean E(vi9 vi9Var) {
        return false;
    }

    @Override // zh9
    public final cpb E0() {
        switch (this.a) {
            case 2:
                bl9 bl9Var = ((qh9) this.b).P;
                if (bl9Var != null) {
                    return bl9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                al9 al9Var = ((em9) this.b).O;
                if (al9Var != null) {
                    return al9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // fl9
    public final void H(gl9 gl9Var, View view) {
        qj9 qj9Var = (qj9) this.b;
        bw5 I = bw5.I(qj9Var, view);
        I.W = true;
        qj9Var.getParentActivity();
        qj9Var.getResourceProvider();
        qj9Var.y0 = ul9.b(I, qj9Var, gl9Var, false);
    }

    @Override // wjc
    public final int I() {
        ia9 ia9Var = (ia9) this.b;
        return ia9Var.n - ia9Var.B();
    }

    @Override // fl9
    public final void J() {
        qj9 qj9Var = (qj9) this.b;
        qj9Var.z0(false, true);
        int i = qj9Var.J0;
        qj9Var.C0(i != 2 ? i : 0, true);
    }

    @Override // ui9
    public final void K(CharSequence charSequence) {
        pk9 pk9Var = ((po9) this.b).F;
        if (pk9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        pk9Var.a.w4(charSequence.toString());
    }

    @Override // fl9
    public final bw5 L(View view) {
        return bw5.I((qj9) this.b, view);
    }

    @Override // zh9
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 2:
                bl9 bl9Var = ((qh9) this.b).P;
                if (bl9Var != null && charSequence != null && charSequence.length() > 0) {
                    bl9Var.a.w4(charSequence.toString());
                    break;
                }
                break;
            default:
                al9 al9Var = ((em9) this.b).O;
                if (al9Var != null && charSequence != null && charSequence.length() > 0) {
                    al9Var.a.w4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // ui9
    public final void M(Editable editable) {
        po9 po9Var = (po9) this.b;
        ml0 ml0Var = po9Var.a;
        if (ml0Var != null) {
            ml0Var.s = true;
            ml0Var.r = po9Var.r.r2;
        }
        po9Var.w();
        pk9 pk9Var = po9Var.F;
        if (pk9Var == null || po9Var.a == null) {
            return;
        }
        pk9Var.a();
    }

    @Override // fl9
    public final void N() {
        qj9 qj9Var = (qj9) this.b;
        qj9Var.E0();
        kj3 kj3Var = qj9Var.z0;
        if (kj3Var == null) {
            return;
        }
        kj3Var.setLocked(qj9Var.j0());
    }

    public final void O(int i, Object obj, bje bjeVar) {
        c4e c4eVar = (c4e) this.b;
        c4eVar.m(i, 3);
        bjeVar.e((szd) obj, c4eVar.a);
        c4eVar.m(i, 4);
    }

    @Override // wjc
    public final View Q(int i) {
        return ((ia9) this.b).q(i);
    }

    @Override // fl9
    public final void R(el9 el9Var, View view) {
        qj9 qj9Var = (qj9) this.b;
        bw5 I = bw5.I(qj9Var, view);
        I.W = true;
        qj9Var.y0 = ul9.c(I, qj9Var, qj9Var.getParentActivity(), qj9Var.getResourceProvider(), el9Var, false);
    }

    @Override // ui9
    public final boolean S(boolean z) {
        return false;
    }

    @Override // zh9
    public final bpb S0() {
        switch (this.a) {
            case 2:
                return (qh9) this.b;
            default:
                return (em9) this.b;
        }
    }

    public final void T(int i, Object obj, bje bjeVar) {
        szd szdVar = (szd) obj;
        c4e c4eVar = (c4e) this.b;
        c4eVar.o((i << 3) | 2);
        c4eVar.o(szdVar.b(bjeVar));
        bjeVar.e(szdVar, c4eVar.a);
    }

    @Override // wjc
    public final int U(View view) {
        return ia9.v(view) + ((ViewGroup.MarginLayoutParams) ((ja9) view.getLayoutParams())).bottomMargin;
    }

    @Override // b98
    public final Object V(ch9 ch9Var) {
        mv9 mv9Var = (mv9) this.b;
        mv9Var.a = ch9Var;
        return mv9Var;
    }

    @Override // zh9
    public final ml0 Y0() {
        switch (this.a) {
            case 2:
                return ((qh9) this.b).a;
            default:
                return ((em9) this.b).a;
        }
    }

    @Override // fl9
    public final boolean a(float f) {
        qj9 qj9Var = (qj9) this.b;
        FrameLayout frameLayout = qj9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        qj9Var.z0(z, true);
        return z;
    }

    @Override // jy9
    public final zj6 a1() {
        return null;
    }

    @Override // kc9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 24:
                pbd pbdVar = new pbd((TaskCompletionSource) obj2);
                mcd mcdVar = (mcd) ((sbd) obj).k();
                ii0 ii0Var = (ii0) this.b;
                Parcel e = mcdVar.e();
                int i = xbd.a;
                e.writeStrongBinder(pbdVar);
                xbd.c(e, ii0Var);
                mcdVar.f(e, 1);
                break;
            default:
                q64 q64Var = (q64) this.b;
                sue sueVar = new sue((TaskCompletionSource) obj2, (byte) 0);
                p6e p6eVar = (p6e) ((z7f) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = yod.a;
                obtain.writeStrongBinder(sueVar);
                obtain.writeInt(1);
                q64Var.writeToParcel(obtain, 0);
                p6eVar.a(obtain, 2);
                break;
        }
    }

    @Override // fl9
    public final void b(cp9 cp9Var, String str) {
        qj9 qj9Var = (qj9) this.b;
        ds2 ds2Var = qj9Var.A0;
        if (ds2Var == null) {
            ds2Var = new ds2(new y89((Object) this, (byte) 5), qj9Var.getResourceProvider());
            qj9Var.A0 = ds2Var;
        }
        ds2Var.x(cp9Var, str);
    }

    @Override // r9
    public final void c(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = xod.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            xod.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // fl9
    public final void d(int i) {
        ((qj9) this.b).q0(74, i);
    }

    @Override // zh9
    public final boolean d1() {
        switch (this.a) {
            case 2:
                bl9 bl9Var = ((qh9) this.b).P;
                if (bl9Var != null && bl9Var.a.X4()) {
                    break;
                }
                break;
            default:
                al9 al9Var = ((em9) this.b).O;
                if (al9Var != null && al9Var.a.X4()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // zh9, ui9
    public final void e(vi9 vi9Var) {
        switch (this.a) {
            case 2:
                bl9 bl9Var = ((qh9) this.b).P;
                if (bl9Var != null) {
                    hl9 hl9Var = bl9Var.a;
                    hl9Var.k4(vi9Var);
                    hl9Var.p3.k(vi9Var, true);
                    break;
                }
                break;
            case 3:
            default:
                pk9 pk9Var = ((po9) this.b).F;
                if (pk9Var != null) {
                    hl9 hl9Var2 = pk9Var.a;
                    hl9Var2.k4(vi9Var);
                    hl9Var2.p3.k(vi9Var, true);
                    break;
                }
                break;
            case 4:
                al9 al9Var = ((em9) this.b).O;
                if (al9Var != null) {
                    hl9 hl9Var3 = al9Var.a;
                    hl9Var3.k4(vi9Var);
                    hl9Var3.p3.k(vi9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // j94
    public final y4c e0(int i, int i2) {
        y4c e0 = ((j94) this.b).e0(i, i2);
        return i2 != 1 ? e0 : new fu9(e0);
    }

    @Override // fl9
    public final void f() {
        qj9 qj9Var = (qj9) this.b;
        vk9 vk9Var = qj9Var.Q.v3;
        qj9Var.C0((vk9Var != null && vk9Var.w() && qj9Var.Q.G4()) ? 1 : 0, true);
        qj9Var.D0();
        qj9Var.B0();
    }

    @Override // zh9
    public final void f2() {
        switch (this.a) {
            case 2:
                bl9 bl9Var = ((qh9) this.b).P;
                if (bl9Var != null) {
                    bl9Var.a.Y3();
                    break;
                }
                break;
            default:
                al9 al9Var = ((em9) this.b).O;
                if (al9Var != null) {
                    al9Var.a.Y3();
                    break;
                }
                break;
        }
    }

    public final void g(bc9 bc9Var) {
        for (int i = 0; i < bc9Var.d; i++) {
            ((HashSet) this.b).add(new aca(((Integer) bc9Var.get(i)).intValue()));
        }
    }

    @Override // m1a
    public final CharSequence getContentDescription() {
        lfc lfcVar;
        xpa xpaVar = (xpa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(xpaVar.s)) {
                sb.append(xpaVar.s);
            }
            wpa wpaVar = xpaVar.r;
            if (wpaVar != null && (lfcVar = wpaVar.e) != null) {
                CharSequence charSequence = (CharSequence) lfcVar.i(0, Integer.valueOf(xpaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) xpaVar.r.e.i(-1, Integer.valueOf(xpaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) xpaVar.r.e.i(1, Integer.valueOf(xpaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            fd4.g(th, true);
            return xpaVar.s;
        }
    }

    @Override // ui9
    public final boolean h() {
        po9 po9Var = (po9) this.b;
        pk9 pk9Var = po9Var.F;
        if (pk9Var == null || po9Var.a == null) {
            return false;
        }
        return pk9Var.a.X4();
    }

    @Override // fl9
    public final void i() {
        qj9 qj9Var = (qj9) this.b;
        qj9Var.J0 = qj9Var.L0;
        qj9Var.z0(false, false);
        qj9Var.C0(2, true);
    }

    @Override // m1a
    public final int i0() {
        wpa wpaVar = ((xpa) this.b).r;
        if (wpaVar == null) {
            return 0;
        }
        return wpaVar.c != null ? (r0.length - 1) * wpaVar.d : wpaVar.a() - wpaVar.b();
    }

    public final synchronized void j() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override // gic
    public final boolean l() {
        return ((d1a) this.b).W.i != null;
    }

    @Override // ui9
    public final void m(int i, int i2) {
        uj9 uj9Var;
        po9 po9Var = (po9) this.b;
        pk9 pk9Var = po9Var.F;
        if (pk9Var == null || po9Var.a == null || (uj9Var = pk9Var.a.R3) == null) {
            return;
        }
        uj9Var.f(i, i2);
    }

    @Override // j94
    public final void m0(s1a s1aVar) {
        ((j94) this.b).m0(s1aVar);
    }

    @Override // zh9
    public final void n() {
        switch (this.a) {
            case 2:
                qh9 qh9Var = (qh9) this.b;
                bl9 bl9Var = qh9Var.P;
                if (bl9Var != null) {
                    bl9Var.a.V3(qh9Var.a);
                    break;
                }
                break;
            default:
                em9 em9Var = (em9) this.b;
                al9 al9Var = em9Var.O;
                if (al9Var != null) {
                    al9Var.a.V3(em9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // m1a
    public final void o(boolean z, float f) {
        int round;
        xpa xpaVar = (xpa) this.b;
        wpa wpaVar = xpaVar.r;
        if (wpaVar == null || xpaVar.n == null) {
            return;
        }
        if (wpaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), xpaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), xpaVar.r.c.length - 1, 0);
            int[] iArr = xpaVar.r.c;
            round = Math.round(hm.U1(Math.round(((float) (length - Math.floor(length))) * xpaVar.r.d) / xpaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((xpaVar.r.a() - xpaVar.r.b()) * f) + wpaVar.b());
        }
        int i = xpaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = xpaVar.f;
        if (i2 != round) {
            if (xpaVar.c(i2) != xpaVar.c(round)) {
                hm.W3(xpaVar.e);
            }
            xpaVar.f = round;
            xpaVar.e(round, true);
            rfc rfcVar = xpaVar.n;
            if (rfcVar != null) {
                rfcVar.a(Integer.valueOf(xpaVar.f));
            }
        }
    }

    @Override // zh9
    public final void o1(int i, int i2) {
        uj9 uj9Var;
        uj9 uj9Var2;
        switch (this.a) {
            case 2:
                bl9 bl9Var = ((qh9) this.b).P;
                if (bl9Var != null && (uj9Var = bl9Var.a.R3) != null) {
                    uj9Var.f(i, i2);
                    break;
                }
                break;
            default:
                al9 al9Var = ((em9) this.b).O;
                if (al9Var != null && (uj9Var2 = al9Var.a.R3) != null) {
                    uj9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // fl9
    public final void onContentChanged() {
        qj9 qj9Var = (qj9) this.b;
        if (qj9Var.z0 != null) {
            boolean k3 = qj9Var.Q.k3();
            qj9Var.M0 = k3;
            qj9Var.z0.h(k3);
            qj9Var.z0.invalidate();
        }
        kj3 kj3Var = qj9Var.z0;
        if (kj3Var != null) {
            kj3Var.setLocked(qj9Var.j0());
        }
        Runnable runnable = qj9Var.N0;
        hm.r(runnable);
        hm.d3(runnable, 1000L);
    }

    @Override // iw4
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((stb) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // iw4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        stb stbVar = (stb) this.b;
        Scroller scroller = stbVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        stbVar.c.fling((int) stbVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) stbVar.Y1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        stbVar.z0.postInvalidate();
        return true;
    }

    @Override // iw4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        stb stbVar = (stb) this.b;
        Scroller scroller = stbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        stbVar.Z1 = Utilities.i(stbVar.Z1 + f, stbVar.Y1, 0.0f);
        stbVar.X0();
        stbVar.z0.invalidate();
        return true;
    }

    @Override // iw4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        yld yldVar = (yld) this.b;
        yldVar.h = (ada) obj;
        va1 va1Var = yldVar.g;
        if (va1Var != null) {
            va1Var.a();
        }
    }

    @Override // jy9
    public final void p(int i) {
        aha ahaVar = (aha) this.b;
        dha dhaVar = ahaVar.L;
        ahaVar.s = i;
        if (ahaVar.w != i) {
            ahaVar.d.clear();
        }
        int i2 = ahaVar.K;
        if (ahaVar.b() != 0 || ahaVar.e.e() || ahaVar.J) {
            dhaVar.s2.b(i2);
        } else {
            dhaVar.L1.e(false, true);
        }
        ahaVar.f();
        int i3 = dha.T2;
        dhaVar.E0(true);
    }

    @Override // ui9
    public final void q(vi9 vi9Var, int i, int i2) {
        pk9 pk9Var;
        cpb textSelectionHelper;
        po9 po9Var = (po9) this.b;
        if (po9Var.H || i == i2 || (pk9Var = po9Var.F) == null || (textSelectionHelper = pk9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == po9Var) {
            return;
        }
        po9Var.post(new h01((Object) this, (Object) vi9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // wjc
    public final int r(View view) {
        return ia9.y(view) - ((ViewGroup.MarginLayoutParams) ((ja9) view.getLayoutParams())).topMargin;
    }

    @Override // gic
    public final void s(boolean z, float[] fArr) {
        ((d1a) this.b).W.d(z, fArr);
    }

    @Override // ui9
    public final boolean v(vi9 vi9Var) {
        return false;
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        q49 y;
        boolean[] zArr = (boolean[]) this.b;
        if (!z || (y = imageReceiver.y()) == null) {
            return;
        }
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        y.I(0, false, false);
        hm.c3(new zl1(y, b));
        zArr[0] = true;
    }

    @Override // fl9
    public final void y(ml0 ml0Var) {
        qj9 qj9Var = (qj9) this.b;
        if (ml0Var != null && (ml0Var.b instanceof TL_iv.pageBlockMap) && hm.H1(qj9Var)) {
            o22 o22Var = new o22(qj9Var.getParentActivity(), qj9Var, false, false, false, qj9Var.getResourceProvider());
            o22Var.W3 = new bnf((byte) 24);
            o22Var.J1 = true;
            o22Var.u3.setVisibility(8);
            o22Var.t4 = new w68((Object) qj9Var, (Object) ml0Var, (Object) o22Var, (byte) 6);
            o22Var.a1();
            o22Var.show();
        }
    }

    @Override // iw4
    public final void D() {
    }

    @Override // ui9
    public final void F() {
    }

    @Override // fl9
    public final void u() {
    }

    @Override // m1a
    public final void x() {
    }

    @Override // ui9
    public final void P(vi9 vi9Var) {
    }

    @Override // jy9
    public final void X1(ArrayList arrayList) {
    }

    @Override // iw4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // fl9
    public final void z(int i) {
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
    }

    @Override // fl9
    public final void k(vi9 vi9Var, boolean z) {
    }

    public /* synthetic */ ha9(rbd rbdVar, ii0 ii0Var) {
        this.a = (byte) 24;
        this.b = ii0Var;
    }

    public ha9(c4e c4eVar) {
        this.a = (byte) 28;
        Charset charset = ibe.a;
        this.b = c4eVar;
        c4eVar.a = this;
    }

    public ha9(byte b) {
        this.a = b;
        switch (b) {
            case 20:
                break;
            default:
                this.b = new HashSet();
                break;
        }
    }

    public /* synthetic */ ha9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ha9(ArrayList arrayList) {
        this.a = (byte) 13;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }
}
