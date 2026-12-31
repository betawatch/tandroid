// default package

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pi4 extends zx5 {
    public final /* synthetic */ byte e;
    public Object f;
    public final /* synthetic */ Object g;

    public pi4(qi4 qi4Var) {
        this.e = (byte) 0;
        this.g = qi4Var;
        this.f = new xx3((Object) this, (byte) 27);
    }

    public static etc v(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof x15) {
            return ((x15) view).getSavedGift();
        }
        return null;
    }

    @Override // zx5
    public final void a(RecyclerView recyclerView, rc9 rc9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, rc9Var);
                View view = rc9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(R.id.dragging, null);
                break;
            case 1:
                super.a(recyclerView, rc9Var);
                View view2 = rc9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                if (view2 instanceof nj4) {
                    ((nj4) view2).setDragging(false);
                    break;
                }
                break;
            case 2:
                super.a(recyclerView, rc9Var);
                rc9Var.a.setPressed(false);
                break;
            default:
                super.a(recyclerView, rc9Var);
                rc9Var.a.setPressed(false);
                break;
        }
    }

    @Override // zx5
    public final int f(RecyclerView recyclerView, rc9 rc9Var) {
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                qi4 qi4Var = (qi4) obj;
                if (gg7.w1(zhf.w0).R3() && (!qi4Var.n || (rc9Var.b() == 0 && ((mi4) qi4Var.h.get(0)).e && !zhf.h(zhf.w0).p()))) {
                    break;
                } else {
                    break;
                }
                break;
            case 1:
                if (rc9Var.f == 2) {
                    break;
                } else {
                    break;
                }
            case 2:
                if (!u(v(rc9Var))) {
                    break;
                } else {
                    break;
                }
            default:
                vb9 adapter = recyclerView.getAdapter();
                rla rlaVar = adapter instanceof rla ? (rla) adapter : null;
                if (!l() || rlaVar == null || !rlaVar.M(rc9Var.b())) {
                    break;
                } else {
                    wka wkaVar = ((tla) obj).b0[0];
                    yja yjaVar = wkaVar != null ? wkaVar.h : null;
                    this.f = yjaVar;
                    if (yjaVar != null) {
                        yjaVar.setItemAnimator(wkaVar.d);
                    }
                    break;
                }
        }
        return zx5.m(0, 0);
    }

    @Override // zx5
    public final boolean k() {
        switch (this.e) {
            case 2:
                return ((cz8) this.g).h;
            default:
                return super.k();
        }
    }

    @Override // zx5
    public final boolean l() {
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                return ((qi4) obj).n;
            case 1:
                return true;
            case 2:
                return ((cz8) obj).h;
            default:
                tla tlaVar = (tla) obj;
                if (tlaVar.r1) {
                    return true;
                }
                uja ujaVar = tlaVar.P;
                return ujaVar != null && ujaVar.f;
        }
    }

    @Override // zx5
    public final boolean o(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2) {
        mf7 mf7Var;
        mf7 mf7Var2;
        iz8 iz8Var;
        l8b l8bVar;
        ArrayList arrayList;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (gg7.w1(zhf.w0).R3() && ((rc9Var.b() == 0 || rc9Var2.b() == 0) && !zhf.h(zhf.w0).p())) {
                    break;
                } else {
                    st stVar = ((qi4) obj).M;
                    int b2 = rc9Var.b();
                    int b3 = rc9Var2.b();
                    qi4 qi4Var = (qi4) stVar.e;
                    ArrayList arrayList2 = qi4Var.h;
                    SparseIntArray sparseIntArray = qi4Var.p0;
                    int size = arrayList2.size();
                    if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                        ArrayList V0 = gg7.w1(zhf.w0).V0();
                        mf7 mf7Var3 = (mf7) V0.get(b2);
                        mf7 mf7Var4 = (mf7) V0.get(b3);
                        int i = mf7Var3.f;
                        mf7Var3.f = mf7Var4.f;
                        mf7Var4.f = i;
                        V0.set(b2, mf7Var4);
                        V0.set(b3, mf7Var3);
                        mi4 mi4Var = (mi4) arrayList2.get(b2);
                        mi4 mi4Var2 = (mi4) arrayList2.get(b3);
                        int i2 = mi4Var.a;
                        mi4Var.a = mi4Var2.a;
                        mi4Var2.a = i2;
                        int i3 = sparseIntArray.get(b2);
                        sparseIntArray.put(b2, sparseIntArray.get(b3));
                        sparseIntArray.put(b3, i3);
                        qi4Var.N.p0(mi4Var2.a, mi4Var.a);
                        int i4 = qi4Var.O;
                        if (i4 == b2) {
                            qi4Var.O = b3;
                            qi4Var.P = mi4Var.a;
                        } else if (i4 == b3) {
                            qi4Var.O = b2;
                            qi4Var.P = mi4Var2.a;
                        }
                        int i5 = qi4Var.v0;
                        if (i5 == b2) {
                            qi4Var.v0 = b3;
                            qi4Var.w0 = mi4Var.a;
                        } else if (i5 == b3) {
                            qi4Var.v0 = b2;
                            qi4Var.w0 = mi4Var2.a;
                        }
                        arrayList2.set(b2, mi4Var2);
                        arrayList2.set(b3, mi4Var);
                        qi4Var.o();
                        qi4Var.H = true;
                        qi4Var.J.setItemAnimator(qi4Var.x0);
                        stVar.j(b2, b3);
                        break;
                    }
                }
                break;
            case 1:
                if (rc9Var.f != rc9Var2.f) {
                    break;
                } else {
                    rj4 rj4Var = ((FiltersSetupActivity) obj).b;
                    int b4 = rc9Var.b();
                    int b5 = rc9Var2.b();
                    FiltersSetupActivity filtersSetupActivity = rj4Var.e;
                    int i6 = filtersSetupActivity.r;
                    ArrayList arrayList3 = filtersSetupActivity.n;
                    if (b4 >= i6 && b5 >= i6) {
                        pj4 pj4Var = (pj4) arrayList3.get(b4);
                        pj4 pj4Var2 = (pj4) arrayList3.get(b5);
                        if (pj4Var != null && pj4Var2 != null && (mf7Var = pj4Var.d) != null && (mf7Var2 = pj4Var2.d) != null) {
                            int i7 = mf7Var.f;
                            mf7Var.f = mf7Var2.f;
                            mf7Var2.f = i7;
                            ArrayList arrayList4 = filtersSetupActivity.getMessagesController().L0;
                            try {
                                arrayList4.set(b4 - filtersSetupActivity.r, pj4Var2.d);
                                arrayList4.set(b5 - filtersSetupActivity.r, pj4Var.d);
                            } catch (Exception unused) {
                            }
                            filtersSetupActivity.e = true;
                            filtersSetupActivity.n0(true);
                            break;
                        }
                    }
                }
                break;
            case 2:
                sja sjaVar = (sja) this.f;
                cz8 cz8Var = (cz8) obj;
                za zaVar = cz8Var.f;
                if (cz8Var.e != null && cz8Var.h && u(v(rc9Var)) && u(v(rc9Var2))) {
                    int b6 = rc9Var.b();
                    int b7 = rc9Var2.b();
                    int indexOf = cz8Var.e.l.indexOf(v(rc9Var));
                    int indexOf2 = cz8Var.e.l.indexOf(v(rc9Var2));
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        boolean z = cz8Var.d;
                        c0b c0bVar = cz8Var.e;
                        if (z) {
                            c0bVar.o(indexOf, indexOf2);
                            sjaVar.e.o(cz8Var.e.d);
                        } else {
                            if (c0bVar.q == null) {
                                c0bVar.q = c0bVar.i();
                            }
                            c0bVar.o(indexOf, indexOf2);
                        }
                        zaVar.j3.j(b6, b7);
                        zaVar.j3.T();
                        if (cz8Var.d) {
                            HashMap hashMap = fz8.d0;
                            sjaVar.f(true);
                        }
                        e eVar = sjaVar.a;
                        if ((eVar instanceof ProfileActivity) && (iz8Var = ((ProfileActivity) eVar).z0) != null) {
                            iz8Var.c();
                            break;
                        }
                    }
                }
                break;
            default:
                vb9 adapter = recyclerView.getAdapter();
                rla rlaVar = adapter instanceof rla ? (rla) adapter : null;
                if (rlaVar == null || !rlaVar.M(rc9Var.b()) || !rlaVar.M(rc9Var2.b())) {
                    break;
                } else {
                    int b8 = rc9Var.b();
                    int b9 = rc9Var2.b();
                    ArrayList arrayList5 = rlaVar.H;
                    if (!rlaVar.h && (l8bVar = rlaVar.s) != null && b8 >= 0 && b8 < l8bVar.i.size() && b9 >= 0 && b9 < rlaVar.s.i.size()) {
                        if ((rlaVar.s instanceof f8b) || rlaVar.n > 0) {
                            arrayList = new ArrayList();
                            for (int i8 = 0; i8 < rlaVar.s.i.size(); i8++) {
                                arrayList.add(Integer.valueOf(((z77) rlaVar.s.i.get(i8)).j1()));
                            }
                        } else {
                            arrayList = new ArrayList(rlaVar.s.g);
                        }
                        if (!rlaVar.I) {
                            arrayList5.clear();
                            arrayList5.addAll(arrayList);
                            rlaVar.I = true;
                        }
                        z77 z77Var = (z77) rlaVar.s.i.get(b8);
                        arrayList.remove(Integer.valueOf(z77Var.j1()));
                        arrayList.add(Utilities.j(b9, arrayList.size(), 0), Integer.valueOf(z77Var.j1()));
                        rlaVar.s.C(arrayList, false);
                        rlaVar.j(b8, b9);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // zx5
    public final void p(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                break;
            default:
                super.p(recyclerView, rc9Var, rc9Var2, i, i2, i3);
                break;
        }
    }

    @Override // zx5
    public final void q(rc9 rc9Var, int i) {
        l8b l8bVar;
        ArrayList arrayList;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                xx3 xx3Var = (xx3) this.f;
                qi4 qi4Var = (qi4) obj;
                if (i != 0) {
                    qi4Var.J.P0(false);
                    rc9Var.a.setPressed(true);
                    bwe.h(qi4Var.g0, qi4Var.a, rc9Var.a);
                } else {
                    pm.r(xx3Var);
                    pm.i3(xx3Var, 320L);
                }
                if (rc9Var != null) {
                    rc9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 1:
                lj4 lj4Var = (lj4) this.f;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.P0(false);
                    rc9Var.a.setPressed(true);
                } else {
                    pm.r(lj4Var);
                    pm.i3(lj4Var, 320L);
                }
                if (rc9Var != null) {
                    View view = rc9Var.a;
                    view.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    if (view instanceof nj4) {
                        ((nj4) view).setDragging(i == 2);
                        break;
                    }
                }
                break;
            case 2:
                if (i != 0) {
                    za zaVar = ((cz8) obj).f;
                    if (zaVar != null) {
                        zaVar.P0(false);
                    }
                    if (rc9Var != null) {
                        rc9Var.a.setPressed(true);
                        break;
                    }
                }
                break;
            default:
                yja yjaVar = (yja) this.f;
                if (yjaVar != null && rc9Var != null) {
                    yjaVar.j1(false);
                }
                yja yjaVar2 = (yja) this.f;
                if (i == 0) {
                    if (yjaVar2 != null && (yjaVar2.getAdapter() instanceof rla)) {
                        rla rlaVar = (rla) ((yja) this.f).getAdapter();
                        ArrayList arrayList2 = rlaVar.H;
                        if (!rlaVar.h && (l8bVar = rlaVar.s) != null && rlaVar.I) {
                            if (rlaVar.y) {
                                rlaVar.I = false;
                            } else {
                                if ((l8bVar instanceof f8b) || rlaVar.n > 0) {
                                    arrayList = new ArrayList();
                                    for (int i2 = 0; i2 < rlaVar.s.i.size(); i2++) {
                                        arrayList.add(Integer.valueOf(((z77) rlaVar.s.i.get(i2)).j1()));
                                    }
                                } else {
                                    arrayList = l8bVar.g;
                                }
                                boolean z = arrayList2.size() != arrayList.size();
                                if (!z) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 < arrayList2.size()) {
                                            if (arrayList2.get(i3) != arrayList.get(i3)) {
                                                z = true;
                                            } else {
                                                i3++;
                                            }
                                        }
                                    }
                                }
                                if (z) {
                                    rlaVar.s.C(arrayList, true);
                                }
                                rlaVar.I = false;
                            }
                        }
                    }
                    yja yjaVar3 = (yja) this.f;
                    if (yjaVar3 != null) {
                        yjaVar3.setItemAnimator(null);
                        break;
                    }
                } else {
                    if (yjaVar2 != null) {
                        yjaVar2.P0(false);
                    }
                    if (rc9Var != null) {
                        rc9Var.a.setPressed(true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // zx5
    public final void r(rc9 rc9Var) {
        byte b = this.e;
    }

    public final boolean u(etc etcVar) {
        cz8 cz8Var = (cz8) this.g;
        if (!cz8Var.h) {
            return false;
        }
        if (cz8Var.e == ((sja) this.f).d) {
            return etcVar != null && etcVar.pinned_to_top;
        }
        return true;
    }

    public pi4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new lj4(this, (byte) 2);
    }

    public pi4(tla tlaVar) {
        this.e = (byte) 3;
        this.g = tlaVar;
    }

    public pi4(cz8 cz8Var, sja sjaVar) {
        this.e = (byte) 2;
        this.g = cz8Var;
        this.f = sjaVar;
    }

    private final void A(rc9 rc9Var) {
    }

    private final void x(rc9 rc9Var) {
    }

    private final void y(rc9 rc9Var) {
    }

    private final void z(rc9 rc9Var) {
    }

    private final void w(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2, int i, int i2, int i3) {
    }
}
