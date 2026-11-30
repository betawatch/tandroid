package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        ewd ewdVar = new ewd("IdentifiedLanguage");
        byte b = 28;
        boolean z = false;
        uq9 uq9Var = new uq9(b, z);
        ((uq9) ewdVar.d).d = uq9Var;
        ewdVar.d = uq9Var;
        uq9Var.c = this.a;
        uq9Var.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        iod iodVar = new iod(b, z);
        ((uq9) ewdVar.d).d = iodVar;
        ewdVar.d = iodVar;
        iodVar.c = valueOf;
        iodVar.b = "confidence";
        return ewdVar.toString();
    }
}
