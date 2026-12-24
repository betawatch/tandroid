// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bj6 implements aj6 {
    public final LocaleList a;

    public bj6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // aj6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // aj6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((aj6) obj).b());
    }

    @Override // aj6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // aj6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
