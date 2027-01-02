// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ir implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ir(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        byte b2 = 0;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                tr trVar = (tr) obj;
                if (!trVar.getInternalPopup().a()) {
                    trVar.f.m(kr.b(trVar), kr.a(trVar));
                }
                ViewTreeObserver viewTreeObserver = trVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    jr.a(viewTreeObserver, this);
                    break;
                }
                break;
            case 1:
                qr qrVar = (qr) obj;
                tr trVar2 = qrVar.a0;
                WeakHashMap weakHashMap = eqf.a;
                if (!trVar2.isAttachedToWindow() || !trVar2.getGlobalVisibleRect(qrVar.Y)) {
                    qrVar.dismiss();
                    break;
                } else {
                    qrVar.r();
                    qrVar.e();
                    break;
                }
                break;
            case 2:
                be1 be1Var = (be1) obj;
                ArrayList arrayList = be1Var.n;
                if (be1Var.a() && arrayList.size() > 0 && !((ae1) arrayList.get(0)).a.R) {
                    View view = be1Var.I;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (b2 < size) {
                            ((ae1) arrayList.get(b2)).a.e();
                            b2++;
                        }
                        break;
                    } else {
                        be1Var.dismiss();
                        break;
                    }
                }
                break;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                externalActionActivity.f();
                ActionBarLayout actionBarLayout = externalActionActivity.c;
                if (actionBarLayout != null) {
                    actionBarLayout.getView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    break;
                }
                break;
            case 4:
                iw6 iw6Var = (iw6) obj;
                iw6Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = iw6Var.b0;
                if (hashSet != null && hashSet.size() != 0) {
                    zv6 zv6Var = new zv6(iw6Var, b2);
                    int firstVisiblePosition = iw6Var.Y.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < iw6Var.Y.getChildCount()) {
                        View childAt = iw6Var.Y.getChildAt(i);
                        if (iw6Var.b0.contains((qx6) iw6Var.Z.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(iw6Var.C0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(zv6Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                        z = z;
                    }
                    break;
                } else {
                    iw6Var.j(true);
                    break;
                }
            case 5:
                ly7 ly7Var = (ly7) obj;
                ly7Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = ly7Var.e.getCurrentItem();
                ly7Var.h = currentItem;
                ly7Var.d(currentItem, 0);
                break;
            default:
                cpa cpaVar = (cpa) obj;
                x37 x37Var = cpaVar.n;
                if (cpaVar.a() && !x37Var.R) {
                    View view2 = cpaVar.y;
                    if (view2 != null && view2.isShown()) {
                        x37Var.e();
                        break;
                    } else {
                        cpaVar.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
