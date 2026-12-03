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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nt7 extends ky0 implements zr7 {
    public final mt7 h1;
    public final n79 i1;
    public pic j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public nt7(Context context, boolean z, pic picVar) {
        super(context, false);
        this.j1 = picVar;
        final byte b = 1;
        LinearLayout j = cn9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        n79 n79Var = new n79(context);
        this.i1 = n79Var;
        n79Var.setScaleType(ImageView.ScaleType.CENTER);
        n79Var.f(R.raw.silent_unmute, 46, 46, null);
        n79Var.d();
        int M = ol.M(72.0f);
        int i = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.w0(null, i, false));
        qub M2 = uub.M(i);
        n79Var.setBackground(K);
        uub.j(n79Var, K, M2, null, null);
        frameLayout.addView(n79Var, sye.e(72, 72, 17));
        mt7 mt7Var = new mt7(context);
        this.h1 = mt7Var;
        frameLayout.addView(mt7Var, sye.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        mt7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: kt7
            public final /* synthetic */ nt7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                nt7 nt7Var = this.b;
                switch (b2) {
                    case 0:
                        n79 n79Var2 = nt7Var.i1;
                        if (!n79Var2.b()) {
                            n79Var2.setProgress(0.0f);
                            n79Var2.d();
                            break;
                        }
                        break;
                    default:
                        pic picVar2 = nt7Var.j1;
                        if (picVar2 != null) {
                            picVar2.a(Boolean.TRUE);
                            nt7Var.j1 = null;
                        }
                        nt7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(frameLayout, sye.o(-1, ds7.u1));
        TextView textView = new TextView(context);
        int i2 = wtb.j5;
        uub.X(textView, i2, null);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(of6.M0(2131747600, null));
        textView.setPadding(ol.M(30.0f), 0, ol.M(30.0f), 0);
        j.addView(textView, sye.o(-1, -2));
        TextView textView2 = new TextView(context);
        uub.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(of6.M0(2131747601, null));
        textView2.setPadding(ol.M(30.0f), ol.M(10.0f), ol.M(30.0f), ol.M(21.0f));
        j.addView(textView2, sye.o(-1, -2));
        j.addView(new b6(R.drawable.msg_message_s, context, of6.M0(2131747604, null)), sye.o(-1, -2));
        j.addView(new b6(R.drawable.msg_members_list2, context, of6.M0(2131747603, null)), sye.o(-1, -2));
        j.addView(new b6(R.drawable.msg_customize_s, context, of6.M0(2131747602, null)), sye.o(-1, -2));
        this.N = j;
        I(wtb.h5);
        TextView textView3 = new TextView(context);
        textView3.setText(of6.M0(z ? 2131747598 : 2131747599, null));
        textView3.setGravity(17);
        textView3.setTypeface(ol.o());
        textView3.setTextSize(1, 14.0f);
        uub.X(textView3, wtb.Ji, null);
        eg0 e = ntb.e(wtb.w0(null, i, false), 24.0f);
        qub M3 = uub.M(i);
        qub e2 = uub.e(i);
        textView3.setBackground(e);
        uub.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: kt7
            public final /* synthetic */ nt7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                nt7 nt7Var = this.b;
                switch (b2) {
                    case 0:
                        n79 n79Var2 = nt7Var.i1;
                        if (!n79Var2.b()) {
                            n79Var2.setProgress(0.0f);
                            n79Var2.d();
                            break;
                        }
                        break;
                    default:
                        pic picVar2 = nt7Var.j1;
                        if (picVar2 != null) {
                            picVar2.a(Boolean.TRUE);
                            nt7Var.j1 = null;
                        }
                        nt7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(textView3, sye.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                ds7.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = yg7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        yg7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = yg7.e1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = yg7.s5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += oj7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    n79 n79Var = this.i1;
                    if (n79Var.b()) {
                        return;
                    }
                    n79Var.setProgress(0.0f);
                    n79Var.d();
                }
            }
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        pic picVar = this.j1;
        if (picVar != null) {
            picVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                ds7.f(i).n(this, 2);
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
