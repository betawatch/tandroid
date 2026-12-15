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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class v23 implements Comparator {
    public final /* synthetic */ byte a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        r28 r28Var;
        r28 a;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = w23.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                jt3 jt3Var = (jt3) obj;
                jt3 jt3Var2 = (jt3) obj2;
                int x = kt3.x(8);
                int i3 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = jt3Var.a;
                    jArr = jt3Var.b;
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
                    int[] iArr2 = jt3Var2.a;
                    jArr2 = jt3Var2.b;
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
                long j = (z ? jArr[1] : 0L) + (z2 ? jArr[x] : 0L) + (jt3Var.e ? 1L : 0L);
                long j2 = (z3 ? jArr2[1] : 0L) + (z4 ? jArr2[x] : 0L) + (jt3Var2.e ? 1L : 0L);
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 3:
                return Long.compare(((rb3) obj2).c, ((rb3) obj).c);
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
                return Integer.compare(((zf3) ((List) obj).get(0)).f, ((zf3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b2 = 9;
                byte b3 = 10;
                return yr2.f(gg3.c((gg3) Collections.max(list, new v23(b2)), (gg3) Collections.max(list2, new v23(b2)))).a(list.size(), list2.size()).b((gg3) Collections.max(list, new v23(b3)), (gg3) Collections.max(list2, new v23(b3)), new v23(b3)).e();
            case 7:
                return ((yf3) Collections.max((List) obj)).compareTo((yf3) Collections.max((List) obj2));
            case 8:
                return ((dg3) ((List) obj).get(0)).compareTo((dg3) ((List) obj2).get(0));
            case 9:
                return gg3.c((gg3) obj, (gg3) obj2);
            case 10:
                gg3 gg3Var = (gg3) obj;
                gg3 gg3Var2 = (gg3) obj2;
                boolean z5 = gg3Var.e;
                int i7 = gg3Var.s;
                if (z5 && gg3Var.n) {
                    a = hg3.l;
                    r28Var = a;
                } else {
                    r28 r28Var2 = hg3.l;
                    r28Var = r28Var2;
                    a = r28Var2.a();
                }
                boolean z6 = gg3Var.f.F;
                as2 as2Var = as2.a;
                if (z6) {
                    as2Var = as2Var.b(Integer.valueOf(i7), Integer.valueOf(gg3Var2.s), r28Var.a());
                }
                as2 b4 = as2Var.c(gg3Var.P, gg3Var2.P).b(Integer.valueOf(gg3Var.w), Integer.valueOf(gg3Var2.w), a);
                if (gg3Var.L && gg3Var.N) {
                    b4 = b4.a(gg3Var.O, gg3Var2.O);
                }
                return b4.c(gg3Var.M, gg3Var2.M).b(Integer.valueOf(i7), Integer.valueOf(gg3Var2.s), a).e();
            case 11:
                i = ((kj3) obj2).b;
                i2 = ((kj3) obj).b;
                break;
            case 12:
                long j3 = dlc.h(((Integer) obj).intValue()).Z;
                long j4 = dlc.h(((Integer) obj2).intValue()).Z;
                if (j3 <= j4) {
                    return j3 < j4 ? -1 : 0;
                }
                return 1;
            case 13:
                int i8 = ((ko3) obj).b;
                int i9 = ((ko3) obj2).b;
                if (i8 >= i9) {
                    return i8 > i9 ? -1 : 0;
                }
                return 1;
            case 14:
                HashMap hashMap = qy3.h;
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
                xd9 xd9Var = (xd9) obj2;
                String str = ((xd9) obj).f;
                int i10 = (str == null || !str.equals("❤")) ? 0 : -1;
                String str2 = xd9Var.f;
                return i10 - ((str2 == null || !str2.equals("❤")) ? 0 : -1);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                long j5 = ((ef4) obj).a;
                long j6 = ((ef4) obj2).a;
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
                return kx4.a((kx4) obj, (kx4) obj2);
            case 22:
                return Long.compare(((kx4) obj).b(), ((kx4) obj2).b());
            case 23:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                return compare == 0 ? Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue()) : compare;
            case 24:
                return Integer.compare(((x85) obj2).b, ((x85) obj).b);
            case 25:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 26:
                return ((gn5) obj).a.compareTo(((gn5) obj2).a);
            case 27:
                int i12 = ((yx2) obj).l;
                int i13 = ((yx2) obj2).l;
                if (i12 > i13) {
                    return -1;
                }
                return i12 >= i13 ? 0 : 1;
            case 28:
                i = ((gg6) obj2).c;
                i2 = ((gg6) obj).c;
                break;
            default:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
        }
        return i - i2;
    }

    public /* synthetic */ v23(byte b) {
        this.a = b;
    }
}
