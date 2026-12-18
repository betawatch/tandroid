// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tn6 implements sn6 {
    public final LocaleList a;

    public tn6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // sn6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // sn6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((sn6) obj).b());
    }

    @Override // sn6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // sn6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
