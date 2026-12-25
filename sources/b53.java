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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class b53 implements Comparator {
    public final /* synthetic */ byte a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        x98 x98Var;
        x98 a;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = c53.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                fx3 fx3Var = (fx3) obj;
                fx3 fx3Var2 = (fx3) obj2;
                int x = gx3.x(8);
                int i3 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = fx3Var.a;
                    jArr = fx3Var.b;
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
                    int[] iArr2 = fx3Var2.a;
                    jArr2 = fx3Var2.b;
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
                long j = (z ? jArr[1] : 0L) + (z2 ? jArr[x] : 0L) + (fx3Var.e ? 1L : 0L);
                long j2 = (z3 ? jArr2[1] : 0L) + (z4 ? jArr2[x] : 0L) + (fx3Var2.e ? 1L : 0L);
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 3:
                return Long.compare(((zd3) obj2).c, ((zd3) obj).c);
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
                return Integer.compare(((aj3) ((List) obj).get(0)).f, ((aj3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b2 = 9;
                byte b3 = 10;
                return eu2.g(hj3.c((hj3) Collections.max(list, new b53(b2)), (hj3) Collections.max(list2, new b53(b2)))).a(list.size(), list2.size()).c((hj3) Collections.max(list, new b53(b3)), (hj3) Collections.max(list2, new b53(b3)), new b53(b3)).f();
            case 7:
                return ((zi3) Collections.max((List) obj)).compareTo((zi3) Collections.max((List) obj2));
            case 8:
                return ((ej3) ((List) obj).get(0)).compareTo((ej3) ((List) obj2).get(0));
            case 9:
                return hj3.c((hj3) obj, (hj3) obj2);
            case 10:
                hj3 hj3Var = (hj3) obj;
                hj3 hj3Var2 = (hj3) obj2;
                boolean z5 = hj3Var.e;
                int i7 = hj3Var.s;
                if (z5 && hj3Var.n) {
                    a = ij3.l;
                    x98Var = a;
                } else {
                    x98 x98Var2 = ij3.l;
                    x98Var = x98Var2;
                    a = x98Var2.a();
                }
                boolean z6 = hj3Var.f.F;
                gu2 gu2Var = gu2.a;
                if (z6) {
                    gu2Var = gu2Var.c(Integer.valueOf(i7), Integer.valueOf(hj3Var2.s), x98Var.a());
                }
                gu2 c = gu2Var.d(hj3Var.S, hj3Var2.S).c(Integer.valueOf(hj3Var.w), Integer.valueOf(hj3Var2.w), a);
                if (hj3Var.O && hj3Var.Q) {
                    c = c.a(hj3Var.R, hj3Var2.R);
                }
                return c.d(hj3Var.P, hj3Var2.P).c(Integer.valueOf(i7), Integer.valueOf(hj3Var2.s), a).f();
            case 11:
                i = ((bn3) obj2).b;
                i2 = ((bn3) obj).b;
                break;
            case 12:
                long j3 = yuc.h(((Integer) obj).intValue()).c0;
                long j4 = yuc.h(((Integer) obj2).intValue()).c0;
                if (j3 <= j4) {
                    return j3 < j4 ? -1 : 0;
                }
                return 1;
            case 13:
                int i8 = ((bs3) obj).b;
                int i9 = ((bs3) obj2).b;
                if (i8 >= i9) {
                    return i8 > i9 ? -1 : 0;
                }
                return 1;
            case 14:
                HashMap hashMap = s24.h;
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
                pl9 pl9Var = (pl9) obj2;
                String str = ((pl9) obj).f;
                int i10 = (str == null || !str.equals("❤")) ? 0 : -1;
                String str2 = pl9Var.f;
                return i10 - ((str2 == null || !str2.equals("❤")) ? 0 : -1);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                long j5 = ((uj4) obj).a;
                long j6 = ((uj4) obj2).a;
                if (j5 <= j6) {
                    return j5 < j6 ? -1 : 0;
                }
                return 1;
            case 18:
                return ((MenuItem) obj).getOrder() - ((MenuItem) obj2).getOrder();
            case 19:
                List list3 = fv4.r;
                return (list3.contains(Integer.valueOf(((MenuItem) obj).getItemId())) ? 1 : 0) - (list3.contains(Integer.valueOf(((MenuItem) obj2).getItemId())) ? 1 : 0);
            case 20:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i11 = 0; i11 < bArr.length; i11++) {
                    byte b4 = bArr[i11];
                    byte b5 = bArr2[i11];
                    if (b4 != b5) {
                        return b4 - b5;
                    }
                }
                return 0;
            case 21:
                return s25.a((s25) obj, (s25) obj2);
            case 22:
                return Long.compare(((s25) obj).b(), ((s25) obj2).b());
            case 23:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                return compare == 0 ? Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue()) : compare;
            case 24:
                return Integer.compare(((te5) obj2).b, ((te5) obj).b);
            case 25:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 26:
                return ((et5) obj).a.compareTo(((et5) obj2).a);
            case 27:
                int i12 = ((e03) obj).l;
                int i13 = ((e03) obj2).l;
                if (i12 > i13) {
                    return -1;
                }
                return i12 >= i13 ? 0 : 1;
            case 28:
                i = ((tm6) obj2).c;
                i2 = ((tm6) obj).c;
                break;
            default:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
        }
        return i - i2;
    }

    public /* synthetic */ b53(byte b) {
        this.a = b;
    }
}
