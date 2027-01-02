// default package

import android.graphics.Typeface;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ia6 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ia6(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare;
        int i;
        int i2;
        switch (this.a) {
            case 4:
                wcc wccVar = (wcc) obj;
                wcc wccVar2 = (wcc) obj2;
                int i3 = wccVar.offset;
                int i4 = wccVar2.offset;
                if (i3 == i4) {
                    break;
                } else {
                    break;
                }
            case 6:
                long j = yhf.h(((Integer) obj).intValue()).c0;
                long j2 = yhf.h(((Integer) obj2).intValue()).c0;
                if (j <= j2) {
                    if (j < j2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 7:
                uj5 uj5Var = (uj5) obj;
                uj5 uj5Var2 = (uj5) obj2;
                int compare2 = Integer.compare(uj5Var.b, uj5Var2.b);
                if (compare2 == 0) {
                    break;
                }
                break;
            case 8:
                n57 n57Var = (n57) obj;
                n57 n57Var2 = (n57) obj2;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                int j1 = n57Var.j1();
                int j12 = n57Var2.j1();
                long j3 = n57Var.k.grouped_id;
                long j4 = n57Var2.k.grouped_id;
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
                int i5 = ((wcc) obj).offset;
                int i6 = ((wcc) obj2).offset;
                if (i5 <= i6) {
                    if (i5 < i6) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 10:
                double d = ((z1d) obj).rating;
                double d2 = ((z1d) obj2).rating;
                if (d <= d2) {
                    if (d < d2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 11:
                double d3 = ((z1d) obj).rating;
                double d4 = ((z1d) obj2).rating;
                if (d3 <= d4) {
                    if (d3 < d4) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 12:
                double d5 = ((z1d) obj).rating;
                double d6 = ((z1d) obj2).rating;
                if (d5 <= d6) {
                    if (d5 < d6) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 13:
                int i7 = ((wcc) obj).offset;
                int i8 = ((wcc) obj2).offset;
                if (i7 <= i8) {
                    if (i7 < i8) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 16:
                int i9 = ((wcc) obj).offset;
                int i10 = ((wcc) obj2).offset;
                if (i9 <= i10) {
                    if (i9 < i10) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 20:
                e2d e2dVar = (e2d) obj;
                e2d e2dVar2 = (e2d) obj2;
                int Z1 = rd7.Z1(e2dVar);
                int Z12 = rd7.Z1(e2dVar2);
                if (Z1 == Z12) {
                    if (Z1 != 0) {
                        if (Z1 != 1) {
                            if (Z1 == 2) {
                                long W1 = rd7.W1(e2dVar);
                                long W12 = rd7.W1(e2dVar2);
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
                n57 n57Var3 = (n57) obj;
                n57 n57Var4 = (n57) obj2;
                if (n57Var3.k.date != n57Var4.k.date || n57Var3.j1() < 0 || n57Var4.j1() < 0) {
                    i = n57Var4.k.date;
                    i2 = n57Var3.k.date;
                } else {
                    i = n57Var4.j1();
                    i2 = n57Var3.j1();
                }
                break;
            case 24:
                atc atcVar = (atc) obj;
                atc atcVar2 = (atc) obj2;
                int i11 = atcVar.count;
                int i12 = atcVar2.count;
                if (i11 != i12) {
                    break;
                } else {
                    break;
                }
            case 25:
                atc atcVar3 = (atc) obj;
                atc atcVar4 = (atc) obj2;
                int i13 = atcVar3.count;
                int i14 = atcVar4.count;
                if (i13 != i14) {
                    break;
                } else {
                    break;
                }
            case 26:
                int i15 = ((xc7) obj).f;
                int i16 = ((xc7) obj2).f;
                if (i15 <= i16) {
                    if (i15 < i16) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 27:
                k8d k8dVar = (k8d) obj;
                k8d k8dVar2 = (k8d) obj2;
                break;
        }
        return pm.A(((k8d) obj).pts, ((k8d) obj2).pts);
    }

    public /* synthetic */ ia6(fq7 fq7Var, byte b) {
        this.a = b;
    }
}
