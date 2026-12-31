// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                    trVar.f.n(kr.b(trVar), kr.a(trVar));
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
                WeakHashMap weakHashMap = fqf.a;
                if (!trVar2.isAttachedToWindow() || !trVar2.getGlobalVisibleRect(qrVar.Y)) {
                    qrVar.dismiss();
                    break;
                } else {
                    qrVar.s();
                    qrVar.e();
                    break;
                }
                break;
            case 2:
                he1 he1Var = (he1) obj;
                ArrayList arrayList = he1Var.n;
                if (he1Var.a() && arrayList.size() > 0 && !((ge1) arrayList.get(0)).a.R) {
                    View view = he1Var.I;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (b2 < size) {
                            ((ge1) arrayList.get(b2)).a.e();
                            b2++;
                        }
                        break;
                    } else {
                        he1Var.dismiss();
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
                qy6 qy6Var = (qy6) obj;
                qy6Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = qy6Var.b0;
                if (hashSet != null && hashSet.size() != 0) {
                    hy6 hy6Var = new hy6(qy6Var, b2);
                    int firstVisiblePosition = qy6Var.Y.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < qy6Var.Y.getChildCount()) {
                        View childAt = qy6Var.Y.getChildAt(i);
                        if (qy6Var.b0.contains((xz6) qy6Var.Z.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(qy6Var.C0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(hy6Var);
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
                    qy6Var.j(true);
                    break;
                }
            case 5:
                b18 b18Var = (b18) obj;
                b18Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int currentItem = b18Var.e.getCurrentItem();
                b18Var.h = currentItem;
                b18Var.d(currentItem, 0);
                break;
            default:
                yta ytaVar = (yta) obj;
                h67 h67Var = ytaVar.n;
                if (ytaVar.a() && !h67Var.R) {
                    View view2 = ytaVar.y;
                    if (view2 != null && view2.isShown()) {
                        h67Var.e();
                        break;
                    } else {
                        ytaVar.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
