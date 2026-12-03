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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class rse {
    public static do4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        do4 do4Var = a;
        byte b = 1;
        if (z != (do4Var != null)) {
            if (z) {
                do4 do4Var2 = new do4(launchActivity);
                do4Var2.r = new xn4(do4Var2, (byte) 3);
                do4Var2.F = new ArrayList();
                ao4 ao4Var = new ao4(do4Var2);
                do4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                do4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                nz3 nz3Var = new nz3(launchActivity, ao4Var);
                ((GestureDetector) nz3Var.b).setIsLongpressEnabled(false);
                eu euVar = new eu(do4Var2, launchActivity, nz3Var, (byte) 14);
                do4Var2.a = euVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                uub.s(imageView, wtb.O9, null, PorterDuff.Mode.SRC_IN);
                euVar.addView(imageView);
                euVar.setVisibility(8);
                do4Var2.addView(euVar, sye.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                do4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                do4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(of6.M0(2131751603, null));
                textView.setTypeface(ol.o());
                textView.setPadding(ol.M(24.0f), ol.M(19.0f), ol.M(24.0f), ol.M(19.0f));
                linearLayout.addView(textView, sye.o(-1, -2));
                lc9 lc9Var = new lc9(launchActivity, null);
                do4Var2.E = lc9Var;
                lc9Var.setLayoutManager(new u86());
                lc9Var.setAdapter(new p30(do4Var2, launchActivity));
                lc9Var.setOnItemClickListener(new uj4(do4Var2, b));
                linearLayout.addView(lc9Var, sye.l(1.0f, -1, 0));
                do4Var2.addView(linearLayout, sye.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                do4Var2.d();
                do4Var2.setFitsSystemWindows(true);
                do4Var2.setWillNotDraw(false);
                a = do4Var2;
                launchActivity.v0.addView(do4Var2, new FrameLayout.LayoutParams(-1, -1));
                do4 do4Var3 = a;
                do4Var3.a.setVisibility(0);
                mva mvaVar = new mva(new on4(0.0f));
                mvaVar.m = cq1.j(1000.0f, 750.0f, 0.75f);
                mvaVar.b(new f20(do4Var3, (byte) 4));
                mvaVar.h();
            } else {
                do4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                lka.s1 = z;
                lka.x();
            }
        }
    }
}
