// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class to6 implements so6 {
    public final LocaleList a;

    public to6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // so6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // so6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((so6) obj).b());
    }

    @Override // so6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // so6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
