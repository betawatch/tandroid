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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class sre {
    public static kn4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        kn4 kn4Var = a;
        byte b = 1;
        if (z != (kn4Var != null)) {
            if (z) {
                kn4 kn4Var2 = new kn4(launchActivity);
                kn4Var2.r = new fn4(kn4Var2, (byte) 3);
                kn4Var2.F = new ArrayList();
                in4 in4Var = new in4(kn4Var2);
                kn4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                kn4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                tq3 tq3Var = new tq3(launchActivity, in4Var);
                ((GestureDetector) tq3Var.a).setIsLongpressEnabled(false);
                rt rtVar = new rt(kn4Var2, launchActivity, tq3Var, (byte) 14);
                kn4Var2.a = rtVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                aub.s(imageView, ctb.O9, null, PorterDuff.Mode.SRC_IN);
                rtVar.addView(imageView);
                rtVar.setVisibility(8);
                kn4Var2.addView(rtVar, uxe.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                kn4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                kn4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(ve6.M0(2131751603, null));
                textView.setTypeface(gl.o());
                textView.setPadding(gl.M(24.0f), gl.M(19.0f), gl.M(24.0f), gl.M(19.0f));
                linearLayout.addView(textView, uxe.o(-1, -2));
                tb9 tb9Var = new tb9(launchActivity, null);
                kn4Var2.E = tb9Var;
                tb9Var.setLayoutManager(new b86());
                tb9Var.setAdapter(new c30(kn4Var2, launchActivity));
                tb9Var.setOnItemClickListener(new bj4(kn4Var2, b));
                linearLayout.addView(tb9Var, uxe.l(1.0f, -1, 0));
                kn4Var2.addView(linearLayout, uxe.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                kn4Var2.d();
                kn4Var2.setFitsSystemWindows(true);
                kn4Var2.setWillNotDraw(false);
                a = kn4Var2;
                launchActivity.v0.addView(kn4Var2, new FrameLayout.LayoutParams(-1, -1));
                kn4 kn4Var3 = a;
                kn4Var3.a.setVisibility(0);
                tua tuaVar = new tua(new wm4(0.0f));
                tuaVar.m = pp1.j(1000.0f, 750.0f, 0.75f);
                tuaVar.b(new s10(kn4Var3, (byte) 4));
                tuaVar.h();
            } else {
                kn4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                vja.t1 = z;
                vja.x();
            }
        }
    }
}
