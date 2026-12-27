// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qld extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final pld a = new pld();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public qld(ArrayList arrayList, ArrayList arrayList2) {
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
    public final en0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(z16 z16Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        amd amdVar = new amd();
        pld pldVar = this.a;
        pldVar.b(amdVar);
        ew6 rmdVar = new rmd();
        amdVar.b(rmdVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            yld yldVar = new yld();
            if (i < arrayList.size()) {
                yldVar.h = (wld) arrayList.get(i);
            }
            z16Var.a(str.trim(), yldVar);
            yldVar.g = true;
            rmdVar.b(yldVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        ew6 ew6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            ew6 rmdVar2 = new rmd();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                yld yldVar2 = new yld();
                if (i4 < arrayList.size()) {
                    yldVar2.h = (wld) arrayList.get(i4);
                }
                z16Var.a(str2.trim(), yldVar2);
                rmdVar2.b(yldVar2);
                i4++;
            }
            if (ew6Var == null) {
                ew6Var = new rld();
                pldVar.b(ew6Var);
            }
            ew6Var.b(rmdVar2);
        }
    }

    @Override // x1
    public final zo2 h(cw3 cw3Var) {
        if (cw3Var.a.toString().contains("|")) {
            return zo2.a(cw3Var.b);
        }
        return null;
    }
}
