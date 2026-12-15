// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qj2 implements Comparable {
    public final ota a;
    public final ComponentName b;

    public qj2(ota otaVar, ComponentName componentName) {
        this.a = otaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((qj2) obj).a.m;
    }
}
