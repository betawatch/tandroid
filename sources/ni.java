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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0 b;

    public /* synthetic */ ni(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        byte b = this.a;
        byte b2 = 0;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                ny0Var.dismiss();
                break;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = ny0Var.y0;
                if (!ny0Var.L) {
                    ny0Var.L = true;
                    AnimatorSet animatorSet = ny0Var.B0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        ny0Var.B0 = null;
                    }
                    byte b3 = 2;
                    ny0Var.C0 = (byte) 2;
                    ny0Var.B0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ny0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, Math.max(0, Math.min(pm.n, ny0Var.I())) + pm.M(10.0f) + ny0Var.L() + ny0Var.e);
                    ofFloat.addUpdateListener(new by0(ny0Var, (byte) 5));
                    ny0Var.B0.playTogether(ofFloat, ObjectAnimator.ofInt(ny0Var.b0, hp.d, 0));
                    ny0Var.B0.setDuration(ny0Var.Z == 4 ? 330L : 180L);
                    ny0Var.B0.setInterpolator(q33.g);
                    ny0Var.B0.addListener(new so(ny0Var, intValue, b3));
                    jq7.e().k(101, 512);
                    ny0Var.B0.start();
                    if (ny0Var.Z == 4 && (num = ny0Var.a0) != null) {
                        int currentTextColor = ((hy0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((hy0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new by0(ny0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        q33 q33Var = q33.f;
                        ofArgb.setInterpolator(q33Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new dy0(ny0Var, intValue, b2));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(q33Var);
                        ofArgb2.start();
                        break;
                    }
                }
                break;
            case 2:
                ny0Var.dismiss();
                break;
            case 3:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    ny0Var.dismiss();
                    break;
                }
                break;
            case 4:
                ny0Var.dismiss();
                break;
            case 5:
                ny0Var.dismiss();
                break;
            case 6:
                ny0Var.dismiss();
                break;
            case 7:
                ny0Var.dismiss();
                break;
            default:
                ny0Var.dismiss();
                break;
        }
    }
}
