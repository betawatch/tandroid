// default package

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rd6 implements qd6 {
    public final LocaleList a;

    public rd6(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // qd6
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // qd6
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((qd6) obj).b());
    }

    @Override // qd6
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // qd6
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
