// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ty3 extends vb9 {
    public final c7c I;
    public hpd J;
    public hpd K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final /* synthetic */ uy3 R;
    public int c;
    public boolean x;
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public int y = 0;
    public final SparseIntArray H = new SparseIntArray();
    public final HashSet P = new HashSet();
    public final xx3 Q = new xx3((Object) this, (byte) 3);

    public ty3(uy3 uy3Var) {
        this.R = uy3Var;
        c7c c7cVar = new c7c();
        this.I = c7cVar;
        c7cVar.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        ry3 ry3Var;
        uy3 uy3Var;
        dpd o0;
        int i;
        uy3 uy3Var2;
        ry3 ry3Var2;
        fz3 fz3Var;
        ArrayList arrayList;
        dpd dpdVar;
        ArrayList arrayList2;
        int i2;
        ry3 ry3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.L = str;
        uy3 uy3Var3 = this.R;
        ry3 ry3Var4 = uy3Var3.e;
        fz3 fz3Var2 = uy3Var3.s;
        xx3 xx3Var = this.Q;
        int i3 = 1;
        if (str != null) {
            uy3Var3.f.c(true);
            ry3Var4.n(false);
            pm.r(xx3Var);
            pm.i3(xx3Var, 100L);
            return;
        }
        ry3Var4.n(true);
        pm.r(xx3Var);
        int i4 = fz3.B1;
        cw6 e0 = cw6.e0(fz3Var2.a);
        this.y = 0;
        ArrayList arrayList4 = this.s;
        arrayList4.clear();
        this.w.clear();
        SparseIntArray sparseIntArray2 = this.H;
        sparseIntArray2.clear();
        ArrayList arrayList5 = this.n;
        arrayList5.clear();
        ArrayList arrayList6 = this.h;
        arrayList6.clear();
        HashMap hashMap = this.f;
        hashMap.clear();
        this.y++;
        boolean z = false;
        arrayList4.add(null);
        ArrayList arrayList7 = this.r;
        arrayList7.clear();
        if (uy3Var3.a == 1) {
            if (fz3Var2.z1 != null && (fz3Var2.z0(0) || fz3Var2.z0(1) || fz3Var2.z0(2) || fz3Var2.z0(3) || fz3Var2.z0(4))) {
                arrayList4.add(fz3Var2.m1);
                this.y++;
            }
            ArrayList<TLRPC.Document> k0 = e0.k0(2, false);
            if (!k0.isEmpty()) {
                hpd hpdVar = this.J;
                if (hpdVar == null) {
                    hpdVar = new hpd();
                    this.J = hpdVar;
                }
                hpdVar.documents = k0;
                hpdVar.set = new yzc();
                this.J.set.title = rf6.M0(2131750764, null);
                arrayList5.add(this.J);
            }
            ArrayList<TLRPC.Document> k02 = e0.k0(0, false);
            if (!k02.isEmpty()) {
                hpd hpdVar2 = this.K;
                if (hpdVar2 == null) {
                    hpdVar2 = new hpd();
                    this.K = hpdVar2;
                }
                hpdVar2.documents = k02;
                if (fz3Var2.y1 != null) {
                    k02.add(0, fz3Var2.n1);
                }
                this.K.set = new yzc();
                this.K.set.title = rf6.M0(2131745895, null);
                arrayList5.add(this.K);
            }
        }
        arrayList5.addAll(e0.u0(uy3Var3.a == 0 ? 5 : 0));
        int i5 = 0;
        while (i5 < arrayList5.size()) {
            dpd dpdVar2 = (dpd) arrayList5.get(i5);
            sparseIntArray2.put(this.y, i5);
            arrayList4.add(z);
            this.y += i3;
            arrayList4.addAll(dpdVar2.documents);
            this.y = dpdVar2.documents.size() + this.y;
            String str2 = dpdVar2 == this.K ? "recent" : dpdVar2 == this.J ? "fav" : dpdVar2;
            int i6 = 0;
            while (i6 < dpdVar2.documents.size()) {
                hashMap.put(Long.valueOf(dpdVar2.documents.get(i6).id), str2);
                i6++;
                sparseIntArray2 = sparseIntArray2;
            }
            SparseIntArray sparseIntArray3 = sparseIntArray2;
            o24 o24Var = new o24();
            o24Var.c = dpdVar2.documents;
            o24Var.b = dpdVar2.set;
            o24Var.f = true;
            o24Var.g = false;
            o24Var.h = true;
            o24Var.e = true;
            if (dpdVar2 == this.J) {
                o24Var.j = R.drawable.emoji_tabs_faves;
            } else if (dpdVar2 == this.K) {
                o24Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(o24Var);
            arrayList6.add(dpdVar2);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (uy3Var3.a == 0) {
            ArrayList arrayList8 = e0.w0[1];
            if (arrayList8 != null) {
                int i7 = 0;
                while (i7 < arrayList8.size()) {
                    szc szcVar = (szc) arrayList8.get(i7);
                    if (!(szcVar instanceof xzc)) {
                        if (szcVar instanceof uzc) {
                            hpd hpdVar3 = new hpd();
                            rzc rzcVar = szcVar.set;
                            hpdVar3.set = rzcVar;
                            hpdVar3.documents = ((uzc) szcVar).documents;
                            ArrayList arrayList9 = arrayList8;
                            i = i7;
                            Long valueOf = Long.valueOf(rzcVar.id);
                            HashMap hashMap2 = this.e;
                            ArrayList<qzc> arrayList10 = (ArrayList) hashMap2.get(valueOf);
                            hpdVar3.packs = arrayList10;
                            if (arrayList10 == null) {
                                HashMap hashMap3 = new HashMap();
                                fz3Var = fz3Var2;
                                int i8 = 0;
                                while (i8 < hpdVar3.documents.size()) {
                                    TLRPC.Document document = hpdVar3.documents.get(i8);
                                    if (document == null) {
                                        ry3Var3 = ry3Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = wx3.j(z77.W(document, null, null), null);
                                        ry3Var3 = ry3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((ux3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            uy3 uy3Var4 = uy3Var3;
                                            i9 = emg.f(i9, 1, document.id, arrayList3);
                                            uy3Var3 = uy3Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    ry3Var4 = ry3Var3;
                                    uy3Var3 = uy3Var3;
                                }
                                uy3Var2 = uy3Var3;
                                ry3Var2 = ry3Var4;
                                arrayList = arrayList9;
                                hpdVar3.packs = new ArrayList<>();
                                for (Map.Entry entry : hashMap3.entrySet()) {
                                    qzc qzcVar = new qzc();
                                    qzcVar.emoticon = (String) entry.getKey();
                                    qzcVar.documents = (ArrayList) entry.getValue();
                                    hpdVar3.packs.add(qzcVar);
                                }
                                hashMap2.put(Long.valueOf(hpdVar3.set.id), hpdVar3.packs);
                            } else {
                                uy3Var2 = uy3Var3;
                                ry3Var2 = ry3Var4;
                                fz3Var = fz3Var2;
                                arrayList = arrayList9;
                            }
                            dpdVar = hpdVar3;
                            if (dpdVar.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        uy3Var2 = uy3Var3;
                        ry3Var2 = ry3Var4;
                        fz3Var = fz3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    dpdVar = cw6.e0(fz3Var2.a).o0(cw6.c0(szcVar.set), false);
                    if (dpdVar != null) {
                        uy3Var2 = uy3Var3;
                        ry3Var2 = ry3Var4;
                        fz3Var = fz3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (dpdVar.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                rzc rzcVar2 = ((o24) arrayList7.get(i10)).b;
                                if (rzcVar2 == null || rzcVar2.id != dpdVar.set.id) {
                                }
                            }
                            arrayList5.add(dpdVar);
                            arrayList6.add(dpdVar);
                            sparseIntArray = sparseIntArray4;
                            sparseIntArray.put(this.y, i5);
                            i5++;
                            arrayList4.add(null);
                            this.y++;
                            arrayList4.addAll(dpdVar.documents);
                            this.y = dpdVar.documents.size() + this.y;
                            for (int i11 = 0; i11 < dpdVar.documents.size(); i11++) {
                                hashMap.put(Long.valueOf(dpdVar.documents.get(i11).id), dpdVar);
                            }
                            o24 o24Var2 = new o24();
                            o24Var2.c = dpdVar.documents;
                            o24Var2.b = dpdVar.set;
                            o24Var2.f = false;
                            o24Var2.g = true;
                            o24Var2.h = true;
                            o24Var2.e = true;
                            arrayList7.add(o24Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    uy3Var2 = uy3Var3;
                    ry3Var2 = ry3Var4;
                    fz3Var = fz3Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    fz3Var2 = fz3Var;
                    arrayList8 = arrayList;
                    ry3Var4 = ry3Var2;
                    uy3Var3 = uy3Var2;
                }
            }
            uy3 uy3Var5 = uy3Var3;
            ry3Var = ry3Var4;
            boolean z2 = false;
            for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                try {
                    z2 = ((dpd) arrayList6.get(i12)).set.title.toLowerCase().contains("staticemoji");
                } catch (Exception unused) {
                }
                if (z2) {
                    break;
                }
            }
            if (!z2 && (o0 = e0.o0(this.I, false)) != null) {
                arrayList6.add(o0);
            }
            uy3Var = uy3Var5;
        } else {
            ry3Var = ry3Var4;
            uy3Var = uy3Var3;
        }
        uy3Var.r = true;
        if (this.c != arrayList6.size()) {
            HashMap hashMap4 = this.d;
            hashMap4.clear();
            for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                dpd dpdVar3 = (dpd) arrayList6.get(i13);
                if (dpdVar3 != null) {
                    for (int i14 = 0; i14 < dpdVar3.packs.size(); i14++) {
                        String str3 = dpdVar3.packs.get(i14).emoticon;
                        ArrayList arrayList13 = (ArrayList) hashMap4.get(str3);
                        if (arrayList13 == null) {
                            arrayList13 = new ArrayList();
                            hashMap4.put(str3, arrayList13);
                        }
                        arrayList13.addAll(dpdVar3.packs.get(i14).documents);
                    }
                }
            }
            this.c = arrayList6.size();
        }
        this.x = false;
        ry3Var.p(arrayList7);
        this.M = null;
        f();
    }

    @Override // vb9
    public final int b() {
        return this.y;
    }

    @Override // vb9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.x && i == this.y - 1) {
            return 3;
        }
        if (this.H.get(i, -1) >= 0) {
            return 1;
        }
        if (i < 0) {
            return 2;
        }
        ArrayList arrayList = this.s;
        return (i >= arrayList.size() || arrayList.get(i) != this.R.s.m1) ? 2 : 4;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        rzc rzcVar;
        uy3 uy3Var = this.R;
        fz3 fz3Var = uy3Var.s;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new dc9(-1, (int) fz3Var.q1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.H.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    dpd dpdVar = (dpd) arrayList.get(i3);
                    String str = (dpdVar == null || (rzcVar = dpdVar.set) == null) ? "" : rzcVar.title;
                    n6b n6bVar = (n6b) view;
                    if (this.M == null) {
                        n6bVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        n6bVar.a(0, str);
                        return;
                    } else {
                        n6bVar.b(str, 0, null, indexOf, this.M.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                qy3 qy3Var = (qy3) view;
                int i4 = this.O;
                if (qy3Var.b != i4) {
                    qy3Var.b = i4;
                    q5a.C(zhf.w0, qy3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        jy3 jy3Var = (jy3) view;
        if (document == fz3Var.n1) {
            jy3Var.setSticker(null);
            in2 in2Var = jy3Var.a;
            if (in2Var == null) {
                ShapeDrawable Z = ave.Z(pm.M(28.0f), -1);
                int i5 = ave.yf;
                xve K = bwe.K(0.12f, i5);
                bwe.k(jy3Var, Z, K.a, -1, 2, K.d, fz3Var.K0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = uy3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                bwe.x(jy3Var, mutate, i5, fz3Var.K0, PorterDuff.Mode.MULTIPLY);
                in2Var = new in2(Z, mutate);
                int M = pm.M(56.0f);
                int M2 = pm.M(56.0f);
                in2Var.h = M;
                in2Var.n = M2;
                int M3 = pm.M(24.0f);
                int M4 = pm.M(24.0f);
                in2Var.e = M3;
                in2Var.f = M4;
                in2Var.r = true;
                jy3Var.a = in2Var;
            }
            jy3Var.setDrawable(in2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = uy3Var.a;
        if (i6 != 0) {
            jy3Var.a(null, i6 == 1);
            jy3Var.setSticker(document);
            return;
        }
        if (document != null) {
            jy3Var.setSticker(null);
            jy3Var.a(document, uy3Var.a == 1);
            return;
        }
        jy3Var.setSticker(null);
        boolean z = uy3Var.a == 1;
        if (jy3Var.h != longValue) {
            en enVar = jy3Var.d;
            if (enVar != null) {
                enVar.o(jy3Var);
            }
            if (longValue == 0) {
                jy3Var.b = false;
                jy3Var.h = 0L;
                jy3Var.d = null;
                return;
            }
            jy3Var.b = true;
            jy3Var.h = longValue;
            en m = en.m(jy3Var.c, longValue, null, a3i.e(z ? 1 : 16388) ? 3 : 13);
            jy3Var.d = m;
            if (jy3Var.s) {
                m.b(jy3Var);
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        uy3 uy3Var = this.R;
        fz3 fz3Var = uy3Var.s;
        if (i == 0) {
            view = new View(uy3Var.getContext());
        } else if (i == 1) {
            Context context = uy3Var.getContext();
            int i2 = fz3.B1;
            view = new n6b(context, true, false, fz3Var.K0, false);
        } else if (i == 3) {
            Context context2 = uy3Var.getContext();
            boolean z = uy3Var.a == 0;
            qy3 qy3Var = new qy3(context2);
            qy3Var.b = -1;
            wf0 wf0Var = new wf0(context2);
            qy3Var.a = wf0Var;
            qy3Var.addView(wf0Var, g2i.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(rf6.M0(z ? 2131747749 : 2131747685, null));
            qy3Var.addView(textView, g2i.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = qy3Var;
        } else if (i == 4) {
            dz3 dz3Var = new dz3(fz3Var, uy3Var.getContext());
            fz3Var.A1.add(dz3Var);
            dz3Var.e = new cy3(fz3Var, (byte) 2);
            view = dz3Var;
        } else {
            view = new jy3(uy3Var.getContext(), uy3Var.b);
        }
        return new bb9(view);
    }
}
