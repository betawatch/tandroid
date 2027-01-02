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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tr7 extends ny0 implements fq7 {
    public final sr7 k1;
    public final p39 l1;
    public xjf m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public tr7(Context context, boolean z, xjf xjfVar) {
        super(context, false);
        this.m1 = xjfVar;
        final byte b = 1;
        LinearLayout j = s98.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        p39 p39Var = new p39(context);
        this.l1 = p39Var;
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        p39Var.f(R.raw.silent_unmute, 46, 46, null);
        p39Var.d();
        int M = pm.M(72.0f);
        int i = eve.xi;
        ShapeDrawable I = eve.I(M, eve.v0(null, i, false));
        bwe M2 = fwe.M(i);
        p39Var.setBackground(I);
        fwe.j(p39Var, I, M2, null, null);
        frameLayout.addView(p39Var, f2i.e(72, 72, 17));
        sr7 sr7Var = new sr7(context);
        this.k1 = sr7Var;
        frameLayout.addView(sr7Var, f2i.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        sr7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: qr7
            public final /* synthetic */ tr7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                tr7 tr7Var = this.b;
                switch (b2) {
                    case 0:
                        p39 p39Var2 = tr7Var.l1;
                        if (!p39Var2.b()) {
                            p39Var2.setProgress(0.0f);
                            p39Var2.d();
                            break;
                        }
                        break;
                    default:
                        xjf xjfVar2 = tr7Var.m1;
                        if (xjfVar2 != null) {
                            xjfVar2.a(Boolean.TRUE);
                            tr7Var.m1 = null;
                        }
                        tr7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(frameLayout, f2i.o(-1, jq7.u1));
        TextView textView = new TextView(context);
        int i2 = eve.d5;
        fwe.X(textView, i2, null);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(md6.M0(2131747418, null));
        textView.setPadding(pm.M(30.0f), 0, pm.M(30.0f), 0);
        j.addView(textView, f2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        fwe.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(md6.M0(2131747419, null));
        textView2.setPadding(pm.M(30.0f), pm.M(10.0f), pm.M(30.0f), pm.M(21.0f));
        j.addView(textView2, f2i.o(-1, -2));
        j.addView(new c6(R.drawable.msg_message_s, context, md6.M0(2131747422, null)), f2i.o(-1, -2));
        j.addView(new c6(R.drawable.msg_members_list2, context, md6.M0(2131747421, null)), f2i.o(-1, -2));
        j.addView(new c6(R.drawable.msg_customize_s, context, md6.M0(2131747420, null)), f2i.o(-1, -2));
        this.Q = j;
        G(eve.b5);
        TextView textView3 = new TextView(context);
        textView3.setText(md6.M0(z ? 2131747416 : 2131747417, null));
        textView3.setGravity(17);
        textView3.setTypeface(pm.o());
        textView3.setTextSize(1, 14.0f);
        fwe.X(textView3, eve.Bi, null);
        km9 e = wue.e(eve.v0(null, i, false), 24.0f);
        bwe M3 = fwe.M(i);
        bwe e2 = fwe.e(i);
        textView3.setBackground(e);
        fwe.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: qr7
            public final /* synthetic */ tr7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                tr7 tr7Var = this.b;
                switch (b2) {
                    case 0:
                        p39 p39Var2 = tr7Var.l1;
                        if (!p39Var2.b()) {
                            p39Var2.setProgress(0.0f);
                            p39Var2.d();
                            break;
                        }
                        break;
                    default:
                        xjf xjfVar2 = tr7Var.m1;
                        if (xjfVar2 != null) {
                            xjfVar2.a(Boolean.TRUE);
                            tr7Var.m1 = null;
                        }
                        tr7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(textView3, f2i.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                jq7.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean A0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = rd7.g1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    public static void z0() {
        long j = rd7.g1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        rd7.g1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = rd7.A5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += hg7.c0(i5).O;
                }
                if (this.k1.a(i4)) {
                    p39 p39Var = this.l1;
                    if (p39Var.b()) {
                        return;
                    }
                    p39Var.setProgress(0.0f);
                    p39Var.d();
                }
            }
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        xjf xjfVar = this.m1;
        if (xjfVar != null) {
            xjfVar.a(Boolean.FALSE);
            this.m1 = null;
            z0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                jq7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
