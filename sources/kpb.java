// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kpb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final jpb a = new jpb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public kpb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final fl0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(vt5 vt5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        upb upbVar = new upb();
        jpb jpbVar = this.a;
        jpbVar.b(upbVar);
        jn6 lqbVar = new lqb();
        upbVar.b(lqbVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            spb spbVar = new spb();
            if (i < arrayList.size()) {
                spbVar.h = (qpb) arrayList.get(i);
            }
            vt5Var.a(str.trim(), spbVar);
            spbVar.g = true;
            lqbVar.b(spbVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        jn6 jn6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            jn6 lqbVar2 = new lqb();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                spb spbVar2 = new spb();
                if (i4 < arrayList.size()) {
                    spbVar2.h = (qpb) arrayList.get(i4);
                }
                vt5Var.a(str2.trim(), spbVar2);
                lqbVar2.b(spbVar2);
                i4++;
            }
            if (jn6Var == null) {
                jn6Var = new lpb();
                jpbVar.b(jn6Var);
            }
            jn6Var.b(lqbVar2);
        }
    }

    @Override // y1
    public final hm2 h(pr3 pr3Var) {
        if (pr3Var.a.toString().contains("|")) {
            return hm2.a(pr3Var.b);
        }
        return null;
    }
}
