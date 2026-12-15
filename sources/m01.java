// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class m01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g11 b;
    public final /* synthetic */ int c;

    public /* synthetic */ m01(g11 g11Var, int i, byte b) {
        this.a = b;
        this.b = g11Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final g11 g11Var = this.b;
                v01 v01Var = g11Var.a;
                final byte b = 1;
                final int i = this.c;
                v01Var.j(new Runnable() { // from class: o01
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        int i2 = i;
                        g11 g11Var2 = g11Var;
                        byte b3 = 0;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = g11Var2.P;
                                v01 v01Var2 = g11Var2.a;
                                if (i2 == g11Var2.b && g11Var2.c == 1) {
                                    if (j2 > 0) {
                                        g11Var2.j = j2;
                                        g11Var2.k = v01Var2.h();
                                        long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(g11Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                        if (min > 0) {
                                            g11Var2.c = (byte) 2;
                                            long j3 = g11Var2.f;
                                            if (j3 < 0) {
                                                StringBuilder o = ft8.o(j2, "edge ", ", starting at ");
                                                o.append(min);
                                                v01Var2.a(o.toString());
                                                g11Var2.g = min;
                                                g11Var2.e = g11.m(min);
                                            } else if (!g11Var2.F && j2 < j3 - 30000) {
                                                StringBuilder o2 = ft8.o(j2, "edge ", " behind the buffer at ");
                                                o2.append(g11Var2.f);
                                                o2.append(": a new timeline, starting at ");
                                                o2.append(min);
                                                v01Var2.a(o2.toString());
                                                g11Var2.e(true);
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj = arrayList.get(i3);
                                                    i3++;
                                                    g11Var2.f((b11) obj);
                                                }
                                                arrayList.clear();
                                                g11Var2.h = false;
                                                g11Var2.g = min;
                                                g11Var2.e = g11.m(min);
                                            } else if (min <= j3) {
                                                g11Var2.e = Math.max(g11Var2.e, g11Var2.b());
                                                StringBuilder o3 = ft8.o(j2, "edge ", ", anchor ");
                                                o3.append(min);
                                                o3.append(" inside the buffer, continuing at ");
                                                o3.append(g11Var2.e);
                                                v01Var2.a(o3.toString());
                                            } else {
                                                StringBuilder o4 = ft8.o(j2, "edge ", ", jumping to ");
                                                o4.append(min);
                                                v01Var2.a(o4.toString());
                                                g11Var2.e(true);
                                                int size2 = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size2) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    g11Var2.f((b11) obj2);
                                                }
                                                arrayList.clear();
                                                g11Var2.h = false;
                                                g11Var2.g = min;
                                                g11Var2.e = g11.m(min);
                                            }
                                            g11Var2.w();
                                            break;
                                        } else {
                                            g11.d(g11Var2.m);
                                            g11Var2.m = v01Var2.j(new p01(g11Var2, b3), 1000L);
                                            break;
                                        }
                                    } else {
                                        g11.d(g11Var2.m);
                                        g11Var2.m = v01Var2.j(new p01(g11Var2, b3), 1000L);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (i2 == g11Var2.b) {
                                    g11Var2.s = false;
                                    if (g11Var2.c == 2 && j2 > 0) {
                                        g11Var2.j = j2;
                                        g11Var2.k = g11Var2.a.h();
                                        g11Var2.E();
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                }, 0L);
                break;
            default:
                final g11 g11Var2 = this.b;
                v01 v01Var2 = g11Var2.a;
                final byte b2 = 0;
                final int i2 = this.c;
                v01Var2.j(new Runnable() { // from class: o01
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j2 = j;
                        int i22 = i2;
                        g11 g11Var22 = g11Var2;
                        byte b3 = 0;
                        switch (b22) {
                            case 0:
                                ArrayList arrayList = g11Var22.P;
                                v01 v01Var22 = g11Var22.a;
                                if (i22 == g11Var22.b && g11Var22.c == 1) {
                                    if (j2 > 0) {
                                        g11Var22.j = j2;
                                        g11Var22.k = v01Var22.h();
                                        long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(g11Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                        if (min > 0) {
                                            g11Var22.c = (byte) 2;
                                            long j3 = g11Var22.f;
                                            if (j3 < 0) {
                                                StringBuilder o = ft8.o(j2, "edge ", ", starting at ");
                                                o.append(min);
                                                v01Var22.a(o.toString());
                                                g11Var22.g = min;
                                                g11Var22.e = g11.m(min);
                                            } else if (!g11Var22.F && j2 < j3 - 30000) {
                                                StringBuilder o2 = ft8.o(j2, "edge ", " behind the buffer at ");
                                                o2.append(g11Var22.f);
                                                o2.append(": a new timeline, starting at ");
                                                o2.append(min);
                                                v01Var22.a(o2.toString());
                                                g11Var22.e(true);
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj = arrayList.get(i3);
                                                    i3++;
                                                    g11Var22.f((b11) obj);
                                                }
                                                arrayList.clear();
                                                g11Var22.h = false;
                                                g11Var22.g = min;
                                                g11Var22.e = g11.m(min);
                                            } else if (min <= j3) {
                                                g11Var22.e = Math.max(g11Var22.e, g11Var22.b());
                                                StringBuilder o3 = ft8.o(j2, "edge ", ", anchor ");
                                                o3.append(min);
                                                o3.append(" inside the buffer, continuing at ");
                                                o3.append(g11Var22.e);
                                                v01Var22.a(o3.toString());
                                            } else {
                                                StringBuilder o4 = ft8.o(j2, "edge ", ", jumping to ");
                                                o4.append(min);
                                                v01Var22.a(o4.toString());
                                                g11Var22.e(true);
                                                int size2 = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size2) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    g11Var22.f((b11) obj2);
                                                }
                                                arrayList.clear();
                                                g11Var22.h = false;
                                                g11Var22.g = min;
                                                g11Var22.e = g11.m(min);
                                            }
                                            g11Var22.w();
                                            break;
                                        } else {
                                            g11.d(g11Var22.m);
                                            g11Var22.m = v01Var22.j(new p01(g11Var22, b3), 1000L);
                                            break;
                                        }
                                    } else {
                                        g11.d(g11Var22.m);
                                        g11Var22.m = v01Var22.j(new p01(g11Var22, b3), 1000L);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (i22 == g11Var22.b) {
                                    g11Var22.s = false;
                                    if (g11Var22.c == 2 && j2 > 0) {
                                        g11Var22.j = j2;
                                        g11Var22.k = g11Var22.a.h();
                                        g11Var22.E();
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
