package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
        r2e r2eVar = new r2e("IdentifiedLanguage", (byte) 11);
        r2e r2eVar2 = new r2e((byte) 5);
        ((r2e) r2eVar.d).d = r2eVar2;
        r2eVar.d = r2eVar2;
        r2eVar2.c = this.a;
        r2eVar2.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        w6e w6eVar = new w6e((byte) 5);
        ((r2e) r2eVar.d).d = w6eVar;
        r2eVar.d = w6eVar;
        w6eVar.c = valueOf;
        w6eVar.b = "confidence";
        return r2eVar.toString();
    }
}
