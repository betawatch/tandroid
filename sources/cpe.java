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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class cpe {
    public static pm4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        pm4 pm4Var = a;
        if (z != (pm4Var != null)) {
            if (z) {
                pm4 pm4Var2 = new pm4(launchActivity);
                pm4Var2.r = new km4(pm4Var2, (byte) 3);
                pm4Var2.F = new ArrayList();
                nm4 nm4Var = new nm4(pm4Var2);
                pm4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                pm4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                dj4 dj4Var = new dj4(launchActivity, nm4Var);
                ((GestureDetector) dj4Var.b).setIsLongpressEnabled(false);
                su suVar = new su(pm4Var2, launchActivity, dj4Var, (byte) 14);
                pm4Var2.a = suVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                asb.s(imageView, brb.O9, null, PorterDuff.Mode.SRC_IN);
                suVar.addView(imageView);
                suVar.setVisibility(8);
                pm4Var2.addView(suVar, dve.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                pm4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                pm4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(nd6.M0(2131751579, null));
                textView.setTypeface(hm.o());
                textView.setPadding(hm.L(24.0f), hm.L(19.0f), hm.L(24.0f), hm.L(19.0f));
                linearLayout.addView(textView, dve.o(-1, -2));
                u99 u99Var = new u99(launchActivity, null);
                pm4Var2.E = u99Var;
                u99Var.setLayoutManager(new v66());
                u99Var.setAdapter(new s30(pm4Var2, launchActivity));
                u99Var.setOnItemClickListener(new mh4(pm4Var2, (byte) 2));
                linearLayout.addView(u99Var, dve.l(1.0f, -1, 0));
                pm4Var2.addView(linearLayout, dve.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                pm4Var2.d();
                pm4Var2.setFitsSystemWindows(true);
                pm4Var2.setWillNotDraw(false);
                a = pm4Var2;
                launchActivity.v0.addView(pm4Var2, new FrameLayout.LayoutParams(-1, -1));
                pm4 pm4Var3 = a;
                pm4Var3.a.setVisibility(0);
                qsa qsaVar = new qsa(new bm4(0.0f));
                qsaVar.m = bq1.j(1000.0f, 750.0f, 0.75f);
                qsaVar.b(new h20(pm4Var3, (byte) 5));
                qsaVar.h();
            } else {
                pm4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                rha.t1 = z;
                rha.x();
            }
        }
    }
}
