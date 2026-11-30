// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class up implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ up(Object obj, byte b) {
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
                fq fqVar = (fq) obj;
                if (!fqVar.getInternalPopup().a()) {
                    fqVar.f.l(wp.b(fqVar), wp.a(fqVar));
                }
                ViewTreeObserver viewTreeObserver = fqVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    vp.a(viewTreeObserver, this);
                    break;
                }
                break;
            case 1:
                cq cqVar = (cq) obj;
                fq fqVar2 = cqVar.X;
                WeakHashMap weakHashMap = zjc.a;
                if (!fqVar2.isAttachedToWindow() || !fqVar2.getGlobalVisibleRect(cqVar.V)) {
                    cqVar.dismiss();
                    break;
                } else {
                    cqVar.q();
                    cqVar.g();
                    break;
                }
                break;
            case 2:
                hd1 hd1Var = (hd1) obj;
                ArrayList arrayList = hd1Var.n;
                if (hd1Var.a() && arrayList.size() > 0 && !((gd1) arrayList.get(0)).a.O) {
                    View view = hd1Var.F;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (b2 < size) {
                            ((gd1) arrayList.get(b2)).a.g();
                            b2++;
                        }
                        break;
                    } else {
                        hd1Var.dismiss();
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
                fw6 fw6Var = (fw6) obj;
                fw6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = fw6Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    vv6 vv6Var = new vv6(fw6Var, b2);
                    int firstVisiblePosition = fw6Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < fw6Var.V.getChildCount()) {
                        View childAt = fw6Var.V.getChildAt(i);
                        if (fw6Var.Y.contains((nx6) fw6Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(fw6Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(vv6Var);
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
                    fw6Var.j(true);
                    break;
                }
            case 5:
                uw7 uw7Var = (uw7) obj;
                uw7Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = uw7Var.e.getCurrentItem();
                uw7Var.h = currentItem;
                uw7Var.d(currentItem, 0);
                break;
            default:
                hta htaVar = (hta) obj;
                b47 b47Var = htaVar.n;
                if (htaVar.a() && !b47Var.O) {
                    View view2 = htaVar.y;
                    if (view2 != null && view2.isShown()) {
                        b47Var.g();
                        break;
                    } else {
                        htaVar.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
