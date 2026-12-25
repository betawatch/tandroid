// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class f1c extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final e1c a = new e1c();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public f1c(ArrayList arrayList, ArrayList arrayList2) {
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

    @Override // x1
    public final void a(CharSequence charSequence) {
        if (this.e) {
            this.e = false;
        } else {
            this.b.add(charSequence);
        }
    }

    @Override // x1
    public final hn0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(d26 d26Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        p1c p1cVar = new p1c();
        e1c e1cVar = this.a;
        e1cVar.b(p1cVar);
        iw6 g2cVar = new g2c();
        p1cVar.b(g2cVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            n1c n1cVar = new n1c();
            if (i < arrayList.size()) {
                n1cVar.h = (l1c) arrayList.get(i);
            }
            d26Var.a(str.trim(), n1cVar);
            n1cVar.g = true;
            g2cVar.b(n1cVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        iw6 iw6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            iw6 g2cVar2 = new g2c();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                n1c n1cVar2 = new n1c();
                if (i4 < arrayList.size()) {
                    n1cVar2.h = (l1c) arrayList.get(i4);
                }
                d26Var.a(str2.trim(), n1cVar2);
                g2cVar2.b(n1cVar2);
                i4++;
            }
            if (iw6Var == null) {
                iw6Var = new g1c();
                e1cVar.b(iw6Var);
            }
            iw6Var.b(g2cVar2);
        }
    }

    @Override // x1
    public final fp2 h(gw3 gw3Var) {
        if (gw3Var.a.toString().contains("|")) {
            return fp2.a(gw3Var.b);
        }
        return null;
    }
}
