// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class hq implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hq(Object obj, byte b) {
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
                sq sqVar = (sq) obj;
                if (!sqVar.getInternalPopup().a()) {
                    sqVar.f.m(jq.b(sqVar), jq.a(sqVar));
                }
                ViewTreeObserver viewTreeObserver = sqVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    iq.a(viewTreeObserver, this);
                    break;
                }
                break;
            case 1:
                pq pqVar = (pq) obj;
                sq sqVar2 = pqVar.X;
                WeakHashMap weakHashMap = knc.a;
                if (!sqVar2.isAttachedToWindow() || !sqVar2.getGlobalVisibleRect(pqVar.V)) {
                    pqVar.dismiss();
                    break;
                } else {
                    pqVar.s();
                    pqVar.h();
                    break;
                }
                break;
            case 2:
                ge1 ge1Var = (ge1) obj;
                ArrayList arrayList = ge1Var.n;
                if (ge1Var.a() && arrayList.size() > 0 && !((fe1) arrayList.get(0)).a.O) {
                    View view = ge1Var.F;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (b2 < size) {
                            ((fe1) arrayList.get(b2)).a.h();
                            b2++;
                        }
                        break;
                    } else {
                        ge1Var.dismiss();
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
                yy6 yy6Var = (yy6) obj;
                yy6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = yy6Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    oy6 oy6Var = new oy6(yy6Var, b2);
                    int firstVisiblePosition = yy6Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < yy6Var.V.getChildCount()) {
                        View childAt = yy6Var.V.getChildAt(i);
                        if (yy6Var.Y.contains((g07) yy6Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(yy6Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(oy6Var);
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
                    yy6Var.j(true);
                    break;
                }
            case 5:
                wz7 wz7Var = (wz7) obj;
                wz7Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = wz7Var.e.getCurrentItem();
                wz7Var.h = currentItem;
                wz7Var.d(currentItem, 0);
                break;
            default:
                nwa nwaVar = (nwa) obj;
                w67 w67Var = nwaVar.n;
                if (nwaVar.a() && !w67Var.O) {
                    View view2 = nwaVar.y;
                    if (view2 != null && view2.isShown()) {
                        w67Var.h();
                        break;
                    } else {
                        nwaVar.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
