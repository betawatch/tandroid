// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jka implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ jka(KeyEvent.Callback callback, int i, byte b) {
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
                tla tlaVar = (tla) callback;
                tlaVar.b0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                tlaVar.O(i);
                break;
            default:
                fjf fjfVar = (fjf) callback;
                u98 u98Var = fjfVar.m1;
                u98Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = u98Var.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = u98Var.getChildAt(i2);
                    u98Var.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= i) {
                        if (U == 1 && u98Var.getAdapter() == fjfVar.n1 && (childAt instanceof qa5)) {
                            childAt = ((qa5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        int min = (int) ((Math.min(u98Var.getMeasuredHeight(), Math.max(0, childAt.getTop())) / u98Var.getMeasuredHeight()) * 100.0f);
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
