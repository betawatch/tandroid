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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ot7 extends ky0 implements as7 {
    public final nt7 h1;
    public final o79 i1;
    public qic j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ot7(Context context, boolean z, qic qicVar) {
        super(context, false);
        this.j1 = qicVar;
        final byte b = 1;
        LinearLayout j = dn9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        o79 o79Var = new o79(context);
        this.i1 = o79Var;
        o79Var.setScaleType(ImageView.ScaleType.CENTER);
        o79Var.f(R.raw.silent_unmute, 46, 46, null);
        o79Var.d();
        int M = ol.M(72.0f);
        int i = xtb.Fi;
        ShapeDrawable K = xtb.K(M, xtb.w0(null, i, false));
        rub M2 = vub.M(i);
        o79Var.setBackground(K);
        vub.j(o79Var, K, M2, null, null);
        frameLayout.addView(o79Var, tye.e(72, 72, 17));
        nt7 nt7Var = new nt7(context);
        this.h1 = nt7Var;
        frameLayout.addView(nt7Var, tye.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        nt7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: lt7
            public final /* synthetic */ ot7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                ot7 ot7Var = this.b;
                switch (b2) {
                    case 0:
                        o79 o79Var2 = ot7Var.i1;
                        if (!o79Var2.b()) {
                            o79Var2.setProgress(0.0f);
                            o79Var2.d();
                            break;
                        }
                        break;
                    default:
                        qic qicVar2 = ot7Var.j1;
                        if (qicVar2 != null) {
                            qicVar2.a(Boolean.TRUE);
                            ot7Var.j1 = null;
                        }
                        ot7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(frameLayout, tye.o(-1, es7.u1));
        TextView textView = new TextView(context);
        int i2 = xtb.j5;
        vub.X(textView, i2, null);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(pf6.M0(2131747600, null));
        textView.setPadding(ol.M(30.0f), 0, ol.M(30.0f), 0);
        j.addView(textView, tye.o(-1, -2));
        TextView textView2 = new TextView(context);
        vub.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(pf6.M0(2131747601, null));
        textView2.setPadding(ol.M(30.0f), ol.M(10.0f), ol.M(30.0f), ol.M(21.0f));
        j.addView(textView2, tye.o(-1, -2));
        j.addView(new b6(R.drawable.msg_message_s, context, pf6.M0(2131747604, null)), tye.o(-1, -2));
        j.addView(new b6(R.drawable.msg_members_list2, context, pf6.M0(2131747603, null)), tye.o(-1, -2));
        j.addView(new b6(R.drawable.msg_customize_s, context, pf6.M0(2131747602, null)), tye.o(-1, -2));
        this.N = j;
        I(xtb.h5);
        TextView textView3 = new TextView(context);
        textView3.setText(pf6.M0(z ? 2131747598 : 2131747599, null));
        textView3.setGravity(17);
        textView3.setTypeface(ol.o());
        textView3.setTextSize(1, 14.0f);
        vub.X(textView3, xtb.Ji, null);
        eg0 e = otb.e(xtb.w0(null, i, false), 24.0f);
        rub M3 = vub.M(i);
        rub e2 = vub.e(i);
        textView3.setBackground(e);
        vub.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: lt7
            public final /* synthetic */ ot7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ot7 ot7Var = this.b;
                switch (b2) {
                    case 0:
                        o79 o79Var2 = ot7Var.i1;
                        if (!o79Var2.b()) {
                            o79Var2.setProgress(0.0f);
                            o79Var2.d();
                            break;
                        }
                        break;
                    default:
                        qic qicVar2 = ot7Var.j1;
                        if (qicVar2 != null) {
                            qicVar2.a(Boolean.TRUE);
                            ot7Var.j1 = null;
                        }
                        ot7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(textView3, tye.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                es7.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = zg7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        zg7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = zg7.e1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = zg7.s5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += pj7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    o79 o79Var = this.i1;
                    if (o79Var.b()) {
                        return;
                    }
                    o79Var.setProgress(0.0f);
                    o79Var.d();
                }
            }
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        qic qicVar = this.j1;
        if (qicVar != null) {
            qicVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                es7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // ky0, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
