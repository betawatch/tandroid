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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s55 implements iz4, v68, aa5, ve, Continuation, oca, wk2, bc3, k26, ybe, gf1, OnSuccessListener, OnFailureListener, fn9, en9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s55(lc5 lc5Var, tz1 tz1Var) {
        this.a = (byte) 8;
        this.b = lc5Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((f75) obj).q1.j(h8fVar);
                return h8f.b;
            default:
                xe6 xe6Var = (xe6) obj;
                r26 J0 = an.J0(h8fVar, false);
                if (!xe6Var.a.equals(J0)) {
                    xe6Var.a = J0;
                    xe6Var.requestLayout();
                }
                int childCount = xe6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    dme.b(xe6Var.getChildAt(i), h8fVar);
                }
                return h8fVar;
        }
    }

    @Override // oca
    public final dv6 F() {
        byte b = this.a;
        return null;
    }

    @Override // oca
    public final dv6 H() {
        byte b = this.a;
        return null;
    }

    @Override // oca
    public final boolean J(int i) {
        byte b = this.a;
        return true;
    }

    @Override // oca
    public final void L(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // ybe
    public final void a() {
        bs8 bs8Var = (bs8) this.b;
        TextView textView = bs8Var.d1;
        boolean a = bs8Var.j0.a();
        ImageView imageView = bs8Var.a1;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // k26
    public final boolean b(gk3 gk3Var, int i, Bundle bundle) {
        m03 m03Var;
        gr grVar = (gr) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((m26) gk3Var.b).d();
                Parcelable parcelable = (Parcelable) ((m26) gk3Var.b).f();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        m26 m26Var = (m26) gk3Var.b;
        ClipData clipData = new ClipData(m26Var.getDescription(), new ClipData.Item(m26Var.c()));
        if (i2 >= 31) {
            m03Var = new l03(clipData, 2);
        } else {
            n03 n03Var = new n03();
            n03Var.b = clipData;
            n03Var.c = (byte) 2;
            m03Var = n03Var;
        }
        m03Var.c(m26Var.e());
        m03Var.setExtras(bundle);
        return dme.j(grVar, m03Var.build()) == null;
    }

    @Override // iz4
    public final void c(int i) {
        c65 c65Var = (c65) this.b;
        int M = an.M(144.0f);
        if (i <= 0) {
            M = 0;
        } else if (i <= M) {
            M = i - an.M(8.0f);
        }
        if (M == c65Var.I1) {
            return;
        }
        c65Var.I1 = M;
        ValueAnimator valueAnimator = c65Var.J1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!c65Var.q1.isLaidOut()) {
            c65Var.E0(M);
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(c65Var.H1, M);
        c65Var.J1 = ofInt;
        ofInt.addUpdateListener(new fh4((Object) c65Var, (byte) 13));
        c65Var.J1.setDuration(350L);
        c65Var.J1.setInterpolator(c93.h);
        c65Var.J1.start();
    }

    @Override // bc3
    public final dc3 createDataSource() {
        return ((bc3) ((vv6) this.b).a).createDataSource();
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        int h0;
        ol6 ol6Var = (ol6) this.b;
        ArrayList arrayList = ol6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        il6 il6Var = (il6) arrayList.get(i);
        int i2 = il6Var.a;
        int i3 = il6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (gl6.f()) {
                ol6Var.e = w51.b0(ol6Var).M(new vj0(0.1f, fqd.v0(null, fqd.S5, false)), oo6.M0(2131748508, null)).j();
                return;
            }
            if (il6Var.a == 3 && Integer.bitCount(i3) > 1 && (!oo6.a0 ? f >= view.getMeasuredWidth() - an.M(75.0f) : f <= an.M(75.0f)) && (h0 = ol6Var.h0(i3)) != -1) {
                ol6Var.n[h0] = !r6[h0];
                ol6Var.l0();
                ol6Var.k0();
                return;
            }
            boolean z = (gl6.d(true) & i3) > 0;
            int d = gl6.d(true);
            gl6.i = !z ? d | i3 : d & (~i3);
            gl6.k();
            ol6Var.l0();
        } else if (i2 == 5 && il6Var.f) {
            SharedPreferences g1 = wp7.g1();
            boolean z2 = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            pwa.y1 = Boolean.valueOf(z3);
            edit.commit();
            ((ymd) view).setChecked(z3);
        }
        da5.f();
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        return ((LanguageSelectActivity) this.b).s0(i, view);
    }

    @Override // wk2
    public final void f() {
        fs5 fs5Var = (fs5) this.b;
        float progress = 1.0f - (fs5Var.w.getProgress() * 0.143f);
        vg0 vg0Var = fs5Var.a;
        vg0Var.setScaleX(progress);
        vg0Var.setScaleY(progress);
        fs5Var.invalidate();
    }

    @Override // gf1
    public final long get() {
        return ((bs8) ((jc5) this.b).b).getCaptionsVideoPosition();
    }

    @Override // aa5
    public final int h() {
        return fqd.u0(fqd.U6, ((a85) this.b).K0);
    }

    @Override // oca
    public final void k(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                ro5 ro5Var = (ro5) obj;
                to5 to5Var = ro5Var.M;
                to5Var.C0(ro5Var.L);
                if (ro5Var.h == null && !ro5Var.f.e() && ro5Var.b() == 0) {
                    to5Var.s.e(false, true);
                }
                ro5Var.f();
                break;
            default:
                w56 w56Var = (w56) obj;
                a66 a66Var = w56Var.n;
                a66Var.F0(w56Var.f - 1);
                if (w56Var.h == null && !w56Var.e.e() && w56Var.b() <= 2) {
                    a66Var.s1.e(false, true);
                }
                w56Var.f();
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((z85) obj).A0();
                break;
            case 13:
                ((dp5) obj).h0(true);
                break;
            case 18:
                a66 a66Var = (a66) obj;
                dv6 dv6Var = a66Var.Y1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < dv6Var.m(); i2++) {
                    arrayList.add(wp7.w1(a66Var.a).b2(Long.valueOf(dv6Var.j(i2))));
                }
                no5 no5Var = a66Var.e2;
                if (no5Var != null) {
                    no5Var.h(0, arrayList);
                }
                a66Var.dismiss();
                break;
            case 21:
                ((qp8) obj).run();
                break;
            case 23:
                ((hb6) obj).a.O1.p();
                break;
            default:
                String str = LaunchActivity.I1;
                an.g((StringBuilder) obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((wb6) this.b).n(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((xb6) this.b).a((String) obj);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        iq2 iq2Var = (iq2) this.b;
        iq2Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((fr4) ((gr4) iq2Var.d)).c.m().delete();
        return iq2Var.E();
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    public /* synthetic */ s55(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void g(ArrayList arrayList) {
    }

    private final void i(ArrayList arrayList) {
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
