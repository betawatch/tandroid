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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class q8f {
    public static bt4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        bt4 bt4Var = a;
        byte b = 1;
        if (z != (bt4Var != null)) {
            if (z) {
                bt4 bt4Var2 = new bt4(launchActivity);
                bt4Var2.r = new ws4(bt4Var2, (byte) 2);
                bt4Var2.I = new ArrayList();
                zs4 zs4Var = new zs4(bt4Var2);
                bt4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                bt4Var2.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                hn4 hn4Var = new hn4(launchActivity, zs4Var);
                ((GestureDetector) hn4Var.b).setIsLongpressEnabled(false);
                gfa gfaVar = new gfa(bt4Var2, launchActivity, hn4Var, (byte) 15);
                bt4Var2.a = gfaVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                m7c.s(imageView, j6c.I9, null, PorterDuff.Mode.SRC_IN);
                gfaVar.addView(imageView);
                gfaVar.setVisibility(8);
                bt4Var2.addView(gfaVar, zdf.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                bt4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                bt4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(on6.M0(2131751605, null));
                textView.setTypeface(cm.o());
                textView.setPadding(cm.M(24.0f), cm.M(19.0f), cm.M(24.0f), cm.M(19.0f));
                linearLayout.addView(textView, zdf.o(-1, -2));
                bn9 bn9Var = new bn9(launchActivity, null);
                bt4Var2.H = bn9Var;
                bn9Var.setLayoutManager(new ug6());
                bn9Var.setAdapter(new w92(bt4Var2, launchActivity));
                bn9Var.setOnItemClickListener(new qo4(bt4Var2, b));
                linearLayout.addView(bn9Var, zdf.l(1.0f, -1, 0));
                bt4Var2.addView(linearLayout, zdf.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                bt4Var2.d();
                bt4Var2.setFitsSystemWindows(true);
                bt4Var2.setWillNotDraw(false);
                a = bt4Var2;
                launchActivity.y0.addView(bt4Var2, new FrameLayout.LayoutParams(-1, -1));
                bt4 bt4Var3 = a;
                bt4Var3.a.setVisibility(0);
                j7b j7bVar = new j7b(new ns4(0.0f));
                j7bVar.m = fr1.k(1000.0f, 750.0f, 0.75f);
                j7bVar.b(new z20(bt4Var3, (byte) 4));
                j7bVar.h();
            } else {
                bt4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                hwa.t1 = z;
                hwa.x();
            }
        }
    }
}
