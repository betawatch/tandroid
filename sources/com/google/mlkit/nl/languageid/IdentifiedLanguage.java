package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
        y7g y7gVar = new y7g("IdentifiedLanguage", (byte) 16);
        byte b = 10;
        y7g y7gVar2 = new y7g(b);
        ((y7g) y7gVar.d).d = y7gVar2;
        y7gVar.d = y7gVar2;
        y7gVar2.b = this.a;
        y7gVar2.c = "languageTag";
        String valueOf = String.valueOf(this.b);
        ajg ajgVar = new ajg(b);
        ((y7g) y7gVar.d).d = ajgVar;
        y7gVar.d = ajgVar;
        ajgVar.b = valueOf;
        ajgVar.c = "confidence";
        return y7gVar.toString();
    }
}
