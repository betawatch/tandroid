// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fsb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public int b = 0;
    public final /* synthetic */ ftb c;

    public /* synthetic */ fsb(ftb ftbVar, byte b) {
        this.a = b;
        this.c = ftbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ftb ftbVar = this.c;
        switch (b) {
            case 0:
                ftbVar.H0.setRotation(this.b);
                this.b -= 45;
                ftbVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(t43.g).start();
                vsb[] vsbVarArr = ftbVar.y0;
                vsb vsbVar = vsbVarArr[0];
                if (vsbVar != null) {
                    Drawable background = vsbVar.getBackground();
                    if (background instanceof pi7) {
                        ((pi7) background).v(false);
                    } else {
                        nqb nqbVar = ftbVar.w;
                        if (ftbVar.b == 2) {
                            ftbVar.j1 += 45;
                            while (true) {
                                int i = ftbVar.j1;
                                if (i >= 360) {
                                    ftbVar.j1 = i - 360;
                                } else {
                                    ftbVar.e1(ftbVar.b1, 0, true);
                                }
                            }
                        } else if (nqbVar != null) {
                            nqbVar.n += 45;
                            while (true) {
                                int i2 = nqbVar.n;
                                if (i2 >= 360) {
                                    nqbVar.n = i2 - 360;
                                } else {
                                    pqb.r1(false, false);
                                }
                            }
                        }
                    }
                }
                vsb vsbVar2 = vsbVarArr[1];
                if (vsbVar2 != null) {
                    Drawable background2 = vsbVar2.getBackground();
                    if (background2 instanceof pi7) {
                        ((pi7) background2).v(false);
                        break;
                    }
                }
                break;
            default:
                cqb cqbVar = ftbVar.T;
                ftbVar.I0.setRotation(this.b);
                this.b -= 45;
                ftbVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(t43.g).start();
                nqb nqbVar2 = ftbVar.w;
                if (!nqbVar2.i) {
                    int i3 = nqbVar2.h;
                    int i4 = nqbVar2.e;
                    if (i3 != 0) {
                        if (i4 == 0) {
                            i4 = nqbVar2.c;
                        }
                        nqbVar2.e = nqbVar2.f;
                        nqbVar2.f = nqbVar2.g;
                        nqbVar2.g = i3;
                        nqbVar2.h = i4;
                        i3 = i4;
                    } else {
                        if (i4 == 0) {
                            i4 = nqbVar2.c;
                        }
                        nqbVar2.e = nqbVar2.f;
                        nqbVar2.f = nqbVar2.g;
                        nqbVar2.g = i4;
                    }
                    ftbVar.X.e(i3, 3);
                    ftbVar.X.e(nqbVar2.g, 2);
                    ftbVar.X.e(nqbVar2.f, 1);
                    p pVar = ftbVar.X;
                    int i5 = nqbVar2.e;
                    if (i5 == 0) {
                        i5 = nqbVar2.c;
                    }
                    pVar.e(i5, 0);
                    ftbVar.M0[1].b(0, nqbVar2.e);
                    ftbVar.M0[1].b(1, nqbVar2.f);
                    ftbVar.M0[1].b(2, nqbVar2.g);
                    ftbVar.M0[1].b(3, nqbVar2.h);
                    pqb.r1(true, true);
                    ftbVar.w0.k1();
                    break;
                } else if (cqbVar.j() != null) {
                    cqbVar.j().v(false);
                    break;
                }
                break;
        }
    }
}
