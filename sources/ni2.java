// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ni2 implements Comparable {
    public final cna a;
    public final ComponentName b;

    public ni2(cna cnaVar, ComponentName componentName) {
        this.a = cnaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((ni2) obj).a.m;
    }
}
