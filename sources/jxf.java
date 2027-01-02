// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jxf implements rg7 {
    public final String a;
    public final String b;

    public jxf(String str, String str2) {
        this.a = k1h.d(str);
        this.b = str2;
    }

    @Override // rg7
    public final wo4 a() {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // rg7
    public final void b(vu6 vu6Var) {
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
                Integer g = k1i.g(str2);
                if (g != null) {
                    vu6Var.p = g;
                    break;
                }
                break;
            case 1:
                Integer g2 = k1i.g(str2);
                if (g2 != null) {
                    vu6Var.E = g2;
                    break;
                }
                break;
            case 2:
                Integer g3 = k1i.g(str2);
                if (g3 != null) {
                    vu6Var.o = g3;
                    break;
                }
                break;
            case 3:
                vu6Var.c = str2;
                break;
            case 4:
                vu6Var.F = str2;
                break;
            case 5:
                vu6Var.a = str2;
                break;
            case 6:
                vu6Var.g = str2;
                break;
            case 7:
                vu6Var.C = str2;
                break;
            case '\b':
                Integer g4 = k1i.g(str2);
                if (g4 != null) {
                    vu6Var.D = g4;
                    break;
                }
                break;
            case '\t':
                vu6Var.d = str2;
                break;
            case '\n':
                vu6Var.b = str2;
                break;
        }
    }

    @Override // rg7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jxf.class == obj.getClass()) {
            jxf jxfVar = (jxf) obj;
            if (this.a.equals(jxfVar.a) && this.b.equals(jxfVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + sr2.k(527, 31, this.a);
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
