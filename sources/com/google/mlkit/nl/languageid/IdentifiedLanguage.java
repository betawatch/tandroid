package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        sbg sbgVar = new sbg("IdentifiedLanguage", (byte) 16);
        byte b = 10;
        sbg sbgVar2 = new sbg(b);
        ((sbg) sbgVar.d).d = sbgVar2;
        sbgVar.d = sbgVar2;
        sbgVar2.b = this.a;
        sbgVar2.c = "languageTag";
        String valueOf = String.valueOf(this.b);
        umg umgVar = new umg(b);
        ((sbg) sbgVar.d).d = umgVar;
        sbgVar.d = umgVar;
        umgVar.b = valueOf;
        umgVar.c = "confidence";
        return sbgVar.toString();
    }
}
