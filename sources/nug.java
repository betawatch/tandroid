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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class nug {
    public static au4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        au4 au4Var = a;
        if (z != (au4Var != null)) {
            if (z) {
                au4 au4Var2 = new au4(launchActivity);
                byte b = 2;
                au4Var2.r = new vt4(au4Var2, b);
                au4Var2.I = new ArrayList();
                yt4 yt4Var = new yt4(au4Var2);
                au4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                au4Var2.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                hk3 hk3Var = new hk3(launchActivity, yt4Var);
                ((GestureDetector) hk3Var.b).setIsLongpressEnabled(false);
                pga pgaVar = new pga(au4Var2, launchActivity, hk3Var, (byte) 15);
                au4Var2.a = pgaVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                qsd.s(imageView, ord.I9, null, PorterDuff.Mode.SRC_IN);
                pgaVar.addView(imageView);
                pgaVar.setVisibility(8);
                au4Var2.addView(pgaVar, tzg.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                au4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                au4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(qo6.M0(2131751569, null));
                textView.setTypeface(an.o());
                textView.setPadding(an.M(24.0f), an.M(19.0f), an.M(24.0f), an.M(19.0f));
                linearLayout.addView(textView, tzg.o(-1, -2));
                oo9 oo9Var = new oo9(launchActivity, null);
                au4Var2.H = oo9Var;
                oo9Var.setLayoutManager(new xh6());
                oo9Var.setAdapter(new ma2(au4Var2, launchActivity));
                oo9Var.setOnItemClickListener(new uo4(au4Var2, b));
                linearLayout.addView(oo9Var, tzg.l(1.0f, -1, 0));
                au4Var2.addView(linearLayout, tzg.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                au4Var2.d();
                au4Var2.setFitsSystemWindows(true);
                au4Var2.setWillNotDraw(false);
                a = au4Var2;
                launchActivity.y0.addView(au4Var2, new FrameLayout.LayoutParams(-1, -1));
                au4 au4Var3 = a;
                au4Var3.a.setVisibility(0);
                z8b z8bVar = new z8b(new mt4(0.0f));
                z8bVar.m = xr1.k(1000.0f, 750.0f, 0.75f);
                z8bVar.b(new y30(au4Var3, (byte) 4));
                z8bVar.h();
            } else {
                au4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                pxa.t1 = z;
                pxa.z();
            }
        }
    }
}
