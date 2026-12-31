// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hpe extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final gpe a = new gpe();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public hpe(ArrayList arrayList, ArrayList arrayList2) {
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
    public final cm0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(bt5 bt5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        rpe rpeVar = new rpe();
        gpe gpeVar = this.a;
        gpeVar.b(rpeVar);
        an6 hqeVar = new hqe();
        rpeVar.b(hqeVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            ppe ppeVar = new ppe();
            if (i < arrayList.size()) {
                ppeVar.h = (npe) arrayList.get(i);
            }
            bt5Var.a(str.trim(), ppeVar);
            ppeVar.g = true;
            hqeVar.b(ppeVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        an6 an6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            an6 hqeVar2 = new hqe();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                ppe ppeVar2 = new ppe();
                if (i4 < arrayList.size()) {
                    ppeVar2.h = (npe) arrayList.get(i4);
                }
                bt5Var.a(str2.trim(), ppeVar2);
                hqeVar2.b(ppeVar2);
                i4++;
            }
            if (an6Var == null) {
                an6Var = new ipe();
                gpeVar.b(an6Var);
            }
            an6Var.b(hqeVar2);
        }
    }

    @Override // x1
    public final yk2 h(mr3 mr3Var) {
        if (mr3Var.a.toString().contains("|")) {
            return yk2.a(mr3Var.b);
        }
        return null;
    }
}
