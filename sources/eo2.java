// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class eo2 extends ho2 {
    public final vf0 h;
    public final md0 n;
    public final /* synthetic */ jo2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo2(jo2 jo2Var, Context context) {
        super(jo2Var, context);
        this.r = jo2Var;
        byte b = 4;
        ogf ogfVar = new ogf(context, jo2Var.a, 0, false, new yn2(jo2Var, b), new zn2(jo2Var, (byte) 3), new zn2(jo2Var, b), jo2Var.K0);
        this.d = ogfVar;
        ogfVar.z1();
        ogf ogfVar2 = this.d;
        ogfVar2.j3.r = false;
        ogfVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, pm.M(60.0f) + pm.n);
        pm.F2(this.b);
        this.c.addView(jo2Var.y1, f2i.g());
        this.c.addView(this.d, f2i.g());
        this.c.addView(jo2Var.A1, f2i.g());
        a aVar = new a(context, jo2Var.K0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        fwe.l(this.a, 5, eve.A6, jo2Var.K0);
        fwe.l(this.a, 3, eve.t8, jo2Var.K0);
        this.a.setBackButtonImage(R.drawable.ic_ab_back);
        fwe.l(this.a, 1, eve.s8, jo2Var.K0);
        this.a.setTitle(pth.l(jo2Var.o1));
        this.a.getTitleTextView().setTranslationX(-pm.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new yf2(this, (byte) 5));
        md0 md0Var = new md0(jo2Var.o1);
        this.n = md0Var;
        vf0 vf0Var = new vf0(getContext());
        this.h = vf0Var;
        vf0Var.setRoundRadius(pm.M(9.0f));
        vf0Var.h(jo2Var.o1, md0Var);
        this.a.addView(vf0Var, f2i.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, f2i.e(-1, 56, 48));
        this.c.addView(jo2Var.w1, f2i.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        t6 y = this.a.y();
        y.setGlassMode(true);
        y.setTranslationX(-pm.M(7.0f));
        y.a(3, R.drawable.outline_header_search);
        if (lc2.N(jo2Var.o1)) {
            y.a(2, R.drawable.msg_download_settings);
        }
        e61 e61Var = new e61(jo2Var.K0, getContext(), true);
        e61Var.f();
        if (lc2.w(27, jo2Var.o1)) {
            jm2 jm2Var = new jm2(R.drawable.filled_add_album, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) md6.M0(2131751912, null));
            spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
            e61Var.setText(spannableStringBuilder);
        } else {
            e61Var.setText(md6.M0(2131747363, null));
        }
        jo2Var.q1 = e61Var;
        e61Var.setOnClickListener(new x71(this, (byte) 22));
        this.c.addView(e61Var, f2i.f(48.0f, -1, 80, pm.M(12.0f), 0, pm.M(12.0f), pm.M(12.0f) + pm.n));
        a();
    }

    @Override // ho2
    public final float b() {
        return twh.a(this.r.k1.e) * super.b();
    }

    @Override // ho2
    public final void c() {
        super.c();
        this.r.w1.setTranslationY(Math.max(pm.M(8.0f) + pm.m, b() + pm.M(4.0f)));
    }
}
