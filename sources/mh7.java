// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mh7 extends bi5 {
    public final /* synthetic */ byte S;
    public final /* synthetic */ KeyEvent.Callback T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mh7(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override // bi5
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (view instanceof eg2) {
                    break;
                }
                break;
            case 1:
                break;
            default:
                if (view instanceof eg2) {
                    break;
                }
                break;
        }
        return !((eg2) view).getMessageObject().a4();
    }

    @Override // ai5, di6, gp9
    public final void a0(em2 em2Var, sp9 sp9Var) {
        switch (this.S) {
            case 1:
                boolean z = g41.a;
                try {
                    super.a0(em2Var, sp9Var);
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    cn.g3(new j57(this, (byte) 7));
                    return;
                }
            default:
                super.a0(em2Var, sp9Var);
                break;
        }
    }

    @Override // di6, gp9
    public final int j(sp9 sp9Var) {
        switch (this.S) {
            case 2:
                return A0(sp9Var);
            default:
                return super.j(sp9Var);
        }
    }

    @Override // ai5, di6, gp9
    public final int k(sp9 sp9Var) {
        switch (this.S) {
            case 2:
                return B0(sp9Var);
            default:
                return super.k(sp9Var);
        }
    }

    @Override // ai5, di6, gp9
    public final int l(sp9 sp9Var) {
        switch (this.S) {
            case 2:
                return C0(sp9Var);
            default:
                return super.l(sp9Var);
        }
    }

    @Override // ai5, di6, gp9
    public final boolean x0() {
        switch (this.S) {
            case 0:
                return false;
            case 1:
            default:
                return super.x0();
            case 2:
                return true;
        }
    }

    @Override // bi5
    public final boolean z1(int i) {
        xh7 e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                pd8 pd8Var = (pd8) callback;
                ArrayList arrayList = pd8Var.x0;
                int size = (arrayList.size() - 1) - i;
                ai7 ai7Var = pd8Var.y0;
                if (ai7Var != null && size >= 0 && size < arrayList.size() && (e = ai7Var.e((fi7) arrayList.get(size))) != null && e.a != e.b && (b = e.c) == e.d && b != 0) {
                    int size2 = ai7Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        xh7 xh7Var = (xh7) ai7Var.e.get(i2);
                        if (xh7Var != e) {
                            byte b5 = xh7Var.c;
                            byte b6 = e.c;
                            if (b5 <= b6 && xh7Var.d >= b6) {
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                aj7 aj7Var = (aj7) callback;
                fi7 fi7Var = (fi7) aj7Var.r.f.get(i);
                ai7 c = aj7Var.c(fi7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    xh7 e2 = c.e(fi7Var);
                    if (e2.a != e2.b && (b2 = e2.c) == e2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            xh7 xh7Var2 = (xh7) arrayList2.get(i3);
                            if (xh7Var2 != e2) {
                                byte b7 = xh7Var2.c;
                                byte b8 = e2.c;
                                if (b7 <= b8 && xh7Var2.d >= b8) {
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                fk7 fk7Var = (fk7) callback;
                fi7 fi7Var2 = (fi7) fk7Var.Q.get((A() - 1) - i);
                ai7 j = fk7Var.j(fi7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    xh7 e3 = j.e(fi7Var2);
                    if (e3.a != e3.b && (b3 = e3.c) == e3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            xh7 xh7Var3 = (xh7) arrayList3.get(i4);
                            if (xh7Var3 != e3) {
                                byte b9 = xh7Var3.c;
                                byte b10 = e3.c;
                                if (b9 <= b10 && xh7Var3.d >= b10) {
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
        return false;
    }
}
