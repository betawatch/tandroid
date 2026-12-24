// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qj2 implements Comparable {
    public final lva a;
    public final ComponentName b;

    public qj2(lva lvaVar, ComponentName componentName) {
        this.a = lvaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((qj2) obj).a.m;
    }
}
