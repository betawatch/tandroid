// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tsa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tsa(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((ata) obj).n = null;
                break;
            case 1:
                ((m0b) obj).C1 = null;
                break;
            case 11:
                ltc ltcVar = (ltc) obj;
                AnimatorSet animatorSet = ltcVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ltcVar.m1 = null;
                    break;
                }
                break;
            case 12:
                fvc fvcVar = (fvc) obj;
                AnimatorSet animatorSet2 = fvcVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    fvcVar.r1 = null;
                    break;
                }
                break;
            case 14:
                mgd mgdVar = (mgd) obj;
                AnimatorSet animatorSet3 = mgdVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    mgdVar.f = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        bn5 bn5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ata ataVar = (ata) obj;
                if (ataVar.n != null && (bn5Var = ataVar.r) != null) {
                    if (!z) {
                        bn5Var.setVisibility(4);
                    }
                    ataVar.n = null;
                    break;
                }
                break;
            case 1:
                m0b m0bVar = (m0b) obj;
                if (m0bVar.C1 != null) {
                    m0bVar.C1 = null;
                    if (!z) {
                        m0bVar.s0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 2:
                p0b p0bVar = (p0b) obj;
                ValueAnimator valueAnimator = p0bVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    p0bVar.F0 = z ? 1.0f : 0.0f;
                    p0bVar.E0 = null;
                    break;
                }
                break;
            case 3:
                nrb nrbVar = (nrb) obj;
                if (z) {
                    nrbVar.setVisibility(8);
                }
                nrbVar.c = null;
                break;
            case 4:
                qtb qtbVar = (qtb) obj;
                if (!z) {
                    qtbVar.Z0.setVisibility(8);
                }
                qtbVar.j2 = null;
                break;
            case 5:
                kub kubVar = (kub) obj;
                kubVar.M0.e();
                kubVar.i0 = z ? kubVar.x.c : 0.0f;
                xl8 currentPeerView = kubVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                kubVar.w.invalidate();
                kubVar.y1 = null;
                break;
            case 6:
                super.onAnimationEnd(animator);
                q9c q9cVar = (q9c) obj;
                q9cVar.Q = z ? 1.0f : 0.0f;
                q9cVar.invalidate();
                break;
            case 7:
                ((ecc) obj).H = z ? 1.0f : 0.0f;
                break;
            case 8:
                ekc ekcVar = (ekc) obj;
                long j = ekcVar.f;
                if (ekcVar.h0 == animator) {
                    ekcVar.b0 = z ? 1.0f : 0.0f;
                    ekcVar.m();
                    ekcVar.c0 = false;
                    ImageView imageView = ekcVar.L;
                    boolean z2 = ekcVar.W;
                    int i = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = ekcVar.K;
                    if (!ekcVar.W) {
                        i = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i);
                    ekcVar.h0 = null;
                    ep7.s1(ekcVar.e).d4.edit().putBoolean(ny6.l(j, "topicssidetabs"), ekcVar.a0).putBoolean(ny6.l(j, "topicssidetabsb"), ekcVar.W).apply();
                    Boolean bool = ekcVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = ekcVar.g0.booleanValue();
                        ekcVar.g0 = null;
                        ekcVar.a(booleanValue);
                    }
                    cm.f3(new stb(this, (byte) 24));
                    break;
                }
                break;
            case 9:
                zjc zjcVar = (zjc) obj;
                zjcVar.J = z ? 1.0f : 0.0f;
                zjcVar.h();
                break;
            case 10:
                dkc dkcVar = (dkc) obj;
                dkcVar.b0 = z ? 1.0f : 0.0f;
                dkcVar.h();
                dkcVar.g();
                break;
            case 11:
                ltc ltcVar = (ltc) obj;
                AnimatorSet animatorSet = ltcVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        ltcVar.n1.setVisibility(4);
                    }
                    ltcVar.m1 = null;
                    break;
                }
                break;
            case 12:
                fvc fvcVar = (fvc) obj;
                AnimatorSet animatorSet2 = fvcVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        fvcVar.q1.setVisibility(4);
                    }
                    fvcVar.r1 = null;
                    break;
                }
                break;
            case 13:
                h7d h7dVar = (h7d) obj;
                h7dVar.w = null;
                if (z) {
                    TextView[] textViewArr = h7dVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!h7dVar.K && (drawable = (drawableArr = h7dVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                h7dVar.K = false;
                if (!h7dVar.S) {
                    h7dVar.n = h7dVar.r;
                }
                h7dVar.s = 0.0f;
                h7dVar.invalidate();
                break;
            case 14:
                mgd mgdVar = (mgd) obj;
                AnimatorSet animatorSet3 = mgdVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    mgdVar.f = null;
                    if (!z) {
                        mgdVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 15:
                pid pidVar = (pid) obj;
                uu0 uu0Var = pidVar.c0;
                if (!pidVar.a0) {
                    uu0Var.setVisibility(8);
                    uu0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                pidVar.b0 = f;
                uu0Var.setAlpha(f);
                pidVar.invalidate();
                if (!pidVar.a0) {
                    uu0Var.clearFocus();
                    cm.w1(uu0Var);
                    break;
                } else {
                    uu0Var.requestFocus();
                    cm.H3(uu0Var);
                    break;
                }
            default:
                vu vuVar = (vu) obj;
                uu0 uu0Var2 = vuVar.f0;
                if (!vuVar.d0) {
                    uu0Var2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                vuVar.e0 = f;
                uu0Var2.setAlpha(f);
                vuVar.j(vuVar.e0);
                vuVar.V.setTranslationX(cm.M(56.0f) * vuVar.e0);
                vuVar.S.setTranslationX(cm.M(112.0f) * vuVar.e0);
                vuVar.invalidate();
                break;
        }
    }
}
