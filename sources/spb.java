// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class spb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final rpb a = new rpb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public spb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final ll0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(cu5 cu5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        cqb cqbVar = new cqb();
        rpb rpbVar = this.a;
        rpbVar.b(cqbVar);
        pn6 tqbVar = new tqb();
        cqbVar.b(tqbVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            aqb aqbVar = new aqb();
            if (i < arrayList.size()) {
                aqbVar.h = (ypb) arrayList.get(i);
            }
            cu5Var.a(str.trim(), aqbVar);
            aqbVar.g = true;
            tqbVar.b(aqbVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        pn6 pn6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            pn6 tqbVar2 = new tqb();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                aqb aqbVar2 = new aqb();
                if (i4 < arrayList.size()) {
                    aqbVar2.h = (ypb) arrayList.get(i4);
                }
                cu5Var.a(str2.trim(), aqbVar2);
                tqbVar2.b(aqbVar2);
                i4++;
            }
            if (pn6Var == null) {
                pn6Var = new tpb();
                rpbVar.b(pn6Var);
            }
            pn6Var.b(tqbVar2);
        }
    }

    @Override // y1
    public final lm2 h(tr3 tr3Var) {
        if (tr3Var.a.toString().contains("|")) {
            return lm2.a(tr3Var.b);
        }
        return null;
    }
}
