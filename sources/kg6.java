// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kg6 implements jg6 {
    public final LocaleList a;

    public kg6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // jg6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // jg6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((jg6) obj).b());
    }

    @Override // jg6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // jg6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
