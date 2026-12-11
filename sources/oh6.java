// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class oh6 implements nh6 {
    public final LocaleList a;

    public oh6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // nh6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // nh6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((nh6) obj).b());
    }

    @Override // nh6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // nh6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
