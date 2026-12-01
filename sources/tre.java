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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class tre {
    public static jn4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        jn4 jn4Var = a;
        byte b = 1;
        if (z != (jn4Var != null)) {
            if (z) {
                jn4 jn4Var2 = new jn4(launchActivity);
                jn4Var2.r = new en4(jn4Var2, (byte) 3);
                jn4Var2.F = new ArrayList();
                hn4 hn4Var = new hn4(jn4Var2);
                jn4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                jn4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                sq3 sq3Var = new sq3(launchActivity, hn4Var);
                ((GestureDetector) sq3Var.a).setIsLongpressEnabled(false);
                rt rtVar = new rt(jn4Var2, launchActivity, sq3Var, (byte) 14);
                jn4Var2.a = rtVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                cub.s(imageView, etb.O9, null, PorterDuff.Mode.SRC_IN);
                rtVar.addView(imageView);
                rtVar.setVisibility(8);
                jn4Var2.addView(rtVar, vxe.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                jn4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                jn4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(ue6.M0(2131751603, null));
                textView.setTypeface(gl.o());
                textView.setPadding(gl.M(24.0f), gl.M(19.0f), gl.M(24.0f), gl.M(19.0f));
                linearLayout.addView(textView, vxe.o(-1, -2));
                ub9 ub9Var = new ub9(launchActivity, null);
                jn4Var2.E = ub9Var;
                ub9Var.setLayoutManager(new a86());
                ub9Var.setAdapter(new c30(jn4Var2, launchActivity));
                ub9Var.setOnItemClickListener(new aj4(jn4Var2, b));
                linearLayout.addView(ub9Var, vxe.l(1.0f, -1, 0));
                jn4Var2.addView(linearLayout, vxe.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                jn4Var2.d();
                jn4Var2.setFitsSystemWindows(true);
                jn4Var2.setWillNotDraw(false);
                a = jn4Var2;
                launchActivity.v0.addView(jn4Var2, new FrameLayout.LayoutParams(-1, -1));
                jn4 jn4Var3 = a;
                jn4Var3.a.setVisibility(0);
                uua uuaVar = new uua(new vm4(0.0f));
                uuaVar.m = pp1.j(1000.0f, 750.0f, 0.75f);
                uuaVar.b(new s10(jn4Var3, (byte) 4));
                uuaVar.h();
            } else {
                jn4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                wja.t1 = z;
                wja.x();
            }
        }
    }
}
