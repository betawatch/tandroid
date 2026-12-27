// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s81 {
    public final int a;
    public boolean b = false;
    public final int[] c = {-1, -1, -1, -1};

    public s81(int i) {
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
        boolean z = z31.a;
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
        return pwa.E;
    }

    public static String f(int i) {
        return i == 5 ? oo6.G(1, "Minutes", new Object[0]) : i == 3 ? oo6.G(1, "Days", new Object[0]) : i == 6 ? oo6.G(2, "Days", new Object[0]) : i == 0 ? oo6.G(1, "Weeks", new Object[0]) : i == 1 ? oo6.G(1, "Months", new Object[0]) : oo6.M0(2131753805, null);
    }

    public final int c(int i) {
        boolean z = this.b;
        int[] iArr = this.c;
        if (!z) {
            this.b = true;
            for (int i2 = 0; i2 < 4; i2++) {
                iArr[i2] = pwa.q().getInt(uwb.i(i2, "keep_media_type_"), b(i2));
            }
        }
        int i3 = iArr[i];
        return i3 == -1 ? pwa.E : i3;
    }

    public final ArrayList d(int i) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        String string = aee.h(this.a).j().getString("keep_media_exceptions_" + i, "");
        if (TextUtils.isEmpty(string)) {
            return arrayList;
        }
        ByteBuffer wrap = ByteBuffer.wrap(Utilities.v(string));
        int i2 = wrap.getInt();
        for (int i3 = 0; i3 < i2; i3++) {
            long j = wrap.getLong();
            q81 q81Var = new q81(j, wrap.getInt());
            if (!hashSet.contains(Long.valueOf(j))) {
                hashSet.add(Long.valueOf(j));
                arrayList.add(q81Var);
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
                longSparseArray.put(((q81) d.get(i2)).a, (q81) d.get(i2));
            }
        }
        return longSparseArray;
    }

    public final void g(ArrayList arrayList) {
        int i;
        int i2 = this.a;
        tk4 tk4Var = gk4.I(i2).d;
        tk4Var.getClass();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        LongSparseArray longSparseArray = new LongSparseArray();
        tk4Var.i(new wq1(tk4Var, arrayList, longSparseArray, countDownLatch, (byte) 16));
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            lk4.g(e, true);
        }
        LongSparseArray e2 = e();
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            long keyAt = longSparseArray.keyAt(i3);
            ArrayList arrayList2 = (ArrayList) longSparseArray.valueAt(i3);
            if (keyAt >= 0) {
                i = 0;
            } else {
                long j = -keyAt;
                TLRPC.Chat O0 = wp7.w1(i2).O0(Long.valueOf(j));
                if (O0 == null) {
                    O0 = ms7.b0(i2).R(j);
                }
                i = O0 == null ? -1 : xg2.T(O0) ? 2 : 1;
            }
            q81 q81Var = (q81) e2.get(keyAt);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                r81 r81Var = (r81) arrayList2.get(i4);
                if (i >= 0) {
                    r81Var.c = i;
                }
                if (q81Var != null) {
                    r81Var.b = q81Var.b;
                }
            }
        }
    }

    public final void h(int i, ArrayList arrayList) {
        String i2 = uwb.i(i, "keep_media_exceptions_");
        boolean isEmpty = arrayList.isEmpty();
        int i3 = this.a;
        if (isEmpty) {
            aee.h(i3).j().edit().remove(i2).apply();
            return;
        }
        int size = arrayList.size();
        ByteBuffer allocate = ByteBuffer.allocate((size * 12) + 4);
        allocate.putInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            allocate.putLong(((q81) arrayList.get(i4)).a);
            allocate.putInt(((q81) arrayList.get(i4)).b);
        }
        aee.h(i3).j().edit().putString(i2, Utilities.f(allocate.array())).apply();
        allocate.clear();
    }
}
