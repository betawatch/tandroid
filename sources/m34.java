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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m34 extends to9 {
    public final TLRPC.TL_inputStickerSetShortName I;
    public TLRPC.TL_messages_stickerSet J;
    public TLRPC.TL_messages_stickerSet K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final /* synthetic */ n34 R;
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
    public final g24 Q = new g24((Object) this, (byte) 4);

    public m34(n34 n34Var) {
        this.R = n34Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.I = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        k34 k34Var;
        n34 n34Var;
        TLRPC.TL_messages_stickerSet o0;
        int i;
        n34 n34Var2;
        k34 k34Var2;
        y34 y34Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        k34 k34Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.L = str;
        n34 n34Var3 = this.R;
        k34 k34Var4 = n34Var3.e;
        y34 y34Var2 = n34Var3.s;
        g24 g24Var = this.Q;
        int i3 = 1;
        if (str != null) {
            n34Var3.f.c(true);
            k34Var4.n(false);
            an.r(g24Var);
            an.i3(g24Var, 100L);
            return;
        }
        k34Var4.n(true);
        an.r(g24Var);
        int i4 = y34.B1;
        q57 e0 = q57.e0(y34Var2.a);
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
        if (n34Var3.a == 1) {
            if (y34Var2.z1 != null && (y34Var2.A0(0) || y34Var2.A0(1) || y34Var2.A0(2) || y34Var2.A0(3) || y34Var2.A0(4))) {
                arrayList4.add(y34Var2.m1);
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
                this.J.set.title = qo6.M0(2131750764, null);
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
                if (y34Var2.y1 != null) {
                    k02.add(0, y34Var2.n1);
                }
                this.K.set = new TLRPC.TL_stickerSet();
                this.K.set.title = qo6.M0(2131745928, null);
                arrayList5.add(this.K);
            }
        }
        arrayList5.addAll(e0.u0(n34Var3.a == 0 ? 5 : 0));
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
            x74 x74Var = new x74();
            x74Var.c = tL_messages_stickerSet4.documents;
            x74Var.b = tL_messages_stickerSet4.set;
            x74Var.f = true;
            x74Var.g = false;
            x74Var.h = true;
            x74Var.e = true;
            if (tL_messages_stickerSet4 == this.J) {
                x74Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.K) {
                x74Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(x74Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (n34Var3.a == 0) {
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
                            ArrayList<o9c> arrayList10 = (ArrayList) hashMap2.get(valueOf);
                            tL_messages_stickerSet5.packs = arrayList10;
                            if (arrayList10 == null) {
                                HashMap hashMap3 = new HashMap();
                                y34Var = y34Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        k34Var3 = k34Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = p24.j(vh7.W(document, null, null), null);
                                        k34Var3 = k34Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((n24) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            n34 n34Var4 = n34Var3;
                                            i9 = kuf.f(i9, 1, document.id, arrayList3);
                                            n34Var3 = n34Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    k34Var4 = k34Var3;
                                    n34Var3 = n34Var3;
                                }
                                n34Var2 = n34Var3;
                                k34Var2 = k34Var4;
                                arrayList = arrayList9;
                                tL_messages_stickerSet5.packs = new ArrayList<>();
                                for (Map.Entry entry : hashMap3.entrySet()) {
                                    o9c o9cVar = new o9c();
                                    o9cVar.emoticon = (String) entry.getKey();
                                    o9cVar.documents = (ArrayList) entry.getValue();
                                    tL_messages_stickerSet5.packs.add(o9cVar);
                                }
                                hashMap2.put(Long.valueOf(tL_messages_stickerSet5.set.id), tL_messages_stickerSet5.packs);
                            } else {
                                n34Var2 = n34Var3;
                                k34Var2 = k34Var4;
                                y34Var = y34Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        n34Var2 = n34Var3;
                        k34Var2 = k34Var4;
                        y34Var = y34Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = q57.e0(y34Var2.a).o0(q57.c0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        n34Var2 = n34Var3;
                        k34Var2 = k34Var4;
                        y34Var = y34Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((x74) arrayList7.get(i10)).b;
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
                            x74 x74Var2 = new x74();
                            x74Var2.c = tL_messages_stickerSet.documents;
                            x74Var2.b = tL_messages_stickerSet.set;
                            x74Var2.f = false;
                            x74Var2.g = true;
                            x74Var2.h = true;
                            x74Var2.e = true;
                            arrayList7.add(x74Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    n34Var2 = n34Var3;
                    k34Var2 = k34Var4;
                    y34Var = y34Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    y34Var2 = y34Var;
                    arrayList8 = arrayList;
                    k34Var4 = k34Var2;
                    n34Var3 = n34Var2;
                }
            }
            n34 n34Var5 = n34Var3;
            k34Var = k34Var4;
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
            n34Var = n34Var5;
        } else {
            k34Var = k34Var4;
            n34Var = n34Var3;
        }
        n34Var.r = true;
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
        k34Var.p(arrayList7);
        this.M = null;
        f();
    }

    @Override // to9
    public final int b() {
        return this.y;
    }

    @Override // to9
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

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        TLRPC.StickerSet stickerSet;
        n34 n34Var = this.R;
        y34 y34Var = n34Var.s;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new bp9(-1, (int) y34Var.q1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.H.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    dnb dnbVar = (dnb) view;
                    if (this.M == null) {
                        dnbVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        dnbVar.a(0, str);
                        return;
                    } else {
                        dnbVar.b(str, 0, null, indexOf, this.M.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                j34 j34Var = (j34) view;
                int i4 = this.O;
                if (j34Var.b != i4) {
                    j34Var.b = i4;
                    pja.C(mfe.w0, j34Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        b34 b34Var = (b34) view;
        if (document == y34Var.n1) {
            b34Var.setSticker(null);
            kr2 kr2Var = b34Var.a;
            if (kr2Var == null) {
                ShapeDrawable Z = ord.Z(an.M(28.0f), -1);
                int i5 = ord.yf;
                msd K = qsd.K(0.12f, i5);
                qsd.k(b34Var, Z, K.a, -1, 2, K.d, y34Var.K0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = n34Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                qsd.x(b34Var, mutate, i5, y34Var.K0, PorterDuff.Mode.MULTIPLY);
                kr2Var = new kr2(Z, mutate);
                int M = an.M(56.0f);
                int M2 = an.M(56.0f);
                kr2Var.h = M;
                kr2Var.n = M2;
                int M3 = an.M(24.0f);
                int M4 = an.M(24.0f);
                kr2Var.e = M3;
                kr2Var.f = M4;
                kr2Var.r = true;
                b34Var.a = kr2Var;
            }
            b34Var.setDrawable(kr2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = n34Var.a;
        if (i6 != 0) {
            b34Var.a(null, i6 == 1);
            b34Var.setSticker(document);
            return;
        }
        if (document != null) {
            b34Var.setSticker(null);
            b34Var.a(document, n34Var.a == 1);
            return;
        }
        b34Var.setSticker(null);
        boolean z = n34Var.a == 1;
        if (b34Var.h != longValue) {
            pn pnVar = b34Var.d;
            if (pnVar != null) {
                pnVar.o(b34Var);
            }
            if (longValue == 0) {
                b34Var.b = false;
                b34Var.h = 0L;
                b34Var.d = null;
                return;
            }
            b34Var.b = true;
            b34Var.h = longValue;
            pn m = pn.m(b34Var.c, longValue, null, il6.e(z ? 1 : 16388) ? 3 : 13);
            b34Var.d = m;
            if (b34Var.s) {
                m.b(b34Var);
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        n34 n34Var = this.R;
        y34 y34Var = n34Var.s;
        if (i == 0) {
            view = new View(n34Var.getContext());
        } else if (i == 1) {
            Context context = n34Var.getContext();
            int i2 = y34.B1;
            view = new dnb(context, true, false, y34Var.K0, false);
        } else if (i == 3) {
            Context context2 = n34Var.getContext();
            boolean z = n34Var.a == 0;
            j34 j34Var = new j34(context2);
            j34Var.b = -1;
            vg0 vg0Var = new vg0(context2);
            j34Var.a = vg0Var;
            j34Var.addView(vg0Var, tzg.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(qo6.M0(z ? 2131747782 : 2131747718, null));
            j34Var.addView(textView, tzg.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = j34Var;
        } else if (i == 4) {
            w34 w34Var = new w34(y34Var, n34Var.getContext());
            y34Var.A1.add(w34Var);
            w34Var.e = new u24(y34Var, (byte) 2);
            view = w34Var;
        } else {
            view = new b34(n34Var.getContext(), n34Var.b);
        }
        return new yn9(view);
    }
}
