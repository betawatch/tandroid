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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz0 b;

    public /* synthetic */ mh(jz0 jz0Var, byte b) {
        this.a = b;
        this.b = jz0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        byte b = this.a;
        byte b2 = 0;
        jz0 jz0Var = this.b;
        switch (b) {
            case 0:
                jz0Var.dismiss();
                break;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = jz0Var.y0;
                if (!jz0Var.L) {
                    jz0Var.L = true;
                    AnimatorSet animatorSet = jz0Var.B0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        jz0Var.B0 = null;
                    }
                    byte b3 = 2;
                    jz0Var.C0 = (byte) 2;
                    jz0Var.B0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(jz0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, Math.max(0, Math.min(cm.n, jz0Var.I())) + cm.M(10.0f) + jz0Var.J() + jz0Var.e);
                    ofFloat.addUpdateListener(new xy0(jz0Var, (byte) 5));
                    jz0Var.B0.playTogether(ofFloat, ObjectAnimator.ofInt(jz0Var.b0, uo.d, 0));
                    jz0Var.B0.setDuration(jz0Var.Z == 4 ? 330L : 180L);
                    jz0Var.B0.setInterpolator(i83.g);
                    jz0Var.B0.addListener(new fo(jz0Var, intValue, b3));
                    v18.e().k(101, 512);
                    jz0Var.B0.start();
                    if (jz0Var.Z == 4 && (num = jz0Var.a0) != null) {
                        int currentTextColor = ((dz0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((dz0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new xy0(jz0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        i83 i83Var = i83.f;
                        ofArgb.setInterpolator(i83Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new zy0(jz0Var, intValue, b2));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(i83Var);
                        ofArgb2.start();
                        break;
                    }
                }
                break;
            case 2:
                jz0Var.dismiss();
                break;
            case 3:
                jz0Var.dismiss();
                break;
            case 4:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    jz0Var.dismiss();
                    break;
                }
                break;
            case 5:
                jz0Var.dismiss();
                break;
            case 6:
                jz0Var.dismiss();
                break;
            case 7:
                jz0Var.dismiss();
                break;
            case 8:
                jz0Var.dismiss();
                break;
            default:
                jz0Var.dismiss();
                break;
        }
    }
}
