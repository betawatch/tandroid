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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class rxe {
    public static jp4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        jp4 jp4Var = a;
        byte b = 1;
        if (z != (jp4Var != null)) {
            if (z) {
                jp4 jp4Var2 = new jp4(launchActivity);
                jp4Var2.r = new ep4(jp4Var2, (byte) 2);
                jp4Var2.F = new ArrayList();
                hp4 hp4Var = new hp4(jp4Var2);
                jp4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                jp4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                xl4 xl4Var = new xl4(launchActivity, hp4Var);
                ((GestureDetector) xl4Var.b).setIsLongpressEnabled(false);
                n7a n7aVar = new n7a(jp4Var2, launchActivity, xl4Var, (byte) 15);
                jp4Var2.a = n7aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                gzb.s(imageView, eyb.I9, null, PorterDuff.Mode.SRC_IN);
                n7aVar.addView(imageView);
                n7aVar.setVisibility(8);
                jp4Var2.addView(n7aVar, j3f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                jp4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                jp4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(ii6.M0(2131751605, null));
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(24.0f), bm.M(19.0f), bm.M(24.0f), bm.M(19.0f));
                linearLayout.addView(textView, j3f.o(-1, -2));
                eg9 eg9Var = new eg9(launchActivity, null);
                jp4Var2.E = eg9Var;
                eg9Var.setLayoutManager(new ob6());
                eg9Var.setAdapter(new t82(jp4Var2, launchActivity));
                eg9Var.setOnItemClickListener(new al4(jp4Var2, b));
                linearLayout.addView(eg9Var, j3f.l(1.0f, -1, 0));
                jp4Var2.addView(linearLayout, j3f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                jp4Var2.d();
                jp4Var2.setFitsSystemWindows(true);
                jp4Var2.setWillNotDraw(false);
                a = jp4Var2;
                launchActivity.v0.addView(jp4Var2, new FrameLayout.LayoutParams(-1, -1));
                jp4 jp4Var3 = a;
                jp4Var3.a.setVisibility(0);
                nza nzaVar = new nza(new vo4(0.0f));
                nzaVar.m = ds1.n(1000.0f, 750.0f, 0.75f);
                nzaVar.b(new p20(jp4Var3, (byte) 4));
                nzaVar.h();
            } else {
                jp4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                hoa.t1 = z;
                hoa.x();
            }
        }
    }
}
