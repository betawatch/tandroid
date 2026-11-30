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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ur7 extends nx0 implements hq7 {
    public final tr7 l1;
    public final s59 m1;
    public ngc n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ur7(Context context, boolean z, ngc ngcVar) {
        super(context, false);
        this.n1 = ngcVar;
        final byte b = 1;
        LinearLayout i = jl9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        s59 s59Var = new s59(context);
        this.m1 = s59Var;
        s59Var.setScaleType(ImageView.ScaleType.CENTER);
        s59Var.f(R.raw.silent_unmute, 46, 46, null);
        s59Var.d();
        int M = hl.M(72.0f);
        int i2 = xrb.Fi;
        ShapeDrawable K = xrb.K(M, xrb.w0(null, i2, false));
        rsb M2 = vsb.M(i2);
        s59Var.setBackground(K);
        vsb.j(s59Var, K, M2, null, null);
        frameLayout.addView(s59Var, rwe.e(72, 72, 17));
        tr7 tr7Var = new tr7(context);
        this.l1 = tr7Var;
        frameLayout.addView(tr7Var, rwe.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        tr7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: sr7
            public final /* synthetic */ ur7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                ur7 ur7Var = this.b;
                switch (b2) {
                    case 0:
                        s59 s59Var2 = ur7Var.m1;
                        if (!s59Var2.b()) {
                            s59Var2.setProgress(0.0f);
                            s59Var2.d();
                            break;
                        }
                        break;
                    default:
                        ngc ngcVar2 = ur7Var.n1;
                        if (ngcVar2 != null) {
                            ngcVar2.a(Boolean.TRUE);
                            ur7Var.n1 = null;
                        }
                        ur7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(frameLayout, rwe.o(-1, lq7.u1));
        TextView textView = new TextView(context);
        int i3 = xrb.j5;
        vsb.X(textView, i3, null);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(xd6.M0(2131747605, null));
        textView.setPadding(hl.M(30.0f), 0, hl.M(30.0f), 0);
        i.addView(textView, rwe.o(-1, -2));
        TextView textView2 = new TextView(context);
        vsb.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(xd6.M0(2131747606, null));
        textView2.setPadding(hl.M(30.0f), hl.M(10.0f), hl.M(30.0f), hl.M(21.0f));
        i.addView(textView2, rwe.o(-1, -2));
        i.addView(new b6(R.drawable.msg_message_s, context, xd6.M0(2131747609, null)), rwe.o(-1, -2));
        i.addView(new b6(R.drawable.msg_members_list2, context, xd6.M0(2131747608, null)), rwe.o(-1, -2));
        i.addView(new b6(R.drawable.msg_customize_s, context, xd6.M0(2131747607, null)), rwe.o(-1, -2));
        this.O = i;
        L(xrb.h5);
        TextView textView3 = new TextView(context);
        textView3.setText(xd6.M0(z ? 2131747603 : 2131747604, null));
        textView3.setGravity(17);
        textView3.setTypeface(hl.o());
        textView3.setTextSize(1, 14.0f);
        vsb.X(textView3, xrb.Ji, null);
        hf0 e = prb.e(xrb.w0(null, i2, false), 24.0f);
        rsb M3 = vsb.M(i2);
        rsb e2 = vsb.e(i2);
        textView3.setBackground(e);
        vsb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: sr7
            public final /* synthetic */ ur7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ur7 ur7Var = this.b;
                switch (b2) {
                    case 0:
                        s59 s59Var2 = ur7Var.m1;
                        if (!s59Var2.b()) {
                            s59Var2.setProgress(0.0f);
                            s59Var2.d();
                            break;
                        }
                        break;
                    default:
                        ngc ngcVar2 = ur7Var.n1;
                        if (ngcVar2 != null) {
                            ngcVar2.a(Boolean.TRUE);
                            ur7Var.n1 = null;
                        }
                        ur7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(textView3, rwe.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                lq7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void E0() {
        long j = ef7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        ef7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean F0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = ef7.e1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ef7.s5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += uh7.a0(i5).L;
                }
                if (this.l1.a(i4)) {
                    s59 s59Var = this.m1;
                    if (s59Var.b()) {
                        return;
                    }
                    s59Var.setProgress(0.0f);
                    s59Var.d();
                }
            }
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        ngc ngcVar = this.n1;
        if (ngcVar != null) {
            ngcVar.a(Boolean.FALSE);
            this.n1 = null;
            E0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                lq7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
