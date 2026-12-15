// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class b88 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new b88());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        c88 c88Var = (c88) view;
        TL_account.Passkey passkey = (TL_account.Passkey) kicVar.H;
        View.OnClickListener onClickListener = kicVar.E;
        cyb cybVar = c88Var.d;
        FrameLayout frameLayout = c88Var.e;
        mf0 mf0Var = c88Var.f;
        c88Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            mf0Var.setAnimatedEmojiDrawable(qm.m(c88Var.c, j, null, 3));
            frameLayout.setBackground(null);
            mf0Var.setColorFilter(null);
            c88Var.a = false;
            mf0Var.setScaleX(1.0f);
            mf0Var.setScaleY(1.0f);
        } else {
            int M = bm.M(4.0f);
            int i = gyb.A6;
            izb.B(frameLayout, gyb.Y(M, gyb.p1(0.04f, gyb.u0(i, cybVar))), izb.K(0.04f, i), cybVar);
            c88Var.a();
            mf0Var.setImageResource(R.drawable.msg2_permissions);
            mf0Var.setScaleX(0.666f);
            mf0Var.setScaleY(0.666f);
            mf0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = c88Var.h;
        if (isEmpty) {
            textView.setText(ki6.M0(2131747270, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = c88Var.n;
        if (i2 != 0) {
            textView2.setText(ki6.a0(null, null, 2131747276, ki6.x(i2, false)));
        } else {
            textView2.setText(ki6.a0(null, null, 2131747289, ki6.x(passkey.date, false)));
        }
        c88Var.r.setOnClickListener(onClickListener);
        c88Var.s = z;
        c88Var.setWillNotDraw(!z);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new c88(i, cybVar, context);
    }
}
