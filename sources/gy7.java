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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gy7 extends ry0 implements tw7 {
    public final fy7 h1;
    public final fd9 i1;
    public cqc j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public gy7(Context context, boolean z, cqc cqcVar) {
        super(context, false);
        this.j1 = cqcVar;
        final byte b = 1;
        LinearLayout i = nu9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        fd9 fd9Var = new fd9(context);
        this.i1 = fd9Var;
        fd9Var.setScaleType(ImageView.ScaleType.CENTER);
        fd9Var.f(R.raw.silent_unmute, 46, 46, null);
        fd9Var.d();
        int M = bm.M(72.0f);
        int i2 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.v0(null, i2, false));
        n1c M2 = r1c.M(i2);
        fd9Var.setBackground(I);
        r1c.j(fd9Var, I, M2, null, null);
        frameLayout.addView(fd9Var, o6f.e(72, 72, 17));
        fy7 fy7Var = new fy7(context);
        this.h1 = fy7Var;
        frameLayout.addView(fy7Var, o6f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        fy7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ey7
            public final /* synthetic */ gy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                gy7 gy7Var = this.b;
                switch (b2) {
                    case 0:
                        fd9 fd9Var2 = gy7Var.i1;
                        if (!fd9Var2.b()) {
                            fd9Var2.setProgress(0.0f);
                            fd9Var2.d();
                            break;
                        }
                        break;
                    default:
                        cqc cqcVar2 = gy7Var.j1;
                        if (cqcVar2 != null) {
                            cqcVar2.a(Boolean.TRUE);
                            gy7Var.j1 = null;
                        }
                        gy7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(frameLayout, o6f.o(-1, xw7.u1));
        TextView textView = new TextView(context);
        int i3 = p0c.d5;
        r1c.X(textView, i3, null);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(wi6.M0(2131747479, null));
        textView.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        i.addView(textView, o6f.o(-1, -2));
        TextView textView2 = new TextView(context);
        r1c.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(wi6.M0(2131747480, null));
        textView2.setPadding(bm.M(30.0f), bm.M(10.0f), bm.M(30.0f), bm.M(21.0f));
        i.addView(textView2, o6f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_message_s, context, wi6.M0(2131747483, null)), o6f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_members_list2, context, wi6.M0(2131747482, null)), o6f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_customize_s, context, wi6.M0(2131747481, null)), o6f.o(-1, -2));
        this.N = i;
        H(p0c.b5);
        TextView textView3 = new TextView(context);
        textView3.setText(wi6.M0(z ? 2131747477 : 2131747478, null));
        textView3.setGravity(17);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        r1c.X(textView3, p0c.Bi, null);
        tx9 e = g0c.e(p0c.v0(null, i2, false), 24.0f);
        n1c M3 = r1c.M(i2);
        n1c e2 = r1c.e(i2);
        textView3.setBackground(e);
        r1c.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: ey7
            public final /* synthetic */ gy7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                gy7 gy7Var = this.b;
                switch (b2) {
                    case 0:
                        fd9 fd9Var2 = gy7Var.i1;
                        if (!fd9Var2.b()) {
                            fd9Var2.setProgress(0.0f);
                            fd9Var2.d();
                            break;
                        }
                        break;
                    default:
                        cqc cqcVar2 = gy7Var.j1;
                        if (cqcVar2 != null) {
                            cqcVar2.a(Boolean.TRUE);
                            gy7Var.j1 = null;
                        }
                        gy7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(textView3, o6f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                xw7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean A0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = pk7.e1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    public static void z0() {
        long j = pk7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        pk7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = pk7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += en7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    fd9 fd9Var = this.i1;
                    if (fd9Var.b()) {
                        return;
                    }
                    fd9Var.setProgress(0.0f);
                    fd9Var.d();
                }
            }
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        cqc cqcVar = this.j1;
        if (cqcVar != null) {
            cqcVar.a(Boolean.FALSE);
            this.j1 = null;
            z0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                xw7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
