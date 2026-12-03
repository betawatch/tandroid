package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
        myd mydVar = new myd("IdentifiedLanguage", (byte) 5);
        byte b = 29;
        boolean z = false;
        ys9 ys9Var = new ys9(b, z);
        ((ys9) mydVar.d).d = ys9Var;
        mydVar.d = ys9Var;
        ys9Var.c = this.a;
        ys9Var.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        dsd dsdVar = new dsd(b, z);
        ((ys9) mydVar.d).d = dsdVar;
        mydVar.d = dsdVar;
        dsdVar.c = valueOf;
        dsdVar.b = "confidence";
        return mydVar.toString();
    }
}
