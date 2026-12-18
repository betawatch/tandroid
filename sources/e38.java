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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e38 extends jz0 implements r18 {
    public final d38 k1;
    public final ei9 l1;
    public yvc m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e38(Context context, boolean z, yvc yvcVar) {
        super(context, false);
        this.m1 = yvcVar;
        final byte b = 1;
        LinearLayout k = le9.k(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ei9 ei9Var = new ei9(context);
        this.l1 = ei9Var;
        ei9Var.setScaleType(ImageView.ScaleType.CENTER);
        ei9Var.f(R.raw.silent_unmute, 46, 46, null);
        ei9Var.d();
        int M = cm.M(72.0f);
        int i = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.v0(null, i, false));
        i7c M2 = m7c.M(i);
        ei9Var.setBackground(H);
        m7c.j(ei9Var, H, M2, null, null);
        frameLayout.addView(ei9Var, zdf.e(72, 72, 17));
        d38 d38Var = new d38(context);
        this.k1 = d38Var;
        frameLayout.addView(d38Var, zdf.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        d38Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: c38
            public final /* synthetic */ e38 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                e38 e38Var = this.b;
                switch (b2) {
                    case 0:
                        ei9 ei9Var2 = e38Var.l1;
                        if (!ei9Var2.b()) {
                            ei9Var2.setProgress(0.0f);
                            ei9Var2.d();
                            break;
                        }
                        break;
                    default:
                        yvc yvcVar2 = e38Var.m1;
                        if (yvcVar2 != null) {
                            yvcVar2.a(Boolean.TRUE);
                            e38Var.m1 = null;
                        }
                        e38Var.dismiss();
                        break;
                }
            }
        });
        k.addView(frameLayout, zdf.o(-1, v18.u1));
        TextView textView = new TextView(context);
        int i2 = j6c.d5;
        m7c.X(textView, i2, null);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(on6.M0(2131747492, null));
        textView.setPadding(cm.M(30.0f), 0, cm.M(30.0f), 0);
        k.addView(textView, zdf.o(-1, -2));
        TextView textView2 = new TextView(context);
        m7c.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(on6.M0(2131747493, null));
        textView2.setPadding(cm.M(30.0f), cm.M(10.0f), cm.M(30.0f), cm.M(21.0f));
        k.addView(textView2, zdf.o(-1, -2));
        k.addView(new b6(R.drawable.msg_message_s, context, on6.M0(2131747496, null)), zdf.o(-1, -2));
        k.addView(new b6(R.drawable.msg_members_list2, context, on6.M0(2131747495, null)), zdf.o(-1, -2));
        k.addView(new b6(R.drawable.msg_customize_s, context, on6.M0(2131747494, null)), zdf.o(-1, -2));
        this.Q = k;
        G(j6c.b5);
        TextView textView3 = new TextView(context);
        textView3.setText(on6.M0(z ? 2131747490 : 2131747491, null));
        textView3.setGravity(17);
        textView3.setTypeface(cm.o());
        textView3.setTextSize(1, 14.0f);
        m7c.X(textView3, j6c.Bi, null);
        w2a e = b6c.e(j6c.v0(null, i, false), 24.0f);
        i7c M3 = m7c.M(i);
        i7c e2 = m7c.e(i);
        textView3.setBackground(e);
        m7c.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: c38
            public final /* synthetic */ e38 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                e38 e38Var = this.b;
                switch (b2) {
                    case 0:
                        ei9 ei9Var2 = e38Var.l1;
                        if (!ei9Var2.b()) {
                            ei9Var2.setProgress(0.0f);
                            ei9Var2.d();
                            break;
                        }
                        break;
                    default:
                        yvc yvcVar2 = e38Var.m1;
                        if (yvcVar2 != null) {
                            yvcVar2.a(Boolean.TRUE);
                            e38Var.m1 = null;
                        }
                        e38Var.dismiss();
                        break;
                }
            }
        });
        k.addView(textView3, zdf.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                v18.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void x0() {
        long j = ep7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        ep7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean y0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = ep7.e1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ep7.z5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += sr7.a0(i5).O;
                }
                if (this.k1.a(i4)) {
                    ei9 ei9Var = this.l1;
                    if (ei9Var.b()) {
                        return;
                    }
                    ei9Var.setProgress(0.0f);
                    ei9Var.d();
                }
            }
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        yvc yvcVar = this.m1;
        if (yvcVar != null) {
            yvcVar.a(Boolean.FALSE);
            this.m1 = null;
            x0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                v18.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // jz0, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
