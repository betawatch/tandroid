// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ilc {
    public static final ilc d = new ilc(new hlc[0]);
    public static final String e;
    public final int a;
    public final zp9 b;
    public int c;

    static {
        String str = swc.a;
        e = "0";
    }

    public ilc(hlc... hlcVarArr) {
        zp9 r = x06.r(hlcVarArr);
        this.b = r;
        this.a = hlcVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((hlc) r.get(i)).equals(r.get(i3))) {
                    b2e.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final hlc a(int i) {
        return (hlc) this.b.get(i);
    }

    public final int b(hlc hlcVar) {
        int indexOf = this.b.indexOf(hlcVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ilc.class != obj.getClass()) {
            return false;
        }
        ilc ilcVar = (ilc) obj;
        return this.a == ilcVar.a && this.b.equals(ilcVar.b);
    }

    public final int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int hashCode = this.b.hashCode();
        this.c = hashCode;
        return hashCode;
    }

    public final String toString() {
        return this.b.toString();
    }
}
