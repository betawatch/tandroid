// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hkd extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final gkd a = new gkd();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public hkd(ArrayList arrayList, ArrayList arrayList2) {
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
    public final en0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(x16 x16Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        rkd rkdVar = new rkd();
        gkd gkdVar = this.a;
        gkdVar.b(rkdVar);
        cw6 ildVar = new ild();
        rkdVar.b(ildVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            pkd pkdVar = new pkd();
            if (i < arrayList.size()) {
                pkdVar.h = (nkd) arrayList.get(i);
            }
            x16Var.a(str.trim(), pkdVar);
            pkdVar.g = true;
            ildVar.b(pkdVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        cw6 cw6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            cw6 ildVar2 = new ild();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                pkd pkdVar2 = new pkd();
                if (i4 < arrayList.size()) {
                    pkdVar2.h = (nkd) arrayList.get(i4);
                }
                x16Var.a(str2.trim(), pkdVar2);
                ildVar2.b(pkdVar2);
                i4++;
            }
            if (cw6Var == null) {
                cw6Var = new ikd();
                gkdVar.b(cw6Var);
            }
            cw6Var.b(ildVar2);
        }
    }

    @Override // x1
    public final yo2 h(bw3 bw3Var) {
        if (bw3Var.a.toString().contains("|")) {
            return yo2.a(bw3Var.b);
        }
        return null;
    }
}
