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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l34 extends un9 {
    public final TLRPC.TL_inputStickerSetShortName I;
    public TLRPC.TL_messages_stickerSet J;
    public TLRPC.TL_messages_stickerSet K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final /* synthetic */ m34 R;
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
    public final f24 Q = new f24((Object) this, (byte) 4);

    public l34(m34 m34Var) {
        this.R = m34Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.I = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        j34 j34Var;
        m34 m34Var;
        TLRPC.TL_messages_stickerSet o0;
        int i;
        m34 m34Var2;
        j34 j34Var2;
        x34 x34Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        j34 j34Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.L = str;
        m34 m34Var3 = this.R;
        j34 j34Var4 = m34Var3.e;
        x34 x34Var2 = m34Var3.s;
        f24 f24Var = this.Q;
        int i3 = 1;
        if (str != null) {
            m34Var3.f.c(true);
            j34Var4.n(false);
            an.r(f24Var);
            an.i3(f24Var, 100L);
            return;
        }
        j34Var4.n(true);
        an.r(f24Var);
        int i4 = x34.B1;
        c57 e0 = c57.e0(x34Var2.a);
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
        if (m34Var3.a == 1) {
            if (x34Var2.z1 != null && (x34Var2.A0(0) || x34Var2.A0(1) || x34Var2.A0(2) || x34Var2.A0(3) || x34Var2.A0(4))) {
                arrayList4.add(x34Var2.m1);
                this.y++;
            }
            ArrayList<TLRPC.Document> k0 = e0.k0(2, false);
            if (!k0.isEmpty()) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.J;
                if (tL_messages_stickerSet2 == null) {
                    tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                    this.J = tL_messages_stickerSet2;
                }
                tL_messages_stickerSet2.documents = k0;
                tL_messages_stickerSet2.set = new TLRPC.TL_stickerSet();
                this.J.set.title = oo6.M0(2131750764, null);
                arrayList5.add(this.J);
            }
            ArrayList<TLRPC.Document> k02 = e0.k0(0, false);
            if (!k02.isEmpty()) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.K;
                if (tL_messages_stickerSet3 == null) {
                    tL_messages_stickerSet3 = new TLRPC.TL_messages_stickerSet();
                    this.K = tL_messages_stickerSet3;
                }
                tL_messages_stickerSet3.documents = k02;
                if (x34Var2.y1 != null) {
                    k02.add(0, x34Var2.n1);
                }
                this.K.set = new TLRPC.TL_stickerSet();
                this.K.set.title = oo6.M0(2131745928, null);
                arrayList5.add(this.K);
            }
        }
        arrayList5.addAll(e0.u0(m34Var3.a == 0 ? 5 : 0));
        int i5 = 0;
        while (i5 < arrayList5.size()) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList5.get(i5);
            sparseIntArray2.put(this.y, i5);
            arrayList4.add(z);
            this.y += i3;
            arrayList4.addAll(tL_messages_stickerSet4.documents);
            this.y = tL_messages_stickerSet4.documents.size() + this.y;
            String str2 = tL_messages_stickerSet4 == this.K ? "recent" : tL_messages_stickerSet4 == this.J ? "fav" : tL_messages_stickerSet4;
            int i6 = 0;
            while (i6 < tL_messages_stickerSet4.documents.size()) {
                hashMap.put(Long.valueOf(tL_messages_stickerSet4.documents.get(i6).id), str2);
                i6++;
                sparseIntArray2 = sparseIntArray2;
            }
            SparseIntArray sparseIntArray3 = sparseIntArray2;
            w74 w74Var = new w74();
            w74Var.c = tL_messages_stickerSet4.documents;
            w74Var.b = tL_messages_stickerSet4.set;
            w74Var.f = true;
            w74Var.g = false;
            w74Var.h = true;
            w74Var.e = true;
            if (tL_messages_stickerSet4 == this.J) {
                w74Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.K) {
                w74Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(w74Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (m34Var3.a == 0) {
            ArrayList arrayList8 = e0.w0[1];
            if (arrayList8 != null) {
                int i7 = 0;
                while (i7 < arrayList8.size()) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList8.get(i7);
                    if (!(stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered)) {
                        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = new TLRPC.TL_messages_stickerSet();
                            TLRPC.StickerSet stickerSet = stickerSetCovered.set;
                            tL_messages_stickerSet5.set = stickerSet;
                            tL_messages_stickerSet5.documents = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                            ArrayList arrayList9 = arrayList8;
                            i = i7;
                            Long valueOf = Long.valueOf(stickerSet.id);
                            HashMap hashMap2 = this.e;
                            ArrayList<g8c> arrayList10 = (ArrayList) hashMap2.get(valueOf);
                            tL_messages_stickerSet5.packs = arrayList10;
                            if (arrayList10 == null) {
                                HashMap hashMap3 = new HashMap();
                                x34Var = x34Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        j34Var3 = j34Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = o24.j(hh7.W(document, null, null), null);
                                        j34Var3 = j34Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((m24) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            m34 m34Var4 = m34Var3;
                                            i9 = vsf.f(i9, 1, document.id, arrayList3);
                                            m34Var3 = m34Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    j34Var4 = j34Var3;
                                    m34Var3 = m34Var3;
                                }
                                m34Var2 = m34Var3;
                                j34Var2 = j34Var4;
                                arrayList = arrayList9;
                                tL_messages_stickerSet5.packs = new ArrayList<>();
                                for (Map.Entry entry : hashMap3.entrySet()) {
                                    g8c g8cVar = new g8c();
                                    g8cVar.emoticon = (String) entry.getKey();
                                    g8cVar.documents = (ArrayList) entry.getValue();
                                    tL_messages_stickerSet5.packs.add(g8cVar);
                                }
                                hashMap2.put(Long.valueOf(tL_messages_stickerSet5.set.id), tL_messages_stickerSet5.packs);
                            } else {
                                m34Var2 = m34Var3;
                                j34Var2 = j34Var4;
                                x34Var = x34Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        m34Var2 = m34Var3;
                        j34Var2 = j34Var4;
                        x34Var = x34Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = c57.e0(x34Var2.a).o0(c57.c0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        m34Var2 = m34Var3;
                        j34Var2 = j34Var4;
                        x34Var = x34Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((w74) arrayList7.get(i10)).b;
                                if (stickerSet2 == null || stickerSet2.id != tL_messages_stickerSet.set.id) {
                                }
                            }
                            arrayList5.add(tL_messages_stickerSet);
                            arrayList6.add(tL_messages_stickerSet);
                            sparseIntArray = sparseIntArray4;
                            sparseIntArray.put(this.y, i5);
                            i5++;
                            arrayList4.add(null);
                            this.y++;
                            arrayList4.addAll(tL_messages_stickerSet.documents);
                            this.y = tL_messages_stickerSet.documents.size() + this.y;
                            for (int i11 = 0; i11 < tL_messages_stickerSet.documents.size(); i11++) {
                                hashMap.put(Long.valueOf(tL_messages_stickerSet.documents.get(i11).id), tL_messages_stickerSet);
                            }
                            w74 w74Var2 = new w74();
                            w74Var2.c = tL_messages_stickerSet.documents;
                            w74Var2.b = tL_messages_stickerSet.set;
                            w74Var2.f = false;
                            w74Var2.g = true;
                            w74Var2.h = true;
                            w74Var2.e = true;
                            arrayList7.add(w74Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    m34Var2 = m34Var3;
                    j34Var2 = j34Var4;
                    x34Var = x34Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    x34Var2 = x34Var;
                    arrayList8 = arrayList;
                    j34Var4 = j34Var2;
                    m34Var3 = m34Var2;
                }
            }
            m34 m34Var5 = m34Var3;
            j34Var = j34Var4;
            boolean z2 = false;
            for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                try {
                    z2 = ((TLRPC.TL_messages_stickerSet) arrayList6.get(i12)).set.title.toLowerCase().contains("staticemoji");
                } catch (Exception unused) {
                }
                if (z2) {
                    break;
                }
            }
            if (!z2 && (o0 = e0.o0(this.I, false)) != null) {
                arrayList6.add(o0);
            }
            m34Var = m34Var5;
        } else {
            j34Var = j34Var4;
            m34Var = m34Var3;
        }
        m34Var.r = true;
        if (this.c != arrayList6.size()) {
            HashMap hashMap4 = this.d;
            hashMap4.clear();
            for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i13);
                if (tL_messages_stickerSet6 != null) {
                    for (int i14 = 0; i14 < tL_messages_stickerSet6.packs.size(); i14++) {
                        String str3 = tL_messages_stickerSet6.packs.get(i14).emoticon;
                        ArrayList arrayList13 = (ArrayList) hashMap4.get(str3);
                        if (arrayList13 == null) {
                            arrayList13 = new ArrayList();
                            hashMap4.put(str3, arrayList13);
                        }
                        arrayList13.addAll(tL_messages_stickerSet6.packs.get(i14).documents);
                    }
                }
            }
            this.c = arrayList6.size();
        }
        this.x = false;
        j34Var.p(arrayList7);
        this.M = null;
        f();
    }

    @Override // un9
    public final int b() {
        return this.y;
    }

    @Override // un9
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

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        TLRPC.StickerSet stickerSet;
        m34 m34Var = this.R;
        x34 x34Var = m34Var.s;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new co9(-1, (int) x34Var.q1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.H.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    emb embVar = (emb) view;
                    if (this.M == null) {
                        embVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        embVar.a(0, str);
                        return;
                    } else {
                        embVar.b(str, 0, null, indexOf, this.M.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                i34 i34Var = (i34) view;
                int i4 = this.O;
                if (i34Var.b != i4) {
                    i34Var.b = i4;
                    pia.C(aee.w0, i34Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        a34 a34Var = (a34) view;
        if (document == x34Var.n1) {
            a34Var.setSticker(null);
            jr2 jr2Var = a34Var.a;
            if (jr2Var == null) {
                ShapeDrawable Z = fqd.Z(an.M(28.0f), -1);
                int i5 = fqd.yf;
                drd K = hrd.K(0.12f, i5);
                hrd.k(a34Var, Z, K.a, -1, 2, K.d, x34Var.K0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = m34Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                hrd.x(a34Var, mutate, i5, x34Var.K0, PorterDuff.Mode.MULTIPLY);
                jr2Var = new jr2(Z, mutate);
                int M = an.M(56.0f);
                int M2 = an.M(56.0f);
                jr2Var.h = M;
                jr2Var.n = M2;
                int M3 = an.M(24.0f);
                int M4 = an.M(24.0f);
                jr2Var.e = M3;
                jr2Var.f = M4;
                jr2Var.r = true;
                a34Var.a = jr2Var;
            }
            a34Var.setDrawable(jr2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = m34Var.a;
        if (i6 != 0) {
            a34Var.a(null, i6 == 1);
            a34Var.setSticker(document);
            return;
        }
        if (document != null) {
            a34Var.setSticker(null);
            a34Var.a(document, m34Var.a == 1);
            return;
        }
        a34Var.setSticker(null);
        boolean z = m34Var.a == 1;
        if (a34Var.h != longValue) {
            pn pnVar = a34Var.d;
            if (pnVar != null) {
                pnVar.o(a34Var);
            }
            if (longValue == 0) {
                a34Var.b = false;
                a34Var.h = 0L;
                a34Var.d = null;
                return;
            }
            a34Var.b = true;
            a34Var.h = longValue;
            pn m = pn.m(a34Var.c, longValue, null, gl6.e(z ? 1 : 16388) ? 3 : 13);
            a34Var.d = m;
            if (a34Var.s) {
                m.b(a34Var);
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        m34 m34Var = this.R;
        x34 x34Var = m34Var.s;
        if (i == 0) {
            view = new View(m34Var.getContext());
        } else if (i == 1) {
            Context context = m34Var.getContext();
            int i2 = x34.B1;
            view = new emb(context, true, false, x34Var.K0, false);
        } else if (i == 3) {
            Context context2 = m34Var.getContext();
            boolean z = m34Var.a == 0;
            i34 i34Var = new i34(context2);
            i34Var.b = -1;
            vg0 vg0Var = new vg0(context2);
            i34Var.a = vg0Var;
            i34Var.addView(vg0Var, hyg.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(oo6.M0(z ? 2131747782 : 2131747718, null));
            i34Var.addView(textView, hyg.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = i34Var;
        } else if (i == 4) {
            v34 v34Var = new v34(x34Var, m34Var.getContext());
            x34Var.A1.add(v34Var);
            v34Var.e = new t24(x34Var, (byte) 2);
            view = v34Var;
        } else {
            view = new a34(m34Var.getContext(), m34Var.b);
        }
        return new zm9(view);
    }
}
