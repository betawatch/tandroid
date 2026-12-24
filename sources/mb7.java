// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mb7 extends kc5 {
    public final /* synthetic */ byte S;
    public final /* synthetic */ KeyEvent.Callback T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mb7(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override // kc5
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
        return !((yd2) view).getMessageObject().Y3();
    }

    @Override // jc5, cc6, ni9
    public final void a0(yj2 yj2Var, zi9 zi9Var) {
        switch (this.S) {
            case 1:
                boolean z = l21.a;
                try {
                    super.a0(yj2Var, zi9Var);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    bm.g3(new hb7(this, (byte) 1));
                    return;
                }
            default:
                super.a0(yj2Var, zi9Var);
                break;
        }
    }

    @Override // cc6, ni9
    public final int j(zi9 zi9Var) {
        switch (this.S) {
            case 2:
                return A0(zi9Var);
            default:
                return super.j(zi9Var);
        }
    }

    @Override // jc5, cc6, ni9
    public final int k(zi9 zi9Var) {
        switch (this.S) {
            case 2:
                return B0(zi9Var);
            default:
                return super.k(zi9Var);
        }
    }

    @Override // jc5, cc6, ni9
    public final int l(zi9 zi9Var) {
        switch (this.S) {
            case 2:
                return C0(zi9Var);
            default:
                return super.l(zi9Var);
        }
    }

    @Override // jc5, cc6, ni9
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

    @Override // kc5
    public final boolean z1(int i) {
        xb7 e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                c78 c78Var = (c78) callback;
                ArrayList arrayList = c78Var.u0;
                int size = (arrayList.size() - 1) - i;
                ac7 ac7Var = c78Var.v0;
                if (ac7Var != null && size >= 0 && size < arrayList.size() && (e = ac7Var.e((fc7) arrayList.get(size))) != null && e.a != e.b && (b = e.c) == e.d && b != 0) {
                    int size2 = ac7Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        xb7 xb7Var = (xb7) ac7Var.e.get(i2);
                        if (xb7Var != e) {
                            byte b5 = xb7Var.c;
                            byte b6 = e.c;
                            if (b5 <= b6 && xb7Var.d >= b6) {
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                bd7 bd7Var = (bd7) callback;
                fc7 fc7Var = (fc7) bd7Var.r.f.get(i);
                ac7 c = bd7Var.c(fc7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    xb7 e2 = c.e(fc7Var);
                    if (e2.a != e2.b && (b2 = e2.c) == e2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            xb7 xb7Var2 = (xb7) arrayList2.get(i3);
                            if (xb7Var2 != e2) {
                                byte b7 = xb7Var2.c;
                                byte b8 = e2.c;
                                if (b7 <= b8 && xb7Var2.d >= b8) {
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                fe7 fe7Var = (fe7) callback;
                fc7 fc7Var2 = (fc7) fe7Var.N.get((A() - 1) - i);
                ac7 j = fe7Var.j(fc7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    xb7 e3 = j.e(fc7Var2);
                    if (e3.a != e3.b && (b3 = e3.c) == e3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            xb7 xb7Var3 = (xb7) arrayList3.get(i4);
                            if (xb7Var3 != e3) {
                                byte b9 = xb7Var3.c;
                                byte b10 = e3.c;
                                if (b9 <= b10 && xb7Var3.d >= b10) {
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
