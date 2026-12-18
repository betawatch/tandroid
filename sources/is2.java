// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class is2 extends ls2 {
    public final xf0 h;
    public final ld0 n;
    public final /* synthetic */ ns2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is2(ns2 ns2Var, Context context) {
        super(ns2Var, context);
        this.r = ns2Var;
        byte b = 4;
        qsc qscVar = new qsc(context, ns2Var.a, 0, false, new bs2(ns2Var, b), new cs2(ns2Var, (byte) 3), new cs2(ns2Var, b), ns2Var.K0);
        this.d = qscVar;
        qscVar.y1();
        qsc qscVar2 = this.d;
        qscVar2.k3.r = false;
        qscVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, cm.M(60.0f) + cm.n);
        cm.E2(this.b);
        this.c.addView(ns2Var.y1, zdf.g());
        this.c.addView(this.d, zdf.g());
        this.c.addView(ns2Var.A1, zdf.g());
        a aVar = new a(context, ns2Var.K0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        m7c.l(this.a, 5, j6c.A6, ns2Var.K0);
        m7c.l(this.a, 3, j6c.t8, ns2Var.K0);
        this.a.setBackButtonImage(R.drawable.ic_ab_back);
        m7c.l(this.a, 1, j6c.s8, ns2Var.K0);
        this.a.setTitle(gl3.l(ns2Var.o1));
        this.a.getTitleTextView().setTranslationX(-cm.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new xj2(this, (byte) 5));
        ld0 ld0Var = new ld0(ns2Var.o1);
        this.n = ld0Var;
        xf0 xf0Var = new xf0(getContext());
        this.h = xf0Var;
        xf0Var.setRoundRadius(cm.M(9.0f));
        xf0Var.g(ns2Var.o1, ld0Var);
        this.a.addView(xf0Var, zdf.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, zdf.e(-1, 56, 48));
        this.c.addView(ns2Var.w1, zdf.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        s6 w = this.a.w();
        w.setGlassMode(true);
        w.setTranslationX(-cm.M(7.0f));
        w.a(3, R.drawable.outline_header_search);
        if (dg2.N(ns2Var.o1)) {
            w.a(2, R.drawable.msg_download_settings);
        }
        f71 f71Var = new f71(ns2Var.K0, getContext(), true);
        f71Var.f();
        if (dg2.w(27, ns2Var.o1)) {
            mq2 mq2Var = new mq2(R.drawable.filled_add_album, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) on6.M0(2131751948, null));
            spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
            f71Var.setText(spannableStringBuilder);
        } else {
            f71Var.setText(on6.M0(2131747437, null));
        }
        ns2Var.q1 = f71Var;
        f71Var.setOnClickListener(new o91(this, (byte) 21));
        this.c.addView(f71Var, zdf.f(48.0f, -1, 80, cm.M(12.0f), 0, cm.M(12.0f), cm.M(12.0f) + cm.n));
        a();
    }

    @Override // ls2
    public final float b() {
        return l7f.a(this.r.k1.e) * super.b();
    }

    @Override // ls2
    public final void c() {
        super.c();
        this.r.w1.setTranslationY(Math.max(cm.M(8.0f) + cm.m, b() + cm.M(4.0f)));
    }
}
