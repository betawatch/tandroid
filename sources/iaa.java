// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class iaa extends na {
    public final kaa c;
    public final String d;

    public iaa(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        kaa kaaVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || iaa.class != obj.getClass()) {
            return false;
        }
        iaa iaaVar = (iaa) obj;
        if (this.a != iaaVar.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, iaaVar.d);
        }
        kaa kaaVar2 = this.c;
        return kaaVar2 == null || (kaaVar = iaaVar.c) == null || kaaVar2.d == kaaVar.d;
    }

    public iaa(kaa kaaVar) {
        super(2, false);
        this.c = kaaVar;
    }

    public iaa(int i) {
        super(i, false);
        this.c = null;
    }
}
