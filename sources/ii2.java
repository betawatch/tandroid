// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ii2 implements Comparable {
    public final ipa a;
    public final ComponentName b;

    public ii2(ipa ipaVar, ComponentName componentName) {
        this.a = ipaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((ii2) obj).a.m;
    }
}
