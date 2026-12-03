// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gq implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gq(Object obj, byte b) {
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
                rq rqVar = (rq) obj;
                if (!rqVar.getInternalPopup().a()) {
                    rqVar.f.m(iq.b(rqVar), iq.a(rqVar));
                }
                ViewTreeObserver viewTreeObserver = rqVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    hq.a(viewTreeObserver, this);
                    break;
                }
                break;
            case 1:
                oq oqVar = (oq) obj;
                rq rqVar2 = oqVar.X;
                WeakHashMap weakHashMap = jnc.a;
                if (!rqVar2.isAttachedToWindow() || !rqVar2.getGlobalVisibleRect(oqVar.V)) {
                    oqVar.dismiss();
                    break;
                } else {
                    oqVar.s();
                    oqVar.h();
                    break;
                }
                break;
            case 2:
                fe1 fe1Var = (fe1) obj;
                ArrayList arrayList = fe1Var.n;
                if (fe1Var.a() && arrayList.size() > 0 && !((ee1) arrayList.get(0)).a.O) {
                    View view = fe1Var.F;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (b2 < size) {
                            ((ee1) arrayList.get(b2)).a.h();
                            b2++;
                        }
                        break;
                    } else {
                        fe1Var.dismiss();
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
                xy6 xy6Var = (xy6) obj;
                xy6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = xy6Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    ny6 ny6Var = new ny6(xy6Var, b2);
                    int firstVisiblePosition = xy6Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < xy6Var.V.getChildCount()) {
                        View childAt = xy6Var.V.getChildAt(i);
                        if (xy6Var.Y.contains((f07) xy6Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(xy6Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(ny6Var);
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
                    xy6Var.j(true);
                    break;
                }
            case 5:
                vz7 vz7Var = (vz7) obj;
                vz7Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = vz7Var.e.getCurrentItem();
                vz7Var.h = currentItem;
                vz7Var.d(currentItem, 0);
                break;
            default:
                mwa mwaVar = (mwa) obj;
                u67 u67Var = mwaVar.n;
                if (mwaVar.a() && !u67Var.O) {
                    View view2 = mwaVar.y;
                    if (view2 != null && view2.isShown()) {
                        u67Var.h();
                        break;
                    } else {
                        mwaVar.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
