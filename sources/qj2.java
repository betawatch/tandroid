// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
