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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mz3 extends fg9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final /* synthetic */ nz3 O;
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
    public final ty3 N = new ty3((Object) this, (byte) 2);

    public mz3(nz3 nz3Var) {
        this.O = nz3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        kz3 kz3Var;
        nz3 nz3Var;
        TLRPC.TL_messages_stickerSet n0;
        int i;
        nz3 nz3Var2;
        kz3 kz3Var2;
        yz3 yz3Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        kz3 kz3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.I = str;
        nz3 nz3Var3 = this.O;
        kz3 kz3Var4 = nz3Var3.e;
        yz3 yz3Var2 = nz3Var3.s;
        ty3 ty3Var = this.N;
        int i3 = 1;
        if (str != null) {
            nz3Var3.f.c(true);
            kz3Var4.n(false);
            bm.r(ty3Var);
            bm.g3(ty3Var, 100L);
            return;
        }
        kz3Var4.n(true);
        bm.r(ty3Var);
        int i4 = yz3.y1;
        my6 d0 = my6.d0(yz3Var2.a);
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
        if (nz3Var3.a == 1) {
            if (yz3Var2.w1 != null && (yz3Var2.z0(0) || yz3Var2.z0(1) || yz3Var2.z0(2) || yz3Var2.z0(3) || yz3Var2.z0(4))) {
                arrayList4.add(yz3Var2.j1);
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
                this.G.set.title = fi6.M0(2131750800, null);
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
                if (yz3Var2.v1 != null) {
                    j02.add(0, yz3Var2.k1);
                }
                this.H.set = new TLRPC.TL_stickerSet();
                this.H.set.title = fi6.M0(2131746006, null);
                arrayList5.add(this.H);
            }
        }
        arrayList5.addAll(d0.t0(nz3Var3.a == 0 ? 5 : 0));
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
            a44 a44Var = new a44();
            a44Var.c = tL_messages_stickerSet4.documents;
            a44Var.b = tL_messages_stickerSet4.set;
            a44Var.f = true;
            a44Var.g = false;
            a44Var.h = true;
            a44Var.e = true;
            if (tL_messages_stickerSet4 == this.G) {
                a44Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.H) {
                a44Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(a44Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (nz3Var3.a == 0) {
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
                                yz3Var = yz3Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        kz3Var3 = kz3Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = oy3.j(xa7.V(document, null, null), null);
                                        kz3Var3 = kz3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((my3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            nz3 nz3Var4 = nz3Var3;
                                            i9 = s9f.c(i9, 1, document.id, arrayList3);
                                            nz3Var3 = nz3Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    kz3Var4 = kz3Var3;
                                    nz3Var3 = nz3Var3;
                                }
                                nz3Var2 = nz3Var3;
                                kz3Var2 = kz3Var4;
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
                                nz3Var2 = nz3Var3;
                                kz3Var2 = kz3Var4;
                                yz3Var = yz3Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        nz3Var2 = nz3Var3;
                        kz3Var2 = kz3Var4;
                        yz3Var = yz3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = my6.d0(yz3Var2.a).n0(my6.b0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        nz3Var2 = nz3Var3;
                        kz3Var2 = kz3Var4;
                        yz3Var = yz3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((a44) arrayList7.get(i10)).b;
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
                            a44 a44Var2 = new a44();
                            a44Var2.c = tL_messages_stickerSet.documents;
                            a44Var2.b = tL_messages_stickerSet.set;
                            a44Var2.f = false;
                            a44Var2.g = true;
                            a44Var2.h = true;
                            a44Var2.e = true;
                            arrayList7.add(a44Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    nz3Var2 = nz3Var3;
                    kz3Var2 = kz3Var4;
                    yz3Var = yz3Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    yz3Var2 = yz3Var;
                    arrayList8 = arrayList;
                    kz3Var4 = kz3Var2;
                    nz3Var3 = nz3Var2;
                }
            }
            nz3 nz3Var5 = nz3Var3;
            kz3Var = kz3Var4;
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
            nz3Var = nz3Var5;
        } else {
            kz3Var = kz3Var4;
            nz3Var = nz3Var3;
        }
        nz3Var.r = true;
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
        kz3Var.p(arrayList7);
        this.J = null;
        f();
    }

    @Override // fg9
    public final int b() {
        return this.y;
    }

    @Override // fg9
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

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        TLRPC.StickerSet stickerSet;
        nz3 nz3Var = this.O;
        yz3 yz3Var = nz3Var.s;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ng9(-1, (int) yz3Var.n1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.E.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    odb odbVar = (odb) view;
                    if (this.J == null) {
                        odbVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        odbVar.a(0, str);
                        return;
                    } else {
                        odbVar.b(str, 0, null, indexOf, this.J.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                jz3 jz3Var = (jz3) view;
                int i4 = this.L;
                if (jz3Var.b != i4) {
                    jz3Var.b = i4;
                    jaa.D(wkc.t0, jz3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        cz3 cz3Var = (cz3) view;
        if (document == yz3Var.k1) {
            cz3Var.setSticker(null);
            lp2 lp2Var = cz3Var.a;
            if (lp2Var == null) {
                ShapeDrawable Y = vxb.Y(bm.M(28.0f), -1);
                int i5 = vxb.yf;
                tyb K = xyb.K(0.12f, i5);
                xyb.k(cz3Var, Y, K.a, -1, 2, K.d, yz3Var.H0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = nz3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                xyb.x(cz3Var, mutate, i5, yz3Var.H0, PorterDuff.Mode.MULTIPLY);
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
                cz3Var.a = lp2Var;
            }
            cz3Var.setDrawable(lp2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = nz3Var.a;
        if (i6 != 0) {
            cz3Var.a(null, i6 == 1);
            cz3Var.setSticker(document);
            return;
        }
        if (document != null) {
            cz3Var.setSticker(null);
            cz3Var.a(document, nz3Var.a == 1);
            return;
        }
        cz3Var.setSticker(null);
        boolean z = nz3Var.a == 1;
        if (cz3Var.h != longValue) {
            qm qmVar = cz3Var.d;
            if (qmVar != null) {
                qmVar.o(cz3Var);
            }
            if (longValue == 0) {
                cz3Var.b = false;
                cz3Var.h = 0L;
                cz3Var.d = null;
                return;
            }
            cz3Var.b = true;
            cz3Var.h = longValue;
            qm m = qm.m(cz3Var.c, longValue, null, we6.e(z ? 1 : 16388) ? 3 : 13);
            cz3Var.d = m;
            if (cz3Var.w) {
                m.b(cz3Var);
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        nz3 nz3Var = this.O;
        yz3 yz3Var = nz3Var.s;
        if (i == 0) {
            view = new View(nz3Var.getContext());
        } else if (i == 1) {
            Context context = nz3Var.getContext();
            int i2 = yz3.y1;
            view = new odb(context, true, false, yz3Var.H0, false);
        } else if (i == 3) {
            Context context2 = nz3Var.getContext();
            boolean z = nz3Var.a == 0;
            jz3 jz3Var = new jz3(context2);
            jz3Var.b = -1;
            mf0 mf0Var = new mf0(context2);
            jz3Var.a = mf0Var;
            jz3Var.addView(mf0Var, x2f.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(fi6.M0(z ? 2131747859 : 2131747795, null));
            jz3Var.addView(textView, x2f.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = jz3Var;
        } else if (i == 4) {
            wz3 wz3Var = new wz3(yz3Var, nz3Var.getContext());
            yz3Var.x1.add(wz3Var);
            wz3Var.e = new uy3(yz3Var, (byte) 2);
            view = wz3Var;
        } else {
            view = new cz3(nz3Var.getContext(), nz3Var.b);
        }
        return new kf9(view);
    }
}
