// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class v11 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p21 b;
    public final /* synthetic */ int c;

    public /* synthetic */ v11(p21 p21Var, int i, byte b) {
        this.a = b;
        this.b = p21Var;
        this.c = i;
    }

    public final void a(final long j) {
        switch (this.a) {
            case 0:
                final p21 p21Var = this.b;
                e21 e21Var = p21Var.a;
                final byte b = 1;
                final int i = this.c;
                e21Var.j(new Runnable() { // from class: x11
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        int i2 = i;
                        p21 p21Var2 = p21Var;
                        byte b3 = 0;
                        switch (b2) {
                            case 0:
                                ArrayList arrayList = p21Var2.P;
                                e21 e21Var2 = p21Var2.a;
                                if (i2 == p21Var2.b && p21Var2.c == 1) {
                                    if (j2 > 0) {
                                        p21Var2.j = j2;
                                        p21Var2.k = e21Var2.h();
                                        long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(p21Var2.i * 1000, 1000L) + 3000)), j2 - 1000);
                                        if (min > 0) {
                                            p21Var2.c = (byte) 2;
                                            long j3 = p21Var2.f;
                                            if (j3 < 0) {
                                                StringBuilder o = g09.o(j2, "edge ", ", starting at ");
                                                o.append(min);
                                                e21Var2.a(o.toString());
                                                p21Var2.g = min;
                                                p21Var2.e = p21.m(min);
                                            } else if (!p21Var2.F && j2 < j3 - 30000) {
                                                StringBuilder o2 = g09.o(j2, "edge ", " behind the buffer at ");
                                                o2.append(p21Var2.f);
                                                o2.append(": a new timeline, starting at ");
                                                o2.append(min);
                                                e21Var2.a(o2.toString());
                                                p21Var2.e(true);
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj = arrayList.get(i3);
                                                    i3++;
                                                    p21Var2.f((k21) obj);
                                                }
                                                arrayList.clear();
                                                p21Var2.h = false;
                                                p21Var2.g = min;
                                                p21Var2.e = p21.m(min);
                                            } else if (min <= j3) {
                                                p21Var2.e = Math.max(p21Var2.e, p21Var2.b());
                                                StringBuilder o3 = g09.o(j2, "edge ", ", anchor ");
                                                o3.append(min);
                                                o3.append(" inside the buffer, continuing at ");
                                                o3.append(p21Var2.e);
                                                e21Var2.a(o3.toString());
                                            } else {
                                                StringBuilder o4 = g09.o(j2, "edge ", ", jumping to ");
                                                o4.append(min);
                                                e21Var2.a(o4.toString());
                                                p21Var2.e(true);
                                                int size2 = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size2) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    p21Var2.f((k21) obj2);
                                                }
                                                arrayList.clear();
                                                p21Var2.h = false;
                                                p21Var2.g = min;
                                                p21Var2.e = p21.m(min);
                                            }
                                            p21Var2.w();
                                            break;
                                        } else {
                                            p21.d(p21Var2.m);
                                            p21Var2.m = e21Var2.j(new y11(p21Var2, b3), 1000L);
                                            break;
                                        }
                                    } else {
                                        p21.d(p21Var2.m);
                                        p21Var2.m = e21Var2.j(new y11(p21Var2, b3), 1000L);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (i2 == p21Var2.b) {
                                    p21Var2.s = false;
                                    if (p21Var2.c == 2 && j2 > 0) {
                                        p21Var2.j = j2;
                                        p21Var2.k = p21Var2.a.h();
                                        p21Var2.E();
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                }, 0L);
                break;
            default:
                final p21 p21Var2 = this.b;
                e21 e21Var2 = p21Var2.a;
                final byte b2 = 0;
                final int i2 = this.c;
                e21Var2.j(new Runnable() { // from class: x11
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j2 = j;
                        int i22 = i2;
                        p21 p21Var22 = p21Var2;
                        byte b3 = 0;
                        switch (b22) {
                            case 0:
                                ArrayList arrayList = p21Var22.P;
                                e21 e21Var22 = p21Var22.a;
                                if (i22 == p21Var22.b && p21Var22.c == 1) {
                                    if (j2 > 0) {
                                        p21Var22.j = j2;
                                        p21Var22.k = e21Var22.h();
                                        long min = Math.min(Math.max(j2 - 30000, j2 - (Math.min(p21Var22.i * 1000, 1000L) + 3000)), j2 - 1000);
                                        if (min > 0) {
                                            p21Var22.c = (byte) 2;
                                            long j3 = p21Var22.f;
                                            if (j3 < 0) {
                                                StringBuilder o = g09.o(j2, "edge ", ", starting at ");
                                                o.append(min);
                                                e21Var22.a(o.toString());
                                                p21Var22.g = min;
                                                p21Var22.e = p21.m(min);
                                            } else if (!p21Var22.F && j2 < j3 - 30000) {
                                                StringBuilder o2 = g09.o(j2, "edge ", " behind the buffer at ");
                                                o2.append(p21Var22.f);
                                                o2.append(": a new timeline, starting at ");
                                                o2.append(min);
                                                e21Var22.a(o2.toString());
                                                p21Var22.e(true);
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj = arrayList.get(i3);
                                                    i3++;
                                                    p21Var22.f((k21) obj);
                                                }
                                                arrayList.clear();
                                                p21Var22.h = false;
                                                p21Var22.g = min;
                                                p21Var22.e = p21.m(min);
                                            } else if (min <= j3) {
                                                p21Var22.e = Math.max(p21Var22.e, p21Var22.b());
                                                StringBuilder o3 = g09.o(j2, "edge ", ", anchor ");
                                                o3.append(min);
                                                o3.append(" inside the buffer, continuing at ");
                                                o3.append(p21Var22.e);
                                                e21Var22.a(o3.toString());
                                            } else {
                                                StringBuilder o4 = g09.o(j2, "edge ", ", jumping to ");
                                                o4.append(min);
                                                e21Var22.a(o4.toString());
                                                p21Var22.e(true);
                                                int size2 = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size2) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    p21Var22.f((k21) obj2);
                                                }
                                                arrayList.clear();
                                                p21Var22.h = false;
                                                p21Var22.g = min;
                                                p21Var22.e = p21.m(min);
                                            }
                                            p21Var22.w();
                                            break;
                                        } else {
                                            p21.d(p21Var22.m);
                                            p21Var22.m = e21Var22.j(new y11(p21Var22, b3), 1000L);
                                            break;
                                        }
                                    } else {
                                        p21.d(p21Var22.m);
                                        p21Var22.m = e21Var22.j(new y11(p21Var22, b3), 1000L);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (i22 == p21Var22.b) {
                                    p21Var22.s = false;
                                    if (p21Var22.c == 2 && j2 > 0) {
                                        p21Var22.j = j2;
                                        p21Var22.k = p21Var22.a.h();
                                        p21Var22.E();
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
