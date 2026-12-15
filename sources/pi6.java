// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pi6 implements oi6 {
    public final LocaleList a;

    public pi6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // oi6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // oi6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((oi6) obj).b());
    }

    @Override // oi6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // oi6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
