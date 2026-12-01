package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        mxd mxdVar = new mxd("IdentifiedLanguage", (byte) 5);
        byte b = 29;
        boolean z = false;
        gs9 gs9Var = new gs9(b, z);
        ((gs9) mxdVar.d).d = gs9Var;
        mxdVar.d = gs9Var;
        gs9Var.c = this.a;
        gs9Var.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        drd drdVar = new drd(b, z);
        ((gs9) mxdVar.d).d = drdVar;
        mxdVar.d = drdVar;
        drdVar.c = valueOf;
        drdVar.b = "confidence";
        return mxdVar.toString();
    }
}
