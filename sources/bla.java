// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bla implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ bla(KeyEvent.Callback callback, int i, byte b) {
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
                yma ymaVar = (yma) callback;
                ymaVar.n0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                ymaVar.N(i);
                break;
            default:
                vfc vfcVar = (vfc) callback;
                yz9 yz9Var = vfcVar.n1;
                yz9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = yz9Var.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = yz9Var.getChildAt(i2);
                    yz9Var.getClass();
                    int S = RecyclerView.S(childAt);
                    if (S >= i) {
                        if (S == 1 && yz9Var.getAdapter() == vfcVar.o1 && (childAt instanceof p75)) {
                            childAt = ((p75) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        int min = (int) ((Math.min(yz9Var.getMeasuredHeight(), Math.max(0, childAt.getTop())) / yz9Var.getMeasuredHeight()) * 100.0f);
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
