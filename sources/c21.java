// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class c21 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w21 b;
    public final /* synthetic */ int c;

    public /* synthetic */ c21(w21 w21Var, int i, byte b) {
        this.a = b;
        this.b = w21Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final w21 w21Var = this.b;
                l21 l21Var = w21Var.a;
                final byte b = 1;
                final int i = this.c;
                l21Var.j(new Runnable() { // from class: e21
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        int i2 = i;
                        w21 w21Var2 = w21Var;
                        byte b3 = 0;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = w21Var2.P;
                                l21 l21Var2 = w21Var2.a;
                                if (i2 == w21Var2.b && w21Var2.c == 1) {
                                    if (j2 > 0) {
                                        w21Var2.j = j2;
                                        w21Var2.k = l21Var2.h();
                                        long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(w21Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                        if (min > 0) {
                                            w21Var2.c = (byte) 2;
                                            long j3 = w21Var2.f;
                                            if (j3 < 0) {
                                                StringBuilder o = j19.o(j2, "edge ", ", starting at ");
                                                o.append(min);
                                                l21Var2.a(o.toString());
                                                w21Var2.g = min;
                                                w21Var2.e = w21.m(min);
                                            } else if (!w21Var2.F && j2 < j3 - 30000) {
                                                StringBuilder o2 = j19.o(j2, "edge ", " behind the buffer at ");
                                                o2.append(w21Var2.f);
                                                o2.append(": a new timeline, starting at ");
                                                o2.append(min);
                                                l21Var2.a(o2.toString());
                                                w21Var2.e(true);
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj = arrayList.get(i3);
                                                    i3++;
                                                    w21Var2.f((r21) obj);
                                                }
                                                arrayList.clear();
                                                w21Var2.h = false;
                                                w21Var2.g = min;
                                                w21Var2.e = w21.m(min);
                                            } else if (min <= j3) {
                                                w21Var2.e = Math.max(w21Var2.e, w21Var2.b());
                                                StringBuilder o3 = j19.o(j2, "edge ", ", anchor ");
                                                o3.append(min);
                                                o3.append(" inside the buffer, continuing at ");
                                                o3.append(w21Var2.e);
                                                l21Var2.a(o3.toString());
                                            } else {
                                                StringBuilder o4 = j19.o(j2, "edge ", ", jumping to ");
                                                o4.append(min);
                                                l21Var2.a(o4.toString());
                                                w21Var2.e(true);
                                                int size2 = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size2) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    w21Var2.f((r21) obj2);
                                                }
                                                arrayList.clear();
                                                w21Var2.h = false;
                                                w21Var2.g = min;
                                                w21Var2.e = w21.m(min);
                                            }
                                            w21Var2.w();
                                            break;
                                        } else {
                                            w21.d(w21Var2.m);
                                            w21Var2.m = l21Var2.j(new f21(w21Var2, b3), 1000L);
                                            break;
                                        }
                                    } else {
                                        w21.d(w21Var2.m);
                                        w21Var2.m = l21Var2.j(new f21(w21Var2, b3), 1000L);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (i2 == w21Var2.b) {
                                    w21Var2.s = false;
                                    if (w21Var2.c == 2 && j2 > 0) {
                                        w21Var2.j = j2;
                                        w21Var2.k = w21Var2.a.h();
                                        w21Var2.E();
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                }, 0L);
                break;
            default:
                final w21 w21Var2 = this.b;
                l21 l21Var2 = w21Var2.a;
                final byte b2 = 0;
                final int i2 = this.c;
                l21Var2.j(new Runnable() { // from class: e21
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j2 = j;
                        int i22 = i2;
                        w21 w21Var22 = w21Var2;
                        byte b3 = 0;
                        switch (b22) {
                            case 0:
                                ArrayList arrayList = w21Var22.P;
                                l21 l21Var22 = w21Var22.a;
                                if (i22 == w21Var22.b && w21Var22.c == 1) {
                                    if (j2 > 0) {
                                        w21Var22.j = j2;
                                        w21Var22.k = l21Var22.h();
                                        long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(w21Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                        if (min > 0) {
                                            w21Var22.c = (byte) 2;
                                            long j3 = w21Var22.f;
                                            if (j3 < 0) {
                                                StringBuilder o = j19.o(j2, "edge ", ", starting at ");
                                                o.append(min);
                                                l21Var22.a(o.toString());
                                                w21Var22.g = min;
                                                w21Var22.e = w21.m(min);
                                            } else if (!w21Var22.F && j2 < j3 - 30000) {
                                                StringBuilder o2 = j19.o(j2, "edge ", " behind the buffer at ");
                                                o2.append(w21Var22.f);
                                                o2.append(": a new timeline, starting at ");
                                                o2.append(min);
                                                l21Var22.a(o2.toString());
                                                w21Var22.e(true);
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj = arrayList.get(i3);
                                                    i3++;
                                                    w21Var22.f((r21) obj);
                                                }
                                                arrayList.clear();
                                                w21Var22.h = false;
                                                w21Var22.g = min;
                                                w21Var22.e = w21.m(min);
                                            } else if (min <= j3) {
                                                w21Var22.e = Math.max(w21Var22.e, w21Var22.b());
                                                StringBuilder o3 = j19.o(j2, "edge ", ", anchor ");
                                                o3.append(min);
                                                o3.append(" inside the buffer, continuing at ");
                                                o3.append(w21Var22.e);
                                                l21Var22.a(o3.toString());
                                            } else {
                                                StringBuilder o4 = j19.o(j2, "edge ", ", jumping to ");
                                                o4.append(min);
                                                l21Var22.a(o4.toString());
                                                w21Var22.e(true);
                                                int size2 = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size2) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    w21Var22.f((r21) obj2);
                                                }
                                                arrayList.clear();
                                                w21Var22.h = false;
                                                w21Var22.g = min;
                                                w21Var22.e = w21.m(min);
                                            }
                                            w21Var22.w();
                                            break;
                                        } else {
                                            w21.d(w21Var22.m);
                                            w21Var22.m = l21Var22.j(new f21(w21Var22, b3), 1000L);
                                            break;
                                        }
                                    } else {
                                        w21.d(w21Var22.m);
                                        w21Var22.m = l21Var22.j(new f21(w21Var22, b3), 1000L);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (i22 == w21Var22.b) {
                                    w21Var22.s = false;
                                    if (w21Var22.c == 2 && j2 > 0) {
                                        w21Var22.j = j2;
                                        w21Var22.k = w21Var22.a.h();
                                        w21Var22.E();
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
