// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
