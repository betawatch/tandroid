// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class or2 extends k01 {
    public final fk2 R1;
    public ksc S1;

    public or2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((f6c) null, context, false);
        this.D1 = cm.M(30.0f);
        bn9 bn9Var = this.m1;
        int i = this.v0;
        bn9Var.setPadding(i, 0, i, cm.M(130.0f) + cm.n);
        this.m1.setClipToPadding(false);
        f71 f71Var = new f71(this.K0, context, true);
        f71Var.setText(on6.M0(2131752564, null));
        f71Var.e();
        f71Var.f();
        f71Var.setOnClickListener(new o91(this, (byte) 19));
        boolean V = dg2.V(chat);
        f71 f71Var2 = new f71(this.K0, context, true);
        f71Var2.setText(on6.M0(V ? 2131751883 : 2131751881, null));
        f71Var2.f();
        f71Var2.setOnClickListener(new wd1((Object) this, (Object) runnable, (byte) 23));
        fk2 fk2Var = new fk2(context, (byte) 3);
        TextView textView = (TextView) fk2Var.d;
        TextView textView2 = (TextView) fk2Var.c;
        this.R1 = fk2Var;
        fk2Var.setPadding(cm.M(20.0f), 0, cm.M(20.0f), cm.M(17.0f));
        ((xf0) fk2Var.b).g(chat, new ld0(chat));
        textView2.setText(gl3.l(chat));
        int i2 = j6c.A6;
        m7c.X(textView2, i2, this.K0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new mq2(R.drawable.mini_ephemeral_hidden_14, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) on6.M0(V ? 2131751884 : 2131751882, null));
        m7c.X(textView, i2, this.K0);
        textView.setText(spannableStringBuilder);
        this.b.addView(f71Var2, zdf.f(48.0f, -1, 80, cm.M(12.0f) + this.v0, 0, cm.M(12.0f) + this.v0, cm.M(70.0f) + cm.n));
        this.b.addView(f71Var, zdf.f(48.0f, -1, 80, cm.M(12.0f) + this.v0, 0, cm.M(12.0f) + this.v0, cm.M(12.0f) + cm.n));
        this.S1.O(false);
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.a, 0, true, new ob2(this, (byte) 8), this.K0);
        this.S1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override // k01
    public final CharSequence E0() {
        return null;
    }
}
