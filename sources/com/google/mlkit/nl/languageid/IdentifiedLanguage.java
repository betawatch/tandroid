package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        zxd zxdVar = new zxd("IdentifiedLanguage", (byte) 7);
        zxd zxdVar2 = new zxd((byte) 1);
        ((zxd) zxdVar.d).d = zxdVar2;
        zxdVar.d = zxdVar2;
        zxdVar2.c = this.a;
        zxdVar2.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        lwd lwdVar = new lwd((byte) 1);
        ((zxd) zxdVar.d).d = lwdVar;
        zxdVar.d = lwdVar;
        lwdVar.c = valueOf;
        lwdVar.b = "confidence";
        return zxdVar.toString();
    }
}
