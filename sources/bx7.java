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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bx7 extends vy0 implements ov7 {
    public final ax7 h1;
    public final hb9 i1;
    public zmc j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public bx7(Context context, boolean z, zmc zmcVar) {
        super(context, false);
        this.j1 = zmcVar;
        final byte b = 1;
        LinearLayout i = qs9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        hb9 hb9Var = new hb9(context);
        this.i1 = hb9Var;
        hb9Var.setScaleType(ImageView.ScaleType.CENTER);
        hb9Var.f(R.raw.silent_unmute, 46, 46, null);
        hb9Var.d();
        int M = bm.M(72.0f);
        int i2 = eyb.xi;
        ShapeDrawable H = eyb.H(M, eyb.v0(null, i2, false));
        czb M2 = gzb.M(i2);
        hb9Var.setBackground(H);
        gzb.j(hb9Var, H, M2, null, null);
        frameLayout.addView(hb9Var, j3f.e(72, 72, 17));
        ax7 ax7Var = new ax7(context);
        this.h1 = ax7Var;
        frameLayout.addView(ax7Var, j3f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        ax7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: zw7
            public final /* synthetic */ bx7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                bx7 bx7Var = this.b;
                switch (b2) {
                    case 0:
                        hb9 hb9Var2 = bx7Var.i1;
                        if (!hb9Var2.b()) {
                            hb9Var2.setProgress(0.0f);
                            hb9Var2.d();
                            break;
                        }
                        break;
                    default:
                        zmc zmcVar2 = bx7Var.j1;
                        if (zmcVar2 != null) {
                            zmcVar2.a(Boolean.TRUE);
                            bx7Var.j1 = null;
                        }
                        bx7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(frameLayout, j3f.o(-1, sv7.u1));
        TextView textView = new TextView(context);
        int i3 = eyb.d5;
        gzb.X(textView, i3, null);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(ii6.M0(2131747528, null));
        textView.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        i.addView(textView, j3f.o(-1, -2));
        TextView textView2 = new TextView(context);
        gzb.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(ii6.M0(2131747529, null));
        textView2.setPadding(bm.M(30.0f), bm.M(10.0f), bm.M(30.0f), bm.M(21.0f));
        i.addView(textView2, j3f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_message_s, context, ii6.M0(2131747532, null)), j3f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_members_list2, context, ii6.M0(2131747531, null)), j3f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_customize_s, context, ii6.M0(2131747530, null)), j3f.o(-1, -2));
        this.N = i;
        I(eyb.b5);
        TextView textView3 = new TextView(context);
        textView3.setText(ii6.M0(z ? 2131747526 : 2131747527, null));
        textView3.setGravity(17);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        gzb.X(textView3, eyb.Bi, null);
        xv9 e = wxb.e(eyb.v0(null, i2, false), 24.0f);
        czb M3 = gzb.M(i2);
        czb e2 = gzb.e(i2);
        textView3.setBackground(e);
        gzb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: zw7
            public final /* synthetic */ bx7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                bx7 bx7Var = this.b;
                switch (b2) {
                    case 0:
                        hb9 hb9Var2 = bx7Var.i1;
                        if (!hb9Var2.b()) {
                            hb9Var2.setProgress(0.0f);
                            hb9Var2.d();
                            break;
                        }
                        break;
                    default:
                        zmc zmcVar2 = bx7Var.j1;
                        if (zmcVar2 != null) {
                            zmcVar2.a(Boolean.TRUE);
                            bx7Var.j1 = null;
                        }
                        bx7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(textView3, j3f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                sv7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = mj7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        mj7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = mj7.e1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = mj7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += am7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    hb9 hb9Var = this.i1;
                    if (hb9Var.b()) {
                        return;
                    }
                    hb9Var.setProgress(0.0f);
                    hb9Var.d();
                }
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        zmc zmcVar = this.j1;
        if (zmcVar != null) {
            zmcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                sv7.f(i).n(this, 2);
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
