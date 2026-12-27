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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class u43 implements Comparator {
    public final /* synthetic */ byte a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        s98 s98Var;
        s98 a;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = v43.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                ax3 ax3Var = (ax3) obj;
                ax3 ax3Var2 = (ax3) obj2;
                int x = bx3.x(8);
                int i3 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = ax3Var.a;
                    jArr = ax3Var.b;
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
                    int[] iArr2 = ax3Var2.a;
                    jArr2 = ax3Var2.b;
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
                long j = (z ? jArr[1] : 0L) + (z2 ? jArr[x] : 0L) + (ax3Var.e ? 1L : 0L);
                long j2 = (z3 ? jArr2[1] : 0L) + (z4 ? jArr2[x] : 0L) + (ax3Var2.e ? 1L : 0L);
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 3:
                return Long.compare(((sd3) obj2).c, ((sd3) obj).c);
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
                return Integer.compare(((si3) ((List) obj).get(0)).f, ((si3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b2 = 9;
                byte b3 = 10;
                return xt2.g(zi3.c((zi3) Collections.max(list, new u43(b2)), (zi3) Collections.max(list2, new u43(b2)))).a(list.size(), list2.size()).c((zi3) Collections.max(list, new u43(b3)), (zi3) Collections.max(list2, new u43(b3)), new u43(b3)).f();
            case 7:
                return ((ri3) Collections.max((List) obj)).compareTo((ri3) Collections.max((List) obj2));
            case 8:
                return ((wi3) ((List) obj).get(0)).compareTo((wi3) ((List) obj2).get(0));
            case 9:
                return zi3.c((zi3) obj, (zi3) obj2);
            case 10:
                zi3 zi3Var = (zi3) obj;
                zi3 zi3Var2 = (zi3) obj2;
                boolean z5 = zi3Var.e;
                int i7 = zi3Var.s;
                if (z5 && zi3Var.n) {
                    a = aj3.l;
                    s98Var = a;
                } else {
                    s98 s98Var2 = aj3.l;
                    s98Var = s98Var2;
                    a = s98Var2.a();
                }
                boolean z6 = zi3Var.f.F;
                zt2 zt2Var = zt2.a;
                if (z6) {
                    zt2Var = zt2Var.c(Integer.valueOf(i7), Integer.valueOf(zi3Var2.s), s98Var.a());
                }
                zt2 c = zt2Var.d(zi3Var.S, zi3Var2.S).c(Integer.valueOf(zi3Var.w), Integer.valueOf(zi3Var2.w), a);
                if (zi3Var.O && zi3Var.Q) {
                    c = c.a(zi3Var.R, zi3Var2.R);
                }
                return c.d(zi3Var.P, zi3Var2.P).c(Integer.valueOf(i7), Integer.valueOf(zi3Var2.s), a).f();
            case 11:
                i = ((vm3) obj2).b;
                i2 = ((vm3) obj).b;
                break;
            case 12:
                long j3 = aee.h(((Integer) obj).intValue()).c0;
                long j4 = aee.h(((Integer) obj2).intValue()).c0;
                if (j3 <= j4) {
                    return j3 < j4 ? -1 : 0;
                }
                return 1;
            case 13:
                int i8 = ((wr3) obj).b;
                int i9 = ((wr3) obj2).b;
                if (i8 >= i9) {
                    return i8 > i9 ? -1 : 0;
                }
                return 1;
            case 14:
                HashMap hashMap = o24.h;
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
                kl9 kl9Var = (kl9) obj2;
                String str = ((kl9) obj).f;
                int i10 = (str == null || !str.equals("❤")) ? 0 : -1;
                String str2 = kl9Var.f;
                return i10 - ((str2 == null || !str2.equals("❤")) ? 0 : -1);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                long j5 = ((oj4) obj).a;
                long j6 = ((oj4) obj2).a;
                if (j5 <= j6) {
                    return j5 < j6 ? -1 : 0;
                }
                return 1;
            case 18:
                return ((MenuItem) obj).getOrder() - ((MenuItem) obj2).getOrder();
            case 19:
                List list3 = av4.r;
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
                return n25.a((n25) obj, (n25) obj2);
            case 22:
                return Long.compare(((n25) obj).b(), ((n25) obj2).b());
            case 23:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                return compare == 0 ? Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue()) : compare;
            case 24:
                return Integer.compare(((pe5) obj2).b, ((pe5) obj).b);
            case 25:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 26:
                return ((xs5) obj).a.compareTo(((xs5) obj2).a);
            case 27:
                int i12 = ((xz2) obj).l;
                int i13 = ((xz2) obj2).l;
                if (i12 > i13) {
                    return -1;
                }
                return i12 >= i13 ? 0 : 1;
            case 28:
                i = ((nm6) obj2).c;
                i2 = ((nm6) obj).c;
                break;
            default:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
        }
        return i - i2;
    }

    public /* synthetic */ u43(byte b) {
        this.a = b;
    }
}
