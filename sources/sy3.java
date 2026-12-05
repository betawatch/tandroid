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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sy3 extends yd9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final /* synthetic */ ty3 O;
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
    public final zx3 N = new zx3((Object) this, (byte) 2);

    public sy3(ty3 ty3Var) {
        this.O = ty3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        qy3 qy3Var;
        ty3 ty3Var;
        TLRPC.TL_messages_stickerSet n0;
        int i;
        ty3 ty3Var2;
        qy3 qy3Var2;
        ez3 ez3Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        qy3 qy3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.I = str;
        ty3 ty3Var3 = this.O;
        qy3 qy3Var4 = ty3Var3.e;
        ez3 ez3Var2 = ty3Var3.s;
        zx3 zx3Var = this.N;
        int i3 = 1;
        if (str != null) {
            ty3Var3.f.c(true);
            qy3Var4.n(false);
            pl.r(zx3Var);
            pl.f3(zx3Var, 100L);
            return;
        }
        qy3Var4.n(true);
        pl.r(zx3Var);
        int i4 = ez3.y1;
        sw6 d0 = sw6.d0(ez3Var2.a);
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
        if (ty3Var3.a == 1) {
            if (ez3Var2.w1 != null && (ez3Var2.z0(0) || ez3Var2.z0(1) || ez3Var2.z0(2) || ez3Var2.z0(3) || ez3Var2.z0(4))) {
                arrayList4.add(ez3Var2.j1);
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
                this.G.set.title = ag6.M0(2131750798, null);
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
                if (ez3Var2.v1 != null) {
                    j02.add(0, ez3Var2.k1);
                }
                this.H.set = new TLRPC.TL_stickerSet();
                this.H.set.title = ag6.M0(2131746038, null);
                arrayList5.add(this.H);
            }
        }
        arrayList5.addAll(d0.t0(ty3Var3.a == 0 ? 5 : 0));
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
        if (ty3Var3.a == 0) {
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
                                ez3Var = ez3Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        qy3Var3 = qy3Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = ux3.j(e97.V(document, null, null), null);
                                        qy3Var3 = qy3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((sx3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            ty3 ty3Var4 = ty3Var3;
                                            i9 = iwe.c(i9, 1, document.id, arrayList3);
                                            ty3Var3 = ty3Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    qy3Var4 = qy3Var3;
                                    ty3Var3 = ty3Var3;
                                }
                                ty3Var2 = ty3Var3;
                                qy3Var2 = qy3Var4;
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
                                ty3Var2 = ty3Var3;
                                qy3Var2 = qy3Var4;
                                ez3Var = ez3Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        ty3Var2 = ty3Var3;
                        qy3Var2 = qy3Var4;
                        ez3Var = ez3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = sw6.d0(ez3Var2.a).n0(sw6.b0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        ty3Var2 = ty3Var3;
                        qy3Var2 = qy3Var4;
                        ez3Var = ez3Var2;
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
                    ty3Var2 = ty3Var3;
                    qy3Var2 = qy3Var4;
                    ez3Var = ez3Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    ez3Var2 = ez3Var;
                    arrayList8 = arrayList;
                    qy3Var4 = qy3Var2;
                    ty3Var3 = ty3Var2;
                }
            }
            ty3 ty3Var5 = ty3Var3;
            qy3Var = qy3Var4;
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
            ty3Var = ty3Var5;
        } else {
            qy3Var = qy3Var4;
            ty3Var = ty3Var3;
        }
        ty3Var.r = true;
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
        qy3Var.p(arrayList7);
        this.J = null;
        f();
    }

    @Override // yd9
    public final int b() {
        return this.y;
    }

    @Override // yd9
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

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        TLRPC.StickerSet stickerSet;
        ty3 ty3Var = this.O;
        ez3 ez3Var = ty3Var.s;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ge9(-1, (int) ez3Var.n1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.E.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    bbb bbbVar = (bbb) view;
                    if (this.J == null) {
                        bbbVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        bbbVar.a(0, str);
                        return;
                    } else {
                        bbbVar.b(str, 0, null, indexOf, this.J.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                py3 py3Var = (py3) view;
                int i4 = this.L;
                if (py3Var.b != i4) {
                    py3Var.b = i4;
                    g8a.D(nic.t0, py3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        iy3 iy3Var = (iy3) view;
        if (document == ez3Var.k1) {
            iy3Var.setSticker(null);
            qo2 qo2Var = iy3Var.a;
            if (qo2Var == null) {
                ShapeDrawable b0 = lvb.b0(pl.M(28.0f), -1);
                int i5 = lvb.Ef;
                fwb K = jwb.K(0.12f, i5);
                jwb.k(iy3Var, b0, K.a, -1, 2, K.d, ez3Var.H0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = ty3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                jwb.x(iy3Var, mutate, i5, ez3Var.H0, PorterDuff.Mode.MULTIPLY);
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
                iy3Var.a = qo2Var;
            }
            iy3Var.setDrawable(qo2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = ty3Var.a;
        if (i6 != 0) {
            iy3Var.a(null, i6 == 1);
            iy3Var.setSticker(document);
            return;
        }
        if (document != null) {
            iy3Var.setSticker(null);
            iy3Var.a(document, ty3Var.a == 1);
            return;
        }
        iy3Var.setSticker(null);
        boolean z = ty3Var.a == 1;
        if (iy3Var.h != longValue) {
            em emVar = iy3Var.d;
            if (emVar != null) {
                emVar.o(iy3Var);
            }
            if (longValue == 0) {
                iy3Var.b = false;
                iy3Var.h = 0L;
                iy3Var.d = null;
                return;
            }
            iy3Var.b = true;
            iy3Var.h = longValue;
            em m = em.m(iy3Var.c, longValue, null, rc6.e(z ? 1 : 16388) ? 3 : 13);
            iy3Var.d = m;
            if (iy3Var.w) {
                m.b(iy3Var);
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        ty3 ty3Var = this.O;
        ez3 ez3Var = ty3Var.s;
        if (i == 0) {
            view = new View(ty3Var.getContext());
        } else if (i == 1) {
            Context context = ty3Var.getContext();
            int i2 = ez3.y1;
            view = new bbb(context, true, false, ez3Var.H0, false);
        } else if (i == 3) {
            Context context2 = ty3Var.getContext();
            boolean z = ty3Var.a == 0;
            py3 py3Var = new py3(context2);
            py3Var.b = -1;
            bf0 bf0Var = new bf0(context2);
            py3Var.a = bf0Var;
            py3Var.addView(bf0Var, j0f.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(ag6.M0(z ? 2131747891 : 2131747827, null));
            py3Var.addView(textView, j0f.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = py3Var;
        } else if (i == 4) {
            cz3 cz3Var = new cz3(ez3Var, ty3Var.getContext());
            ez3Var.x1.add(cz3Var);
            cz3Var.e = new ay3(ez3Var, (byte) 2);
            view = cz3Var;
        } else {
            view = new iy3(ty3Var.getContext(), ty3Var.b);
        }
        return new dd9(view);
    }
}
