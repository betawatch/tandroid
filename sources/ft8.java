// default package

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ft8 extends Transition {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ft8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.transition.Transition
    public final void captureEndValues(TransitionValues transitionValues) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (transitionValues.view == photoViewer.U1) {
                    transitionValues.values.put("translationY", Integer.valueOf(photoViewer.X1.getPendingMarginTopDiff()));
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                if (transitionValues.view == secretMediaViewer.b0) {
                    transitionValues.values.put("translationY", Integer.valueOf(secretMediaViewer.c0.getPendingMarginTopDiff()));
                    break;
                }
                break;
            default:
                transitionValues.values.put("start", Boolean.FALSE);
                bob bobVar = (bob) obj;
                transitionValues.values.put("offset", Integer.valueOf(bobVar.b.getTop() + bobVar.X1));
                break;
        }
    }

    @Override // android.transition.Transition
    public final void captureStartValues(TransitionValues transitionValues) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                View view = transitionValues.view;
                ct8 ct8Var = ((PhotoViewer) obj).X1;
                if (view == ct8Var) {
                    transitionValues.values.put("scrollY", Integer.valueOf(ct8Var.getScrollY()));
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = transitionValues.view;
                ct8 ct8Var2 = ((SecretMediaViewer) obj).c0;
                if (view2 == ct8Var2) {
                    transitionValues.values.put("scrollY", Integer.valueOf(ct8Var2.getScrollY()));
                    break;
                }
                break;
            default:
                transitionValues.values.put("start", Boolean.TRUE);
                bob bobVar = (bob) obj;
                transitionValues.values.put("offset", Integer.valueOf(bobVar.b.getTop() + bobVar.X1));
                break;
        }
    }

    @Override // android.transition.Transition
    public final Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        int intValue;
        int intValue2;
        byte b = this.a;
        Object obj = this.b;
        byte b2 = 1;
        byte b3 = 0;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (transitionValues.view == photoViewer.X1) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(((Integer) transitionValues.values.get("scrollY")).intValue(), 0);
                    ofInt.addListener(new et8(this, b3));
                    ofInt.addUpdateListener(new lg6(this, (byte) 19));
                    return ofInt;
                }
                if (transitionValues2.view != photoViewer.U1 || (intValue = ((Integer) transitionValues2.values.get("translationY")).intValue()) == 0) {
                    return null;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(photoViewer.U1, (Property<qt8, Float>) View.TRANSLATION_Y, 0.0f, intValue);
                ofFloat.addListener(new et8(this, b2));
                return ofFloat;
            case 1:
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new d79(this, (byte) 24));
                return ofFloat2;
            case 2:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                if (transitionValues.view == secretMediaViewer.c0) {
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(((Integer) transitionValues.values.get("scrollY")).intValue(), 0);
                    ofInt2.addListener(new yfa(this, b3));
                    ofInt2.addUpdateListener(new d79(this, (byte) 29));
                    return ofInt2;
                }
                if (transitionValues2.view != secretMediaViewer.b0 || (intValue2 = ((Integer) transitionValues2.values.get("translationY")).intValue()) == 0) {
                    return null;
                }
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(secretMediaViewer.b0, (Property<qt8, Float>) View.TRANSLATION_Y, 0.0f, intValue2);
                ofFloat3.addListener(new yfa(this, b2));
                return ofFloat3;
            default:
                int i = ((bob) obj).X1;
                int intValue3 = ((Integer) transitionValues.values.get("offset")).intValue() - ((Integer) transitionValues2.values.get("offset")).intValue();
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat4.setDuration(250L);
                ofFloat4.addUpdateListener(new cp(this, intValue3, i, (byte) 5));
                return ofFloat4;
        }
    }

    private final void a(TransitionValues transitionValues) {
    }

    private final void b(TransitionValues transitionValues) {
    }
}
