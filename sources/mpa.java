// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mpa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ mpa(KeyEvent.Callback callback, int i, byte b) {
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
                kra kraVar = (kra) callback;
                kraVar.n0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                kraVar.P(i);
                break;
            default:
                nkc nkcVar = (nkc) callback;
                t3a t3aVar = nkcVar.j1;
                t3aVar.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = t3aVar.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = t3aVar.getChildAt(i2);
                    t3aVar.getClass();
                    int S = RecyclerView.S(childAt);
                    if (S >= i) {
                        if (S == 1 && t3aVar.getAdapter() == nkcVar.k1 && (childAt instanceof bb5)) {
                            childAt = ((bb5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        int min = (int) ((Math.min(t3aVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / t3aVar.getMeasuredHeight()) * 100.0f);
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
