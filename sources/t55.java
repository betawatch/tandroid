// default package

import android.animation.ValueAnimator;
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
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t55 implements jz4, s78, ba5, ve, Continuation, nda, xk2, cc3, m26, kde, hf1, OnSuccessListener, OnFailureListener, eo9, do9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t55(mc5 mc5Var, uz1 uz1Var) {
        this.a = (byte) 8;
        this.b = mc5Var;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((g75) obj).q1.j(w9fVar);
                return w9f.b;
            default:
                ze6 ze6Var = (ze6) obj;
                t26 J0 = an.J0(w9fVar, false);
                if (!ze6Var.a.equals(J0)) {
                    ze6Var.a = J0;
                    ze6Var.requestLayout();
                }
                int childCount = ze6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    sne.b(ze6Var.getChildAt(i), w9fVar);
                }
                return w9fVar;
        }
    }

    @Override // nda
    public final fv6 F() {
        byte b = this.a;
        return null;
    }

    @Override // nda
    public final fv6 H() {
        byte b = this.a;
        return null;
    }

    @Override // nda
    public final boolean J(int i) {
        byte b = this.a;
        return true;
    }

    @Override // nda
    public final void L(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // jz4
    public final void a(int i) {
        d65 d65Var = (d65) this.b;
        int M = an.M(144.0f);
        if (i <= 0) {
            M = 0;
        } else if (i <= M) {
            M = i - an.M(8.0f);
        }
        if (M == d65Var.I1) {
            return;
        }
        d65Var.I1 = M;
        ValueAnimator valueAnimator = d65Var.J1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!d65Var.q1.isLaidOut()) {
            d65Var.E0(M);
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(d65Var.H1, M);
        d65Var.J1 = ofInt;
        ofInt.addUpdateListener(new gh4((Object) d65Var, (byte) 13));
        d65Var.J1.setDuration(350L);
        d65Var.J1.setInterpolator(d93.h);
        d65Var.J1.start();
    }

    @Override // m26
    public final boolean b(hk3 hk3Var, int i, Bundle bundle) {
        n03 n03Var;
        gr grVar = (gr) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((o26) hk3Var.b).d();
                Parcelable parcelable = (Parcelable) ((o26) hk3Var.b).f();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        o26 o26Var = (o26) hk3Var.b;
        ClipData clipData = new ClipData(o26Var.getDescription(), new ClipData.Item(o26Var.c()));
        if (i2 >= 31) {
            n03Var = new m03(clipData, 2);
        } else {
            o03 o03Var = new o03();
            o03Var.b = clipData;
            o03Var.c = (byte) 2;
            n03Var = o03Var;
        }
        n03Var.c(o26Var.e());
        n03Var.setExtras(bundle);
        return sne.j(grVar, n03Var.build()) == null;
    }

    @Override // ba5
    public final int c() {
        return ord.u0(ord.U6, ((b85) this.b).K0);
    }

    @Override // cc3
    public final ec3 createDataSource() {
        return ((cc3) ((xv6) this.b).a).createDataSource();
    }

    @Override // do9
    public final void d(float f, float f2, int i, View view) {
        int h0;
        ql6 ql6Var = (ql6) this.b;
        ArrayList arrayList = ql6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        kl6 kl6Var = (kl6) arrayList.get(i);
        int i2 = kl6Var.a;
        int i3 = kl6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (il6.f()) {
                ql6Var.e = x51.b0(ql6Var).M(new vj0(0.1f, ord.v0(null, ord.S5, false)), qo6.M0(2131748508, null)).j();
                return;
            }
            if (kl6Var.a == 3 && Integer.bitCount(i3) > 1 && (!qo6.a0 ? f >= view.getMeasuredWidth() - an.M(75.0f) : f <= an.M(75.0f)) && (h0 = ql6Var.h0(i3)) != -1) {
                ql6Var.n[h0] = !r6[h0];
                ql6Var.l0();
                ql6Var.k0();
                return;
            }
            boolean z = (il6.d(true) & i3) > 0;
            int d = il6.d(true);
            il6.i = !z ? d | i3 : d & (~i3);
            il6.k();
            ql6Var.l0();
        } else if (i2 == 5 && kl6Var.f) {
            SharedPreferences g1 = kq7.g1();
            boolean z2 = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            pxa.y1 = Boolean.valueOf(z3);
            edit.commit();
            ((hod) view).setChecked(z3);
        }
        ea5.f();
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        return ((LanguageSelectActivity) this.b).s0(i, view);
    }

    @Override // xk2
    public final void f() {
        hs5 hs5Var = (hs5) this.b;
        float progress = 1.0f - (hs5Var.w.getProgress() * 0.143f);
        vg0 vg0Var = hs5Var.a;
        vg0Var.setScaleX(progress);
        vg0Var.setScaleY(progress);
        hs5Var.invalidate();
    }

    @Override // kde
    public final void g() {
        bt8 bt8Var = (bt8) this.b;
        TextView textView = bt8Var.d1;
        boolean a = bt8Var.j0.a();
        ImageView imageView = bt8Var.a1;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // hf1
    public final long get() {
        return ((bt8) ((kc5) this.b).b).getCaptionsVideoPosition();
    }

    @Override // nda
    public final void k(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                to5 to5Var = (to5) obj;
                vo5 vo5Var = to5Var.M;
                vo5Var.C0(to5Var.L);
                if (to5Var.h == null && !to5Var.f.e() && to5Var.b() == 0) {
                    vo5Var.s.e(false, true);
                }
                to5Var.f();
                break;
            default:
                y56 y56Var = (y56) obj;
                c66 c66Var = y56Var.n;
                c66Var.F0(y56Var.f - 1);
                if (y56Var.h == null && !y56Var.e.e() && y56Var.b() <= 2) {
                    c66Var.s1.e(false, true);
                }
                y56Var.f();
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((a95) obj).A0();
                break;
            case 13:
                ((fp5) obj).h0(true);
                break;
            case 18:
                c66 c66Var = (c66) obj;
                fv6 fv6Var = c66Var.Y1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < fv6Var.m(); i2++) {
                    arrayList.add(kq7.w1(c66Var.a).b2(Long.valueOf(fv6Var.j(i2))));
                }
                po5 po5Var = c66Var.e2;
                if (po5Var != null) {
                    po5Var.h(0, arrayList);
                }
                c66Var.dismiss();
                break;
            case 21:
                ((qq8) obj).run();
                break;
            case 23:
                ((jb6) obj).a.O1.p();
                break;
            default:
                String str = LaunchActivity.I1;
                an.g((StringBuilder) obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((yb6) this.b).n(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((zb6) this.b).a((String) obj);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        jq2 jq2Var = (jq2) this.b;
        jq2Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((gr4) ((hr4) jq2Var.d)).c.m().delete();
        return jq2Var.E();
    }

    @Override // do9
    public final boolean u(View view) {
        return false;
    }

    public /* synthetic */ t55(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void h(ArrayList arrayList) {
    }

    private final void i(ArrayList arrayList) {
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
    }
}
