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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class fxe {
    public static gp4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        gp4 gp4Var = a;
        byte b = 1;
        if (z != (gp4Var != null)) {
            if (z) {
                gp4 gp4Var2 = new gp4(launchActivity);
                gp4Var2.r = new bp4(gp4Var2, (byte) 2);
                gp4Var2.F = new ArrayList();
                ep4 ep4Var = new ep4(gp4Var2);
                gp4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                gp4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                ul4 ul4Var = new ul4(launchActivity, ep4Var);
                ((GestureDetector) ul4Var.b).setIsLongpressEnabled(false);
                j7a j7aVar = new j7a(gp4Var2, launchActivity, ul4Var, (byte) 15);
                gp4Var2.a = j7aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                xyb.s(imageView, vxb.I9, null, PorterDuff.Mode.SRC_IN);
                j7aVar.addView(imageView);
                j7aVar.setVisibility(8);
                gp4Var2.addView(j7aVar, x2f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                gp4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                gp4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(fi6.M0(2131751605, null));
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(24.0f), bm.M(19.0f), bm.M(24.0f), bm.M(19.0f));
                linearLayout.addView(textView, x2f.o(-1, -2));
                ag9 ag9Var = new ag9(launchActivity, null);
                gp4Var2.E = ag9Var;
                ag9Var.setLayoutManager(new lb6());
                ag9Var.setAdapter(new t82(gp4Var2, launchActivity));
                ag9Var.setOnItemClickListener(new xk4(gp4Var2, b));
                linearLayout.addView(ag9Var, x2f.l(1.0f, -1, 0));
                gp4Var2.addView(linearLayout, x2f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                gp4Var2.d();
                gp4Var2.setFitsSystemWindows(true);
                gp4Var2.setWillNotDraw(false);
                a = gp4Var2;
                launchActivity.v0.addView(gp4Var2, new FrameLayout.LayoutParams(-1, -1));
                gp4 gp4Var3 = a;
                gp4Var3.a.setVisibility(0);
                jza jzaVar = new jza(new so4(0.0f));
                jzaVar.m = ds1.n(1000.0f, 750.0f, 0.75f);
                jzaVar.b(new p20(gp4Var3, (byte) 4));
                jzaVar.h();
            } else {
                gp4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                doa.t1 = z;
                doa.x();
            }
        }
    }
}
