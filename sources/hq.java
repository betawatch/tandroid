// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                WeakHashMap weakHashMap = zoc.a;
                if (!sqVar2.isAttachedToWindow() || !sqVar2.getGlobalVisibleRect(pqVar.V)) {
                    pqVar.dismiss();
                    break;
                } else {
                    pqVar.s();
                    pqVar.g();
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
                            ((fe1) arrayList.get(b2)).a.g();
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
                jz6 jz6Var = (jz6) obj;
                jz6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = jz6Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    zy6 zy6Var = new zy6(jz6Var, b2);
                    int firstVisiblePosition = jz6Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < jz6Var.V.getChildCount()) {
                        View childAt = jz6Var.V.getChildAt(i);
                        if (jz6Var.Y.contains((r07) jz6Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(jz6Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(zy6Var);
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
                    jz6Var.j(true);
                    break;
                }
            case 5:
                d18 d18Var = (d18) obj;
                d18Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = d18Var.e.getCurrentItem();
                d18Var.h = currentItem;
                d18Var.d(currentItem, 0);
                break;
            default:
                aya ayaVar = (aya) obj;
                g77 g77Var = ayaVar.n;
                if (ayaVar.a() && !g77Var.O) {
                    View view2 = ayaVar.y;
                    if (view2 != null && view2.isShown()) {
                        g77Var.g();
                        break;
                    } else {
                        ayaVar.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
