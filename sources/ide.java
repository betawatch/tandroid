// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ide extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final hde a = new hde();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public ide(ArrayList arrayList, ArrayList arrayList2) {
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
    public final void g(jw5 jw5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        sde sdeVar = new sde();
        hde hdeVar = this.a;
        hdeVar.b(sdeVar);
        wp6 ieeVar = new iee();
        sdeVar.b(ieeVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            qde qdeVar = new qde();
            if (i < arrayList.size()) {
                qdeVar.h = (ode) arrayList.get(i);
            }
            jw5Var.a(str.trim(), qdeVar);
            qdeVar.g = true;
            ieeVar.b(qdeVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        wp6 wp6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            wp6 ieeVar2 = new iee();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                qde qdeVar2 = new qde();
                if (i4 < arrayList.size()) {
                    qdeVar2.h = (ode) arrayList.get(i4);
                }
                jw5Var.a(str2.trim(), qdeVar2);
                ieeVar2.b(qdeVar2);
                i4++;
            }
            if (wp6Var == null) {
                wp6Var = new jde();
                hdeVar.b(wp6Var);
            }
            wp6Var.b(ieeVar2);
        }
    }

    @Override // x1
    public final km2 h(bt3 bt3Var) {
        if (bt3Var.a.toString().contains("|")) {
            return km2.a(bt3Var.b);
        }
        return null;
    }
}
