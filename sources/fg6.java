// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fg6 implements eg6 {
    public final LocaleList a;

    public fg6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // eg6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // eg6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((eg6) obj).b());
    }

    @Override // eg6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // eg6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
