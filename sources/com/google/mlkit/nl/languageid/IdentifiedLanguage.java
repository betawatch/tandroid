package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        z0e z0eVar = new z0e("IdentifiedLanguage", (byte) 5);
        byte b = 29;
        boolean z = false;
        kv9 kv9Var = new kv9(b, z);
        ((kv9) z0eVar.d).d = kv9Var;
        z0eVar.d = kv9Var;
        kv9Var.c = this.a;
        kv9Var.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        qud qudVar = new qud(b, z);
        ((kv9) z0eVar.d).d = qudVar;
        z0eVar.d = qudVar;
        qudVar.c = valueOf;
        qudVar.b = "confidence";
        return z0eVar.toString();
    }
}
