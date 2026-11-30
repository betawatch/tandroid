// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ldb extends la {
    public final Context d;
    public final trb e;
    public final jdb f;
    public ra9 h;
    public final /* synthetic */ pdb n;

    public ldb(pdb pdbVar, Context context, trb trbVar, jdb jdbVar, g98 g98Var) {
        this.n = pdbVar;
        this.d = context;
        this.e = trbVar;
        this.f = jdbVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return (i == 3 && this.n.a0.z1) || i == 7 || i == 9 || i == 10;
    }

    @Override // xa9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // xa9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((fdb) arrayList.get(i)).a;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2;
        int i3;
        pdb pdbVar = this.n;
        udb udbVar = pdbVar.a0;
        ArrayList arrayList = pdbVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        fdb fdbVar = (fdb) arrayList.get(i);
        int i4 = ub9Var.f;
        View view = ub9Var.a;
        boolean z = true;
        int i5 = i + 1;
        fdb fdbVar2 = i5 < arrayList.size() ? (fdb) arrayList.get(i5) : null;
        boolean z2 = fdbVar2 != null && ((i3 = fdbVar2.a) == i4 || (i3 == 9 && fdbVar2.q == 1));
        if (i4 == 3) {
            tdb tdbVar = (tdb) view;
            boolean z3 = fdbVar.n;
            tdbVar.d(z3, !z3);
            byte b = fdbVar.i;
            float f = 1.0f;
            if (b > 0) {
                tdbVar.e(b, fdbVar.j, fdbVar.g);
                tdbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = fdbVar.g;
                if (user != null) {
                    tdbVar.setUser(user);
                    if (fdbVar.l && !fdbVar.k) {
                        f = 0.5f;
                    }
                    tdbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = fdbVar.h;
                    if (chat != null) {
                        int i6 = udb.X1;
                        tdbVar.a(udbVar.K0(chat), chat);
                    }
                }
            }
            if (!fdbVar.k && !fdbVar.l) {
                z = false;
            }
            tdbVar.c(z, false);
            tdbVar.setDivider(z2);
            tdbVar.setRedCheckbox(fdbVar.m);
            tdbVar.w = udbVar.z1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new gb9(-1, hl.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (fdbVar.o > 0) {
                    ra9 ra9Var = this.h;
                    i2 = Math.max(((ra9Var == null || ra9Var.getMeasuredHeight() <= 0) ? hl.q.y : this.h.getMeasuredHeight() + pdbVar.U) - fdbVar.o, hl.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = fdbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (hl.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new gb9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new gb9(-1, Math.min(hl.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                edb edbVar = (edb) view;
                CharSequence charSequence = fdbVar.e;
                CharSequence charSequence2 = fdbVar.f;
                edbVar.a.setText(charSequence);
                edbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                edb edbVar2 = (edb) view;
                edbVar2.a.setText(fdbVar.e);
                edbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((u6b) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                fpb fpbVar = (fpb) view;
                if (fdbVar.e == null) {
                    fpbVar.setFixedSize(12);
                    fpbVar.setText(null);
                    return;
                } else {
                    fpbVar.setFixedSize(0);
                    fpbVar.setText(fdbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = fdbVar.c;
                if (b2 == 0) {
                    ((pob) view).l(fdbVar.e, udbVar.w1, z2);
                    return;
                } else if (b2 == 1) {
                    ((pob) view).l(fdbVar.e, udbVar.x1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((pob) view).l(fdbVar.e, udbVar.v1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = fdbVar.d;
                if (bitmapDrawable != null) {
                    ((pob) view).v(fdbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((pob) view).q(fdbVar.e, fdbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((oh5) view).setText(fdbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = udb.X1;
                int f2 = (int) ef7.s1(udbVar.a).l4.Q1.f();
                int[] a = wqa.a(new int[]{0, 1, 10, 50, 100, lq7.d3, lq7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(udbVar.B1, f2, 0);
                qja qjaVar = new qja((byte) 14);
                vqa vqaVar = new vqa();
                vqaVar.c = a;
                vqaVar.d = (byte) 20;
                vqaVar.e = qjaVar;
                ((wqa) view).d(j, vqaVar, new hl9(this, (byte) 17));
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View pobVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new odb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            trb trbVar = this.e;
            if (i == 3) {
                view = new tdb(context, trbVar);
            } else if (i == 4) {
                view = new edb(trbVar, context, true);
            } else if (i == 11) {
                view = new edb(trbVar, context, false);
            } else if (i == 8) {
                View oh5Var = new oh5(context, trbVar);
                vsb.h(xrb.h5, trbVar, oh5Var);
                view = oh5Var;
            } else if (i == 5) {
                u6b u6bVar = new u6b(context, null, 1, trbVar);
                u6bVar.d.setText(xd6.M0(2131747890, null));
                u6bVar.e.setText(xd6.M0(2131745527, null));
                u6bVar.a.setTranslationY(hl.M(24.0f));
                view = u6bVar;
            } else if (i == 6) {
                View fpbVar = new fpb(context, trbVar);
                fpbVar.setBackgroundColor(-15921907);
                view = fpbVar;
            } else {
                if (i == 7) {
                    pobVar = new pob(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    pobVar = new pob(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new wqa(context, trbVar) : new a72(context, (byte) 26);
                }
                view = pobVar;
            }
        }
        return new ba9(view);
    }
}
