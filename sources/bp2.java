// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bp2 extends zy0 {
    public final uh2 O1;
    public qec P1;

    public bp2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((atb) null, context, false);
        this.A1 = gl.M(30.0f);
        ub9 ub9Var = this.j1;
        int i = this.s0;
        ub9Var.setPadding(i, 0, i, gl.M(130.0f) + gl.n);
        this.j1.setClipToPadding(false);
        o51 o51Var = new o51(this.H0, context, true);
        o51Var.setText(ue6.M0(2131752562, null));
        o51Var.e();
        o51Var.f();
        o51Var.setOnClickListener(new f91(this, (byte) 18));
        boolean V = ae2.V(chat);
        o51 o51Var2 = new o51(this.H0, context, true);
        o51Var2.setText(ue6.M0(V ? 2131751881 : 2131751879, null));
        o51Var2.f();
        o51Var2.setOnClickListener(new fc1((Object) this, (Object) runnable, (byte) 23));
        uh2 uh2Var = new uh2(context, (byte) 3);
        TextView textView = (TextView) uh2Var.d;
        TextView textView2 = (TextView) uh2Var.c;
        this.O1 = uh2Var;
        uh2Var.setPadding(gl.M(20.0f), 0, gl.M(20.0f), gl.M(17.0f));
        ((ne0) uh2Var.b).g(chat, new bc0(chat));
        textView2.setText(bh3.l(chat));
        int i2 = etb.G6;
        cub.X(textView2, i2, this.H0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new zn2(R.drawable.mini_ephemeral_hidden_14, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ue6.M0(V ? 2131751882 : 2131751880, null));
        cub.X(textView, i2, this.H0);
        textView.setText(spannableStringBuilder);
        this.b.addView(o51Var2, vxe.f(48.0f, -1, 80, gl.M(12.0f) + this.s0, 0, gl.M(12.0f) + this.s0, gl.M(70.0f) + gl.n));
        this.b.addView(o51Var, vxe.f(48.0f, -1, 80, gl.M(12.0f) + this.s0, 0, gl.M(12.0f) + this.s0, gl.M(12.0f) + gl.n));
        this.P1.O(false);
    }

    @Override // zy0
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(this.j1, getContext(), this.a, 0, true, new o92(this, (byte) 8), this.H0);
        this.P1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        return null;
    }
}
