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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class sse {
    public static eo4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        eo4 eo4Var = a;
        byte b = 1;
        if (z != (eo4Var != null)) {
            if (z) {
                eo4 eo4Var2 = new eo4(launchActivity);
                eo4Var2.r = new yn4(eo4Var2, (byte) 3);
                eo4Var2.F = new ArrayList();
                bo4 bo4Var = new bo4(eo4Var2);
                eo4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                eo4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                nz3 nz3Var = new nz3(launchActivity, bo4Var);
                ((GestureDetector) nz3Var.b).setIsLongpressEnabled(false);
                eu euVar = new eu(eo4Var2, launchActivity, nz3Var, (byte) 14);
                eo4Var2.a = euVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                vub.s(imageView, xtb.O9, null, PorterDuff.Mode.SRC_IN);
                euVar.addView(imageView);
                euVar.setVisibility(8);
                eo4Var2.addView(euVar, tye.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                eo4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                eo4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(pf6.M0(2131751603, null));
                textView.setTypeface(ol.o());
                textView.setPadding(ol.M(24.0f), ol.M(19.0f), ol.M(24.0f), ol.M(19.0f));
                linearLayout.addView(textView, tye.o(-1, -2));
                mc9 mc9Var = new mc9(launchActivity, null);
                eo4Var2.E = mc9Var;
                mc9Var.setLayoutManager(new v86());
                mc9Var.setAdapter(new p30(eo4Var2, launchActivity));
                mc9Var.setOnItemClickListener(new vj4(eo4Var2, b));
                linearLayout.addView(mc9Var, tye.l(1.0f, -1, 0));
                eo4Var2.addView(linearLayout, tye.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                eo4Var2.d();
                eo4Var2.setFitsSystemWindows(true);
                eo4Var2.setWillNotDraw(false);
                a = eo4Var2;
                launchActivity.v0.addView(eo4Var2, new FrameLayout.LayoutParams(-1, -1));
                eo4 eo4Var3 = a;
                eo4Var3.a.setVisibility(0);
                nva nvaVar = new nva(new pn4(0.0f));
                nvaVar.m = cq1.j(1000.0f, 750.0f, 0.75f);
                nvaVar.b(new f20(eo4Var3, (byte) 4));
                nvaVar.h();
            } else {
                eo4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                mka.s1 = z;
                mka.x();
            }
        }
    }
}
