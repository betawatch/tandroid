// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ob5 extends soe {
    public final /* synthetic */ jc5 a;

    public ob5(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override // soe
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // soe
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        jc5 jc5Var = this.a;
        ec5 ec5Var = jc5Var.E1;
        int i8 = ec5Var.x;
        if (i8 >= 0) {
            if (i == jc5Var.S4) {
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
        int i9 = ec5Var.y;
        if (i9 >= 0) {
            if (i == jc5Var.f5) {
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
        int i10 = ec5Var.E;
        if (i10 >= 0) {
            if (i == jc5Var.g5) {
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
        int i11 = ec5Var.L;
        if (i11 >= 0) {
            if (i == jc5Var.R4) {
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
        int i12 = ec5Var.K;
        if (i12 >= 0) {
            if (i == jc5Var.e5) {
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
        int i13 = ec5Var.J;
        if (i13 < 0 || i13 != i2 || i != jc5Var.d5) {
            int i14 = jc5Var.y2 - 1;
            int i15 = ec5Var.G - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else {
                if (i2 == i15) {
                    return false;
                }
                if (i2 >= ec5Var.H && i2 < ec5Var.I && i >= (i7 = jc5Var.b5) && i < jc5Var.c5) {
                    return ((zd2) jc5Var.u2.get(i - i7)).equals((zd2) jc5Var.f2.get(i2 - ec5Var.H));
                }
                if (i2 < ec5Var.d || i2 >= ec5Var.e || i < (i6 = jc5Var.T4) || i >= jc5Var.U4) {
                    if (i2 >= ec5Var.f && i2 < ec5Var.h && i >= (i5 = jc5Var.V4) && i < jc5Var.W4) {
                        return ((Long) jc5Var.v2.get(i - i5)).equals((Long) jc5Var.P2.j.get(i2 - ec5Var.f));
                    }
                    if (i2 >= ec5Var.n && i2 < ec5Var.r && i >= (i4 = jc5Var.X4) && i < jc5Var.Y4) {
                        return ((Long) jc5Var.w2.get(i - i4)).equals((Long) jc5Var.P2.m.get(i2 - ec5Var.n));
                    }
                    if (i2 < ec5Var.s || i2 >= ec5Var.w || i < (i3 = jc5Var.Z4) || i >= jc5Var.a5) {
                        return false;
                    }
                    return ((Long) jc5Var.x2.get(i - i3)).equals((Long) jc5Var.P2.l.get(i2 - ec5Var.s));
                }
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) jc5Var.t2.get(i - i6);
                if (a87.B1(groupCallParticipant.peer) != a87.B1(((TLRPC.GroupCallParticipant) jc5Var.P2.g.get(i2 - ec5Var.d)).peer)) {
                    return false;
                }
                if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // soe
    public final int c() {
        return this.a.E1.G;
    }

    @Override // soe
    public final int d() {
        return this.a.y2;
    }
}
