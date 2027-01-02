// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n40 extends z79 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ n40(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        switch (this.c) {
            case 0:
                if (z89Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = z89Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // d89
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // d89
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

    @Override // d89
    public final void t(z89 z89Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = z89Var.f;
                View view = z89Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((mse) view).setText(md6.M0(2131753876, null));
                        break;
                    } else {
                        ((tte) view).c(md6.M0(2131753875, null), md6.M0(((z40) oqg.a.a()) == z40.b ? 2131753873 : 2131753874, null), false, false);
                        break;
                    }
                } else {
                    ((bh5) view).setText(md6.M0(2131753877, null));
                    break;
                }
            default:
                int i3 = z89Var.f;
                View view2 = z89Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((mse) view2).setText(i == 5 ? md6.M0(2131745515, null) : md6.M0(2131745518, null));
                            break;
                        } else {
                            tte tteVar = (tte) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        tteVar.c(md6.M0(2131745525, null), cp9.e0(oqg.e.a()), false, false);
                                        break;
                                    } else {
                                        tteVar.c(md6.M0(2131745517, null), dja.k(new StringBuilder(), ((xo9) oqg.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = md6.M0(2131745524, null);
                                    wo9 wo9Var = (wo9) oqg.c.a();
                                    tteVar.c(M0, wo9Var == wo9.a ? md6.M0(2131745523, null) : wo9Var == wo9.b ? md6.M0(2131745521, null) : md6.M0(2131745522, null), false, true);
                                    break;
                                }
                            } else {
                                tteVar.c(md6.M0(2131745514, null), dja.k(new StringBuilder(), ((zo9) oqg.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((ase) view2).f(md6.M0(2131745519, null), oqg.f.a(), false);
                        break;
                    }
                } else {
                    ((bh5) view2).setText(i == 0 ? md6.M0(2131745516, null) : md6.M0(2131745520, null));
                    break;
                }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View mseVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View bh5Var = i == 0 ? new bh5(context) : i == 1 ? new tte(context) : new mse(context);
                bh5Var.setLayoutParams(new l89(-1, -2));
                return new k79(bh5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    mseVar = new bh5(context2);
                } else if (i == 1) {
                    mseVar = new ase(context2);
                } else if (i == 2) {
                    tte tteVar = new tte(context2);
                    tteVar.setCanDisable(true);
                    mseVar = tteVar;
                } else {
                    mseVar = new mse(context2);
                }
                mseVar.setLayoutParams(new l89(-1, -2));
                return new k79(mseVar);
        }
    }
}
