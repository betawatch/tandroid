package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        x3e x3eVar = new x3e("IdentifiedLanguage", (byte) 11);
        x3e x3eVar2 = new x3e((byte) 5);
        ((x3e) x3eVar.d).d = x3eVar2;
        x3eVar.d = x3eVar2;
        x3eVar2.c = this.a;
        x3eVar2.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        c8e c8eVar = new c8e((byte) 5);
        ((x3e) x3eVar.d).d = c8eVar;
        x3eVar.d = c8eVar;
        c8eVar.c = valueOf;
        c8eVar.b = "confidence";
        return x3eVar.toString();
    }
}
