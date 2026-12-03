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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ry3 extends sc9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final /* synthetic */ sy3 O;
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
    public final yx3 N = new yx3((Object) this, (byte) 2);

    public ry3(sy3 sy3Var) {
        this.O = sy3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        py3 py3Var;
        sy3 sy3Var;
        TLRPC.TL_messages_stickerSet n0;
        int i;
        sy3 sy3Var2;
        py3 py3Var2;
        dz3 dz3Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        py3 py3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.I = str;
        sy3 sy3Var3 = this.O;
        py3 py3Var4 = sy3Var3.e;
        dz3 dz3Var2 = sy3Var3.s;
        yx3 yx3Var = this.N;
        int i3 = 1;
        if (str != null) {
            sy3Var3.f.c(true);
            py3Var4.n(false);
            pl.r(yx3Var);
            pl.f3(yx3Var, 100L);
            return;
        }
        py3Var4.n(true);
        pl.r(yx3Var);
        int i4 = dz3.y1;
        iw6 d0 = iw6.d0(dz3Var2.a);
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
        if (sy3Var3.a == 1) {
            if (dz3Var2.w1 != null && (dz3Var2.z0(0) || dz3Var2.z0(1) || dz3Var2.z0(2) || dz3Var2.z0(3) || dz3Var2.z0(4))) {
                arrayList4.add(dz3Var2.j1);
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
                this.G.set.title = qf6.M0(2131750798, null);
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
                if (dz3Var2.v1 != null) {
                    j02.add(0, dz3Var2.k1);
                }
                this.H.set = new TLRPC.TL_stickerSet();
                this.H.set.title = qf6.M0(2131746078, null);
                arrayList5.add(this.H);
            }
        }
        arrayList5.addAll(d0.t0(sy3Var3.a == 0 ? 5 : 0));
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
            g34 g34Var = new g34();
            g34Var.c = tL_messages_stickerSet4.documents;
            g34Var.b = tL_messages_stickerSet4.set;
            g34Var.f = true;
            g34Var.g = false;
            g34Var.h = true;
            g34Var.e = true;
            if (tL_messages_stickerSet4 == this.G) {
                g34Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.H) {
                g34Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(g34Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (sy3Var3.a == 0) {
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
                                dz3Var = dz3Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        py3Var3 = py3Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = tx3.j(u87.V(document, null, null), null);
                                        py3Var3 = py3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((rx3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            sy3 sy3Var4 = sy3Var3;
                                            i9 = t5f.c(i9, 1, document.id, arrayList3);
                                            sy3Var3 = sy3Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    py3Var4 = py3Var3;
                                    sy3Var3 = sy3Var3;
                                }
                                sy3Var2 = sy3Var3;
                                py3Var2 = py3Var4;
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
                                sy3Var2 = sy3Var3;
                                py3Var2 = py3Var4;
                                dz3Var = dz3Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        sy3Var2 = sy3Var3;
                        py3Var2 = py3Var4;
                        dz3Var = dz3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = iw6.d0(dz3Var2.a).n0(iw6.b0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        sy3Var2 = sy3Var3;
                        py3Var2 = py3Var4;
                        dz3Var = dz3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((g34) arrayList7.get(i10)).b;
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
                            g34 g34Var2 = new g34();
                            g34Var2.c = tL_messages_stickerSet.documents;
                            g34Var2.b = tL_messages_stickerSet.set;
                            g34Var2.f = false;
                            g34Var2.g = true;
                            g34Var2.h = true;
                            g34Var2.e = true;
                            arrayList7.add(g34Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    sy3Var2 = sy3Var3;
                    py3Var2 = py3Var4;
                    dz3Var = dz3Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    dz3Var2 = dz3Var;
                    arrayList8 = arrayList;
                    py3Var4 = py3Var2;
                    sy3Var3 = sy3Var2;
                }
            }
            sy3 sy3Var5 = sy3Var3;
            py3Var = py3Var4;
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
            sy3Var = sy3Var5;
        } else {
            py3Var = py3Var4;
            sy3Var = sy3Var3;
        }
        sy3Var.r = true;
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
        py3Var.p(arrayList7);
        this.J = null;
        f();
    }

    @Override // sc9
    public final int b() {
        return this.y;
    }

    @Override // sc9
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

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        TLRPC.StickerSet stickerSet;
        sy3 sy3Var = this.O;
        dz3 dz3Var = sy3Var.s;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new bd9(-1, (int) dz3Var.n1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.E.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    o9b o9bVar = (o9b) view;
                    if (this.J == null) {
                        o9bVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        o9bVar.a(0, str);
                        return;
                    } else {
                        o9bVar.b(str, 0, null, indexOf, this.J.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                oy3 oy3Var = (oy3) view;
                int i4 = this.L;
                if (oy3Var.b != i4) {
                    oy3Var.b = i4;
                    y6a.D(ygc.t0, oy3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        hy3 hy3Var = (hy3) view;
        if (document == dz3Var.k1) {
            hy3Var.setSticker(null);
            qo2 qo2Var = hy3Var.a;
            if (qo2Var == null) {
                ShapeDrawable b0 = wtb.b0(pl.M(28.0f), -1);
                int i5 = wtb.Ef;
                qub K = uub.K(0.12f, i5);
                uub.k(hy3Var, b0, K.a, -1, 2, K.d, dz3Var.H0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = sy3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                uub.x(hy3Var, mutate, i5, dz3Var.H0, PorterDuff.Mode.MULTIPLY);
                qo2Var = new qo2(b0, mutate);
                int M = pl.M(56.0f);
                int M2 = pl.M(56.0f);
                qo2Var.h = M;
                qo2Var.n = M2;
                int M3 = pl.M(24.0f);
                int M4 = pl.M(24.0f);
                qo2Var.e = M3;
                qo2Var.f = M4;
                qo2Var.r = true;
                hy3Var.a = qo2Var;
            }
            hy3Var.setDrawable(qo2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = sy3Var.a;
        if (i6 != 0) {
            hy3Var.a(null, i6 == 1);
            hy3Var.setSticker(document);
            return;
        }
        if (document != null) {
            hy3Var.setSticker(null);
            hy3Var.a(document, sy3Var.a == 1);
            return;
        }
        hy3Var.setSticker(null);
        boolean z = sy3Var.a == 1;
        if (hy3Var.h != longValue) {
            em emVar = hy3Var.d;
            if (emVar != null) {
                emVar.o(hy3Var);
            }
            if (longValue == 0) {
                hy3Var.b = false;
                hy3Var.h = 0L;
                hy3Var.d = null;
                return;
            }
            hy3Var.b = true;
            hy3Var.h = longValue;
            em m = em.m(hy3Var.c, longValue, null, hc6.e(z ? 1 : 16388) ? 3 : 13);
            hy3Var.d = m;
            if (hy3Var.w) {
                m.b(hy3Var);
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        sy3 sy3Var = this.O;
        dz3 dz3Var = sy3Var.s;
        if (i == 0) {
            view = new View(sy3Var.getContext());
        } else if (i == 1) {
            Context context = sy3Var.getContext();
            int i2 = dz3.y1;
            view = new o9b(context, true, false, dz3Var.H0, false);
        } else if (i == 3) {
            Context context2 = sy3Var.getContext();
            boolean z = sy3Var.a == 0;
            oy3 oy3Var = new oy3(context2);
            oy3Var.b = -1;
            bf0 bf0Var = new bf0(context2);
            oy3Var.a = bf0Var;
            oy3Var.addView(bf0Var, sye.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(qf6.M0(z ? 2131747931 : 2131747867, null));
            oy3Var.addView(textView, sye.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = oy3Var;
        } else if (i == 4) {
            bz3 bz3Var = new bz3(dz3Var, sy3Var.getContext());
            dz3Var.x1.add(bz3Var);
            bz3Var.e = new zx3(dz3Var, (byte) 2);
            view = bz3Var;
        } else {
            view = new hy3(sy3Var.getContext(), sy3Var.b);
        }
        return new wb9(view);
    }
}
