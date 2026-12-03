// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class uf6 implements tf6 {
    public final LocaleList a;

    public uf6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // tf6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // tf6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((tf6) obj).b());
    }

    @Override // tf6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // tf6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
