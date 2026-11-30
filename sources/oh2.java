// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class oh2 implements Comparable {
    public final tma a;
    public final ComponentName b;

    public oh2(tma tmaVar, ComponentName componentName) {
        this.a = tmaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((oh2) obj).a.m;
    }
}
