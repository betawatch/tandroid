// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tk2 implements Comparable {
    public final n1b a;
    public final ComponentName b;

    public tk2(n1b n1bVar, ComponentName componentName) {
        this.a = n1bVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((tk2) obj).a.m;
    }
}
