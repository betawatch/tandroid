// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qj2 implements Comparable {
    public final uta a;
    public final ComponentName b;

    public qj2(uta utaVar, ComponentName componentName) {
        this.a = utaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((qj2) obj).a.m;
    }
}
