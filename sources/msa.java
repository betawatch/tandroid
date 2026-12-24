// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class msa implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ msa(KeyEvent.Callback callback, int i, byte b) {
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
                kua kuaVar = (kua) callback;
                kuaVar.V[i].getViewTreeObserver().removeOnPreDrawListener(this);
                kuaVar.O(i);
                break;
            default:
                jpc jpcVar = (jpc) callback;
                r6a r6aVar = jpcVar.j1;
                r6aVar.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = r6aVar.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = r6aVar.getChildAt(i2);
                    r6aVar.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= i) {
                        if (U == 1 && r6aVar.getAdapter() == jpcVar.k1 && (childAt instanceof ec5)) {
                            childAt = ((ec5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        int min = (int) ((Math.min(r6aVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / r6aVar.getMeasuredHeight()) * 100.0f);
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
