// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jq2 extends wz0 {
    public final cj2 O1;
    public rjc P1;

    public jq2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((yxb) null, context, false);
        this.A1 = bm.M(30.0f);
        dg9 dg9Var = this.j1;
        int i = this.s0;
        dg9Var.setPadding(i, 0, i, bm.M(130.0f) + bm.n);
        this.j1.setClipToPadding(false);
        o61 o61Var = new o61(this.H0, context, true);
        o61Var.setText(hi6.M0(2131752564, null));
        o61Var.e();
        o61Var.f();
        o61Var.setOnClickListener(new x81(this, (byte) 19));
        boolean V = bf2.V(chat);
        o61 o61Var2 = new o61(this.H0, context, true);
        o61Var2.setText(hi6.M0(V ? 2131751883 : 2131751881, null));
        o61Var2.f();
        o61Var2.setOnClickListener(new fd1((Object) this, (Object) runnable, (byte) 23));
        cj2 cj2Var = new cj2(context, (byte) 3);
        TextView textView = (TextView) cj2Var.d;
        TextView textView2 = (TextView) cj2Var.c;
        this.O1 = cj2Var;
        cj2Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(17.0f));
        ((mf0) cj2Var.b).g(chat, new ad0(chat));
        textView2.setText(si3.l(chat));
        int i2 = cyb.A6;
        ezb.X(textView2, i2, this.H0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new ip2(R.drawable.mini_ephemeral_hidden_14, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) hi6.M0(V ? 2131751884 : 2131751882, null));
        ezb.X(textView, i2, this.H0);
        textView.setText(spannableStringBuilder);
        this.b.addView(o61Var2, h3f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(70.0f) + bm.n));
        this.b.addView(o61Var, h3f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(12.0f) + bm.n));
        this.P1.O(false);
    }

    @Override // wz0
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(this.j1, getContext(), this.a, 0, true, new la2(this, (byte) 8), this.H0);
        this.P1 = rjcVar;
        rjcVar.r = false;
        return rjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return null;
    }
}
