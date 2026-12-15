// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class csb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final bsb a = new bsb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public csb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final rl0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(cw5 cw5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        nsb nsbVar = new nsb();
        bsb bsbVar = this.a;
        bsbVar.b(nsbVar);
        rp6 etbVar = new etb();
        nsbVar.b(etbVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            lsb lsbVar = new lsb();
            if (i < arrayList.size()) {
                lsbVar.h = (jsb) arrayList.get(i);
            }
            cw5Var.a(str.trim(), lsbVar);
            lsbVar.g = true;
            etbVar.b(lsbVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        rp6 rp6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            rp6 etbVar2 = new etb();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                lsb lsbVar2 = new lsb();
                if (i4 < arrayList.size()) {
                    lsbVar2.h = (jsb) arrayList.get(i4);
                }
                cw5Var.a(str2.trim(), lsbVar2);
                etbVar2.b(lsbVar2);
                i4++;
            }
            if (rp6Var == null) {
                rp6Var = new dsb();
                bsbVar.b(rp6Var);
            }
            rp6Var.b(etbVar2);
        }
    }

    @Override // y1
    public final cn2 h(ls3 ls3Var) {
        if (ls3Var.a.toString().contains("|")) {
            return cn2.a(ls3Var.b);
        }
        return null;
    }
}
