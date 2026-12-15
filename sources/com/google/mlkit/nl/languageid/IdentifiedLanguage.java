package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        dyd dydVar = new dyd("IdentifiedLanguage", (byte) 7);
        dyd dydVar2 = new dyd((byte) 1);
        ((dyd) dydVar.d).d = dydVar2;
        dydVar.d = dydVar2;
        dydVar2.c = this.a;
        dydVar2.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        pwd pwdVar = new pwd((byte) 1);
        ((dyd) dydVar.d).d = pwdVar;
        dydVar.d = pwdVar;
        pwdVar.c = valueOf;
        pwdVar.b = "confidence";
        return dydVar.toString();
    }
}
