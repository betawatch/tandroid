// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bi4 extends yth {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ bi4(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // yth
    public final boolean a(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                dw9 dw9Var = (dw9) this.b;
                return ((aw9) dw9Var.n.get(i)).equals(dw9Var.r.get(i2));
        }
    }

    @Override // yth
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                gi4 gi4Var = (gi4) callback;
                ei4 ei4Var = (ei4) gi4Var.j3.get(i);
                ei4 ei4Var2 = (ei4) gi4Var.i3.get(i2);
                if (!ei4Var.b(ei4Var2)) {
                    return false;
                }
                byte b2 = ei4Var.d;
                if (b2 == 4) {
                    TLObject tLObject = ei4Var.f;
                    if (tLObject instanceof w8d) {
                        TLObject tLObject2 = ei4Var2.f;
                        if (tLObject2 instanceof w8d) {
                            if (((w8d) tLObject).id != ((w8d) tLObject2).id) {
                                return false;
                            }
                        }
                    }
                    if (!(tLObject instanceof jlb)) {
                        return false;
                    }
                    TLObject tLObject3 = ei4Var2.f;
                    if (!(tLObject3 instanceof jlb) || ((jlb) tLObject).id != ((jlb) tLObject3).id) {
                        return false;
                    }
                } else {
                    if (b2 == 6) {
                        return ei4Var.c.equals(ei4Var2.c);
                    }
                    if (b2 != 7) {
                        return false;
                    }
                }
                return true;
            case 1:
                vb5 vb5Var = (vb5) callback;
                qb5 qb5Var = vb5Var.H1;
                int i8 = qb5Var.x;
                if (i8 >= 0) {
                    if (i == vb5Var.V4) {
                        if (i2 != i8) {
                            if (i2 != i8) {
                                return false;
                            }
                        }
                        return true;
                    }
                    if (i2 == i8) {
                        return false;
                    }
                }
                int i9 = qb5Var.y;
                if (i9 >= 0) {
                    if (i == vb5Var.i5) {
                        if (i2 != i9) {
                            if (i2 != i9) {
                                return false;
                            }
                        }
                        return true;
                    }
                    if (i2 == i9) {
                        return false;
                    }
                }
                int i10 = qb5Var.H;
                if (i10 >= 0) {
                    if (i == vb5Var.j5) {
                        if (i2 != i10) {
                            if (i2 != i10) {
                                return false;
                            }
                        }
                        return true;
                    }
                    if (i2 == i10) {
                        return false;
                    }
                }
                int i11 = qb5Var.O;
                if (i11 >= 0) {
                    if (i == vb5Var.U4) {
                        if (i2 != i11) {
                            if (i2 != i11) {
                                return false;
                            }
                        }
                        return true;
                    }
                    if (i2 == i11) {
                        return false;
                    }
                }
                int i12 = qb5Var.N;
                if (i12 >= 0) {
                    if (i == vb5Var.h5) {
                        if (i2 != i12) {
                            if (i2 != i12) {
                                return false;
                            }
                        }
                        return true;
                    }
                    if (i2 == i12) {
                        return false;
                    }
                }
                int i13 = qb5Var.M;
                if (i13 < 0 || i13 != i2 || i != vb5Var.g5) {
                    int i14 = vb5Var.B2 - 1;
                    int i15 = qb5Var.J - 1;
                    if (i == i14) {
                        if (i2 != i15) {
                            return false;
                        }
                    } else {
                        if (i2 == i15) {
                            return false;
                        }
                        if (i2 >= qb5Var.K && i2 < qb5Var.L && i >= (i7 = vb5Var.e5) && i < vb5Var.f5) {
                            return ((kc2) vb5Var.x2.get(i - i7)).equals((kc2) vb5Var.i2.get(i2 - qb5Var.K));
                        }
                        if (i2 < qb5Var.d || i2 >= qb5Var.e || i < (i6 = vb5Var.W4) || i >= vb5Var.X4) {
                            if (i2 >= qb5Var.f && i2 < qb5Var.h && i >= (i5 = vb5Var.Y4) && i < vb5Var.Z4) {
                                return ((Long) vb5Var.y2.get(i - i5)).equals((Long) vb5Var.S2.j.get(i2 - qb5Var.f));
                            }
                            if (i2 >= qb5Var.n && i2 < qb5Var.r && i >= (i4 = vb5Var.a5) && i < vb5Var.b5) {
                                return ((Long) vb5Var.z2.get(i - i4)).equals((Long) vb5Var.S2.m.get(i2 - qb5Var.n));
                            }
                            if (i2 < qb5Var.s || i2 >= qb5Var.w || i < (i3 = vb5Var.c5) || i >= vb5Var.d5) {
                                return false;
                            }
                            return ((Long) vb5Var.A2.get(i - i3)).equals((Long) vb5Var.S2.l.get(i2 - qb5Var.s));
                        }
                        pwb pwbVar = (pwb) vb5Var.w2.get(i - i6);
                        if (n57.G1(pwbVar.peer) != n57.G1(((pwb) vb5Var.S2.g.get(i2 - qb5Var.d)).peer)) {
                            return false;
                        }
                        if (i != i2 && pwbVar.lastActiveDate != pwbVar.active_date) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                dw9 dw9Var = (dw9) callback;
                return ((aw9) dw9Var.n.get(i)).a.h == ((aw9) dw9Var.r.get(i2)).a.h;
        }
    }

    @Override // yth
    public final int c() {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                return ((gi4) callback).i3.size();
            case 1:
                return ((vb5) callback).H1.J;
            default:
                return ((dw9) callback).r.size();
        }
    }

    @Override // yth
    public final int d() {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                return ((gi4) callback).j3.size();
            case 1:
                return ((vb5) callback).B2;
            default:
                return ((dw9) callback).n.size();
        }
    }
}
