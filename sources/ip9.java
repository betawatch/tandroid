// default package

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ip9 {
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
        Utilities.e.b(new po9(file, j, (byte) 1));
    }
}
