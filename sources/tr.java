// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tr implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tr(Object obj, byte b) {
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
                es esVar = (es) obj;
                if (!esVar.getInternalPopup().a()) {
                    esVar.f.m(vr.b(esVar), vr.a(esVar));
                }
                ViewTreeObserver viewTreeObserver = esVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    ur.a(viewTreeObserver, this);
                    break;
                }
                break;
            case 1:
                bs bsVar = (bs) obj;
                es esVar2 = bsVar.a0;
                WeakHashMap weakHashMap = dme.a;
                if (!esVar2.isAttachedToWindow() || !esVar2.getGlobalVisibleRect(bsVar.Y)) {
                    bsVar.dismiss();
                    break;
                } else {
                    bsVar.r();
                    bsVar.f();
                    break;
                }
                break;
            case 2:
                dg1 dg1Var = (dg1) obj;
                ArrayList arrayList = dg1Var.n;
                if (dg1Var.a() && arrayList.size() > 0 && !((cg1) arrayList.get(0)).a.R) {
                    View view = dg1Var.I;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (b2 < size) {
                            ((cg1) arrayList.get(b2)).a.f();
                            b2++;
                        }
                        break;
                    } else {
                        dg1Var.dismiss();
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
                q77 q77Var = (q77) obj;
                q77Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = q77Var.b0;
                if (hashSet != null && hashSet.size() != 0) {
                    g77 g77Var = new g77(q77Var, b2);
                    int firstVisiblePosition = q77Var.Y.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < q77Var.Y.getChildCount()) {
                        View childAt = q77Var.Y.getChildAt(i);
                        if (q77Var.b0.contains((x87) q77Var.Z.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(q77Var.C0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(g77Var);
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
                    q77Var.j(true);
                    break;
                }
            case 5:
                la8 la8Var = (la8) obj;
                la8Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = la8Var.e.getCurrentItem();
                la8Var.h = currentItem;
                la8Var.d(currentItem, 0);
                break;
            default:
                y8b y8bVar = (y8b) obj;
                lf7 lf7Var = y8bVar.n;
                if (y8bVar.a() && !lf7Var.R) {
                    View view2 = y8bVar.y;
                    if (view2 != null && view2.isShown()) {
                        lf7Var.f();
                        break;
                    } else {
                        y8bVar.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
