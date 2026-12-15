// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mi6 implements li6 {
    public final LocaleList a;

    public mi6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // li6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // li6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((li6) obj).b());
    }

    @Override // li6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // li6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
