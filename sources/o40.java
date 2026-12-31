// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o40 extends qb9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ o40(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                if (rc9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = rc9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // vb9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // vb9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                return i != 1 ? 2 : 1;
            default:
                if (i == 0 || i == 6) {
                    return 0;
                }
                if (i == 7) {
                    return 1;
                }
                return (i == 5 || i == 8) ? 3 : 2;
        }
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = rc9Var.f;
                View view = rc9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((hse) view).setText(rf6.M0(2131753876, null));
                        break;
                    } else {
                        ((pte) view).c(rf6.M0(2131753875, null), rf6.M0(((a50) vqg.a.a()) == a50.b ? 2131753873 : 2131753874, null), false, false);
                        break;
                    }
                } else {
                    ((xi5) view).setText(rf6.M0(2131753877, null));
                    break;
                }
            default:
                int i3 = rc9Var.f;
                View view2 = rc9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((hse) view2).setText(i == 5 ? rf6.M0(2131745515, null) : rf6.M0(2131745518, null));
                            break;
                        } else {
                            pte pteVar = (pte) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        pteVar.c(rf6.M0(2131745525, null), lt9.e0(vqg.e.a()), false, false);
                                        break;
                                    } else {
                                        pteVar.c(rf6.M0(2131745517, null), loa.l(new StringBuilder(), ((gt9) vqg.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = rf6.M0(2131745524, null);
                                    ft9 ft9Var = (ft9) vqg.c.a();
                                    pteVar.c(M0, ft9Var == ft9.a ? rf6.M0(2131745523, null) : ft9Var == ft9.b ? rf6.M0(2131745521, null) : rf6.M0(2131745522, null), false, true);
                                    break;
                                }
                            } else {
                                pteVar.c(rf6.M0(2131745514, null), loa.l(new StringBuilder(), ((it9) vqg.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((vre) view2).f(rf6.M0(2131745519, null), vqg.f.a(), false);
                        break;
                    }
                } else {
                    ((xi5) view2).setText(i == 0 ? rf6.M0(2131745516, null) : rf6.M0(2131745520, null));
                    break;
                }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View hseVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View xi5Var = i == 0 ? new xi5(context) : i == 1 ? new pte(context) : new hse(context);
                xi5Var.setLayoutParams(new dc9(-1, -2));
                return new bb9(xi5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    hseVar = new xi5(context2);
                } else if (i == 1) {
                    hseVar = new vre(context2);
                } else if (i == 2) {
                    pte pteVar = new pte(context2);
                    pteVar.setCanDisable(true);
                    hseVar = pteVar;
                } else {
                    hseVar = new hse(context2);
                }
                hseVar.setLayoutParams(new dc9(-1, -2));
                return new bb9(hseVar);
        }
    }
}
