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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j24 extends gn9 {
    public final TLRPC.TL_inputStickerSetShortName I;
    public TLRPC.TL_messages_stickerSet J;
    public TLRPC.TL_messages_stickerSet K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final /* synthetic */ k24 R;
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
    public final b24 Q = new b24((Object) this, (byte) 1);

    public j24(k24 k24Var) {
        this.R = k24Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.I = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        h24 h24Var;
        k24 k24Var;
        TLRPC.TL_messages_stickerSet n0;
        int i;
        k24 k24Var2;
        h24 h24Var2;
        v24 v24Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        h24 h24Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.L = str;
        k24 k24Var3 = this.R;
        h24 h24Var4 = k24Var3.e;
        v24 v24Var2 = k24Var3.s;
        b24 b24Var = this.Q;
        int i3 = 1;
        if (str != null) {
            k24Var3.f.c(true);
            h24Var4.n(false);
            cm.r(b24Var);
            cm.g3(b24Var, 100L);
            return;
        }
        h24Var4.n(true);
        cm.r(b24Var);
        int i4 = v24.B1;
        l47 d0 = l47.d0(v24Var2.a);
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
        if (k24Var3.a == 1) {
            if (v24Var2.z1 != null && (v24Var2.y0(0) || v24Var2.y0(1) || v24Var2.y0(2) || v24Var2.y0(3) || v24Var2.y0(4))) {
                arrayList4.add(v24Var2.m1);
                this.y++;
            }
            ArrayList<TLRPC.Document> j0 = d0.j0(2, false);
            if (!j0.isEmpty()) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.J;
                if (tL_messages_stickerSet2 == null) {
                    tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                    this.J = tL_messages_stickerSet2;
                }
                tL_messages_stickerSet2.documents = j0;
                tL_messages_stickerSet2.set = new TLRPC.TL_stickerSet();
                this.J.set.title = on6.M0(2131750800, null);
                arrayList5.add(this.J);
            }
            ArrayList<TLRPC.Document> j02 = d0.j0(0, false);
            if (!j02.isEmpty()) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.K;
                if (tL_messages_stickerSet3 == null) {
                    tL_messages_stickerSet3 = new TLRPC.TL_messages_stickerSet();
                    this.K = tL_messages_stickerSet3;
                }
                tL_messages_stickerSet3.documents = j02;
                if (v24Var2.y1 != null) {
                    j02.add(0, v24Var2.n1);
                }
                this.K.set = new TLRPC.TL_stickerSet();
                this.K.set.title = on6.M0(2131745970, null);
                arrayList5.add(this.K);
            }
        }
        arrayList5.addAll(d0.t0(k24Var3.a == 0 ? 5 : 0));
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
            w64 w64Var = new w64();
            w64Var.c = tL_messages_stickerSet4.documents;
            w64Var.b = tL_messages_stickerSet4.set;
            w64Var.f = true;
            w64Var.g = false;
            w64Var.h = true;
            w64Var.e = true;
            if (tL_messages_stickerSet4 == this.J) {
                w64Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.K) {
                w64Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(w64Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (k24Var3.a == 0) {
            ArrayList arrayList8 = d0.w0[1];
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
                                v24Var = v24Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        h24Var3 = h24Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = m14.j(ug7.V(document, null, null), null);
                                        h24Var3 = h24Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((k14) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            k24 k24Var4 = k24Var3;
                                            i9 = mke.f(i9, 1, document.id, arrayList3);
                                            k24Var3 = k24Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    h24Var4 = h24Var3;
                                    k24Var3 = k24Var3;
                                }
                                k24Var2 = k24Var3;
                                h24Var2 = h24Var4;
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
                                k24Var2 = k24Var3;
                                h24Var2 = h24Var4;
                                v24Var = v24Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        k24Var2 = k24Var3;
                        h24Var2 = h24Var4;
                        v24Var = v24Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = l47.d0(v24Var2.a).n0(l47.b0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        k24Var2 = k24Var3;
                        h24Var2 = h24Var4;
                        v24Var = v24Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((w64) arrayList7.get(i10)).b;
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
                            w64 w64Var2 = new w64();
                            w64Var2.c = tL_messages_stickerSet.documents;
                            w64Var2.b = tL_messages_stickerSet.set;
                            w64Var2.f = false;
                            w64Var2.g = true;
                            w64Var2.h = true;
                            w64Var2.e = true;
                            arrayList7.add(w64Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    k24Var2 = k24Var3;
                    h24Var2 = h24Var4;
                    v24Var = v24Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    v24Var2 = v24Var;
                    arrayList8 = arrayList;
                    h24Var4 = h24Var2;
                    k24Var3 = k24Var2;
                }
            }
            k24 k24Var5 = k24Var3;
            h24Var = h24Var4;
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
            if (!z2 && (n0 = d0.n0(this.I, false)) != null) {
                arrayList6.add(n0);
            }
            k24Var = k24Var5;
        } else {
            h24Var = h24Var4;
            k24Var = k24Var3;
        }
        k24Var.r = true;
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
        h24Var.p(arrayList7);
        this.M = null;
        f();
    }

    @Override // gn9
    public final int b() {
        return this.y;
    }

    @Override // gn9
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

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        TLRPC.StickerSet stickerSet;
        k24 k24Var = this.R;
        v24 v24Var = k24Var.s;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new on9(-1, (int) v24Var.q1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.H.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    mlb mlbVar = (mlb) view;
                    if (this.M == null) {
                        mlbVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        mlbVar.a(0, str);
                        return;
                    } else {
                        mlbVar.b(str, 0, null, indexOf, this.M.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                g24 g24Var = (g24) view;
                int i4 = this.O;
                if (g24Var.b != i4) {
                    g24Var.b = i4;
                    iia.C(ztc.w0, g24Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        y14 y14Var = (y14) view;
        if (document == v24Var.n1) {
            y14Var.setSticker(null);
            pq2 pq2Var = y14Var.a;
            if (pq2Var == null) {
                ShapeDrawable Y = j6c.Y(cm.M(28.0f), -1);
                int i5 = j6c.yf;
                i7c K = m7c.K(0.12f, i5);
                m7c.k(y14Var, Y, K.a, -1, 2, K.d, v24Var.K0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = k24Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                m7c.x(y14Var, mutate, i5, v24Var.K0, PorterDuff.Mode.MULTIPLY);
                pq2Var = new pq2(Y, mutate);
                int M = cm.M(56.0f);
                int M2 = cm.M(56.0f);
                pq2Var.h = M;
                pq2Var.n = M2;
                int M3 = cm.M(24.0f);
                int M4 = cm.M(24.0f);
                pq2Var.e = M3;
                pq2Var.f = M4;
                pq2Var.r = true;
                y14Var.a = pq2Var;
            }
            y14Var.setDrawable(pq2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = k24Var.a;
        if (i6 != 0) {
            y14Var.a(null, i6 == 1);
            y14Var.setSticker(document);
            return;
        }
        if (document != null) {
            y14Var.setSticker(null);
            y14Var.a(document, k24Var.a == 1);
            return;
        }
        y14Var.setSticker(null);
        boolean z = k24Var.a == 1;
        if (y14Var.h != longValue) {
            rm rmVar = y14Var.d;
            if (rmVar != null) {
                rmVar.o(y14Var);
            }
            if (longValue == 0) {
                y14Var.b = false;
                y14Var.h = 0L;
                y14Var.d = null;
                return;
            }
            y14Var.b = true;
            y14Var.h = longValue;
            rm m = rm.m(y14Var.c, longValue, null, fk6.e(z ? 1 : 16388) ? 3 : 13);
            y14Var.d = m;
            if (y14Var.s) {
                m.b(y14Var);
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        k24 k24Var = this.R;
        v24 v24Var = k24Var.s;
        if (i == 0) {
            view = new View(k24Var.getContext());
        } else if (i == 1) {
            Context context = k24Var.getContext();
            int i2 = v24.B1;
            view = new mlb(context, true, false, v24Var.K0, false);
        } else if (i == 3) {
            Context context2 = k24Var.getContext();
            boolean z = k24Var.a == 0;
            g24 g24Var = new g24(context2);
            g24Var.b = -1;
            xf0 xf0Var = new xf0(context2);
            g24Var.a = xf0Var;
            g24Var.addView(xf0Var, zdf.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(on6.M0(z ? 2131747823 : 2131747759, null));
            g24Var.addView(textView, zdf.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = g24Var;
        } else if (i == 4) {
            t24 t24Var = new t24(v24Var, k24Var.getContext());
            v24Var.A1.add(t24Var);
            t24Var.e = new r14(v24Var, (byte) 2);
            view = t24Var;
        } else {
            view = new y14(k24Var.getContext(), k24Var.b);
        }
        return new lm9(view);
    }
}
