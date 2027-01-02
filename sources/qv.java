// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qv extends a95 {
    public final /* synthetic */ byte S;
    public final /* synthetic */ KeyEvent.Callback T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qv(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override // a95
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                break;
            case 1:
                if (view instanceof nb2) {
                    break;
                }
                break;
            case 2:
                break;
            default:
                if (view instanceof nb2) {
                    break;
                }
                break;
        }
        return !((nb2) view).getMessageObject().c4();
    }

    @Override // z85, h66, k89
    public final void a0(bh2 bh2Var, w89 w89Var) {
        switch (this.S) {
            case 2:
                boolean z = i21.a;
                try {
                    super.a0(bh2Var, w89Var);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    pm.h3(new ht6(this, (byte) 7));
                    return;
                }
            default:
                super.a0(bh2Var, w89Var);
                break;
        }
    }

    @Override // h66, k89
    public final int j(w89 w89Var) {
        switch (this.S) {
            case 3:
                return A0(w89Var);
            default:
                return super.j(w89Var);
        }
    }

    @Override // z85, h66, k89
    public final int k(w89 w89Var) {
        switch (this.S) {
            case 3:
                return B0(w89Var);
            default:
                return super.k(w89Var);
        }
    }

    @Override // z85, h66, k89
    public final int l(w89 w89Var) {
        switch (this.S) {
            case 3:
                return C0(w89Var);
            default:
                return super.l(w89Var);
        }
    }

    @Override // z85, h66, k89
    public final boolean x0() {
        switch (this.S) {
            case 0:
            case 1:
                return false;
            case 2:
            default:
                return super.x0();
            case 3:
                return true;
        }
    }

    @Override // a95
    public final boolean z1(int i) {
        byte b;
        f57 e;
        byte b2;
        byte b3;
        byte b4;
        byte b5 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b5) {
            case 0:
                uv uvVar = (uv) callback;
                ArrayList<oic> arrayList = uvVar.s.items;
                oic oicVar = arrayList.get((arrayList.size() - i) - 1);
                tv tvVar = uvVar.w;
                f57 f57Var = (f57) tvVar.b.get(oicVar);
                if (f57Var.a != f57Var.b && (b = f57Var.c) == f57Var.d && b != 0) {
                    int size = tvVar.a.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        f57 f57Var2 = (f57) tvVar.a.get(i2);
                        if (f57Var2 != f57Var) {
                            byte b6 = f57Var2.c;
                            byte b7 = f57Var.c;
                            if (b6 <= b7 && f57Var2.d >= b7) {
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                j08 j08Var = (j08) callback;
                ArrayList arrayList2 = j08Var.x0;
                int size2 = (arrayList2.size() - 1) - i;
                i57 i57Var = j08Var.y0;
                if (i57Var != null && size2 >= 0 && size2 < arrayList2.size() && (e = i57Var.e((n57) arrayList2.get(size2))) != null && e.a != e.b && (b2 = e.c) == e.d && b2 != 0) {
                    int size3 = i57Var.e.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        f57 f57Var3 = (f57) i57Var.e.get(i3);
                        if (f57Var3 != e) {
                            byte b8 = f57Var3.c;
                            byte b9 = e.c;
                            if (b8 <= b9 && f57Var3.d >= b9) {
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                f67 f67Var = (f67) callback;
                n57 n57Var = (n57) f67Var.r.f.get(i);
                i57 c = f67Var.c(n57Var);
                if (c != null) {
                    ArrayList arrayList3 = c.e;
                    f57 e2 = c.e(n57Var);
                    if (e2.a != e2.b && (b3 = e2.c) == e2.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            f57 f57Var4 = (f57) arrayList3.get(i4);
                            if (f57Var4 != e2) {
                                byte b10 = f57Var4.c;
                                byte b11 = e2.c;
                                if (b10 <= b11 && f57Var4.d >= b11) {
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                h77 h77Var = (h77) callback;
                n57 n57Var2 = (n57) h77Var.Q.get((A() - 1) - i);
                i57 j = h77Var.j(n57Var2);
                if (j != null) {
                    ArrayList arrayList4 = j.e;
                    f57 e3 = j.e(n57Var2);
                    if (e3.a != e3.b && (b4 = e3.c) == e3.d && b4 != 0) {
                        int size5 = arrayList4.size();
                        for (int i5 = 0; i5 < size5; i5++) {
                            f57 f57Var5 = (f57) arrayList4.get(i5);
                            if (f57Var5 != e3) {
                                byte b12 = f57Var5.c;
                                byte b13 = e3.c;
                                if (b12 <= b13 && f57Var5.d >= b13) {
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
