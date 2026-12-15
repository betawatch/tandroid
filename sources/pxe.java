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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class pxe {
    public static ip4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        ip4 ip4Var = a;
        byte b = 1;
        if (z != (ip4Var != null)) {
            if (z) {
                ip4 ip4Var2 = new ip4(launchActivity);
                ip4Var2.r = new dp4(ip4Var2, (byte) 2);
                ip4Var2.F = new ArrayList();
                gp4 gp4Var = new gp4(ip4Var2);
                ip4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                ip4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                wl4 wl4Var = new wl4(launchActivity, gp4Var);
                ((GestureDetector) wl4Var.b).setIsLongpressEnabled(false);
                m7a m7aVar = new m7a(ip4Var2, launchActivity, wl4Var, (byte) 15);
                ip4Var2.a = m7aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                ezb.s(imageView, cyb.I9, null, PorterDuff.Mode.SRC_IN);
                m7aVar.addView(imageView);
                m7aVar.setVisibility(8);
                ip4Var2.addView(m7aVar, h3f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                ip4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                ip4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(hi6.M0(2131751605, null));
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(24.0f), bm.M(19.0f), bm.M(24.0f), bm.M(19.0f));
                linearLayout.addView(textView, h3f.o(-1, -2));
                dg9 dg9Var = new dg9(launchActivity, null);
                ip4Var2.E = dg9Var;
                dg9Var.setLayoutManager(new nb6());
                dg9Var.setAdapter(new t82(ip4Var2, launchActivity));
                dg9Var.setOnItemClickListener(new zk4(ip4Var2, b));
                linearLayout.addView(dg9Var, h3f.l(1.0f, -1, 0));
                ip4Var2.addView(linearLayout, h3f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                ip4Var2.d();
                ip4Var2.setFitsSystemWindows(true);
                ip4Var2.setWillNotDraw(false);
                a = ip4Var2;
                launchActivity.v0.addView(ip4Var2, new FrameLayout.LayoutParams(-1, -1));
                ip4 ip4Var3 = a;
                ip4Var3.a.setVisibility(0);
                mza mzaVar = new mza(new uo4(0.0f));
                mzaVar.m = ds1.n(1000.0f, 750.0f, 0.75f);
                mzaVar.b(new p20(ip4Var3, (byte) 4));
                mzaVar.h();
            } else {
                ip4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                goa.t1 = z;
                goa.x();
            }
        }
    }
}
