// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ote implements ws7 {
    public final String a;
    public final String b;

    public ote(String str, String str2) {
        this.a = jyf.d(str);
        this.b = str2;
    }

    @Override // ws7
    public final bx4 a() {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // ws7
    public final void b(d67 d67Var) {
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
                Integer g = lwg.g(str2);
                if (g != null) {
                    d67Var.p = g;
                    break;
                }
                break;
            case 1:
                Integer g2 = lwg.g(str2);
                if (g2 != null) {
                    d67Var.E = g2;
                    break;
                }
                break;
            case 2:
                Integer g3 = lwg.g(str2);
                if (g3 != null) {
                    d67Var.o = g3;
                    break;
                }
                break;
            case 3:
                d67Var.c = str2;
                break;
            case 4:
                d67Var.F = str2;
                break;
            case 5:
                d67Var.a = str2;
                break;
            case 6:
                d67Var.g = str2;
                break;
            case 7:
                d67Var.C = str2;
                break;
            case '\b':
                Integer g4 = lwg.g(str2);
                if (g4 != null) {
                    d67Var.D = g4;
                    break;
                }
                break;
            case '\t':
                d67Var.d = str2;
                break;
            case '\n':
                d67Var.b = str2;
                break;
        }
    }

    @Override // ws7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ote.class == obj.getClass()) {
            ote oteVar = (ote) obj;
            if (this.a.equals(oteVar.a) && this.b.equals(oteVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + rw2.k(527, 31, this.a);
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
