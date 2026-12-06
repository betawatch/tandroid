package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
        g0e g0eVar = new g0e("IdentifiedLanguage", (byte) 5);
        byte b = 29;
        boolean z = false;
        ou9 ou9Var = new ou9(b, z);
        ((ou9) g0eVar.d).d = ou9Var;
        g0eVar.d = ou9Var;
        ou9Var.c = this.a;
        ou9Var.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        ytd ytdVar = new ytd(b, z);
        ((ou9) g0eVar.d).d = ytdVar;
        g0eVar.d = ytdVar;
        ytdVar.c = valueOf;
        ytdVar.b = "confidence";
        return g0eVar.toString();
    }
}
