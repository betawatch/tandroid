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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hv7 extends qy0 implements ut7 {
    public final gv7 h1;
    public final g99 i1;
    public mkc j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public hv7(Context context, boolean z, mkc mkcVar) {
        super(context, false);
        this.j1 = mkcVar;
        final byte b = 1;
        LinearLayout j = to9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        g99 g99Var = new g99(context);
        this.i1 = g99Var;
        g99Var.setScaleType(ImageView.ScaleType.CENTER);
        g99Var.f(R.raw.silent_unmute, 46, 46, null);
        g99Var.d();
        int M = ul.M(72.0f);
        int i = svb.Di;
        ShapeDrawable K = svb.K(M, svb.x0(null, i, false));
        mwb M2 = qwb.M(i);
        g99Var.setBackground(K);
        qwb.j(g99Var, K, M2, null, null);
        frameLayout.addView(g99Var, n0f.e(72, 72, 17));
        gv7 gv7Var = new gv7(context);
        this.h1 = gv7Var;
        frameLayout.addView(gv7Var, n0f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        gv7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: fv7
            public final /* synthetic */ hv7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                hv7 hv7Var = this.b;
                switch (b2) {
                    case 0:
                        g99 g99Var2 = hv7Var.i1;
                        if (!g99Var2.b()) {
                            g99Var2.setProgress(0.0f);
                            g99Var2.d();
                            break;
                        }
                        break;
                    default:
                        mkc mkcVar2 = hv7Var.j1;
                        if (mkcVar2 != null) {
                            mkcVar2.a(Boolean.TRUE);
                            hv7Var.j1 = null;
                        }
                        hv7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(frameLayout, n0f.o(-1, yt7.u1));
        TextView textView = new TextView(context);
        int i2 = svb.j5;
        qwb.X(textView, i2, null);
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(fg6.M0(2131747561, null));
        textView.setPadding(ul.M(30.0f), 0, ul.M(30.0f), 0);
        j.addView(textView, n0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        qwb.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(fg6.M0(2131747562, null));
        textView2.setPadding(ul.M(30.0f), ul.M(10.0f), ul.M(30.0f), ul.M(21.0f));
        j.addView(textView2, n0f.o(-1, -2));
        j.addView(new b6(R.drawable.msg_message_s, context, fg6.M0(2131747565, null)), n0f.o(-1, -2));
        j.addView(new b6(R.drawable.msg_members_list2, context, fg6.M0(2131747564, null)), n0f.o(-1, -2));
        j.addView(new b6(R.drawable.msg_customize_s, context, fg6.M0(2131747563, null)), n0f.o(-1, -2));
        this.N = j;
        H(svb.h5);
        TextView textView3 = new TextView(context);
        textView3.setText(fg6.M0(z ? 2131747559 : 2131747560, null));
        textView3.setGravity(17);
        textView3.setTypeface(ul.o());
        textView3.setTextSize(1, 14.0f);
        qwb.X(textView3, svb.Hi, null);
        kg0 e = jvb.e(svb.x0(null, i, false), 24.0f);
        mwb M3 = qwb.M(i);
        mwb e2 = qwb.e(i);
        textView3.setBackground(e);
        qwb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: fv7
            public final /* synthetic */ hv7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                hv7 hv7Var = this.b;
                switch (b2) {
                    case 0:
                        g99 g99Var2 = hv7Var.i1;
                        if (!g99Var2.b()) {
                            g99Var2.setProgress(0.0f);
                            g99Var2.d();
                            break;
                        }
                        break;
                    default:
                        mkc mkcVar2 = hv7Var.j1;
                        if (mkcVar2 != null) {
                            mkcVar2.a(Boolean.TRUE);
                            hv7Var.j1 = null;
                        }
                        hv7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(textView3, n0f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                yt7.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = qh7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        qh7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = qh7.e1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = qh7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += gk7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    g99 g99Var = this.i1;
                    if (g99Var.b()) {
                        return;
                    }
                    g99Var.setProgress(0.0f);
                    g99Var.d();
                }
            }
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        mkc mkcVar = this.j1;
        if (mkcVar != null) {
            mkcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                yt7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
