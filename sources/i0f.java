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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class i0f {
    public static hp4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        hp4 hp4Var = a;
        byte b = 1;
        if (z != (hp4Var != null)) {
            if (z) {
                hp4 hp4Var2 = new hp4(launchActivity);
                hp4Var2.r = new cp4(hp4Var2, (byte) 2);
                hp4Var2.F = new ArrayList();
                fp4 fp4Var = new fp4(hp4Var2);
                hp4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                hp4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                pr4 pr4Var = new pr4(launchActivity, fp4Var);
                ((GestureDetector) pr4Var.b).setIsLongpressEnabled(false);
                k9a k9aVar = new k9a(hp4Var2, launchActivity, pr4Var, (byte) 15);
                hp4Var2.a = k9aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                r1c.s(imageView, p0c.I9, null, PorterDuff.Mode.SRC_IN);
                k9aVar.addView(imageView);
                k9aVar.setVisibility(8);
                hp4Var2.addView(k9aVar, o6f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                hp4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                hp4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(wi6.M0(2131751602, null));
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(24.0f), bm.M(19.0f), bm.M(24.0f), bm.M(19.0f));
                linearLayout.addView(textView, o6f.o(-1, -2));
                bi9 bi9Var = new bi9(launchActivity, null);
                hp4Var2.E = bi9Var;
                bi9Var.setLayoutManager(new cc6());
                bi9Var.setAdapter(new o82(hp4Var2, launchActivity));
                bi9Var.setOnItemClickListener(new wk4(hp4Var2, b));
                linearLayout.addView(bi9Var, o6f.l(1.0f, -1, 0));
                hp4Var2.addView(linearLayout, o6f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                hp4Var2.d();
                hp4Var2.setFitsSystemWindows(true);
                hp4Var2.setWillNotDraw(false);
                a = hp4Var2;
                launchActivity.v0.addView(hp4Var2, new FrameLayout.LayoutParams(-1, -1));
                hp4 hp4Var3 = a;
                hp4Var3.a.setVisibility(0);
                l1b l1bVar = new l1b(new to4(0.0f));
                l1bVar.m = xr1.n(1000.0f, 750.0f, 0.75f);
                l1bVar.b(new p20(hp4Var3, (byte) 4));
                l1bVar.h();
            } else {
                hp4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                hqa.u1 = z;
                hqa.z();
            }
        }
    }
}
