package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
        dvd dvdVar = new dvd("IdentifiedLanguage", (byte) 5);
        byte b = 29;
        boolean z = false;
        gq9 gq9Var = new gq9(b, z);
        ((gq9) dvdVar.d).d = gq9Var;
        dvdVar.d = gq9Var;
        gq9Var.c = this.a;
        gq9Var.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        uod uodVar = new uod(b, z);
        ((gq9) dvdVar.d).d = uodVar;
        dvdVar.d = uodVar;
        uodVar.c = valueOf;
        uodVar.b = "confidence";
        return dvdVar.toString();
    }
}
