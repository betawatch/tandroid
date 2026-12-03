// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hc5 extends rpe {
    public final /* synthetic */ dd5 a;

    public hc5(dd5 dd5Var) {
        this.a = dd5Var;
    }

    @Override // rpe
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // rpe
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        dd5 dd5Var = this.a;
        yc5 yc5Var = dd5Var.E1;
        int i8 = yc5Var.x;
        if (i8 >= 0) {
            if (i == dd5Var.S4) {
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
        int i9 = yc5Var.y;
        if (i9 >= 0) {
            if (i == dd5Var.f5) {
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
        int i10 = yc5Var.E;
        if (i10 >= 0) {
            if (i == dd5Var.g5) {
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
        int i11 = yc5Var.L;
        if (i11 >= 0) {
            if (i == dd5Var.R4) {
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
        int i12 = yc5Var.K;
        if (i12 >= 0) {
            if (i == dd5Var.e5) {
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
        int i13 = yc5Var.J;
        if (i13 < 0 || i13 != i2 || i != dd5Var.d5) {
            int i14 = dd5Var.y2 - 1;
            int i15 = yc5Var.G - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else {
                if (i2 == i15) {
                    return false;
                }
                if (i2 >= yc5Var.H && i2 < yc5Var.I && i >= (i7 = dd5Var.b5) && i < dd5Var.c5) {
                    return ((me2) dd5Var.u2.get(i - i7)).equals((me2) dd5Var.f2.get(i2 - yc5Var.H));
                }
                if (i2 < yc5Var.d || i2 >= yc5Var.e || i < (i6 = dd5Var.T4) || i >= dd5Var.U4) {
                    if (i2 >= yc5Var.f && i2 < yc5Var.h && i >= (i5 = dd5Var.V4) && i < dd5Var.W4) {
                        return ((Long) dd5Var.v2.get(i - i5)).equals((Long) dd5Var.P2.j.get(i2 - yc5Var.f));
                    }
                    if (i2 >= yc5Var.n && i2 < yc5Var.r && i >= (i4 = dd5Var.X4) && i < dd5Var.Y4) {
                        return ((Long) dd5Var.w2.get(i - i4)).equals((Long) dd5Var.P2.m.get(i2 - yc5Var.n));
                    }
                    if (i2 < yc5Var.s || i2 >= yc5Var.w || i < (i3 = dd5Var.Z4) || i >= dd5Var.a5) {
                        return false;
                    }
                    return ((Long) dd5Var.x2.get(i - i3)).equals((Long) dd5Var.P2.l.get(i2 - yc5Var.s));
                }
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) dd5Var.t2.get(i - i6);
                if (s87.B1(groupCallParticipant.peer) != s87.B1(((TLRPC.GroupCallParticipant) dd5Var.P2.g.get(i2 - yc5Var.d)).peer)) {
                    return false;
                }
                if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // rpe
    public final int c() {
        return this.a.E1.G;
    }

    @Override // rpe
    public final int d() {
        return this.a.y2;
    }
}
