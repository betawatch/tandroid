package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class IdentifiedLanguage {
    public final String a;
    public final float b;

    public IdentifiedLanguage(String str, float f) {
        this.a = str;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IdentifiedLanguage)) {
            return false;
        }
        IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage) obj;
        if (Float.compare(identifiedLanguage.b, this.b) != 0) {
            return false;
        }
        Object obj2 = identifiedLanguage.a;
        String str = this.a;
        if (str != obj2) {
            return str != null && str.equals(obj2);
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }

    public final String toString() {
        nof nofVar = new nof("IdentifiedLanguage", (byte) 11);
        nof nofVar2 = new nof((byte) 5);
        ((nof) nofVar.d).d = nofVar2;
        nofVar.d = nofVar2;
        nofVar2.c = this.a;
        nofVar2.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        ssf ssfVar = new ssf((byte) 5);
        ((nof) nofVar.d).d = ssfVar;
        nofVar.d = ssfVar;
        ssfVar.c = valueOf;
        ssfVar.b = "confidence";
        return nofVar.toString();
    }
}
