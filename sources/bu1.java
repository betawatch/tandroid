// default package

import android.graphics.Typeface;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bu1 {
    public n57 a;
    public int b;
    public int c;
    public byte[] e;
    public boolean f;
    public boolean h;
    public String i;
    public ArrayList j;
    public t1d k;
    public boc l;
    public boolean m;
    public ArrayList n;
    public int o;
    public boolean g = false;
    public int d = -1;

    public bu1(int i, int i2, n57 n57Var) {
        a9c a9cVar;
        this.a = n57Var;
        this.b = i;
        this.c = i2;
        boolean z = false;
        if (n57Var != null && (a9cVar = n57Var.k) != null && a9cVar.rich_message != null) {
            z = true;
        }
        this.m = z;
        f();
    }

    public static bu1 b(int i, int i2, n57 n57Var) {
        if (n57Var == null) {
            return null;
        }
        n57.E0(n57Var.k);
        return new bu1(i, i2, n57Var);
    }

    public static bu1 c(n57 n57Var) {
        a9c a9cVar = n57Var.k;
        if (a9cVar == null) {
            return null;
        }
        if (a9cVar.message == null && (a9cVar == null || a9cVar.rich_message == null)) {
            return null;
        }
        return b(0, Math.min(rd7.w1(n57Var.K1).r4.f2.f(), d(n57Var)), n57Var);
    }

    public static int d(n57 n57Var) {
        CharSequence charSequence;
        a9c a9cVar = n57Var.k;
        if (a9cVar == null) {
            return 0;
        }
        if (a9cVar == null || a9cVar.rich_message == null) {
            String str = a9cVar.message;
            if (str == null) {
                return 0;
            }
            return str.length();
        }
        al9 al9Var = n57Var.z2;
        if (al9Var == null || (charSequence = al9Var.q) == null) {
            return 0;
        }
        return charSequence.length();
    }

    public final void a(n57 n57Var) {
        String str;
        int i;
        int i2;
        prc prcVar;
        boolean z = this.m;
        a9c a9cVar = n57Var.k;
        if (z) {
            if (a9cVar == null || (prcVar = a9cVar.rich_message) == null) {
                xc4.d("ReplyQuote.checkEdit: rich message is null");
                this.f = false;
                return;
            }
            this.a = n57Var;
            String str2 = this.i;
            if (str2 != null && !TextUtils.isEmpty(str2)) {
                ArrayList e = el9.e(prcVar);
                StringBuilder sb = new StringBuilder();
                int i3 = 0;
                while (true) {
                    if (i3 >= e.size()) {
                        break;
                    }
                    if (i3 > 0) {
                        sb.append('\n');
                    }
                    el9.b((qrc) e.get(i3), sb, null);
                    i3++;
                }
                if (sb.indexOf(str2) >= 0) {
                    int[] g = el9.c(n57Var) ? el9.g(n57Var, this.i, this.o) : null;
                    el9 l = g != null ? el9.l(g[0], g[1], n57Var) : null;
                    if (l != null) {
                        this.b = g[0];
                        this.c = g[1];
                        e(l.b, l.a);
                    } else {
                        this.b = -1;
                        this.c = -1;
                    }
                    this.f = false;
                    return;
                }
            }
            this.b = 0;
            this.c = Math.min(rd7.w1(n57Var.K1).r4.f2.f(), d(n57Var));
            this.f = true;
            return;
        }
        if (a9cVar == null || (str = a9cVar.message) == null) {
            xc4.d("ReplyQuote.checkEdit: message is null");
            this.f = false;
            return;
        }
        int i4 = this.c;
        if (i4 < this.b || i4 > str.length() || this.b > n57Var.k.message.length() || (i = this.b) < 0 || (i2 = this.c) < 0) {
            xc4.d("ReplyQuote.checkEdit: start/end are invalid (" + this.b + ", " + this.c + ", len=" + n57Var.k.message.length() + ")");
            this.f = false;
            return;
        }
        if (TextUtils.equals(this.i, n57Var.k.message.substring(i, i2))) {
            this.a = n57Var;
            f();
            this.f = false;
            return;
        }
        int indexOf = n57Var.k.message.indexOf(this.i);
        if (indexOf >= 0) {
            this.a = n57Var;
            this.c = (this.c - this.b) + indexOf;
            this.b = indexOf;
            f();
            this.f = false;
            return;
        }
        this.a = n57Var;
        this.b = 0;
        this.c = n57Var.k.message.length();
        f();
        this.f = true;
    }

    public final void e(int i, ArrayList arrayList) {
        this.n = arrayList;
        this.o = i;
        if (arrayList == null || arrayList.isEmpty()) {
            this.n = null;
            this.i = null;
            this.j = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            this.j = arrayList2;
            this.i = el9.i(arrayList, arrayList2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r5v13, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r5v14, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r5v15, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r5v17, types: [org.telegram.tgnet.TLObject] */
    public final void f() {
        a9c a9cVar;
        String str;
        int i;
        fdc fdcVar;
        int i2;
        if (this.m) {
            int i3 = this.b;
            if (i3 < 0 || (i2 = this.c) < 0) {
                return;
            }
            el9 l = el9.l(i3, i2, this.a);
            if (l != null) {
                e(l.b, l.a);
                return;
            }
            xc4.d("ReplyQuote: failed to build a rich quote (" + this.b + ", " + this.c + ")");
            e(0, null);
            return;
        }
        n57 n57Var = this.a;
        if (n57Var == null || (a9cVar = n57Var.k) == null || (str = a9cVar.message) == null) {
            xc4.d("ReplyQuote: message is null");
            return;
        }
        if (this.g) {
            t1d a0 = n57.a0(this.d, n57Var);
            if (a0 == null) {
                xc4.d("ReplyQuote: todo task is not found");
                return;
            } else {
                this.k = a0;
                return;
            }
        }
        if (this.h) {
            boc Y = n57.Y(n57Var, this.e);
            if (Y == null) {
                xc4.d("ReplyQuote: poll item is not found");
                return;
            } else {
                this.l = Y;
                return;
            }
        }
        int i4 = this.c;
        if (i4 < this.b || i4 > str.length() || this.b > this.a.k.message.length() || (i = this.b) < 0 || this.c < 0) {
            xc4.d("ReplyQuote: start/end are invalid (" + this.b + ", " + this.c + ", len=" + this.a.k.message.length() + ")");
            return;
        }
        String str2 = this.a.k.message;
        int max = Math.max(0, i);
        while (max < this.c && Character.isWhitespace(str2.charAt(max))) {
            max++;
        }
        int min = Math.min(this.c, str2.length());
        while (min > max && Character.isWhitespace(str2.charAt(min - 1))) {
            min--;
        }
        if (max == min) {
            xc4.d("ReplyQuote: message is full of whitespace");
            return;
        }
        this.i = this.a.k.message.substring(max, min);
        ArrayList arrayList = this.j;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<wcc> arrayList2 = this.a.k.entities;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        for (int i5 = 0; i5 < this.a.k.entities.size(); i5++) {
            wcc wccVar = this.a.k.entities.get(i5);
            int i6 = wccVar.offset;
            int i7 = wccVar.length + i6;
            Typeface typeface = pm.a;
            if (Math.max(max, min) >= Math.min(i6, i7) && Math.max(i6, i7) >= Math.min(max, min)) {
                if (wccVar instanceof bdc) {
                    fdcVar = new bdc();
                } else if (wccVar instanceof mdc) {
                    fdcVar = new mdc();
                } else if (wccVar instanceof wdc) {
                    fdcVar = new wdc();
                } else if (wccVar instanceof tdc) {
                    fdcVar = new tdc();
                } else if (wccVar instanceof sdc) {
                    fdcVar = new sdc();
                } else if (wccVar instanceof fdc) {
                    fdc fdcVar2 = new fdc();
                    fdc fdcVar3 = (fdc) wccVar;
                    fdcVar2.document_id = fdcVar3.document_id;
                    fdcVar2.document = fdcVar3.document;
                    fdcVar = fdcVar2;
                }
                int i8 = wccVar.offset;
                int i9 = i8 - max;
                int i10 = (i8 + wccVar.length) - max;
                if ((i9 >= 0 || i10 >= 0) && (i9 <= min || i10 <= min)) {
                    fdcVar.offset = Math.max(0, i9);
                    fdcVar.length = Math.min(i10, min - max) - fdcVar.offset;
                    ArrayList arrayList3 = this.j;
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        this.j = arrayList3;
                    }
                    arrayList3.add(fdcVar);
                }
            }
        }
    }
}
