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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ag8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public ag8(um9 um9Var, ht4 ht4Var, bo9 bo9Var) {
        this.a = (byte) 9;
        this.c = um9Var;
        this.b = ht4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                ((xne) this.b).a();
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
        byte b2 = 23;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                i5b i5bVar = (i5b) obj;
                i5bVar.setVisibility(8);
                i5bVar.setX(0.0f);
                break;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                bo8 bo8Var = photoViewer.G1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = bo8Var.e;
                bo8Var.f = bitmap != null;
                imageReceiver.e0(bitmap);
                imageReceiver.n0(0, 0, false);
                AnimatorSet animatorSet = bo8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = bo8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                bo8Var.h = true;
                bo8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                bo8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(bo8Var, bo8Var.I, 0.0f, 1.0f));
                bo8Var.s.setDuration(250L);
                bo8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                bo8Var.s.addListener(new zn8(bo8Var, (byte) 0));
                bo8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.E2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.D2, photoViewer.g4, 0.0f));
                photoViewer.E2.setDuration(85L);
                photoViewer.E2.setInterpolator(c93.g);
                photoViewer.E2.addListener(new v48(this, (byte) 14));
                photoViewer.E2.start();
                break;
            case 2:
                ((rt8) obj).h = null;
                ((Runnable) obj2).run();
                break;
            case 3:
                ((w09) obj).u1 = false;
                ((j09) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                break;
            case 4:
                j19 j19Var = (j19) obj;
                j19Var.B2 = false;
                j19Var.A2 = 1.0f;
                j19Var.m2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, q28.d4);
                    ofInt.addUpdateListener(new em(this, drawable, b2));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                break;
            case 5:
                r19 r19Var = (r19) obj;
                PremiumPreviewFragment premiumPreviewFragment = r19Var.n;
                ((o19) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.Y.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != r19Var.e) {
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
                    if (pwa.o() > 0) {
                        an.c4(profileStoriesView);
                        an.i3(new e89(profileStoriesView, (byte) 7), 180L);
                    }
                }
                profileStoriesView.d0 = 1.0f;
                profileStoriesView.invalidate();
                break;
            case 7:
                ik9 ik9Var = (ik9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ik9Var.w0.b(ik9Var.D0, false);
                }
                ik9Var.setRotationY(0.0f);
                ik9Var.E0 = 1.0f;
                break;
            case 8:
                rm9 rm9Var = (rm9) obj;
                v87 v87Var = rm9Var.e;
                if (((ValueAnimator) v87Var.g) != null) {
                    ((pn9) v87Var.e).Z1 = false;
                    ArrayList arrayList = rm9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof pw5) {
                            ((pw5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((vh6) v87Var.f).getClass();
                        bo9.w0(view);
                        ((pn9) v87Var.e).removeView(view);
                        w3h w3hVar = (w3h) v87Var.i;
                        if (w3hVar != null) {
                            w3hVar.d(view);
                        }
                    }
                    ((pn9) v87Var.e).setScrollEnabled(true);
                    ((pn9) v87Var.e).setVerticalScrollBarEnabled(true);
                    boolean z = z31.a;
                    int childCount = ((pn9) v87Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((pn9) v87Var.e).getChildAt(i4);
                        if (childAt2 instanceof pw5) {
                            ((pw5) childAt2).b(false, false);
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
                        if (view2 instanceof pw5) {
                            ((pw5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    sm9 sm9Var = rm9Var.d;
                    if (sm9Var != null) {
                        sm9Var.E();
                    }
                    w3h w3hVar2 = (w3h) v87Var.i;
                    if (w3hVar2 != null) {
                        w3hVar2.a();
                    }
                    ((SparseArray) v87Var.j).clear();
                    v87Var.g = null;
                    break;
                }
                break;
            case 9:
                ht4 ht4Var = (ht4) obj2;
                ht4Var.setAlpha(1.0f);
                bo9.w0(ht4Var);
                um9 um9Var = (um9) obj;
                um9Var.c.remove(ht4Var);
                um9Var.a.removeView(ht4Var);
                break;
            case 10:
                super.onAnimationEnd(animator);
                um9 um9Var2 = (um9) ((v62) obj).d;
                um9Var2.g.remove((AnimatorSet) obj2);
                if (um9Var2.g.isEmpty()) {
                    um9Var2.b.clear();
                    um9Var2.d = true;
                    um9Var2.a.invalidate();
                    break;
                }
                break;
            case 11:
                fx9 fx9Var = (fx9) obj;
                fx9Var.I = false;
                fx9Var.w.setAlpha(1.0f);
                fx9Var.w.s2.setVisibility(0);
                fx9Var.y.s(an.M(22.0f));
                fx9Var.y.setAlpha(q28.d4);
                vd2 vd2Var = fx9Var.s;
                vd2Var.e = true;
                vd2Var.invalidate();
                ((Runnable) obj2).run();
                break;
            case 12:
                j1a j1aVar = (j1a) obj;
                j1aVar.b = true;
                j1aVar.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 13:
                qo3 qo3Var = (qo3) obj;
                if (qo3Var.h != null) {
                    qo3Var.h = null;
                    qo3Var.n.e();
                    ((xo3) obj2).onTransitionAnimationEnd(true, false);
                    qo3Var.e = 1.0f;
                    qo3Var.g();
                    qo3Var.d(false);
                    break;
                }
                break;
            case 14:
                ue1 ue1Var = (ue1) obj;
                ((l6a) obj2).setDraw(true);
                if (ue1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ue1Var.getParent()).removeView(ue1Var);
                    break;
                }
                break;
            case 15:
                zs8 zs8Var = (zs8) obj2;
                if (zs8Var != null) {
                    zs8Var.a.u0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                an.h3(new bx9(this, b2));
                break;
            case 16:
                ((fia) obj2).run();
                pia piaVar = (pia) obj;
                fha fhaVar = piaVar.b1;
                if (fhaVar != null) {
                    fhaVar.dismiss();
                    piaVar.b1 = null;
                    break;
                }
                break;
            case 17:
                fka fkaVar = (fka) obj;
                fkaVar.removeView((ap5) obj2);
                fkaVar.h.clear();
                fkaVar.b = null;
                fkaVar.c = false;
                ((gka) fkaVar.n).b.setAllowDrawCursor(true);
                break;
            case 18:
                hpa hpaVar = (hpa) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(hpaVar.C);
                } catch (Exception unused) {
                }
                oma omaVar = hpaVar.D;
                if (omaVar != null) {
                    an.r(omaVar);
                    break;
                }
                break;
            case 19:
                fmb fmbVar = (fmb) obj;
                fmbVar.b = 0.0f;
                fmbVar.invalidate();
                ((uba) obj2).invalidate();
                break;
            case 20:
                fka fkaVar2 = (fka) obj;
                fkaVar2.removeView((ap5) obj2);
                fkaVar2.h.clear();
                fkaVar2.b = null;
                fkaVar2.c = false;
                nsb nsbVar = (nsb) fkaVar2.n;
                nsbVar.b.setAllowDrawCursor(true);
                csb csbVar = nsbVar.h;
                if (csbVar != null) {
                    csbVar.run();
                }
                if (nsbVar.P) {
                    nsbVar.fullScroll(q28.N1);
                    nsbVar.P = false;
                    break;
                }
                break;
            case 21:
                fyb fybVar = (fyb) obj;
                fybVar.b.remove((eyb) obj2);
                fybVar.i();
                break;
            case 22:
                qfe qfeVar = (qfe) obj;
                qfeVar.removeView((ap5) obj2);
                qfeVar.e = null;
                qfeVar.a = null;
                qfeVar.b = false;
                UsersSelectActivity usersSelectActivity = qfeVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.T.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    break;
                }
                break;
            case 23:
                ((xne) obj2).c();
                break;
            case 24:
                ((Runnable) obj2).run();
                jpe jpeVar = (jpe) obj;
                jpeVar.i0.setScaleX(1.15f);
                jpeVar.i0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jpeVar.i0.getLayoutParams();
                marginLayoutParams.leftMargin = an.M(10.0f);
                marginLayoutParams.rightMargin = an.M(10.0f);
                jpeVar.i0.setVisibility(8);
                break;
            case 25:
                TextView textView = ((fse) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                break;
            case 26:
                ((fse) obj).removeView((ese) obj2);
                break;
            default:
                s7f s7fVar = (s7f) obj2;
                s7fVar.a.d(1.0f);
                o7f.e((View) obj, s7fVar);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((i5b) obj).setVisibility(0);
                break;
            case 23:
                ((xne) obj).b();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ ag8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ ag8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
