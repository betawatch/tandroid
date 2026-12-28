// default package

import android.view.MenuItem;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class a23 implements Comparator {
    public final /* synthetic */ byte a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        z28 z28Var;
        z28 a;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = b23.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                zt3 zt3Var = (zt3) obj;
                zt3 zt3Var2 = (zt3) obj2;
                int x = au3.x(8);
                int i3 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = zt3Var.a;
                    jArr = zt3Var.b;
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
                    int[] iArr2 = zt3Var2.a;
                    jArr2 = zt3Var2.b;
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
                long j = (z ? jArr[1] : 0L) + (z2 ? jArr[x] : 0L) + (zt3Var.e ? 1L : 0L);
                long j2 = (z3 ? jArr2[1] : 0L) + (z4 ? jArr2[x] : 0L) + (zt3Var2.e ? 1L : 0L);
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
                return Integer.compare(((yf3) ((List) obj).get(0)).f, ((yf3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b2 = 9;
                byte b3 = 10;
                return jr2.g(fg3.c((fg3) Collections.max(list, new a23(b2)), (fg3) Collections.max(list2, new a23(b2)))).a(list.size(), list2.size()).c((fg3) Collections.max(list, new a23(b3)), (fg3) Collections.max(list2, new a23(b3)), new a23(b3)).f();
            case 7:
                return ((xf3) Collections.max((List) obj)).compareTo((xf3) Collections.max((List) obj2));
            case 8:
                return ((cg3) ((List) obj).get(0)).compareTo((cg3) ((List) obj2).get(0));
            case 9:
                return fg3.c((fg3) obj, (fg3) obj2);
            case 10:
                fg3 fg3Var = (fg3) obj;
                fg3 fg3Var2 = (fg3) obj2;
                boolean z5 = fg3Var.e;
                int i7 = fg3Var.s;
                if (z5 && fg3Var.n) {
                    a = gg3.l;
                    z28Var = a;
                } else {
                    z28 z28Var2 = gg3.l;
                    z28Var = z28Var2;
                    a = z28Var2.a();
                }
                boolean z6 = fg3Var.f.F;
                lr2 lr2Var = lr2.a;
                if (z6) {
                    lr2Var = lr2Var.c(Integer.valueOf(i7), Integer.valueOf(fg3Var2.s), z28Var.a());
                }
                lr2 c = lr2Var.d(fg3Var.S, fg3Var2.S).c(Integer.valueOf(fg3Var.w), Integer.valueOf(fg3Var2.w), a);
                if (fg3Var.O && fg3Var.Q) {
                    c = c.a(fg3Var.R, fg3Var2.R);
                }
                return c.d(fg3Var.P, fg3Var2.P).c(Integer.valueOf(i7), Integer.valueOf(fg3Var2.s), a).f();
            case 11:
                i = ((yj3) obj2).b;
                i2 = ((yj3) obj).b;
                break;
            case 12:
                long j3 = b6f.h(((Integer) obj).intValue()).c0;
                long j4 = b6f.h(((Integer) obj2).intValue()).c0;
                if (j3 <= j4) {
                    return j3 < j4 ? -1 : 0;
                }
                return 1;
            case 13:
                int i8 = ((wo3) obj).b;
                int i9 = ((wo3) obj2).b;
                if (i8 >= i9) {
                    return i8 > i9 ? -1 : 0;
                }
                return 1;
            case 14:
                HashMap hashMap = nz3.h;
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
                id9 id9Var = (id9) obj2;
                String str = ((id9) obj).f;
                int i10 = (str == null || !str.equals("❤")) ? 0 : -1;
                String str2 = id9Var.f;
                return i10 - ((str2 == null || !str2.equals("❤")) ? 0 : -1);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                long j5 = ((xf4) obj).a;
                long j6 = ((xf4) obj2).a;
                if (j5 <= j6) {
                    return j5 < j6 ? -1 : 0;
                }
                return 1;
            case 18:
                return Long.compare(((xf4) obj).a, ((xf4) obj2).a);
            case 19:
                return ((MenuItem) obj).getOrder() - ((MenuItem) obj2).getOrder();
            case 20:
                List list3 = dr4.r;
                return (list3.contains(Integer.valueOf(((MenuItem) obj).getItemId())) ? 1 : 0) - (list3.contains(Integer.valueOf(((MenuItem) obj2).getItemId())) ? 1 : 0);
            case 21:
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
            case 22:
                return oy4.a((oy4) obj, (oy4) obj2);
            case 23:
                return Long.compare(((oy4) obj).b(), ((oy4) obj2).b());
            case 24:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                return compare == 0 ? Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue()) : compare;
            case 25:
                return Integer.compare(((na5) obj2).b, ((na5) obj).b);
            case 26:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 27:
                return ((kn5) obj).a.compareTo(((kn5) obj2).a);
            case 28:
                int i12 = ((ex2) obj).l;
                int i13 = ((ex2) obj2).l;
                if (i12 > i13) {
                    return -1;
                }
                return i12 >= i13 ? 0 : 1;
            default:
                i = ((jg6) obj2).c;
                i2 = ((jg6) obj).c;
                break;
        }
        return i - i2;
    }

    public /* synthetic */ a23(byte b) {
        this.a = b;
    }
}
