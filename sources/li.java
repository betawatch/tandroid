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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d01 b;

    public /* synthetic */ li(d01 d01Var, byte b) {
        this.a = b;
        this.b = d01Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        byte b = this.a;
        byte b2 = 0;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                d01Var.dismiss();
                break;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = d01Var.y0;
                if (!d01Var.L) {
                    d01Var.L = true;
                    AnimatorSet animatorSet = d01Var.B0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        d01Var.B0 = null;
                    }
                    byte b3 = 2;
                    d01Var.C0 = (byte) 2;
                    d01Var.B0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(d01Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, Math.max(0, Math.min(an.n, d01Var.I())) + an.M(10.0f) + d01Var.K() + d01Var.e);
                    ofFloat.addUpdateListener(new rz0(d01Var, (byte) 5));
                    d01Var.B0.playTogether(ofFloat, ObjectAnimator.ofInt(d01Var.b0, sp.d, 0));
                    d01Var.B0.setDuration(d01Var.Z == 4 ? 330L : 180L);
                    d01Var.B0.setInterpolator(c93.g);
                    d01Var.B0.addListener(new dp(d01Var, intValue, b3));
                    q28.e().k(101, 512);
                    d01Var.B0.start();
                    if (d01Var.Z == 4 && (num = d01Var.a0) != null) {
                        int currentTextColor = ((xz0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((xz0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new rz0(d01Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        c93 c93Var = c93.f;
                        ofArgb.setInterpolator(c93Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new tz0(d01Var, intValue, b2));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(c93Var);
                        ofArgb2.start();
                        break;
                    }
                }
                break;
            case 2:
                d01Var.dismiss();
                break;
            case 3:
                d01Var.dismiss();
                break;
            case 4:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    d01Var.dismiss();
                    break;
                }
                break;
            case 5:
                d01Var.dismiss();
                break;
            case 6:
                d01Var.dismiss();
                break;
            case 7:
                d01Var.dismiss();
                break;
            case 8:
                d01Var.dismiss();
                break;
            default:
                d01Var.dismiss();
                break;
        }
    }
}
