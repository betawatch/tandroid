// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class l2c extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final k2c a = new k2c();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public l2c(ArrayList arrayList, ArrayList arrayList2) {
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
    public final in0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(h26 h26Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        v2c v2cVar = new v2c();
        k2c k2cVar = this.a;
        k2cVar.b(v2cVar);
        lw6 m3cVar = new m3c();
        v2cVar.b(m3cVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            t2c t2cVar = new t2c();
            if (i < arrayList.size()) {
                t2cVar.h = (r2c) arrayList.get(i);
            }
            h26Var.a(str.trim(), t2cVar);
            t2cVar.g = true;
            m3cVar.b(t2cVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        lw6 lw6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            lw6 m3cVar2 = new m3c();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                t2c t2cVar2 = new t2c();
                if (i4 < arrayList.size()) {
                    t2cVar2.h = (r2c) arrayList.get(i4);
                }
                h26Var.a(str2.trim(), t2cVar2);
                m3cVar2.b(t2cVar2);
                i4++;
            }
            if (lw6Var == null) {
                lw6Var = new m2c();
                k2cVar.b(lw6Var);
            }
            lw6Var.b(m3cVar2);
        }
    }

    @Override // x1
    public final hp2 h(iw3 iw3Var) {
        if (iw3Var.a.toString().contains("|")) {
            return hp2.a(iw3Var.b);
        }
        return null;
    }
}
