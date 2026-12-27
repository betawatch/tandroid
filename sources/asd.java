// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class asd implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public int b = 0;
    public final /* synthetic */ atd c;

    public /* synthetic */ asd(atd atdVar, byte b) {
        this.a = b;
        this.c = atdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        atd atdVar = this.c;
        switch (b) {
            case 0:
                atdVar.K0.setRotation(this.b);
                this.b -= 45;
                atdVar.K0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(c93.g).start();
                qsd[] qsdVarArr = atdVar.B0;
                qsd qsdVar = qsdVarArr[0];
                if (qsdVar != null) {
                    Drawable background = qsdVar.getBackground();
                    if (background instanceof lu7) {
                        ((lu7) background).y(false);
                    } else {
                        dqd dqdVar = atdVar.w;
                        if (atdVar.b == 2) {
                            atdVar.m1 += 45;
                            while (true) {
                                int i = atdVar.m1;
                                if (i >= 360) {
                                    atdVar.m1 = i - 360;
                                } else {
                                    atdVar.n1(atdVar.e1, 0, true);
                                }
                            }
                        } else if (dqdVar != null) {
                            dqdVar.n += 45;
                            while (true) {
                                int i2 = dqdVar.n;
                                if (i2 >= 360) {
                                    dqdVar.n = i2 - 360;
                                } else {
                                    fqd.s1(false, false);
                                }
                            }
                        }
                    }
                }
                qsd qsdVar2 = qsdVarArr[1];
                if (qsdVar2 != null) {
                    Drawable background2 = qsdVar2.getBackground();
                    if (background2 instanceof lu7) {
                        ((lu7) background2).y(false);
                        break;
                    }
                }
                break;
            default:
                tpd tpdVar = atdVar.W;
                atdVar.L0.setRotation(this.b);
                this.b -= 45;
                atdVar.L0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(c93.g).start();
                dqd dqdVar2 = atdVar.w;
                if (!dqdVar2.i) {
                    int i3 = dqdVar2.h;
                    int i4 = dqdVar2.e;
                    if (i3 != 0) {
                        if (i4 == 0) {
                            i4 = dqdVar2.c;
                        }
                        dqdVar2.e = dqdVar2.f;
                        dqdVar2.f = dqdVar2.g;
                        dqdVar2.g = i3;
                        dqdVar2.h = i4;
                        i3 = i4;
                    } else {
                        if (i4 == 0) {
                            i4 = dqdVar2.c;
                        }
                        dqdVar2.e = dqdVar2.f;
                        dqdVar2.f = dqdVar2.g;
                        dqdVar2.g = i4;
                    }
                    atdVar.a0.e(i3, 3);
                    atdVar.a0.e(dqdVar2.g, 2);
                    atdVar.a0.e(dqdVar2.f, 1);
                    q qVar = atdVar.a0;
                    int i5 = dqdVar2.e;
                    if (i5 == 0) {
                        i5 = dqdVar2.c;
                    }
                    qVar.e(i5, 0);
                    atdVar.P0[1].b(0, dqdVar2.e);
                    atdVar.P0[1].b(1, dqdVar2.f);
                    atdVar.P0[1].b(2, dqdVar2.g);
                    atdVar.P0[1].b(3, dqdVar2.h);
                    fqd.s1(true, true);
                    atdVar.z0.n1();
                    break;
                } else if (tpdVar.j() != null) {
                    tpdVar.j().y(false);
                    break;
                }
                break;
        }
    }
}
