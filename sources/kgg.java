// default package

import android.content.Context;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import com.google.mlkit.nl.languageid.bundled.internal.ThickLanguageIdentifier;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kgg extends jv2 {
    public ThickLanguageIdentifier d;
    public final Context e;
    public final jef f;

    public kgg(Context context, jef jefVar) {
        super((byte) 1);
        this.e = context;
        this.f = jefVar;
        jefVar.getClass();
    }

    @Override // jv2
    public final void h() {
        t2h.k(Thread.currentThread().equals(((AtomicReference) ((lq4) this.a).d).get()));
        if (this.d == null) {
            this.f.getClass();
            ThickLanguageIdentifier thickLanguageIdentifier = new ThickLanguageIdentifier(this.e);
            this.d = thickLanguageIdentifier;
            thickLanguageIdentifier.b();
        }
    }

    @Override // jv2
    public final void l() {
        t2h.k(Thread.currentThread().equals(((AtomicReference) ((lq4) this.a).d).get()));
        ThickLanguageIdentifier thickLanguageIdentifier = this.d;
        if (thickLanguageIdentifier != null) {
            thickLanguageIdentifier.c();
            this.d = null;
        }
    }

    public final String u(String str) {
        String str2;
        if (this.d == null) {
            h();
        }
        if (str.isEmpty()) {
            return "und";
        }
        ThickLanguageIdentifier thickLanguageIdentifier = this.d;
        t2h.h(thickLanguageIdentifier);
        ArrayList a = thickLanguageIdentifier.a(str);
        int size = a.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                str2 = "";
                break;
            }
            Object obj = a.get(i);
            i++;
            IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage) obj;
            if (!"unknown".equals(identifiedLanguage.a)) {
                str2 = identifiedLanguage.a;
                break;
            }
        }
        return str2.isEmpty() ? "und" : "iw".equals(str2) ? "he" : str2;
    }
}
