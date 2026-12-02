package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        nyd nydVar = new nyd("IdentifiedLanguage", (byte) 5);
        byte b = 29;
        boolean z = false;
        ys9 ys9Var = new ys9(b, z);
        ((ys9) nydVar.d).d = ys9Var;
        nydVar.d = ys9Var;
        ys9Var.c = this.a;
        ys9Var.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        esd esdVar = new esd(b, z);
        ((ys9) nydVar.d).d = esdVar;
        nydVar.d = esdVar;
        esdVar.c = valueOf;
        esdVar.b = "confidence";
        return nydVar.toString();
    }
}
