package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        mlf mlfVar = new mlf("IdentifiedLanguage", (byte) 23);
        byte b = 17;
        mlf mlfVar2 = new mlf(b);
        ((mlf) mlfVar.d).d = mlfVar2;
        mlfVar.d = mlfVar2;
        mlfVar2.c = this.a;
        mlfVar2.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        cug cugVar = new cug(b);
        ((mlf) mlfVar.d).d = cugVar;
        mlfVar.d = cugVar;
        cugVar.c = valueOf;
        cugVar.b = "confidence";
        return mlfVar.toString();
    }
}
