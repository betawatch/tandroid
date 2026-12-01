// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class up2 extends yp2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ aq2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up2(aq2 aq2Var, Context context, byte b) {
        super(aq2Var, context);
        this.h = b;
        byte b2 = 2;
        final byte b3 = 0;
        byte b4 = 3;
        byte b5 = 5;
        switch (b) {
            case 1:
                this.n = aq2Var;
                super(aq2Var, context);
                tec tecVar = new tec(context, aq2Var.a, 0, false, new op2(aq2Var, b5), new pp2(aq2Var, b5), null, aq2Var.H0);
                this.d = tecVar;
                tecVar.x1();
                tec tecVar2 = this.d;
                tecVar2.g3.r = false;
                tecVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, gl.M(60.0f) + gl.n);
                this.d.j(new tp2(this, b2));
                this.c.addView(this.d, 0, uxe.c(-1.0f, -1));
                a aVar = new a(context, aq2Var.H0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i = ctb.G6;
                aub.l(aVar2, 5, i, aq2Var.H0);
                aub.l(this.a, 3, ctb.z8, aq2Var.H0);
                this.a.setBackButtonImage(R.drawable.ic_ab_back);
                aub.l(this.a, 1, ctb.y8, aq2Var.H0);
                this.a.setTitle(ve6.M0(2131751843, null));
                this.a.getTitleTextView().setTranslationX(-gl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ro2(this, b5));
                this.c.addView(this.a, uxe.e(-1, 56, 48));
                LinearLayout i2 = mm9.i(context, 0);
                i2.setPadding(gl.M(7.0f), 0, gl.M(7.0f), gl.M(12.0f));
                o51 o51Var = new o51(aq2Var.H0, context, true);
                o51Var.e();
                int i3 = ctb.d6;
                o51Var.setColor(yn2.f(0.125f, ctb.v0(i3, aq2Var.H0), ctb.v0(i, aq2Var.H0)));
                o51Var.setText(ve6.M0(2131751857, null));
                o51Var.f();
                if (o51Var.getBackground() != null) {
                    Drawable background = o51Var.getBackground();
                    ysb ysbVar = aq2Var.H0;
                    o51Var.setBackground(background);
                    vtb o = aub.o(o51Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        utb utbVar = new utb();
                        o.e = utbVar;
                        utbVar.c(i3, i, 3, 0.125f, ysbVar);
                        utbVar.g = aub.t(background);
                    }
                }
                o51Var.setOnClickListener(new View.OnClickListener(this) { // from class: zp2
                    public final /* synthetic */ up2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b3;
                        up2 up2Var = this.b;
                        switch (b6) {
                            case 0:
                                up2Var.n.C1.f(false, true);
                                break;
                            default:
                                up2Var.n.C1.f(true, true);
                                break;
                        }
                    }
                });
                i2.addView(o51Var, uxe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                final byte b6 = 1;
                o51 o51Var2 = new o51(aq2Var.H0, context, true);
                o51Var2.setText(ve6.M0(2131751859, null));
                o51Var2.f();
                o51Var2.setOnClickListener(new View.OnClickListener(this) { // from class: zp2
                    public final /* synthetic */ up2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b6;
                        up2 up2Var = this.b;
                        switch (b62) {
                            case 0:
                                up2Var.n.C1.f(false, true);
                                break;
                            default:
                                up2Var.n.C1.f(true, true);
                                break;
                        }
                    }
                });
                i2.addView(o51Var2, uxe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(i2, uxe.f(-2.0f, -1, 80, 0, 0, 0, gl.n));
                a();
                break;
            default:
                this.n = aq2Var;
                gl.C2(this.b);
                tec tecVar3 = new tec(context, aq2Var.a, 0, false, new op2(aq2Var, b4), new pp2(aq2Var, b2), null, aq2Var.H0);
                this.d = tecVar3;
                tecVar3.x1();
                tec tecVar4 = this.d;
                tecVar4.g3.r = false;
                tecVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, gl.M(60.0f) + gl.n);
                this.c.addView(aq2Var.w1, uxe.g());
                this.c.addView(this.d, 0, uxe.c(-1.0f, -1));
                this.c.addView(aq2Var.y1, uxe.g());
                a aVar3 = new a(context, aq2Var.H0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                aub.l(this.a, 5, ctb.G6, aq2Var.H0);
                aub.l(this.a, 3, ctb.z8, aq2Var.H0);
                a aVar4 = this.a;
                boolean z = aq2Var.D1;
                aVar4.setBackButtonImage(z ? R.drawable.ic_ab_close : R.drawable.ic_ab_back);
                aub.l(this.a, 1, ctb.y8, aq2Var.H0);
                this.a.setTitle(ve6.M0(2131751945, null));
                this.a.getTitleTextView().setTranslationX(-gl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ro2(this, b4));
                this.c.addView(this.a, uxe.e(-1, 56, 48));
                this.c.addView(aq2Var.u1, uxe.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                r6 x = this.a.x();
                x.setGlassMode(true);
                x.setTranslationX(-gl.M(7.0f));
                x.a(3, R.drawable.outline_header_search);
                o51 o51Var3 = new o51(aq2Var.H0, getContext(), true);
                aq2Var.o1 = o51Var3;
                o51Var3.f();
                aq2Var.o1.setText(ve6.M0(2131747550, null));
                aq2Var.o1.setOnClickListener(new f91(this, (byte) 19));
                if (z) {
                    aq2Var.o1.setVisibility(8);
                }
                this.c.addView(aq2Var.o1, uxe.f(48.0f, -1, 80, gl.M(12.0f), 0, gl.M(12.0f), gl.M(12.0f) + gl.n));
                a();
                break;
        }
    }

    @Override // yp2
    public final float b() {
        switch (this.h) {
            case 0:
                return vqe.a(this.n.i1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override // yp2
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.u1.setTranslationY(Math.max(gl.M(8.0f) + gl.m, b() + gl.M(4.0f)));
                break;
            default:
                super.c();
                break;
        }
    }
}
