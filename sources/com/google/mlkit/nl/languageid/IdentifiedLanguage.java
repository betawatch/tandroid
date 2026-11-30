package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        jwd jwdVar = new jwd("IdentifiedLanguage", (byte) 5);
        byte b = 29;
        boolean z = false;
        er9 er9Var = new er9(b, z);
        ((er9) jwdVar.d).d = er9Var;
        jwdVar.d = er9Var;
        er9Var.c = this.a;
        er9Var.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        aqd aqdVar = new aqd(b, z);
        ((er9) jwdVar.d).d = aqdVar;
        jwdVar.d = aqdVar;
        aqdVar.c = valueOf;
        aqdVar.b = "confidence";
        return jwdVar.toString();
    }
}
