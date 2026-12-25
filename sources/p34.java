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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p34 extends zn9 {
    public final TLRPC.TL_inputStickerSetShortName I;
    public TLRPC.TL_messages_stickerSet J;
    public TLRPC.TL_messages_stickerSet K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final /* synthetic */ q34 R;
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
    public final b24 Q = new b24((Object) this, (byte) 6);

    public p34(q34 q34Var) {
        this.R = q34Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.I = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        n34 n34Var;
        q34 q34Var;
        TLRPC.TL_messages_stickerSet o0;
        int i;
        q34 q34Var2;
        n34 n34Var2;
        b44 b44Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        n34 n34Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.L = str;
        q34 q34Var3 = this.R;
        n34 n34Var4 = q34Var3.e;
        b44 b44Var2 = q34Var3.s;
        b24 b24Var = this.Q;
        int i3 = 1;
        if (str != null) {
            q34Var3.f.c(true);
            n34Var4.n(false);
            cn.r(b24Var);
            cn.h3(b24Var, 100L);
            return;
        }
        n34Var4.n(true);
        cn.r(b24Var);
        int i4 = b44.B1;
        i57 e0 = i57.e0(b44Var2.a);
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
        if (q34Var3.a == 1) {
            if (b44Var2.z1 != null && (b44Var2.A0(0) || b44Var2.A0(1) || b44Var2.A0(2) || b44Var2.A0(3) || b44Var2.A0(4))) {
                arrayList4.add(b44Var2.m1);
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
                this.J.set.title = uo6.M0(2131750764, null);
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
                if (b44Var2.y1 != null) {
                    k02.add(0, b44Var2.n1);
                }
                this.K.set = new TLRPC.TL_stickerSet();
                this.K.set.title = uo6.M0(2131745928, null);
                arrayList5.add(this.K);
            }
        }
        arrayList5.addAll(e0.u0(q34Var3.a == 0 ? 5 : 0));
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
            b84 b84Var = new b84();
            b84Var.c = tL_messages_stickerSet4.documents;
            b84Var.b = tL_messages_stickerSet4.set;
            b84Var.f = true;
            b84Var.g = false;
            b84Var.h = true;
            b84Var.e = true;
            if (tL_messages_stickerSet4 == this.J) {
                b84Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.K) {
                b84Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(b84Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (q34Var3.a == 0) {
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
                                b44Var = b44Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        n34Var3 = n34Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = s24.j(qh7.W(document, null, null), null);
                                        n34Var3 = n34Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((q24) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            q34 q34Var4 = q34Var3;
                                            i9 = u9e.f(i9, 1, document.id, arrayList3);
                                            q34Var3 = q34Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    n34Var4 = n34Var3;
                                    q34Var3 = q34Var3;
                                }
                                q34Var2 = q34Var3;
                                n34Var2 = n34Var4;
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
                                q34Var2 = q34Var3;
                                n34Var2 = n34Var4;
                                b44Var = b44Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        q34Var2 = q34Var3;
                        n34Var2 = n34Var4;
                        b44Var = b44Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = i57.e0(b44Var2.a).o0(i57.c0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        q34Var2 = q34Var3;
                        n34Var2 = n34Var4;
                        b44Var = b44Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((b84) arrayList7.get(i10)).b;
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
                            b84 b84Var2 = new b84();
                            b84Var2.c = tL_messages_stickerSet.documents;
                            b84Var2.b = tL_messages_stickerSet.set;
                            b84Var2.f = false;
                            b84Var2.g = true;
                            b84Var2.h = true;
                            b84Var2.e = true;
                            arrayList7.add(b84Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    q34Var2 = q34Var3;
                    n34Var2 = n34Var4;
                    b44Var = b44Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    b44Var2 = b44Var;
                    arrayList8 = arrayList;
                    n34Var4 = n34Var2;
                    q34Var3 = q34Var2;
                }
            }
            q34 q34Var5 = q34Var3;
            n34Var = n34Var4;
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
            q34Var = q34Var5;
        } else {
            n34Var = n34Var4;
            q34Var = q34Var3;
        }
        q34Var.r = true;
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
        n34Var.p(arrayList7);
        this.M = null;
        f();
    }

    @Override // zn9
    public final int b() {
        return this.y;
    }

    @Override // zn9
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

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        TLRPC.StickerSet stickerSet;
        q34 q34Var = this.R;
        b44 b44Var = q34Var.s;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ho9(-1, (int) b44Var.q1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.H.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    lmb lmbVar = (lmb) view;
                    if (this.M == null) {
                        lmbVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        lmbVar.a(0, str);
                        return;
                    } else {
                        lmbVar.b(str, 0, null, indexOf, this.M.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                m34 m34Var = (m34) view;
                int i4 = this.O;
                if (m34Var.b != i4) {
                    m34Var.b = i4;
                    xia.C(yuc.w0, m34Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        e34 e34Var = (e34) view;
        if (document == b44Var.n1) {
            e34Var.setSticker(null);
            qr2 qr2Var = e34Var.a;
            if (qr2Var == null) {
                ShapeDrawable Z = d7c.Z(cn.M(28.0f), -1);
                int i5 = d7c.yf;
                b8c K = f8c.K(0.12f, i5);
                f8c.k(e34Var, Z, K.a, -1, 2, K.d, b44Var.K0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = q34Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                f8c.x(e34Var, mutate, i5, b44Var.K0, PorterDuff.Mode.MULTIPLY);
                qr2Var = new qr2(Z, mutate);
                int M = cn.M(56.0f);
                int M2 = cn.M(56.0f);
                qr2Var.h = M;
                qr2Var.n = M2;
                int M3 = cn.M(24.0f);
                int M4 = cn.M(24.0f);
                qr2Var.e = M3;
                qr2Var.f = M4;
                qr2Var.r = true;
                e34Var.a = qr2Var;
            }
            e34Var.setDrawable(qr2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = q34Var.a;
        if (i6 != 0) {
            e34Var.a(null, i6 == 1);
            e34Var.setSticker(document);
            return;
        }
        if (document != null) {
            e34Var.setSticker(null);
            e34Var.a(document, q34Var.a == 1);
            return;
        }
        e34Var.setSticker(null);
        boolean z = q34Var.a == 1;
        if (e34Var.h != longValue) {
            rn rnVar = e34Var.d;
            if (rnVar != null) {
                rnVar.o(e34Var);
            }
            if (longValue == 0) {
                e34Var.b = false;
                e34Var.h = 0L;
                e34Var.d = null;
                return;
            }
            e34Var.b = true;
            e34Var.h = longValue;
            rn m = rn.m(e34Var.c, longValue, null, ml6.e(z ? 1 : 16388) ? 3 : 13);
            e34Var.d = m;
            if (e34Var.s) {
                m.b(e34Var);
            }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        q34 q34Var = this.R;
        b44 b44Var = q34Var.s;
        if (i == 0) {
            view = new View(q34Var.getContext());
        } else if (i == 1) {
            Context context = q34Var.getContext();
            int i2 = b44.B1;
            view = new lmb(context, true, false, b44Var.K0, false);
        } else if (i == 3) {
            Context context2 = q34Var.getContext();
            boolean z = q34Var.a == 0;
            m34 m34Var = new m34(context2);
            m34Var.b = -1;
            yg0 yg0Var = new yg0(context2);
            m34Var.a = yg0Var;
            m34Var.addView(yg0Var, eff.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(uo6.M0(z ? 2131747782 : 2131747718, null));
            m34Var.addView(textView, eff.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = m34Var;
        } else if (i == 4) {
            z34 z34Var = new z34(b44Var, q34Var.getContext());
            b44Var.A1.add(z34Var);
            z34Var.e = new x24(b44Var, (byte) 2);
            view = z34Var;
        } else {
            view = new e34(q34Var.getContext(), q34Var.b);
        }
        return new en9(view);
    }
}
