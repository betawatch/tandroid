package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        c0e c0eVar = new c0e("IdentifiedLanguage", (byte) 5);
        byte b = 29;
        boolean z = false;
        du9 du9Var = new du9(b, z);
        ((du9) c0eVar.d).d = du9Var;
        c0eVar.d = du9Var;
        du9Var.c = this.a;
        du9Var.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        ttd ttdVar = new ttd(b, z);
        ((du9) c0eVar.d).d = ttdVar;
        c0eVar.d = ttdVar;
        ttdVar.c = valueOf;
        ttdVar.b = "confidence";
        return c0eVar.toString();
    }
}
