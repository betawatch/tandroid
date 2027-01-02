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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gx3 extends d89 {
    public final m5c I;
    public npd J;
    public npd K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final /* synthetic */ hx3 R;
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
    public final mw3 Q = new mw3((Object) this, (byte) 3);

    public gx3(hx3 hx3Var) {
        this.R = hx3Var;
        m5c m5cVar = new m5c();
        this.I = m5cVar;
        m5cVar.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        ex3 ex3Var;
        hx3 hx3Var;
        jpd o0;
        int i;
        hx3 hx3Var2;
        ex3 ex3Var2;
        sx3 sx3Var;
        ArrayList arrayList;
        jpd jpdVar;
        ArrayList arrayList2;
        int i2;
        ex3 ex3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.L = str;
        hx3 hx3Var3 = this.R;
        ex3 ex3Var4 = hx3Var3.e;
        sx3 sx3Var2 = hx3Var3.s;
        mw3 mw3Var = this.Q;
        int i3 = 1;
        if (str != null) {
            hx3Var3.f.c(true);
            ex3Var4.n(false);
            pm.r(mw3Var);
            pm.i3(mw3Var, 100L);
            return;
        }
        ex3Var4.n(true);
        pm.r(mw3Var);
        int i4 = sx3.B1;
        ut6 e0 = ut6.e0(sx3Var2.a);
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
        if (hx3Var3.a == 1) {
            if (sx3Var2.z1 != null && (sx3Var2.A0(0) || sx3Var2.A0(1) || sx3Var2.A0(2) || sx3Var2.A0(3) || sx3Var2.A0(4))) {
                arrayList4.add(sx3Var2.m1);
                this.y++;
            }
            ArrayList<dsb> k0 = e0.k0(2, false);
            if (!k0.isEmpty()) {
                npd npdVar = this.J;
                if (npdVar == null) {
                    npdVar = new npd();
                    this.J = npdVar;
                }
                npdVar.documents = k0;
                npdVar.set = new b0d();
                this.J.set.title = md6.M0(2131750764, null);
                arrayList5.add(this.J);
            }
            ArrayList<dsb> k02 = e0.k0(0, false);
            if (!k02.isEmpty()) {
                npd npdVar2 = this.K;
                if (npdVar2 == null) {
                    npdVar2 = new npd();
                    this.K = npdVar2;
                }
                npdVar2.documents = k02;
                if (sx3Var2.y1 != null) {
                    k02.add(0, sx3Var2.n1);
                }
                this.K.set = new b0d();
                this.K.set.title = md6.M0(2131745895, null);
                arrayList5.add(this.K);
            }
        }
        arrayList5.addAll(e0.u0(hx3Var3.a == 0 ? 5 : 0));
        int i5 = 0;
        while (i5 < arrayList5.size()) {
            jpd jpdVar2 = (jpd) arrayList5.get(i5);
            sparseIntArray2.put(this.y, i5);
            arrayList4.add(z);
            this.y += i3;
            arrayList4.addAll(jpdVar2.documents);
            this.y = jpdVar2.documents.size() + this.y;
            String str2 = jpdVar2 == this.K ? "recent" : jpdVar2 == this.J ? "fav" : jpdVar2;
            int i6 = 0;
            while (i6 < jpdVar2.documents.size()) {
                hashMap.put(Long.valueOf(jpdVar2.documents.get(i6).id), str2);
                i6++;
                sparseIntArray2 = sparseIntArray2;
            }
            SparseIntArray sparseIntArray3 = sparseIntArray2;
            x04 x04Var = new x04();
            x04Var.c = jpdVar2.documents;
            x04Var.b = jpdVar2.set;
            x04Var.f = true;
            x04Var.g = false;
            x04Var.h = true;
            x04Var.e = true;
            if (jpdVar2 == this.J) {
                x04Var.j = R.drawable.emoji_tabs_faves;
            } else if (jpdVar2 == this.K) {
                x04Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(x04Var);
            arrayList6.add(jpdVar2);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (hx3Var3.a == 0) {
            ArrayList arrayList8 = e0.w0[1];
            if (arrayList8 != null) {
                int i7 = 0;
                while (i7 < arrayList8.size()) {
                    vzc vzcVar = (vzc) arrayList8.get(i7);
                    if (!(vzcVar instanceof a0d)) {
                        if (vzcVar instanceof xzc) {
                            npd npdVar3 = new npd();
                            uzc uzcVar = vzcVar.set;
                            npdVar3.set = uzcVar;
                            npdVar3.documents = ((xzc) vzcVar).documents;
                            ArrayList arrayList9 = arrayList8;
                            i = i7;
                            Long valueOf = Long.valueOf(uzcVar.id);
                            HashMap hashMap2 = this.e;
                            ArrayList<tzc> arrayList10 = (ArrayList) hashMap2.get(valueOf);
                            npdVar3.packs = arrayList10;
                            if (arrayList10 == null) {
                                HashMap hashMap3 = new HashMap();
                                sx3Var = sx3Var2;
                                int i8 = 0;
                                while (i8 < npdVar3.documents.size()) {
                                    dsb dsbVar = npdVar3.documents.get(i8);
                                    if (dsbVar == null) {
                                        ex3Var3 = ex3Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = lw3.j(n57.W(dsbVar, null, null), null);
                                        ex3Var3 = ex3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((jw3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            hx3 hx3Var4 = hx3Var3;
                                            i9 = zlg.f(i9, 1, dsbVar.id, arrayList3);
                                            hx3Var3 = hx3Var4;
                                            j = arrayList12;
                                            dsbVar = dsbVar;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    ex3Var4 = ex3Var3;
                                    hx3Var3 = hx3Var3;
                                }
                                hx3Var2 = hx3Var3;
                                ex3Var2 = ex3Var4;
                                arrayList = arrayList9;
                                npdVar3.packs = new ArrayList<>();
                                for (Map.Entry entry : hashMap3.entrySet()) {
                                    tzc tzcVar = new tzc();
                                    tzcVar.emoticon = (String) entry.getKey();
                                    tzcVar.documents = (ArrayList) entry.getValue();
                                    npdVar3.packs.add(tzcVar);
                                }
                                hashMap2.put(Long.valueOf(npdVar3.set.id), npdVar3.packs);
                            } else {
                                hx3Var2 = hx3Var3;
                                ex3Var2 = ex3Var4;
                                sx3Var = sx3Var2;
                                arrayList = arrayList9;
                            }
                            jpdVar = npdVar3;
                            if (jpdVar.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        hx3Var2 = hx3Var3;
                        ex3Var2 = ex3Var4;
                        sx3Var = sx3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    jpdVar = ut6.e0(sx3Var2.a).o0(ut6.c0(vzcVar.set), false);
                    if (jpdVar != null) {
                        hx3Var2 = hx3Var3;
                        ex3Var2 = ex3Var4;
                        sx3Var = sx3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (jpdVar.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                uzc uzcVar2 = ((x04) arrayList7.get(i10)).b;
                                if (uzcVar2 == null || uzcVar2.id != jpdVar.set.id) {
                                }
                            }
                            arrayList5.add(jpdVar);
                            arrayList6.add(jpdVar);
                            sparseIntArray = sparseIntArray4;
                            sparseIntArray.put(this.y, i5);
                            i5++;
                            arrayList4.add(null);
                            this.y++;
                            arrayList4.addAll(jpdVar.documents);
                            this.y = jpdVar.documents.size() + this.y;
                            for (int i11 = 0; i11 < jpdVar.documents.size(); i11++) {
                                hashMap.put(Long.valueOf(jpdVar.documents.get(i11).id), jpdVar);
                            }
                            x04 x04Var2 = new x04();
                            x04Var2.c = jpdVar.documents;
                            x04Var2.b = jpdVar.set;
                            x04Var2.f = false;
                            x04Var2.g = true;
                            x04Var2.h = true;
                            x04Var2.e = true;
                            arrayList7.add(x04Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    hx3Var2 = hx3Var3;
                    ex3Var2 = ex3Var4;
                    sx3Var = sx3Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    sx3Var2 = sx3Var;
                    arrayList8 = arrayList;
                    ex3Var4 = ex3Var2;
                    hx3Var3 = hx3Var2;
                }
            }
            hx3 hx3Var5 = hx3Var3;
            ex3Var = ex3Var4;
            boolean z2 = false;
            for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                try {
                    z2 = ((jpd) arrayList6.get(i12)).set.title.toLowerCase().contains("staticemoji");
                } catch (Exception unused) {
                }
                if (z2) {
                    break;
                }
            }
            if (!z2 && (o0 = e0.o0(this.I, false)) != null) {
                arrayList6.add(o0);
            }
            hx3Var = hx3Var5;
        } else {
            ex3Var = ex3Var4;
            hx3Var = hx3Var3;
        }
        hx3Var.r = true;
        if (this.c != arrayList6.size()) {
            HashMap hashMap4 = this.d;
            hashMap4.clear();
            for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                jpd jpdVar3 = (jpd) arrayList6.get(i13);
                if (jpdVar3 != null) {
                    for (int i14 = 0; i14 < jpdVar3.packs.size(); i14++) {
                        String str3 = jpdVar3.packs.get(i14).emoticon;
                        ArrayList arrayList13 = (ArrayList) hashMap4.get(str3);
                        if (arrayList13 == null) {
                            arrayList13 = new ArrayList();
                            hashMap4.put(str3, arrayList13);
                        }
                        arrayList13.addAll(jpdVar3.packs.get(i14).documents);
                    }
                }
            }
            this.c = arrayList6.size();
        }
        this.x = false;
        ex3Var.p(arrayList7);
        this.M = null;
        f();
    }

    @Override // d89
    public final int b() {
        return this.y;
    }

    @Override // d89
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

    @Override // d89
    public final void t(z89 z89Var, int i) {
        uzc uzcVar;
        hx3 hx3Var = this.R;
        sx3 sx3Var = hx3Var.s;
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new l89(-1, (int) sx3Var.q1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.H.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    jpd jpdVar = (jpd) arrayList.get(i3);
                    String str = (jpdVar == null || (uzcVar = jpdVar.set) == null) ? "" : uzcVar.title;
                    n1b n1bVar = (n1b) view;
                    if (this.M == null) {
                        n1bVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        n1bVar.a(0, str);
                        return;
                    } else {
                        n1bVar.b(str, 0, null, indexOf, this.M.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                dx3 dx3Var = (dx3) view;
                int i4 = this.O;
                if (dx3Var.b != i4) {
                    dx3Var.b = i4;
                    d1a.C(yhf.w0, dx3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        dsb dsbVar = i >= arrayList2.size() ? null : (dsb) arrayList2.get(i);
        ww3 ww3Var = (ww3) view;
        if (dsbVar == sx3Var.n1) {
            ww3Var.setSticker(null);
            mm2 mm2Var = ww3Var.a;
            if (mm2Var == null) {
                ShapeDrawable Z = eve.Z(pm.M(28.0f), -1);
                int i5 = eve.yf;
                bwe K = fwe.K(0.12f, i5);
                fwe.k(ww3Var, Z, K.a, -1, 2, K.d, sx3Var.K0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = hx3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                fwe.x(ww3Var, mutate, i5, sx3Var.K0, PorterDuff.Mode.MULTIPLY);
                mm2Var = new mm2(Z, mutate);
                int M = pm.M(56.0f);
                int M2 = pm.M(56.0f);
                mm2Var.h = M;
                mm2Var.n = M2;
                int M3 = pm.M(24.0f);
                int M4 = pm.M(24.0f);
                mm2Var.e = M3;
                mm2Var.f = M4;
                mm2Var.r = true;
                ww3Var.a = mm2Var;
            }
            ww3Var.setDrawable(mm2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (dsbVar == null && longValue == 0) {
            return;
        }
        int i6 = hx3Var.a;
        if (i6 != 0) {
            ww3Var.a(null, i6 == 1);
            ww3Var.setSticker(dsbVar);
            return;
        }
        if (dsbVar != null) {
            ww3Var.setSticker(null);
            ww3Var.a(dsbVar, hx3Var.a == 1);
            return;
        }
        ww3Var.setSticker(null);
        boolean z = hx3Var.a == 1;
        if (ww3Var.h != longValue) {
            en enVar = ww3Var.d;
            if (enVar != null) {
                enVar.o(ww3Var);
            }
            if (longValue == 0) {
                ww3Var.b = false;
                ww3Var.h = 0L;
                ww3Var.d = null;
                return;
            }
            ww3Var.b = true;
            ww3Var.h = longValue;
            en m = en.m(ww3Var.c, longValue, null, a3i.e(z ? 1 : 16388) ? 3 : 13);
            ww3Var.d = m;
            if (ww3Var.s) {
                m.b(ww3Var);
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        hx3 hx3Var = this.R;
        sx3 sx3Var = hx3Var.s;
        if (i == 0) {
            view = new View(hx3Var.getContext());
        } else if (i == 1) {
            Context context = hx3Var.getContext();
            int i2 = sx3.B1;
            view = new n1b(context, true, false, sx3Var.K0, false);
        } else if (i == 3) {
            Context context2 = hx3Var.getContext();
            boolean z = hx3Var.a == 0;
            dx3 dx3Var = new dx3(context2);
            dx3Var.b = -1;
            vf0 vf0Var = new vf0(context2);
            dx3Var.a = vf0Var;
            dx3Var.addView(vf0Var, f2i.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(md6.M0(z ? 2131747749 : 2131747685, null));
            dx3Var.addView(textView, f2i.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = dx3Var;
        } else if (i == 4) {
            qx3 qx3Var = new qx3(sx3Var, hx3Var.getContext());
            sx3Var.A1.add(qx3Var);
            qx3Var.e = new qw3(sx3Var, (byte) 2);
            view = qx3Var;
        } else {
            view = new ww3(hx3Var.getContext(), hx3Var.b);
        }
        return new k79(view);
    }
}
