// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kqb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final jqb a = new jqb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public kqb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final void g(fv5 fv5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        uqb uqbVar = new uqb();
        jqb jqbVar = this.a;
        jqbVar.b(uqbVar);
        uo6 lrbVar = new lrb();
        uqbVar.b(lrbVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            sqb sqbVar = new sqb();
            if (i < arrayList.size()) {
                sqbVar.h = (qqb) arrayList.get(i);
            }
            fv5Var.a(str.trim(), sqbVar);
            sqbVar.g = true;
            lrbVar.b(sqbVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        uo6 uo6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            uo6 lrbVar2 = new lrb();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                sqb sqbVar2 = new sqb();
                if (i4 < arrayList.size()) {
                    sqbVar2.h = (qqb) arrayList.get(i4);
                }
                fv5Var.a(str2.trim(), sqbVar2);
                lrbVar2.b(sqbVar2);
                i4++;
            }
            if (uo6Var == null) {
                uo6Var = new lqb();
                jqbVar.b(uo6Var);
            }
            uo6Var.b(lrbVar2);
        }
    }

    @Override // y1
    public final qm2 h(vr3 vr3Var) {
        if (vr3Var.a.toString().contains("|")) {
            return qm2.a(vr3Var.b);
        }
        return null;
    }
}
