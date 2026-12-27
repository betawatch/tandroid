// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i50 extends on9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ i50(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        switch (this.c) {
            case 0:
                if (qo9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = qo9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // un9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // un9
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

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = qo9Var.f;
                View view = qo9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((ond) view).setText(oo6.M0(2131753876, null));
                        break;
                    } else {
                        ((wod) view).c(oo6.M0(2131753875, null), oo6.M0(((u50) pnf.a.a()) == u50.b ? 2131753873 : 2131753874, null), false, false);
                        break;
                    }
                } else {
                    ((mr5) view).setText(oo6.M0(2131753877, null));
                    break;
                }
            default:
                int i3 = qo9Var.f;
                View view2 = qo9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((ond) view2).setText(i == 5 ? oo6.M0(2131745548, null) : oo6.M0(2131745551, null));
                            break;
                        } else {
                            wod wodVar = (wod) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        wodVar.c(oo6.M0(2131745558, null), z5a.h0(pnf.e.a()), false, false);
                                        break;
                                    } else {
                                        wodVar.c(oo6.M0(2131745550, null), uwb.j(new StringBuilder(), ((t5a) pnf.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = oo6.M0(2131745557, null);
                                    s5a s5aVar = (s5a) pnf.c.a();
                                    wodVar.c(M0, s5aVar == s5a.a ? oo6.M0(2131745556, null) : s5aVar == s5a.b ? oo6.M0(2131745554, null) : oo6.M0(2131745555, null), false, true);
                                    break;
                                }
                            } else {
                                wodVar.c(oo6.M0(2131745547, null), uwb.j(new StringBuilder(), ((w5a) pnf.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((cnd) view2).f(oo6.M0(2131745552, null), pnf.f.a(), false);
                        break;
                    }
                } else {
                    ((mr5) view2).setText(i == 0 ? oo6.M0(2131745549, null) : oo6.M0(2131745553, null));
                    break;
                }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View ondVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View mr5Var = i == 0 ? new mr5(context) : i == 1 ? new wod(context) : new ond(context);
                mr5Var.setLayoutParams(new co9(-1, -2));
                return new zm9(mr5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    ondVar = new mr5(context2);
                } else if (i == 1) {
                    ondVar = new cnd(context2);
                } else if (i == 2) {
                    wod wodVar = new wod(context2);
                    wodVar.setCanDisable(true);
                    ondVar = wodVar;
                } else {
                    ondVar = new ond(context2);
                }
                ondVar.setLayoutParams(new co9(-1, -2));
                return new zm9(ondVar);
        }
    }
}
