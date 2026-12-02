// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                WeakHashMap weakHashMap = knc.a;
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
                v67 v67Var = nwaVar.n;
                if (nwaVar.a() && !v67Var.O) {
                    View view2 = nwaVar.y;
                    if (view2 != null && view2.isShown()) {
                        v67Var.h();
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
