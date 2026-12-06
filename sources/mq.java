// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mq implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mq(Object obj, byte b) {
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
                xq xqVar = (xq) obj;
                if (!xqVar.getInternalPopup().a()) {
                    xqVar.f.m(oq.b(xqVar), oq.a(xqVar));
                }
                ViewTreeObserver viewTreeObserver = xqVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    nq.a(viewTreeObserver, this);
                    break;
                }
                break;
            case 1:
                uq uqVar = (uq) obj;
                xq xqVar2 = uqVar.X;
                WeakHashMap weakHashMap = gpc.a;
                if (!xqVar2.isAttachedToWindow() || !xqVar2.getGlobalVisibleRect(uqVar.V)) {
                    uqVar.dismiss();
                    break;
                } else {
                    uqVar.s();
                    uqVar.g();
                    break;
                }
                break;
            case 2:
                le1 le1Var = (le1) obj;
                ArrayList arrayList = le1Var.n;
                if (le1Var.a() && arrayList.size() > 0 && !((ke1) arrayList.get(0)).a.O) {
                    View view = le1Var.F;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (b2 < size) {
                            ((ke1) arrayList.get(b2)).a.g();
                            b2++;
                        }
                        break;
                    } else {
                        le1Var.dismiss();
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
                pz6 pz6Var = (pz6) obj;
                pz6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = pz6Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    fz6 fz6Var = new fz6(pz6Var, b2);
                    int firstVisiblePosition = pz6Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < pz6Var.V.getChildCount()) {
                        View childAt = pz6Var.V.getChildAt(i);
                        if (pz6Var.Y.contains((x07) pz6Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(pz6Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(fz6Var);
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
                    pz6Var.j(true);
                    break;
                }
            case 5:
                k18 k18Var = (k18) obj;
                k18Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = k18Var.e.getCurrentItem();
                k18Var.h = currentItem;
                k18Var.d(currentItem, 0);
                break;
            default:
                jya jyaVar = (jya) obj;
                m77 m77Var = jyaVar.n;
                if (jyaVar.a() && !m77Var.O) {
                    View view2 = jyaVar.y;
                    if (view2 != null && view2.isShown()) {
                        m77Var.g();
                        break;
                    } else {
                        jyaVar.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
