// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k50 extends tn9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ k50(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                if (vo9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = vo9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // zn9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // zn9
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

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = vo9Var.f;
                View view = vo9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((m4c) view).setText(uo6.M0(2131753876, null));
                        break;
                    } else {
                        ((u5c) view).c(uo6.M0(2131753875, null), uo6.M0(((w50) n4e.a.a()) == w50.b ? 2131753873 : 2131753874, null), false, false);
                        break;
                    }
                } else {
                    ((tr5) view).setText(uo6.M0(2131753877, null));
                    break;
                }
            default:
                int i3 = vo9Var.f;
                View view2 = vo9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((m4c) view2).setText(i == 5 ? uo6.M0(2131745548, null) : uo6.M0(2131745551, null));
                            break;
                        } else {
                            u5c u5cVar = (u5c) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        u5cVar.c(uo6.M0(2131745558, null), g6a.g0(n4e.e.a()), false, false);
                                        break;
                                    } else {
                                        u5cVar.c(uo6.M0(2131745550, null), bxb.j(new StringBuilder(), ((a6a) n4e.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = uo6.M0(2131745557, null);
                                    z5a z5aVar = (z5a) n4e.c.a();
                                    u5cVar.c(M0, z5aVar == z5a.a ? uo6.M0(2131745556, null) : z5aVar == z5a.b ? uo6.M0(2131745554, null) : uo6.M0(2131745555, null), false, true);
                                    break;
                                }
                            } else {
                                u5cVar.c(uo6.M0(2131745547, null), bxb.j(new StringBuilder(), ((d6a) n4e.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((a4c) view2).f(uo6.M0(2131745552, null), n4e.f.a(), false);
                        break;
                    }
                } else {
                    ((tr5) view2).setText(i == 0 ? uo6.M0(2131745549, null) : uo6.M0(2131745553, null));
                    break;
                }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View m4cVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View tr5Var = i == 0 ? new tr5(context) : i == 1 ? new u5c(context) : new m4c(context);
                tr5Var.setLayoutParams(new ho9(-1, -2));
                return new en9(tr5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    m4cVar = new tr5(context2);
                } else if (i == 1) {
                    m4cVar = new a4c(context2);
                } else if (i == 2) {
                    u5c u5cVar = new u5c(context2);
                    u5cVar.setCanDisable(true);
                    m4cVar = u5cVar;
                } else {
                    m4cVar = new m4c(context2);
                }
                m4cVar.setLayoutParams(new ho9(-1, -2));
                return new en9(m4cVar);
        }
    }
}
