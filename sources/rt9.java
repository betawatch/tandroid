// default package

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class rt9 {
    public static final HashMap a = new HashMap();
    public static final HashSet b = new HashSet();
    public static final HashMap c = new HashMap();

    public static int a(long j) {
        long[] jArr = (long[]) a.get(Long.valueOf(j));
        if (jArr != null) {
            return (int) jArr[0];
        }
        return 0;
    }

    public static void b(long j, File file, Runnable runnable) {
        if (a.containsKey(Long.valueOf(j))) {
            return;
        }
        HashMap hashMap = c;
        ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j));
        if (arrayList == null) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf, arrayList2);
            arrayList = arrayList2;
        }
        if (!arrayList.contains(runnable)) {
            arrayList.add(runnable);
        }
        if (file == null || !b.add(Long.valueOf(j))) {
            return;
        }
        Utilities.e.b(new ys9(file, j, (byte) 1));
    }
}
