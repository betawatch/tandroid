// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class tp implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tp(Object obj, byte b) {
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
                eq eqVar = (eq) obj;
                if (!eqVar.getInternalPopup().a()) {
                    eqVar.f.m(vp.b(eqVar), vp.a(eqVar));
                }
                ViewTreeObserver viewTreeObserver = eqVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    up.a(viewTreeObserver, this);
                    break;
                }
                break;
            case 1:
                bq bqVar = (bq) obj;
                eq eqVar2 = bqVar.X;
                WeakHashMap weakHashMap = pmc.a;
                if (!eqVar2.isAttachedToWindow() || !eqVar2.getGlobalVisibleRect(bqVar.V)) {
                    bqVar.dismiss();
                    break;
                } else {
                    bqVar.s();
                    bqVar.h();
                    break;
                }
                break;
            case 2:
                td1 td1Var = (td1) obj;
                ArrayList arrayList = td1Var.n;
                if (td1Var.a() && arrayList.size() > 0 && !((sd1) arrayList.get(0)).a.O) {
                    View view = td1Var.F;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (b2 < size) {
                            ((sd1) arrayList.get(b2)).a.h();
                            b2++;
                        }
                        break;
                    } else {
                        td1Var.dismiss();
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
                ey6 ey6Var = (ey6) obj;
                ey6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = ey6Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    ux6 ux6Var = new ux6(ey6Var, b2);
                    int firstVisiblePosition = ey6Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < ey6Var.V.getChildCount()) {
                        View childAt = ey6Var.V.getChildAt(i);
                        if (ey6Var.Y.contains((mz6) ey6Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(ey6Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(ux6Var);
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
                    ey6Var.j(true);
                    break;
                }
            case 5:
                gz7 gz7Var = (gz7) obj;
                gz7Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = gz7Var.e.getCurrentItem();
                gz7Var.h = currentItem;
                gz7Var.d(currentItem, 0);
                break;
            default:
                uva uvaVar = (uva) obj;
                b67 b67Var = uvaVar.n;
                if (uvaVar.a() && !b67Var.O) {
                    View view2 = uvaVar.y;
                    if (view2 != null && view2.isShown()) {
                        b67Var.h();
                        break;
                    } else {
                        uvaVar.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
