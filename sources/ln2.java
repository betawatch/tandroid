// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ln2 extends nz0 {
    public final /* synthetic */ byte R1 = 1;
    public Object S1;
    public Object T1;

    public ln2(Context context, jlb jlbVar, Runnable runnable) {
        super(2, 0, (ave) null, context, false);
        this.D1 = pm.M(30.0f);
        a89 a89Var = this.m1;
        int i = this.v0;
        a89Var.setPadding(i, 0, i, pm.M(130.0f) + pm.n);
        this.m1.setClipToPadding(false);
        e61 e61Var = new e61(this.K0, context, true);
        e61Var.setText(md6.M0(2131752532, null));
        e61Var.e();
        e61Var.f();
        e61Var.setOnClickListener(new x71(this, (byte) 20));
        boolean V = lc2.V(jlbVar);
        e61 e61Var2 = new e61(this.K0, context, true);
        e61Var2.setText(md6.M0(V ? 2131751847 : 2131751845, null));
        e61Var2.f();
        e61Var2.setOnClickListener(new mc1((Object) this, (Object) runnable, (byte) 22));
        fg2 fg2Var = new fg2(context, (byte) 3);
        TextView textView = (TextView) fg2Var.d;
        TextView textView2 = (TextView) fg2Var.c;
        this.S1 = fg2Var;
        fg2Var.setPadding(pm.M(20.0f), 0, pm.M(20.0f), pm.M(17.0f));
        ((vf0) fg2Var.b).h(jlbVar, new md0(jlbVar));
        textView2.setText(pth.l(jlbVar));
        int i2 = eve.A6;
        fwe.X(textView2, i2, this.K0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new jm2(R.drawable.mini_ephemeral_hidden_14, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) md6.M0(V ? 2131751848 : 2131751846, null));
        fwe.X(textView, i2, this.K0);
        textView.setText(spannableStringBuilder);
        this.b.addView(e61Var2, f2i.f(48.0f, -1, 80, pm.M(12.0f) + this.v0, 0, pm.M(12.0f) + this.v0, pm.M(70.0f) + pm.n));
        this.b.addView(e61Var, f2i.f(48.0f, -1, 80, pm.M(12.0f) + this.v0, 0, pm.M(12.0f) + this.v0, pm.M(12.0f) + pm.n));
        ((jgf) this.T1).O(false);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        switch (this.R1) {
            case 0:
                jgf jgfVar = new jgf(this.m1, getContext(), this.a, 0, true, new i82(this, (byte) 8), this.K0);
                this.T1 = jgfVar;
                jgfVar.r = false;
                return jgfVar;
            default:
                d74 d74Var = new d74(a89Var, getContext(), this.a, 0, true, new i82(this, (byte) 28), this.K0, (byte) 0);
                this.S1 = d74Var;
                return d74Var;
        }
    }

    @Override // nz0
    public final CharSequence F0() {
        switch (this.R1) {
            case 0:
                return null;
            default:
                return md6.M0(2131750783, null);
        }
    }

    public ln2(Context context) {
        super(context, (e) null, false, false, (ave) null);
        this.t1 = 0.1f;
        D();
        a89 a89Var = this.m1;
        int i = this.v0;
        a89Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        uwa uwaVar = new uwa(context, 70, 0);
        frameLayout.addView(uwaVar, f2i.c(-1.0f, -1));
        bu4 bu4Var = new bu4(context, 1, 2);
        rt4 rt4Var = bu4Var.b;
        rt4Var.z = eve.Ok;
        rt4Var.A = eve.Pk;
        rt4Var.b();
        bu4Var.setStarParticlesView(uwaVar);
        frameLayout.addView(bu4Var, f2i.d(jq7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        bu4Var.setPaused(false);
        linearLayout.addView(frameLayout, f2i.c(150.0f, -1));
        TextView textView = new TextView(context);
        sr2.s(textView, 1, 20.0f);
        int i2 = eve.d5;
        fwe.X(textView, i2, this.K0);
        s98.o(textView, 17, null, 2131750783);
        TextView i3 = dja.i(linearLayout, textView, f2i.t(-2, -2, 1, 0, 2, 0, 0), context);
        i3.setTextSize(1, 14.0f);
        fwe.X(i3, i2, this.K0);
        s98.o(i3, 17, null, 2131750782);
        linearLayout.addView(i3, f2i.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        e61 e61Var = new e61(this.K0, context, true);
        e61Var.i(md6.M0(2131750792, null), false, true);
        e61Var.setOnClickListener(new af3(this, (byte) 11));
        frameLayout2.addView(e61Var, f2i.d(-1, 48.0f, jq7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        int i4 = this.v0;
        frameLayout2.setPadding(i4, 0, i4, 0);
        fwe.h(eve.b5, null, frameLayout2);
        this.b.addView(frameLayout2, f2i.e(-1, -2, 87));
        ((d74) this.S1).O(false);
    }
}
