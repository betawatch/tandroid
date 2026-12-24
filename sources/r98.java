// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class r98 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new r98());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        s98 s98Var = (s98) view;
        TL_account.Passkey passkey = (TL_account.Passkey) ykcVar.H;
        View.OnClickListener onClickListener = ykcVar.E;
        k0c k0cVar = s98Var.d;
        FrameLayout frameLayout = s98Var.e;
        mf0 mf0Var = s98Var.f;
        s98Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            mf0Var.setAnimatedEmojiDrawable(qm.m(s98Var.c, j, null, 3));
            frameLayout.setBackground(null);
            mf0Var.setColorFilter(null);
            s98Var.a = false;
            mf0Var.setScaleX(1.0f);
            mf0Var.setScaleY(1.0f);
        } else {
            int M = bm.M(4.0f);
            int i = p0c.A6;
            r1c.B(frameLayout, p0c.Z(M, p0c.p1(0.04f, p0c.u0(i, k0cVar))), r1c.K(0.04f, i), k0cVar);
            s98Var.a();
            mf0Var.setImageResource(R.drawable.msg2_permissions);
            mf0Var.setScaleX(0.666f);
            mf0Var.setScaleY(0.666f);
            mf0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = s98Var.h;
        if (isEmpty) {
            textView.setText(wi6.M0(2131747221, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = s98Var.n;
        if (i2 != 0) {
            textView2.setText(wi6.a0(null, null, 2131747227, wi6.x(i2, false)));
        } else {
            textView2.setText(wi6.a0(null, null, 2131747240, wi6.x(passkey.date, false)));
        }
        s98Var.r.setOnClickListener(onClickListener);
        s98Var.s = z;
        s98Var.setWillNotDraw(!z);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new s98(i, k0cVar, context);
    }
}
