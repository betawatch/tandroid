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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class oz3 extends ig9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final /* synthetic */ pz3 O;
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
    public final vy3 N = new vy3((Object) this, (byte) 2);

    public oz3(pz3 pz3Var) {
        this.O = pz3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        mz3 mz3Var;
        pz3 pz3Var;
        TLRPC.TL_messages_stickerSet n0;
        int i;
        pz3 pz3Var2;
        mz3 mz3Var2;
        a04 a04Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        mz3 mz3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.I = str;
        pz3 pz3Var3 = this.O;
        mz3 mz3Var4 = pz3Var3.e;
        a04 a04Var2 = pz3Var3.s;
        vy3 vy3Var = this.N;
        int i3 = 1;
        if (str != null) {
            pz3Var3.f.c(true);
            mz3Var4.n(false);
            bm.r(vy3Var);
            bm.g3(vy3Var, 100L);
            return;
        }
        mz3Var4.n(true);
        bm.r(vy3Var);
        int i4 = a04.y1;
        py6 d0 = py6.d0(a04Var2.a);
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
        if (pz3Var3.a == 1) {
            if (a04Var2.w1 != null && (a04Var2.z0(0) || a04Var2.z0(1) || a04Var2.z0(2) || a04Var2.z0(3) || a04Var2.z0(4))) {
                arrayList4.add(a04Var2.j1);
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
                this.G.set.title = hi6.M0(2131750800, null);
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
                if (a04Var2.v1 != null) {
                    j02.add(0, a04Var2.k1);
                }
                this.H.set = new TLRPC.TL_stickerSet();
                this.H.set.title = hi6.M0(2131746006, null);
                arrayList5.add(this.H);
            }
        }
        arrayList5.addAll(d0.t0(pz3Var3.a == 0 ? 5 : 0));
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
            c44 c44Var = new c44();
            c44Var.c = tL_messages_stickerSet4.documents;
            c44Var.b = tL_messages_stickerSet4.set;
            c44Var.f = true;
            c44Var.g = false;
            c44Var.h = true;
            c44Var.e = true;
            if (tL_messages_stickerSet4 == this.G) {
                c44Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.H) {
                c44Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(c44Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (pz3Var3.a == 0) {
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
                                a04Var = a04Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        mz3Var3 = mz3Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = qy3.j(ab7.V(document, null, null), null);
                                        mz3Var3 = mz3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((oy3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            pz3 pz3Var4 = pz3Var3;
                                            i9 = caf.c(i9, 1, document.id, arrayList3);
                                            pz3Var3 = pz3Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    mz3Var4 = mz3Var3;
                                    pz3Var3 = pz3Var3;
                                }
                                pz3Var2 = pz3Var3;
                                mz3Var2 = mz3Var4;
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
                                pz3Var2 = pz3Var3;
                                mz3Var2 = mz3Var4;
                                a04Var = a04Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        pz3Var2 = pz3Var3;
                        mz3Var2 = mz3Var4;
                        a04Var = a04Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = py6.d0(a04Var2.a).n0(py6.b0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        pz3Var2 = pz3Var3;
                        mz3Var2 = mz3Var4;
                        a04Var = a04Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((c44) arrayList7.get(i10)).b;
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
                            c44 c44Var2 = new c44();
                            c44Var2.c = tL_messages_stickerSet.documents;
                            c44Var2.b = tL_messages_stickerSet.set;
                            c44Var2.f = false;
                            c44Var2.g = true;
                            c44Var2.h = true;
                            c44Var2.e = true;
                            arrayList7.add(c44Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    pz3Var2 = pz3Var3;
                    mz3Var2 = mz3Var4;
                    a04Var = a04Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    a04Var2 = a04Var;
                    arrayList8 = arrayList;
                    mz3Var4 = mz3Var2;
                    pz3Var3 = pz3Var2;
                }
            }
            pz3 pz3Var5 = pz3Var3;
            mz3Var = mz3Var4;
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
            pz3Var = pz3Var5;
        } else {
            mz3Var = mz3Var4;
            pz3Var = pz3Var3;
        }
        pz3Var.r = true;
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
        mz3Var.p(arrayList7);
        this.J = null;
        f();
    }

    @Override // ig9
    public final int b() {
        return this.y;
    }

    @Override // ig9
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
        return (i >= arrayList.size() || arrayList.get(i) != this.O.s.j1) ? 2 : 4;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        TLRPC.StickerSet stickerSet;
        pz3 pz3Var = this.O;
        a04 a04Var = pz3Var.s;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new qg9(-1, (int) a04Var.n1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.E.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    rdb rdbVar = (rdb) view;
                    if (this.J == null) {
                        rdbVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        rdbVar.a(0, str);
                        return;
                    } else {
                        rdbVar.b(str, 0, null, indexOf, this.J.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                lz3 lz3Var = (lz3) view;
                int i4 = this.L;
                if (lz3Var.b != i4) {
                    lz3Var.b = i4;
                    maa.D(dlc.t0, lz3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        ez3 ez3Var = (ez3) view;
        if (document == a04Var.k1) {
            ez3Var.setSticker(null);
            lp2 lp2Var = ez3Var.a;
            if (lp2Var == null) {
                ShapeDrawable Y = cyb.Y(bm.M(28.0f), -1);
                int i5 = cyb.yf;
                azb K = ezb.K(0.12f, i5);
                ezb.k(ez3Var, Y, K.a, -1, 2, K.d, a04Var.H0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = pz3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                ezb.x(ez3Var, mutate, i5, a04Var.H0, PorterDuff.Mode.MULTIPLY);
                lp2Var = new lp2(Y, mutate);
                int M = bm.M(56.0f);
                int M2 = bm.M(56.0f);
                lp2Var.h = M;
                lp2Var.n = M2;
                int M3 = bm.M(24.0f);
                int M4 = bm.M(24.0f);
                lp2Var.e = M3;
                lp2Var.f = M4;
                lp2Var.r = true;
                ez3Var.a = lp2Var;
            }
            ez3Var.setDrawable(lp2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = pz3Var.a;
        if (i6 != 0) {
            ez3Var.a(null, i6 == 1);
            ez3Var.setSticker(document);
            return;
        }
        if (document != null) {
            ez3Var.setSticker(null);
            ez3Var.a(document, pz3Var.a == 1);
            return;
        }
        ez3Var.setSticker(null);
        boolean z = pz3Var.a == 1;
        if (ez3Var.h != longValue) {
            qm qmVar = ez3Var.d;
            if (qmVar != null) {
                qmVar.o(ez3Var);
            }
            if (longValue == 0) {
                ez3Var.b = false;
                ez3Var.h = 0L;
                ez3Var.d = null;
                return;
            }
            ez3Var.b = true;
            ez3Var.h = longValue;
            qm m = qm.m(ez3Var.c, longValue, null, ye6.e(z ? 1 : 16388) ? 3 : 13);
            ez3Var.d = m;
            if (ez3Var.w) {
                m.b(ez3Var);
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        pz3 pz3Var = this.O;
        a04 a04Var = pz3Var.s;
        if (i == 0) {
            view = new View(pz3Var.getContext());
        } else if (i == 1) {
            Context context = pz3Var.getContext();
            int i2 = a04.y1;
            view = new rdb(context, true, false, a04Var.H0, false);
        } else if (i == 3) {
            Context context2 = pz3Var.getContext();
            boolean z = pz3Var.a == 0;
            lz3 lz3Var = new lz3(context2);
            lz3Var.b = -1;
            mf0 mf0Var = new mf0(context2);
            lz3Var.a = mf0Var;
            lz3Var.addView(mf0Var, h3f.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(hi6.M0(z ? 2131747859 : 2131747795, null));
            lz3Var.addView(textView, h3f.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = lz3Var;
        } else if (i == 4) {
            yz3 yz3Var = new yz3(a04Var, pz3Var.getContext());
            a04Var.x1.add(yz3Var);
            yz3Var.e = new wy3(a04Var, (byte) 2);
            view = yz3Var;
        } else {
            view = new ez3(pz3Var.getContext(), pz3Var.b);
        }
        return new nf9(view);
    }
}
