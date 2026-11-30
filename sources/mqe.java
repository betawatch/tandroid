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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class mqe {
    public static mm4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        mm4 mm4Var = a;
        byte b = 1;
        if (z != (mm4Var != null)) {
            if (z) {
                mm4 mm4Var2 = new mm4(launchActivity);
                mm4Var2.r = new hm4(mm4Var2, (byte) 3);
                mm4Var2.F = new ArrayList();
                km4 km4Var = new km4(mm4Var2);
                mm4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                mm4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                bj4 bj4Var = new bj4(launchActivity, km4Var);
                ((GestureDetector) bj4Var.b).setIsLongpressEnabled(false);
                st stVar = new st(mm4Var2, launchActivity, bj4Var, (byte) 14);
                mm4Var2.a = stVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                vsb.s(imageView, xrb.O9, null, PorterDuff.Mode.SRC_IN);
                stVar.addView(imageView);
                stVar.setVisibility(8);
                mm4Var2.addView(stVar, rwe.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                mm4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                mm4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(xd6.M0(2131751603, null));
                textView.setTypeface(hl.o());
                textView.setPadding(hl.M(24.0f), hl.M(19.0f), hl.M(24.0f), hl.M(19.0f));
                linearLayout.addView(textView, rwe.o(-1, -2));
                ra9 ra9Var = new ra9(launchActivity, null);
                mm4Var2.E = ra9Var;
                ra9Var.setLayoutManager(new e76());
                ra9Var.setAdapter(new s20(mm4Var2, launchActivity));
                ra9Var.setOnItemClickListener(new di4(mm4Var2, b));
                linearLayout.addView(ra9Var, rwe.l(1.0f, -1, 0));
                mm4Var2.addView(linearLayout, rwe.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                mm4Var2.d();
                mm4Var2.setFitsSystemWindows(true);
                mm4Var2.setWillNotDraw(false);
                a = mm4Var2;
                launchActivity.v0.addView(mm4Var2, new FrameLayout.LayoutParams(-1, -1));
                mm4 mm4Var3 = a;
                mm4Var3.a.setVisibility(0);
                pta ptaVar = new pta(new yl4(0.0f));
                ptaVar.m = dp1.j(1000.0f, 750.0f, 0.75f);
                ptaVar.b(new h10(mm4Var3, (byte) 5));
                ptaVar.h();
            } else {
                mm4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                qia.t1 = z;
                qia.x();
            }
        }
    }
}
