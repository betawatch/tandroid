// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qfa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qfa(Object obj, boolean z, byte b) {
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
                ((yga) obj).E1 = null;
                break;
            case 10:
                jhf jhfVar = (jhf) obj;
                AnimatorSet animatorSet = jhfVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jhfVar.m1 = null;
                    break;
                }
                break;
            case 11:
                ejf ejfVar = (ejf) obj;
                AnimatorSet animatorSet2 = ejfVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ejfVar.r1 = null;
                    break;
                }
                break;
            case 13:
                e4g e4gVar = (e4g) obj;
                AnimatorSet animatorSet3 = e4gVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    e4gVar.f = null;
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
                yga ygaVar = (yga) obj;
                if (ygaVar.E1 != null) {
                    ygaVar.E1 = null;
                    if (!z) {
                        ygaVar.s0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                bha bhaVar = (bha) obj;
                ValueAnimator valueAnimator = bhaVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    bhaVar.F0 = z ? 1.0f : 0.0f;
                    bhaVar.E0 = null;
                    break;
                }
                break;
            case 2:
                c7b c7bVar = (c7b) obj;
                if (z) {
                    c7bVar.setVisibility(8);
                }
                c7bVar.c = null;
                break;
            case 3:
                e9b e9bVar = (e9b) obj;
                if (!z) {
                    e9bVar.Z0.setVisibility(8);
                }
                e9bVar.j2 = null;
                break;
            case 4:
                v9b v9bVar = (v9b) obj;
                v9bVar.M0.e();
                v9bVar.i0 = z ? v9bVar.x.c : 0.0f;
                f98 currentPeerView = v9bVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                v9bVar.w.invalidate();
                v9bVar.y1 = null;
                break;
            case 5:
                super.onAnimationEnd(animator);
                zxe zxeVar = (zxe) obj;
                zxeVar.Q = z ? 1.0f : 0.0f;
                zxeVar.invalidate();
                break;
            case 6:
                ((p0f) obj).H = z ? 1.0f : 0.0f;
                break;
            case 7:
                c8f c8fVar = (c8f) obj;
                long j = c8fVar.f;
                if (c8fVar.h0 == animator) {
                    c8fVar.b0 = z ? 1.0f : 0.0f;
                    c8fVar.m();
                    c8fVar.c0 = false;
                    ImageView imageView = c8fVar.L;
                    boolean z2 = c8fVar.W;
                    int i = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = c8fVar.K;
                    if (!c8fVar.W) {
                        i = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i);
                    c8fVar.h0 = null;
                    rd7.w1(c8fVar.e).d4.edit().putBoolean(tm6.o(j, "topicssidetabs"), c8fVar.a0).putBoolean(tm6.o(j, "topicssidetabsb"), c8fVar.W).apply();
                    Boolean bool = c8fVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = c8fVar.g0.booleanValue();
                        c8fVar.g0 = null;
                        c8fVar.a(booleanValue);
                    }
                    pm.h3(new x7b(this, (byte) 28));
                    break;
                }
                break;
            case 8:
                x7f x7fVar = (x7f) obj;
                x7fVar.J = z ? 1.0f : 0.0f;
                x7fVar.h();
                break;
            case 9:
                b8f b8fVar = (b8f) obj;
                b8fVar.b0 = z ? 1.0f : 0.0f;
                b8fVar.h();
                b8fVar.g();
                break;
            case 10:
                jhf jhfVar = (jhf) obj;
                AnimatorSet animatorSet = jhfVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        jhfVar.n1.setVisibility(4);
                    }
                    jhfVar.m1 = null;
                    break;
                }
                break;
            case 11:
                ejf ejfVar = (ejf) obj;
                AnimatorSet animatorSet2 = ejfVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        ejfVar.q1.setVisibility(4);
                    }
                    ejfVar.r1 = null;
                    break;
                }
                break;
            case 12:
                ivf ivfVar = (ivf) obj;
                ivfVar.w = null;
                if (z) {
                    TextView[] textViewArr = ivfVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!ivfVar.K && (drawable = (drawableArr = ivfVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                ivfVar.K = false;
                if (!ivfVar.S) {
                    ivfVar.n = ivfVar.r;
                }
                ivfVar.s = 0.0f;
                ivfVar.invalidate();
                break;
            case 13:
                e4g e4gVar = (e4g) obj;
                AnimatorSet animatorSet3 = e4gVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    e4gVar.f = null;
                    if (!z) {
                        e4gVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 14:
                f6g f6gVar = (f6g) obj;
                yc ycVar = f6gVar.c0;
                if (!f6gVar.a0) {
                    ycVar.setVisibility(8);
                    ycVar.setText("");
                }
                f = z ? 1.0f : 0.0f;
                f6gVar.b0 = f;
                ycVar.setAlpha(f);
                f6gVar.invalidate();
                if (!f6gVar.a0) {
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
