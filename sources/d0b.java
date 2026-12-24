// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d0b implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ d0b(KeyEvent.Callback callback, int i, byte b) {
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
                a2b a2bVar = (a2b) callback;
                a2bVar.b0[i].getViewTreeObserver().removeOnPreDrawListener(this);
                a2bVar.O(i);
                break;
            default:
                rxc rxcVar = (rxc) callback;
                bea beaVar = rxcVar.m1;
                beaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = beaVar.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = beaVar.getChildAt(i2);
                    beaVar.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= i) {
                        if (U == 1 && beaVar.getAdapter() == rxcVar.n1 && (childAt instanceof vh5)) {
                            childAt = ((vh5) childAt).getTextView();
                        }
                        childAt.setAlpha(0.0f);
                        int min = (int) ((Math.min(beaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / beaVar.getMeasuredHeight()) * 100.0f);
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
