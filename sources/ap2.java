// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ap2 extends ep2 {
    public final de0 h;
    public final rb0 n;
    public final /* synthetic */ gp2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap2(gp2 gp2Var, Context context) {
        super(gp2Var, context);
        this.r = gp2Var;
        byte b = 4;
        hcc hccVar = new hcc(context, gp2Var.a, 0, false, new uo2(gp2Var, b), new vo2(gp2Var, (byte) 3), new vo2(gp2Var, b), gp2Var.J0);
        this.d = hccVar;
        hccVar.u1();
        hcc hccVar2 = this.d;
        hccVar2.g3.r = false;
        hccVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, gl.M(60.0f) + gl.n);
        gl.C2(this.b);
        this.c.addView(gp2Var.z1, que.g());
        this.c.addView(this.d, que.g());
        this.c.addView(gp2Var.B1, que.g());
        a aVar = new a(context, gp2Var.J0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        nrb.l(this.a, 5, pqb.G6, gp2Var.J0);
        nrb.l(this.a, 3, pqb.z8, gp2Var.J0);
        this.a.setBackButtonImage(R.drawable.ic_ab_back);
        nrb.l(this.a, 1, pqb.y8, gp2Var.J0);
        this.a.setTitle(fg3.l(gp2Var.p1));
        this.a.getTitleTextView().setTranslationX(-gl.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new tg2(this, (byte) 5));
        rb0 rb0Var = new rb0(gp2Var.p1);
        this.n = rb0Var;
        de0 de0Var = new de0(getContext());
        this.h = de0Var;
        de0Var.setRoundRadius(gl.M(9.0f));
        de0Var.g(gp2Var.p1, rb0Var);
        this.a.addView(de0Var, que.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, que.e(-1, 56, 48));
        this.c.addView(gp2Var.x1, que.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        r6 u = this.a.u();
        u.setGlassMode(true);
        u.setTranslationX(-gl.M(7.0f));
        u.a(3, R.drawable.outline_header_search);
        if (fd2.N(gp2Var.p1)) {
            u.a(2, R.drawable.msg_download_settings);
        }
        d51 d51Var = new d51(gp2Var.J0, getContext(), true);
        d51Var.f();
        if (fd2.w(27, gp2Var.p1)) {
            fn2 fn2Var = new fn2(R.drawable.filled_add_album, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) sc6.M0(2131751946, null));
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
            d51Var.setText(spannableStringBuilder);
        } else {
            d51Var.setText(sc6.M0(2131747550, null));
        }
        gp2Var.r1 = d51Var;
        d51Var.setOnClickListener(new t81(this, (byte) 20));
        this.c.addView(d51Var, que.f(48.0f, -1, 80, gl.M(12.0f), 0, gl.M(12.0f), gl.M(12.0f) + gl.n));
        a();
    }

    @Override // ep2
    public final float b() {
        return nne.a(this.r.l1.e) * super.b();
    }

    @Override // ep2
    public final void c() {
        super.c();
        this.r.x1.setTranslationY(Math.max(gl.M(8.0f) + gl.m, b() + gl.M(4.0f)));
    }
}
