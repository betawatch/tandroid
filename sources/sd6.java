// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sd6 implements rd6 {
    public final LocaleList a;

    public sd6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // rd6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // rd6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((rd6) obj).b());
    }

    @Override // rd6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // rd6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
