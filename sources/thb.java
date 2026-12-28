// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class thb extends ma {
    public final Context d;
    public final wie e;
    public final rhb f;
    public kf9 h;
    public final /* synthetic */ xhb n;

    public thb(xhb xhbVar, Context context, wie wieVar, rhb rhbVar, pe8 pe8Var) {
        this.n = xhbVar;
        this.d = context;
        this.e = wieVar;
        this.f = rhbVar;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return (i == 3 && this.n.d0.y1) || i == 7 || i == 9 || i == 10;
    }

    @Override // of9
    public final int b() {
        ArrayList arrayList = this.n.P;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // of9
    public final int d(int i) {
        ArrayList arrayList = this.n.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((nhb) arrayList.get(i)).a;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2;
        int i3;
        xhb xhbVar = this.n;
        cib cibVar = xhbVar.d0;
        ArrayList arrayList = xhbVar.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        nhb nhbVar = (nhb) arrayList.get(i);
        int i4 = kg9Var.f;
        View view = kg9Var.a;
        boolean z = true;
        int i5 = i + 1;
        nhb nhbVar2 = i5 < arrayList.size() ? (nhb) arrayList.get(i5) : null;
        boolean z2 = nhbVar2 != null && ((i3 = nhbVar2.a) == i4 || (i3 == 9 && nhbVar2.q == 1));
        if (i4 == 3) {
            bib bibVar = (bib) view;
            boolean z3 = nhbVar.n;
            bibVar.d(z3, !z3);
            byte b = nhbVar.i;
            float f = 1.0f;
            if (b > 0) {
                bibVar.e(b, nhbVar.j, nhbVar.g);
                bibVar.b(false, 1.0f);
            } else {
                qzc qzcVar = nhbVar.g;
                if (qzcVar != null) {
                    bibVar.setUser(qzcVar);
                    if (nhbVar.l && !nhbVar.k) {
                        f = 0.5f;
                    }
                    bibVar.b(false, f);
                } else {
                    tub tubVar = nhbVar.h;
                    if (tubVar != null) {
                        int i6 = cib.W1;
                        bibVar.a(cibVar.F0(tubVar), tubVar);
                    }
                }
            }
            if (!nhbVar.k && !nhbVar.l) {
                z = false;
            }
            bibVar.c(z, false);
            bibVar.setDivider(z2);
            bibVar.setRedCheckbox(nhbVar.m);
            bibVar.w = cibVar.y1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new wf9(-1, nm.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (nhbVar.o > 0) {
                    kf9 kf9Var = this.h;
                    i2 = Math.max(((kf9Var == null || kf9Var.getMeasuredHeight() <= 0) ? nm.q.y : this.h.getMeasuredHeight() + xhbVar.a0) - nhbVar.o, nm.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = nhbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (nm.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new wf9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new wf9(-1, Math.min(nm.M(150.0f), this.f.O)));
                return;
            }
            if (i4 == 4) {
                mhb mhbVar = (mhb) view;
                CharSequence charSequence = nhbVar.e;
                CharSequence charSequence2 = nhbVar.f;
                mhbVar.a.setText(charSequence);
                mhbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                mhb mhbVar2 = (mhb) view;
                mhbVar2.a.setText(nhbVar.e);
                mhbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((zab) view).b.getImageReceiver().u0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                jge jgeVar = (jge) view;
                if (nhbVar.e == null) {
                    jgeVar.setFixedSize(12);
                    jgeVar.setText(null);
                    return;
                } else {
                    jgeVar.setFixedSize(0);
                    jgeVar.setText(nhbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = nhbVar.c;
                if (b2 == 0) {
                    ((tfe) view).l(nhbVar.e, cibVar.v1, z2);
                    return;
                } else if (b2 == 1) {
                    ((tfe) view).l(nhbVar.e, cibVar.w1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((tfe) view).l(nhbVar.e, cibVar.u1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = nhbVar.d;
                if (bitmapDrawable != null) {
                    ((tfe) view).v(nhbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((tfe) view).q(nhbVar.e, nhbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((zl5) view).setText(nhbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = cib.W1;
                int f2 = (int) gj7.w1(cibVar.a).r4.X1.f();
                int[] a = eva.a(new int[]{0, 1, 10, 50, 100, yv7.d3, yv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(cibVar.A1, f2, 0);
                t6a t6aVar = new t6a((byte) 25);
                dva dvaVar = new dva();
                dvaVar.c = a;
                dvaVar.d = (byte) 20;
                dvaVar.e = t6aVar;
                ((eva) view).d(j, dvaVar, new mo9(this, (byte) 21));
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View tfeVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new whb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            wie wieVar = this.e;
            if (i == 3) {
                view = new bib(context, wieVar);
            } else if (i == 4) {
                view = new mhb(wieVar, context, true);
            } else if (i == 11) {
                view = new mhb(wieVar, context, false);
            } else if (i == 8) {
                View zl5Var = new zl5(context, wieVar);
                cke.h(aje.b5, wieVar, zl5Var);
                view = zl5Var;
            } else if (i == 5) {
                zab zabVar = new zab(context, null, 1, wieVar);
                zabVar.d.setText(ki6.M0(2131747736, null));
                zabVar.e.setText(ki6.M0(2131745369, null));
                zabVar.a.setTranslationY(nm.M(24.0f));
                view = zabVar;
            } else if (i == 6) {
                View jgeVar = new jge(context, wieVar);
                jgeVar.setBackgroundColor(-15921907);
                view = jgeVar;
            } else {
                if (i == 7) {
                    tfeVar = new tfe(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    tfeVar = new tfe(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new eva(context, wieVar) : new g82(context, (byte) 27);
                }
                view = tfeVar;
            }
        }
        return new ue9(view);
    }
}
