// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ii2 implements Comparable {
    public final hpa a;
    public final ComponentName b;

    public ii2(hpa hpaVar, ComponentName componentName) {
        this.a = hpaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((ii2) obj).a.m;
    }
}
