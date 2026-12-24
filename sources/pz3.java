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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class pz3 extends gi9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final /* synthetic */ qz3 O;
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
    public final nz3 N = new nz3((Object) this, (byte) 0);

    public pz3(qz3 qz3Var) {
        this.O = qz3Var;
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
        qz3 qz3Var;
        TLRPC.TL_messages_stickerSet o0;
        int i;
        qz3 qz3Var2;
        mz3 mz3Var2;
        b04 b04Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        mz3 mz3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.I = str;
        qz3 qz3Var3 = this.O;
        mz3 mz3Var4 = qz3Var3.e;
        b04 b04Var2 = qz3Var3.s;
        nz3 nz3Var = this.N;
        int i3 = 1;
        if (str != null) {
            qz3Var3.f.c(true);
            mz3Var4.n(false);
            bm.r(nz3Var);
            bm.h3(nz3Var, 100L);
            return;
        }
        mz3Var4.n(true);
        bm.r(nz3Var);
        int i4 = b04.y1;
        uz6 e0 = uz6.e0(b04Var2.a);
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
        if (qz3Var3.a == 1) {
            if (b04Var2.w1 != null && (b04Var2.A0(0) || b04Var2.A0(1) || b04Var2.A0(2) || b04Var2.A0(3) || b04Var2.A0(4))) {
                arrayList4.add(b04Var2.j1);
                this.y++;
            }
            ArrayList<TLRPC.Document> k0 = e0.k0(2, false);
            if (!k0.isEmpty()) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.G;
                if (tL_messages_stickerSet2 == null) {
                    tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                    this.G = tL_messages_stickerSet2;
                }
                tL_messages_stickerSet2.documents = k0;
                tL_messages_stickerSet2.set = new TLRPC.TL_stickerSet();
                this.G.set.title = wi6.M0(2131750797, null);
                arrayList5.add(this.G);
            }
            ArrayList<TLRPC.Document> k02 = e0.k0(0, false);
            if (!k02.isEmpty()) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.H;
                if (tL_messages_stickerSet3 == null) {
                    tL_messages_stickerSet3 = new TLRPC.TL_messages_stickerSet();
                    this.H = tL_messages_stickerSet3;
                }
                tL_messages_stickerSet3.documents = k02;
                if (b04Var2.v1 != null) {
                    k02.add(0, b04Var2.k1);
                }
                this.H.set = new TLRPC.TL_stickerSet();
                this.H.set.title = wi6.M0(2131745956, null);
                arrayList5.add(this.H);
            }
        }
        arrayList5.addAll(e0.u0(qz3Var3.a == 0 ? 5 : 0));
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
            b44 b44Var = new b44();
            b44Var.c = tL_messages_stickerSet4.documents;
            b44Var.b = tL_messages_stickerSet4.set;
            b44Var.f = true;
            b44Var.g = false;
            b44Var.h = true;
            b44Var.e = true;
            if (tL_messages_stickerSet4 == this.G) {
                b44Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.H) {
                b44Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(b44Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (qz3Var3.a == 0) {
            ArrayList arrayList8 = e0.t0[1];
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
                                b04Var = b04Var2;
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
                                        ArrayList j = sy3.j(fc7.W(document, null, null), null);
                                        mz3Var3 = mz3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((qy3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            qz3 qz3Var4 = qz3Var3;
                                            i9 = pdf.c(i9, 1, document.id, arrayList3);
                                            qz3Var3 = qz3Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    mz3Var4 = mz3Var3;
                                    qz3Var3 = qz3Var3;
                                }
                                qz3Var2 = qz3Var3;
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
                                qz3Var2 = qz3Var3;
                                mz3Var2 = mz3Var4;
                                b04Var = b04Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        qz3Var2 = qz3Var3;
                        mz3Var2 = mz3Var4;
                        b04Var = b04Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = uz6.e0(b04Var2.a).o0(uz6.c0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        qz3Var2 = qz3Var3;
                        mz3Var2 = mz3Var4;
                        b04Var = b04Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((b44) arrayList7.get(i10)).b;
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
                            b44 b44Var2 = new b44();
                            b44Var2.c = tL_messages_stickerSet.documents;
                            b44Var2.b = tL_messages_stickerSet.set;
                            b44Var2.f = false;
                            b44Var2.g = true;
                            b44Var2.h = true;
                            b44Var2.e = true;
                            arrayList7.add(b44Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    qz3Var2 = qz3Var3;
                    mz3Var2 = mz3Var4;
                    b04Var = b04Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    b04Var2 = b04Var;
                    arrayList8 = arrayList;
                    mz3Var4 = mz3Var2;
                    qz3Var3 = qz3Var2;
                }
            }
            qz3 qz3Var5 = qz3Var3;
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
            if (!z2 && (o0 = e0.o0(this.F, false)) != null) {
                arrayList6.add(o0);
            }
            qz3Var = qz3Var5;
        } else {
            mz3Var = mz3Var4;
            qz3Var = qz3Var3;
        }
        qz3Var.r = true;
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

    @Override // gi9
    public final int b() {
        return this.y;
    }

    @Override // gi9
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

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        TLRPC.StickerSet stickerSet;
        qz3 qz3Var = this.O;
        b04 b04Var = qz3Var.s;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new oi9(-1, (int) b04Var.n1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.E.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    pfb pfbVar = (pfb) view;
                    if (this.J == null) {
                        pfbVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        pfbVar.a(0, str);
                        return;
                    } else {
                        pfbVar.b(str, 0, null, indexOf, this.J.length());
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
                    jca.C(znc.t0, lz3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        ez3 ez3Var = (ez3) view;
        if (document == b04Var.k1) {
            ez3Var.setSticker(null);
            jp2 jp2Var = ez3Var.a;
            if (jp2Var == null) {
                ShapeDrawable Z = p0c.Z(bm.M(28.0f), -1);
                int i5 = p0c.yf;
                n1c K = r1c.K(0.12f, i5);
                r1c.k(ez3Var, Z, K.a, -1, 2, K.d, b04Var.H0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = qz3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                r1c.x(ez3Var, mutate, i5, b04Var.H0, PorterDuff.Mode.MULTIPLY);
                jp2Var = new jp2(Z, mutate);
                int M = bm.M(56.0f);
                int M2 = bm.M(56.0f);
                jp2Var.h = M;
                jp2Var.n = M2;
                int M3 = bm.M(24.0f);
                int M4 = bm.M(24.0f);
                jp2Var.e = M3;
                jp2Var.f = M4;
                jp2Var.r = true;
                ez3Var.a = jp2Var;
            }
            ez3Var.setDrawable(jp2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = qz3Var.a;
        if (i6 != 0) {
            ez3Var.a(null, i6 == 1);
            ez3Var.setSticker(document);
            return;
        }
        if (document != null) {
            ez3Var.setSticker(null);
            ez3Var.a(document, qz3Var.a == 1);
            return;
        }
        ez3Var.setSticker(null);
        boolean z = qz3Var.a == 1;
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
            qm m = qm.m(ez3Var.c, longValue, null, nf6.e(z ? 1 : 16388) ? 3 : 13);
            ez3Var.d = m;
            if (ez3Var.s) {
                m.b(ez3Var);
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        qz3 qz3Var = this.O;
        b04 b04Var = qz3Var.s;
        if (i == 0) {
            view = new View(qz3Var.getContext());
        } else if (i == 1) {
            Context context = qz3Var.getContext();
            int i2 = b04.y1;
            view = new pfb(context, true, false, b04Var.H0, false);
        } else if (i == 3) {
            Context context2 = qz3Var.getContext();
            boolean z = qz3Var.a == 0;
            lz3 lz3Var = new lz3(context2);
            lz3Var.b = -1;
            mf0 mf0Var = new mf0(context2);
            lz3Var.a = mf0Var;
            lz3Var.addView(mf0Var, o6f.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(wi6.M0(z ? 2131747810 : 2131747746, null));
            lz3Var.addView(textView, o6f.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = lz3Var;
        } else if (i == 4) {
            zz3 zz3Var = new zz3(b04Var, qz3Var.getContext());
            b04Var.x1.add(zz3Var);
            zz3Var.e = new xy3(b04Var, (byte) 2);
            view = zz3Var;
        } else {
            view = new ez3(qz3Var.getContext(), qz3Var.b);
        }
        return new lh9(view);
    }
}
