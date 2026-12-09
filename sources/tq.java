// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tq implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tq(Object obj, byte b) {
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
                er erVar = (er) obj;
                if (!erVar.getInternalPopup().a()) {
                    erVar.f.m(vq.b(erVar), vq.a(erVar));
                }
                ViewTreeObserver viewTreeObserver = erVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    uq.a(viewTreeObserver, this);
                    break;
                }
                break;
            case 1:
                br brVar = (br) obj;
                er erVar2 = brVar.X;
                WeakHashMap weakHashMap = aqc.a;
                if (!erVar2.isAttachedToWindow() || !erVar2.getGlobalVisibleRect(brVar.V)) {
                    brVar.dismiss();
                    break;
                } else {
                    brVar.s();
                    brVar.g();
                    break;
                }
                break;
            case 2:
                qe1 qe1Var = (qe1) obj;
                ArrayList arrayList = qe1Var.n;
                if (qe1Var.a() && arrayList.size() > 0 && !((pe1) arrayList.get(0)).a.O) {
                    View view = qe1Var.F;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (b2 < size) {
                            ((pe1) arrayList.get(b2)).a.g();
                            b2++;
                        }
                        break;
                    } else {
                        qe1Var.dismiss();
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
                u07 u07Var = (u07) obj;
                u07Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = u07Var.Y;
                if (hashSet != null && hashSet.size() != 0) {
                    k07 k07Var = new k07(u07Var, b2);
                    int firstVisiblePosition = u07Var.V.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < u07Var.V.getChildCount()) {
                        View childAt = u07Var.V.getChildAt(i);
                        if (u07Var.Y.contains((b27) u07Var.W.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(u07Var.z0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(k07Var);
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
                    u07Var.j(true);
                    break;
                }
            case 5:
                q28 q28Var = (q28) obj;
                q28Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = q28Var.e.getCurrentItem();
                q28Var.h = currentItem;
                q28Var.d(currentItem, 0);
                break;
            default:
                fza fzaVar = (fza) obj;
                q87 q87Var = fzaVar.n;
                if (fzaVar.a() && !q87Var.O) {
                    View view2 = fzaVar.y;
                    if (view2 != null && view2.isShown()) {
                        q87Var.g();
                        break;
                    } else {
                        fzaVar.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
