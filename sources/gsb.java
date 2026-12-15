// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gsb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final fsb a = new fsb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public gsb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final void g(dw5 dw5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        qsb qsbVar = new qsb();
        fsb fsbVar = this.a;
        fsbVar.b(qsbVar);
        sp6 htbVar = new htb();
        qsbVar.b(htbVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            osb osbVar = new osb();
            if (i < arrayList.size()) {
                osbVar.h = (msb) arrayList.get(i);
            }
            dw5Var.a(str.trim(), osbVar);
            osbVar.g = true;
            htbVar.b(osbVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        sp6 sp6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            sp6 htbVar2 = new htb();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                osb osbVar2 = new osb();
                if (i4 < arrayList.size()) {
                    osbVar2.h = (msb) arrayList.get(i4);
                }
                dw5Var.a(str2.trim(), osbVar2);
                htbVar2.b(osbVar2);
                i4++;
            }
            if (sp6Var == null) {
                sp6Var = new hsb();
                fsbVar.b(sp6Var);
            }
            sp6Var.b(htbVar2);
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
