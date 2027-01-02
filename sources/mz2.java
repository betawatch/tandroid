// default package

import android.view.MenuItem;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class mz2 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ mz2(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        qx7 qx7Var;
        qx7 a;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = nz2.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                br3 br3Var = (br3) obj;
                br3 br3Var2 = (br3) obj2;
                int x = cr3.x(8);
                int i = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = br3Var.a;
                    jArr = br3Var.b;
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
                    int[] iArr2 = br3Var2.a;
                    jArr2 = br3Var2.b;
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
                long j = (z ? jArr[1] : 0L) + (z2 ? jArr[x] : 0L) + (br3Var.e ? 1L : 0L);
                long j2 = (z3 ? jArr2[1] : 0L) + (z4 ? jArr2[x] : 0L) + (br3Var2.e ? 1L : 0L);
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 3:
                return Long.compare(((e83) obj2).c, ((e83) obj).c);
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
                return Integer.compare(((ed3) ((List) obj).get(0)).f, ((ed3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b2 = 9;
                byte b3 = 10;
                return yo2.g(ld3.c((ld3) Collections.max(list, new mz2(b2)), (ld3) Collections.max(list2, new mz2(b2)))).a(list.size(), list2.size()).c((ld3) Collections.max(list, new mz2(b3)), (ld3) Collections.max(list2, new mz2(b3)), new mz2(b3)).f();
            case 7:
                return ((dd3) Collections.max((List) obj)).compareTo((dd3) Collections.max((List) obj2));
            case 8:
                return ((id3) ((List) obj).get(0)).compareTo((id3) ((List) obj2).get(0));
            case 9:
                return ld3.c((ld3) obj, (ld3) obj2);
            case 10:
                ld3 ld3Var = (ld3) obj;
                ld3 ld3Var2 = (ld3) obj2;
                boolean z5 = ld3Var.e;
                int i5 = ld3Var.s;
                if (z5 && ld3Var.n) {
                    a = md3.l;
                    qx7Var = a;
                } else {
                    qx7 qx7Var2 = md3.l;
                    qx7Var = qx7Var2;
                    a = qx7Var2.a();
                }
                boolean z6 = ld3Var.f.F;
                ap2 ap2Var = ap2.a;
                if (z6) {
                    ap2Var = ap2Var.c(Integer.valueOf(i5), Integer.valueOf(ld3Var2.s), qx7Var.a());
                }
                ap2 c = ap2Var.d(ld3Var.S, ld3Var2.S).c(Integer.valueOf(ld3Var.w), Integer.valueOf(ld3Var2.w), a);
                if (ld3Var.O && ld3Var.Q) {
                    c = c.a(ld3Var.R, ld3Var2.R);
                }
                return c.d(ld3Var.P, ld3Var2.P).c(Integer.valueOf(i5), Integer.valueOf(ld3Var2.s), a).f();
            case 11:
                return ((fh3) obj2).b - ((fh3) obj).b;
            case 12:
                long j3 = yhf.h(((Integer) obj).intValue()).c0;
                long j4 = yhf.h(((Integer) obj2).intValue()).c0;
                if (j3 <= j4) {
                    return j3 < j4 ? -1 : 0;
                }
                return 1;
            case 13:
                int i6 = ((am3) obj).b;
                int i7 = ((am3) obj2).b;
                if (i6 >= i7) {
                    return i6 > i7 ? -1 : 0;
                }
                return 1;
            case 14:
                HashMap hashMap = lw3.h;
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
                a69 a69Var = (a69) obj2;
                String str = ((a69) obj).f;
                int i8 = (str == null || !str.equals("❤")) ? 0 : -1;
                String str2 = a69Var.f;
                return i8 - ((str2 == null || !str2.equals("❤")) ? 0 : -1);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                long j5 = ((bc4) obj).a;
                long j6 = ((bc4) obj2).a;
                if (j5 <= j6) {
                    return j5 < j6 ? -1 : 0;
                }
                return 1;
            case 18:
                return Long.compare(((bc4) obj).a, ((bc4) obj2).a);
            case 19:
                return ((MenuItem) obj).getOrder() - ((MenuItem) obj2).getOrder();
            case 20:
                List list3 = ym4.r;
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
                return fu4.a((fu4) obj, (fu4) obj2);
            case 23:
                return Long.compare(((fu4) obj).b(), ((fu4) obj2).b());
            case 24:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                return compare == 0 ? Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue()) : compare;
            case 25:
                return Integer.compare(((y55) obj2).b, ((y55) obj).b);
            case 26:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 27:
                return ((ki5) obj).a.compareTo(((ki5) obj2).a);
            case 28:
                int i10 = ((tu2) obj).l;
                int i11 = ((tu2) obj2).l;
                if (i10 > i11) {
                    return -1;
                }
                return i10 >= i11 ? 0 : 1;
            default:
                return Float.compare(((n06) obj2).b, ((n06) obj).b);
        }
    }
}
