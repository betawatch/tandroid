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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class mue {
    public static oo4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        oo4 oo4Var = a;
        byte b = 1;
        if (z != (oo4Var != null)) {
            if (z) {
                oo4 oo4Var2 = new oo4(launchActivity);
                oo4Var2.r = new jo4(oo4Var2, (byte) 2);
                oo4Var2.F = new ArrayList();
                mo4 mo4Var = new mo4(oo4Var2);
                oo4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                oo4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                ad3 ad3Var = new ad3(launchActivity, mo4Var);
                ((GestureDetector) ad3Var.b).setIsLongpressEnabled(false);
                ku kuVar = new ku(oo4Var2, launchActivity, ad3Var, (byte) 14);
                oo4Var2.a = kuVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                qwb.s(imageView, svb.O9, null, PorterDuff.Mode.SRC_IN);
                kuVar.addView(imageView);
                kuVar.setVisibility(8);
                oo4Var2.addView(kuVar, n0f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                oo4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                oo4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(fg6.M0(2131751604, null));
                textView.setTypeface(ul.o());
                textView.setPadding(ul.M(24.0f), ul.M(19.0f), ul.M(24.0f), ul.M(19.0f));
                linearLayout.addView(textView, n0f.o(-1, -2));
                ce9 ce9Var = new ce9(launchActivity, null);
                oo4Var2.E = ce9Var;
                ce9Var.setLayoutManager(new l96());
                ce9Var.setAdapter(new v30(oo4Var2, launchActivity));
                ce9Var.setOnItemClickListener(new hk4(oo4Var2, b));
                linearLayout.addView(ce9Var, n0f.l(1.0f, -1, 0));
                oo4Var2.addView(linearLayout, n0f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                oo4Var2.d();
                oo4Var2.setFitsSystemWindows(true);
                oo4Var2.setWillNotDraw(false);
                a = oo4Var2;
                launchActivity.v0.addView(oo4Var2, new FrameLayout.LayoutParams(-1, -1));
                oo4 oo4Var3 = a;
                oo4Var3.a.setVisibility(0);
                jxa jxaVar = new jxa(new ao4(0.0f));
                jxaVar.m = iq1.l(1000.0f, 750.0f, 0.75f);
                jxaVar.b(new l20(oo4Var3, (byte) 4));
                jxaVar.h();
            } else {
                oo4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                fma.s1 = z;
                fma.x();
            }
        }
    }
}
