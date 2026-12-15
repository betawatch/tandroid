// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pvb extends hs5 {
    public final String b;
    public final zu5 c;

    public pvb(String str, String str2, ji9 ji9Var) {
        super(str);
        m7f.f(!ji9Var.isEmpty());
        this.b = str2;
        zu5 q = zu5.q(ji9Var);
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
    @Override // hs5, jm7
    public final void b(rz6 rz6Var) {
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
        zu5 zu5Var = this.c;
        try {
            switch (c) {
                case 0:
                case '\n':
                    rz6Var.c = (CharSequence) zu5Var.get(0);
                    break;
                case 1:
                case 11:
                    rz6Var.A = (CharSequence) zu5Var.get(0);
                    break;
                case 2:
                case '\r':
                    String str2 = (String) zu5Var.get(0);
                    int parseInt = Integer.parseInt(str2.substring(2, 4));
                    int parseInt2 = Integer.parseInt(str2.substring(0, 2));
                    rz6Var.u = Integer.valueOf(parseInt);
                    rz6Var.v = Integer.valueOf(parseInt2);
                    break;
                case 3:
                case 18:
                    rz6Var.b = (CharSequence) zu5Var.get(0);
                    break;
                case 4:
                case 19:
                    rz6Var.d = (CharSequence) zu5Var.get(0);
                    break;
                case 5:
                case 20:
                    rz6Var.B = (CharSequence) zu5Var.get(0);
                    break;
                case 6:
                case 22:
                    String str3 = (String) zu5Var.get(0);
                    String str4 = pmc.a;
                    String[] split = str3.split("/", -1);
                    int parseInt3 = Integer.parseInt(split[0]);
                    valueOf = split.length > 1 ? Integer.valueOf(Integer.parseInt(split[1])) : null;
                    rz6Var.o = Integer.valueOf(parseInt3);
                    rz6Var.p = valueOf;
                    break;
                case 7:
                case 17:
                    rz6Var.a = (CharSequence) zu5Var.get(0);
                    break;
                case '\b':
                case 16:
                    rz6Var.z = (CharSequence) zu5Var.get(0);
                    break;
                case '\t':
                case 24:
                    rz6Var.t = Integer.valueOf(Integer.parseInt((String) zu5Var.get(0)));
                    break;
                case '\f':
                    Integer f = h1f.f((String) zu5Var.get(0));
                    if (f != null) {
                        String a = is5.a(f.intValue());
                        if (a != null) {
                            rz6Var.F = a;
                            break;
                        }
                    } else {
                        rz6Var.F = (CharSequence) zu5Var.get(0);
                        break;
                    }
                    break;
                case 14:
                    ArrayList d = d((String) zu5Var.get(0));
                    int size = d.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                rz6Var.v = (Integer) d.get(2);
                            }
                        }
                        rz6Var.u = (Integer) d.get(1);
                    }
                    rz6Var.t = (Integer) d.get(0);
                    break;
                case 15:
                    ArrayList d2 = d((String) zu5Var.get(0));
                    int size2 = d2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                rz6Var.y = (Integer) d2.get(2);
                            }
                        }
                        rz6Var.x = (Integer) d2.get(1);
                    }
                    rz6Var.w = (Integer) d2.get(0);
                    break;
                case 21:
                    String str5 = (String) zu5Var.get(0);
                    String str6 = pmc.a;
                    String[] split2 = str5.split("/", -1);
                    int parseInt4 = Integer.parseInt(split2[0]);
                    valueOf = split2.length > 1 ? Integer.valueOf(Integer.parseInt(split2[1])) : null;
                    rz6Var.D = Integer.valueOf(parseInt4);
                    rz6Var.E = valueOf;
                    break;
                case 23:
                    rz6Var.C = (CharSequence) zu5Var.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pvb.class != obj.getClass()) {
            return false;
        }
        pvb pvbVar = (pvb) obj;
        return this.a.equals(pvbVar.a) && Objects.equals(this.b, pvbVar.b) && this.c.equals(pvbVar.c);
    }

    public final int hashCode() {
        int h = zu2.h(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((h + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // hs5
    public final String toString() {
        return this.a + ": description=" + this.b + ": values=" + this.c;
    }
}
