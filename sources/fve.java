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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class fve {
    public static uo4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        uo4 uo4Var = a;
        byte b = 1;
        if (z != (uo4Var != null)) {
            if (z) {
                uo4 uo4Var2 = new uo4(launchActivity);
                uo4Var2.r = new oo4(uo4Var2, (byte) 2);
                uo4Var2.F = new ArrayList();
                ro4 ro4Var = new ro4(uo4Var2);
                uo4Var2.e = launchActivity.getSharedPreferences("floating_debug", 0);
                uo4Var2.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                wr3 wr3Var = new wr3(launchActivity, ro4Var);
                ((GestureDetector) wr3Var.b).setIsLongpressEnabled(false);
                pu puVar = new pu(uo4Var2, launchActivity, wr3Var, (byte) 14);
                uo4Var2.a = puVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(R.drawable.device_phone_android);
                lxb.s(imageView, nwb.O9, null, PorterDuff.Mode.SRC_IN);
                puVar.addView(imageView);
                puVar.setVisibility(8);
                uo4Var2.addView(puVar, k1f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                uo4Var2.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                uo4Var2.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(kh6.M0(2131751604, null));
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(24.0f), bm.M(19.0f), bm.M(24.0f), bm.M(19.0f));
                linearLayout.addView(textView, k1f.o(-1, -2));
                hf9 hf9Var = new hf9(launchActivity, null);
                uo4Var2.E = hf9Var;
                hf9Var.setLayoutManager(new ra6());
                hf9Var.setAdapter(new a40(uo4Var2, launchActivity));
                hf9Var.setOnItemClickListener(new lk4(uo4Var2, b));
                linearLayout.addView(hf9Var, k1f.l(1.0f, -1, 0));
                uo4Var2.addView(linearLayout, k1f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                uo4Var2.d();
                uo4Var2.setFitsSystemWindows(true);
                uo4Var2.setWillNotDraw(false);
                a = uo4Var2;
                launchActivity.v0.addView(uo4Var2, new FrameLayout.LayoutParams(-1, -1));
                uo4 uo4Var3 = a;
                uo4Var3.a.setVisibility(0);
                fya fyaVar = new fya(new fo4(0.0f));
                fyaVar.m = nq1.l(1000.0f, 750.0f, 0.75f);
                fyaVar.b(new q20(uo4Var3, (byte) 4));
                fyaVar.h();
            } else {
                uo4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                bna.s1 = z;
                bna.x();
            }
        }
    }
}
