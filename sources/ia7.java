// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ia7 extends cc5 {
    public final /* synthetic */ byte S;
    public final /* synthetic */ KeyEvent.Callback T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ia7(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override // cc5
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (view instanceof yd2) {
                    break;
                }
                break;
            case 1:
                break;
            default:
                if (view instanceof yd2) {
                    break;
                }
                break;
        }
        return !((yd2) view).getMessageObject().Q3();
    }

    @Override // bc5, ob6, qg9
    public final void a0(yj2 yj2Var, ch9 ch9Var) {
        switch (this.S) {
            case 1:
                boolean z = o21.a;
                try {
                    super.a0(yj2Var, ch9Var);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    bm.f3(new da7(this, (byte) 1));
                    return;
                }
            default:
                super.a0(yj2Var, ch9Var);
                break;
        }
    }

    @Override // ob6, qg9
    public final int j(ch9 ch9Var) {
        switch (this.S) {
            case 2:
                return A0(ch9Var);
            default:
                return super.j(ch9Var);
        }
    }

    @Override // bc5, ob6, qg9
    public final int k(ch9 ch9Var) {
        switch (this.S) {
            case 2:
                return B0(ch9Var);
            default:
                return super.k(ch9Var);
        }
    }

    @Override // bc5, ob6, qg9
    public final int l(ch9 ch9Var) {
        switch (this.S) {
            case 2:
                return C0(ch9Var);
            default:
                return super.l(ch9Var);
        }
    }

    @Override // bc5, ob6, qg9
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

    @Override // cc5
    public final boolean z1(int i) {
        ta7 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                j58 j58Var = (j58) callback;
                ArrayList arrayList = j58Var.u0;
                int size = (arrayList.size() - 1) - i;
                wa7 wa7Var = j58Var.v0;
                if (wa7Var != null && size >= 0 && size < arrayList.size() && (d = wa7Var.d((bb7) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = wa7Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ta7 ta7Var = (ta7) wa7Var.e.get(i2);
                        if (ta7Var != d) {
                            byte b5 = ta7Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && ta7Var.d >= b6) {
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                xb7 xb7Var = (xb7) callback;
                bb7 bb7Var = (bb7) xb7Var.r.f.get(i);
                wa7 c = xb7Var.c(bb7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    ta7 d2 = c.d(bb7Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            ta7 ta7Var2 = (ta7) arrayList2.get(i3);
                            if (ta7Var2 != d2) {
                                byte b7 = ta7Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && ta7Var2.d >= b8) {
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                cd7 cd7Var = (cd7) callback;
                bb7 bb7Var2 = (bb7) cd7Var.N.get((A() - 1) - i);
                wa7 j = cd7Var.j(bb7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    ta7 d3 = j.d(bb7Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            ta7 ta7Var3 = (ta7) arrayList3.get(i4);
                            if (ta7Var3 != d3) {
                                byte b9 = ta7Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && ta7Var3.d >= b10) {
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
