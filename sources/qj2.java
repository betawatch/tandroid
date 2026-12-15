// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qj2 implements Comparable {
    public final sta a;
    public final ComponentName b;

    public qj2(sta staVar, ComponentName componentName) {
        this.a = staVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((qj2) obj).a.m;
    }
}
