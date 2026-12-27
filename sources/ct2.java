// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ct2 extends ft2 {
    public final vg0 h;
    public final je0 n;
    public final /* synthetic */ ht2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct2(ht2 ht2Var, Context context) {
        super(ht2Var, context);
        this.r = ht2Var;
        byte b = 4;
        qce qceVar = new qce(context, ht2Var.a, 0, false, new ws2(ht2Var, b), new xs2(ht2Var, (byte) 3), new xs2(ht2Var, b), ht2Var.K0);
        this.d = qceVar;
        qceVar.z1();
        qce qceVar2 = this.d;
        qceVar2.j3.r = false;
        qceVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, an.M(60.0f) + an.n);
        an.F2(this.b);
        this.c.addView(ht2Var.y1, hyg.g());
        this.c.addView(this.d, hyg.g());
        this.c.addView(ht2Var.A1, hyg.g());
        a aVar = new a(context, ht2Var.K0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        hrd.l(this.a, 5, fqd.A6, ht2Var.K0);
        hrd.l(this.a, 3, fqd.t8, ht2Var.K0);
        this.a.setBackButtonImage(R.drawable.ic_ab_back);
        hrd.l(this.a, 1, fqd.s8, ht2Var.K0);
        this.a.setTitle(cm3.l(ht2Var.o1));
        this.a.getTitleTextView().setTranslationX(-an.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new rk2(this, (byte) 5));
        je0 je0Var = new je0(ht2Var.o1);
        this.n = je0Var;
        vg0 vg0Var = new vg0(getContext());
        this.h = vg0Var;
        vg0Var.setRoundRadius(an.M(9.0f));
        vg0Var.g(ht2Var.o1, je0Var);
        this.a.addView(vg0Var, hyg.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, hyg.e(-1, 56, 48));
        this.c.addView(ht2Var.w1, hyg.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        s6 y = this.a.y();
        y.setGlassMode(true);
        y.setTranslationX(-an.M(7.0f));
        y.a(3, R.drawable.outline_header_search);
        if (xg2.N(ht2Var.o1)) {
            y.a(2, R.drawable.msg_download_settings);
        }
        y71 y71Var = new y71(ht2Var.K0, getContext(), true);
        y71Var.f();
        if (xg2.w(27, ht2Var.o1)) {
            gr2 gr2Var = new gr2(R.drawable.filled_add_album, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) oo6.M0(2131751912, null));
            spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
            y71Var.setText(spannableStringBuilder);
        } else {
            y71Var.setText(oo6.M0(2131747396, null));
        }
        ht2Var.q1 = y71Var;
        y71Var.setOnClickListener(new s91(this, (byte) 22));
        this.c.addView(y71Var, hyg.f(48.0f, -1, 80, an.M(12.0f), 0, an.M(12.0f), an.M(12.0f) + an.n));
        a();
    }

    @Override // ft2
    public final float b() {
        return hsg.a(this.r.k1.e) * super.b();
    }

    @Override // ft2
    public final void c() {
        super.c();
        this.r.w1.setTranslationY(Math.max(an.M(8.0f) + an.m, b() + an.M(4.0f)));
    }
}
