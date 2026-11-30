// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fp3 {
    public static ArrayList j;
    public static fp3 k;
    public static final ArrayList l = new ArrayList();
    public static final sv m = new sv(6);
    public ArrayList a;
    public SparseIntArray b;
    public ArrayList c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public p1 i;

    public static void a(Runnable runnable) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            boolean z = g11.a;
            yc4.g(new RuntimeException("wrong thread"), true);
            return;
        }
        if (j == null) {
            ArrayList arrayList = l;
            if (arrayList.isEmpty()) {
                j = new ArrayList(100);
            } else {
                j = (ArrayList) me4.l(1, arrayList);
            }
            gl.d3(m);
        }
        j.add(runnable);
    }
}
