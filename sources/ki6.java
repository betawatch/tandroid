// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ki6 implements ji6 {
    public final LocaleList a;

    public ki6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // ji6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // ji6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((ji6) obj).b());
    }

    @Override // ji6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // ji6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
