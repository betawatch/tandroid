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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class koe {
    public static hm4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        hm4 hm4Var = a;
        byte b = 1;
        if (z != (hm4Var != null)) {
            if (z) {
                hm4 hm4Var2 = new hm4(launchActivity);
                hm4Var2.r = new cm4(hm4Var2, (byte) 3);
                hm4Var2.F = new ArrayList();
                fm4 fm4Var = new fm4(hm4Var2);
                hm4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                hm4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                hk4 hk4Var = new hk4(launchActivity, fm4Var);
                ((GestureDetector) hk4Var.b).setIsLongpressEnabled(false);
                st stVar = new st(hm4Var2, launchActivity, hk4Var, (byte) 14);
                hm4Var2.a = stVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                nrb.s(imageView, pqb.O9, null, PorterDuff.Mode.SRC_IN);
                stVar.addView(imageView);
                stVar.setVisibility(8);
                hm4Var2.addView(stVar, que.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                hm4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                hm4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(sc6.M0(2131751603, null));
                textView.setTypeface(gl.o());
                textView.setPadding(gl.M(24.0f), gl.M(19.0f), gl.M(24.0f), gl.M(19.0f));
                linearLayout.addView(textView, que.o(-1, -2));
                l99 l99Var = new l99(launchActivity, null);
                hm4Var2.E = l99Var;
                l99Var.setLayoutManager(new a66());
                l99Var.setAdapter(new s20(hm4Var2, launchActivity));
                l99Var.setOnItemClickListener(new wh4(hm4Var2, b));
                linearLayout.addView(l99Var, que.l(1.0f, -1, 0));
                hm4Var2.addView(linearLayout, que.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                hm4Var2.d();
                hm4Var2.setFitsSystemWindows(true);
                hm4Var2.setWillNotDraw(false);
                a = hm4Var2;
                launchActivity.v0.addView(hm4Var2, new FrameLayout.LayoutParams(-1, -1));
                hm4 hm4Var3 = a;
                hm4Var3.a.setVisibility(0);
                hsa hsaVar = new hsa(new tl4(0.0f));
                hsaVar.m = dp1.j(1000.0f, 750.0f, 0.75f);
                hsaVar.b(new h10(hm4Var3, (byte) 5));
                hsaVar.h();
            } else {
                hm4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                kha.t1 = z;
                kha.x();
            }
        }
    }
}
