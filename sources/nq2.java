// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class nq2 extends qq2 {
    public final gf0 h;
    public final uc0 n;
    public final /* synthetic */ sq2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq2(sq2 sq2Var, Context context) {
        super(sq2Var, context);
        this.r = sq2Var;
        byte b = 4;
        mhc mhcVar = new mhc(context, sq2Var.a, 0, false, new gq2(sq2Var, b), new hq2(sq2Var, (byte) 3), new hq2(sq2Var, b), sq2Var.H0);
        this.d = mhcVar;
        mhcVar.y1();
        mhc mhcVar2 = this.d;
        mhcVar2.h3.r = false;
        mhcVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, ul.M(60.0f) + ul.n);
        ul.D2(this.b);
        this.c.addView(sq2Var.v1, n0f.g());
        this.c.addView(this.d, n0f.g());
        this.c.addView(sq2Var.x1, n0f.g());
        a aVar = new a(context, sq2Var.H0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        qwb.l(this.a, 5, svb.G6, sq2Var.H0);
        qwb.l(this.a, 3, svb.z8, sq2Var.H0);
        this.a.setBackButtonImage(R.drawable.ic_ab_back);
        qwb.l(this.a, 1, svb.y8, sq2Var.H0);
        this.a.setTitle(ai3.l(sq2Var.l1));
        this.a.getTitleTextView().setTranslationX(-ul.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new jp2(this, b));
        uc0 uc0Var = new uc0(sq2Var.l1);
        this.n = uc0Var;
        gf0 gf0Var = new gf0(getContext());
        this.h = gf0Var;
        gf0Var.setRoundRadius(ul.M(9.0f));
        gf0Var.g(sq2Var.l1, uc0Var);
        this.a.addView(gf0Var, n0f.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, n0f.e(-1, 56, 48));
        this.c.addView(sq2Var.t1, n0f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        s6 x = this.a.x();
        x.setGlassMode(true);
        x.setTranslationX(-ul.M(7.0f));
        x.a(3, R.drawable.outline_header_search);
        if (se2.N(sq2Var.l1)) {
            x.a(2, R.drawable.msg_download_settings);
        }
        g61 g61Var = new g61(sq2Var.H0, getContext(), true);
        g61Var.f();
        if (se2.w(27, sq2Var.l1)) {
            ro2 ro2Var = new ro2(R.drawable.filled_add_album, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) fg6.M0(2131751947, null));
            spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
            g61Var.setText(spannableStringBuilder);
        } else {
            g61Var.setText(fg6.M0(2131747506, null));
        }
        sq2Var.n1 = g61Var;
        g61Var.setOnClickListener(new x91(this, (byte) 20));
        this.c.addView(g61Var, n0f.f(48.0f, -1, 80, ul.M(12.0f), 0, ul.M(12.0f), ul.M(12.0f) + ul.n));
        a();
    }

    @Override // qq2
    public final float b() {
        return pte.a(this.r.h1.e) * super.b();
    }

    @Override // qq2
    public final void c() {
        super.c();
        this.r.t1.setTranslationY(Math.max(ul.M(8.0f) + ul.m, b() + ul.M(4.0f)));
    }
}
