// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class is2 extends e11 {
    public final yk2 R1;
    public kce S1;

    public is2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super(2, 0, (bqd) null, context, false);
        this.D1 = an.M(30.0f);
        pn9 pn9Var = this.m1;
        int i = this.v0;
        pn9Var.setPadding(i, 0, i, an.M(130.0f) + an.n);
        this.m1.setClipToPadding(false);
        y71 y71Var = new y71(this.K0, context, true);
        y71Var.setText(oo6.M0(2131752532, null));
        y71Var.e();
        y71Var.f();
        y71Var.setOnClickListener(new s91(this, (byte) 20));
        boolean V = xg2.V(chat);
        y71 y71Var2 = new y71(this.K0, context, true);
        y71Var2.setText(oo6.M0(V ? 2131751847 : 2131751845, null));
        y71Var2.f();
        y71Var2.setOnClickListener(new oe1((Object) this, (Object) runnable, (byte) 23));
        yk2 yk2Var = new yk2(context, (byte) 3);
        TextView textView = (TextView) yk2Var.d;
        TextView textView2 = (TextView) yk2Var.c;
        this.R1 = yk2Var;
        yk2Var.setPadding(an.M(20.0f), 0, an.M(20.0f), an.M(17.0f));
        ((vg0) yk2Var.b).g(chat, new je0(chat));
        textView2.setText(cm3.l(chat));
        int i2 = fqd.A6;
        hrd.X(textView2, i2, this.K0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new gr2(R.drawable.mini_ephemeral_hidden_14, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) oo6.M0(V ? 2131751848 : 2131751846, null));
        hrd.X(textView, i2, this.K0);
        textView.setText(spannableStringBuilder);
        this.b.addView(y71Var2, hyg.f(48.0f, -1, 80, an.M(12.0f) + this.v0, 0, an.M(12.0f) + this.v0, an.M(70.0f) + an.n));
        this.b.addView(y71Var, hyg.f(48.0f, -1, 80, an.M(12.0f) + this.v0, 0, an.M(12.0f) + this.v0, an.M(12.0f) + an.n));
        this.S1.O(false);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(this.m1, getContext(), this.a, 0, true, new gc2(this, (byte) 8), this.K0);
        this.S1 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return null;
    }
}
