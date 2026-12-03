// default package

import android.view.MenuItem;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class c23 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ c23(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        cz7 cz7Var;
        cz7 a;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = d23.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                ms3 ms3Var = (ms3) obj;
                ms3 ms3Var2 = (ms3) obj2;
                int x = ns3.x(8);
                int i3 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = ms3Var.a;
                    jArr = ms3Var.b;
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
                    int[] iArr2 = ms3Var2.a;
                    jArr2 = ms3Var2.b;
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
                long j = (z ? jArr[1] : 0L) + (z2 ? jArr[x] : 0L) + (ms3Var.e ? 1L : 0L);
                long j2 = (z3 ? jArr2[1] : 0L) + (z4 ? jArr2[x] : 0L) + (ms3Var2.e ? 1L : 0L);
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 3:
                return Long.compare(((wa3) obj2).c, ((wa3) obj).c);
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
                return Integer.compare(((ef3) ((List) obj).get(0)).f, ((ef3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b2 = 9;
                byte b3 = 10;
                return er2.f(lf3.c((lf3) Collections.max(list, new c23(b2)), (lf3) Collections.max(list2, new c23(b2)))).a(list.size(), list2.size()).b((lf3) Collections.max(list, new c23(b3)), (lf3) Collections.max(list2, new c23(b3)), new c23(b3)).e();
            case 7:
                return ((df3) Collections.max((List) obj)).compareTo((df3) Collections.max((List) obj2));
            case 8:
                return ((if3) ((List) obj).get(0)).compareTo((if3) ((List) obj2).get(0));
            case 9:
                return lf3.c((lf3) obj, (lf3) obj2);
            case 10:
                lf3 lf3Var = (lf3) obj;
                lf3 lf3Var2 = (lf3) obj2;
                boolean z5 = lf3Var.e;
                int i7 = lf3Var.s;
                if (z5 && lf3Var.n) {
                    a = mf3.l;
                    cz7Var = a;
                } else {
                    cz7 cz7Var2 = mf3.l;
                    cz7Var = cz7Var2;
                    a = cz7Var2.a();
                }
                boolean z6 = lf3Var.f.F;
                gr2 gr2Var = gr2.a;
                if (z6) {
                    gr2Var = gr2Var.b(Integer.valueOf(i7), Integer.valueOf(lf3Var2.s), cz7Var.a());
                }
                gr2 b4 = gr2Var.c(lf3Var.P, lf3Var2.P).b(Integer.valueOf(lf3Var.w), Integer.valueOf(lf3Var2.w), a);
                if (lf3Var.L && lf3Var.N) {
                    b4 = b4.a(lf3Var.O, lf3Var2.O);
                }
                return b4.c(lf3Var.M, lf3Var2.M).b(Integer.valueOf(i7), Integer.valueOf(lf3Var2.s), a).e();
            case 11:
                i = ((ni3) obj2).b;
                i2 = ((ni3) obj).b;
                break;
            case 12:
                long j3 = ygc.h(((Integer) obj).intValue()).Z;
                long j4 = ygc.h(((Integer) obj2).intValue()).Z;
                if (j3 <= j4) {
                    return j3 < j4 ? -1 : 0;
                }
                return 1;
            case 13:
                int i8 = ((qn3) obj).b;
                int i9 = ((qn3) obj2).b;
                if (i8 >= i9) {
                    return i8 > i9 ? -1 : 0;
                }
                return 1;
            case 14:
                HashMap hashMap = tx3.h;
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
                ga9 ga9Var = (ga9) obj2;
                String str = ((ga9) obj).f;
                int i10 = (str == null || !str.equals("❤")) ? 0 : -1;
                String str2 = ga9Var.f;
                return i10 - ((str2 == null || !str2.equals("❤")) ? 0 : -1);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                long j5 = ((yd4) obj).a;
                long j6 = ((yd4) obj2).a;
                if (j5 <= j6) {
                    return j5 < j6 ? -1 : 0;
                }
                return 1;
            case 18:
                return ((MenuItem) obj).getOrder() - ((MenuItem) obj2).getOrder();
            case 19:
                List list3 = fp4.r;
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
                return fw4.a((fw4) obj, (fw4) obj2);
            case 22:
                return Long.compare(((fw4) obj).b(), ((fw4) obj2).b());
            case 23:
                return Integer.compare(((m65) obj2).b, ((m65) obj).b);
            case 24:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 25:
                return ((tk5) obj).a.compareTo(((tk5) obj2).a);
            case 26:
                int i12 = ((gx2) obj).l;
                int i13 = ((gx2) obj2).l;
                if (i12 > i13) {
                    return -1;
                }
                return i12 >= i13 ? 0 : 1;
            case 27:
            default:
                i = ((pd6) obj2).c;
                i2 = ((pd6) obj).c;
                break;
            case 28:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
        }
        return i - i2;
    }

    public /* synthetic */ c23(qd6 qd6Var, byte b) {
        this.a = b;
    }
}
