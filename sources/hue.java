// default package

import android.graphics.PorterDuff;
import android.view.GestureDetector;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class hue {
    public static no4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        no4 no4Var = a;
        byte b = 1;
        if (z != (no4Var != null)) {
            if (z) {
                no4 no4Var2 = new no4(launchActivity);
                no4Var2.r = new io4(no4Var2, (byte) 3);
                no4Var2.F = new ArrayList();
                lo4 lo4Var = new lo4(no4Var2);
                no4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                no4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                or3 or3Var = new or3(launchActivity, lo4Var);
                ((GestureDetector) or3Var.a).setIsLongpressEnabled(false);
                fu fuVar = new fu(no4Var2, launchActivity, or3Var, (byte) 14);
                no4Var2.a = fuVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                jwb.s(imageView, lvb.O9, null, PorterDuff.Mode.SRC_IN);
                fuVar.addView(imageView);
                fuVar.setVisibility(8);
                no4Var2.addView(fuVar, j0f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                no4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                no4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(ag6.M0(2131751603, null));
                textView.setTypeface(pl.o());
                textView.setPadding(pl.M(24.0f), pl.M(19.0f), pl.M(24.0f), pl.M(19.0f));
                linearLayout.addView(textView, j0f.o(-1, -2));
                td9 td9Var = new td9(launchActivity, null);
                no4Var2.E = td9Var;
                td9Var.setLayoutManager(new g96());
                td9Var.setAdapter(new q30(no4Var2, launchActivity));
                td9Var.setOnItemClickListener(new fk4(no4Var2, b));
                linearLayout.addView(td9Var, j0f.l(1.0f, -1, 0));
                no4Var2.addView(linearLayout, j0f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                no4Var2.d();
                no4Var2.setFitsSystemWindows(true);
                no4Var2.setWillNotDraw(false);
                a = no4Var2;
                launchActivity.v0.addView(no4Var2, new FrameLayout.LayoutParams(-1, -1));
                no4 no4Var3 = a;
                no4Var3.a.setVisibility(0);
                axa axaVar = new axa(new zn4(0.0f));
                axaVar.m = cq1.k(1000.0f, 750.0f, 0.75f);
                axaVar.b(new g20(no4Var3, (byte) 4));
                axaVar.h();
            } else {
                no4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                tla.s1 = z;
                tla.x();
            }
        }
    }
}
