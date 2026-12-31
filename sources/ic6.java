// default package

import android.graphics.Typeface;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ic6 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ic6(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare;
        int i;
        int i2;
        switch (this.a) {
            case 4:
                fec fecVar = (fec) obj;
                fec fecVar2 = (fec) obj2;
                int i3 = fecVar.offset;
                int i4 = fecVar2.offset;
                if (i3 == i4) {
                    break;
                } else {
                    break;
                }
            case 6:
                long j = zhf.h(((Integer) obj).intValue()).c0;
                long j2 = zhf.h(((Integer) obj2).intValue()).c0;
                if (j <= j2) {
                    if (j < j2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 7:
                sl5 sl5Var = (sl5) obj;
                sl5 sl5Var2 = (sl5) obj2;
                int compare2 = Integer.compare(sl5Var.b, sl5Var2.b);
                if (compare2 == 0) {
                    break;
                }
                break;
            case 8:
                z77 z77Var = (z77) obj;
                z77 z77Var2 = (z77) obj2;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                int j1 = z77Var.j1();
                int j12 = z77Var2.j1();
                long j3 = z77Var.k.grouped_id;
                long j4 = z77Var2.k.grouped_id;
                if (j1 >= 0 || j12 >= 0) {
                    if (j3 == 0 || j3 != j4) {
                        break;
                    } else {
                        compare = Integer.compare(j12, j1);
                    }
                } else if (j3 == 0 || j3 != j4) {
                    break;
                } else {
                    compare = Integer.compare(j1, j12);
                }
                break;
            case 9:
                int i5 = ((fec) obj).offset;
                int i6 = ((fec) obj2).offset;
                if (i5 <= i6) {
                    if (i5 < i6) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 10:
                double d = ((v1d) obj).rating;
                double d2 = ((v1d) obj2).rating;
                if (d <= d2) {
                    if (d < d2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 11:
                double d3 = ((v1d) obj).rating;
                double d4 = ((v1d) obj2).rating;
                if (d3 <= d4) {
                    if (d3 < d4) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 12:
                double d5 = ((v1d) obj).rating;
                double d6 = ((v1d) obj2).rating;
                if (d5 <= d6) {
                    if (d5 < d6) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 13:
                int i7 = ((fec) obj).offset;
                int i8 = ((fec) obj2).offset;
                if (i7 <= i8) {
                    if (i7 < i8) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 16:
                int i9 = ((fec) obj).offset;
                int i10 = ((fec) obj2).offset;
                if (i9 <= i10) {
                    if (i9 < i10) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 20:
                a2d a2dVar = (a2d) obj;
                a2d a2dVar2 = (a2d) obj2;
                int Z1 = gg7.Z1(a2dVar);
                int Z12 = gg7.Z1(a2dVar2);
                if (Z1 == Z12) {
                    if (Z1 != 0) {
                        if (Z1 != 1) {
                            if (Z1 == 2) {
                                long W1 = gg7.W1(a2dVar);
                                long W12 = gg7.W1(a2dVar2);
                                if (W1 != W12) {
                                    Typeface typeface = pm.a;
                                    if (W1 != W12) {
                                        if (W1 <= W12) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 22:
                z77 z77Var3 = (z77) obj;
                z77 z77Var4 = (z77) obj2;
                if (z77Var3.k.date != z77Var4.k.date || z77Var3.j1() < 0 || z77Var4.j1() < 0) {
                    i = z77Var4.k.date;
                    i2 = z77Var3.k.date;
                } else {
                    i = z77Var4.j1();
                    i2 = z77Var3.j1();
                }
                break;
            case 24:
                dtc dtcVar = (dtc) obj;
                dtc dtcVar2 = (dtc) obj2;
                int i11 = dtcVar.count;
                int i12 = dtcVar2.count;
                if (i11 != i12) {
                    break;
                } else {
                    break;
                }
            case 25:
                dtc dtcVar3 = (dtc) obj;
                dtc dtcVar4 = (dtc) obj2;
                int i13 = dtcVar3.count;
                int i14 = dtcVar4.count;
                if (i13 != i14) {
                    break;
                } else {
                    break;
                }
            case 26:
                int i15 = ((mf7) obj).f;
                int i16 = ((mf7) obj2).f;
                if (i15 <= i16) {
                    if (i15 < i16) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 27:
                g8d g8dVar = (g8d) obj;
                g8d g8dVar2 = (g8d) obj2;
                break;
        }
        return pm.A(((g8d) obj).pts, ((g8d) obj2).pts);
    }

    public /* synthetic */ ic6(ss7 ss7Var, byte b) {
        this.a = b;
    }
}
