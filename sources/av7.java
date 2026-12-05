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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class av7 extends ly0 implements nt7 {
    public final zu7 h1;
    public final x89 i1;
    public fkc j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public av7(Context context, boolean z, fkc fkcVar) {
        super(context, false);
        this.j1 = fkcVar;
        final byte b = 1;
        LinearLayout i = io9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        x89 x89Var = new x89(context);
        this.i1 = x89Var;
        x89Var.setScaleType(ImageView.ScaleType.CENTER);
        x89Var.f(R.raw.silent_unmute, 46, 46, null);
        x89Var.d();
        int M = pl.M(72.0f);
        int i2 = lvb.Fi;
        ShapeDrawable K = lvb.K(M, lvb.w0(null, i2, false));
        fwb M2 = jwb.M(i2);
        x89Var.setBackground(K);
        jwb.j(x89Var, K, M2, null, null);
        frameLayout.addView(x89Var, j0f.e(72, 72, 17));
        zu7 zu7Var = new zu7(context);
        this.h1 = zu7Var;
        frameLayout.addView(zu7Var, j0f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        zu7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: yu7
            public final /* synthetic */ av7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                av7 av7Var = this.b;
                switch (b2) {
                    case 0:
                        x89 x89Var2 = av7Var.i1;
                        if (!x89Var2.b()) {
                            x89Var2.setProgress(0.0f);
                            x89Var2.d();
                            break;
                        }
                        break;
                    default:
                        fkc fkcVar2 = av7Var.j1;
                        if (fkcVar2 != null) {
                            fkcVar2.a(Boolean.TRUE);
                            av7Var.j1 = null;
                        }
                        av7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(frameLayout, j0f.o(-1, rt7.u1));
        TextView textView = new TextView(context);
        int i3 = lvb.j5;
        jwb.X(textView, i3, null);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(ag6.M0(2131747560, null));
        textView.setPadding(pl.M(30.0f), 0, pl.M(30.0f), 0);
        i.addView(textView, j0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        jwb.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(ag6.M0(2131747561, null));
        textView2.setPadding(pl.M(30.0f), pl.M(10.0f), pl.M(30.0f), pl.M(21.0f));
        i.addView(textView2, j0f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_message_s, context, ag6.M0(2131747564, null)), j0f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_members_list2, context, ag6.M0(2131747563, null)), j0f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_customize_s, context, ag6.M0(2131747562, null)), j0f.o(-1, -2));
        this.N = i;
        H(lvb.h5);
        TextView textView3 = new TextView(context);
        textView3.setText(ag6.M0(z ? 2131747558 : 2131747559, null));
        textView3.setGravity(17);
        textView3.setTypeface(pl.o());
        textView3.setTextSize(1, 14.0f);
        jwb.X(textView3, lvb.Ji, null);
        fg0 e = dvb.e(lvb.w0(null, i2, false), 24.0f);
        fwb M3 = jwb.M(i2);
        fwb e2 = jwb.e(i2);
        textView3.setBackground(e);
        jwb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: yu7
            public final /* synthetic */ av7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                av7 av7Var = this.b;
                switch (b2) {
                    case 0:
                        x89 x89Var2 = av7Var.i1;
                        if (!x89Var2.b()) {
                            x89Var2.setProgress(0.0f);
                            x89Var2.d();
                            break;
                        }
                        break;
                    default:
                        fkc fkcVar2 = av7Var.j1;
                        if (fkcVar2 != null) {
                            fkcVar2.a(Boolean.TRUE);
                            av7Var.j1 = null;
                        }
                        av7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(textView3, j0f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                rt7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = kh7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        kh7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = kh7.e1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = kh7.u5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += ak7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    x89 x89Var = this.i1;
                    if (x89Var.b()) {
                        return;
                    }
                    x89Var.setProgress(0.0f);
                    x89Var.d();
                }
            }
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        fkc fkcVar = this.j1;
        if (fkcVar != null) {
            fkcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                rt7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
