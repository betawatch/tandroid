// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k44 extends sd9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ s44 w;

    public k44(s44 s44Var, Context context) {
        this.w = s44Var;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.a instanceof td9;
    }

    public final int E(Object obj) {
        Integer num = (Integer) this.f.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final int F(int i) {
        int indexOf;
        int i2;
        s44 s44Var = this.w;
        ArrayList arrayList = s44Var.e1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = s44Var.H1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = s44Var.G1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = s44Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pl.q.x;
            }
            this.d = measuredWidth / pl.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = s44Var.F1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? s44Var.J1 : "recent".equals(obj2) ? s44Var.G1 : s44Var.H1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = s44Var.F1;
        }
        return indexOf + i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G() {
        int i;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        Object obj;
        int i2;
        s44 s44Var;
        HashMap hashMap;
        int i3;
        s44 s44Var2 = this.w;
        int i4 = s44Var2.d1;
        if (s44Var2.T2) {
            return;
        }
        int measuredWidth = s44Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = pl.q.x;
        }
        int M = measuredWidth / pl.M(72.0f);
        this.d = M;
        s44Var2.F0.x1(M);
        SparseArray sparseArray = this.e;
        sparseArray.clear();
        HashMap hashMap2 = this.f;
        hashMap2.clear();
        SparseIntArray sparseIntArray = this.r;
        sparseIntArray.clear();
        SparseArray sparseArray2 = this.h;
        sparseArray2.clear();
        int i5 = 0;
        this.s = 0;
        ArrayList arrayList2 = s44Var2.e1;
        int i6 = -5;
        int i7 = 0;
        boolean z = false;
        int i8 = -5;
        while (i8 < arrayList2.size()) {
            if (i8 == i6) {
                int i9 = this.s;
                this.s = i9 + 1;
                sparseArray2.put(i9, "search");
                i7++;
                s44Var = s44Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    sw6 d0 = sw6.d0(i4);
                    SharedPreferences sharedPreferences = kh7.s1(i4).b4;
                    ArrayList arrayList3 = d0.t0[i5];
                    if (s44Var2.n1.isEmpty()) {
                        i = i8;
                    } else {
                        int i10 = i8;
                        if (sharedPreferences.getLong("featured_hidden", 0L) != ((TLRPC.StickerSetCovered) arrayList3.get(i5)).set.id) {
                            int i11 = this.s;
                            this.s = i11 + 1;
                            sparseArray2.put(i11, "trend1");
                            int i12 = this.s;
                            this.s = i12 + 1;
                            sparseArray2.put(i12, "trend2");
                            i7 += 2;
                            s44Var = s44Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    s44Var = s44Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = s44Var2.l1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = s44Var2.k1;
                        if (!arrayList.isEmpty() && !s44Var2.S2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !s44Var2.S2) {
                                ArrayList<TLRPC.Document> arrayList5 = new ArrayList<>(arrayList4);
                                arrayList5.add(0, new TLRPC.TL_documentEmpty());
                                arrayList4 = arrayList5;
                                z = true;
                            }
                            hashMap2.put(tL_messages_stickerSet2, Integer.valueOf(this.s));
                            ArrayList<TLRPC.Document> arrayList6 = arrayList4;
                            tL_messages_stickerSet = tL_messages_stickerSet2;
                            arrayList = arrayList6;
                            obj = null;
                            i2 = i4;
                            if (i == s44Var2.f1) {
                                s44Var2.g1 = this.s;
                                if (arrayList.isEmpty()) {
                                    sparseArray.put(i7, tL_messages_stickerSet);
                                    int i13 = i7 + 1;
                                    sparseIntArray.put(this.s, i7);
                                    sparseArray.put(i13, tL_messages_stickerSet);
                                    i7 += 2;
                                    sparseIntArray.put(this.s + 1, i13);
                                    int i14 = this.s;
                                    this.s = i14 + 1;
                                    sparseArray2.put(i14, tL_messages_stickerSet);
                                    int i15 = this.s;
                                    this.s = i15 + 1;
                                    sparseArray2.put(i15, "group");
                                    s44Var = s44Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                s44Var = s44Var2;
                                int ceil = (int) Math.ceil(arrayList.size() / this.d);
                                int i16 = this.s;
                                if (tL_messages_stickerSet != null) {
                                    sparseArray2.put(i16, tL_messages_stickerSet);
                                } else {
                                    sparseArray2.put(i16, arrayList);
                                }
                                sparseIntArray.put(this.s, i7);
                                int i17 = 0;
                                while (i17 < arrayList.size()) {
                                    int i18 = i17 + 1;
                                    int i19 = i18 + this.s;
                                    HashMap hashMap3 = hashMap2;
                                    sparseArray2.put(i19, arrayList.get(i17));
                                    SparseArray sparseArray3 = this.n;
                                    if (tL_messages_stickerSet != null) {
                                        sparseArray3.put(i19, tL_messages_stickerSet);
                                    } else {
                                        sparseArray3.put(i19, obj);
                                    }
                                    sparseIntArray.put(i18 + this.s, (i17 / this.d) + i7 + 1);
                                    i17 = i18;
                                    hashMap2 = hashMap3;
                                }
                                hashMap = hashMap2;
                                int i20 = 0;
                                while (true) {
                                    i3 = ceil + 1;
                                    if (i20 >= i3) {
                                        break;
                                    }
                                    if (tL_messages_stickerSet != null) {
                                        sparseArray.put(i7 + i20, tL_messages_stickerSet);
                                    } else if (i == -1) {
                                        sparseArray.put(i7 + i20, "premium");
                                    } else {
                                        int i21 = i7 + i20;
                                        if (i == -2) {
                                            sparseArray.put(i21, "recent");
                                        } else {
                                            sparseArray.put(i21, "fav");
                                        }
                                    }
                                    i20++;
                                }
                                this.s = (this.d * ceil) + 1 + this.s;
                                i7 += i3;
                            }
                            s44Var = s44Var2;
                        }
                        s44Var = s44Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == s44Var2.f1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    s44Var = s44Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            s44Var2 = s44Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // yd9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0) {
            return 4;
        }
        Object obj = this.h.get(i);
        if (obj == null) {
            return 1;
        }
        if (obj instanceof TLRPC.Document) {
            return obj instanceof TLRPC.TL_documentEmpty ? 7 : 0;
        }
        if (!(obj instanceof String)) {
            return 2;
        }
        if ("trend1".equals(obj)) {
            return 5;
        }
        return "trend2".equals(obj) ? 6 : 3;
    }

    @Override // yd9
    public final void f() {
        G();
        super.f();
    }

    @Override // yd9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        s44 s44Var = this.w;
        int i2 = s44Var.d1;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            eab eabVar = (eab) view;
            eabVar.d(document, null, this.n.get(i), null, false, false);
            eabVar.setRecent(s44Var.k1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            x44 x44Var = (x44) view;
            if (i != this.s) {
                x44Var.setHeight(pl.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                x44Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? s44Var.k1 : s44Var.l1;
            }
            if (arrayList == null) {
                x44Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                x44Var.setHeight(pl.M(8.0f));
                return;
            } else {
                int height = s44Var.h.getHeight() - (pl.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                x44Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((yab) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((bbb) view).b(ag6.M0(sw6.d0(i2).s0 ? 2131750789 : 2131750790, null), R.drawable.msg_close, ag6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        bbb bbbVar = (bbb) view;
        bbbVar.setHeaderOnClick(null);
        if (i == s44Var.g1) {
            int i5 = (s44Var.h1 && s44Var.i1 == null) ? 0 : s44Var.i1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            TLRPC.Chat M0 = s44Var.K1 != null ? kh7.s1(i2).M0(Long.valueOf(s44Var.K1.id)) : null;
            bbbVar.a(i5, ag6.a0("CurrentGroupStickers", null, 2131751651, M0 != null ? M0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                bbbVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !s44Var.S2) {
                    bbbVar.setEdit(new View.OnClickListener(this) { // from class: i44
                        public final /* synthetic */ k44 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            k44 k44Var = this.b;
                            switch (b2) {
                                case 0:
                                    k44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    k44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                bbbVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: i44
                    public final /* synthetic */ k44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        k44 k44Var = this.b;
                        switch (b2) {
                            case 0:
                                k44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                k44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == s44Var.k1) {
            bbbVar.b(ag6.M0(2131746038, null), R.drawable.msg_close, ag6.M0(2131752020, null), 0, 0);
        } else if (obj2 == s44Var.l1) {
            bbbVar.a(0, ag6.M0(2131750798, null));
        } else if (obj2 == s44Var.m1) {
            bbbVar.a(0, ag6.M0(2131746623, null));
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        s44 s44Var = this.w;
        hvb hvbVar = s44Var.a2;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new j44(context, z ? 1 : 0, hvbVar, b);
                break;
            case 1:
                view = new x44(context);
                break;
            case 2:
                bbb bbbVar = new bbb(this.c, false, false, s44Var.a2, s44Var.j2);
                bbbVar.setOnIconClickListener(new ig3(this, bbbVar, (byte) 10));
                view = bbbVar;
                break;
            case 3:
                yab yabVar = new yab(context);
                yabVar.setOrientation(1);
                TextView textView = new TextView(context);
                jwb.X(textView, lvb.Of, null);
                zt2.q(14.0f, 1, 2131749142, textView, null);
                yabVar.addView(textView, j0f.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                yabVar.a = textView2;
                textView2.setPadding(pl.M(17.0f), 0, pl.M(17.0f), 0);
                textView2.setGravity(17);
                tg4.x(textView2, lvb.Ji, null, 1, 14.0f);
                textView2.setBackground(dvb.f(lvb.Fi, 4.0f));
                textView2.setText(ag6.M0(2131752073, null).toUpperCase());
                yabVar.addView(textView2, j0f.t(-2, 28, 51, 17, 10, 14, 8));
                yabVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: h44
                    public final /* synthetic */ k44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        k44 k44Var = this.b;
                        switch (b3) {
                            case 0:
                                s44 s44Var2 = k44Var.w;
                                t34 t34Var = s44Var2.u1;
                                if (t34Var != null) {
                                    t34Var.y(s44Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                s44 s44Var3 = k44Var.w;
                                int i2 = s44Var3.d1;
                                ArrayList arrayList = sw6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    kh7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    k44 k44Var2 = s44Var3.z0;
                                    if (k44Var2 != null) {
                                        k44Var2.q(1, 2);
                                    }
                                    s44Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = k44Var.w.Z1;
                                if (eVar instanceof bw1) {
                                    ((bw1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                yabVar.setLayoutParams(new ge9(-1, -2));
                view = yabVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new ge9(-1, s44Var.c1));
                view = view2;
                break;
            case 5:
                bbb bbbVar2 = new bbb(this.c, false, false, s44Var.a2, s44Var.j2);
                bbbVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: h44
                    public final /* synthetic */ k44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b3 = b2;
                        k44 k44Var = this.b;
                        switch (b3) {
                            case 0:
                                s44 s44Var2 = k44Var.w;
                                t34 t34Var = s44Var2.u1;
                                if (t34Var != null) {
                                    t34Var.y(s44Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                s44 s44Var3 = k44Var.w;
                                int i2 = s44Var3.d1;
                                ArrayList arrayList = sw6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    kh7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    k44 k44Var2 = s44Var3.z0;
                                    if (k44Var2 != null) {
                                        k44Var2.q(1, 2);
                                    }
                                    s44Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = k44Var.w.Z1;
                                if (eVar instanceof bw1) {
                                    ((bw1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = bbbVar2;
                break;
            case 6:
                q44 q44Var = new q44(s44Var, false);
                s44Var.G0 = q44Var;
                su suVar = new su(s44Var, context, q44Var);
                suVar.setPadding(pl.M(8.0f), pl.M(4.0f), pl.M(8.0f), 0);
                suVar.setClipToPadding(false);
                suVar.i(new bs1((byte) 3));
                suVar.setOnItemClickListener(new u(this, (byte) 25));
                suVar.setLayoutParams(new ge9(-1, pl.M(52.0f)));
                view = suVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = pl.M(13.0f);
                int i2 = lvb.Ef;
                ShapeDrawable b0 = lvb.b0(M, lvb.p1(0.12f, s44Var.x(i2)));
                fwb K = jwb.K(0.12f, i2);
                linearLayout.setBackground(b0);
                jwb.j(linearLayout, b0, K, null, hvbVar);
                x6f.b(linearLayout, 0.1f, 1.5f);
                final byte b3 = 2;
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: h44
                    public final /* synthetic */ k44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b32 = b3;
                        k44 k44Var = this.b;
                        switch (b32) {
                            case 0:
                                s44 s44Var2 = k44Var.w;
                                t34 t34Var = s44Var2.u1;
                                if (t34Var != null) {
                                    t34Var.y(s44Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                s44 s44Var3 = k44Var.w;
                                int i22 = s44Var3.d1;
                                ArrayList arrayList = sw6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    kh7.s1(i22).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    k44 k44Var2 = s44Var3.z0;
                                    if (k44Var2 != null) {
                                        k44Var2.q(1, 2);
                                    }
                                    s44Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = k44Var.w.Z1;
                                if (eVar instanceof bw1) {
                                    ((bw1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                jwb.s(imageView, i2, hvbVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, j0f.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                tg4.x(textView3, i2, hvbVar, 1, 11.0f);
                textView3.setText(ag6.M0(2131751710, null));
                linearLayout.addView(textView3, j0f.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, j0f.d(-1, -1.0f, rt7.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new dd9(view);
    }
}
