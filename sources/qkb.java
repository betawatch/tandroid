// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qkb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final pkb a = new pkb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public qkb(ArrayList arrayList, ArrayList arrayList2) {
        this.c = arrayList;
        this.d = arrayList2;
    }

    public static ArrayList i(CharSequence charSequence) {
        String trim = charSequence.toString().trim();
        if (trim.startsWith("|")) {
            trim = trim.substring(1);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < trim.length()) {
            char charAt = trim.charAt(i);
            if (charAt == '\\') {
                int i2 = i + 1;
                if (i2 >= trim.length() || trim.charAt(i2) != '|') {
                    sb.append('\\');
                } else {
                    sb.append('|');
                    i = i2;
                }
            } else if (charAt != '|') {
                sb.append(charAt);
            } else {
                arrayList.add(sb.toString());
                sb.setLength(0);
            }
            i++;
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        if (this.e) {
            this.e = false;
        } else {
            this.b.add(charSequence);
        }
    }

    @Override // y1
    public final hk0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(sq5 sq5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        zkb zkbVar = new zkb();
        pkb pkbVar = this.a;
        pkbVar.b(zkbVar);
        dk6 qlbVar = new qlb();
        zkbVar.b(qlbVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            xkb xkbVar = new xkb();
            if (i < arrayList.size()) {
                xkbVar.h = (vkb) arrayList.get(i);
            }
            sq5Var.a(str.trim(), xkbVar);
            xkbVar.g = true;
            qlbVar.b(xkbVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        dk6 dk6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            dk6 qlbVar2 = new qlb();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                xkb xkbVar2 = new xkb();
                if (i4 < arrayList.size()) {
                    xkbVar2.h = (vkb) arrayList.get(i4);
                }
                sq5Var.a(str2.trim(), xkbVar2);
                qlbVar2.b(xkbVar2);
                i4++;
            }
            if (dk6Var == null) {
                dk6Var = new rkb();
                pkbVar.b(dk6Var);
            }
            dk6Var.b(qlbVar2);
        }
    }

    @Override // y1
    public final zk2 h(wp3 wp3Var) {
        if (wp3Var.a.toString().contains("|")) {
            return zk2.a(wp3Var.b);
        }
        return null;
    }
}
