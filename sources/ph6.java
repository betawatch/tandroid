// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ph6 implements oh6 {
    public final LocaleList a;

    public ph6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // oh6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // oh6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((oh6) obj).b());
    }

    @Override // oh6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // oh6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
