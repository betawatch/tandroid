package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        byd bydVar = new byd("IdentifiedLanguage", (byte) 7);
        byd bydVar2 = new byd((byte) 1);
        ((byd) bydVar.d).d = bydVar2;
        bydVar.d = bydVar2;
        bydVar2.c = this.a;
        bydVar2.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        nwd nwdVar = new nwd((byte) 1);
        ((byd) bydVar.d).d = nwdVar;
        bydVar.d = nwdVar;
        nwdVar.c = valueOf;
        nwdVar.b = "confidence";
        return bydVar.toString();
    }
}
