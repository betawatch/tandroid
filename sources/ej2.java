// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ej2 implements Comparable {
    public final fsa a;
    public final ComponentName b;

    public ej2(fsa fsaVar, ComponentName componentName) {
        this.a = fsaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((ej2) obj).a.m;
    }
}
