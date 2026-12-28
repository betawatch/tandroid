// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class olf implements hm7 {
    public final String a;
    public final String b;

    public olf(String str, String str2) {
        this.a = iqg.d(str);
        this.b = str2;
    }

    @Override // hm7
    public final dt4 a() {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // hm7
    public final void b(tz6 tz6Var) {
        String str = this.a;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS")) {
                    c = 0;
                    break;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS")) {
                    c = 1;
                    break;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER")) {
                    c = 2;
                    break;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    c = 3;
                    break;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    c = 4;
                    break;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    c = 5;
                    break;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    c = 6;
                    break;
                }
                break;
            case 905239725:
                if (str.equals("DISCSUBTITLE")) {
                    c = 7;
                    break;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER")) {
                    c = '\b';
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    c = '\t';
                    break;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    c = '\n';
                    break;
                }
                break;
        }
        String str2 = this.b;
        switch (c) {
            case 0:
                Integer g = eph.g(str2);
                if (g != null) {
                    tz6Var.p = g;
                    break;
                }
                break;
            case 1:
                Integer g2 = eph.g(str2);
                if (g2 != null) {
                    tz6Var.E = g2;
                    break;
                }
                break;
            case 2:
                Integer g3 = eph.g(str2);
                if (g3 != null) {
                    tz6Var.o = g3;
                    break;
                }
                break;
            case 3:
                tz6Var.c = str2;
                break;
            case 4:
                tz6Var.F = str2;
                break;
            case 5:
                tz6Var.a = str2;
                break;
            case 6:
                tz6Var.g = str2;
                break;
            case 7:
                tz6Var.C = str2;
                break;
            case '\b':
                Integer g4 = eph.g(str2);
                if (g4 != null) {
                    tz6Var.D = g4;
                    break;
                }
                break;
            case '\t':
                tz6Var.d = str2;
                break;
            case '\n':
                tz6Var.b = str2;
                break;
        }
    }

    @Override // hm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && olf.class == obj.getClass()) {
            olf olfVar = (olf) obj;
            if (this.a.equals(olfVar.a) && this.b.equals(olfVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + du2.k(527, 31, this.a);
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
