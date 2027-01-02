// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mpe extends x1 {
    public final ArrayList c;
    public final ArrayList d;
    public final lpe a = new lpe();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public mpe(ArrayList arrayList, ArrayList arrayList2) {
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
    public final zl0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(dr5 dr5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        wpe wpeVar = new wpe();
        lpe lpeVar = this.a;
        lpeVar.b(wpeVar);
        wk6 mqeVar = new mqe();
        wpeVar.b(mqeVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            upe upeVar = new upe();
            if (i < arrayList.size()) {
                upeVar.h = (spe) arrayList.get(i);
            }
            dr5Var.a(str.trim(), upeVar);
            upeVar.g = true;
            mqeVar.b(upeVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        wk6 wk6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            wk6 mqeVar2 = new mqe();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                upe upeVar2 = new upe();
                if (i4 < arrayList.size()) {
                    upeVar2.h = (spe) arrayList.get(i4);
                }
                dr5Var.a(str2.trim(), upeVar2);
                mqeVar2.b(upeVar2);
                i4++;
            }
            if (wk6Var == null) {
                wk6Var = new npe();
                lpeVar.b(wk6Var);
            }
            wk6Var.b(mqeVar2);
        }
    }

    @Override // x1
    public final ck2 h(cq3 cq3Var) {
        if (cq3Var.a.toString().contains("|")) {
            return ck2.a(cq3Var.b);
        }
        return null;
    }
}
