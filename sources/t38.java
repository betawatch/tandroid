// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class t38 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new t38());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        u38 u38Var = (u38) view;
        TL_account.Passkey passkey = (TL_account.Passkey) hdcVar.H;
        View.OnClickListener onClickListener = hdcVar.E;
        atb atbVar = u38Var.d;
        FrameLayout frameLayout = u38Var.e;
        ne0 ne0Var = u38Var.f;
        u38Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            ne0Var.setAnimatedEmojiDrawable(vl.m(u38Var.c, j, null, 3));
            frameLayout.setBackground(null);
            ne0Var.setColorFilter(null);
            u38Var.a = false;
            ne0Var.setScaleX(1.0f);
            ne0Var.setScaleY(1.0f);
        } else {
            int M = gl.M(4.0f);
            int i = etb.G6;
            cub.B(frameLayout, etb.b0(M, etb.p1(0.04f, etb.v0(i, atbVar))), cub.K(0.04f, i), atbVar);
            u38Var.a();
            ne0Var.setImageResource(R.drawable.msg2_permissions);
            ne0Var.setScaleX(0.666f);
            ne0Var.setScaleY(0.666f);
            ne0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = u38Var.h;
        if (isEmpty) {
            textView.setText(ue6.M0(2131747345, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = u38Var.n;
        if (i2 != 0) {
            textView2.setText(ue6.a0(null, null, 2131747351, ue6.x(i2, false)));
        } else {
            textView2.setText(ue6.a0(null, null, 2131747364, ue6.x(passkey.date, false)));
        }
        u38Var.r.setOnClickListener(onClickListener);
        u38Var.s = z;
        u38Var.setWillNotDraw(!z);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new u38(i, atbVar, context);
    }
}
