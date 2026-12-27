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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class btg {
    public static zt4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        zt4 zt4Var = a;
        if (z != (zt4Var != null)) {
            if (z) {
                zt4 zt4Var2 = new zt4(launchActivity);
                byte b = 2;
                zt4Var2.r = new ut4(zt4Var2, b);
                zt4Var2.I = new ArrayList();
                xt4 xt4Var = new xt4(zt4Var2);
                zt4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                zt4Var2.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                gk3 gk3Var = new gk3(launchActivity, xt4Var);
                ((GestureDetector) gk3Var.b).setIsLongpressEnabled(false);
                qfa qfaVar = new qfa(zt4Var2, launchActivity, gk3Var, (byte) 15);
                zt4Var2.a = qfaVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                hrd.s(imageView, fqd.I9, null, PorterDuff.Mode.SRC_IN);
                qfaVar.addView(imageView);
                qfaVar.setVisibility(8);
                zt4Var2.addView(qfaVar, hyg.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                zt4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                zt4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(oo6.M0(2131751569, null));
                textView.setTypeface(an.o());
                textView.setPadding(an.M(24.0f), an.M(19.0f), an.M(24.0f), an.M(19.0f));
                linearLayout.addView(textView, hyg.o(-1, -2));
                pn9 pn9Var = new pn9(launchActivity, null);
                zt4Var2.H = pn9Var;
                pn9Var.setLayoutManager(new vh6());
                pn9Var.setAdapter(new la2(zt4Var2, launchActivity));
                pn9Var.setOnItemClickListener(new to4(zt4Var2, b));
                linearLayout.addView(pn9Var, hyg.l(1.0f, -1, 0));
                zt4Var2.addView(linearLayout, hyg.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                zt4Var2.d();
                zt4Var2.setFitsSystemWindows(true);
                zt4Var2.setWillNotDraw(false);
                a = zt4Var2;
                launchActivity.y0.addView(zt4Var2, new FrameLayout.LayoutParams(-1, -1));
                zt4 zt4Var3 = a;
                zt4Var3.a.setVisibility(0);
                a8b a8bVar = new a8b(new lt4(0.0f));
                a8bVar.m = wr1.k(1000.0f, 750.0f, 0.75f);
                a8bVar.b(new y30(zt4Var3, (byte) 4));
                a8bVar.h();
            } else {
                zt4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                pwa.t1 = z;
                pwa.z();
            }
        }
    }
}
