// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class oq2 extends sq2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ uq2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq2(uq2 uq2Var, Context context, byte b) {
        super(uq2Var, context);
        this.h = b;
        byte b2 = 5;
        final byte b3 = 0;
        byte b4 = 3;
        switch (b) {
            case 1:
                this.n = uq2Var;
                super(uq2Var, context);
                l8f l8fVar = new l8f(context, uq2Var.a, 0, false, new jq2(uq2Var, b2), new kq2(uq2Var, b2), null, uq2Var.K0);
                this.d = l8fVar;
                l8fVar.z1();
                l8f l8fVar2 = this.d;
                l8fVar2.j3.r = false;
                l8fVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, nm.M(60.0f) + nm.n);
                this.d.l(new fq2(this, b4));
                this.c.addView(this.d, 0, euh.c(-1.0f, -1));
                a aVar = new a(context, uq2Var.K0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i = yle.A6;
                ane.l(aVar2, 5, i, uq2Var.K0);
                ane.l(this.a, 3, yle.t8, uq2Var.K0);
                this.a.setBackButtonImage(R.drawable.ic_ab_back);
                ane.l(this.a, 1, yle.s8, uq2Var.K0);
                this.a.setTitle(fj6.M0(2131751809, null));
                this.a.getTitleTextView().setTranslationX(-nm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new gi2(this, (byte) 6));
                this.c.addView(this.a, euh.e(-1, 56, 48));
                LinearLayout j = y69.j(context, 0);
                j.setPadding(nm.M(7.0f), 0, nm.M(7.0f), nm.M(12.0f));
                w61 w61Var = new w61(uq2Var.K0, context, true);
                w61Var.e();
                int i2 = yle.X5;
                w61Var.setColor(so2.f(0.125f, yle.u0(i2, uq2Var.K0), yle.u0(i, uq2Var.K0)));
                w61Var.setText(fj6.M0(2131751823, null));
                w61Var.f();
                if (w61Var.getBackground() != null) {
                    Drawable background = w61Var.getBackground();
                    ule uleVar = uq2Var.K0;
                    w61Var.setBackground(background);
                    vme o = ane.o(w61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        ume umeVar = new ume();
                        o.e = umeVar;
                        umeVar.c(i2, i, 3, 0.125f, uleVar);
                        umeVar.g = ane.t(background);
                    }
                }
                w61Var.setOnClickListener(new View.OnClickListener(this) { // from class: tq2
                    public final /* synthetic */ oq2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b5 = b3;
                        oq2 oq2Var = this.b;
                        switch (b5) {
                            case 0:
                                oq2Var.n.F1.f(false, true);
                                break;
                            default:
                                oq2Var.n.F1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(w61Var, euh.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                final byte b5 = 1;
                w61 w61Var2 = new w61(uq2Var.K0, context, true);
                w61Var2.setText(fj6.M0(2131751825, null));
                w61Var2.f();
                w61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: tq2
                    public final /* synthetic */ oq2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b5;
                        oq2 oq2Var = this.b;
                        switch (b52) {
                            case 0:
                                oq2Var.n.F1.f(false, true);
                                break;
                            default:
                                oq2Var.n.F1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(w61Var2, euh.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, euh.f(-2.0f, -1, 80, 0, 0, 0, nm.n));
                a();
                break;
            default:
                this.n = uq2Var;
                nm.F2(this.b);
                l8f l8fVar3 = new l8f(context, uq2Var.a, 0, false, new jq2(uq2Var, b4), new kq2(uq2Var, (byte) 2), null, uq2Var.K0);
                this.d = l8fVar3;
                l8fVar3.z1();
                l8f l8fVar4 = this.d;
                l8fVar4.j3.r = false;
                l8fVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, nm.M(60.0f) + nm.n);
                this.c.addView(uq2Var.z1, euh.g());
                this.c.addView(this.d, 0, euh.c(-1.0f, -1));
                this.c.addView(uq2Var.B1, euh.g());
                a aVar3 = new a(context, uq2Var.K0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                ane.l(this.a, 5, yle.A6, uq2Var.K0);
                ane.l(this.a, 3, yle.t8, uq2Var.K0);
                a aVar4 = this.a;
                boolean z = uq2Var.G1;
                aVar4.setBackButtonImage(z ? R.drawable.ic_ab_close : R.drawable.ic_ab_back);
                ane.l(this.a, 1, yle.s8, uq2Var.K0);
                this.a.setTitle(fj6.M0(2131751911, null));
                this.a.getTitleTextView().setTranslationX(-nm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new gi2(this, (byte) 4));
                this.c.addView(this.a, euh.e(-1, 56, 48));
                this.c.addView(uq2Var.x1, euh.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                r6 y = this.a.y();
                y.setGlassMode(true);
                y.setTranslationX(-nm.M(7.0f));
                y.a(3, R.drawable.outline_header_search);
                w61 w61Var3 = new w61(uq2Var.K0, getContext(), true);
                uq2Var.r1 = w61Var3;
                w61Var3.f();
                uq2Var.r1.setText(fj6.M0(2131747363, null));
                uq2Var.r1.setOnClickListener(new p81(this, (byte) 21));
                if (z) {
                    uq2Var.r1.setVisibility(8);
                }
                this.c.addView(uq2Var.r1, euh.f(48.0f, -1, 80, nm.M(12.0f), 0, nm.M(12.0f), nm.M(12.0f) + nm.n));
                a();
                break;
        }
    }

    @Override // sq2
    public final float b() {
        switch (this.h) {
            case 0:
                return joh.a(this.n.l1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override // sq2
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.x1.setTranslationY(Math.max(nm.M(8.0f) + nm.m, b() + nm.M(4.0f)));
                break;
            default:
                super.c();
                break;
        }
    }
}
