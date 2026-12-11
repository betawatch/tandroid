// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class aw7 extends vy0 implements nu7 {
    public final zv7 h1;
    public final ca9 i1;
    public xkc j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public aw7(Context context, boolean z, xkc xkcVar) {
        super(context, false);
        this.j1 = xkcVar;
        final byte b = 1;
        LinearLayout j = gp9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ca9 ca9Var = new ca9(context);
        this.i1 = ca9Var;
        ca9Var.setScaleType(ImageView.ScaleType.CENTER);
        ca9Var.f(R.raw.silent_unmute, 46, 46, null);
        ca9Var.d();
        int M = am.M(72.0f);
        int i = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.x0(null, i, false));
        dxb M2 = hxb.M(i);
        ca9Var.setBackground(K);
        hxb.j(ca9Var, K, M2, null, null);
        frameLayout.addView(ca9Var, b1f.e(72, 72, 17));
        zv7 zv7Var = new zv7(context);
        this.h1 = zv7Var;
        frameLayout.addView(zv7Var, b1f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        zv7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: yv7
            public final /* synthetic */ aw7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                aw7 aw7Var = this.b;
                switch (b2) {
                    case 0:
                        ca9 ca9Var2 = aw7Var.i1;
                        if (!ca9Var2.b()) {
                            ca9Var2.setProgress(0.0f);
                            ca9Var2.d();
                            break;
                        }
                        break;
                    default:
                        xkc xkcVar2 = aw7Var.j1;
                        if (xkcVar2 != null) {
                            xkcVar2.a(Boolean.TRUE);
                            aw7Var.j1 = null;
                        }
                        aw7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(frameLayout, b1f.o(-1, ru7.u1));
        TextView textView = new TextView(context);
        int i2 = jwb.j5;
        hxb.X(textView, i2, null);
        textView.setTypeface(am.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(jh6.M0(2131747544, null));
        textView.setPadding(am.M(30.0f), 0, am.M(30.0f), 0);
        j.addView(textView, b1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        hxb.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(jh6.M0(2131747545, null));
        textView2.setPadding(am.M(30.0f), am.M(10.0f), am.M(30.0f), am.M(21.0f));
        j.addView(textView2, b1f.o(-1, -2));
        j.addView(new b6(R.drawable.msg_message_s, context, jh6.M0(2131747548, null)), b1f.o(-1, -2));
        j.addView(new b6(R.drawable.msg_members_list2, context, jh6.M0(2131747547, null)), b1f.o(-1, -2));
        j.addView(new b6(R.drawable.msg_customize_s, context, jh6.M0(2131747546, null)), b1f.o(-1, -2));
        this.N = j;
        H(jwb.h5);
        TextView textView3 = new TextView(context);
        textView3.setText(jh6.M0(z ? 2131747542 : 2131747543, null));
        textView3.setGravity(17);
        textView3.setTypeface(am.o());
        textView3.setTextSize(1, 14.0f);
        hxb.X(textView3, jwb.Hi, null);
        pg0 e = awb.e(jwb.x0(null, i, false), 24.0f);
        dxb M3 = hxb.M(i);
        dxb e2 = hxb.e(i);
        textView3.setBackground(e);
        hxb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: yv7
            public final /* synthetic */ aw7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                aw7 aw7Var = this.b;
                switch (b2) {
                    case 0:
                        ca9 ca9Var2 = aw7Var.i1;
                        if (!ca9Var2.b()) {
                            ca9Var2.setProgress(0.0f);
                            ca9Var2.d();
                            break;
                        }
                        break;
                    default:
                        xkc xkcVar2 = aw7Var.j1;
                        if (xkcVar2 != null) {
                            xkcVar2.a(Boolean.TRUE);
                            aw7Var.j1 = null;
                        }
                        aw7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(textView3, b1f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                ru7.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = li7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        li7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = li7.e1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = li7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += zk7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    ca9 ca9Var = this.i1;
                    if (ca9Var.b()) {
                        return;
                    }
                    ca9Var.setProgress(0.0f);
                    ca9Var.d();
                }
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        xkc xkcVar = this.j1;
        if (xkcVar != null) {
            xkcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                ru7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
