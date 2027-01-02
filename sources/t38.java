// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public t38(f79 f79Var, fl4 fl4Var, k89 k89Var) {
        this.a = (byte) 10;
        this.c = f79Var;
        this.b = fl4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 24:
                ((zrf) this.b).a();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        byte b2 = 8;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                mla mlaVar = (mla) obj;
                mlaVar.setVisibility(8);
                mlaVar.setX(0.0f);
                break;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                xa8 xa8Var = photoViewer.G1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = xa8Var.e;
                xa8Var.f = bitmap != null;
                imageReceiver.d0(bitmap);
                imageReceiver.m0(0, 0, false);
                AnimatorSet animatorSet = xa8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = xa8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                xa8Var.h = true;
                xa8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                xa8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(xa8Var, xa8Var.I, 0.0f, 1.0f));
                xa8Var.s.setDuration(250L);
                xa8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                xa8Var.s.addListener(new va8(xa8Var, (byte) 0));
                xa8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.E2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.D2, photoViewer.g4, 0.0f));
                photoViewer.E2.setDuration(85L);
                photoViewer.E2.setInterpolator(q33.g);
                photoViewer.E2.addListener(new rr7(this, (byte) 15));
                photoViewer.E2.start();
                break;
            case 2:
                ((lg8) obj).h = null;
                ((Runnable) obj2).run();
                break;
            case 3:
                ((gn8) obj).u1 = false;
                ((tm8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                break;
            case 4:
                sn8 sn8Var = (sn8) obj;
                sn8Var.B2 = false;
                sn8Var.A2 = 1.0f;
                sn8Var.m2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, jq7.d4);
                    ofInt.addUpdateListener(new tl(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                break;
            case 5:
                yn8 yn8Var = (yn8) obj;
                PremiumPreviewFragment premiumPreviewFragment = yn8Var.n;
                ((wn8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.Y.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != yn8Var.e) {
                        childAt.setTranslationY(0.0f);
                    }
                }
                break;
            case 6:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i2 = ProfileStoriesView.w0;
                    if (yda.o() > 0) {
                        pm.c4(profileStoriesView);
                        pm.i3(new xs8(profileStoriesView, b2), 180L);
                    }
                }
                profileStoriesView.d0 = 1.0f;
                profileStoriesView.invalidate();
                break;
            case 7:
                a59 a59Var = (a59) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    a59Var.w0.b(a59Var.D0, false);
                }
                a59Var.setRotationY(0.0f);
                a59Var.E0 = 1.0f;
                break;
            case 8:
                h69 h69Var = (h69) obj2;
                h69Var.setLayerType(0, null);
                ((i69) obj).d.removeView(h69Var);
                break;
            case 9:
                c79 c79Var = (c79) obj;
                ox6 ox6Var = c79Var.e;
                if (((ValueAnimator) ox6Var.h) != null) {
                    ((a89) ox6Var.f).Z1 = false;
                    ArrayList arrayList = c79Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof am5) {
                            ((am5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((h66) ox6Var.g).getClass();
                        k89.w0(view);
                        ((a89) ox6Var.f).removeView(view);
                        x7i x7iVar = (x7i) ox6Var.d;
                        if (x7iVar != null) {
                            x7iVar.d(view);
                        }
                    }
                    ((a89) ox6Var.f).setScrollEnabled(true);
                    ((a89) ox6Var.f).setVerticalScrollBarEnabled(true);
                    boolean z = i21.a;
                    int childCount = ((a89) ox6Var.f).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((a89) ox6Var.f).getChildAt(i4);
                        if (childAt2 instanceof am5) {
                            ((am5) childAt2).b(false, false);
                        }
                        childAt2.setTranslationY(0.0f);
                    }
                    ArrayList arrayList2 = (ArrayList) obj2;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj4 = arrayList2.get(i5);
                        i5++;
                        View view2 = (View) obj4;
                        if (view2 instanceof am5) {
                            ((am5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    d79 d79Var = c79Var.d;
                    if (d79Var != null) {
                        d79Var.E();
                    }
                    x7i x7iVar2 = (x7i) ox6Var.d;
                    if (x7iVar2 != null) {
                        x7iVar2.a();
                    }
                    ((SparseArray) ox6Var.j).clear();
                    ox6Var.h = null;
                    break;
                }
                break;
            case 10:
                fl4 fl4Var = (fl4) obj2;
                fl4Var.setAlpha(1.0f);
                k89.w0(fl4Var);
                f79 f79Var = (f79) obj;
                f79Var.c.remove(fl4Var);
                f79Var.a.removeView(fl4Var);
                break;
            case 11:
                super.onAnimationEnd(animator);
                f79 f79Var2 = (f79) ((i32) obj).d;
                f79Var2.g.remove((AnimatorSet) obj2);
                if (f79Var2.g.isEmpty()) {
                    f79Var2.b.clear();
                    f79Var2.d = true;
                    f79Var2.a.invalidate();
                    break;
                }
                break;
            case 12:
                ch9 ch9Var = (ch9) obj;
                ch9Var.I = false;
                ch9Var.w.setAlpha(1.0f);
                ch9Var.w.s2.setVisibility(0);
                ch9Var.y.s(pm.M(22.0f));
                ch9Var.y.setAlpha(jq7.d4);
                r92 r92Var = ch9Var.s;
                r92Var.e = true;
                r92Var.invalidate();
                ((Runnable) obj2).run();
                break;
            case 13:
                wk9 wk9Var = (wk9) obj;
                wk9Var.b = true;
                wk9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 14:
                aj3 aj3Var = (aj3) obj;
                if (aj3Var.h != null) {
                    aj3Var.h = null;
                    aj3Var.n.e();
                    ((fj3) obj2).onTransitionAnimationEnd(true, false);
                    aj3Var.e = 1.0f;
                    aj3Var.g();
                    aj3Var.d(false);
                    break;
                }
                break;
            case 15:
                sc1 sc1Var = (sc1) obj;
                ((np9) obj2).setDraw(true);
                if (sc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) sc1Var.getParent()).removeView(sc1Var);
                    break;
                }
                break;
            case 16:
                rf8 rf8Var = (rf8) obj2;
                if (rf8Var != null) {
                    rf8Var.a.t0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                pm.h3(new vf9(this, (byte) 24));
                break;
            case 17:
                ((t0a) obj2).run();
                d1a d1aVar = (d1a) obj;
                vz9 vz9Var = d1aVar.b1;
                if (vz9Var != null) {
                    vz9Var.dismiss();
                    d1aVar.b1 = null;
                    break;
                }
                break;
            case 18:
                l2a l2aVar = (l2a) obj;
                l2aVar.removeView((we5) obj2);
                l2aVar.h.clear();
                l2aVar.b = null;
                l2aVar.c = false;
                ((m2a) l2aVar.n).b.setAllowDrawCursor(true);
                break;
            case 19:
                c7a c7aVar = (c7a) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(c7aVar.C);
                } catch (Exception unused) {
                }
                iy9 iy9Var = c7aVar.D;
                if (iy9Var != null) {
                    pm.r(iy9Var);
                    break;
                }
                break;
            case 20:
                o1b o1bVar = (o1b) obj;
                o1bVar.b = 0.0f;
                o1bVar.invalidate();
                ((qu9) obj2).invalidate();
                break;
            case 21:
                l2a l2aVar2 = (l2a) obj;
                l2aVar2.removeView((we5) obj2);
                l2aVar2.h.clear();
                l2aVar2.b = null;
                l2aVar2.c = false;
                g7b g7bVar = (g7b) l2aVar2.n;
                g7bVar.b.setAllowDrawCursor(true);
                v6b v6bVar = g7bVar.h;
                if (v6bVar != null) {
                    v6bVar.run();
                }
                if (g7bVar.P) {
                    g7bVar.fullScroll(jq7.N1);
                    g7bVar.P = false;
                    break;
                }
                break;
            case 22:
                ddb ddbVar = (ddb) obj;
                ddbVar.b.remove((cdb) obj2);
                ddbVar.r();
                break;
            case 23:
                jjf jjfVar = (jjf) obj;
                jjfVar.removeView((we5) obj2);
                jjfVar.e = null;
                jjfVar.a = null;
                jjfVar.b = false;
                UsersSelectActivity usersSelectActivity = jjfVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.T.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    break;
                }
                break;
            case 24:
                ((zrf) obj2).c();
                break;
            case 25:
                ((Runnable) obj2).run();
                ktf ktfVar = (ktf) obj;
                ktfVar.i0.setScaleX(1.15f);
                ktfVar.i0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ktfVar.i0.getLayoutParams();
                marginLayoutParams.leftMargin = pm.M(10.0f);
                marginLayoutParams.rightMargin = pm.M(10.0f);
                ktfVar.i0.setVisibility(8);
                break;
            case 26:
                TextView textView = ((cwf) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                break;
            case 27:
                ((cwf) obj).removeView((bwf) obj2);
                break;
            default:
                xag xagVar = (xag) obj2;
                xagVar.a.d(1.0f);
                sag.e((View) obj, xagVar);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((mla) obj).setVisibility(0);
                break;
            case 24:
                ((zrf) obj).b();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ t38(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ t38(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
