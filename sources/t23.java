// default package

import android.view.MenuItem;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class t23 implements Comparator {
    public final /* synthetic */ byte a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        h48 h48Var;
        h48 a;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = u23.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                nt3 nt3Var = (nt3) obj;
                nt3 nt3Var2 = (nt3) obj2;
                int x = ot3.x(8);
                int i3 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = nt3Var.a;
                    jArr = nt3Var.b;
                    if (i3 < iArr.length) {
                        int i4 = iArr[i3];
                        z = z;
                        if ((i4 & 4) != 0) {
                            z = true;
                        }
                        z2 = z2;
                        if ((i4 & 8) != 0) {
                            z2 = true;
                        }
                        if (!z || !z2) {
                            i3++;
                            z = z;
                            z2 = z2;
                        }
                    }
                }
                int i5 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    int[] iArr2 = nt3Var2.a;
                    jArr2 = nt3Var2.b;
                    if (i5 < iArr2.length) {
                        int i6 = iArr2[i5];
                        z3 = z3;
                        if ((i6 & 4) != 0) {
                            z3 = true;
                        }
                        z4 = z4;
                        if ((i6 & 8) != 0) {
                            z4 = true;
                        }
                        if (!z3 || !z4) {
                            i5++;
                            z3 = z3;
                            z4 = z4;
                        }
                    }
                }
                long j = (z ? jArr[1] : 0L) + (z2 ? jArr[x] : 0L) + (nt3Var.e ? 1L : 0L);
                long j2 = (z3 ? jArr2[1] : 0L) + (z4 ? jArr2[x] : 0L) + (nt3Var2.e ? 1L : 0L);
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 3:
                return Long.compare(((mb3) obj2).c, ((mb3) obj).c);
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
                return Integer.compare(((wf3) ((List) obj).get(0)).f, ((wf3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b2 = 9;
                byte b3 = 10;
                return wr2.f(dg3.c((dg3) Collections.max(list, new t23(b2)), (dg3) Collections.max(list2, new t23(b2)))).a(list.size(), list2.size()).b((dg3) Collections.max(list, new t23(b3)), (dg3) Collections.max(list2, new t23(b3)), new t23(b3)).e();
            case 7:
                return ((vf3) Collections.max((List) obj)).compareTo((vf3) Collections.max((List) obj2));
            case 8:
                return ((ag3) ((List) obj).get(0)).compareTo((ag3) ((List) obj2).get(0));
            case 9:
                return dg3.c((dg3) obj, (dg3) obj2);
            case 10:
                dg3 dg3Var = (dg3) obj;
                dg3 dg3Var2 = (dg3) obj2;
                boolean z5 = dg3Var.e;
                int i7 = dg3Var.s;
                if (z5 && dg3Var.n) {
                    a = eg3.l;
                    h48Var = a;
                } else {
                    h48 h48Var2 = eg3.l;
                    h48Var = h48Var2;
                    a = h48Var2.a();
                }
                boolean z6 = dg3Var.f.F;
                yr2 yr2Var = yr2.a;
                if (z6) {
                    yr2Var = yr2Var.b(Integer.valueOf(i7), Integer.valueOf(dg3Var2.s), h48Var.a());
                }
                yr2 b4 = yr2Var.c(dg3Var.P, dg3Var2.P).b(Integer.valueOf(dg3Var.w), Integer.valueOf(dg3Var2.w), a);
                if (dg3Var.L && dg3Var.N) {
                    b4 = b4.a(dg3Var.O, dg3Var2.O);
                }
                return b4.c(dg3Var.M, dg3Var2.M).b(Integer.valueOf(i7), Integer.valueOf(dg3Var2.s), a).e();
            case 11:
                i = ((jj3) obj2).b;
                i2 = ((jj3) obj).b;
                break;
            case 12:
                long j3 = znc.h(((Integer) obj).intValue()).Z;
                long j4 = znc.h(((Integer) obj2).intValue()).Z;
                if (j3 <= j4) {
                    return j3 < j4 ? -1 : 0;
                }
                return 1;
            case 13:
                int i8 = ((lo3) obj).b;
                int i9 = ((lo3) obj2).b;
                if (i8 >= i9) {
                    return i8 > i9 ? -1 : 0;
                }
                return 1;
            case 14:
                HashMap hashMap = sy3.h;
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
                vf9 vf9Var = (vf9) obj2;
                String str = ((vf9) obj).f;
                int i10 = (str == null || !str.equals("❤")) ? 0 : -1;
                String str2 = vf9Var.f;
                return i10 - ((str2 == null || !str2.equals("❤")) ? 0 : -1);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                long j5 = ((cf4) obj).a;
                long j6 = ((cf4) obj2).a;
                if (j5 <= j6) {
                    return j5 < j6 ? -1 : 0;
                }
                return 1;
            case 18:
                return ((MenuItem) obj).getOrder() - ((MenuItem) obj2).getOrder();
            case 19:
                List list3 = iq4.r;
                return (list3.contains(Integer.valueOf(((MenuItem) obj).getItemId())) ? 1 : 0) - (list3.contains(Integer.valueOf(((MenuItem) obj2).getItemId())) ? 1 : 0);
            case 20:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i11 = 0; i11 < bArr.length; i11++) {
                    byte b5 = bArr[i11];
                    byte b6 = bArr2[i11];
                    if (b5 != b6) {
                        return b5 - b6;
                    }
                }
                return 0;
            case 21:
                return sx4.a((sx4) obj, (sx4) obj2);
            case 22:
                return Long.compare(((sx4) obj).b(), ((sx4) obj2).b());
            case 23:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                return compare == 0 ? Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue()) : compare;
            case 24:
                return Integer.compare(((i95) obj2).b, ((i95) obj).b);
            case 25:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 26:
                return ((un5) obj).a.compareTo(((un5) obj2).a);
            case 27:
                int i12 = ((vx2) obj).l;
                int i13 = ((vx2) obj2).l;
                if (i12 > i13) {
                    return -1;
                }
                return i12 >= i13 ? 0 : 1;
            case 28:
                i = ((vg6) obj2).c;
                i2 = ((vg6) obj).c;
                break;
            default:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
        }
        return i - i2;
    }

    public /* synthetic */ t23(byte b) {
        this.a = b;
    }
}
