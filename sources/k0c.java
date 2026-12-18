// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k0c extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final j0c a = new j0c();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public k0c(ArrayList arrayList, ArrayList arrayList2) {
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
    public final hm0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(a16 a16Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        u0c u0cVar = new u0c();
        j0c j0cVar = this.a;
        j0cVar.b(u0cVar);
        bv6 l1cVar = new l1c();
        u0cVar.b(l1cVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            s0c s0cVar = new s0c();
            if (i < arrayList.size()) {
                s0cVar.h = (q0c) arrayList.get(i);
            }
            a16Var.a(str.trim(), s0cVar);
            s0cVar.g = true;
            l1cVar.b(s0cVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        bv6 bv6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            bv6 l1cVar2 = new l1c();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                s0c s0cVar2 = new s0c();
                if (i4 < arrayList.size()) {
                    s0cVar2.h = (q0c) arrayList.get(i4);
                }
                a16Var.a(str2.trim(), s0cVar2);
                l1cVar2.b(s0cVar2);
                i4++;
            }
            if (bv6Var == null) {
                bv6Var = new l0c();
                j0cVar.b(bv6Var);
            }
            bv6Var.b(l1cVar2);
        }
    }

    @Override // x1
    public final fo2 h(bv3 bv3Var) {
        if (bv3Var.a.toString().contains("|")) {
            return fo2.a(bv3Var.b);
        }
        return null;
    }
}
