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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hxh {
    public static xl4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        xl4 xl4Var = a;
        if (z != (xl4Var != null)) {
            if (z) {
                xl4 xl4Var2 = new xl4(launchActivity);
                byte b = 2;
                xl4Var2.r = new sl4(xl4Var2, b);
                xl4Var2.I = new ArrayList();
                vl4 vl4Var = new vl4(xl4Var2);
                xl4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                xl4Var2.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                ya3 ya3Var = new ya3(launchActivity, vl4Var);
                ((GestureDetector) ya3Var.b).setIsLongpressEnabled(false);
                ey9 ey9Var = new ey9(xl4Var2, launchActivity, ya3Var, (byte) 16);
                xl4Var2.a = ey9Var;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                fwe.s(imageView, eve.I9, null, PorterDuff.Mode.SRC_IN);
                ey9Var.addView(imageView);
                ey9Var.setVisibility(8);
                xl4Var2.addView(ey9Var, f2i.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                xl4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                xl4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(md6.M0(2131751569, null));
                textView.setTypeface(pm.o());
                textView.setPadding(pm.M(24.0f), pm.M(19.0f), pm.M(24.0f), pm.M(19.0f));
                linearLayout.addView(textView, f2i.o(-1, -2));
                a89 a89Var = new a89(launchActivity, null);
                xl4Var2.H = a89Var;
                a89Var.setLayoutManager(new h66());
                a89Var.setAdapter(new st((Object) xl4Var2, (Object) launchActivity, (byte) 9));
                a89Var.setOnItemClickListener(new ah4(xl4Var2, b));
                linearLayout.addView(a89Var, f2i.l(1.0f, -1, 0));
                xl4Var2.addView(linearLayout, f2i.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                xl4Var2.d();
                xl4Var2.setFitsSystemWindows(true);
                xl4Var2.setWillNotDraw(false);
                a = xl4Var2;
                launchActivity.y0.addView(xl4Var2, new FrameLayout.LayoutParams(-1, -1));
                xl4 xl4Var3 = a;
                xl4Var3.a.setVisibility(0);
                eoa eoaVar = new eoa(new jl4(0.0f));
                eoaVar.m = op1.k(1000.0f, 750.0f, 0.75f);
                eoaVar.b(new d30(xl4Var3, (byte) 4));
                eoaVar.h();
            } else {
                xl4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                yda.t1 = z;
                yda.z();
            }
        }
    }
}
