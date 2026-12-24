// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rs2 extends k11 {
    public final il2 R1;
    public suc S1;

    public rs2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super(2, 0, (h8c) null, context, false);
        this.D1 = cn.M(30.0f);
        uo9 uo9Var = this.m1;
        int i = this.v0;
        uo9Var.setPadding(i, 0, i, cn.M(130.0f) + cn.n);
        this.m1.setClipToPadding(false);
        f81 f81Var = new f81(this.K0, context, true);
        f81Var.setText(xo6.M0(2131752532, null));
        f81Var.e();
        f81Var.f();
        f81Var.setOnClickListener(new z91(this, (byte) 20));
        boolean V = hh2.V(chat);
        f81 f81Var2 = new f81(this.K0, context, true);
        f81Var2.setText(xo6.M0(V ? 2131751847 : 2131751845, null));
        f81Var2.f();
        f81Var2.setOnClickListener(new ve1((Object) this, (Object) runnable, (byte) 23));
        il2 il2Var = new il2(context, (byte) 3);
        TextView textView = (TextView) il2Var.d;
        TextView textView2 = (TextView) il2Var.c;
        this.R1 = il2Var;
        il2Var.setPadding(cn.M(20.0f), 0, cn.M(20.0f), cn.M(17.0f));
        ((yg0) il2Var.b).g(chat, new le0(chat));
        textView2.setText(km3.l(chat));
        int i2 = l8c.A6;
        n9c.X(textView2, i2, this.K0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new pr2(R.drawable.mini_ephemeral_hidden_14, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xo6.M0(V ? 2131751848 : 2131751846, null));
        n9c.X(textView, i2, this.K0);
        textView.setText(spannableStringBuilder);
        this.b.addView(f81Var2, mgf.f(48.0f, -1, 80, cn.M(12.0f) + this.v0, 0, cn.M(12.0f) + this.v0, cn.M(70.0f) + cn.n));
        this.b.addView(f81Var, mgf.f(48.0f, -1, 80, cn.M(12.0f) + this.v0, 0, cn.M(12.0f) + this.v0, cn.M(12.0f) + cn.n));
        this.S1.O(false);
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.a, 0, true, new pc2(this, (byte) 8), this.K0);
        this.S1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override // k11
    public final CharSequence F0() {
        return null;
    }
}
