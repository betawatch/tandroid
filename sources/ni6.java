// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ni6 implements mi6 {
    public final LocaleList a;

    public ni6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // mi6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // mi6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((mi6) obj).b());
    }

    @Override // mi6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // mi6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
