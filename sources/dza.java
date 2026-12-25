// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dza implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ dza(KeyEvent.Callback callback, int i, byte b) {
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
                a1b a1bVar = (a1b) callback;
                a1bVar.b0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                a1bVar.O(i);
                break;
            default:
                jwc jwcVar = (jwc) callback;
                bda bdaVar = jwcVar.m1;
                bdaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = bdaVar.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = bdaVar.getChildAt(i2);
                    bdaVar.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= i) {
                        if (U == 1 && bdaVar.getAdapter() == jwcVar.n1 && (childAt instanceof rh5)) {
                            childAt = ((rh5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        int min = (int) ((Math.min(bdaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / bdaVar.getMeasuredHeight()) * 100.0f);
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
