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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tx3 extends aa9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final /* synthetic */ ux3 O;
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
    public final SparseIntArray E = new SparseIntArray();
    public final HashSet M = new HashSet();
    public final zw3 N = new zw3((Object) this, (byte) 2);

    public tx3(ux3 ux3Var) {
        this.O = ux3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        rx3 rx3Var;
        ux3 ux3Var;
        TLRPC.TL_messages_stickerSet n0;
        int i;
        ux3 ux3Var2;
        rx3 rx3Var2;
        fy3 fy3Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        rx3 rx3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.I = str;
        ux3 ux3Var3 = this.O;
        rx3 rx3Var4 = ux3Var3.e;
        fy3 fy3Var2 = ux3Var3.s;
        zw3 zw3Var = this.N;
        int i3 = 1;
        if (str != null) {
            ux3Var3.f.c(true);
            rx3Var4.n(false);
            hm.r(zw3Var);
            hm.d3(zw3Var, 100L);
            return;
        }
        rx3Var4.n(true);
        hm.r(zw3Var);
        int i4 = fy3.C1;
        iu6 d0 = iu6.d0(fy3Var2.a);
        this.y = 0;
        ArrayList arrayList4 = this.s;
        arrayList4.clear();
        this.w.clear();
        SparseIntArray sparseIntArray2 = this.E;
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
        if (ux3Var3.a == 1) {
            if (fy3Var2.A1 != null && (fy3Var2.F0(0) || fy3Var2.F0(1) || fy3Var2.F0(2) || fy3Var2.F0(3) || fy3Var2.F0(4))) {
                arrayList4.add(fy3Var2.n1);
                this.y++;
            }
            ArrayList<TLRPC.Document> j0 = d0.j0(2, false);
            if (!j0.isEmpty()) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.G;
                if (tL_messages_stickerSet2 == null) {
                    tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                    this.G = tL_messages_stickerSet2;
                }
                tL_messages_stickerSet2.documents = j0;
                tL_messages_stickerSet2.set = new TLRPC.TL_stickerSet();
                this.G.set.title = nd6.M0(2131750774, null);
                arrayList5.add(this.G);
            }
            ArrayList<TLRPC.Document> j02 = d0.j0(0, false);
            if (!j02.isEmpty()) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.H;
                if (tL_messages_stickerSet3 == null) {
                    tL_messages_stickerSet3 = new TLRPC.TL_messages_stickerSet();
                    this.H = tL_messages_stickerSet3;
                }
                tL_messages_stickerSet3.documents = j02;
                if (fy3Var2.z1 != null) {
                    j02.add(0, fy3Var2.o1);
                }
                this.H.set = new TLRPC.TL_stickerSet();
                this.H.set.title = nd6.M0(2131746059, null);
                arrayList5.add(this.H);
            }
        }
        arrayList5.addAll(d0.t0(ux3Var3.a == 0 ? 5 : 0));
        int i5 = 0;
        while (i5 < arrayList5.size()) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList5.get(i5);
            sparseIntArray2.put(this.y, i5);
            arrayList4.add(z);
            this.y += i3;
            arrayList4.addAll(tL_messages_stickerSet4.documents);
            this.y = tL_messages_stickerSet4.documents.size() + this.y;
            String str2 = tL_messages_stickerSet4 == this.H ? "recent" : tL_messages_stickerSet4 == this.G ? "fav" : tL_messages_stickerSet4;
            int i6 = 0;
            while (i6 < tL_messages_stickerSet4.documents.size()) {
                hashMap.put(Long.valueOf(tL_messages_stickerSet4.documents.get(i6).id), str2);
                i6++;
                sparseIntArray2 = sparseIntArray2;
            }
            SparseIntArray sparseIntArray3 = sparseIntArray2;
            h24 h24Var = new h24();
            h24Var.c = tL_messages_stickerSet4.documents;
            h24Var.b = tL_messages_stickerSet4.set;
            h24Var.f = true;
            h24Var.g = false;
            h24Var.h = true;
            h24Var.e = true;
            if (tL_messages_stickerSet4 == this.G) {
                h24Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.H) {
                h24Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(h24Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (ux3Var3.a == 0) {
            ArrayList arrayList8 = d0.t0[1];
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
                                fy3Var = fy3Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        rx3Var3 = rx3Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = uw3.j(s67.V(document, null, null), null);
                                        rx3Var3 = rx3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((sw3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            ux3 ux3Var4 = ux3Var3;
                                            i9 = m2f.c(i9, 1, document.id, arrayList3);
                                            ux3Var3 = ux3Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    rx3Var4 = rx3Var3;
                                    ux3Var3 = ux3Var3;
                                }
                                ux3Var2 = ux3Var3;
                                rx3Var2 = rx3Var4;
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
                                ux3Var2 = ux3Var3;
                                rx3Var2 = rx3Var4;
                                fy3Var = fy3Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        ux3Var2 = ux3Var3;
                        rx3Var2 = rx3Var4;
                        fy3Var = fy3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = iu6.d0(fy3Var2.a).n0(iu6.b0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        ux3Var2 = ux3Var3;
                        rx3Var2 = rx3Var4;
                        fy3Var = fy3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((h24) arrayList7.get(i10)).b;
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
                            h24 h24Var2 = new h24();
                            h24Var2.c = tL_messages_stickerSet.documents;
                            h24Var2.b = tL_messages_stickerSet.set;
                            h24Var2.f = false;
                            h24Var2.g = true;
                            h24Var2.h = true;
                            h24Var2.e = true;
                            arrayList7.add(h24Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    ux3Var2 = ux3Var3;
                    rx3Var2 = rx3Var4;
                    fy3Var = fy3Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    fy3Var2 = fy3Var;
                    arrayList8 = arrayList;
                    rx3Var4 = rx3Var2;
                    ux3Var3 = ux3Var2;
                }
            }
            ux3 ux3Var5 = ux3Var3;
            rx3Var = rx3Var4;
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
            if (!z2 && (n0 = d0.n0(this.F, false)) != null) {
                arrayList6.add(n0);
            }
            ux3Var = ux3Var5;
        } else {
            rx3Var = rx3Var4;
            ux3Var = ux3Var3;
        }
        ux3Var.r = true;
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
        rx3Var.p(arrayList7);
        this.J = null;
        f();
    }

    @Override // aa9
    public final int b() {
        return this.y;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.x && i == this.y - 1) {
            return 3;
        }
        if (this.E.get(i, -1) >= 0) {
            return 1;
        }
        if (i < 0) {
            return 2;
        }
        ArrayList arrayList = this.s;
        return (i >= arrayList.size() || arrayList.get(i) != this.O.s.n1) ? 2 : 4;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        TLRPC.StickerSet stickerSet;
        ux3 ux3Var = this.O;
        fy3 fy3Var = ux3Var.s;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ja9(-1, (int) fy3Var.r1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.E.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    q6b q6bVar = (q6b) view;
                    if (this.J == null) {
                        q6bVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        q6bVar.a(0, str);
                        return;
                    } else {
                        q6bVar.b(str, 0, null, indexOf, this.J.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                qx3 qx3Var = (qx3) view;
                int i4 = this.L;
                if (qx3Var.b != i4) {
                    qx3Var.b = i4;
                    g4a.D(aec.t0, qx3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        ix3 ix3Var = (ix3) view;
        if (document == fy3Var.o1) {
            ix3Var.setSticker(null);
            go2 go2Var = ix3Var.a;
            if (go2Var == null) {
                ShapeDrawable b0 = brb.b0(hm.L(28.0f), -1);
                int i5 = brb.Ef;
                wrb K = asb.K(0.12f, i5);
                asb.k(ix3Var, b0, K.a, -1, 2, K.d, fy3Var.J0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = ux3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                asb.x(ix3Var, mutate, i5, fy3Var.J0, PorterDuff.Mode.MULTIPLY);
                go2Var = new go2(b0, mutate);
                int L = hm.L(56.0f);
                int L2 = hm.L(56.0f);
                go2Var.h = L;
                go2Var.n = L2;
                int L3 = hm.L(24.0f);
                int L4 = hm.L(24.0f);
                go2Var.e = L3;
                go2Var.f = L4;
                go2Var.r = true;
                ix3Var.a = go2Var;
            }
            ix3Var.setDrawable(go2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = ux3Var.a;
        if (i6 != 0) {
            ix3Var.a(null, i6 == 1);
            ix3Var.setSticker(document);
            return;
        }
        if (document != null) {
            ix3Var.setSticker(null);
            ix3Var.a(document, ux3Var.a == 1);
            return;
        }
        ix3Var.setSticker(null);
        boolean z = ux3Var.a == 1;
        if (ix3Var.h != longValue) {
            wm wmVar = ix3Var.d;
            if (wmVar != null) {
                wmVar.o(ix3Var);
            }
            if (longValue == 0) {
                ix3Var.b = false;
                ix3Var.h = 0L;
                ix3Var.d = null;
                return;
            }
            ix3Var.b = true;
            ix3Var.h = longValue;
            wm m = wm.m(ix3Var.c, longValue, null, ga6.e(z ? 1 : 16388) ? 3 : 13);
            ix3Var.d = m;
            if (ix3Var.w) {
                m.b(ix3Var);
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        ux3 ux3Var = this.O;
        fy3 fy3Var = ux3Var.s;
        if (i == 0) {
            view = new View(ux3Var.getContext());
        } else if (i == 1) {
            Context context = ux3Var.getContext();
            int i2 = fy3.C1;
            view = new q6b(context, true, false, fy3Var.J0, false);
        } else if (i == 3) {
            Context context2 = ux3Var.getContext();
            boolean z = ux3Var.a == 0;
            qx3 qx3Var = new qx3(context2);
            qx3Var.b = -1;
            df0 df0Var = new df0(context2);
            qx3Var.a = df0Var;
            qx3Var.addView(df0Var, dve.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(nd6.M0(z ? 2131747912 : 2131747848, null));
            qx3Var.addView(textView, dve.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = qx3Var;
        } else if (i == 4) {
            dy3 dy3Var = new dy3(fy3Var, ux3Var.getContext());
            fy3Var.B1.add(dy3Var);
            dy3Var.e = new ax3(fy3Var, (byte) 2);
            view = dy3Var;
        } else {
            view = new ix3(ux3Var.getContext(), ux3Var.b);
        }
        return new e99(view);
    }
}
