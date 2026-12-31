// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseIntArray;
import android.view.View;
import j$.util.Objects;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.e0;
import org.telegram.ui.Components.w;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mga(l8b l8bVar, ArrayList arrayList, itd itdVar, int i) {
        this.a = (byte) 9;
        this.c = l8bVar;
        this.e = arrayList;
        this.d = itdVar;
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:260:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05fd  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        tcd tcdVar;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                pga pgaVar = (pga) this.c;
                kga kgaVar = (kga) this.d;
                int i3 = this.b;
                ArrayList arrayList = (ArrayList) this.e;
                ArrayList arrayList2 = pgaVar.c;
                boolean z = kgaVar != null;
                pgaVar.d = z;
                if (!z || i3 < 0 || i3 >= arrayList2.size()) {
                    pgaVar.i = arrayList;
                } else {
                    pgaVar.a++;
                    ((oga) arrayList2.get(i3)).c++;
                    pgaVar.g.edit().putInt(loa.k(i3, "score"), ((oga) arrayList2.get(i3)).c).putInt("scoreall", pgaVar.a).apply();
                    pgaVar.i = null;
                }
                pgaVar.e.a(kgaVar);
                return;
            case 1:
                jia jiaVar = (jia) this.c;
                int i4 = this.b;
                TLObject tLObject = (TLObject) this.d;
                String str = (String) this.e;
                HashMap hashMap = jiaVar.w;
                if (i4 != jiaVar.H) {
                    return;
                }
                jiaVar.y = 0;
                if (tLObject instanceof tpd) {
                    tpd tpdVar = (tpd) tLObject;
                    gg7.w1(jiaVar.c).o4(tpdVar.users, false);
                    gg7.w1(jiaVar.c).h4(tpdVar.chats, false);
                    mfc mfcVar = tpdVar.media;
                    if (mfcVar instanceof ogc) {
                        tcdVar = ((ogc) mfcVar).webpage;
                        if (!(tcdVar instanceof edd)) {
                            if (hashMap.size() > 5) {
                                Iterator it = hashMap.keySet().iterator();
                                while (it.hasNext() && hashMap.size() > 5) {
                                    it.next();
                                    it.remove();
                                }
                            }
                            hashMap.put(str, tcdVar);
                            jiaVar.x = tcdVar;
                            jia.a(jiaVar.a[0], tcdVar, str);
                            return;
                        }
                        if (tcdVar instanceof jdd) {
                            jiaVar.x = tcdVar;
                            return;
                        }
                        if (tcdVar instanceof fdd) {
                            jiaVar.x = null;
                            if (jiaVar.b != 0) {
                                jiaVar.b = (byte) 0;
                                iia iiaVar = jiaVar.L;
                                if (iiaVar != null) {
                                    ((ri3) iiaVar).g(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                tcdVar = null;
                if (!(tcdVar instanceof edd)) {
                }
            case 2:
                sk.c0(this.b, (jxb) this.d, ((tla) this.c).k1, (y8e) this.e, new Object[0]);
                return;
            case 3:
                ((tla) this.c).U0((z77) this.d, (View) this.e, this.b, false);
                return;
            case 4:
                ((tla) this.c).I0(this.b, (e0d) this.d, (String) this.e);
                return;
            case 5:
                xka xkaVar = (xka) this.c;
                int i5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str2 = (String) this.d;
                tla tlaVar = xkaVar.w;
                if (xkaVar.h != 0) {
                    if (i5 == xkaVar.n) {
                        int b = xkaVar.b();
                        xkaVar.f = arrayList3;
                        xkaVar.s--;
                        int b2 = xkaVar.b();
                        if (xkaVar.s == 0 || b2 != 0) {
                            tlaVar.E1(false);
                        }
                        int i6 = 0;
                        while (true) {
                            wka[] wkaVarArr = tlaVar.b0;
                            if (i6 < wkaVarArr.length) {
                                wka wkaVar = wkaVarArr[i6];
                                if (wkaVar.y == xkaVar.r) {
                                    if (xkaVar.s == 0 && b2 == 0) {
                                        wkaVar.r.d.setText(rf6.a0("NoResultFoundFor", null, 2131747702, str2));
                                        wkaVarArr[i6].r.f.setVisibility(8);
                                        wkaVarArr[i6].r.e(false, true);
                                    } else if (b == 0) {
                                        tlaVar.j(wkaVar.h, 0, null);
                                    }
                                }
                                i6++;
                            } else {
                                xkaVar.f();
                            }
                        }
                    }
                    xkaVar.h = 0;
                    return;
                }
                return;
            case 6:
                hoa hoaVar = (hoa) this.c;
                int i7 = this.b;
                g8d g8dVar = (g8d) this.d;
                String str3 = (String) this.e;
                String str4 = hoaVar.U;
                hoaVar.d = i7 > 0 ? i7 : -1;
                hoaVar.f.clear();
                hoaVar.h = hoaVar.getConnectionsManager().getCurrentTime();
                hoaVar.S = "ok";
                hoaVar.X = null;
                hoaVar.V = true;
                hoaVar.b(g8dVar, "bind");
                hoaVar.V = false;
                hoaVar.D();
                hoaVar.i(str3, str4);
                return;
            case 7:
                int i8 = this.b;
                Context context = (Context) this.c;
                wue wueVar = (wue) this.d;
                etc etcVar = (etc) this.e;
                zxa zxaVar = new zxa(context, i8, zhf.h(i8).e(), wueVar, null);
                zxaVar.n2(etcVar, null);
                zxaVar.show();
                return;
            case 8:
                e6b e6bVar = (e6b) this.c;
                e6bVar.m((Bitmap) this.d, this.b, e6bVar.a0, e6bVar.b0, (kf8) this.e);
                return;
            case 9:
                l8b l8bVar = (l8b) this.c;
                ArrayList arrayList4 = (ArrayList) this.e;
                itd itdVar = (itd) this.d;
                int i9 = this.b;
                AbstractSet abstractSet = l8bVar.k;
                int i10 = l8bVar.f;
                AbstractSet abstractSet2 = l8bVar.l;
                l8bVar.A = -1;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = l8bVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j = l8bVar.d;
                sb.append(j);
                sb.append("} loaded {");
                sb.append(t8b.k0(arrayList4));
                dd8.q("}", sb);
                ArrayList arrayList5 = l8bVar.g;
                arrayList5.clear();
                arrayList5.addAll(itdVar.pinned_to_top);
                int i11 = l8bVar.c;
                gg7.w1(i11).o4(itdVar.users, false);
                gg7.w1(i11).h4(itdVar.chats, false);
                wi7.c0(i11).s1(itdVar.users, itdVar.chats, true, true);
                l8bVar.u = false;
                l8bVar.s = itdVar.count;
                for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                    l8bVar.t((z77) arrayList4.get(i12), false);
                }
                boolean z2 = abstractSet2.size() >= l8bVar.s;
                l8bVar.r = z2;
                if (z2) {
                    Iterator it2 = abstractSet.iterator();
                    while (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        int intValue = num.intValue();
                        if (!abstractSet2.contains(num)) {
                            it2.remove();
                            l8bVar.u(intValue, false);
                        }
                    }
                } else if (i10 <= 0) {
                    if (i9 == -1) {
                        if (!abstractSet2.isEmpty()) {
                            ArrayList arrayList6 = new ArrayList(abstractSet2);
                            for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                Integer num2 = (Integer) arrayList6.get(i13);
                                int intValue2 = num2.intValue();
                                if (!arrayList5.contains(num2)) {
                                    i = intValue2;
                                    i9 = i;
                                }
                            }
                        }
                        i = -1;
                        i9 = i;
                    }
                    int n = l8bVar.n();
                    Iterator it3 = abstractSet.iterator();
                    while (it3.hasNext()) {
                        Integer num3 = (Integer) it3.next();
                        int intValue3 = num3.intValue();
                        if (!abstractSet2.contains(num3) && intValue3 >= i9 && intValue3 <= n) {
                            it3.remove();
                            l8bVar.u(intValue3, false);
                        }
                    }
                }
                l8bVar.d(true);
                if (l8bVar.r) {
                    HashMap hashMap2 = l8b.B;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        l8b.B = hashMap2;
                    }
                    hashMap2.put(Integer.valueOf(Objects.hash(Integer.valueOf(i11), Integer.valueOf(b3), Long.valueOf(j), Integer.valueOf(i10))), Long.valueOf(System.currentTimeMillis()));
                } else {
                    l8bVar.w();
                }
                l8bVar.x();
                return;
            case 10:
                ((qab) this.c).m(this.b, (iab) this.d, (oh2) this.e, null);
                return;
            case 11:
                bib bibVar = (bib) this.c;
                String[] strArr = (String[]) this.d;
                String str5 = (String) this.e;
                int i14 = this.b;
                HashSet hashSet = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int i15 = bibVar.a;
                cw6.e0(i15).X(strArr, str5, true, new yh(bibVar, str5, i14, hashSet, arrayList7), oia.D && zhf.h(i15).p());
                return;
            case 12:
                bib bibVar2 = (bib) this.c;
                int i16 = this.b;
                String str6 = (String) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                if (i16 == bibVar2.O) {
                    bibVar2.N = str6;
                    bibVar2.M = (byte) 2;
                    arrayList8.remove(arrayList8.size() - 1);
                    if (arrayList8.isEmpty()) {
                        bibVar2.y = true;
                        bibVar2.f();
                        return;
                    }
                    bibVar2.y = false;
                    bibVar2.w = false;
                    bibVar2.b();
                    kna knaVar = bibVar2.d;
                    if (knaVar != null) {
                        knaVar.setVisibility(0);
                        bibVar2.d.invalidate();
                    }
                    bibVar2.x = arrayList8;
                    qma qmaVar = bibVar2.f;
                    if (qmaVar != null) {
                        qmaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                int i17 = this.b;
                b1 b1Var = (b1) this.c;
                SparseIntArray sparseIntArray = (SparseIntArray) this.d;
                jf7 jf7Var = (jf7) this.e;
                if (i17 != ave.om) {
                    b1Var.run();
                    return;
                } else {
                    ave.cm = sparseIntArray;
                    jf7Var.run();
                    return;
                }
            case 14:
                e0 e0Var = (e0) this.c;
                int i18 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.d;
                ThemeEditorView.EditorAlert editorAlert = e0Var.r;
                w wVar = editorAlert.l1;
                if (i18 == e0Var.d) {
                    e0 e0Var2 = editorAlert.r1;
                    if (wVar.getAdapter() != e0Var2) {
                        editorAlert.y1 = editorAlert.y0();
                        wVar.setAdapter(e0Var2);
                        e0Var2.f();
                    }
                    boolean z3 = !e0Var.e.isEmpty() && arrayList9.isEmpty();
                    r6 = (e0Var.e.isEmpty() && arrayList9.isEmpty()) ? (byte) 1 : (byte) 0;
                    if (z3) {
                        editorAlert.y1 = editorAlert.y0();
                    }
                    e0Var.e = arrayList9;
                    e0Var.f = arrayList10;
                    e0Var.f();
                    if (r6 == 0 && !z3 && (i2 = editorAlert.y1) > 0) {
                        editorAlert.p1.g1(0, -i2);
                        editorAlert.y1 = -1000;
                    }
                    editorAlert.n1.c();
                    return;
                }
                return;
            case 15:
                vxe vxeVar = (vxe) this.c;
                ve2 ve2Var = (ve2) this.d;
                int i19 = this.b;
                Bitmap bitmap = (Bitmap) this.e;
                Drawable drawable = ve2Var.b;
                if (drawable instanceof vk7) {
                    vk7 vk7Var = (vk7) drawable;
                    vk7Var.v(i19, vxe.f(bitmap));
                    vk7Var.w(vxeVar.P);
                    vxeVar.invalidate();
                    return;
                }
                return;
            case 16:
                l0f l0fVar = (l0f) this.c;
                kgc kgcVar = (kgc) this.d;
                int i20 = this.b;
                wu1 wu1Var = (wu1) this.e;
                int i21 = 0;
                while (i21 < kgcVar.todo.list.size()) {
                    if (kgcVar.todo.list.get(i21).id == i20) {
                        kgcVar.todo.list.remove(i21);
                        i21--;
                    }
                    i21++;
                }
                int i22 = 0;
                while (i22 < kgcVar.completions.size()) {
                    if (kgcVar.completions.get(i22).id == i20) {
                        kgcVar.completions.remove(i22);
                        if (kgcVar.completions.isEmpty()) {
                            kgcVar.flags &= -2;
                        }
                        i22--;
                    }
                    i22++;
                }
                l0fVar.K.k.media = kgcVar;
                wu1Var.getSendMessagesHelper().s(l0fVar.K, null, null, null, null, null, null, null, false, false, null);
                wu1Var.be(false);
                l0fVar.b(false);
                return;
            case 17:
                mba mbaVar = (mba) this.c;
                int i23 = this.b;
                ArrayList arrayList11 = (ArrayList) this.e;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) mbaVar.f;
                ArrayList arrayList14 = (ArrayList) mbaVar.e;
                if (i23 == mbaVar.d) {
                    arrayList14.clear();
                    arrayList13.clear();
                    if (arrayList11 != null) {
                        arrayList14.addAll(arrayList11);
                        arrayList13.addAll(arrayList12);
                    }
                    mbaVar.f();
                    boolean isEmpty = arrayList14.isEmpty();
                    j44 j44Var = ((a4f) mbaVar.n).r;
                    if (isEmpty) {
                        j44Var.setVisibility(0);
                        return;
                    } else {
                        j44Var.setVisibility(8);
                        return;
                    }
                }
                return;
            case 18:
                ecf ecfVar = (ecf) this.c;
                String str7 = (String) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                int i24 = this.b;
                ecfVar.M.remove(str7);
                synchronized (ecfVar) {
                    hashSet2.remove(Integer.valueOf(i24));
                }
                return;
            case 19:
                hcf hcfVar = (hcf) this.c;
                int i25 = this.b;
                String str8 = (String) this.d;
                fcf fcfVar = (fcf) this.e;
                if (i25 != cf6.v(str8)) {
                    if (str8 != null) {
                        gg7.g1().edit().putInt("ltr_variant_".concat(str8), i25).apply();
                    }
                    hcfVar.getMessagesController().o4.K();
                    fcfVar.e();
                }
                if (str8.equals(LocalTranslate.i(paf.D0()))) {
                    return;
                }
                hcfVar.k0(str8);
                return;
            case 20:
                yb0 yb0Var = (yb0) this.c;
                qc0 qc0Var = (qc0) this.d;
                int i26 = this.b;
                Runnable runnable = (Runnable) this.e;
                cw9 cw9Var = (cw9) yb0Var.f;
                try {
                    try {
                        cw9 cw9Var2 = (cw9) yb0Var.c;
                        Objects.requireNonNull(cw9Var2);
                        cw9Var.i(new ohf(cw9Var2, r6));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) yb0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            cw9Var.i(new ug((Object) yb0Var, (Object) qc0Var, i26, (byte) 20));
                        } else {
                            yb0Var.a(qc0Var, i26);
                        }
                    } catch (tjb unused) {
                        ((oh2) yb0Var.d).K(qc0Var, i26 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
            default:
                boolean[] zArr = (boolean[]) this.c;
                int i27 = this.b;
                String str9 = (String) this.d;
                s8d s8dVar = (s8d) this.e;
                zArr[0] = true;
                cjf.g().edit().putBoolean(cjf.d(i27, str9).concat("_accepted"), true).apply();
                cjf.h(i27, str9, s8dVar.id);
                return;
        }
    }

    public /* synthetic */ mga(qb9 qb9Var, int i, ArrayList arrayList, Serializable serializable, byte b) {
        this.a = b;
        this.c = qb9Var;
        this.b = i;
        this.e = arrayList;
        this.d = serializable;
    }

    public /* synthetic */ mga(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ mga(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ mga(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ mga(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
