// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class a7b extends oa {
    public final Context d;
    public final ave e;
    public final y6b f;
    public a89 h;
    public final /* synthetic */ e7b n;

    public a7b(e7b e7bVar, Context context, ave aveVar, y6b y6bVar, t88 t88Var) {
        this.n = e7bVar;
        this.d = context;
        this.e = aveVar;
        this.f = y6bVar;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return (i == 3 && this.n.d0.y1) || i == 7 || i == 9 || i == 10;
    }

    @Override // d89
    public final int b() {
        ArrayList arrayList = this.n.P;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // d89
    public final int d(int i) {
        ArrayList arrayList = this.n.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((u6b) arrayList.get(i)).a;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        int i2;
        int i3;
        e7b e7bVar = this.n;
        j7b j7bVar = e7bVar.d0;
        ArrayList arrayList = e7bVar.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        u6b u6bVar = (u6b) arrayList.get(i);
        int i4 = z89Var.f;
        View view = z89Var.a;
        boolean z = true;
        int i5 = i + 1;
        u6b u6bVar2 = i5 < arrayList.size() ? (u6b) arrayList.get(i5) : null;
        boolean z2 = u6bVar2 != null && ((i3 = u6bVar2.a) == i4 || (i3 == 9 && u6bVar2.q == 1));
        if (i4 == 3) {
            i7b i7bVar = (i7b) view;
            boolean z3 = u6bVar.n;
            i7bVar.d(z3, !z3);
            byte b = u6bVar.i;
            float f = 1.0f;
            if (b > 0) {
                i7bVar.e(b, u6bVar.j, u6bVar.g);
                i7bVar.b(false, 1.0f);
            } else {
                w8d w8dVar = u6bVar.g;
                if (w8dVar != null) {
                    i7bVar.setUser(w8dVar);
                    if (u6bVar.l && !u6bVar.k) {
                        f = 0.5f;
                    }
                    i7bVar.b(false, f);
                } else {
                    jlb jlbVar = u6bVar.h;
                    if (jlbVar != null) {
                        int i6 = j7b.W1;
                        i7bVar.a(j7bVar.F0(jlbVar), jlbVar);
                    }
                }
            }
            if (!u6bVar.k && !u6bVar.l) {
                z = false;
            }
            i7bVar.c(z, false);
            i7bVar.setDivider(z2);
            i7bVar.setRedCheckbox(u6bVar.m);
            i7bVar.w = j7bVar.y1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new l89(-1, pm.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (u6bVar.o > 0) {
                    a89 a89Var = this.h;
                    i2 = Math.max(((a89Var == null || a89Var.getMeasuredHeight() <= 0) ? pm.q.y : this.h.getMeasuredHeight() + e7bVar.a0) - u6bVar.o, pm.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = u6bVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (pm.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new l89(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new l89(-1, Math.min(pm.M(150.0f), this.f.O)));
                return;
            }
            if (i4 == 4) {
                t6b t6bVar = (t6b) view;
                CharSequence charSequence = u6bVar.e;
                CharSequence charSequence2 = u6bVar.f;
                t6bVar.a.setText(charSequence);
                t6bVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                t6b t6bVar2 = (t6b) view;
                t6bVar2.a.setText(u6bVar.e);
                t6bVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((r0b) view).b.getImageReceiver().u0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                mse mseVar = (mse) view;
                if (u6bVar.e == null) {
                    mseVar.setFixedSize(12);
                    mseVar.setText(null);
                    return;
                } else {
                    mseVar.setFixedSize(0);
                    mseVar.setText(u6bVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = u6bVar.c;
                if (b2 == 0) {
                    ((wre) view).l(u6bVar.e, j7bVar.v1, z2);
                    return;
                } else if (b2 == 1) {
                    ((wre) view).l(u6bVar.e, j7bVar.w1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((wre) view).l(u6bVar.e, j7bVar.u1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = u6bVar.d;
                if (bitmapDrawable != null) {
                    ((wre) view).v(u6bVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((wre) view).q(u6bVar.e, u6bVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((bh5) view).setText(u6bVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = j7b.W1;
                int f2 = (int) rd7.w1(j7bVar.a).r4.Z1.f();
                int[] a = lla.a(new int[]{0, 1, 10, 50, 100, jq7.d3, jq7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(j7bVar.A1, f2, 0);
                d7a d7aVar = new d7a((byte) 24);
                kla klaVar = new kla();
                klaVar.c = a;
                klaVar.d = (byte) 20;
                klaVar.e = d7aVar;
                ((lla) view).d(j, klaVar, new tg9(this, (byte) 21));
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View wreVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new d7b(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            ave aveVar = this.e;
            if (i == 3) {
                view = new i7b(context, aveVar);
            } else if (i == 4) {
                view = new t6b(aveVar, context, true);
            } else if (i == 11) {
                view = new t6b(aveVar, context, false);
            } else if (i == 8) {
                View bh5Var = new bh5(context, aveVar);
                fwe.h(eve.b5, aveVar, bh5Var);
                view = bh5Var;
            } else if (i == 5) {
                r0b r0bVar = new r0b(context, null, 1, aveVar);
                r0bVar.d.setText(md6.M0(2131747703, null));
                r0bVar.e.setText(md6.M0(2131745336, null));
                r0bVar.a.setTranslationY(pm.M(24.0f));
                view = r0bVar;
            } else if (i == 6) {
                View mseVar = new mse(context, aveVar);
                mseVar.setBackgroundColor(-15921907);
                view = mseVar;
            } else {
                if (i == 7) {
                    wreVar = new wre(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    wreVar = new wre(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new lla(context, aveVar) : new m62(context, (byte) 27);
                }
                view = wreVar;
            }
        }
        return new k79(view);
    }
}
