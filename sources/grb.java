// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class grb extends qp5 {
    public final String b;
    public final is5 c;

    public grb(String str, String str2, se9 se9Var) {
        super(str);
        v2f.f(!se9Var.isEmpty());
        this.b = str2;
        is5 q = is5.q(se9Var);
        this.c = q;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // qp5, xj7
    public final void b(hx6 hx6Var) {
        char c;
        Integer valueOf;
        String str = this.a;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 2581856:
                if (str.equals("TPOS")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 2584864:
                if (str.equals("TSST")) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        is5 is5Var = this.c;
        try {
            switch (c) {
                case 0:
                case '\n':
                    hx6Var.c = (CharSequence) is5Var.get(0);
                    break;
                case 1:
                case 11:
                    hx6Var.A = (CharSequence) is5Var.get(0);
                    break;
                case 2:
                case '\r':
                    String str2 = (String) is5Var.get(0);
                    int parseInt = Integer.parseInt(str2.substring(2, 4));
                    int parseInt2 = Integer.parseInt(str2.substring(0, 2));
                    hx6Var.u = Integer.valueOf(parseInt);
                    hx6Var.v = Integer.valueOf(parseInt2);
                    break;
                case 3:
                case 18:
                    hx6Var.b = (CharSequence) is5Var.get(0);
                    break;
                case 4:
                case 19:
                    hx6Var.d = (CharSequence) is5Var.get(0);
                    break;
                case 5:
                case 20:
                    hx6Var.B = (CharSequence) is5Var.get(0);
                    break;
                case 6:
                case 22:
                    String str3 = (String) is5Var.get(0);
                    String str4 = gic.a;
                    String[] split = str3.split("/", -1);
                    int parseInt3 = Integer.parseInt(split[0]);
                    valueOf = split.length > 1 ? Integer.valueOf(Integer.parseInt(split[1])) : null;
                    hx6Var.o = Integer.valueOf(parseInt3);
                    hx6Var.p = valueOf;
                    break;
                case 7:
                case 17:
                    hx6Var.a = (CharSequence) is5Var.get(0);
                    break;
                case '\b':
                case 16:
                    hx6Var.z = (CharSequence) is5Var.get(0);
                    break;
                case '\t':
                case 24:
                    hx6Var.t = Integer.valueOf(Integer.parseInt((String) is5Var.get(0)));
                    break;
                case '\f':
                    Integer f = twe.f((String) is5Var.get(0));
                    if (f != null) {
                        String a = rp5.a(f.intValue());
                        if (a != null) {
                            hx6Var.F = a;
                            break;
                        }
                    } else {
                        hx6Var.F = (CharSequence) is5Var.get(0);
                        break;
                    }
                    break;
                case 14:
                    ArrayList d = d((String) is5Var.get(0));
                    int size = d.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                hx6Var.v = (Integer) d.get(2);
                            }
                        }
                        hx6Var.u = (Integer) d.get(1);
                    }
                    hx6Var.t = (Integer) d.get(0);
                    break;
                case 15:
                    ArrayList d2 = d((String) is5Var.get(0));
                    int size2 = d2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                hx6Var.y = (Integer) d2.get(2);
                            }
                        }
                        hx6Var.x = (Integer) d2.get(1);
                    }
                    hx6Var.w = (Integer) d2.get(0);
                    break;
                case 21:
                    String str5 = (String) is5Var.get(0);
                    String str6 = gic.a;
                    String[] split2 = str5.split("/", -1);
                    int parseInt4 = Integer.parseInt(split2[0]);
                    valueOf = split2.length > 1 ? Integer.valueOf(Integer.parseInt(split2[1])) : null;
                    hx6Var.D = Integer.valueOf(parseInt4);
                    hx6Var.E = valueOf;
                    break;
                case 23:
                    hx6Var.C = (CharSequence) is5Var.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || grb.class != obj.getClass()) {
            return false;
        }
        grb grbVar = (grb) obj;
        return this.a.equals(grbVar.a) && Objects.equals(this.b, grbVar.b) && this.c.equals(grbVar.c);
    }

    public final int hashCode() {
        int j = wt2.j(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((j + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // qp5
    public final String toString() {
        return this.a + ": description=" + this.b + ": values=" + this.c;
    }
}
