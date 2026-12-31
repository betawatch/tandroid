package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
        qqf qqfVar = new qqf("IdentifiedLanguage", (byte) 21);
        byte b = 15;
        qqf qqfVar2 = new qqf(b);
        ((qqf) qqfVar.d).d = qqfVar2;
        qqfVar.d = qqfVar2;
        qqfVar2.c = this.a;
        qqfVar2.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        jug jugVar = new jug(b);
        ((qqf) qqfVar.d).d = jugVar;
        qqfVar.d = jugVar;
        jugVar.c = valueOf;
        jugVar.b = "confidence";
        return qqfVar.toString();
    }
}
