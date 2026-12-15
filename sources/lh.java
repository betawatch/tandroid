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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy0 b;

    public /* synthetic */ lh(vy0 vy0Var, byte b) {
        this.a = b;
        this.b = vy0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        byte b = this.a;
        byte b2 = 0;
        vy0 vy0Var = this.b;
        switch (b) {
            case 0:
                vy0Var.dismiss();
                break;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = vy0Var.v0;
                if (!vy0Var.I) {
                    vy0Var.I = true;
                    AnimatorSet animatorSet = vy0Var.y0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        vy0Var.y0 = null;
                    }
                    byte b3 = 2;
                    vy0Var.z0 = (byte) 2;
                    vy0Var.y0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vy0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, Math.max(0, Math.min(bm.n, vy0Var.K())) + bm.M(10.0f) + vy0Var.L() + vy0Var.e);
                    ofFloat.addUpdateListener(new jy0(vy0Var, (byte) 5));
                    vy0Var.y0.playTogether(ofFloat, ObjectAnimator.ofInt(vy0Var.Y, to.d, 0));
                    vy0Var.y0.setDuration(vy0Var.W == 4 ? 330L : 180L);
                    vy0Var.y0.setInterpolator(f73.g);
                    vy0Var.y0.addListener(new eo(vy0Var, intValue, b3));
                    ov7.e().k(101, 512);
                    vy0Var.y0.start();
                    if (vy0Var.W == 4 && (num = vy0Var.X) != null) {
                        int currentTextColor = ((py0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((py0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new jy0(vy0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        f73 f73Var = f73.f;
                        ofArgb.setInterpolator(f73Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new ly0(vy0Var, intValue, b2));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(f73Var);
                        ofArgb2.start();
                        break;
                    }
                }
                break;
            case 2:
                vy0Var.dismiss();
                break;
            case 3:
                vy0Var.dismiss();
                break;
            case 4:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    vy0Var.dismiss();
                    break;
                }
                break;
            case 5:
                vy0Var.dismiss();
                break;
            case 6:
                vy0Var.dismiss();
                break;
            case 7:
                vy0Var.dismiss();
                break;
            case 8:
                vy0Var.dismiss();
                break;
            default:
                vy0Var.dismiss();
                break;
        }
    }
}
