// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class og7 extends qh5 {
    public final /* synthetic */ byte S;
    public final /* synthetic */ KeyEvent.Callback T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ og7(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override // qh5
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (view instanceof vf2) {
                    break;
                }
                break;
            case 1:
                break;
            default:
                if (view instanceof vf2) {
                    break;
                }
                break;
        }
        return !((vf2) view).getMessageObject().a4();
    }

    @Override // ph5, vh6, bo9
    public final void a0(ul2 ul2Var, no9 no9Var) {
        switch (this.S) {
            case 1:
                boolean z = z31.a;
                try {
                    super.a0(ul2Var, no9Var);
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    an.h3(new o47(this, (byte) 7));
                    return;
                }
            default:
                super.a0(ul2Var, no9Var);
                break;
        }
    }

    @Override // vh6, bo9
    public final int j(no9 no9Var) {
        switch (this.S) {
            case 2:
                return A0(no9Var);
            default:
                return super.j(no9Var);
        }
    }

    @Override // ph5, vh6, bo9
    public final int k(no9 no9Var) {
        switch (this.S) {
            case 2:
                return B0(no9Var);
            default:
                return super.k(no9Var);
        }
    }

    @Override // ph5, vh6, bo9
    public final int l(no9 no9Var) {
        switch (this.S) {
            case 2:
                return C0(no9Var);
            default:
                return super.l(no9Var);
        }
    }

    @Override // ph5, vh6, bo9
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

    @Override // qh5
    public final boolean z1(int i) {
        zg7 e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                kc8 kc8Var = (kc8) callback;
                ArrayList arrayList = kc8Var.x0;
                int size = (arrayList.size() - 1) - i;
                ch7 ch7Var = kc8Var.y0;
                if (ch7Var != null && size >= 0 && size < arrayList.size() && (e = ch7Var.e((hh7) arrayList.get(size))) != null && e.a != e.b && (b = e.c) == e.d && b != 0) {
                    int size2 = ch7Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        zg7 zg7Var = (zg7) ch7Var.e.get(i2);
                        if (zg7Var != e) {
                            byte b5 = zg7Var.c;
                            byte b6 = e.c;
                            if (b5 <= b6 && zg7Var.d >= b6) {
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                di7 di7Var = (di7) callback;
                hh7 hh7Var = (hh7) di7Var.r.f.get(i);
                ch7 c = di7Var.c(hh7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    zg7 e2 = c.e(hh7Var);
                    if (e2.a != e2.b && (b2 = e2.c) == e2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            zg7 zg7Var2 = (zg7) arrayList2.get(i3);
                            if (zg7Var2 != e2) {
                                byte b7 = zg7Var2.c;
                                byte b8 = e2.c;
                                if (b7 <= b8 && zg7Var2.d >= b8) {
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                hj7 hj7Var = (hj7) callback;
                hh7 hh7Var2 = (hh7) hj7Var.Q.get((A() - 1) - i);
                ch7 j = hj7Var.j(hh7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    zg7 e3 = j.e(hh7Var2);
                    if (e3.a != e3.b && (b3 = e3.c) == e3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            zg7 zg7Var3 = (zg7) arrayList3.get(i4);
                            if (zg7Var3 != e3) {
                                byte b9 = zg7Var3.c;
                                byte b10 = e3.c;
                                if (b9 <= b10 && zg7Var3.d >= b10) {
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
