// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class j48 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new j48());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        k48 k48Var = (k48) view;
        TL_account.Passkey passkey = (TL_account.Passkey) cecVar.H;
        View.OnClickListener onClickListener = cecVar.E;
        stb stbVar = k48Var.d;
        FrameLayout frameLayout = k48Var.e;
        af0 af0Var = k48Var.f;
        k48Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            af0Var.setAnimatedEmojiDrawable(dm.m(k48Var.c, j, null, 3));
            frameLayout.setBackground(null);
            af0Var.setColorFilter(null);
            k48Var.a = false;
            af0Var.setScaleX(1.0f);
            af0Var.setScaleY(1.0f);
        } else {
            int M = ol.M(4.0f);
            int i = xtb.G6;
            vub.B(frameLayout, xtb.b0(M, xtb.p1(0.04f, xtb.v0(i, stbVar))), vub.K(0.04f, i), stbVar);
            k48Var.a();
            af0Var.setImageResource(R.drawable.msg2_permissions);
            af0Var.setScaleX(0.666f);
            af0Var.setScaleY(0.666f);
            af0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = k48Var.h;
        if (isEmpty) {
            textView.setText(pf6.M0(2131747342, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = k48Var.n;
        if (i2 != 0) {
            textView2.setText(pf6.a0(null, null, 2131747348, pf6.x(i2, false)));
        } else {
            textView2.setText(pf6.a0(null, null, 2131747361, pf6.x(passkey.date, false)));
        }
        k48Var.r.setOnClickListener(onClickListener);
        k48Var.s = z;
        k48Var.setWillNotDraw(!z);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new k48(i, stbVar, context);
    }
}
