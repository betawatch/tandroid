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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j04 extends of9 {
    public final h8c I;
    public TLRPC.TL_messages_stickerSet J;
    public TLRPC.TL_messages_stickerSet K;
    public String L;
    public String M;
    public String[] N;
    public int O;
    public final /* synthetic */ k04 R;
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
    public final wy3 Q = new wy3((Object) this, (byte) 6);

    public j04(k04 k04Var) {
        this.R = k04Var;
        h8c h8cVar = new h8c();
        this.I = h8cVar;
        h8cVar.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        h04 h04Var;
        k04 k04Var;
        TLRPC.TL_messages_stickerSet o0;
        int i;
        k04 k04Var2;
        h04 h04Var2;
        v04 v04Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        h04 h04Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.L = str;
        k04 k04Var3 = this.R;
        h04 h04Var4 = k04Var3.e;
        v04 v04Var2 = k04Var3.s;
        wy3 wy3Var = this.Q;
        int i3 = 1;
        if (str != null) {
            k04Var3.f.c(true);
            h04Var4.n(false);
            nm.r(wy3Var);
            nm.i3(wy3Var, 100L);
            return;
        }
        h04Var4.n(true);
        nm.r(wy3Var);
        int i4 = v04.B1;
        sy6 e0 = sy6.e0(v04Var2.a);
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
        if (k04Var3.a == 1) {
            if (v04Var2.z1 != null && (v04Var2.A0(0) || v04Var2.A0(1) || v04Var2.A0(2) || v04Var2.A0(3) || v04Var2.A0(4))) {
                arrayList4.add(v04Var2.m1);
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
                this.J.set.title = ki6.M0(2131750764, null);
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
                if (v04Var2.y1 != null) {
                    k02.add(0, v04Var2.n1);
                }
                this.K.set = new TLRPC.TL_stickerSet();
                this.K.set.title = ki6.M0(2131745928, null);
                arrayList5.add(this.K);
            }
        }
        arrayList5.addAll(e0.u0(k04Var3.a == 0 ? 5 : 0));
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
            i44 i44Var = new i44();
            i44Var.c = tL_messages_stickerSet4.documents;
            i44Var.b = tL_messages_stickerSet4.set;
            i44Var.f = true;
            i44Var.g = false;
            i44Var.h = true;
            i44Var.e = true;
            if (tL_messages_stickerSet4 == this.J) {
                i44Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.K) {
                i44Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(i44Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (k04Var3.a == 0) {
            ArrayList arrayList8 = e0.w0[1];
            if (arrayList8 != null) {
                int i7 = 0;
                while (i7 < arrayList8.size()) {
                    rrc rrcVar = (rrc) arrayList8.get(i7);
                    if (!(rrcVar instanceof vrc)) {
                        if (rrcVar instanceof trc) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = new TLRPC.TL_messages_stickerSet();
                            TLRPC.StickerSet stickerSet = rrcVar.set;
                            tL_messages_stickerSet5.set = stickerSet;
                            tL_messages_stickerSet5.documents = ((trc) rrcVar).documents;
                            ArrayList arrayList9 = arrayList8;
                            i = i7;
                            Long valueOf = Long.valueOf(stickerSet.id);
                            HashMap hashMap2 = this.e;
                            ArrayList<qrc> arrayList10 = (ArrayList) hashMap2.get(valueOf);
                            tL_messages_stickerSet5.packs = arrayList10;
                            if (arrayList10 == null) {
                                HashMap hashMap3 = new HashMap();
                                v04Var = v04Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        h04Var3 = h04Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = nz3.j(xa7.W(document, null, null), null);
                                        h04Var3 = h04Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((lz3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            k04 k04Var4 = k04Var3;
                                            i9 = fhg.f(i9, 1, document.id, arrayList3);
                                            k04Var3 = k04Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    h04Var4 = h04Var3;
                                    k04Var3 = k04Var3;
                                }
                                k04Var2 = k04Var3;
                                h04Var2 = h04Var4;
                                arrayList = arrayList9;
                                tL_messages_stickerSet5.packs = new ArrayList<>();
                                for (Map.Entry entry : hashMap3.entrySet()) {
                                    qrc qrcVar = new qrc();
                                    qrcVar.emoticon = (String) entry.getKey();
                                    qrcVar.documents = (ArrayList) entry.getValue();
                                    tL_messages_stickerSet5.packs.add(qrcVar);
                                }
                                hashMap2.put(Long.valueOf(tL_messages_stickerSet5.set.id), tL_messages_stickerSet5.packs);
                            } else {
                                k04Var2 = k04Var3;
                                h04Var2 = h04Var4;
                                v04Var = v04Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        k04Var2 = k04Var3;
                        h04Var2 = h04Var4;
                        v04Var = v04Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = sy6.e0(v04Var2.a).o0(sy6.c0(rrcVar.set), false);
                    if (tL_messages_stickerSet != null) {
                        k04Var2 = k04Var3;
                        h04Var2 = h04Var4;
                        v04Var = v04Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((i44) arrayList7.get(i10)).b;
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
                            i44 i44Var2 = new i44();
                            i44Var2.c = tL_messages_stickerSet.documents;
                            i44Var2.b = tL_messages_stickerSet.set;
                            i44Var2.f = false;
                            i44Var2.g = true;
                            i44Var2.h = true;
                            i44Var2.e = true;
                            arrayList7.add(i44Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    k04Var2 = k04Var3;
                    h04Var2 = h04Var4;
                    v04Var = v04Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    v04Var2 = v04Var;
                    arrayList8 = arrayList;
                    h04Var4 = h04Var2;
                    k04Var3 = k04Var2;
                }
            }
            k04 k04Var5 = k04Var3;
            h04Var = h04Var4;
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
            k04Var = k04Var5;
        } else {
            h04Var = h04Var4;
            k04Var = k04Var3;
        }
        k04Var.r = true;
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
        h04Var.p(arrayList7);
        this.M = null;
        f();
    }

    @Override // of9
    public final int b() {
        return this.y;
    }

    @Override // of9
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

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        TLRPC.StickerSet stickerSet;
        k04 k04Var = this.R;
        v04 v04Var = k04Var.s;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new wf9(-1, (int) v04Var.q1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.H.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    vbb vbbVar = (vbb) view;
                    if (this.M == null) {
                        vbbVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.M.toLowerCase());
                    if (indexOf < 0) {
                        vbbVar.a(0, str);
                        return;
                    } else {
                        vbbVar.b(str, 0, null, indexOf, this.M.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                g04 g04Var = (g04) view;
                int i4 = this.O;
                if (g04Var.b != i4) {
                    g04Var.b = i4;
                    v9a.C(b6f.w0, g04Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        zz3 zz3Var = (zz3) view;
        if (document == v04Var.n1) {
            zz3Var.setSticker(null);
            vo2 vo2Var = zz3Var.a;
            if (vo2Var == null) {
                ShapeDrawable Z = aje.Z(nm.M(28.0f), -1);
                int i5 = aje.yf;
                yje K = cke.K(0.12f, i5);
                cke.k(zz3Var, Z, K.a, -1, 2, K.d, v04Var.K0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = k04Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                cke.x(zz3Var, mutate, i5, v04Var.K0, PorterDuff.Mode.MULTIPLY);
                vo2Var = new vo2(Z, mutate);
                int M = nm.M(56.0f);
                int M2 = nm.M(56.0f);
                vo2Var.h = M;
                vo2Var.n = M2;
                int M3 = nm.M(24.0f);
                int M4 = nm.M(24.0f);
                vo2Var.e = M3;
                vo2Var.f = M4;
                vo2Var.r = true;
                zz3Var.a = vo2Var;
            }
            zz3Var.setDrawable(vo2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = k04Var.a;
        if (i6 != 0) {
            zz3Var.a(null, i6 == 1);
            zz3Var.setSticker(document);
            return;
        }
        if (document != null) {
            zz3Var.setSticker(null);
            zz3Var.a(document, k04Var.a == 1);
            return;
        }
        zz3Var.setSticker(null);
        boolean z = k04Var.a == 1;
        if (zz3Var.h != longValue) {
            cn cnVar = zz3Var.d;
            if (cnVar != null) {
                cnVar.o(zz3Var);
            }
            if (longValue == 0) {
                zz3Var.b = false;
                zz3Var.h = 0L;
                zz3Var.d = null;
                return;
            }
            zz3Var.b = true;
            zz3Var.h = longValue;
            cn m = cn.m(zz3Var.c, longValue, null, crh.e(z ? 1 : 16388) ? 3 : 13);
            zz3Var.d = m;
            if (zz3Var.s) {
                m.b(zz3Var);
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        k04 k04Var = this.R;
        v04 v04Var = k04Var.s;
        if (i == 0) {
            view = new View(k04Var.getContext());
        } else if (i == 1) {
            Context context = k04Var.getContext();
            int i2 = v04.B1;
            view = new vbb(context, true, false, v04Var.K0, false);
        } else if (i == 3) {
            Context context2 = k04Var.getContext();
            boolean z = k04Var.a == 0;
            g04 g04Var = new g04(context2);
            g04Var.b = -1;
            cg0 cg0Var = new cg0(context2);
            g04Var.a = cg0Var;
            g04Var.addView(cg0Var, nqh.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(ki6.M0(z ? 2131747782 : 2131747718, null));
            g04Var.addView(textView, nqh.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = g04Var;
        } else if (i == 4) {
            t04 t04Var = new t04(v04Var, k04Var.getContext());
            v04Var.A1.add(t04Var);
            t04Var.e = new sz3(v04Var, (byte) 2);
            view = t04Var;
        } else {
            view = new zz3(k04Var.getContext(), k04Var.b);
        }
        return new ue9(view);
    }
}
