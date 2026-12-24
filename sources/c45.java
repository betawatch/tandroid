// default package

import android.content.ClipData;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_deleteAccount_layer142;
import org.telegram.tlgen.TLMethod_auth_resetLoginEmail;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c45 implements vd, Continuation, l6a, aj2, v93, cx5, xlc, td1, OnSuccessListener, OnFailureListener, rh9, l18, qh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c45(d75 d75Var, i32 i32Var) {
        this.a = (byte) 5;
        this.b = d75Var;
    }

    @Override // l6a
    public final boolean M1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // l6a
    public final kp6 N0() {
        byte b = this.a;
        return null;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        h96 h96Var = (h96) this.b;
        hx5 J0 = bm.J0(bhdVar, false);
        if (!h96Var.a.equals(J0)) {
            h96Var.a = J0;
            h96Var.requestLayout();
        }
        int childCount = h96Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            cvc.b(h96Var.getChildAt(i), bhdVar);
        }
        return bhdVar;
    }

    @Override // cx5
    public final boolean a(pr4 pr4Var, int i, Bundle bundle) {
        ky2 ky2Var;
        hq hqVar = (hq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((ex5) pr4Var.b).h();
                Parcelable parcelable = (Parcelable) ((ex5) pr4Var.b).k();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        ex5 ex5Var = (ex5) pr4Var.b;
        ClipData clipData = new ClipData(ex5Var.getDescription(), new ClipData.Item(ex5Var.f()));
        if (i2 >= 31) {
            ky2Var = new jy2(clipData, 2);
        } else {
            ly2 ly2Var = new ly2();
            ly2Var.b = clipData;
            ly2Var.c = (byte) 2;
            ky2Var = ly2Var;
        }
        ky2Var.c(ex5Var.i());
        ky2Var.setExtras(bundle);
        return cvc.j(hqVar, ky2Var.build()) == null;
    }

    @Override // v93
    public final x93 createDataSource() {
        return ((v93) ((mnd) this.b).b).createDataSource();
    }

    @Override // aj2
    public final void d() {
        cn5 cn5Var = (cn5) this.b;
        float progress = 1.0f - (cn5Var.w.getProgress() * 0.143f);
        mf0 mf0Var = cn5Var.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        cn5Var.invalidate();
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        int Z;
        vf6 vf6Var = (vf6) this.b;
        ArrayList arrayList = vf6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        pf6 pf6Var = (pf6) arrayList.get(i);
        int i2 = pf6Var.a;
        int i3 = pf6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (nf6.f()) {
                vf6Var.e = j41.b0(vf6Var).M(new mi0(0.1f, p0c.v0(null, p0c.S5, false)), wi6.M0(2131748538, null)).j();
                return;
            }
            if (pf6Var.a == 3 && Integer.bitCount(i3) > 1 && (!wi6.a0 ? f >= view.getMeasuredWidth() - bm.M(75.0f) : f <= bm.M(75.0f)) && (Z = vf6Var.Z(i3)) != -1) {
                vf6Var.n[Z] = !r6[Z];
                vf6Var.d0();
                vf6Var.c0();
                return;
            }
            boolean z = (nf6.d(true) & i3) > 0;
            int d = nf6.d(true);
            nf6.i = !z ? d | i3 : d & (~i3);
            nf6.k();
            vf6Var.d0();
        } else if (i2 == 5 && pf6Var.f) {
            SharedPreferences e1 = pk7.e1();
            boolean z2 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            hqa.z1 = Boolean.valueOf(z3);
            edit.commit();
            ((gxb) view).setChecked(z3);
        }
        x45.f();
    }

    @Override // td1
    public final long get() {
        return ((sm8) ((zd3) this.b).a).getCaptionsVideoPosition();
    }

    @Override // l6a
    public final void k2(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // xlc
    public final void l() {
        sm8 sm8Var = (sm8) this.b;
        TextView textView = sm8Var.a1;
        boolean a = sm8Var.g0.a();
        ImageView imageView = sm8Var.X0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // l6a
    public final kp6 m1() {
        byte b = this.a;
        return null;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((f66) this.b).l(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((g66) this.b).a((String) obj);
    }

    @Override // l6a
    public final void q(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                nj5 nj5Var = (nj5) obj;
                pj5 pj5Var = nj5Var.J;
                pj5Var.v0(nj5Var.I);
                if (nj5Var.h == null && !nj5Var.f.e() && nj5Var.b() == 0) {
                    pj5Var.s.e(false, true);
                }
                nj5Var.f();
                break;
            default:
                g06 g06Var = (g06) obj;
                k06 k06Var = g06Var.n;
                k06Var.F0(g06Var.f - 1);
                if (g06Var.h == null && !g06Var.e.e() && g06Var.b() <= 2) {
                    k06Var.p1.e(false, true);
                }
                g06Var.f();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        ko2 ko2Var = (ko2) this.b;
        ko2Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((km4) ((lm4) ko2Var.d)).c.p().delete();
        return ko2Var.D();
    }

    @Override // vd
    public final void u(de deVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((e45) obj).A0();
                break;
            case 10:
                ((zj5) obj).Z(true);
                break;
            case 15:
                k06 k06Var = (k06) obj;
                kp6 kp6Var = k06Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < kp6Var.m(); i3++) {
                    arrayList.add(pk7.u1(k06Var.a).Z1(Long.valueOf(kp6Var.j(i3))));
                }
                jj5 jj5Var = k06Var.b2;
                if (jj5Var != null) {
                    jj5Var.h(0, arrayList);
                }
                k06Var.dismiss();
                break;
            case 18:
                ((gk8) obj).run();
                break;
            case 20:
                ((q56) obj).a.L1.p();
                break;
            case 24:
                String str = LaunchActivity.G1;
                bm.g((StringBuilder) obj);
                break;
            case 27:
                nm6 nm6Var = (nm6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", nm6Var.J);
                bundle.putString("ephone", nm6Var.K);
                bundle.putString("phoneFormated", nm6Var.M);
                TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail = new TLMethod_auth_resetLoginEmail();
                tLMethod_auth_resetLoginEmail.phone_number = nm6Var.M;
                tLMethod_auth_resetLoginEmail.phone_code_hash = nm6Var.N;
                nm6Var.a0.getConnectionsManager().sendRequest(tLMethod_auth_resetLoginEmail, new fm6(nm6Var, bundle, tLMethod_auth_resetLoginEmail, b2), 10);
                break;
            case 28:
                vm6 vm6Var = (vm6) obj;
                vm6Var.E.Y1(vm6Var.s, vm6Var.w, vm6Var.x);
                break;
            default:
                on6 on6Var = (on6) obj;
                cp6 cp6Var = on6Var.H;
                cp6Var.K1(0, true);
                TLMethod_account_deleteAccount_layer142 tLMethod_account_deleteAccount_layer142 = new TLMethod_account_deleteAccount_layer142();
                tLMethod_account_deleteAccount_layer142.reason = "Forgot password";
                i2 = ((e) cp6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_deleteAccount_layer142, new ef5(on6Var, (byte) 5), 10);
                break;
        }
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    public /* synthetic */ c45(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(ArrayList arrayList) {
    }

    private final void c(ArrayList arrayList) {
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}
