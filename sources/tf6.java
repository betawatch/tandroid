// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tf6 implements sf6 {
    public final LocaleList a;

    public tf6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // sf6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // sf6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((sf6) obj).b());
    }

    @Override // sf6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // sf6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
