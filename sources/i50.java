// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i50 extends no9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ i50(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        switch (this.c) {
            case 0:
                if (pp9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = pp9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // to9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // to9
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

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = pp9Var.f;
                View view = pp9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((xod) view).setText(qo6.M0(2131753876, null));
                        break;
                    } else {
                        ((fqd) view).c(qo6.M0(2131753875, null), qo6.M0(((u50) dpf.a.a()) == u50.b ? 2131753873 : 2131753874, null), false, false);
                        break;
                    }
                } else {
                    ((or5) view).setText(qo6.M0(2131753877, null));
                    break;
                }
            default:
                int i3 = pp9Var.f;
                View view2 = pp9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((xod) view2).setText(i == 5 ? qo6.M0(2131745548, null) : qo6.M0(2131745551, null));
                            break;
                        } else {
                            fqd fqdVar = (fqd) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        fqdVar.c(qo6.M0(2131745558, null), z6a.h0(dpf.e.a()), false, false);
                                        break;
                                    } else {
                                        fqdVar.c(qo6.M0(2131745550, null), ayb.j(new StringBuilder(), ((t6a) dpf.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = qo6.M0(2131745557, null);
                                    s6a s6aVar = (s6a) dpf.c.a();
                                    fqdVar.c(M0, s6aVar == s6a.a ? qo6.M0(2131745556, null) : s6aVar == s6a.b ? qo6.M0(2131745554, null) : qo6.M0(2131745555, null), false, true);
                                    break;
                                }
                            } else {
                                fqdVar.c(qo6.M0(2131745547, null), ayb.j(new StringBuilder(), ((w6a) dpf.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((lod) view2).f(qo6.M0(2131745552, null), dpf.f.a(), false);
                        break;
                    }
                } else {
                    ((or5) view2).setText(i == 0 ? qo6.M0(2131745549, null) : qo6.M0(2131745553, null));
                    break;
                }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View xodVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View or5Var = i == 0 ? new or5(context) : i == 1 ? new fqd(context) : new xod(context);
                or5Var.setLayoutParams(new bp9(-1, -2));
                return new yn9(or5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    xodVar = new or5(context2);
                } else if (i == 1) {
                    xodVar = new lod(context2);
                } else if (i == 2) {
                    fqd fqdVar = new fqd(context2);
                    fqdVar.setCanDisable(true);
                    xodVar = fqdVar;
                } else {
                    xodVar = new xod(context2);
                }
                xodVar.setLayoutParams(new bp9(-1, -2));
                return new yn9(xodVar);
        }
    }
}
