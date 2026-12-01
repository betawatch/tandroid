// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i61 {
    public final int a;
    public boolean b = false;
    public final int[] c = {-1, -1, -1, -1};

    public i61(int i) {
        this.a = i;
    }

    public static long a(int i) {
        if (i == 0) {
            return 604800L;
        }
        if (i == 1) {
            return 2592000L;
        }
        if (i == 3) {
            return 86400L;
        }
        if (i == 6) {
            return 172800L;
        }
        if (i != 5) {
            return Long.MAX_VALUE;
        }
        boolean z = r11.a;
        return Long.MAX_VALUE;
    }

    public static int b(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 0;
        }
        if (i == 3) {
            return 6;
        }
        return vja.F;
    }

    public static String f(int i) {
        return i == 5 ? ve6.G(1, "Minutes", new Object[0]) : i == 3 ? ve6.G(1, "Days", new Object[0]) : i == 6 ? ve6.G(2, "Days", new Object[0]) : i == 0 ? ve6.G(1, "Weeks", new Object[0]) : i == 1 ? ve6.G(1, "Months", new Object[0]) : ve6.M0(2131753836, null);
    }

    public final int c(int i) {
        boolean z = this.b;
        int[] iArr = this.c;
        if (!z) {
            this.b = true;
            for (int i2 = 0; i2 < 4; i2++) {
                iArr[i2] = vja.q().getInt(mm9.j(i2, "keep_media_type_"), b(i2));
            }
        }
        int i3 = iArr[i];
        return i3 == -1 ? vja.F : i3;
    }

    public final ArrayList d(int i) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        String string = bgc.h(this.a).j().getString("keep_media_exceptions_" + i, "");
        if (TextUtils.isEmpty(string)) {
            return arrayList;
        }
        ByteBuffer wrap = ByteBuffer.wrap(Utilities.v(string));
        int i2 = wrap.getInt();
        for (int i3 = 0; i3 < i2; i3++) {
            long j = wrap.getLong();
            g61 g61Var = new g61(j, wrap.getInt());
            if (!hashSet.contains(Long.valueOf(j))) {
                hashSet.add(Long.valueOf(j));
                arrayList.add(g61Var);
            }
        }
        wrap.clear();
        return arrayList;
    }

    public final LongSparseArray e() {
        LongSparseArray longSparseArray = new LongSparseArray();
        for (int i = 0; i < 3; i++) {
            ArrayList d = d(i);
            for (int i2 = 0; i2 < d.size(); i2++) {
                longSparseArray.put(((g61) d.get(i2)).a, (g61) d.get(i2));
            }
        }
        return longSparseArray;
    }

    public final void g(ArrayList arrayList) {
        int i;
        int i2 = this.a;
        ge4 ge4Var = vd4.H(i2).d;
        ge4Var.getClass();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        LongSparseArray longSparseArray = new LongSparseArray();
        ge4Var.h(new po1(ge4Var, arrayList, longSparseArray, countDownLatch, (byte) 18));
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            ae4.g(e, true);
        }
        LongSparseArray e2 = e();
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            long keyAt = longSparseArray.keyAt(i3);
            ArrayList arrayList2 = (ArrayList) longSparseArray.valueAt(i3);
            if (keyAt >= 0) {
                i = 0;
            } else {
                long j = -keyAt;
                TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(j));
                if (M0 == null) {
                    M0 = vi7.a0(i2).Q(j);
                }
                i = M0 == null ? -1 : ae2.T(M0) ? 2 : 1;
            }
            g61 g61Var = (g61) e2.get(keyAt);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                h61 h61Var = (h61) arrayList2.get(i4);
                if (i >= 0) {
                    h61Var.c = i;
                }
                if (g61Var != null) {
                    h61Var.b = g61Var.b;
                }
            }
        }
    }

    public final void h(int i, ArrayList arrayList) {
        String j = mm9.j(i, "keep_media_exceptions_");
        boolean isEmpty = arrayList.isEmpty();
        int i2 = this.a;
        if (isEmpty) {
            bgc.h(i2).j().edit().remove(j).apply();
            return;
        }
        int size = arrayList.size();
        ByteBuffer allocate = ByteBuffer.allocate((size * 12) + 4);
        allocate.putInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            allocate.putLong(((g61) arrayList.get(i3)).a);
            allocate.putInt(((g61) arrayList.get(i3)).b);
        }
        bgc.h(i2).j().edit().putString(j, Utilities.f(allocate.array())).apply();
        allocate.clear();
    }
}
