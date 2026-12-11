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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class j23 implements Comparator {
    public final /* synthetic */ byte a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        l18 l18Var;
        l18 a;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = k23.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                ts3 ts3Var = (ts3) obj;
                ts3 ts3Var2 = (ts3) obj2;
                int x = us3.x(8);
                int i3 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = ts3Var.a;
                    jArr = ts3Var.b;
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
                    int[] iArr2 = ts3Var2.a;
                    jArr2 = ts3Var2.b;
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
                long j = (z ? jArr[1] : 0L) + (z2 ? jArr[x] : 0L) + (ts3Var.e ? 1L : 0L);
                long j2 = (z3 ? jArr2[1] : 0L) + (z4 ? jArr2[x] : 0L) + (ts3Var2.e ? 1L : 0L);
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 3:
                return Long.compare(((db3) obj2).c, ((db3) obj).c);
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
                return Integer.compare(((mf3) ((List) obj).get(0)).f, ((mf3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b2 = 9;
                byte b3 = 10;
                return mr2.f(tf3.c((tf3) Collections.max(list, new j23(b2)), (tf3) Collections.max(list2, new j23(b2)))).a(list.size(), list2.size()).b((tf3) Collections.max(list, new j23(b3)), (tf3) Collections.max(list2, new j23(b3)), new j23(b3)).e();
            case 7:
                return ((lf3) Collections.max((List) obj)).compareTo((lf3) Collections.max((List) obj2));
            case 8:
                return ((qf3) ((List) obj).get(0)).compareTo((qf3) ((List) obj2).get(0));
            case 9:
                return tf3.c((tf3) obj, (tf3) obj2);
            case 10:
                tf3 tf3Var = (tf3) obj;
                tf3 tf3Var2 = (tf3) obj2;
                boolean z5 = tf3Var.e;
                int i7 = tf3Var.s;
                if (z5 && tf3Var.n) {
                    a = uf3.l;
                    l18Var = a;
                } else {
                    l18 l18Var2 = uf3.l;
                    l18Var = l18Var2;
                    a = l18Var2.a();
                }
                boolean z6 = tf3Var.f.F;
                or2 or2Var = or2.a;
                if (z6) {
                    or2Var = or2Var.b(Integer.valueOf(i7), Integer.valueOf(tf3Var2.s), l18Var.a());
                }
                or2 b4 = or2Var.c(tf3Var.P, tf3Var2.P).b(Integer.valueOf(tf3Var.w), Integer.valueOf(tf3Var2.w), a);
                if (tf3Var.L && tf3Var.N) {
                    b4 = b4.a(tf3Var.O, tf3Var2.O);
                }
                return b4.c(tf3Var.M, tf3Var2.M).b(Integer.valueOf(i7), Integer.valueOf(tf3Var2.s), a).e();
            case 11:
                i = ((xi3) obj2).b;
                i2 = ((xi3) obj).b;
                break;
            case 12:
                long j3 = djc.h(((Integer) obj).intValue()).Z;
                long j4 = djc.h(((Integer) obj2).intValue()).Z;
                if (j3 <= j4) {
                    return j3 < j4 ? -1 : 0;
                }
                return 1;
            case 13:
                int i8 = ((xn3) obj).b;
                int i9 = ((xn3) obj2).b;
                if (i8 >= i9) {
                    return i8 > i9 ? -1 : 0;
                }
                return 1;
            case 14:
                HashMap hashMap = ay3.h;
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
                sc9 sc9Var = (sc9) obj2;
                String str = ((sc9) obj).f;
                int i10 = (str == null || !str.equals("❤")) ? 0 : -1;
                String str2 = sc9Var.f;
                return i10 - ((str2 == null || !str2.equals("❤")) ? 0 : -1);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                long j5 = ((oe4) obj).a;
                long j6 = ((oe4) obj2).a;
                if (j5 <= j6) {
                    return j5 < j6 ? -1 : 0;
                }
                return 1;
            case 18:
                return ((MenuItem) obj).getOrder() - ((MenuItem) obj2).getOrder();
            case 19:
                List list3 = tp4.r;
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
                return vw4.a((vw4) obj, (vw4) obj2);
            case 22:
                return Long.compare(((vw4) obj).b(), ((vw4) obj2).b());
            case 23:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                return compare == 0 ? Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue()) : compare;
            case 24:
                return Integer.compare(((f85) obj2).b, ((f85) obj).b);
            case 25:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 26:
                return ((jm5) obj).a.compareTo(((jm5) obj2).a);
            case 27:
                int i12 = ((mx2) obj).l;
                int i13 = ((mx2) obj2).l;
                if (i12 > i13) {
                    return -1;
                }
                return i12 >= i13 ? 0 : 1;
            case 28:
                i = ((if6) obj2).c;
                i2 = ((if6) obj).c;
                break;
            default:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
        }
        return i - i2;
    }

    public /* synthetic */ j23(byte b) {
        this.a = b;
    }
}
