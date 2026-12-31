// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gka extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gka(Object obj, boolean z, byte b) {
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
                ((tla) obj).E1 = null;
                break;
            case 10:
                khf khfVar = (khf) obj;
                AnimatorSet animatorSet = khfVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    khfVar.m1 = null;
                    break;
                }
                break;
            case 11:
                fjf fjfVar = (fjf) obj;
                AnimatorSet animatorSet2 = fjfVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    fjfVar.r1 = null;
                    break;
                }
                break;
            case 13:
                h4g h4gVar = (h4g) obj;
                AnimatorSet animatorSet3 = h4gVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    h4gVar.f = null;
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
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                tla tlaVar = (tla) obj;
                if (tlaVar.E1 != null) {
                    tlaVar.E1 = null;
                    if (!z) {
                        tlaVar.s0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                wla wlaVar = (wla) obj;
                ValueAnimator valueAnimator = wlaVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    wlaVar.F0 = z ? 1.0f : 0.0f;
                    wlaVar.E0 = null;
                    break;
                }
                break;
            case 2:
                lcb lcbVar = (lcb) obj;
                if (z) {
                    lcbVar.setVisibility(8);
                }
                lcbVar.c = null;
                break;
            case 3:
                neb nebVar = (neb) obj;
                if (!z) {
                    nebVar.Z0.setVisibility(8);
                }
                nebVar.j2 = null;
                break;
            case 4:
                efb efbVar = (efb) obj;
                efbVar.M0.e();
                efbVar.i0 = z ? efbVar.x.c : 0.0f;
                xb8 currentPeerView = efbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                efbVar.w.invalidate();
                efbVar.y1 = null;
                break;
            case 5:
                super.onAnimationEnd(animator);
                vxe vxeVar = (vxe) obj;
                vxeVar.Q = z ? 1.0f : 0.0f;
                vxeVar.invalidate();
                break;
            case 6:
                ((l0f) obj).H = z ? 1.0f : 0.0f;
                break;
            case 7:
                z7f z7fVar = (z7f) obj;
                long j = z7fVar.f;
                if (z7fVar.h0 == animator) {
                    z7fVar.b0 = z ? 1.0f : 0.0f;
                    z7fVar.m();
                    z7fVar.c0 = false;
                    ImageView imageView = z7fVar.L;
                    boolean z2 = z7fVar.W;
                    int i = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = z7fVar.K;
                    if (!z7fVar.W) {
                        i = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i);
                    z7fVar.h0 = null;
                    gg7.w1(z7fVar.e).d4.edit().putBoolean(zo6.n(j, "topicssidetabs"), z7fVar.a0).putBoolean(zo6.n(j, "topicssidetabsb"), z7fVar.W).apply();
                    Boolean bool = z7fVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = z7fVar.g0.booleanValue();
                        z7fVar.g0 = null;
                        z7fVar.a(booleanValue);
                    }
                    pm.h3(new ocb(this, (byte) 29));
                    break;
                }
                break;
            case 8:
                u7f u7fVar = (u7f) obj;
                u7fVar.J = z ? 1.0f : 0.0f;
                u7fVar.h();
                break;
            case 9:
                y7f y7fVar = (y7f) obj;
                y7fVar.b0 = z ? 1.0f : 0.0f;
                y7fVar.h();
                y7fVar.g();
                break;
            case 10:
                khf khfVar = (khf) obj;
                AnimatorSet animatorSet = khfVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        khfVar.n1.setVisibility(4);
                    }
                    khfVar.m1 = null;
                    break;
                }
                break;
            case 11:
                fjf fjfVar = (fjf) obj;
                AnimatorSet animatorSet2 = fjfVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        fjfVar.q1.setVisibility(4);
                    }
                    fjfVar.r1 = null;
                    break;
                }
                break;
            case 12:
                kvf kvfVar = (kvf) obj;
                kvfVar.w = null;
                if (z) {
                    TextView[] textViewArr = kvfVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!kvfVar.K && (drawable = (drawableArr = kvfVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                kvfVar.K = false;
                if (!kvfVar.S) {
                    kvfVar.n = kvfVar.r;
                }
                kvfVar.s = 0.0f;
                kvfVar.invalidate();
                break;
            case 13:
                h4g h4gVar = (h4g) obj;
                AnimatorSet animatorSet3 = h4gVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    h4gVar.f = null;
                    if (!z) {
                        h4gVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 14:
                j6g j6gVar = (j6g) obj;
                yc ycVar = j6gVar.c0;
                if (!j6gVar.a0) {
                    ycVar.setVisibility(8);
                    ycVar.setText("");
                }
                f = z ? 1.0f : 0.0f;
                j6gVar.b0 = f;
                ycVar.setAlpha(f);
                j6gVar.invalidate();
                if (!j6gVar.a0) {
                    ycVar.clearFocus();
                    pm.x1(ycVar);
                    break;
                } else {
                    ycVar.requestFocus();
                    pm.J3(ycVar);
                    break;
                }
            default:
                gv gvVar = (gv) obj;
                yc ycVar2 = gvVar.f0;
                if (!gvVar.d0) {
                    ycVar2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                gvVar.e0 = f;
                ycVar2.setAlpha(f);
                gvVar.j(gvVar.e0);
                gvVar.V.setTranslationX(pm.M(56.0f) * gvVar.e0);
                gvVar.S.setTranslationX(pm.M(112.0f) * gvVar.e0);
                gvVar.invalidate();
                break;
        }
    }
}
