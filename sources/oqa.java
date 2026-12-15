// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class oqa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ oqa(KeyEvent.Callback callback, int i, byte b) {
        this.a = b;
        this.c = callback;
        this.b = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.b;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                nsa nsaVar = (nsa) callback;
                nsaVar.n0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                nsaVar.P(i);
                break;
            default:
                xlc xlcVar = (xlc) callback;
                tc9 tc9Var = xlcVar.j1;
                tc9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = tc9Var.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = tc9Var.getChildAt(i2);
                    tc9Var.getClass();
                    int T = RecyclerView.T(childAt);
                    if (T >= i) {
                        if (T == 1 && tc9Var.getAdapter() == xlcVar.k1 && (childAt instanceof sb5)) {
                            childAt = ((sb5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        int min = (int) ((Math.min(tc9Var.getMeasuredHeight(), Math.max(0, childAt.getTop())) / tc9Var.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                break;
        }
        return true;
    }
}
