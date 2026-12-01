// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class s38 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new s38());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        t38 t38Var = (t38) view;
        TL_account.Passkey passkey = (TL_account.Passkey) fdcVar.H;
        View.OnClickListener onClickListener = fdcVar.E;
        ysb ysbVar = t38Var.d;
        FrameLayout frameLayout = t38Var.e;
        ne0 ne0Var = t38Var.f;
        t38Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            ne0Var.setAnimatedEmojiDrawable(vl.m(t38Var.c, j, null, 3));
            frameLayout.setBackground(null);
            ne0Var.setColorFilter(null);
            t38Var.a = false;
            ne0Var.setScaleX(1.0f);
            ne0Var.setScaleY(1.0f);
        } else {
            int M = gl.M(4.0f);
            int i = ctb.G6;
            aub.B(frameLayout, ctb.b0(M, ctb.p1(0.04f, ctb.v0(i, ysbVar))), aub.K(0.04f, i), ysbVar);
            t38Var.a();
            ne0Var.setImageResource(R.drawable.msg2_permissions);
            ne0Var.setScaleX(0.666f);
            ne0Var.setScaleY(0.666f);
            ne0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = t38Var.h;
        if (isEmpty) {
            textView.setText(ve6.M0(2131747347, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = t38Var.n;
        if (i2 != 0) {
            textView2.setText(ve6.a0(null, null, 2131747353, ve6.x(i2, false)));
        } else {
            textView2.setText(ve6.a0(null, null, 2131747366, ve6.x(passkey.date, false)));
        }
        t38Var.r.setOnClickListener(onClickListener);
        t38Var.s = z;
        t38Var.setWillNotDraw(!z);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new t38(i, ysbVar, context);
    }
}
