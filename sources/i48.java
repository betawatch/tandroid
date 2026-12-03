// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class i48 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new i48());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        j48 j48Var = (j48) view;
        TL_account.Passkey passkey = (TL_account.Passkey) becVar.H;
        View.OnClickListener onClickListener = becVar.E;
        rtb rtbVar = j48Var.d;
        FrameLayout frameLayout = j48Var.e;
        af0 af0Var = j48Var.f;
        j48Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            af0Var.setAnimatedEmojiDrawable(dm.m(j48Var.c, j, null, 3));
            frameLayout.setBackground(null);
            af0Var.setColorFilter(null);
            j48Var.a = false;
            af0Var.setScaleX(1.0f);
            af0Var.setScaleY(1.0f);
        } else {
            int M = ol.M(4.0f);
            int i = wtb.G6;
            uub.B(frameLayout, wtb.b0(M, wtb.p1(0.04f, wtb.v0(i, rtbVar))), uub.K(0.04f, i), rtbVar);
            j48Var.a();
            af0Var.setImageResource(R.drawable.msg2_permissions);
            af0Var.setScaleX(0.666f);
            af0Var.setScaleY(0.666f);
            af0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = j48Var.h;
        if (isEmpty) {
            textView.setText(of6.M0(2131747342, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = j48Var.n;
        if (i2 != 0) {
            textView2.setText(of6.a0(null, null, 2131747348, of6.x(i2, false)));
        } else {
            textView2.setText(of6.a0(null, null, 2131747361, of6.x(passkey.date, false)));
        }
        j48Var.r.setOnClickListener(onClickListener);
        j48Var.s = z;
        j48Var.setWillNotDraw(!z);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new j48(i, rtbVar, context);
    }
}
