// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jsb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final isb a = new isb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public jsb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final void g(fw5 fw5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        tsb tsbVar = new tsb();
        isb isbVar = this.a;
        isbVar.b(tsbVar);
        up6 ktbVar = new ktb();
        tsbVar.b(ktbVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            rsb rsbVar = new rsb();
            if (i < arrayList.size()) {
                rsbVar.h = (psb) arrayList.get(i);
            }
            fw5Var.a(str.trim(), rsbVar);
            rsbVar.g = true;
            ktbVar.b(rsbVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        up6 up6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            up6 ktbVar2 = new ktb();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                rsb rsbVar2 = new rsb();
                if (i4 < arrayList.size()) {
                    rsbVar2.h = (psb) arrayList.get(i4);
                }
                fw5Var.a(str2.trim(), rsbVar2);
                ktbVar2.b(rsbVar2);
                i4++;
            }
            if (up6Var == null) {
                up6Var = new ksb();
                isbVar.b(up6Var);
            }
            up6Var.b(ktbVar2);
        }
    }

    @Override // y1
    public final cn2 h(ms3 ms3Var) {
        if (ms3Var.a.toString().contains("|")) {
            return cn2.a(ms3Var.b);
        }
        return null;
    }
}
