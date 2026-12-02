// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class pz0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j01 b;
    public final /* synthetic */ int c;

    public /* synthetic */ pz0(j01 j01Var, int i, byte b) {
        this.a = b;
        this.b = j01Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final j01 j01Var = this.b;
                yz0 yz0Var = j01Var.a;
                final byte b = 1;
                final int i = this.c;
                yz0Var.j(new Runnable() { // from class: rz0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        int i2 = i;
                        j01 j01Var2 = j01Var;
                        byte b3 = 0;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = j01Var2.P;
                                yz0 yz0Var2 = j01Var2.a;
                                if (i2 == j01Var2.b && j01Var2.c == 1) {
                                    if (j2 > 0) {
                                        j01Var2.j = j2;
                                        j01Var2.k = yz0Var2.h();
                                        long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(j01Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                        if (min > 0) {
                                            j01Var2.c = (byte) 2;
                                            long j3 = j01Var2.f;
                                            if (j3 < 0) {
                                                StringBuilder o = zo8.o(j2, "edge ", ", starting at ");
                                                o.append(min);
                                                yz0Var2.c(o.toString());
                                                j01Var2.g = min;
                                                j01Var2.e = j01.m(min);
                                            } else if (!j01Var2.F && j2 < j3 - 30000) {
                                                StringBuilder o2 = zo8.o(j2, "edge ", " behind the buffer at ");
                                                o2.append(j01Var2.f);
                                                o2.append(": a new timeline, starting at ");
                                                o2.append(min);
                                                yz0Var2.c(o2.toString());
                                                j01Var2.e(true);
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj = arrayList.get(i3);
                                                    i3++;
                                                    j01Var2.f((e01) obj);
                                                }
                                                arrayList.clear();
                                                j01Var2.h = false;
                                                j01Var2.g = min;
                                                j01Var2.e = j01.m(min);
                                            } else if (min <= j3) {
                                                j01Var2.e = Math.max(j01Var2.e, j01Var2.b());
                                                StringBuilder o3 = zo8.o(j2, "edge ", ", anchor ");
                                                o3.append(min);
                                                o3.append(" inside the buffer, continuing at ");
                                                o3.append(j01Var2.e);
                                                yz0Var2.c(o3.toString());
                                            } else {
                                                StringBuilder o4 = zo8.o(j2, "edge ", ", jumping to ");
                                                o4.append(min);
                                                yz0Var2.c(o4.toString());
                                                j01Var2.e(true);
                                                int size2 = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size2) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    j01Var2.f((e01) obj2);
                                                }
                                                arrayList.clear();
                                                j01Var2.h = false;
                                                j01Var2.g = min;
                                                j01Var2.e = j01.m(min);
                                            }
                                            j01Var2.w();
                                            break;
                                        } else {
                                            j01.d(j01Var2.m);
                                            j01Var2.m = yz0Var2.j(new sz0(j01Var2, b3), 1000L);
                                            break;
                                        }
                                    } else {
                                        j01.d(j01Var2.m);
                                        j01Var2.m = yz0Var2.j(new sz0(j01Var2, b3), 1000L);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (i2 == j01Var2.b) {
                                    j01Var2.s = false;
                                    if (j01Var2.c == 2 && j2 > 0) {
                                        j01Var2.j = j2;
                                        j01Var2.k = j01Var2.a.h();
                                        j01Var2.E();
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                }, 0L);
                break;
            default:
                final j01 j01Var2 = this.b;
                yz0 yz0Var2 = j01Var2.a;
                final byte b2 = 0;
                final int i2 = this.c;
                yz0Var2.j(new Runnable() { // from class: rz0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j2 = j;
                        int i22 = i2;
                        j01 j01Var22 = j01Var2;
                        byte b3 = 0;
                        switch (b22) {
                            case 0:
                                ArrayList arrayList = j01Var22.P;
                                yz0 yz0Var22 = j01Var22.a;
                                if (i22 == j01Var22.b && j01Var22.c == 1) {
                                    if (j2 > 0) {
                                        j01Var22.j = j2;
                                        j01Var22.k = yz0Var22.h();
                                        long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(j01Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                        if (min > 0) {
                                            j01Var22.c = (byte) 2;
                                            long j3 = j01Var22.f;
                                            if (j3 < 0) {
                                                StringBuilder o = zo8.o(j2, "edge ", ", starting at ");
                                                o.append(min);
                                                yz0Var22.c(o.toString());
                                                j01Var22.g = min;
                                                j01Var22.e = j01.m(min);
                                            } else if (!j01Var22.F && j2 < j3 - 30000) {
                                                StringBuilder o2 = zo8.o(j2, "edge ", " behind the buffer at ");
                                                o2.append(j01Var22.f);
                                                o2.append(": a new timeline, starting at ");
                                                o2.append(min);
                                                yz0Var22.c(o2.toString());
                                                j01Var22.e(true);
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj = arrayList.get(i3);
                                                    i3++;
                                                    j01Var22.f((e01) obj);
                                                }
                                                arrayList.clear();
                                                j01Var22.h = false;
                                                j01Var22.g = min;
                                                j01Var22.e = j01.m(min);
                                            } else if (min <= j3) {
                                                j01Var22.e = Math.max(j01Var22.e, j01Var22.b());
                                                StringBuilder o3 = zo8.o(j2, "edge ", ", anchor ");
                                                o3.append(min);
                                                o3.append(" inside the buffer, continuing at ");
                                                o3.append(j01Var22.e);
                                                yz0Var22.c(o3.toString());
                                            } else {
                                                StringBuilder o4 = zo8.o(j2, "edge ", ", jumping to ");
                                                o4.append(min);
                                                yz0Var22.c(o4.toString());
                                                j01Var22.e(true);
                                                int size2 = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size2) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    j01Var22.f((e01) obj2);
                                                }
                                                arrayList.clear();
                                                j01Var22.h = false;
                                                j01Var22.g = min;
                                                j01Var22.e = j01.m(min);
                                            }
                                            j01Var22.w();
                                            break;
                                        } else {
                                            j01.d(j01Var22.m);
                                            j01Var22.m = yz0Var22.j(new sz0(j01Var22, b3), 1000L);
                                            break;
                                        }
                                    } else {
                                        j01.d(j01Var22.m);
                                        j01Var22.m = yz0Var22.j(new sz0(j01Var22, b3), 1000L);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (i22 == j01Var22.b) {
                                    j01Var22.s = false;
                                    if (j01Var22.c == 2 && j2 > 0) {
                                        j01Var22.j = j2;
                                        j01Var22.k = j01Var22.a.h();
                                        j01Var22.E();
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                }, 0L);
                break;
        }
    }
}
