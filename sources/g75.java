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
import org.telegram.tlgen.TLMethod_auth_resetLoginEmail;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g75 implements x78, ha5, we, Continuation, vda, gl2, kc3, u26, guc, nf1, OnSuccessListener, OnFailureListener, ko9, jo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g75(sc5 sc5Var, b02 b02Var) {
        this.a = (byte) 7;
        this.b = sc5Var;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((m75) obj).p1.j(rqdVar);
                return rqd.b;
            default:
                hf6 hf6Var = (hf6) obj;
                b36 J0 = cn.J0(rqdVar, false);
                if (!hf6Var.a.equals(J0)) {
                    hf6Var.a = J0;
                    hf6Var.requestLayout();
                }
                int childCount = hf6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    m4d.b(hf6Var.getChildAt(i), rqdVar);
                }
                return rqdVar;
        }
    }

    @Override // jo9
    public final boolean G(View view) {
        return false;
    }

    @Override // vda
    public final mv6 H0() {
        byte b = this.a;
        return null;
    }

    @Override // u26
    public final boolean b(oo4 oo4Var, int i, Bundle bundle) {
        v03 v03Var;
        ir irVar = (ir) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((w26) oo4Var.b).c();
                Parcelable parcelable = (Parcelable) ((w26) oo4Var.b).e();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        w26 w26Var = (w26) oo4Var.b;
        ClipData clipData = new ClipData(w26Var.getDescription(), new ClipData.Item(w26Var.b()));
        if (i2 >= 31) {
            v03Var = new u03(clipData, 2);
        } else {
            w03 w03Var = new w03();
            w03Var.b = clipData;
            w03Var.c = (byte) 2;
            v03Var = w03Var;
        }
        v03Var.c(w26Var.d());
        v03Var.setExtras(bundle);
        return m4d.j(irVar, v03Var.build()) == null;
    }

    @Override // kc3
    public final mc3 createDataSource() {
        return ((kc3) ((qb5) this.b).a).createDataSource();
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        return ((LanguageSelectActivity) this.b).r0(i, view);
    }

    @Override // gl2
    public final void e() {
        qs5 qs5Var = (qs5) this.b;
        float progress = 1.0f - (qs5Var.w.getProgress() * 0.143f);
        yg0 yg0Var = qs5Var.a;
        yg0Var.setScaleX(progress);
        yg0Var.setScaleY(progress);
        qs5Var.invalidate();
    }

    @Override // jo9
    public final void f(float f, float f2, int i, View view) {
        int g0;
        wl6 wl6Var = (wl6) this.b;
        ArrayList arrayList = wl6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ql6 ql6Var = (ql6) arrayList.get(i);
        int i2 = ql6Var.a;
        int i3 = ql6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (ol6.f()) {
                wl6Var.e = d61.b0(wl6Var).M(new yj0(0.1f, l8c.v0(null, l8c.S5, false)), xo6.M0(2131748505, null)).j();
                return;
            }
            if (ql6Var.a == 3 && Integer.bitCount(i3) > 1 && (!xo6.a0 ? f >= view.getMeasuredWidth() - cn.M(75.0f) : f <= cn.M(75.0f)) && (g0 = wl6Var.g0(i3)) != -1) {
                wl6Var.n[g0] = !r6[g0];
                wl6Var.k0();
                wl6Var.j0();
                return;
            }
            boolean z = (ol6.d(true) & i3) > 0;
            int d = ol6.d(true);
            ol6.i = !z ? d | i3 : d & (~i3);
            ol6.k();
            wl6Var.k0();
        } else if (i2 == 5 && ql6Var.f) {
            SharedPreferences f1 = pq7.f1();
            boolean z2 = f1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = f1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            yxa.y1 = Boolean.valueOf(z3);
            edit.commit();
            ((c5c) view).setChecked(z3);
        }
        ka5.f();
    }

    @Override // guc
    public final void g() {
        ft8 ft8Var = (ft8) this.b;
        TextView textView = ft8Var.d1;
        boolean a = ft8Var.j0.a();
        ImageView imageView = ft8Var.a1;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // nf1
    public final long get() {
        return ((ft8) ((lo4) this.b).b).getCaptionsVideoPosition();
    }

    @Override // ha5
    public final int i() {
        return l8c.u0(l8c.U6, ((g85) this.b).K0);
    }

    @Override // vda
    public final boolean i1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // vda
    public final void l(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                cp5 cp5Var = (cp5) obj;
                ep5 ep5Var = cp5Var.M;
                ep5Var.C0(cp5Var.L);
                if (cp5Var.h == null && !cp5Var.f.e() && cp5Var.b() == 0) {
                    ep5Var.s.e(false, true);
                }
                cp5Var.f();
                break;
            default:
                g66 g66Var = (g66) obj;
                k66 k66Var = g66Var.n;
                k66Var.F0(g66Var.f - 1);
                if (g66Var.h == null && !g66Var.e.e() && g66Var.b() <= 2) {
                    k66Var.s1.e(false, true);
                }
                g66Var.f();
                break;
        }
    }

    @Override // vda
    public final void l1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((gc6) this.b).j(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((hc6) this.b).a((String) obj);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        rq2 rq2Var = (rq2) this.b;
        rq2Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((pr4) ((qr4) rq2Var.d)).c.n().delete();
        return rq2Var.F();
    }

    @Override // vda
    public final mv6 u0() {
        byte b = this.a;
        return null;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((g95) obj).A0();
                break;
            case 12:
                ((op5) obj).g0(true);
                break;
            case 17:
                k66 k66Var = (k66) obj;
                mv6 mv6Var = k66Var.Y1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < mv6Var.m(); i2++) {
                    arrayList.add(pq7.v1(k66Var.a).a2(Long.valueOf(mv6Var.j(i2))));
                }
                yo5 yo5Var = k66Var.e2;
                if (yo5Var != null) {
                    yo5Var.h(0, arrayList);
                }
                k66Var.dismiss();
                break;
            case 20:
                ((vq8) obj).run();
                break;
            case 22:
                ((rb6) obj).a.O1.p();
                break;
            case 26:
                String str = LaunchActivity.J1;
                cn.g((StringBuilder) obj);
                break;
            default:
                ps6 ps6Var = (ps6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", ps6Var.M);
                bundle.putString("ephone", ps6Var.N);
                bundle.putString("phoneFormated", ps6Var.P);
                TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail = new TLMethod_auth_resetLoginEmail();
                tLMethod_auth_resetLoginEmail.phone_number = ps6Var.P;
                tLMethod_auth_resetLoginEmail.phone_code_hash = ps6Var.Q;
                ps6Var.d0.getConnectionsManager().sendRequest(tLMethod_auth_resetLoginEmail, new gs6(ps6Var, bundle, tLMethod_auth_resetLoginEmail, b2), 10);
                break;
        }
    }

    public /* synthetic */ g75(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(ArrayList arrayList) {
    }

    private final void c(ArrayList arrayList) {
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
    }
}
