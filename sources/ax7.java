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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ax7 extends vy0 implements nv7 {
    public final zw7 h1;
    public final gb9 i1;
    public xmc j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ax7(Context context, boolean z, xmc xmcVar) {
        super(context, false);
        this.j1 = xmcVar;
        final byte b = 1;
        LinearLayout i = ps9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        gb9 gb9Var = new gb9(context);
        this.i1 = gb9Var;
        gb9Var.setScaleType(ImageView.ScaleType.CENTER);
        gb9Var.f(R.raw.silent_unmute, 46, 46, null);
        gb9Var.d();
        int M = bm.M(72.0f);
        int i2 = cyb.xi;
        ShapeDrawable H = cyb.H(M, cyb.v0(null, i2, false));
        azb M2 = ezb.M(i2);
        gb9Var.setBackground(H);
        ezb.j(gb9Var, H, M2, null, null);
        frameLayout.addView(gb9Var, h3f.e(72, 72, 17));
        zw7 zw7Var = new zw7(context);
        this.h1 = zw7Var;
        frameLayout.addView(zw7Var, h3f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        zw7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: yw7
            public final /* synthetic */ ax7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                ax7 ax7Var = this.b;
                switch (b2) {
                    case 0:
                        gb9 gb9Var2 = ax7Var.i1;
                        if (!gb9Var2.b()) {
                            gb9Var2.setProgress(0.0f);
                            gb9Var2.d();
                            break;
                        }
                        break;
                    default:
                        xmc xmcVar2 = ax7Var.j1;
                        if (xmcVar2 != null) {
                            xmcVar2.a(Boolean.TRUE);
                            ax7Var.j1 = null;
                        }
                        ax7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(frameLayout, h3f.o(-1, rv7.u1));
        TextView textView = new TextView(context);
        int i3 = cyb.d5;
        ezb.X(textView, i3, null);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(hi6.M0(2131747528, null));
        textView.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        i.addView(textView, h3f.o(-1, -2));
        TextView textView2 = new TextView(context);
        ezb.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(hi6.M0(2131747529, null));
        textView2.setPadding(bm.M(30.0f), bm.M(10.0f), bm.M(30.0f), bm.M(21.0f));
        i.addView(textView2, h3f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_message_s, context, hi6.M0(2131747532, null)), h3f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_members_list2, context, hi6.M0(2131747531, null)), h3f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_customize_s, context, hi6.M0(2131747530, null)), h3f.o(-1, -2));
        this.N = i;
        I(cyb.b5);
        TextView textView3 = new TextView(context);
        textView3.setText(hi6.M0(z ? 2131747526 : 2131747527, null));
        textView3.setGravity(17);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        ezb.X(textView3, cyb.Bi, null);
        wv9 e = uxb.e(cyb.v0(null, i2, false), 24.0f);
        azb M3 = ezb.M(i2);
        azb e2 = ezb.e(i2);
        textView3.setBackground(e);
        ezb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: yw7
            public final /* synthetic */ ax7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ax7 ax7Var = this.b;
                switch (b2) {
                    case 0:
                        gb9 gb9Var2 = ax7Var.i1;
                        if (!gb9Var2.b()) {
                            gb9Var2.setProgress(0.0f);
                            gb9Var2.d();
                            break;
                        }
                        break;
                    default:
                        xmc xmcVar2 = ax7Var.j1;
                        if (xmcVar2 != null) {
                            xmcVar2.a(Boolean.TRUE);
                            ax7Var.j1 = null;
                        }
                        ax7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(textView3, h3f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                rv7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = lj7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        lj7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = lj7.e1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = lj7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += zl7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    gb9 gb9Var = this.i1;
                    if (gb9Var.b()) {
                        return;
                    }
                    gb9Var.setProgress(0.0f);
                    gb9Var.d();
                }
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        xmc xmcVar = this.j1;
        if (xmcVar != null) {
            xmcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                rv7.f(i).n(this, 2);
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
