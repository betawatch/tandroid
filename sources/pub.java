// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class pub extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final oub a = new oub();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public pub(ArrayList arrayList, ArrayList arrayList2) {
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
    public final void g(pw5 pw5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        zub zubVar = new zub();
        oub oubVar = this.a;
        oubVar.b(zubVar);
        jq6 qvbVar = new qvb();
        zubVar.b(qvbVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            xub xubVar = new xub();
            if (i < arrayList.size()) {
                xubVar.h = (vub) arrayList.get(i);
            }
            pw5Var.a(str.trim(), xubVar);
            xubVar.g = true;
            qvbVar.b(xubVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        jq6 jq6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            jq6 qvbVar2 = new qvb();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                xub xubVar2 = new xub();
                if (i4 < arrayList.size()) {
                    xubVar2.h = (vub) arrayList.get(i4);
                }
                pw5Var.a(str2.trim(), xubVar2);
                qvbVar2.b(xubVar2);
                i4++;
            }
            if (jq6Var == null) {
                jq6Var = new qub();
                oubVar.b(jq6Var);
            }
            jq6Var.b(qvbVar2);
        }
    }

    @Override // y1
    public final an2 h(ps3 ps3Var) {
        if (ps3Var.a.toString().contains("|")) {
            return an2.a(ps3Var.b);
        }
        return null;
    }
}
