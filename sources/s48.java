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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s48 extends i01 implements f38 {
    public final r48 k1;
    public final yj9 l1;
    public kyc m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public s48(Context context, boolean z, kyc kycVar) {
        super(context, false);
        this.m1 = kycVar;
        final byte b = 1;
        LinearLayout j = dg9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        yj9 yj9Var = new yj9(context);
        this.l1 = yj9Var;
        yj9Var.setScaleType(ImageView.ScaleType.CENTER);
        yj9Var.f(R.raw.silent_unmute, 46, 46, null);
        yj9Var.d();
        int M = cn.M(72.0f);
        int i = l8c.xi;
        ShapeDrawable I = l8c.I(M, l8c.v0(null, i, false));
        j9c M2 = n9c.M(i);
        yj9Var.setBackground(I);
        n9c.j(yj9Var, I, M2, null, null);
        frameLayout.addView(yj9Var, mgf.e(72, 72, 17));
        r48 r48Var = new r48(context);
        this.k1 = r48Var;
        frameLayout.addView(r48Var, mgf.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        r48Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: q48
            public final /* synthetic */ s48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                s48 s48Var = this.b;
                switch (b2) {
                    case 0:
                        yj9 yj9Var2 = s48Var.l1;
                        if (!yj9Var2.b()) {
                            yj9Var2.setProgress(0.0f);
                            yj9Var2.d();
                            break;
                        }
                        break;
                    default:
                        kyc kycVar2 = s48Var.m1;
                        if (kycVar2 != null) {
                            kycVar2.a(Boolean.TRUE);
                            s48Var.m1 = null;
                        }
                        s48Var.dismiss();
                        break;
                }
            }
        });
        j.addView(frameLayout, mgf.o(-1, j38.u1));
        TextView textView = new TextView(context);
        int i2 = l8c.d5;
        n9c.X(textView, i2, null);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(xo6.M0(2131747448, null));
        textView.setPadding(cn.M(30.0f), 0, cn.M(30.0f), 0);
        j.addView(textView, mgf.o(-1, -2));
        TextView textView2 = new TextView(context);
        n9c.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(xo6.M0(2131747449, null));
        textView2.setPadding(cn.M(30.0f), cn.M(10.0f), cn.M(30.0f), cn.M(21.0f));
        j.addView(textView2, mgf.o(-1, -2));
        j.addView(new b6(R.drawable.msg_message_s, context, xo6.M0(2131747452, null)), mgf.o(-1, -2));
        j.addView(new b6(R.drawable.msg_members_list2, context, xo6.M0(2131747451, null)), mgf.o(-1, -2));
        j.addView(new b6(R.drawable.msg_customize_s, context, xo6.M0(2131747450, null)), mgf.o(-1, -2));
        this.Q = j;
        H(l8c.b5);
        TextView textView3 = new TextView(context);
        textView3.setText(xo6.M0(z ? 2131747446 : 2131747447, null));
        textView3.setGravity(17);
        textView3.setTypeface(cn.o());
        textView3.setTextSize(1, 14.0f);
        n9c.X(textView3, l8c.Bi, null);
        l4a e = d8c.e(l8c.v0(null, i, false), 24.0f);
        j9c M3 = n9c.M(i);
        j9c e2 = n9c.e(i);
        textView3.setBackground(e);
        n9c.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: q48
            public final /* synthetic */ s48 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                s48 s48Var = this.b;
                switch (b2) {
                    case 0:
                        yj9 yj9Var2 = s48Var.l1;
                        if (!yj9Var2.b()) {
                            yj9Var2.setProgress(0.0f);
                            yj9Var2.d();
                            break;
                        }
                        break;
                    default:
                        kyc kycVar2 = s48Var.m1;
                        if (kycVar2 != null) {
                            kycVar2.a(Boolean.TRUE);
                            s48Var.m1 = null;
                        }
                        s48Var.dismiss();
                        break;
                }
            }
        });
        j.addView(textView3, mgf.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                j38.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean A0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = pq7.f1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    public static void z0() {
        long j = pq7.f1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        pq7.f1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = pq7.A5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += et7.a0(i5).O;
                }
                if (this.k1.a(i4)) {
                    yj9 yj9Var = this.l1;
                    if (yj9Var.b()) {
                        return;
                    }
                    yj9Var.setProgress(0.0f);
                    yj9Var.d();
                }
            }
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        kyc kycVar = this.m1;
        if (kycVar != null) {
            kycVar.a(Boolean.FALSE);
            this.m1 = null;
            z0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                j38.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
