package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        b0e b0eVar = new b0e("IdentifiedLanguage", (byte) 8);
        b0e b0eVar2 = new b0e((byte) 2);
        ((b0e) b0eVar.d).d = b0eVar2;
        b0eVar.d = b0eVar2;
        b0eVar2.c = this.a;
        b0eVar2.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        zzd zzdVar = new zzd((byte) 2);
        ((b0e) b0eVar.d).d = zzdVar;
        b0eVar.d = zzdVar;
        zzdVar.c = valueOf;
        zzdVar.b = "confidence";
        return b0eVar.toString();
    }
}
