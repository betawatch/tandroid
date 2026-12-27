package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        ymf ymfVar = new ymf("IdentifiedLanguage", (byte) 11);
        ymf ymfVar2 = new ymf((byte) 5);
        ((ymf) ymfVar.d).d = ymfVar2;
        ymfVar.d = ymfVar2;
        ymfVar2.c = this.a;
        ymfVar2.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        drf drfVar = new drf((byte) 5);
        ((ymf) ymfVar.d).d = drfVar;
        ymfVar.d = drfVar;
        drfVar.c = valueOf;
        drfVar.b = "confidence";
        return ymfVar.toString();
    }
}
