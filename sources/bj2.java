// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bj2 implements Comparable {
    public final ota a;
    public final ComponentName b;

    public bj2(ota otaVar, ComponentName componentName) {
        this.a = otaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((bj2) obj).a.m;
    }
}
