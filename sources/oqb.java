// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class oqb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final nqb a = new nqb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public oqb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final ql0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(gv5 gv5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        yqb yqbVar = new yqb();
        nqb nqbVar = this.a;
        nqbVar.b(yqbVar);
        vo6 prbVar = new prb();
        yqbVar.b(prbVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            wqb wqbVar = new wqb();
            if (i < arrayList.size()) {
                wqbVar.h = (uqb) arrayList.get(i);
            }
            gv5Var.a(str.trim(), wqbVar);
            wqbVar.g = true;
            prbVar.b(wqbVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        vo6 vo6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            vo6 prbVar2 = new prb();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                wqb wqbVar2 = new wqb();
                if (i4 < arrayList.size()) {
                    wqbVar2.h = (uqb) arrayList.get(i4);
                }
                gv5Var.a(str2.trim(), wqbVar2);
                prbVar2.b(wqbVar2);
                i4++;
            }
            if (vo6Var == null) {
                vo6Var = new pqb();
                nqbVar.b(vo6Var);
            }
            vo6Var.b(prbVar2);
        }
    }

    @Override // y1
    public final qm2 h(xr3 xr3Var) {
        if (xr3Var.a.toString().contains("|")) {
            return qm2.a(xr3Var.b);
        }
        return null;
    }
}
