// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
