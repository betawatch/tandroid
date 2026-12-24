// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cp6 implements bp6 {
    public final LocaleList a;

    public cp6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // bp6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // bp6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((bp6) obj).b());
    }

    @Override // bp6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // bp6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
