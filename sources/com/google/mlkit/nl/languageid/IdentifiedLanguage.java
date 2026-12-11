package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        r0e r0eVar = new r0e("IdentifiedLanguage", (byte) 6);
        r0e r0eVar2 = new r0e((byte) 0);
        ((r0e) r0eVar.c).d = r0eVar2;
        r0eVar.c = r0eVar2;
        r0eVar2.c = this.a;
        r0eVar2.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        kud kudVar = new kud((byte) 0);
        ((r0e) r0eVar.c).d = kudVar;
        r0eVar.c = kudVar;
        kudVar.c = valueOf;
        kudVar.b = "confidence";
        return r0eVar.toString();
    }
}
