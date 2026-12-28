// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz0 b;

    public /* synthetic */ ki(dz0 dz0Var, byte b) {
        this.a = b;
        this.b = dz0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        byte b = this.a;
        byte b2 = 0;
        dz0 dz0Var = this.b;
        switch (b) {
            case 0:
                dz0Var.dismiss();
                break;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = dz0Var.y0;
                if (!dz0Var.L) {
                    dz0Var.L = true;
                    AnimatorSet animatorSet = dz0Var.B0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        dz0Var.B0 = null;
                    }
                    byte b3 = 2;
                    dz0Var.C0 = (byte) 2;
                    dz0Var.B0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dz0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, Math.max(0, Math.min(nm.n, dz0Var.J())) + nm.M(10.0f) + dz0Var.L() + dz0Var.e);
                    ofFloat.addUpdateListener(new ry0(dz0Var, (byte) 5));
                    dz0Var.B0.playTogether(ofFloat, ObjectAnimator.ofInt(dz0Var.b0, fp.d, 0));
                    dz0Var.B0.setDuration(dz0Var.Z == 4 ? 330L : 180L);
                    dz0Var.B0.setInterpolator(h63.g);
                    dz0Var.B0.addListener(new qo(dz0Var, intValue, b3));
                    yv7.e().k(101, 512);
                    dz0Var.B0.start();
                    if (dz0Var.Z == 4 && (num = dz0Var.a0) != null) {
                        int currentTextColor = ((xy0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((xy0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new ry0(dz0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        h63 h63Var = h63.f;
                        ofArgb.setInterpolator(h63Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new ty0(dz0Var, intValue, b2));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(h63Var);
                        ofArgb2.start();
                        break;
                    }
                }
                break;
            case 2:
                dz0Var.dismiss();
                break;
            case 3:
                dz0Var.dismiss();
                break;
            case 4:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    dz0Var.dismiss();
                    break;
                }
                break;
            case 5:
                dz0Var.dismiss();
                break;
            case 6:
                dz0Var.dismiss();
                break;
            case 7:
                dz0Var.dismiss();
                break;
            case 8:
                dz0Var.dismiss();
                break;
            default:
                dz0Var.dismiss();
                break;
        }
    }
}
