// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bt2 extends ft2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ht2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt2(ht2 ht2Var, Context context, byte b) {
        super(ht2Var, context);
        this.h = b;
        byte b2 = 5;
        final byte b3 = 0;
        byte b4 = 3;
        switch (b) {
            case 1:
                this.n = ht2Var;
                super(ht2Var, context);
                qce qceVar = new qce(context, ht2Var.a, 0, false, new ws2(ht2Var, b2), new xs2(ht2Var, b2), null, ht2Var.K0);
                this.d = qceVar;
                qceVar.z1();
                qce qceVar2 = this.d;
                qceVar2.j3.r = false;
                qceVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, an.M(60.0f) + an.n);
                this.d.l(new ss2(this, b4));
                this.c.addView(this.d, 0, hyg.c(-1.0f, -1));
                a aVar = new a(context, ht2Var.K0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i = fqd.A6;
                hrd.l(aVar2, 5, i, ht2Var.K0);
                hrd.l(this.a, 3, fqd.t8, ht2Var.K0);
                this.a.setBackButtonImage(R.drawable.ic_ab_back);
                hrd.l(this.a, 1, fqd.s8, ht2Var.K0);
                this.a.setTitle(oo6.M0(2131751809, null));
                this.a.getTitleTextView().setTranslationX(-an.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new rk2(this, (byte) 6));
                this.c.addView(this.a, hyg.e(-1, 56, 48));
                LinearLayout j = dd9.j(context, 0);
                j.setPadding(an.M(7.0f), 0, an.M(7.0f), an.M(12.0f));
                y71 y71Var = new y71(ht2Var.K0, context, true);
                y71Var.e();
                int i2 = fqd.X5;
                y71Var.setColor(fr2.f(0.125f, fqd.u0(i2, ht2Var.K0), fqd.u0(i, ht2Var.K0)));
                y71Var.setText(oo6.M0(2131751823, null));
                y71Var.f();
                if (y71Var.getBackground() != null) {
                    Drawable background = y71Var.getBackground();
                    bqd bqdVar = ht2Var.K0;
                    y71Var.setBackground(background);
                    crd o = hrd.o(y71Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        brd brdVar = new brd();
                        o.e = brdVar;
                        brdVar.c(i2, i, 3, 0.125f, bqdVar);
                        brdVar.g = hrd.t(background);
                    }
                }
                y71Var.setOnClickListener(new View.OnClickListener(this) { // from class: gt2
                    public final /* synthetic */ bt2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b5 = b3;
                        bt2 bt2Var = this.b;
                        switch (b5) {
                            case 0:
                                bt2Var.n.F1.f(false, true);
                                break;
                            default:
                                bt2Var.n.F1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(y71Var, hyg.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                final byte b5 = 1;
                y71 y71Var2 = new y71(ht2Var.K0, context, true);
                y71Var2.setText(oo6.M0(2131751825, null));
                y71Var2.f();
                y71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: gt2
                    public final /* synthetic */ bt2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b5;
                        bt2 bt2Var = this.b;
                        switch (b52) {
                            case 0:
                                bt2Var.n.F1.f(false, true);
                                break;
                            default:
                                bt2Var.n.F1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(y71Var2, hyg.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, hyg.f(-2.0f, -1, 80, 0, 0, 0, an.n));
                a();
                break;
            default:
                this.n = ht2Var;
                an.F2(this.b);
                qce qceVar3 = new qce(context, ht2Var.a, 0, false, new ws2(ht2Var, b4), new xs2(ht2Var, (byte) 2), null, ht2Var.K0);
                this.d = qceVar3;
                qceVar3.z1();
                qce qceVar4 = this.d;
                qceVar4.j3.r = false;
                qceVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, an.M(60.0f) + an.n);
                this.c.addView(ht2Var.z1, hyg.g());
                this.c.addView(this.d, 0, hyg.c(-1.0f, -1));
                this.c.addView(ht2Var.B1, hyg.g());
                a aVar3 = new a(context, ht2Var.K0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                hrd.l(this.a, 5, fqd.A6, ht2Var.K0);
                hrd.l(this.a, 3, fqd.t8, ht2Var.K0);
                a aVar4 = this.a;
                boolean z = ht2Var.G1;
                aVar4.setBackButtonImage(z ? R.drawable.ic_ab_close : R.drawable.ic_ab_back);
                hrd.l(this.a, 1, fqd.s8, ht2Var.K0);
                this.a.setTitle(oo6.M0(2131751911, null));
                this.a.getTitleTextView().setTranslationX(-an.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new rk2(this, (byte) 4));
                this.c.addView(this.a, hyg.e(-1, 56, 48));
                this.c.addView(ht2Var.x1, hyg.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                s6 y = this.a.y();
                y.setGlassMode(true);
                y.setTranslationX(-an.M(7.0f));
                y.a(3, R.drawable.outline_header_search);
                y71 y71Var3 = new y71(ht2Var.K0, getContext(), true);
                ht2Var.r1 = y71Var3;
                y71Var3.f();
                ht2Var.r1.setText(oo6.M0(2131747396, null));
                ht2Var.r1.setOnClickListener(new s91(this, (byte) 21));
                if (z) {
                    ht2Var.r1.setVisibility(8);
                }
                this.c.addView(ht2Var.r1, hyg.f(48.0f, -1, 80, an.M(12.0f), 0, an.M(12.0f), an.M(12.0f) + an.n));
                a();
                break;
        }
    }

    @Override // ft2
    public final float b() {
        switch (this.h) {
            case 0:
                return hsg.a(this.n.l1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override // ft2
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
