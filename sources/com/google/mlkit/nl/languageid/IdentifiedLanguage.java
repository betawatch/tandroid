package com.google.mlkit.nl.languageid;

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        pxd pxdVar = new pxd("IdentifiedLanguage", (byte) 7);
        pxd pxdVar2 = new pxd((byte) 1);
        ((pxd) pxdVar.d).d = pxdVar2;
        pxdVar.d = pxdVar2;
        pxdVar2.c = this.a;
        pxdVar2.b = "languageTag";
        String valueOf = String.valueOf(this.b);
        bwd bwdVar = new bwd((byte) 1);
        ((pxd) pxdVar.d).d = bwdVar;
        pxdVar.d = bwdVar;
        bwdVar.c = valueOf;
        bwdVar.b = "confidence";
        return pxdVar.toString();
    }
}
