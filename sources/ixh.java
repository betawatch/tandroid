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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ixh {
    public static rn4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        rn4 rn4Var = a;
        if (z != (rn4Var != null)) {
            if (z) {
                rn4 rn4Var2 = new rn4(launchActivity);
                byte b = 2;
                rn4Var2.r = new mn4(rn4Var2, b);
                rn4Var2.I = new ArrayList();
                pn4 pn4Var = new pn4(rn4Var2);
                rn4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                rn4Var2.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                lh3 lh3Var = new lh3(launchActivity, pn4Var);
                ((GestureDetector) lh3Var.b).setIsLongpressEnabled(false);
                o2a o2aVar = new o2a(rn4Var2, launchActivity, lh3Var, (byte) 16);
                rn4Var2.a = o2aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                bwe.s(imageView, ave.I9, null, PorterDuff.Mode.SRC_IN);
                o2aVar.addView(imageView);
                o2aVar.setVisibility(8);
                rn4Var2.addView(o2aVar, g2i.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                rn4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                rn4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(rf6.M0(2131751569, null));
                textView.setTypeface(pm.o());
                textView.setPadding(pm.M(24.0f), pm.M(19.0f), pm.M(24.0f), pm.M(19.0f));
                linearLayout.addView(textView, g2i.o(-1, -2));
                rb9 rb9Var = new rb9(launchActivity, null);
                rn4Var2.H = rb9Var;
                rb9Var.setLayoutManager(new l86());
                rb9Var.setAdapter(new st((Object) rn4Var2, (Object) launchActivity, (byte) 9));
                rb9Var.setOnItemClickListener(new si4(rn4Var2, b));
                linearLayout.addView(rb9Var, g2i.l(1.0f, -1, 0));
                rn4Var2.addView(linearLayout, g2i.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                rn4Var2.d();
                rn4Var2.setFitsSystemWindows(true);
                rn4Var2.setWillNotDraw(false);
                a = rn4Var2;
                launchActivity.y0.addView(rn4Var2, new FrameLayout.LayoutParams(-1, -1));
                rn4 rn4Var3 = a;
                rn4Var3.a.setVisibility(0);
                ata ataVar = new ata(new dn4(0.0f));
                ataVar.m = vp1.k(1000.0f, 750.0f, 0.75f);
                ataVar.b(new e30(rn4Var3, (byte) 4));
                ataVar.h();
            } else {
                rn4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                oia.t1 = z;
                oia.z();
            }
        }
    }
}
