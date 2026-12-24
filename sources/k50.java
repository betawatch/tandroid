// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k50 extends to9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ k50(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                if (vp9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = vp9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // zo9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // zo9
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

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = vp9Var.f;
                View view = vp9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((s5c) view).setText(xo6.M0(2131753876, null));
                        break;
                    } else {
                        ((b7c) view).c(xo6.M0(2131753875, null), xo6.M0(((w50) s5e.a.a()) == w50.b ? 2131753873 : 2131753874, null), false, false);
                        break;
                    }
                } else {
                    ((xr5) view).setText(xo6.M0(2131753877, null));
                    break;
                }
            default:
                int i3 = vp9Var.f;
                View view2 = vp9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((s5c) view2).setText(i == 5 ? xo6.M0(2131745545, null) : xo6.M0(2131745548, null));
                            break;
                        } else {
                            b7c b7cVar = (b7c) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        b7cVar.c(xo6.M0(2131745555, null), g7a.g0(s5e.e.a()), false, false);
                                        break;
                                    } else {
                                        b7cVar.c(xo6.M0(2131745547, null), xyb.i(new StringBuilder(), ((a7a) s5e.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = xo6.M0(2131745554, null);
                                    z6a z6aVar = (z6a) s5e.c.a();
                                    b7cVar.c(M0, z6aVar == z6a.a ? xo6.M0(2131745553, null) : z6aVar == z6a.b ? xo6.M0(2131745551, null) : xo6.M0(2131745552, null), false, true);
                                    break;
                                }
                            } else {
                                b7cVar.c(xo6.M0(2131745544, null), xyb.i(new StringBuilder(), ((d7a) s5e.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((g5c) view2).f(xo6.M0(2131745549, null), s5e.f.a(), false);
                        break;
                    }
                } else {
                    ((xr5) view2).setText(i == 0 ? xo6.M0(2131745546, null) : xo6.M0(2131745550, null));
                    break;
                }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View s5cVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View xr5Var = i == 0 ? new xr5(context) : i == 1 ? new b7c(context) : new s5c(context);
                xr5Var.setLayoutParams(new hp9(-1, -2));
                return new eo9(xr5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    s5cVar = new xr5(context2);
                } else if (i == 1) {
                    s5cVar = new g5c(context2);
                } else if (i == 2) {
                    b7c b7cVar = new b7c(context2);
                    b7cVar.setCanDisable(true);
                    s5cVar = b7cVar;
                } else {
                    s5cVar = new s5c(context2);
                }
                s5cVar.setLayoutParams(new hp9(-1, -2));
                return new eo9(s5cVar);
        }
    }
}
