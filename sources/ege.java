// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ege extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final dge a = new dge();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public ege(ArrayList arrayList, ArrayList arrayList2) {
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
    public final im0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(lw5 lw5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        oge ogeVar = new oge();
        dge dgeVar = this.a;
        dgeVar.b(ogeVar);
        rq6 eheVar = new ehe();
        ogeVar.b(eheVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            mge mgeVar = new mge();
            if (i < arrayList.size()) {
                mgeVar.h = (kge) arrayList.get(i);
            }
            lw5Var.a(str.trim(), mgeVar);
            mgeVar.g = true;
            eheVar.b(mgeVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        rq6 rq6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            rq6 eheVar2 = new ehe();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                mge mgeVar2 = new mge();
                if (i4 < arrayList.size()) {
                    mgeVar2.h = (kge) arrayList.get(i4);
                }
                lw5Var.a(str2.trim(), mgeVar2);
                eheVar2.b(mgeVar2);
                i4++;
            }
            if (rq6Var == null) {
                rq6Var = new fge();
                dgeVar.b(rq6Var);
            }
            rq6Var.b(eheVar2);
        }
    }

    @Override // x1
    public final lm2 h(ct3 ct3Var) {
        if (ct3Var.a.toString().contains("|")) {
            return lm2.a(ct3Var.b);
        }
        return null;
    }
}
