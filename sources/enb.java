// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class enb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final dnb a = new dnb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public enb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final sk0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(ss5 ss5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        onb onbVar = new onb();
        dnb dnbVar = this.a;
        dnbVar.b(onbVar);
        em6 fobVar = new fob();
        onbVar.b(fobVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            mnb mnbVar = new mnb();
            if (i < arrayList.size()) {
                mnbVar.h = (knb) arrayList.get(i);
            }
            ss5Var.a(str.trim(), mnbVar);
            mnbVar.g = true;
            fobVar.b(mnbVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        em6 em6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            em6 fobVar2 = new fob();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                mnb mnbVar2 = new mnb();
                if (i4 < arrayList.size()) {
                    mnbVar2.h = (knb) arrayList.get(i4);
                }
                ss5Var.a(str2.trim(), mnbVar2);
                fobVar2.b(mnbVar2);
                i4++;
            }
            if (em6Var == null) {
                em6Var = new fnb();
                dnbVar.b(em6Var);
            }
            em6Var.b(fobVar2);
        }
    }

    @Override // y1
    public final tl2 h(tq3 tq3Var) {
        if (tq3Var.a.toString().contains("|")) {
            return tl2.a(tq3Var.b);
        }
        return null;
    }
}
