// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pp2 extends mz0 {
    public final hi2 O1;
    public ahc P1;

    public pp2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((hvb) null, context, false);
        this.A1 = pl.M(30.0f);
        td9 td9Var = this.j1;
        int i = this.s0;
        td9Var.setPadding(i, 0, i, pl.M(130.0f) + pl.n);
        this.j1.setClipToPadding(false);
        b61 b61Var = new b61(this.H0, context, true);
        b61Var.setText(ag6.M0(2131752562, null));
        b61Var.e();
        b61Var.f();
        b61Var.setOnClickListener(new s91(this, (byte) 18));
        boolean V = ne2.V(chat);
        b61 b61Var2 = new b61(this.H0, context, true);
        b61Var2.setText(ag6.M0(V ? 2131751881 : 2131751879, null));
        b61Var2.f();
        b61Var2.setOnClickListener(new sc1((Object) this, (Object) runnable, (byte) 23));
        hi2 hi2Var = new hi2(context, (byte) 3);
        TextView textView = (TextView) hi2Var.d;
        TextView textView2 = (TextView) hi2Var.c;
        this.O1 = hi2Var;
        hi2Var.setPadding(pl.M(20.0f), 0, pl.M(20.0f), pl.M(17.0f));
        ((bf0) hi2Var.b).g(chat, new pc0(chat));
        textView2.setText(uh3.l(chat));
        int i2 = lvb.G6;
        jwb.X(textView2, i2, this.H0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new no2(R.drawable.mini_ephemeral_hidden_14, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ag6.M0(V ? 2131751882 : 2131751880, null));
        jwb.X(textView, i2, this.H0);
        textView.setText(spannableStringBuilder);
        this.b.addView(b61Var2, j0f.f(48.0f, -1, 80, pl.M(12.0f) + this.s0, 0, pl.M(12.0f) + this.s0, pl.M(70.0f) + pl.n));
        this.b.addView(b61Var, j0f.f(48.0f, -1, 80, pl.M(12.0f) + this.s0, 0, pl.M(12.0f) + this.s0, pl.M(12.0f) + pl.n));
        this.P1.O(false);
    }

    @Override // mz0
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, true, new ba2(this, (byte) 8), this.H0);
        this.P1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override // mz0
    public final CharSequence E0() {
        return null;
    }
}
