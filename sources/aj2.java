// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class aj2 implements Comparable {
    public final vra a;
    public final ComponentName b;

    public aj2(vra vraVar, ComponentName componentName) {
        this.a = vraVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((aj2) obj).a.m;
    }
}
