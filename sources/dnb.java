// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dnb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final cnb a = new cnb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public dnb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final void g(ts5 ts5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        nnb nnbVar = new nnb();
        cnb cnbVar = this.a;
        cnbVar.b(nnbVar);
        fm6 eobVar = new eob();
        nnbVar.b(eobVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            lnb lnbVar = new lnb();
            if (i < arrayList.size()) {
                lnbVar.h = (jnb) arrayList.get(i);
            }
            ts5Var.a(str.trim(), lnbVar);
            lnbVar.g = true;
            eobVar.b(lnbVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        fm6 fm6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            fm6 eobVar2 = new eob();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                lnb lnbVar2 = new lnb();
                if (i4 < arrayList.size()) {
                    lnbVar2.h = (jnb) arrayList.get(i4);
                }
                ts5Var.a(str2.trim(), lnbVar2);
                eobVar2.b(lnbVar2);
                i4++;
            }
            if (fm6Var == null) {
                fm6Var = new enb();
                cnbVar.b(fm6Var);
            }
            fm6Var.b(eobVar2);
        }
    }

    @Override // y1
    public final tl2 h(uq3 uq3Var) {
        if (uq3Var.a.toString().contains("|")) {
            return tl2.a(uq3Var.b);
        }
        return null;
    }
}
