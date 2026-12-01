// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class af6 implements ze6 {
    public final LocaleList a;

    public af6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // ze6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // ze6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((ze6) obj).b());
    }

    @Override // ze6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // ze6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
