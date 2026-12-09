// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ej2 implements Comparable {
    public final nsa a;
    public final ComponentName b;

    public ej2(nsa nsaVar, ComponentName componentName) {
        this.a = nsaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((ej2) obj).a.m;
    }
}
