// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t40 extends bh9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ t40(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                if (ci9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = ci9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // gh9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // gh9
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

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = ci9Var.f;
                View view = ci9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((fje) view).setText(fj6.M0(2131753876, null));
                        break;
                    } else {
                        ((nke) view).c(fj6.M0(2131753875, null), fj6.M0(((f50) djg.a.a()) == f50.b ? 2131753873 : 2131753874, null), false, false);
                        break;
                    }
                } else {
                    ((bm5) view).setText(fj6.M0(2131753877, null));
                    break;
                }
            default:
                int i3 = ci9Var.f;
                View view2 = ci9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((fje) view2).setText(i == 5 ? fj6.M0(2131745515, null) : fj6.M0(2131745518, null));
                            break;
                        } else {
                            nke nkeVar = (nke) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        nkeVar.c(fj6.M0(2131745525, null), jz9.h0(djg.e.a()), false, false);
                                        break;
                                    } else {
                                        nkeVar.c(fj6.M0(2131745517, null), mob.k(new StringBuilder(), ((ez9) djg.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = fj6.M0(2131745524, null);
                                    dz9 dz9Var = (dz9) djg.c.a();
                                    nkeVar.c(M0, dz9Var == dz9.a ? fj6.M0(2131745523, null) : dz9Var == dz9.b ? fj6.M0(2131745521, null) : fj6.M0(2131745522, null), false, true);
                                    break;
                                }
                            } else {
                                nkeVar.c(fj6.M0(2131745514, null), mob.k(new StringBuilder(), ((gz9) djg.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((tie) view2).f(fj6.M0(2131745519, null), djg.f.a(), false);
                        break;
                    }
                } else {
                    ((bm5) view2).setText(i == 0 ? fj6.M0(2131745516, null) : fj6.M0(2131745520, null));
                    break;
                }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View fjeVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View bm5Var = i == 0 ? new bm5(context) : i == 1 ? new nke(context) : new fje(context);
                bm5Var.setLayoutParams(new oh9(-1, -2));
                return new mg9(bm5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    fjeVar = new bm5(context2);
                } else if (i == 1) {
                    fjeVar = new tie(context2);
                } else if (i == 2) {
                    nke nkeVar = new nke(context2);
                    nkeVar.setCanDisable(true);
                    fjeVar = nkeVar;
                } else {
                    fjeVar = new fje(context2);
                }
                fjeVar.setLayoutParams(new oh9(-1, -2));
                return new mg9(fjeVar);
        }
    }
}
