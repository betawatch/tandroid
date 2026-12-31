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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gu7 extends sy0 implements ss7 {
    public final fu7 k1;
    public final d79 l1;
    public yjf m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public gu7(Context context, boolean z, yjf yjfVar) {
        super(context, false);
        this.m1 = yjfVar;
        final byte b = 1;
        LinearLayout j = dd8.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        d79 d79Var = new d79(context);
        this.l1 = d79Var;
        d79Var.setScaleType(ImageView.ScaleType.CENTER);
        d79Var.f(R.raw.silent_unmute, 46, 46, null);
        d79Var.d();
        int M = pm.M(72.0f);
        int i = ave.xi;
        ShapeDrawable I = ave.I(M, ave.v0(null, i, false));
        xve M2 = bwe.M(i);
        d79Var.setBackground(I);
        bwe.j(d79Var, I, M2, null, null);
        frameLayout.addView(d79Var, g2i.e(72, 72, 17));
        fu7 fu7Var = new fu7(context);
        this.k1 = fu7Var;
        frameLayout.addView(fu7Var, g2i.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        fu7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: du7
            public final /* synthetic */ gu7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                gu7 gu7Var = this.b;
                switch (b2) {
                    case 0:
                        d79 d79Var2 = gu7Var.l1;
                        if (!d79Var2.b()) {
                            d79Var2.setProgress(0.0f);
                            d79Var2.d();
                            break;
                        }
                        break;
                    default:
                        yjf yjfVar2 = gu7Var.m1;
                        if (yjfVar2 != null) {
                            yjfVar2.a(Boolean.TRUE);
                            gu7Var.m1 = null;
                        }
                        gu7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(frameLayout, g2i.o(-1, ws7.u1));
        TextView textView = new TextView(context);
        int i2 = ave.d5;
        bwe.X(textView, i2, null);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(rf6.M0(2131747418, null));
        textView.setPadding(pm.M(30.0f), 0, pm.M(30.0f), 0);
        j.addView(textView, g2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        bwe.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(rf6.M0(2131747419, null));
        textView2.setPadding(pm.M(30.0f), pm.M(10.0f), pm.M(30.0f), pm.M(21.0f));
        j.addView(textView2, g2i.o(-1, -2));
        j.addView(new c6(R.drawable.msg_message_s, context, rf6.M0(2131747422, null)), g2i.o(-1, -2));
        j.addView(new c6(R.drawable.msg_members_list2, context, rf6.M0(2131747421, null)), g2i.o(-1, -2));
        j.addView(new c6(R.drawable.msg_customize_s, context, rf6.M0(2131747420, null)), g2i.o(-1, -2));
        this.Q = j;
        F(ave.b5);
        TextView textView3 = new TextView(context);
        textView3.setText(rf6.M0(z ? 2131747416 : 2131747417, null));
        textView3.setGravity(17);
        textView3.setTypeface(pm.o());
        textView3.setTextSize(1, 14.0f);
        bwe.X(textView3, ave.Bi, null);
        rq9 e = sue.e(ave.v0(null, i, false), 24.0f);
        xve M3 = bwe.M(i);
        xve e2 = bwe.e(i);
        textView3.setBackground(e);
        bwe.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: du7
            public final /* synthetic */ gu7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                gu7 gu7Var = this.b;
                switch (b2) {
                    case 0:
                        d79 d79Var2 = gu7Var.l1;
                        if (!d79Var2.b()) {
                            d79Var2.setProgress(0.0f);
                            d79Var2.d();
                            break;
                        }
                        break;
                    default:
                        yjf yjfVar2 = gu7Var.m1;
                        if (yjfVar2 != null) {
                            yjfVar2.a(Boolean.TRUE);
                            gu7Var.m1 = null;
                        }
                        gu7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(textView3, g2i.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                ws7.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = gg7.g1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        gg7.g1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = gg7.g1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = gg7.A5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += wi7.c0(i5).O;
                }
                if (this.k1.a(i4)) {
                    d79 d79Var = this.l1;
                    if (d79Var.b()) {
                        return;
                    }
                    d79Var.setProgress(0.0f);
                    d79Var.d();
                }
            }
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        super.dismiss();
        yjf yjfVar = this.m1;
        if (yjfVar != null) {
            yjfVar.a(Boolean.FALSE);
            this.m1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                ws7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
