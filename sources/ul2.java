// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ul2 implements Comparable {
    public final b2b a;
    public final ComponentName b;

    public ul2(b2b b2bVar, ComponentName componentName) {
        this.a = b2bVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((ul2) obj).a.m;
    }
}
