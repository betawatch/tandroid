// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t40 extends jf9 {
    public final /* synthetic */ byte c;
    public final Context d;

    public /* synthetic */ t40(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                if (kg9Var.b() == 1) {
                    break;
                }
                break;
            default:
                int b = kg9Var.b();
                if (b == 1 || b == 2 || b == 3 || b == 4 || b == 7) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // of9
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override // of9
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

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        switch (this.c) {
            case 0:
                int i2 = kg9Var.f;
                View view = kg9Var.a;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ((jge) view).setText(ki6.M0(2131753876, null));
                        break;
                    } else {
                        ((rhe) view).c(ki6.M0(2131753875, null), ki6.M0(((f50) kfg.a.a()) == f50.b ? 2131753873 : 2131753874, null), false, false);
                        break;
                    }
                } else {
                    ((zl5) view).setText(ki6.M0(2131753877, null));
                    break;
                }
            default:
                int i3 = kg9Var.f;
                View view2 = kg9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            ((jge) view2).setText(i == 5 ? ki6.M0(2131745548, null) : ki6.M0(2131745551, null));
                            break;
                        } else {
                            rhe rheVar = (rhe) view2;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        rheVar.c(ki6.M0(2131745558, null), px9.h0(kfg.e.a()), false, false);
                                        break;
                                    } else {
                                        rheVar.c(ki6.M0(2131745550, null), emb.k(new StringBuilder(), ((kx9) kfg.d.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = ki6.M0(2131745557, null);
                                    jx9 jx9Var = (jx9) kfg.c.a();
                                    rheVar.c(M0, jx9Var == jx9.a ? ki6.M0(2131745556, null) : jx9Var == jx9.b ? ki6.M0(2131745554, null) : ki6.M0(2131745555, null), false, true);
                                    break;
                                }
                            } else {
                                rheVar.c(ki6.M0(2131745547, null), emb.k(new StringBuilder(), ((mx9) kfg.b.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        ((xfe) view2).f(ki6.M0(2131745552, null), kfg.f.a(), false);
                        break;
                    }
                } else {
                    ((zl5) view2).setText(i == 0 ? ki6.M0(2131745549, null) : ki6.M0(2131745553, null));
                    break;
                }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View jgeVar;
        switch (this.c) {
            case 0:
                Context context = this.d;
                View zl5Var = i == 0 ? new zl5(context) : i == 1 ? new rhe(context) : new jge(context);
                zl5Var.setLayoutParams(new wf9(-1, -2));
                return new ue9(zl5Var);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    jgeVar = new zl5(context2);
                } else if (i == 1) {
                    jgeVar = new xfe(context2);
                } else if (i == 2) {
                    rhe rheVar = new rhe(context2);
                    rheVar.setCanDisable(true);
                    jgeVar = rheVar;
                } else {
                    jgeVar = new jge(context2);
                }
                jgeVar.setLayoutParams(new wf9(-1, -2));
                return new ue9(jgeVar);
        }
    }
}
