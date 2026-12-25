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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e48 extends h01 implements r28 {
    public final d48 k1;
    public final yi9 l1;
    public cxc m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e48(Context context, boolean z, cxc cxcVar) {
        super(context, false);
        this.m1 = cxcVar;
        final byte b = 1;
        LinearLayout j = hd9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        yi9 yi9Var = new yi9(context);
        this.l1 = yi9Var;
        yi9Var.setScaleType(ImageView.ScaleType.CENTER);
        yi9Var.f(R.raw.silent_unmute, 46, 46, null);
        yi9Var.d();
        int M = cn.M(72.0f);
        int i = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.v0(null, i, false));
        b8c M2 = f8c.M(i);
        yi9Var.setBackground(I);
        f8c.j(yi9Var, I, M2, null, null);
        frameLayout.addView(yi9Var, eff.e(72, 72, 17));
        d48 d48Var = new d48(context);
        this.k1 = d48Var;
        frameLayout.addView(d48Var, eff.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        d48Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: c48
            public final /* synthetic */ e48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                e48 e48Var = this.b;
                switch (b2) {
                    case 0:
                        yi9 yi9Var2 = e48Var.l1;
                        if (!yi9Var2.b()) {
                            yi9Var2.setProgress(0.0f);
                            yi9Var2.d();
                            break;
                        }
                        break;
                    default:
                        cxc cxcVar2 = e48Var.m1;
                        if (cxcVar2 != null) {
                            cxcVar2.a(Boolean.TRUE);
                            e48Var.m1 = null;
                        }
                        e48Var.dismiss();
                        break;
                }
            }
        });
        j.addView(frameLayout, eff.o(-1, v28.u1));
        TextView textView = new TextView(context);
        int i2 = d7c.d5;
        f8c.X(textView, i2, null);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(uo6.M0(2131747451, null));
        textView.setPadding(cn.M(30.0f), 0, cn.M(30.0f), 0);
        j.addView(textView, eff.o(-1, -2));
        TextView textView2 = new TextView(context);
        f8c.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(uo6.M0(2131747452, null));
        textView2.setPadding(cn.M(30.0f), cn.M(10.0f), cn.M(30.0f), cn.M(21.0f));
        j.addView(textView2, eff.o(-1, -2));
        j.addView(new b6(R.drawable.msg_message_s, context, uo6.M0(2131747455, null)), eff.o(-1, -2));
        j.addView(new b6(R.drawable.msg_members_list2, context, uo6.M0(2131747454, null)), eff.o(-1, -2));
        j.addView(new b6(R.drawable.msg_customize_s, context, uo6.M0(2131747453, null)), eff.o(-1, -2));
        this.Q = j;
        H(d7c.b5);
        TextView textView3 = new TextView(context);
        textView3.setText(uo6.M0(z ? 2131747449 : 2131747450, null));
        textView3.setGravity(17);
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 14.0f);
        f8c.X(textView3, d7c.Bi, null);
        k3a e = v6c.e(d7c.v0(null, i, false), 24.0f);
        b8c M3 = f8c.M(i);
        b8c e2 = f8c.e(i);
        textView3.setBackground(e);
        f8c.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: c48
            public final /* synthetic */ e48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                e48 e48Var = this.b;
                switch (b2) {
                    case 0:
                        yi9 yi9Var2 = e48Var.l1;
                        if (!yi9Var2.b()) {
                            yi9Var2.setProgress(0.0f);
                            yi9Var2.d();
                            break;
                        }
                        break;
                    default:
                        cxc cxcVar2 = e48Var.m1;
                        if (cxcVar2 != null) {
                            cxcVar2.a(Boolean.TRUE);
                            e48Var.m1 = null;
                        }
                        e48Var.dismiss();
                        break;
                }
            }
        });
        j.addView(textView3, eff.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                v28.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean A0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = cq7.g1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    public static void z0() {
        long j = cq7.g1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        cq7.g1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = cq7.A5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += qs7.a0(i5).O;
                }
                if (this.k1.a(i4)) {
                    yi9 yi9Var = this.l1;
                    if (yi9Var.b()) {
                        return;
                    }
                    yi9Var.setProgress(0.0f);
                    yi9Var.d();
                }
            }
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        cxc cxcVar = this.m1;
        if (cxcVar != null) {
            cxcVar.a(Boolean.FALSE);
            this.m1 = null;
            z0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                v28.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // h01, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
