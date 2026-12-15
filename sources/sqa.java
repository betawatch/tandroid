// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sqa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ sqa(KeyEvent.Callback callback, int i, byte b) {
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
                rsa rsaVar = (rsa) callback;
                rsaVar.n0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                rsaVar.P(i);
                break;
            default:
                gmc gmcVar = (gmc) callback;
                xc9 xc9Var = gmcVar.j1;
                xc9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = xc9Var.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = xc9Var.getChildAt(i2);
                    xc9Var.getClass();
                    int T = RecyclerView.T(childAt);
                    if (T >= i) {
                        if (T == 1 && xc9Var.getAdapter() == gmcVar.k1 && (childAt instanceof vb5)) {
                            childAt = ((vb5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        int min = (int) ((Math.min(xc9Var.getMeasuredHeight(), Math.max(0, childAt.getTop())) / xc9Var.getMeasuredHeight()) * 100.0f);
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
