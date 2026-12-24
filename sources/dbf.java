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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class dbf {
    public static hu4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        hu4 hu4Var = a;
        if (z != (hu4Var != null)) {
            if (z) {
                hu4 hu4Var2 = new hu4(launchActivity);
                byte b = 2;
                hu4Var2.r = new cu4(hu4Var2, b);
                hu4Var2.I = new ArrayList();
                fu4 fu4Var = new fu4(hu4Var2);
                hu4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                hu4Var2.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                lo4 lo4Var = new lo4(launchActivity, fu4Var);
                ((GestureDetector) lo4Var.b).setIsLongpressEnabled(false);
                wga wgaVar = new wga(hu4Var2, launchActivity, lo4Var, (byte) 15);
                hu4Var2.a = wgaVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                n9c.s(imageView, l8c.I9, null, PorterDuff.Mode.SRC_IN);
                wgaVar.addView(imageView);
                wgaVar.setVisibility(8);
                hu4Var2.addView(wgaVar, mgf.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                hu4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                hu4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(xo6.M0(2131751569, null));
                textView.setTypeface(cn.o());
                textView.setPadding(cn.M(24.0f), cn.M(19.0f), cn.M(24.0f), cn.M(19.0f));
                linearLayout.addView(textView, mgf.o(-1, -2));
                uo9 uo9Var = new uo9(launchActivity, null);
                hu4Var2.H = uo9Var;
                uo9Var.setLayoutManager(new di6());
                uo9Var.setAdapter(new ta2(hu4Var2, launchActivity));
                uo9Var.setOnItemClickListener(new ep4(hu4Var2, b));
                linearLayout.addView(uo9Var, mgf.l(1.0f, -1, 0));
                hu4Var2.addView(linearLayout, mgf.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                hu4Var2.d();
                hu4Var2.setFitsSystemWindows(true);
                hu4Var2.setWillNotDraw(false);
                a = hu4Var2;
                launchActivity.y0.addView(hu4Var2, new FrameLayout.LayoutParams(-1, -1));
                hu4 hu4Var3 = a;
                hu4Var3.a.setVisibility(0);
                g9b g9bVar = new g9b(new tt4(0.0f));
                g9bVar.m = ds1.k(1000.0f, 750.0f, 0.75f);
                g9bVar.b(new a40(hu4Var3, (byte) 4));
                g9bVar.h();
            } else {
                hu4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                yxa.t1 = z;
                yxa.z();
            }
        }
    }
}
