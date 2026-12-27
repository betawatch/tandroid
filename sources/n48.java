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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n48 extends d01 implements a38 {
    public final m48 k1;
    public final tj9 l1;
    public qhe m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n48(Context context, boolean z, qhe qheVar) {
        super(context, false);
        this.m1 = qheVar;
        final byte b = 1;
        LinearLayout j = de9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        tj9 tj9Var = new tj9(context);
        this.l1 = tj9Var;
        tj9Var.setScaleType(ImageView.ScaleType.CENTER);
        tj9Var.f(R.raw.silent_unmute, 46, 46, null);
        tj9Var.d();
        int M = an.M(72.0f);
        int i = ord.xi;
        ShapeDrawable I = ord.I(M, ord.v0(null, i, false));
        msd M2 = qsd.M(i);
        tj9Var.setBackground(I);
        qsd.j(tj9Var, I, M2, null, null);
        frameLayout.addView(tj9Var, tzg.e(72, 72, 17));
        m48 m48Var = new m48(context);
        this.k1 = m48Var;
        frameLayout.addView(m48Var, tzg.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        m48Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: l48
            public final /* synthetic */ n48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                n48 n48Var = this.b;
                switch (b2) {
                    case 0:
                        tj9 tj9Var2 = n48Var.l1;
                        if (!tj9Var2.b()) {
                            tj9Var2.setProgress(0.0f);
                            tj9Var2.d();
                            break;
                        }
                        break;
                    default:
                        qhe qheVar2 = n48Var.m1;
                        if (qheVar2 != null) {
                            qheVar2.a(Boolean.TRUE);
                            n48Var.m1 = null;
                        }
                        n48Var.dismiss();
                        break;
                }
            }
        });
        j.addView(frameLayout, tzg.o(-1, e38.u1));
        TextView textView = new TextView(context);
        int i2 = ord.d5;
        qsd.X(textView, i2, null);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(qo6.M0(2131747451, null));
        textView.setPadding(an.M(30.0f), 0, an.M(30.0f), 0);
        j.addView(textView, tzg.o(-1, -2));
        TextView textView2 = new TextView(context);
        qsd.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(qo6.M0(2131747452, null));
        textView2.setPadding(an.M(30.0f), an.M(10.0f), an.M(30.0f), an.M(21.0f));
        j.addView(textView2, tzg.o(-1, -2));
        j.addView(new b6(R.drawable.msg_message_s, context, qo6.M0(2131747455, null)), tzg.o(-1, -2));
        j.addView(new b6(R.drawable.msg_members_list2, context, qo6.M0(2131747454, null)), tzg.o(-1, -2));
        j.addView(new b6(R.drawable.msg_customize_s, context, qo6.M0(2131747453, null)), tzg.o(-1, -2));
        this.Q = j;
        G(ord.b5);
        TextView textView3 = new TextView(context);
        textView3.setText(qo6.M0(z ? 2131747449 : 2131747450, null));
        textView3.setGravity(17);
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 14.0f);
        qsd.X(textView3, ord.Bi, null);
        e4a e = grd.e(ord.v0(null, i, false), 24.0f);
        msd M3 = qsd.M(i);
        msd e2 = qsd.e(i);
        textView3.setBackground(e);
        qsd.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: l48
            public final /* synthetic */ n48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                n48 n48Var = this.b;
                switch (b2) {
                    case 0:
                        tj9 tj9Var2 = n48Var.l1;
                        if (!tj9Var2.b()) {
                            tj9Var2.setProgress(0.0f);
                            tj9Var2.d();
                            break;
                        }
                        break;
                    default:
                        qhe qheVar2 = n48Var.m1;
                        if (qheVar2 != null) {
                            qheVar2.a(Boolean.TRUE);
                            n48Var.m1 = null;
                        }
                        n48Var.dismiss();
                        break;
                }
            }
        });
        j.addView(textView3, tzg.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                e38.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean A0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = kq7.g1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    public static void z0() {
        long j = kq7.g1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        kq7.g1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = kq7.A5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += at7.b0(i5).O;
                }
                if (this.k1.a(i4)) {
                    tj9 tj9Var = this.l1;
                    if (tj9Var.b()) {
                        return;
                    }
                    tj9Var.setProgress(0.0f);
                    tj9Var.d();
                }
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        qhe qheVar = this.m1;
        if (qheVar != null) {
            qheVar.a(Boolean.FALSE);
            this.m1 = null;
            z0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                e38.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
