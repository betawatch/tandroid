// default package

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class dl9 {
    public final g88 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final jj9 g = new jj9(this, 3);
    public cl9 d = b();

    public dl9(g88 g88Var) {
        this.a = g88Var;
    }

    public static void e(wjc wjcVar) {
        if (wjcVar != null) {
            if (wjcVar.text == null) {
                wjcVar.text = new isc();
            }
            if (wjcVar.caption == null) {
                ylc ylcVar = new ylc();
                ylcVar.text = new isc();
                ylcVar.credit = new isc();
                wjcVar.caption = ylcVar;
            }
            int i = 0;
            if (wjcVar instanceof dkc) {
                dkc dkcVar = (dkc) wjcVar;
                if (dkcVar.caption_text == null) {
                    dkcVar.caption_text = new isc();
                }
            } else if (wjcVar instanceof ekc) {
                ekc ekcVar = (ekc) wjcVar;
                ArrayList<wjc> arrayList = ekcVar.blocks;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    ekcVar.blocks = arrayList;
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    wjc wjcVar2 = arrayList.get(i2);
                    i2++;
                    e(wjcVar2);
                }
                if (ekcVar.caption_text == null) {
                    ekcVar.caption_text = new isc();
                }
            } else if (wjcVar instanceof mlc) {
                mlc mlcVar = (mlc) wjcVar;
                if (mlcVar.caption_text == null) {
                    mlcVar.caption_text = new isc();
                }
            }
            if (wjcVar instanceof llc) {
                llc llcVar = (llc) wjcVar;
                if (llcVar.language == null) {
                    llcVar.language = "";
                    return;
                }
                return;
            }
            if (wjcVar instanceof flc) {
                flc flcVar = (flc) wjcVar;
                if (flcVar.source == null) {
                    flcVar.source = "";
                    return;
                }
                return;
            }
            if (wjcVar instanceof elc) {
                elc elcVar = (elc) wjcVar;
                if (elcVar.geo == null) {
                    elcVar.geo = new oyb();
                    return;
                }
                return;
            }
            if (wjcVar instanceof slc) {
                slc slcVar = (slc) wjcVar;
                if (slcVar.title == null) {
                    slcVar.title = new isc();
                }
                ArrayList<lmc> arrayList2 = slcVar.rows;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    slcVar.rows = arrayList2;
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    lmc lmcVar = arrayList2.get(i3);
                    i3++;
                    lmc lmcVar2 = lmcVar;
                    if (lmcVar2 != null) {
                        ArrayList<kmc> arrayList3 = lmcVar2.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            lmcVar2.cells = arrayList3;
                        }
                        int size3 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            kmc kmcVar = arrayList3.get(i4);
                            i4++;
                            kmc kmcVar2 = kmcVar;
                            if (kmcVar2 != null && kmcVar2.text == null) {
                                kmcVar2.text = new isc();
                            }
                        }
                    }
                }
                return;
            }
            if (wjcVar instanceof hkc) {
                hkc hkcVar = (hkc) wjcVar;
                ArrayList<TL_keyboard.PageButton> arrayList4 = hkcVar.buttons;
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList<>();
                    hkcVar.buttons = arrayList4;
                }
                int size4 = arrayList4.size();
                while (i < size4) {
                    TL_keyboard.PageButton pageButton = arrayList4.get(i);
                    i++;
                    TL_keyboard.PageButton pageButton2 = pageButton;
                    if (pageButton2 != null && pageButton2.text == null) {
                        pageButton2.text = new isc();
                    }
                }
                return;
            }
            if (wjcVar instanceof jkc) {
                jkc jkcVar = (jkc) wjcVar;
                ArrayList<wjc> arrayList5 = jkcVar.items;
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList<>();
                    jkcVar.items = arrayList5;
                }
                int size5 = arrayList5.size();
                while (i < size5) {
                    wjc wjcVar3 = arrayList5.get(i);
                    i++;
                    e(wjcVar3);
                }
                return;
            }
            if (wjcVar instanceof olc) {
                olc olcVar = (olc) wjcVar;
                ArrayList<wjc> arrayList6 = olcVar.items;
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList<>();
                    olcVar.items = arrayList6;
                }
                int size6 = arrayList6.size();
                while (i < size6) {
                    wjc wjcVar4 = arrayList6.get(i);
                    i++;
                    e(wjcVar4);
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
    public final void a(cl9 cl9Var) {
        bl9 bl9Var;
        ArrayList arrayList;
        wjc wjcVar;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(cl9Var.a.length);
        bl9[] bl9VarArr = cl9Var.a;
        int length = bl9VarArr.length;
        int i = 0;
        while (i < length) {
            bl9Var = bl9VarArr[i];
            byte[] bArr = bl9Var.b;
            arrayList = bl9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                wjcVar = wjc.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                qe4.g(th, z);
            }
        }
        al9 al9Var = cl9Var.b;
        g88 g88Var = this.a;
        om9 om9Var = (om9) g88Var.b;
        om9Var.y3.e(false);
        ArrayList arrayList3 = om9Var.w3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        om9Var.C4();
        om9Var.j3.O(false);
        if (al9Var.a >= 0) {
            om9Var.post(new cj9(om9Var, al9Var, (byte) 3));
        }
        om9Var.s3.onContentChanged();
        this.f = false;
        ((om9) g88Var.b).s3.d0();
        return;
        wjcVar = new ilc();
        wjcVar.text = new isc();
        hm0 hm0Var = new hm0(wjcVar, bl9Var.c, bl9Var.d, bl9Var.a);
        hm0Var.e = bl9Var.e;
        hm0Var.f = bl9Var.f;
        hm0Var.i = bl9Var.g;
        hm0Var.g = bl9Var.h;
        hm0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        hm0Var.k.addAll(bl9Var.j);
        arrayList2.add(hm0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, gk9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [tp9] */
    public final cl9 b() {
        al9 al9Var;
        qj9 qj9Var;
        ArrayList arrayList;
        g88 g88Var = this.a;
        ArrayList arrayList2 = ((om9) g88Var.b).w3;
        HashMap hashMap = new HashMap();
        cl9 cl9Var = this.d;
        if (cl9Var != null) {
            for (bl9 bl9Var : cl9Var.a) {
                hashMap.put(Long.valueOf(bl9Var.a), bl9Var);
            }
        }
        bl9[] bl9VarArr = new bl9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            hm0 hm0Var = (hm0) arrayList2.get(i);
            wjc wjcVar = hm0Var.b;
            ArrayList arrayList3 = hm0Var.k;
            e(wjcVar);
            SerializedData serializedData = new SerializedData(wjcVar.getObjectSize());
            wjcVar.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            bl9 bl9Var2 = (bl9) hashMap.get(Long.valueOf(hm0Var.a));
            if (bl9Var2 != null && bl9Var2.c == hm0Var.c && bl9Var2.d == hm0Var.d && bl9Var2.e == hm0Var.e && bl9Var2.f == hm0Var.f && bl9Var2.g == hm0Var.i && bl9Var2.h == hm0Var.g) {
                ArrayList arrayList4 = bl9Var2.i;
                ArrayList arrayList5 = hm0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (bl9Var2.j.equals(arrayList3) && Arrays.equals(bl9Var2.b, byteArray)) {
                    bl9VarArr[i] = bl9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            bl9VarArr[i] = new bl9(hm0Var.a, byteArray, hm0Var.c, hm0Var.d, hm0Var.e, hm0Var.f, hm0Var.i, hm0Var.g, hm0Var.h != null ? new ArrayList(hm0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((om9) g88Var.b).findFocus();
        if (findFocus instanceof gk9) {
            ?? r1 = (gk9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? Z2 = om9.Z2(r1);
            if (Z2 == 0 || Z2.getRow() == null) {
                if (!(r1 instanceof qj9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            qj9Var = null;
                            break;
                        }
                        if (parent instanceof qj9) {
                            qj9Var = (qj9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    qj9Var = (qj9) r1;
                }
                if (qj9Var == null || qj9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof cq9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof cq9) {
                        cq9 cq9Var = (cq9) r1;
                        if (cq9Var.getRow() != null) {
                            al9Var = new al9(-1, selectionStart, selectionEnd, cq9Var.getRow().a);
                        }
                    }
                } else {
                    al9Var = new al9(-1, selectionStart, selectionEnd, qj9Var.getRow().a);
                }
            } else if (r1 == Z2.getTitleEditText()) {
                al9Var = new al9(0, selectionStart, selectionEnd, Z2.getRow().a);
            } else {
                wp9 q = Z2.q(r1);
                al9Var = new al9(q != null ? Z2.l(q.b) : -1, selectionStart, selectionEnd, Z2.getRow().a);
            }
            return new cl9(bl9VarArr, al9Var);
        }
        al9Var = al9.e;
        return new cl9(bl9VarArr, al9Var);
    }

    public final void c() {
        pm.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        cl9 b = b();
        this.e = false;
        cl9 cl9Var = this.d;
        if (cl9Var != null) {
            bl9[] bl9VarArr = cl9Var.a;
            bl9[] bl9VarArr2 = b.a;
            if (bl9VarArr.length == bl9VarArr2.length) {
                for (int i = 0; i < bl9VarArr.length; i++) {
                    if (bl9VarArr[i] == bl9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        cl9 cl9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(cl9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((om9) this.a.b).s3.d0();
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
        jj9 jj9Var = this.g;
        pm.r(jj9Var);
        pm.i3(jj9Var, 800L);
        ((om9) this.a.b).s3.d0();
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
        cl9 cl9Var = (cl9) arrayDeque.removeLast();
        this.d = cl9Var;
        a(cl9Var);
    }

    public final void j() {
        pm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((om9) this.a.b).s3.d0();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        cl9 cl9Var = (cl9) arrayDeque.removeLast();
        this.d = cl9Var;
        a(cl9Var);
    }
}
