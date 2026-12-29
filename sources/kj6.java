// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kj6 implements jj6 {
    public final LocaleList a;

    public kj6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // jj6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // jj6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((jj6) obj).b());
    }

    @Override // jj6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // jj6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
