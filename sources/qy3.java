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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qy3 extends rc9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final /* synthetic */ ry3 O;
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
    public final xx3 N = new xx3((Object) this, (byte) 2);

    public qy3(ry3 ry3Var) {
        this.O = ry3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        oy3 oy3Var;
        ry3 ry3Var;
        TLRPC.TL_messages_stickerSet n0;
        int i;
        ry3 ry3Var2;
        oy3 oy3Var2;
        cz3 cz3Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        oy3 oy3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.I = str;
        ry3 ry3Var3 = this.O;
        oy3 oy3Var4 = ry3Var3.e;
        cz3 cz3Var2 = ry3Var3.s;
        xx3 xx3Var = this.N;
        int i3 = 1;
        if (str != null) {
            ry3Var3.f.c(true);
            oy3Var4.n(false);
            ol.r(xx3Var);
            ol.e3(xx3Var, 100L);
            return;
        }
        oy3Var4.n(true);
        ol.r(xx3Var);
        int i4 = cz3.y1;
        gw6 d0 = gw6.d0(cz3Var2.a);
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
        if (ry3Var3.a == 1) {
            if (cz3Var2.w1 != null && (cz3Var2.z0(0) || cz3Var2.z0(1) || cz3Var2.z0(2) || cz3Var2.z0(3) || cz3Var2.z0(4))) {
                arrayList4.add(cz3Var2.j1);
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
                this.G.set.title = of6.M0(2131750798, null);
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
                if (cz3Var2.v1 != null) {
                    j02.add(0, cz3Var2.k1);
                }
                this.H.set = new TLRPC.TL_stickerSet();
                this.H.set.title = of6.M0(2131746078, null);
                arrayList5.add(this.H);
            }
        }
        arrayList5.addAll(d0.t0(ry3Var3.a == 0 ? 5 : 0));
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
            f34 f34Var = new f34();
            f34Var.c = tL_messages_stickerSet4.documents;
            f34Var.b = tL_messages_stickerSet4.set;
            f34Var.f = true;
            f34Var.g = false;
            f34Var.h = true;
            f34Var.e = true;
            if (tL_messages_stickerSet4 == this.G) {
                f34Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.H) {
                f34Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(f34Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (ry3Var3.a == 0) {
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
                                cz3Var = cz3Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        oy3Var3 = oy3Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = sx3.j(s87.V(document, null, null), null);
                                        oy3Var3 = oy3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((qx3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            ry3 ry3Var4 = ry3Var3;
                                            i9 = t5f.c(i9, 1, document.id, arrayList3);
                                            ry3Var3 = ry3Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    oy3Var4 = oy3Var3;
                                    ry3Var3 = ry3Var3;
                                }
                                ry3Var2 = ry3Var3;
                                oy3Var2 = oy3Var4;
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
                                ry3Var2 = ry3Var3;
                                oy3Var2 = oy3Var4;
                                cz3Var = cz3Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        ry3Var2 = ry3Var3;
                        oy3Var2 = oy3Var4;
                        cz3Var = cz3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = gw6.d0(cz3Var2.a).n0(gw6.b0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        ry3Var2 = ry3Var3;
                        oy3Var2 = oy3Var4;
                        cz3Var = cz3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((f34) arrayList7.get(i10)).b;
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
                            f34 f34Var2 = new f34();
                            f34Var2.c = tL_messages_stickerSet.documents;
                            f34Var2.b = tL_messages_stickerSet.set;
                            f34Var2.f = false;
                            f34Var2.g = true;
                            f34Var2.h = true;
                            f34Var2.e = true;
                            arrayList7.add(f34Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    ry3Var2 = ry3Var3;
                    oy3Var2 = oy3Var4;
                    cz3Var = cz3Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    cz3Var2 = cz3Var;
                    arrayList8 = arrayList;
                    oy3Var4 = oy3Var2;
                    ry3Var3 = ry3Var2;
                }
            }
            ry3 ry3Var5 = ry3Var3;
            oy3Var = oy3Var4;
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
            ry3Var = ry3Var5;
        } else {
            oy3Var = oy3Var4;
            ry3Var = ry3Var3;
        }
        ry3Var.r = true;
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
        oy3Var.p(arrayList7);
        this.J = null;
        f();
    }

    @Override // rc9
    public final int b() {
        return this.y;
    }

    @Override // rc9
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

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        TLRPC.StickerSet stickerSet;
        ry3 ry3Var = this.O;
        cz3 cz3Var = ry3Var.s;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ad9(-1, (int) cz3Var.n1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.E.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    n9b n9bVar = (n9b) view;
                    if (this.J == null) {
                        n9bVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        n9bVar.a(0, str);
                        return;
                    } else {
                        n9bVar.b(str, 0, null, indexOf, this.J.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                ny3 ny3Var = (ny3) view;
                int i4 = this.L;
                if (ny3Var.b != i4) {
                    ny3Var.b = i4;
                    x6a.D(xgc.t0, ny3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        gy3 gy3Var = (gy3) view;
        if (document == cz3Var.k1) {
            gy3Var.setSticker(null);
            po2 po2Var = gy3Var.a;
            if (po2Var == null) {
                ShapeDrawable b0 = wtb.b0(ol.M(28.0f), -1);
                int i5 = wtb.Ef;
                qub K = uub.K(0.12f, i5);
                uub.k(gy3Var, b0, K.a, -1, 2, K.d, cz3Var.H0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = ry3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                uub.x(gy3Var, mutate, i5, cz3Var.H0, PorterDuff.Mode.MULTIPLY);
                po2Var = new po2(b0, mutate);
                int M = ol.M(56.0f);
                int M2 = ol.M(56.0f);
                po2Var.h = M;
                po2Var.n = M2;
                int M3 = ol.M(24.0f);
                int M4 = ol.M(24.0f);
                po2Var.e = M3;
                po2Var.f = M4;
                po2Var.r = true;
                gy3Var.a = po2Var;
            }
            gy3Var.setDrawable(po2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = ry3Var.a;
        if (i6 != 0) {
            gy3Var.a(null, i6 == 1);
            gy3Var.setSticker(document);
            return;
        }
        if (document != null) {
            gy3Var.setSticker(null);
            gy3Var.a(document, ry3Var.a == 1);
            return;
        }
        gy3Var.setSticker(null);
        boolean z = ry3Var.a == 1;
        if (gy3Var.h != longValue) {
            dm dmVar = gy3Var.d;
            if (dmVar != null) {
                dmVar.o(gy3Var);
            }
            if (longValue == 0) {
                gy3Var.b = false;
                gy3Var.h = 0L;
                gy3Var.d = null;
                return;
            }
            gy3Var.b = true;
            gy3Var.h = longValue;
            dm m = dm.m(gy3Var.c, longValue, null, fc6.e(z ? 1 : 16388) ? 3 : 13);
            gy3Var.d = m;
            if (gy3Var.w) {
                m.b(gy3Var);
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        ry3 ry3Var = this.O;
        cz3 cz3Var = ry3Var.s;
        if (i == 0) {
            view = new View(ry3Var.getContext());
        } else if (i == 1) {
            Context context = ry3Var.getContext();
            int i2 = cz3.y1;
            view = new n9b(context, true, false, cz3Var.H0, false);
        } else if (i == 3) {
            Context context2 = ry3Var.getContext();
            boolean z = ry3Var.a == 0;
            ny3 ny3Var = new ny3(context2);
            ny3Var.b = -1;
            af0 af0Var = new af0(context2);
            ny3Var.a = af0Var;
            ny3Var.addView(af0Var, sye.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(of6.M0(z ? 2131747931 : 2131747867, null));
            ny3Var.addView(textView, sye.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = ny3Var;
        } else if (i == 4) {
            az3 az3Var = new az3(cz3Var, ry3Var.getContext());
            cz3Var.x1.add(az3Var);
            az3Var.e = new yx3(cz3Var, (byte) 2);
            view = az3Var;
        } else {
            view = new gy3(ry3Var.getContext(), ry3Var.b);
        }
        return new vb9(view);
    }
}
