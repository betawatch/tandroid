// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class blb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final alb a = new alb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public blb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final hl0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(or5 or5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        klb klbVar = new klb();
        alb albVar = this.a;
        albVar.b(klbVar);
        yk6 bmbVar = new bmb();
        klbVar.b(bmbVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            ilb ilbVar = new ilb();
            if (i < arrayList.size()) {
                ilbVar.h = (glb) arrayList.get(i);
            }
            or5Var.a(str.trim(), ilbVar);
            ilbVar.g = true;
            bmbVar.b(ilbVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        yk6 yk6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            yk6 bmbVar2 = new bmb();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                ilb ilbVar2 = new ilb();
                if (i4 < arrayList.size()) {
                    ilbVar2.h = (glb) arrayList.get(i4);
                }
                or5Var.a(str2.trim(), ilbVar2);
                bmbVar2.b(ilbVar2);
                i4++;
            }
            if (yk6Var == null) {
                yk6Var = new clb();
                albVar.b(yk6Var);
            }
            yk6Var.b(bmbVar2);
        }
    }

    @Override // y1
    public final xl2 h(tq3 tq3Var) {
        if (tq3Var.a.toString().contains("|")) {
            return xl2.a(tq3Var.b);
        }
        return null;
    }
}
