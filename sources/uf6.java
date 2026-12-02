// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
