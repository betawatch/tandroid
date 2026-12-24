// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iba extends na {
    public final kba c;
    public final String d;

    public iba(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        kba kbaVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || iba.class != obj.getClass()) {
            return false;
        }
        iba ibaVar = (iba) obj;
        if (this.a != ibaVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, ibaVar.d);
        }
        kba kbaVar2 = this.c;
        return kbaVar2 == null || (kbaVar = ibaVar.c) == null || kbaVar2.d == kbaVar.d;
    }

    public iba(kba kbaVar) {
        super(2, false);
        this.c = kbaVar;
    }

    public iba(int i) {
        super(i, false);
        this.c = null;
    }
}
