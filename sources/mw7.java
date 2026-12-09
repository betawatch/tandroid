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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mw7 extends vy0 implements zu7 {
    public final lw7 h1;
    public final la9 i1;
    public glc j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public mw7(Context context, boolean z, glc glcVar) {
        super(context, false);
        this.j1 = glcVar;
        final byte b = 1;
        LinearLayout j = op9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        la9 la9Var = new la9(context);
        this.i1 = la9Var;
        la9Var.setScaleType(ImageView.ScaleType.CENTER);
        la9Var.f(R.raw.silent_unmute, 46, 46, null);
        la9Var.d();
        int M = bm.M(72.0f);
        int i = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.x0(null, i, false));
        hxb M2 = lxb.M(i);
        la9Var.setBackground(K);
        lxb.j(la9Var, K, M2, null, null);
        frameLayout.addView(la9Var, k1f.e(72, 72, 17));
        lw7 lw7Var = new lw7(context);
        this.h1 = lw7Var;
        frameLayout.addView(lw7Var, k1f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        lw7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: kw7
            public final /* synthetic */ mw7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                mw7 mw7Var = this.b;
                switch (b2) {
                    case 0:
                        la9 la9Var2 = mw7Var.i1;
                        if (!la9Var2.b()) {
                            la9Var2.setProgress(0.0f);
                            la9Var2.d();
                            break;
                        }
                        break;
                    default:
                        glc glcVar2 = mw7Var.j1;
                        if (glcVar2 != null) {
                            glcVar2.a(Boolean.TRUE);
                            mw7Var.j1 = null;
                        }
                        mw7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(frameLayout, k1f.o(-1, dv7.u1));
        TextView textView = new TextView(context);
        int i2 = nwb.j5;
        lxb.X(textView, i2, null);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(kh6.M0(2131747552, null));
        textView.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        j.addView(textView, k1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        lxb.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(kh6.M0(2131747553, null));
        textView2.setPadding(bm.M(30.0f), bm.M(10.0f), bm.M(30.0f), bm.M(21.0f));
        j.addView(textView2, k1f.o(-1, -2));
        j.addView(new b6(R.drawable.msg_message_s, context, kh6.M0(2131747556, null)), k1f.o(-1, -2));
        j.addView(new b6(R.drawable.msg_members_list2, context, kh6.M0(2131747555, null)), k1f.o(-1, -2));
        j.addView(new b6(R.drawable.msg_customize_s, context, kh6.M0(2131747554, null)), k1f.o(-1, -2));
        this.N = j;
        I(nwb.h5);
        TextView textView3 = new TextView(context);
        textView3.setText(kh6.M0(z ? 2131747550 : 2131747551, null));
        textView3.setGravity(17);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        lxb.X(textView3, nwb.Hi, null);
        pg0 e = ewb.e(nwb.x0(null, i, false), 24.0f);
        hxb M3 = lxb.M(i);
        hxb e2 = lxb.e(i);
        textView3.setBackground(e);
        lxb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: kw7
            public final /* synthetic */ mw7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                mw7 mw7Var = this.b;
                switch (b2) {
                    case 0:
                        la9 la9Var2 = mw7Var.i1;
                        if (!la9Var2.b()) {
                            la9Var2.setProgress(0.0f);
                            la9Var2.d();
                            break;
                        }
                        break;
                    default:
                        glc glcVar2 = mw7Var.j1;
                        if (glcVar2 != null) {
                            glcVar2.a(Boolean.TRUE);
                            mw7Var.j1 = null;
                        }
                        mw7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(textView3, k1f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                dv7.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = xi7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        xi7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = xi7.e1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = xi7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += ml7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    la9 la9Var = this.i1;
                    if (la9Var.b()) {
                        return;
                    }
                    la9Var.setProgress(0.0f);
                    la9Var.d();
                }
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        glc glcVar = this.j1;
        if (glcVar != null) {
            glcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                dv7.f(i).n(this, 2);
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
