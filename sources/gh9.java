// default package

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class gh9 {
    public final dk8 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final vf9 g = new vf9(this, 2);
    public fh9 d = b();

    public gh9(dk8 dk8Var) {
        this.a = dk8Var;
    }

    public static void e(oic oicVar) {
        if (oicVar != null) {
            if (oicVar.text == null) {
                oicVar.text = new fsc();
            }
            if (oicVar.caption == null) {
                rkc rkcVar = new rkc();
                rkcVar.text = new fsc();
                rkcVar.credit = new fsc();
                oicVar.caption = rkcVar;
            }
            int i = 0;
            if (oicVar instanceof vic) {
                vic vicVar = (vic) oicVar;
                if (vicVar.caption_text == null) {
                    vicVar.caption_text = new fsc();
                }
            } else if (oicVar instanceof wic) {
                wic wicVar = (wic) oicVar;
                ArrayList<oic> arrayList = wicVar.blocks;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    wicVar.blocks = arrayList;
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    oic oicVar2 = arrayList.get(i2);
                    i2++;
                    e(oicVar2);
                }
                if (wicVar.caption_text == null) {
                    wicVar.caption_text = new fsc();
                }
            } else if (oicVar instanceof ekc) {
                ekc ekcVar = (ekc) oicVar;
                if (ekcVar.caption_text == null) {
                    ekcVar.caption_text = new fsc();
                }
            }
            if (oicVar instanceof dkc) {
                dkc dkcVar = (dkc) oicVar;
                if (dkcVar.language == null) {
                    dkcVar.language = "";
                    return;
                }
                return;
            }
            if (oicVar instanceof xjc) {
                xjc xjcVar = (xjc) oicVar;
                if (xjcVar.source == null) {
                    xjcVar.source = "";
                    return;
                }
                return;
            }
            if (oicVar instanceof wjc) {
                wjc wjcVar = (wjc) oicVar;
                if (wjcVar.geo == null) {
                    wjcVar.geo = new gwb();
                    return;
                }
                return;
            }
            if (oicVar instanceof kkc) {
                kkc kkcVar = (kkc) oicVar;
                if (kkcVar.title == null) {
                    kkcVar.title = new fsc();
                }
                ArrayList<elc> arrayList2 = kkcVar.rows;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    kkcVar.rows = arrayList2;
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    elc elcVar = arrayList2.get(i3);
                    i3++;
                    elc elcVar2 = elcVar;
                    if (elcVar2 != null) {
                        ArrayList<dlc> arrayList3 = elcVar2.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            elcVar2.cells = arrayList3;
                        }
                        int size3 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            dlc dlcVar = arrayList3.get(i4);
                            i4++;
                            dlc dlcVar2 = dlcVar;
                            if (dlcVar2 != null && dlcVar2.text == null) {
                                dlcVar2.text = new fsc();
                            }
                        }
                    }
                }
                return;
            }
            if (oicVar instanceof zic) {
                zic zicVar = (zic) oicVar;
                ArrayList<qkc> arrayList4 = zicVar.buttons;
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList<>();
                    zicVar.buttons = arrayList4;
                }
                int size4 = arrayList4.size();
                while (i < size4) {
                    qkc qkcVar = arrayList4.get(i);
                    i++;
                    qkc qkcVar2 = qkcVar;
                    if (qkcVar2 != null && qkcVar2.text == null) {
                        qkcVar2.text = new fsc();
                    }
                }
                return;
            }
            if (oicVar instanceof bjc) {
                bjc bjcVar = (bjc) oicVar;
                ArrayList<oic> arrayList5 = bjcVar.items;
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList<>();
                    bjcVar.items = arrayList5;
                }
                int size5 = arrayList5.size();
                while (i < size5) {
                    oic oicVar3 = arrayList5.get(i);
                    i++;
                    e(oicVar3);
                }
                return;
            }
            if (oicVar instanceof gkc) {
                gkc gkcVar = (gkc) oicVar;
                ArrayList<oic> arrayList6 = gkcVar.items;
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList<>();
                    gkcVar.items = arrayList6;
                }
                int size6 = arrayList6.size();
                while (i < size6) {
                    oic oicVar4 = arrayList6.get(i);
                    i++;
                    e(oicVar4);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0030, code lost:
    
        if (r0 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(fh9 fh9Var) {
        eh9 eh9Var;
        ArrayList arrayList;
        oic oicVar;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(fh9Var.a.length);
        eh9[] eh9VarArr = fh9Var.a;
        int length = eh9VarArr.length;
        int i = 0;
        while (i < length) {
            eh9Var = eh9VarArr[i];
            byte[] bArr = eh9Var.b;
            arrayList = eh9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                oicVar = oic.a(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                xc4.g(th, z);
            }
        }
        dh9 dh9Var = fh9Var.b;
        dk8 dk8Var = this.a;
        ni9 ni9Var = (ni9) dk8Var.b;
        ni9Var.y3.e(false);
        ArrayList arrayList3 = ni9Var.w3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        ni9Var.C4();
        ni9Var.j3.O(false);
        if (dh9Var.a >= 0) {
            ni9Var.post(new hf9(ni9Var, dh9Var, (byte) 3));
        }
        ni9Var.s3.onContentChanged();
        this.f = false;
        ((ni9) dk8Var.b).s3.L();
        return;
        oicVar = new akc();
        oicVar.text = new fsc();
        em0 em0Var = new em0(oicVar, eh9Var.c, eh9Var.d, eh9Var.a);
        em0Var.e = eh9Var.e;
        em0Var.f = eh9Var.f;
        em0Var.i = eh9Var.g;
        em0Var.g = eh9Var.h;
        em0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        em0Var.k.addAll(eh9Var.j);
        arrayList2.add(em0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, kg9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [nl9] */
    public final fh9 b() {
        dh9 dh9Var;
        tf9 tf9Var;
        ArrayList arrayList;
        dk8 dk8Var = this.a;
        ArrayList arrayList2 = ((ni9) dk8Var.b).w3;
        HashMap hashMap = new HashMap();
        fh9 fh9Var = this.d;
        if (fh9Var != null) {
            for (eh9 eh9Var : fh9Var.a) {
                hashMap.put(Long.valueOf(eh9Var.a), eh9Var);
            }
        }
        eh9[] eh9VarArr = new eh9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            em0 em0Var = (em0) arrayList2.get(i);
            oic oicVar = em0Var.b;
            ArrayList arrayList3 = em0Var.k;
            e(oicVar);
            SerializedData serializedData = new SerializedData(oicVar.getObjectSize());
            oicVar.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            eh9 eh9Var2 = (eh9) hashMap.get(Long.valueOf(em0Var.a));
            if (eh9Var2 != null && eh9Var2.c == em0Var.c && eh9Var2.d == em0Var.d && eh9Var2.e == em0Var.e && eh9Var2.f == em0Var.f && eh9Var2.g == em0Var.i && eh9Var2.h == em0Var.g) {
                ArrayList arrayList4 = eh9Var2.i;
                ArrayList arrayList5 = em0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (eh9Var2.j.equals(arrayList3) && Arrays.equals(eh9Var2.b, byteArray)) {
                    eh9VarArr[i] = eh9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            eh9VarArr[i] = new eh9(em0Var.a, byteArray, em0Var.c, em0Var.d, em0Var.e, em0Var.f, em0Var.i, em0Var.g, em0Var.h != null ? new ArrayList(em0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((ni9) dk8Var.b).findFocus();
        if (findFocus instanceof kg9) {
            ?? r1 = (kg9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? Z2 = ni9.Z2(r1);
            if (Z2 == 0 || Z2.getRow() == null) {
                if (!(r1 instanceof tf9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            tf9Var = null;
                            break;
                        }
                        if (parent instanceof tf9) {
                            tf9Var = (tf9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    tf9Var = (tf9) r1;
                }
                if (tf9Var == null || tf9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof wl9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof wl9) {
                        wl9 wl9Var = (wl9) r1;
                        if (wl9Var.getRow() != null) {
                            dh9Var = new dh9(-1, selectionStart, selectionEnd, wl9Var.getRow().a);
                        }
                    }
                } else {
                    dh9Var = new dh9(-1, selectionStart, selectionEnd, tf9Var.getRow().a);
                }
            } else if (r1 == Z2.getTitleEditText()) {
                dh9Var = new dh9(0, selectionStart, selectionEnd, Z2.getRow().a);
            } else {
                ql9 q = Z2.q(r1);
                dh9Var = new dh9(q != null ? Z2.l(q.b) : -1, selectionStart, selectionEnd, Z2.getRow().a);
            }
            return new fh9(eh9VarArr, dh9Var);
        }
        dh9Var = dh9.e;
        return new fh9(eh9VarArr, dh9Var);
    }

    public final void c() {
        pm.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        fh9 b = b();
        this.e = false;
        fh9 fh9Var = this.d;
        if (fh9Var != null) {
            eh9[] eh9VarArr = fh9Var.a;
            eh9[] eh9VarArr2 = b.a;
            if (eh9VarArr.length == eh9VarArr2.length) {
                for (int i = 0; i < eh9VarArr.length; i++) {
                    if (eh9VarArr[i] == eh9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        fh9 fh9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(fh9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((ni9) this.a.b).s3.L();
    }

    public final void d() {
        pm.r(this.g);
        c();
    }

    public final void f(int i, int i2) {
        if (this.f) {
            return;
        }
        if (i > 16 || i2 > 16) {
            d();
        }
    }

    public final void g() {
        if (this.f) {
            return;
        }
        this.e = true;
        vf9 vf9Var = this.g;
        pm.r(vf9Var);
        pm.i3(vf9Var, 800L);
        ((ni9) this.a.b).s3.L();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        pm.r(this.g);
        this.e = true;
        c();
    }

    public final void i() {
        d();
        ArrayDeque arrayDeque = this.c;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.b.addLast(this.d);
        fh9 fh9Var = (fh9) arrayDeque.removeLast();
        this.d = fh9Var;
        a(fh9Var);
    }

    public final void j() {
        pm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((ni9) this.a.b).s3.L();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        fh9 fh9Var = (fh9) arrayDeque.removeLast();
        this.d = fh9Var;
        a(fh9Var);
    }
}
