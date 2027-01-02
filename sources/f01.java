// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class f01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z01 b;
    public final /* synthetic */ int c;

    public /* synthetic */ f01(z01 z01Var, int i, byte b) {
        this.a = b;
        this.b = z01Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final z01 z01Var = this.b;
                o01 o01Var = z01Var.a;
                final byte b = 1;
                final int i = this.c;
                o01Var.j(new Runnable() { // from class: h01
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        int i2 = i;
                        z01 z01Var2 = z01Var;
                        byte b3 = 0;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = z01Var2.P;
                                o01 o01Var2 = z01Var2.a;
                                if (i2 == z01Var2.b && z01Var2.c == 1) {
                                    if (j2 > 0) {
                                        z01Var2.j = j2;
                                        z01Var2.k = o01Var2.h();
                                        long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(z01Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                        if (min > 0) {
                                            z01Var2.c = (byte) 2;
                                            long j3 = z01Var2.f;
                                            if (j3 < 0) {
                                                StringBuilder o = qm8.o(j2, "edge ", ", starting at ");
                                                o.append(min);
                                                o01Var2.d(o.toString());
                                                z01Var2.g = min;
                                                z01Var2.e = z01.m(min);
                                            } else if (!z01Var2.F && j2 < j3 - 30000) {
                                                StringBuilder o2 = qm8.o(j2, "edge ", " behind the buffer at ");
                                                o2.append(z01Var2.f);
                                                o2.append(": a new timeline, starting at ");
                                                o2.append(min);
                                                o01Var2.d(o2.toString());
                                                z01Var2.e(true);
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj = arrayList.get(i3);
                                                    i3++;
                                                    z01Var2.f((u01) obj);
                                                }
                                                arrayList.clear();
                                                z01Var2.h = false;
                                                z01Var2.g = min;
                                                z01Var2.e = z01.m(min);
                                            } else if (min <= j3) {
                                                z01Var2.e = Math.max(z01Var2.e, z01Var2.b());
                                                StringBuilder o3 = qm8.o(j2, "edge ", ", anchor ");
                                                o3.append(min);
                                                o3.append(" inside the buffer, continuing at ");
                                                o3.append(z01Var2.e);
                                                o01Var2.d(o3.toString());
                                            } else {
                                                StringBuilder o4 = qm8.o(j2, "edge ", ", jumping to ");
                                                o4.append(min);
                                                o01Var2.d(o4.toString());
                                                z01Var2.e(true);
                                                int size2 = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size2) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    z01Var2.f((u01) obj2);
                                                }
                                                arrayList.clear();
                                                z01Var2.h = false;
                                                z01Var2.g = min;
                                                z01Var2.e = z01.m(min);
                                            }
                                            z01Var2.w();
                                            break;
                                        } else {
                                            z01.d(z01Var2.m);
                                            z01Var2.m = o01Var2.j(new i01(z01Var2, b3), 1000L);
                                            break;
                                        }
                                    } else {
                                        z01.d(z01Var2.m);
                                        z01Var2.m = o01Var2.j(new i01(z01Var2, b3), 1000L);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (i2 == z01Var2.b) {
                                    z01Var2.s = false;
                                    if (z01Var2.c == 2 && j2 > 0) {
                                        z01Var2.j = j2;
                                        z01Var2.k = z01Var2.a.h();
                                        z01Var2.E();
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                }, 0L);
                break;
            default:
                final z01 z01Var2 = this.b;
                o01 o01Var2 = z01Var2.a;
                final byte b2 = 0;
                final int i2 = this.c;
                o01Var2.j(new Runnable() { // from class: h01
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j2 = j;
                        int i22 = i2;
                        z01 z01Var22 = z01Var2;
                        byte b3 = 0;
                        switch (b22) {
                            case 0:
                                ArrayList arrayList = z01Var22.P;
                                o01 o01Var22 = z01Var22.a;
                                if (i22 == z01Var22.b && z01Var22.c == 1) {
                                    if (j2 > 0) {
                                        z01Var22.j = j2;
                                        z01Var22.k = o01Var22.h();
                                        long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(z01Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                        if (min > 0) {
                                            z01Var22.c = (byte) 2;
                                            long j3 = z01Var22.f;
                                            if (j3 < 0) {
                                                StringBuilder o = qm8.o(j2, "edge ", ", starting at ");
                                                o.append(min);
                                                o01Var22.d(o.toString());
                                                z01Var22.g = min;
                                                z01Var22.e = z01.m(min);
                                            } else if (!z01Var22.F && j2 < j3 - 30000) {
                                                StringBuilder o2 = qm8.o(j2, "edge ", " behind the buffer at ");
                                                o2.append(z01Var22.f);
                                                o2.append(": a new timeline, starting at ");
                                                o2.append(min);
                                                o01Var22.d(o2.toString());
                                                z01Var22.e(true);
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj = arrayList.get(i3);
                                                    i3++;
                                                    z01Var22.f((u01) obj);
                                                }
                                                arrayList.clear();
                                                z01Var22.h = false;
                                                z01Var22.g = min;
                                                z01Var22.e = z01.m(min);
                                            } else if (min <= j3) {
                                                z01Var22.e = Math.max(z01Var22.e, z01Var22.b());
                                                StringBuilder o3 = qm8.o(j2, "edge ", ", anchor ");
                                                o3.append(min);
                                                o3.append(" inside the buffer, continuing at ");
                                                o3.append(z01Var22.e);
                                                o01Var22.d(o3.toString());
                                            } else {
                                                StringBuilder o4 = qm8.o(j2, "edge ", ", jumping to ");
                                                o4.append(min);
                                                o01Var22.d(o4.toString());
                                                z01Var22.e(true);
                                                int size2 = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size2) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    z01Var22.f((u01) obj2);
                                                }
                                                arrayList.clear();
                                                z01Var22.h = false;
                                                z01Var22.g = min;
                                                z01Var22.e = z01.m(min);
                                            }
                                            z01Var22.w();
                                            break;
                                        } else {
                                            z01.d(z01Var22.m);
                                            z01Var22.m = o01Var22.j(new i01(z01Var22, b3), 1000L);
                                            break;
                                        }
                                    } else {
                                        z01.d(z01Var22.m);
                                        z01Var22.m = o01Var22.j(new i01(z01Var22, b3), 1000L);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (i22 == z01Var22.b) {
                                    z01Var22.s = false;
                                    if (z01Var22.c == 2 && j2 > 0) {
                                        z01Var22.j = j2;
                                        z01Var22.k = z01Var22.a.h();
                                        z01Var22.E();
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
