// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class aj2 implements Comparable {
    public final rra a;
    public final ComponentName b;

    public aj2(rra rraVar, ComponentName componentName) {
        this.a = rraVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((aj2) obj).a.m;
    }
}
