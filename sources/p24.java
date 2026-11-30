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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p24 extends k99 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ x24 w;

    public p24(x24 x24Var, Context context) {
        this.w = x24Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.a instanceof l99;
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
        x24 x24Var = this.w;
        ArrayList arrayList = x24Var.e1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = x24Var.H1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = x24Var.G1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = x24Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = gl.q.x;
            }
            this.d = measuredWidth / gl.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = x24Var.F1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? x24Var.J1 : "recent".equals(obj2) ? x24Var.G1 : x24Var.H1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = x24Var.F1;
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
        x24 x24Var;
        HashMap hashMap;
        int i3;
        x24 x24Var2 = this.w;
        int i4 = x24Var2.d1;
        if (x24Var2.T2) {
            return;
        }
        int measuredWidth = x24Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = gl.q.x;
        }
        int M = measuredWidth / gl.M(72.0f);
        this.d = M;
        x24Var2.F0.x1(M);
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
        ArrayList arrayList2 = x24Var2.e1;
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
                x24Var = x24Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    ot6 d0 = ot6.d0(i4);
                    SharedPreferences sharedPreferences = ce7.s1(i4).Z3;
                    ArrayList arrayList3 = d0.t0[i5];
                    if (x24Var2.n1.isEmpty()) {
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
                            x24Var = x24Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    x24Var = x24Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = x24Var2.l1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = x24Var2.k1;
                        if (!arrayList.isEmpty() && !x24Var2.S2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !x24Var2.S2) {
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
                            if (i == x24Var2.f1) {
                                x24Var2.g1 = this.s;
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
                                    x24Var = x24Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                x24Var = x24Var2;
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
                            x24Var = x24Var2;
                        }
                        x24Var = x24Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == x24Var2.f1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    x24Var = x24Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            x24Var2 = x24Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // r99
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // r99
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

    @Override // r99
    public final void f() {
        G();
        super.f();
    }

    @Override // r99
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r99
    public final void t(na9 na9Var, int i) {
        x24 x24Var = this.w;
        int i2 = x24Var.d1;
        int i3 = na9Var.f;
        View view = na9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            m5b m5bVar = (m5b) view;
            m5bVar.d(document, null, this.n.get(i), null, false, false);
            m5bVar.setRecent(x24Var.k1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            c34 c34Var = (c34) view;
            if (i != this.s) {
                c34Var.setHeight(gl.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                c34Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? x24Var.k1 : x24Var.l1;
            }
            if (arrayList == null) {
                c34Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                c34Var.setHeight(gl.M(8.0f));
                return;
            } else {
                int height = x24Var.h.getHeight() - (gl.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                c34Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((g6b) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((j6b) view).b(sc6.M0(ot6.d0(i2).s0 ? 2131750789 : 2131750790, null), R.drawable.msg_close, sc6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        j6b j6bVar = (j6b) view;
        j6bVar.setHeaderOnClick(null);
        if (i == x24Var.g1) {
            int i5 = (x24Var.h1 && x24Var.i1 == null) ? 0 : x24Var.i1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            TLRPC.Chat M0 = x24Var.K1 != null ? ce7.s1(i2).M0(Long.valueOf(x24Var.K1.id)) : null;
            j6bVar.a(i5, sc6.a0("CurrentGroupStickers", null, 2131751651, M0 != null ? M0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                j6bVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !x24Var.S2) {
                    j6bVar.setEdit(new View.OnClickListener(this) { // from class: n24
                        public final /* synthetic */ p24 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            p24 p24Var = this.b;
                            switch (b2) {
                                case 0:
                                    p24Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    p24Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                j6bVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: n24
                    public final /* synthetic */ p24 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        p24 p24Var = this.b;
                        switch (b2) {
                            case 0:
                                p24Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                p24Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == x24Var.k1) {
            j6bVar.b(sc6.M0(2131746083, null), R.drawable.msg_close, sc6.M0(2131752020, null), 0, 0);
        } else if (obj2 == x24Var.l1) {
            j6bVar.a(0, sc6.M0(2131750798, null));
        } else if (obj2 == x24Var.m1) {
            j6bVar.a(0, sc6.M0(2131746668, null));
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        x24 x24Var = this.w;
        kqb kqbVar = x24Var.a2;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new o24(context, z ? 1 : 0, kqbVar, b);
                break;
            case 1:
                view = new c34(context);
                break;
            case 2:
                j6b j6bVar = new j6b(this.c, false, false, x24Var.a2, x24Var.j2);
                j6bVar.setOnIconClickListener(new se3(this, j6bVar, (byte) 10));
                view = j6bVar;
                break;
            case 3:
                g6b g6bVar = new g6b(context);
                g6bVar.setOrientation(1);
                TextView textView = new TextView(context);
                nrb.X(textView, pqb.Of, null);
                ks2.r(14.0f, 1, 2131749142, textView, null);
                g6bVar.addView(textView, que.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                g6bVar.a = textView2;
                textView2.setPadding(gl.M(17.0f), 0, gl.M(17.0f), 0);
                textView2.setGravity(17);
                me4.w(textView2, pqb.Ji, null, 1, 14.0f);
                textView2.setBackground(gqb.f(pqb.Fi, 4.0f));
                textView2.setText(sc6.M0(2131752073, null).toUpperCase());
                g6bVar.addView(textView2, que.t(-2, 28, 51, 17, 10, 14, 8));
                g6bVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: m24
                    public final /* synthetic */ p24 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        p24 p24Var = this.b;
                        switch (b3) {
                            case 0:
                                x24 x24Var2 = p24Var.w;
                                y14 y14Var = x24Var2.u1;
                                if (y14Var != null) {
                                    y14Var.y(x24Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                x24 x24Var3 = p24Var.w;
                                int i2 = x24Var3.d1;
                                ArrayList arrayList = ot6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ce7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    p24 p24Var2 = x24Var3.z0;
                                    if (p24Var2 != null) {
                                        p24Var2.q(1, 2);
                                    }
                                    x24Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = p24Var.w.Z1;
                                if (eVar instanceof cv1) {
                                    ((cv1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                g6bVar.setLayoutParams(new z99(-1, -2));
                view = g6bVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new z99(-1, x24Var.c1));
                view = view2;
                break;
            case 5:
                j6b j6bVar2 = new j6b(this.c, false, false, x24Var.a2, x24Var.j2);
                j6bVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: m24
                    public final /* synthetic */ p24 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b3 = b2;
                        p24 p24Var = this.b;
                        switch (b3) {
                            case 0:
                                x24 x24Var2 = p24Var.w;
                                y14 y14Var = x24Var2.u1;
                                if (y14Var != null) {
                                    y14Var.y(x24Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                x24 x24Var3 = p24Var.w;
                                int i2 = x24Var3.d1;
                                ArrayList arrayList = ot6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ce7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    p24 p24Var2 = x24Var3.z0;
                                    if (p24Var2 != null) {
                                        p24Var2.q(1, 2);
                                    }
                                    x24Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = p24Var.w.Z1;
                                if (eVar instanceof cv1) {
                                    ((cv1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = j6bVar2;
                break;
            case 6:
                v24 v24Var = new v24(x24Var, false);
                x24Var.G0 = v24Var;
                fu fuVar = new fu(x24Var, context, v24Var);
                fuVar.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
                fuVar.setClipToPadding(false);
                fuVar.i(new dr1((byte) 3));
                fuVar.setOnItemClickListener(new u(this, (byte) 25));
                fuVar.setLayoutParams(new z99(-1, gl.M(52.0f)));
                view = fuVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = gl.M(13.0f);
                int i2 = pqb.Ef;
                ShapeDrawable b0 = pqb.b0(M, pqb.p1(0.12f, x24Var.y(i2)));
                jrb K = nrb.K(0.12f, i2);
                linearLayout.setBackground(b0);
                nrb.j(linearLayout, b0, K, null, kqbVar);
                g1f.b(linearLayout, 0.1f, 1.5f);
                final byte b3 = 2;
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: m24
                    public final /* synthetic */ p24 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b32 = b3;
                        p24 p24Var = this.b;
                        switch (b32) {
                            case 0:
                                x24 x24Var2 = p24Var.w;
                                y14 y14Var = x24Var2.u1;
                                if (y14Var != null) {
                                    y14Var.y(x24Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                x24 x24Var3 = p24Var.w;
                                int i22 = x24Var3.d1;
                                ArrayList arrayList = ot6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ce7.s1(i22).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    p24 p24Var2 = x24Var3.z0;
                                    if (p24Var2 != null) {
                                        p24Var2.q(1, 2);
                                    }
                                    x24Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = p24Var.w.Z1;
                                if (eVar instanceof cv1) {
                                    ((cv1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, que.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                me4.w(textView3, i2, kqbVar, 1, 11.0f);
                textView3.setText(sc6.M0(2131751710, null));
                linearLayout.addView(textView3, que.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, que.d(-1, -1.0f, ep7.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new v89(view);
    }
}
