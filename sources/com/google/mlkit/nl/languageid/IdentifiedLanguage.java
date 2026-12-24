package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        g5e g5eVar = new g5e("IdentifiedLanguage", (byte) 11);
        g5e g5eVar2 = new g5e((byte) 5);
        ((g5e) g5eVar.d).d = g5eVar2;
        g5eVar.d = g5eVar2;
        g5eVar2.c = this.a;
        g5eVar2.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        l9e l9eVar = new l9e((byte) 5);
        ((g5e) g5eVar.d).d = l9eVar;
        g5eVar.d = l9eVar;
        l9eVar.c = valueOf;
        l9eVar.b = "confidence";
        return g5eVar.toString();
    }
}
