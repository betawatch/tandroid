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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy0 b;

    public /* synthetic */ fh(qy0 qy0Var, byte b) {
        this.a = b;
        this.b = qy0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        byte b = this.a;
        byte b2 = 0;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                qy0Var.dismiss();
                break;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = qy0Var.v0;
                if (!qy0Var.I) {
                    qy0Var.I = true;
                    AnimatorSet animatorSet = qy0Var.y0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        qy0Var.y0 = null;
                    }
                    byte b3 = 2;
                    qy0Var.z0 = (byte) 2;
                    qy0Var.y0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qy0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, Math.max(0, Math.min(ul.n, qy0Var.K())) + ul.M(10.0f) + qy0Var.L() + qy0Var.e);
                    ofFloat.addUpdateListener(new ey0(qy0Var, (byte) 5));
                    qy0Var.y0.playTogether(ofFloat, ObjectAnimator.ofInt(qy0Var.Y, lo.d, 0));
                    qy0Var.y0.setDuration(qy0Var.W == 4 ? 330L : 180L);
                    qy0Var.y0.setInterpolator(n63.g);
                    qy0Var.y0.addListener(new vn(qy0Var, intValue, b3));
                    yt7.e().k(101, 512);
                    qy0Var.y0.start();
                    if (qy0Var.W == 4 && (num = qy0Var.X) != null) {
                        int currentTextColor = ((ky0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((ky0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new ey0(qy0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        n63 n63Var = n63.f;
                        ofArgb.setInterpolator(n63Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new gy0(qy0Var, intValue, b2));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(n63Var);
                        ofArgb2.start();
                        break;
                    }
                }
                break;
            case 2:
                qy0Var.dismiss();
                break;
            case 3:
                qy0Var.dismiss();
                break;
            case 4:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    qy0Var.dismiss();
                    break;
                }
                break;
            case 5:
                qy0Var.dismiss();
                break;
            case 6:
                qy0Var.dismiss();
                break;
            case 7:
                qy0Var.dismiss();
                break;
            case 8:
                qy0Var.dismiss();
                break;
            default:
                qy0Var.dismiss();
                break;
        }
    }
}
