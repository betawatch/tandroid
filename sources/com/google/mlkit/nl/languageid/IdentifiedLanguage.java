package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
        nxd nxdVar = new nxd("IdentifiedLanguage", (byte) 5);
        byte b = 29;
        boolean z = false;
        is9 is9Var = new is9(b, z);
        ((is9) nxdVar.d).d = is9Var;
        nxdVar.d = is9Var;
        is9Var.c = this.a;
        is9Var.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        erd erdVar = new erd(b, z);
        ((is9) nxdVar.d).d = erdVar;
        nxdVar.d = erdVar;
        erdVar.c = valueOf;
        erdVar.b = "confidence";
        return nxdVar.toString();
    }
}
