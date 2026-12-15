// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qj2 implements Comparable {
    public final rta a;
    public final ComponentName b;

    public qj2(rta rtaVar, ComponentName componentName) {
        this.a = rtaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((qj2) obj).a.m;
    }
}
