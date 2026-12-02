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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class j44 extends lc9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ r44 w;

    public j44(r44 r44Var, Context context) {
        this.w = r44Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.a instanceof mc9;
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
        r44 r44Var = this.w;
        ArrayList arrayList = r44Var.e1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = r44Var.H1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = r44Var.G1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = r44Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = ol.q.x;
            }
            this.d = measuredWidth / ol.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = r44Var.F1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? r44Var.J1 : "recent".equals(obj2) ? r44Var.G1 : r44Var.H1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = r44Var.F1;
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
        r44 r44Var;
        HashMap hashMap;
        int i3;
        r44 r44Var2 = this.w;
        int i4 = r44Var2.d1;
        if (r44Var2.T2) {
            return;
        }
        int measuredWidth = r44Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = ol.q.x;
        }
        int M = measuredWidth / ol.M(72.0f);
        this.d = M;
        r44Var2.F0.x1(M);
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
        ArrayList arrayList2 = r44Var2.e1;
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
                r44Var = r44Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    hw6 d0 = hw6.d0(i4);
                    SharedPreferences sharedPreferences = zg7.s1(i4).Z3;
                    ArrayList arrayList3 = d0.t0[i5];
                    if (r44Var2.n1.isEmpty()) {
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
                            r44Var = r44Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    r44Var = r44Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = r44Var2.l1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = r44Var2.k1;
                        if (!arrayList.isEmpty() && !r44Var2.S2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !r44Var2.S2) {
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
                            if (i == r44Var2.f1) {
                                r44Var2.g1 = this.s;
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
                                    r44Var = r44Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                r44Var = r44Var2;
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
                            r44Var = r44Var2;
                        }
                        r44Var = r44Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == r44Var2.f1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    r44Var = r44Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            r44Var2 = r44Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // sc9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // sc9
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

    @Override // sc9
    public final void f() {
        G();
        super.f();
    }

    @Override // sc9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        r44 r44Var = this.w;
        int i2 = r44Var.d1;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            r8b r8bVar = (r8b) view;
            r8bVar.d(document, null, this.n.get(i), null, false, false);
            r8bVar.setRecent(r44Var.k1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            w44 w44Var = (w44) view;
            if (i != this.s) {
                w44Var.setHeight(ol.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                w44Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? r44Var.k1 : r44Var.l1;
            }
            if (arrayList == null) {
                w44Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                w44Var.setHeight(ol.M(8.0f));
                return;
            } else {
                int height = r44Var.h.getHeight() - (ol.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                w44Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((l9b) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((o9b) view).b(pf6.M0(hw6.d0(i2).s0 ? 2131750789 : 2131750790, null), R.drawable.msg_close, pf6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        o9b o9bVar = (o9b) view;
        o9bVar.setHeaderOnClick(null);
        if (i == r44Var.g1) {
            int i5 = (r44Var.h1 && r44Var.i1 == null) ? 0 : r44Var.i1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            TLRPC.Chat M0 = r44Var.K1 != null ? zg7.s1(i2).M0(Long.valueOf(r44Var.K1.id)) : null;
            o9bVar.a(i5, pf6.a0("CurrentGroupStickers", null, 2131751651, M0 != null ? M0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                o9bVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !r44Var.S2) {
                    o9bVar.setEdit(new View.OnClickListener(this) { // from class: h44
                        public final /* synthetic */ j44 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            j44 j44Var = this.b;
                            switch (b2) {
                                case 0:
                                    j44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    j44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                o9bVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: h44
                    public final /* synthetic */ j44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        j44 j44Var = this.b;
                        switch (b2) {
                            case 0:
                                j44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                j44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == r44Var.k1) {
            o9bVar.b(pf6.M0(2131746078, null), R.drawable.msg_close, pf6.M0(2131752020, null), 0, 0);
        } else if (obj2 == r44Var.l1) {
            o9bVar.a(0, pf6.M0(2131750798, null));
        } else if (obj2 == r44Var.m1) {
            o9bVar.a(0, pf6.M0(2131746663, null));
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        r44 r44Var = this.w;
        stb stbVar = r44Var.a2;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new i44(context, z ? 1 : 0, stbVar, b);
                break;
            case 1:
                view = new w44(context);
                break;
            case 2:
                o9b o9bVar = new o9b(this.c, false, false, r44Var.a2, r44Var.j2);
                o9bVar.setOnIconClickListener(new ig3(this, o9bVar, (byte) 10));
                view = o9bVar;
                break;
            case 3:
                l9b l9bVar = new l9b(context);
                l9bVar.setOrientation(1);
                TextView textView = new TextView(context);
                vub.X(textView, xtb.Of, null);
                wt2.r(14.0f, 1, 2131749142, textView, null);
                l9bVar.addView(textView, tye.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                l9bVar.a = textView2;
                textView2.setPadding(ol.M(17.0f), 0, ol.M(17.0f), 0);
                textView2.setGravity(17);
                jg4.w(textView2, xtb.Ji, null, 1, 14.0f);
                textView2.setBackground(otb.f(xtb.Fi, 4.0f));
                textView2.setText(pf6.M0(2131752073, null).toUpperCase());
                l9bVar.addView(textView2, tye.t(-2, 28, 51, 17, 10, 14, 8));
                l9bVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: g44
                    public final /* synthetic */ j44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        j44 j44Var = this.b;
                        switch (b3) {
                            case 0:
                                r44 r44Var2 = j44Var.w;
                                s34 s34Var = r44Var2.u1;
                                if (s34Var != null) {
                                    s34Var.y(r44Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                r44 r44Var3 = j44Var.w;
                                int i2 = r44Var3.d1;
                                ArrayList arrayList = hw6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    zg7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    j44 j44Var2 = r44Var3.z0;
                                    if (j44Var2 != null) {
                                        j44Var2.q(1, 2);
                                    }
                                    r44Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = j44Var.w.Z1;
                                if (eVar instanceof bw1) {
                                    ((bw1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                l9bVar.setLayoutParams(new bd9(-1, -2));
                view = l9bVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new bd9(-1, r44Var.c1));
                view = view2;
                break;
            case 5:
                o9b o9bVar2 = new o9b(this.c, false, false, r44Var.a2, r44Var.j2);
                o9bVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: g44
                    public final /* synthetic */ j44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b3 = b2;
                        j44 j44Var = this.b;
                        switch (b3) {
                            case 0:
                                r44 r44Var2 = j44Var.w;
                                s34 s34Var = r44Var2.u1;
                                if (s34Var != null) {
                                    s34Var.y(r44Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                r44 r44Var3 = j44Var.w;
                                int i2 = r44Var3.d1;
                                ArrayList arrayList = hw6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    zg7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    j44 j44Var2 = r44Var3.z0;
                                    if (j44Var2 != null) {
                                        j44Var2.q(1, 2);
                                    }
                                    r44Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = j44Var.w.Z1;
                                if (eVar instanceof bw1) {
                                    ((bw1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = o9bVar2;
                break;
            case 6:
                p44 p44Var = new p44(r44Var, false);
                r44Var.G0 = p44Var;
                ru ruVar = new ru(r44Var, context, p44Var);
                ruVar.setPadding(ol.M(8.0f), ol.M(4.0f), ol.M(8.0f), 0);
                ruVar.setClipToPadding(false);
                ruVar.i(new bs1((byte) 3));
                ruVar.setOnItemClickListener(new u(this, (byte) 25));
                ruVar.setLayoutParams(new bd9(-1, ol.M(52.0f)));
                view = ruVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = ol.M(13.0f);
                int i2 = xtb.Ef;
                ShapeDrawable b0 = xtb.b0(M, xtb.p1(0.12f, r44Var.x(i2)));
                rub K = vub.K(0.12f, i2);
                linearLayout.setBackground(b0);
                vub.j(linearLayout, b0, K, null, stbVar);
                e5f.b(linearLayout, 0.1f, 1.5f);
                final byte b3 = 2;
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: g44
                    public final /* synthetic */ j44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b32 = b3;
                        j44 j44Var = this.b;
                        switch (b32) {
                            case 0:
                                r44 r44Var2 = j44Var.w;
                                s34 s34Var = r44Var2.u1;
                                if (s34Var != null) {
                                    s34Var.y(r44Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                r44 r44Var3 = j44Var.w;
                                int i22 = r44Var3.d1;
                                ArrayList arrayList = hw6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    zg7.s1(i22).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    j44 j44Var2 = r44Var3.z0;
                                    if (j44Var2 != null) {
                                        j44Var2.q(1, 2);
                                    }
                                    r44Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = j44Var.w.Z1;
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
                vub.s(imageView, i2, stbVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, tye.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                jg4.w(textView3, i2, stbVar, 1, 11.0f);
                textView3.setText(pf6.M0(2131751710, null));
                linearLayout.addView(textView3, tye.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, tye.d(-1, -1.0f, es7.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new wb9(view);
    }
}
