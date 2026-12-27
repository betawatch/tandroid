// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ct2 extends gt2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ it2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct2(it2 it2Var, Context context, byte b) {
        super(it2Var, context);
        this.h = b;
        byte b2 = 5;
        final byte b3 = 0;
        byte b4 = 3;
        switch (b) {
            case 1:
                this.n = it2Var;
                super(it2Var, context);
                cee ceeVar = new cee(context, it2Var.a, 0, false, new xs2(it2Var, b2), new ys2(it2Var, b2), null, it2Var.K0);
                this.d = ceeVar;
                ceeVar.z1();
                cee ceeVar2 = this.d;
                ceeVar2.j3.r = false;
                ceeVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, an.M(60.0f) + an.n);
                this.d.l(new ts2(this, b4));
                this.c.addView(this.d, 0, tzg.c(-1.0f, -1));
                a aVar = new a(context, it2Var.K0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i = ord.A6;
                qsd.l(aVar2, 5, i, it2Var.K0);
                qsd.l(this.a, 3, ord.t8, it2Var.K0);
                this.a.setBackButtonImage(R.drawable.ic_ab_back);
                qsd.l(this.a, 1, ord.s8, it2Var.K0);
                this.a.setTitle(qo6.M0(2131751809, null));
                this.a.getTitleTextView().setTranslationX(-an.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new sk2(this, (byte) 6));
                this.c.addView(this.a, tzg.e(-1, 56, 48));
                LinearLayout j = de9.j(context, 0);
                j.setPadding(an.M(7.0f), 0, an.M(7.0f), an.M(12.0f));
                z71 z71Var = new z71(it2Var.K0, context, true);
                z71Var.e();
                int i2 = ord.X5;
                z71Var.setColor(gr2.f(0.125f, ord.u0(i2, it2Var.K0), ord.u0(i, it2Var.K0)));
                z71Var.setText(qo6.M0(2131751823, null));
                z71Var.f();
                if (z71Var.getBackground() != null) {
                    Drawable background = z71Var.getBackground();
                    krd krdVar = it2Var.K0;
                    z71Var.setBackground(background);
                    lsd o = qsd.o(z71Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        ksd ksdVar = new ksd();
                        o.e = ksdVar;
                        ksdVar.c(i2, i, 3, 0.125f, krdVar);
                        ksdVar.g = qsd.t(background);
                    }
                }
                z71Var.setOnClickListener(new View.OnClickListener(this) { // from class: ht2
                    public final /* synthetic */ ct2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b5 = b3;
                        ct2 ct2Var = this.b;
                        switch (b5) {
                            case 0:
                                ct2Var.n.F1.f(false, true);
                                break;
                            default:
                                ct2Var.n.F1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(z71Var, tzg.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                final byte b5 = 1;
                z71 z71Var2 = new z71(it2Var.K0, context, true);
                z71Var2.setText(qo6.M0(2131751825, null));
                z71Var2.f();
                z71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ht2
                    public final /* synthetic */ ct2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b5;
                        ct2 ct2Var = this.b;
                        switch (b52) {
                            case 0:
                                ct2Var.n.F1.f(false, true);
                                break;
                            default:
                                ct2Var.n.F1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(z71Var2, tzg.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, tzg.f(-2.0f, -1, 80, 0, 0, 0, an.n));
                a();
                break;
            default:
                this.n = it2Var;
                an.F2(this.b);
                cee ceeVar3 = new cee(context, it2Var.a, 0, false, new xs2(it2Var, b4), new ys2(it2Var, (byte) 2), null, it2Var.K0);
                this.d = ceeVar3;
                ceeVar3.z1();
                cee ceeVar4 = this.d;
                ceeVar4.j3.r = false;
                ceeVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, an.M(60.0f) + an.n);
                this.c.addView(it2Var.z1, tzg.g());
                this.c.addView(this.d, 0, tzg.c(-1.0f, -1));
                this.c.addView(it2Var.B1, tzg.g());
                a aVar3 = new a(context, it2Var.K0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                qsd.l(this.a, 5, ord.A6, it2Var.K0);
                qsd.l(this.a, 3, ord.t8, it2Var.K0);
                a aVar4 = this.a;
                boolean z = it2Var.G1;
                aVar4.setBackButtonImage(z ? R.drawable.ic_ab_close : R.drawable.ic_ab_back);
                qsd.l(this.a, 1, ord.s8, it2Var.K0);
                this.a.setTitle(qo6.M0(2131751911, null));
                this.a.getTitleTextView().setTranslationX(-an.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new sk2(this, (byte) 4));
                this.c.addView(this.a, tzg.e(-1, 56, 48));
                this.c.addView(it2Var.x1, tzg.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                s6 y = this.a.y();
                y.setGlassMode(true);
                y.setTranslationX(-an.M(7.0f));
                y.a(3, R.drawable.outline_header_search);
                z71 z71Var3 = new z71(it2Var.K0, getContext(), true);
                it2Var.r1 = z71Var3;
                z71Var3.f();
                it2Var.r1.setText(qo6.M0(2131747396, null));
                it2Var.r1.setOnClickListener(new t91(this, (byte) 21));
                if (z) {
                    it2Var.r1.setVisibility(8);
                }
                this.c.addView(it2Var.r1, tzg.f(48.0f, -1, 80, an.M(12.0f), 0, an.M(12.0f), an.M(12.0f) + an.n));
                a();
                break;
        }
    }

    @Override // gt2
    public final float b() {
        switch (this.h) {
            case 0:
                return ttg.a(this.n.l1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override // gt2
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.x1.setTranslationY(Math.max(an.M(8.0f) + an.m, b() + an.M(4.0f)));
                break;
            default:
                super.c();
                break;
        }
    }
}
