// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j40 extends an9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ j40(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        switch (this.c) {
            case 0:
                if (co9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = co9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // gn9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // gn9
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

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = co9Var.f;
                View view = co9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((r3c) view).setText(on6.M0(2131753908, null));
                        break;
                    } else {
                        ((z4c) view).c(on6.M0(2131753907, null), on6.M0(((w40) d3e.a.a()) == w40.b ? 2131753905 : 2131753906, null), false, false);
                        break;
                    }
                } else {
                    ((qq5) view).setText(on6.M0(2131753909, null));
                    break;
                }
            default:
                int i3 = co9Var.f;
                View view2 = co9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((r3c) view2).setText(i == 5 ? on6.M0(2131745590, null) : on6.M0(2131745593, null));
                            break;
                        } else {
                            z4c z4cVar = (z4c) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        z4cVar.c(on6.M0(2131745600, null), s5a.g0(d3e.e.a()), false, false);
                                        break;
                                    } else {
                                        z4cVar.c(on6.M0(2131745592, null), cyb.h(new StringBuilder(), ((m5a) d3e.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = on6.M0(2131745599, null);
                                    l5a l5aVar = (l5a) d3e.c.a();
                                    z4cVar.c(M0, l5aVar == l5a.a ? on6.M0(2131745598, null) : l5aVar == l5a.b ? on6.M0(2131745596, null) : on6.M0(2131745597, null), false, true);
                                    break;
                                }
                            } else {
                                z4cVar.c(on6.M0(2131745589, null), cyb.h(new StringBuilder(), ((p5a) d3e.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((f3c) view2).f(on6.M0(2131745594, null), d3e.f.a(), false);
                        break;
                    }
                } else {
                    ((qq5) view2).setText(i == 0 ? on6.M0(2131745591, null) : on6.M0(2131745595, null));
                    break;
                }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View r3cVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View qq5Var = i == 0 ? new qq5(context) : i == 1 ? new z4c(context) : new r3c(context);
                qq5Var.setLayoutParams(new on9(-1, -2));
                return new lm9(qq5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    r3cVar = new qq5(context2);
                } else if (i == 1) {
                    r3cVar = new f3c(context2);
                } else if (i == 2) {
                    z4c z4cVar = new z4c(context2);
                    z4cVar.setCanDisable(true);
                    r3cVar = z4cVar;
                } else {
                    r3cVar = new r3c(context2);
                }
                r3cVar.setLayoutParams(new on9(-1, -2));
                return new lm9(r3cVar);
        }
    }
}
