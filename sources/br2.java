// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class br2 extends er2 {
    public final mf0 h;
    public final ad0 n;
    public final /* synthetic */ gr2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br2(gr2 gr2Var, Context context) {
        super(gr2Var, context);
        this.r = gr2Var;
        byte b = 4;
        pmc pmcVar = new pmc(context, gr2Var.a, 0, false, new uq2(gr2Var, b), new vq2(gr2Var, (byte) 3), new vq2(gr2Var, b), gr2Var.H0);
        this.d = pmcVar;
        pmcVar.z1();
        pmc pmcVar2 = this.d;
        pmcVar2.g3.r = false;
        pmcVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, bm.M(60.0f) + bm.n);
        bm.F2(this.b);
        this.c.addView(gr2Var.v1, n6f.g());
        this.c.addView(this.d, n6f.g());
        this.c.addView(gr2Var.x1, n6f.g());
        a aVar = new a(context, gr2Var.H0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        r1c.l(this.a, 5, p0c.A6, gr2Var.H0);
        r1c.l(this.a, 3, p0c.t8, gr2Var.H0);
        this.a.setBackButtonImage(R.drawable.ic_ab_back);
        r1c.l(this.a, 1, p0c.s8, gr2Var.H0);
        this.a.setTitle(qi3.l(gr2Var.l1));
        this.a.getTitleTextView().setTranslationX(-bm.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new ui2(this, (byte) 5));
        ad0 ad0Var = new ad0(gr2Var.l1);
        this.n = ad0Var;
        mf0 mf0Var = new mf0(getContext());
        this.h = mf0Var;
        mf0Var.setRoundRadius(bm.M(9.0f));
        mf0Var.g(gr2Var.l1, ad0Var);
        this.a.addView(mf0Var, n6f.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, n6f.e(-1, 56, 48));
        this.c.addView(gr2Var.t1, n6f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        s6 w = this.a.w();
        w.setGlassMode(true);
        w.setTranslationX(-bm.M(7.0f));
        w.a(3, R.drawable.outline_header_search);
        if (bf2.N(gr2Var.l1)) {
            w.a(2, R.drawable.msg_download_settings);
        }
        l61 l61Var = new l61(gr2Var.H0, getContext(), true);
        l61Var.f();
        if (bf2.w(27, gr2Var.l1)) {
            gp2 gp2Var = new gp2(R.drawable.filled_add_album, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) wi6.M0(2131751945, null));
            spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
            l61Var.setText(spannableStringBuilder);
        } else {
            l61Var.setText(wi6.M0(2131747424, null));
        }
        gr2Var.n1 = l61Var;
        l61Var.setOnClickListener(new u81(this, (byte) 21));
        this.c.addView(l61Var, n6f.f(48.0f, -1, 80, bm.M(12.0f), 0, bm.M(12.0f), bm.M(12.0f) + bm.n));
        a();
    }

    @Override // er2
    public final float b() {
        return kze.a(this.r.h1.e) * super.b();
    }

    @Override // er2
    public final void c() {
        super.c();
        this.r.t1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, b() + bm.M(4.0f)));
    }
}
