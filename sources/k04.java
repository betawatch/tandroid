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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k04 extends gh9 {
    public final yac I;
    public TLRPC.TL_messages_stickerSet J;
    public TLRPC.TL_messages_stickerSet K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final /* synthetic */ l04 R;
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
    public final xy3 Q = new xy3((Object) this, (byte) 6);

    public k04(l04 l04Var) {
        this.R = l04Var;
        yac yacVar = new yac();
        this.I = yacVar;
        yacVar.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        i04 i04Var;
        l04 l04Var;
        TLRPC.TL_messages_stickerSet o0;
        int i;
        l04 l04Var2;
        i04 i04Var2;
        w04 w04Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        i04 i04Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.L = str;
        l04 l04Var3 = this.R;
        i04 i04Var4 = l04Var3.e;
        w04 w04Var2 = l04Var3.s;
        xy3 xy3Var = this.Q;
        int i3 = 1;
        if (str != null) {
            l04Var3.f.c(true);
            i04Var4.n(false);
            nm.r(xy3Var);
            nm.i3(xy3Var, 100L);
            return;
        }
        i04Var4.n(true);
        nm.r(xy3Var);
        int i4 = w04.B1;
        zz6 e0 = zz6.e0(w04Var2.a);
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
        if (l04Var3.a == 1) {
            if (w04Var2.z1 != null && (w04Var2.A0(0) || w04Var2.A0(1) || w04Var2.A0(2) || w04Var2.A0(3) || w04Var2.A0(4))) {
                arrayList4.add(w04Var2.m1);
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
                this.J.set.title = fj6.M0(2131750764, null);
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
                if (w04Var2.y1 != null) {
                    k02.add(0, w04Var2.n1);
                }
                this.K.set = new TLRPC.TL_stickerSet();
                this.K.set.title = fj6.M0(2131745895, null);
                arrayList5.add(this.K);
            }
        }
        arrayList5.addAll(e0.u0(l04Var3.a == 0 ? 5 : 0));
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
            j44 j44Var = new j44();
            j44Var.c = tL_messages_stickerSet4.documents;
            j44Var.b = tL_messages_stickerSet4.set;
            j44Var.f = true;
            j44Var.g = false;
            j44Var.h = true;
            j44Var.e = true;
            if (tL_messages_stickerSet4 == this.J) {
                j44Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.K) {
                j44Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(j44Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (l04Var3.a == 0) {
            ArrayList arrayList8 = e0.w0[1];
            if (arrayList8 != null) {
                int i7 = 0;
                while (i7 < arrayList8.size()) {
                    juc jucVar = (juc) arrayList8.get(i7);
                    if (!(jucVar instanceof nuc)) {
                        if (jucVar instanceof luc) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = new TLRPC.TL_messages_stickerSet();
                            TLRPC.StickerSet stickerSet = jucVar.set;
                            tL_messages_stickerSet5.set = stickerSet;
                            tL_messages_stickerSet5.documents = ((luc) jucVar).documents;
                            ArrayList arrayList9 = arrayList8;
                            i = i7;
                            Long valueOf = Long.valueOf(stickerSet.id);
                            HashMap hashMap2 = this.e;
                            ArrayList<iuc> arrayList10 = (ArrayList) hashMap2.get(valueOf);
                            tL_messages_stickerSet5.packs = arrayList10;
                            if (arrayList10 == null) {
                                HashMap hashMap3 = new HashMap();
                                w04Var = w04Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        i04Var3 = i04Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = oz3.j(dc7.W(document, null, null), null);
                                        i04Var3 = i04Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((mz3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            l04 l04Var4 = l04Var3;
                                            i9 = zkg.f(i9, 1, document.id, arrayList3);
                                            l04Var3 = l04Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    i04Var4 = i04Var3;
                                    l04Var3 = l04Var3;
                                }
                                l04Var2 = l04Var3;
                                i04Var2 = i04Var4;
                                arrayList = arrayList9;
                                tL_messages_stickerSet5.packs = new ArrayList<>();
                                for (Map.Entry entry : hashMap3.entrySet()) {
                                    iuc iucVar = new iuc();
                                    iucVar.emoticon = (String) entry.getKey();
                                    iucVar.documents = (ArrayList) entry.getValue();
                                    tL_messages_stickerSet5.packs.add(iucVar);
                                }
                                hashMap2.put(Long.valueOf(tL_messages_stickerSet5.set.id), tL_messages_stickerSet5.packs);
                            } else {
                                l04Var2 = l04Var3;
                                i04Var2 = i04Var4;
                                w04Var = w04Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        l04Var2 = l04Var3;
                        i04Var2 = i04Var4;
                        w04Var = w04Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = zz6.e0(w04Var2.a).o0(zz6.c0(jucVar.set), false);
                    if (tL_messages_stickerSet != null) {
                        l04Var2 = l04Var3;
                        i04Var2 = i04Var4;
                        w04Var = w04Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((j44) arrayList7.get(i10)).b;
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
                            j44 j44Var2 = new j44();
                            j44Var2.c = tL_messages_stickerSet.documents;
                            j44Var2.b = tL_messages_stickerSet.set;
                            j44Var2.f = false;
                            j44Var2.g = true;
                            j44Var2.h = true;
                            j44Var2.e = true;
                            arrayList7.add(j44Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    l04Var2 = l04Var3;
                    i04Var2 = i04Var4;
                    w04Var = w04Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    w04Var2 = w04Var;
                    arrayList8 = arrayList;
                    i04Var4 = i04Var2;
                    l04Var3 = l04Var2;
                }
            }
            l04 l04Var5 = l04Var3;
            i04Var = i04Var4;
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
            l04Var = l04Var5;
        } else {
            i04Var = i04Var4;
            l04Var = l04Var3;
        }
        l04Var.r = true;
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
        i04Var.p(arrayList7);
        this.M = null;
        f();
    }

    @Override // gh9
    public final int b() {
        return this.y;
    }

    @Override // gh9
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

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        TLRPC.StickerSet stickerSet;
        l04 l04Var = this.R;
        w04 w04Var = l04Var.s;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new oh9(-1, (int) w04Var.q1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.H.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    odb odbVar = (odb) view;
                    if (this.M == null) {
                        odbVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        odbVar.a(0, str);
                        return;
                    } else {
                        odbVar.b(str, 0, null, indexOf, this.M.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                h04 h04Var = (h04) view;
                int i4 = this.O;
                if (h04Var.b != i4) {
                    h04Var.b = i4;
                    qba.C(t9f.w0, h04Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        a04 a04Var = (a04) view;
        if (document == w04Var.n1) {
            a04Var.setSticker(null);
            wo2 wo2Var = a04Var.a;
            if (wo2Var == null) {
                ShapeDrawable Z = yle.Z(nm.M(28.0f), -1);
                int i5 = yle.yf;
                wme K = ane.K(0.12f, i5);
                ane.k(a04Var, Z, K.a, -1, 2, K.d, w04Var.K0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = l04Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                ane.x(a04Var, mutate, i5, w04Var.K0, PorterDuff.Mode.MULTIPLY);
                wo2Var = new wo2(Z, mutate);
                int M = nm.M(56.0f);
                int M2 = nm.M(56.0f);
                wo2Var.h = M;
                wo2Var.n = M2;
                int M3 = nm.M(24.0f);
                int M4 = nm.M(24.0f);
                wo2Var.e = M3;
                wo2Var.f = M4;
                wo2Var.r = true;
                a04Var.a = wo2Var;
            }
            a04Var.setDrawable(wo2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = l04Var.a;
        if (i6 != 0) {
            a04Var.a(null, i6 == 1);
            a04Var.setSticker(document);
            return;
        }
        if (document != null) {
            a04Var.setSticker(null);
            a04Var.a(document, l04Var.a == 1);
            return;
        }
        a04Var.setSticker(null);
        boolean z = l04Var.a == 1;
        if (a04Var.h != longValue) {
            cn cnVar = a04Var.d;
            if (cnVar != null) {
                cnVar.o(a04Var);
            }
            if (longValue == 0) {
                a04Var.b = false;
                a04Var.h = 0L;
                a04Var.d = null;
                return;
            }
            a04Var.b = true;
            a04Var.h = longValue;
            cn m = cn.m(a04Var.c, longValue, null, tuh.e(z ? 1 : 16388) ? 3 : 13);
            a04Var.d = m;
            if (a04Var.s) {
                m.b(a04Var);
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        l04 l04Var = this.R;
        w04 w04Var = l04Var.s;
        if (i == 0) {
            view = new View(l04Var.getContext());
        } else if (i == 1) {
            Context context = l04Var.getContext();
            int i2 = w04.B1;
            view = new odb(context, true, false, w04Var.K0, false);
        } else if (i == 3) {
            Context context2 = l04Var.getContext();
            boolean z = l04Var.a == 0;
            h04 h04Var = new h04(context2);
            h04Var.b = -1;
            cg0 cg0Var = new cg0(context2);
            h04Var.a = cg0Var;
            h04Var.addView(cg0Var, euh.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(fj6.M0(z ? 2131747749 : 2131747685, null));
            h04Var.addView(textView, euh.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = h04Var;
        } else if (i == 4) {
            u04 u04Var = new u04(w04Var, l04Var.getContext());
            w04Var.A1.add(u04Var);
            u04Var.e = new tz3(w04Var, (byte) 2);
            view = u04Var;
        } else {
            view = new a04(l04Var.getContext(), l04Var.b);
        }
        return new mg9(view);
    }
}
