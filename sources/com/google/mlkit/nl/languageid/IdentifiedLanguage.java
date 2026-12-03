package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        xs9 xs9Var = new xs9(b, z);
        ((xs9) mydVar.d).d = xs9Var;
        mydVar.d = xs9Var;
        xs9Var.c = this.a;
        xs9Var.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        dsd dsdVar = new dsd(b, z);
        ((xs9) mydVar.d).d = dsdVar;
        mydVar.d = dsdVar;
        dsdVar.c = valueOf;
        dsdVar.b = "confidence";
        return mydVar.toString();
    }
}
