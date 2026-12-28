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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ix7 extends dz0 implements uv7 {
    public final hx7 k1;
    public final sa9 l1;
    public d8f m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ix7(Context context, boolean z, d8f d8fVar) {
        super(context, false);
        this.m1 = d8fVar;
        final byte b = 1;
        LinearLayout j = g59.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        sa9 sa9Var = new sa9(context);
        this.l1 = sa9Var;
        sa9Var.setScaleType(ImageView.ScaleType.CENTER);
        sa9Var.f(R.raw.silent_unmute, 46, 46, null);
        sa9Var.d();
        int M = nm.M(72.0f);
        int i = aje.xi;
        ShapeDrawable I = aje.I(M, aje.v0(null, i, false));
        yje M2 = cke.M(i);
        sa9Var.setBackground(I);
        cke.j(sa9Var, I, M2, null, null);
        frameLayout.addView(sa9Var, nqh.e(72, 72, 17));
        hx7 hx7Var = new hx7(context);
        this.k1 = hx7Var;
        frameLayout.addView(hx7Var, nqh.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        hx7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: fx7
            public final /* synthetic */ ix7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                ix7 ix7Var = this.b;
                switch (b2) {
                    case 0:
                        sa9 sa9Var2 = ix7Var.l1;
                        if (!sa9Var2.b()) {
                            sa9Var2.setProgress(0.0f);
                            sa9Var2.d();
                            break;
                        }
                        break;
                    default:
                        d8f d8fVar2 = ix7Var.m1;
                        if (d8fVar2 != null) {
                            d8fVar2.a(Boolean.TRUE);
                            ix7Var.m1 = null;
                        }
                        ix7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(frameLayout, nqh.o(-1, yv7.u1));
        TextView textView = new TextView(context);
        int i2 = aje.d5;
        cke.X(textView, i2, null);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(ki6.M0(2131747451, null));
        textView.setPadding(nm.M(30.0f), 0, nm.M(30.0f), 0);
        j.addView(textView, nqh.o(-1, -2));
        TextView textView2 = new TextView(context);
        cke.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(ki6.M0(2131747452, null));
        textView2.setPadding(nm.M(30.0f), nm.M(10.0f), nm.M(30.0f), nm.M(21.0f));
        j.addView(textView2, nqh.o(-1, -2));
        j.addView(new a6(R.drawable.msg_message_s, context, ki6.M0(2131747455, null)), nqh.o(-1, -2));
        j.addView(new a6(R.drawable.msg_members_list2, context, ki6.M0(2131747454, null)), nqh.o(-1, -2));
        j.addView(new a6(R.drawable.msg_customize_s, context, ki6.M0(2131747453, null)), nqh.o(-1, -2));
        this.Q = j;
        F(aje.b5);
        TextView textView3 = new TextView(context);
        textView3.setText(ki6.M0(z ? 2131747449 : 2131747450, null));
        textView3.setGravity(17);
        textView3.setTypeface(nm.o());
        textView3.setTextSize(1, 14.0f);
        cke.X(textView3, aje.Bi, null);
        wu9 e = sie.e(aje.v0(null, i, false), 24.0f);
        yje M3 = cke.M(i);
        yje e2 = cke.e(i);
        textView3.setBackground(e);
        cke.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: fx7
            public final /* synthetic */ ix7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ix7 ix7Var = this.b;
                switch (b2) {
                    case 0:
                        sa9 sa9Var2 = ix7Var.l1;
                        if (!sa9Var2.b()) {
                            sa9Var2.setProgress(0.0f);
                            sa9Var2.d();
                            break;
                        }
                        break;
                    default:
                        d8f d8fVar2 = ix7Var.m1;
                        if (d8fVar2 != null) {
                            d8fVar2.a(Boolean.TRUE);
                            ix7Var.m1 = null;
                        }
                        ix7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(textView3, nqh.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                yv7.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean A0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = gj7.g1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    public static void z0() {
        long j = gj7.g1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        gj7.g1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = gj7.A5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += xl7.b0(i5).O;
                }
                if (this.k1.a(i4)) {
                    sa9 sa9Var = this.l1;
                    if (sa9Var.b()) {
                        return;
                    }
                    sa9Var.setProgress(0.0f);
                    sa9Var.d();
                }
            }
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        d8f d8fVar = this.m1;
        if (d8fVar != null) {
            d8fVar.a(Boolean.FALSE);
            this.m1 = null;
            z0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                yv7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
