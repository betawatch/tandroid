// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ml2 implements Comparable {
    public final u1b a;
    public final ComponentName b;

    public ml2(u1b u1bVar, ComponentName componentName) {
        this.a = u1bVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((ml2) obj).a.m;
    }
}
