// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class nf5 extends hxe {
    public final /* synthetic */ jg5 a;

    public nf5(jg5 jg5Var) {
        this.a = jg5Var;
    }

    @Override // hxe
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // hxe
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        jg5 jg5Var = this.a;
        eg5 eg5Var = jg5Var.E1;
        int i8 = eg5Var.x;
        if (i8 >= 0) {
            if (i == jg5Var.S4) {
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
        int i9 = eg5Var.y;
        if (i9 >= 0) {
            if (i == jg5Var.f5) {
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
        int i10 = eg5Var.E;
        if (i10 >= 0) {
            if (i == jg5Var.g5) {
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
        int i11 = eg5Var.L;
        if (i11 >= 0) {
            if (i == jg5Var.R4) {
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
        int i12 = eg5Var.K;
        if (i12 >= 0) {
            if (i == jg5Var.e5) {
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
        int i13 = eg5Var.J;
        if (i13 < 0 || i13 != i2 || i != jg5Var.d5) {
            int i14 = jg5Var.y2 - 1;
            int i15 = eg5Var.G - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else {
                if (i2 == i15) {
                    return false;
                }
                if (i2 >= eg5Var.H && i2 < eg5Var.I && i >= (i7 = jg5Var.b5) && i < jg5Var.c5) {
                    return ((af2) jg5Var.u2.get(i - i7)).equals((af2) jg5Var.f2.get(i2 - eg5Var.H));
                }
                if (i2 < eg5Var.d || i2 >= eg5Var.e || i < (i6 = jg5Var.T4) || i >= jg5Var.U4) {
                    if (i2 >= eg5Var.f && i2 < eg5Var.h && i >= (i5 = jg5Var.V4) && i < jg5Var.W4) {
                        return ((Long) jg5Var.v2.get(i - i5)).equals((Long) jg5Var.P2.j.get(i2 - eg5Var.f));
                    }
                    if (i2 >= eg5Var.n && i2 < eg5Var.r && i >= (i4 = jg5Var.X4) && i < jg5Var.Y4) {
                        return ((Long) jg5Var.w2.get(i - i4)).equals((Long) jg5Var.P2.m.get(i2 - eg5Var.n));
                    }
                    if (i2 < eg5Var.s || i2 >= eg5Var.w || i < (i3 = jg5Var.Z4) || i >= jg5Var.a5) {
                        return false;
                    }
                    return ((Long) jg5Var.x2.get(i - i3)).equals((Long) jg5Var.P2.l.get(i2 - eg5Var.s));
                }
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) jg5Var.t2.get(i - i6);
                if (fc7.F1(groupCallParticipant.peer) != fc7.F1(((TLRPC.GroupCallParticipant) jg5Var.P2.g.get(i2 - eg5Var.d)).peer)) {
                    return false;
                }
                if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // hxe
    public final int c() {
        return this.a.E1.G;
    }

    @Override // hxe
    public final int d() {
        return this.a.y2;
    }
}
