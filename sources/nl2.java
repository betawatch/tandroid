// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nl2 implements Comparable {
    public final t2b a;
    public final ComponentName b;

    public nl2(t2b t2bVar, ComponentName componentName) {
        this.a = t2bVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((nl2) obj).a.m;
    }
}
