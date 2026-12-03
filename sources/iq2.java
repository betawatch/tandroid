// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class iq2 extends lq2 {
    public final af0 h;
    public final oc0 n;
    public final /* synthetic */ nq2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq2(nq2 nq2Var, Context context) {
        super(nq2Var, context);
        this.r = nq2Var;
        byte b = 4;
        qfc qfcVar = new qfc(context, nq2Var.a, 0, false, new bq2(nq2Var, b), new cq2(nq2Var, (byte) 3), new cq2(nq2Var, b), nq2Var.H0);
        this.d = qfcVar;
        qfcVar.y1();
        qfc qfcVar2 = this.d;
        qfcVar2.g3.r = false;
        qfcVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, ol.M(60.0f) + ol.n);
        ol.C2(this.b);
        this.c.addView(nq2Var.v1, tye.g());
        this.c.addView(this.d, tye.g());
        this.c.addView(nq2Var.x1, tye.g());
        a aVar = new a(context, nq2Var.H0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        vub.l(this.a, 5, xtb.G6, nq2Var.H0);
        vub.l(this.a, 3, xtb.z8, nq2Var.H0);
        this.a.setBackButtonImage(R.drawable.ic_ab_back);
        vub.l(this.a, 1, xtb.y8, nq2Var.H0);
        this.a.setTitle(uh3.l(nq2Var.l1));
        this.a.getTitleTextView().setTranslationX(-ol.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new ep2(this, b));
        oc0 oc0Var = new oc0(nq2Var.l1);
        this.n = oc0Var;
        af0 af0Var = new af0(getContext());
        this.h = af0Var;
        af0Var.setRoundRadius(ol.M(9.0f));
        af0Var.g(nq2Var.l1, oc0Var);
        this.a.addView(af0Var, tye.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, tye.e(-1, 56, 48));
        this.c.addView(nq2Var.t1, tye.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        r6 w = this.a.w();
        w.setGlassMode(true);
        w.setTranslationX(-ol.M(7.0f));
        w.a(3, R.drawable.outline_header_search);
        if (ne2.N(nq2Var.l1)) {
            w.a(2, R.drawable.msg_download_settings);
        }
        a61 a61Var = new a61(nq2Var.H0, getContext(), true);
        a61Var.f();
        if (ne2.w(27, nq2Var.l1)) {
            mo2 mo2Var = new mo2(R.drawable.filled_add_album, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) pf6.M0(2131751946, null));
            spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
            a61Var.setText(spannableStringBuilder);
        } else {
            a61Var.setText(pf6.M0(2131747545, null));
        }
        nq2Var.n1 = a61Var;
        a61Var.setOnClickListener(new r91(this, (byte) 20));
        this.c.addView(a61Var, tye.f(48.0f, -1, 80, ol.M(12.0f), 0, ol.M(12.0f), ol.M(12.0f) + ol.n));
        a();
    }

    @Override // lq2
    public final float b() {
        return vre.a(this.r.h1.e) * super.b();
    }

    @Override // lq2
    public final void c() {
        super.c();
        this.r.t1.setTranslationY(Math.max(ol.M(8.0f) + ol.m, b() + ol.M(4.0f)));
    }
}
