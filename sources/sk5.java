// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sk5 extends jpg {
    public final /* synthetic */ nl5 a;

    public sk5(nl5 nl5Var) {
        this.a = nl5Var;
    }

    @Override // jpg
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // jpg
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        nl5 nl5Var = this.a;
        il5 il5Var = nl5Var.H1;
        int i8 = il5Var.x;
        if (i8 >= 0) {
            if (i == nl5Var.V4) {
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
        int i9 = il5Var.y;
        if (i9 >= 0) {
            if (i == nl5Var.i5) {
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
        int i10 = il5Var.H;
        if (i10 >= 0) {
            if (i == nl5Var.j5) {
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
        int i11 = il5Var.O;
        if (i11 >= 0) {
            if (i == nl5Var.U4) {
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
        int i12 = il5Var.N;
        if (i12 >= 0) {
            if (i == nl5Var.h5) {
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
        int i13 = il5Var.M;
        if (i13 < 0 || i13 != i2 || i != nl5Var.g5) {
            int i14 = nl5Var.B2 - 1;
            int i15 = il5Var.J - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else {
                if (i2 == i15) {
                    return false;
                }
                if (i2 >= il5Var.K && i2 < il5Var.L && i >= (i7 = nl5Var.e5) && i < nl5Var.f5) {
                    return ((wg2) nl5Var.x2.get(i - i7)).equals((wg2) nl5Var.i2.get(i2 - il5Var.K));
                }
                if (i2 < il5Var.d || i2 >= il5Var.e || i < (i6 = nl5Var.W4) || i >= nl5Var.X4) {
                    if (i2 >= il5Var.f && i2 < il5Var.h && i >= (i5 = nl5Var.Y4) && i < nl5Var.Z4) {
                        return ((Long) nl5Var.y2.get(i - i5)).equals((Long) nl5Var.S2.j.get(i2 - il5Var.f));
                    }
                    if (i2 >= il5Var.n && i2 < il5Var.r && i >= (i4 = nl5Var.a5) && i < nl5Var.b5) {
                        return ((Long) nl5Var.z2.get(i - i4)).equals((Long) nl5Var.S2.m.get(i2 - il5Var.n));
                    }
                    if (i2 < il5Var.s || i2 >= il5Var.w || i < (i3 = nl5Var.c5) || i >= nl5Var.d5) {
                        return false;
                    }
                    return ((Long) nl5Var.A2.get(i - i3)).equals((Long) nl5Var.S2.l.get(i2 - il5Var.s));
                }
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) nl5Var.w2.get(i - i6);
                if (hh7.F1(groupCallParticipant.peer) != hh7.F1(((TLRPC.GroupCallParticipant) nl5Var.S2.g.get(i2 - il5Var.d)).peer)) {
                    return false;
                }
                if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // jpg
    public final int c() {
        return this.a.H1.J;
    }

    @Override // jpg
    public final int d() {
        return this.a.B2;
    }
}
