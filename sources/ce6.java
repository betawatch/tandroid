// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ce6 implements be6 {
    public final LocaleList a;

    public ce6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // be6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // be6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((be6) obj).b());
    }

    @Override // be6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // be6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
