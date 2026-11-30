// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ph2 implements Comparable {
    public final aoa a;
    public final ComponentName b;

    public ph2(aoa aoaVar, ComponentName componentName) {
        this.a = aoaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((ph2) obj).a.m;
    }
}
