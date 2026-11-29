// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s18 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new s18());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        t18 t18Var = (t18) view;
        TL_account.Passkey passkey = (TL_account.Passkey) ebcVar.H;
        View.OnClickListener onClickListener = ebcVar.E;
        wqb wqbVar = t18Var.d;
        FrameLayout frameLayout = t18Var.e;
        df0 df0Var = t18Var.f;
        t18Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            df0Var.setAnimatedEmojiDrawable(wm.m(t18Var.c, j, null, 3));
            frameLayout.setBackground(null);
            df0Var.setColorFilter(null);
            t18Var.a = false;
            df0Var.setScaleX(1.0f);
            df0Var.setScaleY(1.0f);
        } else {
            int L = hm.L(4.0f);
            int i = brb.G6;
            asb.B(frameLayout, brb.b0(L, brb.p1(0.04f, brb.v0(i, wqbVar))), asb.K(0.04f, i), wqbVar);
            t18Var.a();
            df0Var.setImageResource(R.drawable.msg2_permissions);
            df0Var.setScaleX(0.666f);
            df0Var.setScaleY(0.666f);
            df0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = t18Var.h;
        if (isEmpty) {
            textView.setText(nd6.M0(2131747323, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = t18Var.n;
        if (i2 != 0) {
            textView2.setText(nd6.a0(null, null, 2131747329, nd6.x(i2, false)));
        } else {
            textView2.setText(nd6.a0(null, null, 2131747342, nd6.x(passkey.date, false)));
        }
        t18Var.r.setOnClickListener(onClickListener);
        t18Var.s = z;
        t18Var.setWillNotDraw(!z);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new t18(i, wqbVar, context);
    }
}
