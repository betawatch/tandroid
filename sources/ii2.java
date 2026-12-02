// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ii2 implements Comparable {
    public final ipa a;
    public final ComponentName b;

    public ii2(ipa ipaVar, ComponentName componentName) {
        this.a = ipaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((ii2) obj).a.m;
    }
}
