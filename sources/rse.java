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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class rse {
    public static fo4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        fo4 fo4Var = a;
        byte b = 1;
        if (z != (fo4Var != null)) {
            if (z) {
                fo4 fo4Var2 = new fo4(launchActivity);
                fo4Var2.r = new zn4(fo4Var2, (byte) 3);
                fo4Var2.F = new ArrayList();
                co4 co4Var = new co4(fo4Var2);
                fo4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                fo4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                oz3 oz3Var = new oz3(launchActivity, co4Var);
                ((GestureDetector) oz3Var.b).setIsLongpressEnabled(false);
                fu fuVar = new fu(fo4Var2, launchActivity, oz3Var, (byte) 14);
                fo4Var2.a = fuVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                uub.s(imageView, wtb.O9, null, PorterDuff.Mode.SRC_IN);
                fuVar.addView(imageView);
                fuVar.setVisibility(8);
                fo4Var2.addView(fuVar, sye.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                fo4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                fo4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(qf6.M0(2131751603, null));
                textView.setTypeface(pl.o());
                textView.setPadding(pl.M(24.0f), pl.M(19.0f), pl.M(24.0f), pl.M(19.0f));
                linearLayout.addView(textView, sye.o(-1, -2));
                mc9 mc9Var = new mc9(launchActivity, null);
                fo4Var2.E = mc9Var;
                mc9Var.setLayoutManager(new w86());
                mc9Var.setAdapter(new q30(fo4Var2, launchActivity));
                mc9Var.setOnItemClickListener(new vj4(fo4Var2, b));
                linearLayout.addView(mc9Var, sye.l(1.0f, -1, 0));
                fo4Var2.addView(linearLayout, sye.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                fo4Var2.d();
                fo4Var2.setFitsSystemWindows(true);
                fo4Var2.setWillNotDraw(false);
                a = fo4Var2;
                launchActivity.v0.addView(fo4Var2, new FrameLayout.LayoutParams(-1, -1));
                fo4 fo4Var3 = a;
                fo4Var3.a.setVisibility(0);
                nva nvaVar = new nva(new qn4(0.0f));
                nvaVar.m = dq1.k(1000.0f, 750.0f, 0.75f);
                nvaVar.b(new g20(fo4Var3, (byte) 4));
                nvaVar.h();
            } else {
                fo4Var.getClass();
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
