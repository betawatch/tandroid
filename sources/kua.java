// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kua extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kua(byte b, Object obj, boolean z) {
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
                ((rua) obj).n = null;
                break;
            case 1:
                ((a2b) obj).E1 = null;
                break;
            case 11:
                tvc tvcVar = (tvc) obj;
                AnimatorSet animatorSet = tvcVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    tvcVar.m1 = null;
                    break;
                }
                break;
            case 12:
                rxc rxcVar = (rxc) obj;
                AnimatorSet animatorSet2 = rxcVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    rxcVar.r1 = null;
                    break;
                }
                break;
            case 14:
                bjd bjdVar = (bjd) obj;
                AnimatorSet animatorSet3 = bjdVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    bjdVar.f = null;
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
        io5 io5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                rua ruaVar = (rua) obj;
                if (ruaVar.n != null && (io5Var = ruaVar.r) != null) {
                    if (!z) {
                        io5Var.setVisibility(4);
                    }
                    ruaVar.n = null;
                    break;
                }
                break;
            case 1:
                a2b a2bVar = (a2b) obj;
                if (a2bVar.E1 != null) {
                    a2bVar.E1 = null;
                    if (!z) {
                        a2bVar.s0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 2:
                d2b d2bVar = (d2b) obj;
                ValueAnimator valueAnimator = d2bVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    d2bVar.F0 = z ? 1.0f : 0.0f;
                    d2bVar.E0 = null;
                    break;
                }
                break;
            case 3:
                ptb ptbVar = (ptb) obj;
                if (z) {
                    ptbVar.setVisibility(8);
                }
                ptbVar.c = null;
                break;
            case 4:
                svb svbVar = (svb) obj;
                if (!z) {
                    svbVar.Z0.setVisibility(8);
                }
                svbVar.j2 = null;
                break;
            case 5:
                lwb lwbVar = (lwb) obj;
                lwbVar.M0.e();
                lwbVar.i0 = z ? lwbVar.x.c : 0.0f;
                jn8 currentPeerView = lwbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                lwbVar.w.invalidate();
                lwbVar.y1 = null;
                break;
            case 6:
                super.onAnimationEnd(animator);
                sbc sbcVar = (sbc) obj;
                sbcVar.Q = z ? 1.0f : 0.0f;
                sbcVar.invalidate();
                break;
            case 7:
                ((kec) obj).H = z ? 1.0f : 0.0f;
                break;
            case 8:
                imc imcVar = (imc) obj;
                long j = imcVar.f;
                if (imcVar.h0 == animator) {
                    imcVar.b0 = z ? 1.0f : 0.0f;
                    imcVar.m();
                    imcVar.c0 = false;
                    ImageView imageView = imcVar.L;
                    boolean z2 = imcVar.W;
                    int i = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = imcVar.K;
                    if (!imcVar.W) {
                        i = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i);
                    imcVar.h0 = null;
                    pq7.v1(imcVar.e).d4.edit().putBoolean(yz6.l(j, "topicssidetabs"), imcVar.a0).putBoolean(yz6.l(j, "topicssidetabsb"), imcVar.W).apply();
                    Boolean bool = imcVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = imcVar.g0.booleanValue();
                        imcVar.g0 = null;
                        imcVar.a(booleanValue);
                    }
                    cn.g3(new vub(this, (byte) 27));
                    break;
                }
                break;
            case 9:
                dmc dmcVar = (dmc) obj;
                dmcVar.J = z ? 1.0f : 0.0f;
                dmcVar.h();
                break;
            case 10:
                hmc hmcVar = (hmc) obj;
                hmcVar.b0 = z ? 1.0f : 0.0f;
                hmcVar.h();
                hmcVar.g();
                break;
            case 11:
                tvc tvcVar = (tvc) obj;
                AnimatorSet animatorSet = tvcVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        tvcVar.n1.setVisibility(4);
                    }
                    tvcVar.m1 = null;
                    break;
                }
                break;
            case 12:
                rxc rxcVar = (rxc) obj;
                AnimatorSet animatorSet2 = rxcVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        rxcVar.q1.setVisibility(4);
                    }
                    rxcVar.r1 = null;
                    break;
                }
                break;
            case 13:
                u9d u9dVar = (u9d) obj;
                u9dVar.w = null;
                if (z) {
                    TextView[] textViewArr = u9dVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!u9dVar.K && (drawable = (drawableArr = u9dVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                u9dVar.K = false;
                if (!u9dVar.S) {
                    u9dVar.n = u9dVar.r;
                }
                u9dVar.s = 0.0f;
                u9dVar.invalidate();
                break;
            case 14:
                bjd bjdVar = (bjd) obj;
                AnimatorSet animatorSet3 = bjdVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    bjdVar.f = null;
                    if (!z) {
                        bjdVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 15:
                eld eldVar = (eld) obj;
                ad adVar = eldVar.c0;
                if (!eldVar.a0) {
                    adVar.setVisibility(8);
                    adVar.setText("");
                }
                f = z ? 1.0f : 0.0f;
                eldVar.b0 = f;
                adVar.setAlpha(f);
                eldVar.invalidate();
                if (!eldVar.a0) {
                    adVar.clearFocus();
                    cn.x1(adVar);
                    break;
                } else {
                    adVar.requestFocus();
                    cn.I3(adVar);
                    break;
                }
            default:
                vv vvVar = (vv) obj;
                ad adVar2 = vvVar.f0;
                if (!vvVar.d0) {
                    adVar2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                vvVar.e0 = f;
                adVar2.setAlpha(f);
                vvVar.j(vvVar.e0);
                vvVar.V.setTranslationX(cn.M(56.0f) * vvVar.e0);
                vvVar.S.setTranslationX(cn.M(112.0f) * vvVar.e0);
                vvVar.invalidate();
                break;
        }
    }
}
