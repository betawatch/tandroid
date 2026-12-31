// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ph2 implements Comparable {
    public final wma a;
    public final ComponentName b;

    public ph2(wma wmaVar, ComponentName componentName) {
        this.a = wmaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((ph2) obj).a.m;
    }
}
