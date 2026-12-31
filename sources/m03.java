// default package

import android.view.MenuItem;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class m03 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ m03(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        g08 g08Var;
        g08 a;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = n03.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                ks3 ks3Var = (ks3) obj;
                ks3 ks3Var2 = (ks3) obj2;
                int x = ls3.x(8);
                int i = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = ks3Var.a;
                    jArr = ks3Var.b;
                    if (i < iArr.length) {
                        int i2 = iArr[i];
                        z = z;
                        if ((i2 & 4) != 0) {
                            z = true;
                        }
                        z2 = z2;
                        if ((i2 & 8) != 0) {
                            z2 = true;
                        }
                        if (!z || !z2) {
                            i++;
                            z = z;
                            z2 = z2;
                        }
                    }
                }
                int i3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    int[] iArr2 = ks3Var2.a;
                    jArr2 = ks3Var2.b;
                    if (i3 < iArr2.length) {
                        int i4 = iArr2[i3];
                        z3 = z3;
                        if ((i4 & 4) != 0) {
                            z3 = true;
                        }
                        z4 = z4;
                        if ((i4 & 8) != 0) {
                            z4 = true;
                        }
                        if (!z3 || !z4) {
                            i3++;
                            z3 = z3;
                            z4 = z4;
                        }
                    }
                }
                long j = (z ? jArr[1] : 0L) + (z2 ? jArr[x] : 0L) + (ks3Var.e ? 1L : 0L);
                long j2 = (z3 ? jArr2[1] : 0L) + (z4 ? jArr2[x] : 0L) + (ks3Var2.e ? 1L : 0L);
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 3:
                return Long.compare(((j93) obj2).c, ((j93) obj).c);
            case 4:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() != -1) {
                    return num.intValue() - num2.intValue();
                }
                return 1;
            case 5:
                return Integer.compare(((ie3) ((List) obj).get(0)).f, ((ie3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b2 = 9;
                byte b3 = 10;
                return up2.g(pe3.c((pe3) Collections.max(list, new m03(b2)), (pe3) Collections.max(list2, new m03(b2)))).a(list.size(), list2.size()).c((pe3) Collections.max(list, new m03(b3)), (pe3) Collections.max(list2, new m03(b3)), new m03(b3)).f();
            case 7:
                return ((he3) Collections.max((List) obj)).compareTo((he3) Collections.max((List) obj2));
            case 8:
                return ((me3) ((List) obj).get(0)).compareTo((me3) ((List) obj2).get(0));
            case 9:
                return pe3.c((pe3) obj, (pe3) obj2);
            case 10:
                pe3 pe3Var = (pe3) obj;
                pe3 pe3Var2 = (pe3) obj2;
                boolean z5 = pe3Var.e;
                int i5 = pe3Var.s;
                if (z5 && pe3Var.n) {
                    a = qe3.l;
                    g08Var = a;
                } else {
                    g08 g08Var2 = qe3.l;
                    g08Var = g08Var2;
                    a = g08Var2.a();
                }
                boolean z6 = pe3Var.f.F;
                wp2 wp2Var = wp2.a;
                if (z6) {
                    wp2Var = wp2Var.c(Integer.valueOf(i5), Integer.valueOf(pe3Var2.s), g08Var.a());
                }
                wp2 c = wp2Var.d(pe3Var.S, pe3Var2.S).c(Integer.valueOf(pe3Var.w), Integer.valueOf(pe3Var2.w), a);
                if (pe3Var.O && pe3Var.Q) {
                    c = c.a(pe3Var.R, pe3Var2.R);
                }
                return c.d(pe3Var.P, pe3Var2.P).c(Integer.valueOf(i5), Integer.valueOf(pe3Var2.s), a).f();
            case 11:
                return ((ii3) obj2).b - ((ii3) obj).b;
            case 12:
                long j3 = zhf.h(((Integer) obj).intValue()).c0;
                long j4 = zhf.h(((Integer) obj2).intValue()).c0;
                if (j3 <= j4) {
                    return j3 < j4 ? -1 : 0;
                }
                return 1;
            case 13:
                int i6 = ((hn3) obj).b;
                int i7 = ((hn3) obj2).b;
                if (i6 >= i7) {
                    return i6 > i7 ? -1 : 0;
                }
                return 1;
            case 14:
                HashMap hashMap = wx3.h;
                Integer num3 = (Integer) hashMap.get((String) obj);
                Integer num4 = (Integer) hashMap.get((String) obj2);
                if (num3 == null) {
                    num3 = r5;
                }
                r5 = num4 != null ? num4 : 0;
                if (num3.intValue() > r5.intValue()) {
                    return -1;
                }
                return num3.intValue() >= r5.intValue() ? 0 : 1;
            case 15:
                p99 p99Var = (p99) obj2;
                String str = ((p99) obj).f;
                int i8 = (str == null || !str.equals("❤")) ? 0 : -1;
                String str2 = p99Var.f;
                return i8 - ((str2 == null || !str2.equals("❤")) ? 0 : -1);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                long j5 = ((ud4) obj).a;
                long j6 = ((ud4) obj2).a;
                if (j5 <= j6) {
                    return j5 < j6 ? -1 : 0;
                }
                return 1;
            case 18:
                return Long.compare(((ud4) obj).a, ((ud4) obj2).a);
            case 19:
                return ((MenuItem) obj).getOrder() - ((MenuItem) obj2).getOrder();
            case 20:
                List list3 = so4.r;
                return (list3.contains(Integer.valueOf(((MenuItem) obj).getItemId())) ? 1 : 0) - (list3.contains(Integer.valueOf(((MenuItem) obj2).getItemId())) ? 1 : 0);
            case 21:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i9 = 0; i9 < bArr.length; i9++) {
                    byte b4 = bArr[i9];
                    byte b5 = bArr2[i9];
                    if (b4 != b5) {
                        return b4 - b5;
                    }
                }
                return 0;
            case 22:
                return zv4.a((zv4) obj, (zv4) obj2);
            case 23:
                return Long.compare(((zv4) obj).b(), ((zv4) obj2).b());
            case 24:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                return compare == 0 ? Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue()) : compare;
            case 25:
                return Integer.compare(((u75) obj2).b, ((u75) obj).b);
            case 26:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 27:
                return ((ik5) obj).a.compareTo(((ik5) obj2).a);
            case 28:
                int i10 = ((rv2) obj).l;
                int i11 = ((rv2) obj2).l;
                if (i10 > i11) {
                    return -1;
                }
                return i10 >= i11 ? 0 : 1;
            default:
                return Float.compare(((q26) obj2).b, ((q26) obj).b);
        }
    }
}
