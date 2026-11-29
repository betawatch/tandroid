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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l34 extends t99 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ t34 w;

    public l34(t34 t34Var, Context context) {
        this.w = t34Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.a instanceof u99;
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
        t34 t34Var = this.w;
        ArrayList arrayList = t34Var.e1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = t34Var.H1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = t34Var.G1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = t34Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = hm.q.x;
            }
            this.d = measuredWidth / hm.L(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = t34Var.F1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? t34Var.J1 : "recent".equals(obj2) ? t34Var.G1 : t34Var.H1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = t34Var.F1;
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
        t34 t34Var;
        HashMap hashMap;
        int i3;
        t34 t34Var2 = this.w;
        int i4 = t34Var2.d1;
        if (t34Var2.T2) {
            return;
        }
        int measuredWidth = t34Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = hm.q.x;
        }
        int L = measuredWidth / hm.L(72.0f);
        this.d = L;
        t34Var2.F0.x1(L);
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
        ArrayList arrayList2 = t34Var2.e1;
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
                t34Var = t34Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    iu6 d0 = iu6.d0(i4);
                    SharedPreferences sharedPreferences = ye7.t1(i4).Z3;
                    ArrayList arrayList3 = d0.t0[i5];
                    if (t34Var2.n1.isEmpty()) {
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
                            t34Var = t34Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    t34Var = t34Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = t34Var2.l1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = t34Var2.k1;
                        if (!arrayList.isEmpty() && !t34Var2.S2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !t34Var2.S2) {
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
                            if (i == t34Var2.f1) {
                                t34Var2.g1 = this.s;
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
                                    t34Var = t34Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                t34Var = t34Var2;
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
                            t34Var = t34Var2;
                        }
                        t34Var = t34Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == t34Var2.f1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    t34Var = t34Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            t34Var2 = t34Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // aa9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // aa9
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

    @Override // aa9
    public final void f() {
        G();
        super.f();
    }

    @Override // aa9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        t34 t34Var = this.w;
        int i2 = t34Var.d1;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            t5b t5bVar = (t5b) view;
            t5bVar.d(document, null, this.n.get(i), null, false, false);
            t5bVar.setRecent(t34Var.k1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            y34 y34Var = (y34) view;
            if (i != this.s) {
                y34Var.setHeight(hm.L(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                y34Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? t34Var.k1 : t34Var.l1;
            }
            if (arrayList == null) {
                y34Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                y34Var.setHeight(hm.L(8.0f));
                return;
            } else {
                int height = t34Var.h.getHeight() - (hm.L(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                y34Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((n6b) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((q6b) view).b(nd6.M0(iu6.d0(i2).s0 ? 2131750765 : 2131750766, null), R.drawable.msg_close, nd6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        q6b q6bVar = (q6b) view;
        q6bVar.setHeaderOnClick(null);
        if (i == t34Var.g1) {
            int i5 = (t34Var.h1 && t34Var.i1 == null) ? 0 : t34Var.i1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            TLRPC.Chat N0 = t34Var.K1 != null ? ye7.t1(i2).N0(Long.valueOf(t34Var.K1.id)) : null;
            q6bVar.a(i5, nd6.a0("CurrentGroupStickers", null, 2131751627, N0 != null ? N0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                q6bVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !t34Var.S2) {
                    q6bVar.setEdit(new View.OnClickListener(this) { // from class: j34
                        public final /* synthetic */ l34 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            l34 l34Var = this.b;
                            switch (b2) {
                                case 0:
                                    l34Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    l34Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                q6bVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: j34
                    public final /* synthetic */ l34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        l34 l34Var = this.b;
                        switch (b2) {
                            case 0:
                                l34Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                l34Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == t34Var.k1) {
            q6bVar.b(nd6.M0(2131746059, null), R.drawable.msg_close, nd6.M0(2131751996, null), 0, 0);
        } else if (obj2 == t34Var.l1) {
            q6bVar.a(0, nd6.M0(2131750774, null));
        } else if (obj2 == t34Var.m1) {
            q6bVar.a(0, nd6.M0(2131746644, null));
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        t34 t34Var = this.w;
        wqb wqbVar = t34Var.a2;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new k34(context, z ? 1 : 0, wqbVar, b);
                break;
            case 1:
                view = new y34(context);
                break;
            case 2:
                q6b q6bVar = new q6b(this.c, false, false, t34Var.a2, t34Var.j2);
                q6bVar.setOnIconClickListener(new sf3(this, q6bVar, (byte) 10));
                view = q6bVar;
                break;
            case 3:
                n6b n6bVar = new n6b(context);
                n6bVar.setOrientation(1);
                TextView textView = new TextView(context);
                asb.X(textView, brb.Of, null);
                ht2.r(14.0f, 1, 2131749118, textView, null);
                n6bVar.addView(textView, dve.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                n6bVar.a = textView2;
                textView2.setPadding(hm.L(17.0f), 0, hm.L(17.0f), 0);
                textView2.setGravity(17);
                te4.w(textView2, brb.Ji, null, 1, 14.0f);
                textView2.setBackground(sqb.f(brb.Fi, 4.0f));
                textView2.setText(nd6.M0(2131752049, null).toUpperCase());
                n6bVar.addView(textView2, dve.t(-2, 28, 51, 17, 10, 14, 8));
                n6bVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: i34
                    public final /* synthetic */ l34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        l34 l34Var = this.b;
                        switch (b3) {
                            case 0:
                                t34 t34Var2 = l34Var.w;
                                u24 u24Var = t34Var2.u1;
                                if (u24Var != null) {
                                    u24Var.y(t34Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                t34 t34Var3 = l34Var.w;
                                int i2 = t34Var3.d1;
                                ArrayList arrayList = iu6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ye7.t1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    l34 l34Var2 = t34Var3.z0;
                                    if (l34Var2 != null) {
                                        l34Var2.q(1, 2);
                                    }
                                    t34Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = l34Var.w.Z1;
                                if (eVar instanceof zv1) {
                                    ((zv1) eVar).oa();
                                    break;
                                }
                                break;
                        }
                    }
                });
                n6bVar.setLayoutParams(new ja9(-1, -2));
                view = n6bVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new ja9(-1, t34Var.c1));
                view = view2;
                break;
            case 5:
                q6b q6bVar2 = new q6b(this.c, false, false, t34Var.a2, t34Var.j2);
                q6bVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: i34
                    public final /* synthetic */ l34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b3 = b2;
                        l34 l34Var = this.b;
                        switch (b3) {
                            case 0:
                                t34 t34Var2 = l34Var.w;
                                u24 u24Var = t34Var2.u1;
                                if (u24Var != null) {
                                    u24Var.y(t34Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                t34 t34Var3 = l34Var.w;
                                int i2 = t34Var3.d1;
                                ArrayList arrayList = iu6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ye7.t1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    l34 l34Var2 = t34Var3.z0;
                                    if (l34Var2 != null) {
                                        l34Var2.q(1, 2);
                                    }
                                    t34Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = l34Var.w.Z1;
                                if (eVar instanceof zv1) {
                                    ((zv1) eVar).oa();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = q6bVar2;
                break;
            case 6:
                r34 r34Var = new r34(t34Var, false);
                t34Var.G0 = r34Var;
                fv fvVar = new fv(t34Var, context, r34Var);
                fvVar.setPadding(hm.L(8.0f), hm.L(4.0f), hm.L(8.0f), 0);
                fvVar.setClipToPadding(false);
                fvVar.i(new bs1((byte) 3));
                fvVar.setOnItemClickListener(new u(this, (byte) 26));
                fvVar.setLayoutParams(new ja9(-1, hm.L(52.0f)));
                view = fvVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int L = hm.L(13.0f);
                int i2 = brb.Ef;
                ShapeDrawable b0 = brb.b0(L, brb.p1(0.12f, t34Var.x(i2)));
                wrb K = asb.K(0.12f, i2);
                linearLayout.setBackground(b0);
                asb.j(linearLayout, b0, K, null, wqbVar);
                s1f.b(linearLayout, 0.1f, 1.5f);
                final byte b3 = 2;
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: i34
                    public final /* synthetic */ l34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b32 = b3;
                        l34 l34Var = this.b;
                        switch (b32) {
                            case 0:
                                t34 t34Var2 = l34Var.w;
                                u24 u24Var = t34Var2.u1;
                                if (u24Var != null) {
                                    u24Var.y(t34Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                t34 t34Var3 = l34Var.w;
                                int i22 = t34Var3.d1;
                                ArrayList arrayList = iu6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ye7.t1(i22).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    l34 l34Var2 = t34Var3.z0;
                                    if (l34Var2 != null) {
                                        l34Var2.q(1, 2);
                                    }
                                    t34Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = l34Var.w.Z1;
                                if (eVar instanceof zv1) {
                                    ((zv1) eVar).oa();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                asb.s(imageView, i2, wqbVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, dve.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                te4.w(textView3, i2, wqbVar, 1, 11.0f);
                textView3.setText(nd6.M0(2131751686, null));
                linearLayout.addView(textView3, dve.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, dve.d(-1, -1.0f, op7.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new e99(view);
    }
}
