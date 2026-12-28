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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class dlh {
    public static cq4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        cq4 cq4Var = a;
        boolean z3 = false;
        if (z != (cq4Var != null)) {
            if (z) {
                cq4 cq4Var2 = new cq4(launchActivity);
                byte b = 2;
                cq4Var2.r = new xp4(cq4Var2, b);
                cq4Var2.I = new ArrayList();
                aq4 aq4Var = new aq4(cq4Var2);
                cq4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                cq4Var2.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                bf3 bf3Var = new bf3(launchActivity, aq4Var);
                ((GestureDetector) bf3Var.b).setIsLongpressEnabled(false);
                u6a u6aVar = new u6a(cq4Var2, launchActivity, bf3Var, (byte) 16);
                cq4Var2.a = u6aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                cke.s(imageView, aje.I9, null, PorterDuff.Mode.SRC_IN);
                u6aVar.addView(imageView);
                u6aVar.setVisibility(8);
                cq4Var2.addView(u6aVar, nqh.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                cq4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                cq4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(ki6.M0(2131751569, null));
                textView.setTypeface(nm.o());
                textView.setPadding(nm.M(24.0f), nm.M(19.0f), nm.M(24.0f), nm.M(19.0f));
                linearLayout.addView(textView, nqh.o(-1, -2));
                kf9 kf9Var = new kf9(launchActivity, null);
                cq4Var2.H = kf9Var;
                kf9Var.setLayoutManager(new tb6());
                kf9Var.setAdapter(new m82(cq4Var2, launchActivity, z3, (byte) 7));
                kf9Var.setOnItemClickListener(new dl4(cq4Var2, b));
                linearLayout.addView(kf9Var, nqh.l(1.0f, -1, 0));
                cq4Var2.addView(linearLayout, nqh.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                cq4Var2.d();
                cq4Var2.setFitsSystemWindows(true);
                cq4Var2.setWillNotDraw(false);
                a = cq4Var2;
                launchActivity.y0.addView(cq4Var2, new FrameLayout.LayoutParams(-1, -1));
                cq4 cq4Var3 = a;
                cq4Var3.a.setVisibility(0);
                xxa xxaVar = new xxa(new op4(0.0f));
                xxaVar.m = mq1.k(1000.0f, 750.0f, 0.75f);
                xxaVar.b(new j30(cq4Var3, (byte) 4));
                xxaVar.h();
            } else {
                cq4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                fna.t1 = z;
                fna.z();
            }
        }
    }
}
