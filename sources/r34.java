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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r34 extends zo9 {
    public final TLRPC.TL_inputStickerSetShortName I;
    public TLRPC.TL_messages_stickerSet J;
    public TLRPC.TL_messages_stickerSet K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final /* synthetic */ s34 R;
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
    public final j24 Q = new j24((Object) this, (byte) 5);

    public r34(s34 s34Var) {
        this.R = s34Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.I = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        p34 p34Var;
        s34 s34Var;
        TLRPC.TL_messages_stickerSet o0;
        int i;
        s34 s34Var2;
        p34 p34Var2;
        d44 d44Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        p34 p34Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.L = str;
        s34 s34Var3 = this.R;
        p34 p34Var4 = s34Var3.e;
        d44 d44Var2 = s34Var3.s;
        j24 j24Var = this.Q;
        int i3 = 1;
        if (str != null) {
            s34Var3.f.c(true);
            p34Var4.n(false);
            cn.r(j24Var);
            cn.h3(j24Var, 100L);
            return;
        }
        p34Var4.n(true);
        cn.r(j24Var);
        int i4 = d44.B1;
        x57 e0 = x57.e0(d44Var2.a);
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
        if (s34Var3.a == 1) {
            if (d44Var2.z1 != null && (d44Var2.A0(0) || d44Var2.A0(1) || d44Var2.A0(2) || d44Var2.A0(3) || d44Var2.A0(4))) {
                arrayList4.add(d44Var2.m1);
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
                this.J.set.title = xo6.M0(2131750764, null);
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
                if (d44Var2.y1 != null) {
                    k02.add(0, d44Var2.n1);
                }
                this.K.set = new TLRPC.TL_stickerSet();
                this.K.set.title = xo6.M0(2131745925, null);
                arrayList5.add(this.K);
            }
        }
        arrayList5.addAll(e0.u0(s34Var3.a == 0 ? 5 : 0));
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
            d84 d84Var = new d84();
            d84Var.c = tL_messages_stickerSet4.documents;
            d84Var.b = tL_messages_stickerSet4.set;
            d84Var.f = true;
            d84Var.g = false;
            d84Var.h = true;
            d84Var.e = true;
            if (tL_messages_stickerSet4 == this.J) {
                d84Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.K) {
                d84Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(d84Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (s34Var3.a == 0) {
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
                            ArrayList<TLRPC.TL_stickerPack> arrayList10 = (ArrayList) hashMap2.get(valueOf);
                            tL_messages_stickerSet5.packs = arrayList10;
                            if (arrayList10 == null) {
                                HashMap hashMap3 = new HashMap();
                                d44Var = d44Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        p34Var3 = p34Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = u24.j(fi7.W(document, null, null), null);
                                        p34Var3 = p34Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((s24) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            s34 s34Var4 = s34Var3;
                                            i9 = ide.f(i9, 1, document.id, arrayList3);
                                            s34Var3 = s34Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    p34Var4 = p34Var3;
                                    s34Var3 = s34Var3;
                                }
                                s34Var2 = s34Var3;
                                p34Var2 = p34Var4;
                                arrayList = arrayList9;
                                tL_messages_stickerSet5.packs = new ArrayList<>();
                                for (Map.Entry entry : hashMap3.entrySet()) {
                                    TLRPC.TL_stickerPack tL_stickerPack = new TLRPC.TL_stickerPack();
                                    tL_stickerPack.emoticon = (String) entry.getKey();
                                    tL_stickerPack.documents = (ArrayList) entry.getValue();
                                    tL_messages_stickerSet5.packs.add(tL_stickerPack);
                                }
                                hashMap2.put(Long.valueOf(tL_messages_stickerSet5.set.id), tL_messages_stickerSet5.packs);
                            } else {
                                s34Var2 = s34Var3;
                                p34Var2 = p34Var4;
                                d44Var = d44Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        s34Var2 = s34Var3;
                        p34Var2 = p34Var4;
                        d44Var = d44Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = x57.e0(d44Var2.a).o0(x57.c0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        s34Var2 = s34Var3;
                        p34Var2 = p34Var4;
                        d44Var = d44Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((d84) arrayList7.get(i10)).b;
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
                            d84 d84Var2 = new d84();
                            d84Var2.c = tL_messages_stickerSet.documents;
                            d84Var2.b = tL_messages_stickerSet.set;
                            d84Var2.f = false;
                            d84Var2.g = true;
                            d84Var2.h = true;
                            d84Var2.e = true;
                            arrayList7.add(d84Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    s34Var2 = s34Var3;
                    p34Var2 = p34Var4;
                    d44Var = d44Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    d44Var2 = d44Var;
                    arrayList8 = arrayList;
                    p34Var4 = p34Var2;
                    s34Var3 = s34Var2;
                }
            }
            s34 s34Var5 = s34Var3;
            p34Var = p34Var4;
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
            s34Var = s34Var5;
        } else {
            p34Var = p34Var4;
            s34Var = s34Var3;
        }
        s34Var.r = true;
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
        p34Var.p(arrayList7);
        this.M = null;
        f();
    }

    @Override // zo9
    public final int b() {
        return this.y;
    }

    @Override // zo9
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

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        TLRPC.StickerSet stickerSet;
        s34 s34Var = this.R;
        d44 d44Var = s34Var.s;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new hp9(-1, (int) d44Var.q1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.H.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    knb knbVar = (knb) view;
                    if (this.M == null) {
                        knbVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        knbVar.a(0, str);
                        return;
                    } else {
                        knbVar.b(str, 0, null, indexOf, this.M.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                o34 o34Var = (o34) view;
                int i4 = this.O;
                if (o34Var.b != i4) {
                    o34Var.b = i4;
                    xja.C(hwc.w0, o34Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        g34 g34Var = (g34) view;
        if (document == d44Var.n1) {
            g34Var.setSticker(null);
            sr2 sr2Var = g34Var.a;
            if (sr2Var == null) {
                ShapeDrawable Z = l8c.Z(cn.M(28.0f), -1);
                int i5 = l8c.yf;
                j9c K = n9c.K(0.12f, i5);
                n9c.k(g34Var, Z, K.a, -1, 2, K.d, d44Var.K0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = s34Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                n9c.x(g34Var, mutate, i5, d44Var.K0, PorterDuff.Mode.MULTIPLY);
                sr2Var = new sr2(Z, mutate);
                int M = cn.M(56.0f);
                int M2 = cn.M(56.0f);
                sr2Var.h = M;
                sr2Var.n = M2;
                int M3 = cn.M(24.0f);
                int M4 = cn.M(24.0f);
                sr2Var.e = M3;
                sr2Var.f = M4;
                sr2Var.r = true;
                g34Var.a = sr2Var;
            }
            g34Var.setDrawable(sr2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = s34Var.a;
        if (i6 != 0) {
            g34Var.a(null, i6 == 1);
            g34Var.setSticker(document);
            return;
        }
        if (document != null) {
            g34Var.setSticker(null);
            g34Var.a(document, s34Var.a == 1);
            return;
        }
        g34Var.setSticker(null);
        boolean z = s34Var.a == 1;
        if (g34Var.h != longValue) {
            rn rnVar = g34Var.d;
            if (rnVar != null) {
                rnVar.o(g34Var);
            }
            if (longValue == 0) {
                g34Var.b = false;
                g34Var.h = 0L;
                g34Var.d = null;
                return;
            }
            g34Var.b = true;
            g34Var.h = longValue;
            rn m = rn.m(g34Var.c, longValue, null, ol6.e(z ? 1 : 16388) ? 3 : 13);
            g34Var.d = m;
            if (g34Var.s) {
                m.b(g34Var);
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        s34 s34Var = this.R;
        d44 d44Var = s34Var.s;
        if (i == 0) {
            view = new View(s34Var.getContext());
        } else if (i == 1) {
            Context context = s34Var.getContext();
            int i2 = d44.B1;
            view = new knb(context, true, false, d44Var.K0, false);
        } else if (i == 3) {
            Context context2 = s34Var.getContext();
            boolean z = s34Var.a == 0;
            o34 o34Var = new o34(context2);
            o34Var.b = -1;
            yg0 yg0Var = new yg0(context2);
            o34Var.a = yg0Var;
            o34Var.addView(yg0Var, mgf.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(xo6.M0(z ? 2131747779 : 2131747715, null));
            o34Var.addView(textView, mgf.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = o34Var;
        } else if (i == 4) {
            b44 b44Var = new b44(d44Var, s34Var.getContext());
            d44Var.A1.add(b44Var);
            b44Var.e = new z24(d44Var, (byte) 2);
            view = b44Var;
        } else {
            view = new g34(s34Var.getContext(), s34Var.b);
        }
        return new eo9(view);
    }
}
