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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s24 extends qa9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ a34 w;

    public s24(a34 a34Var, Context context) {
        this.w = a34Var;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.a instanceof ra9;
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
        a34 a34Var = this.w;
        ArrayList arrayList = a34Var.e1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = a34Var.H1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = a34Var.G1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = a34Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = hl.q.x;
            }
            this.d = measuredWidth / hl.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = a34Var.F1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? a34Var.J1 : "recent".equals(obj2) ? a34Var.G1 : a34Var.H1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = a34Var.F1;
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
        a34 a34Var;
        HashMap hashMap;
        int i3;
        a34 a34Var2 = this.w;
        int i4 = a34Var2.d1;
        if (a34Var2.T2) {
            return;
        }
        int measuredWidth = a34Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = hl.q.x;
        }
        int M = measuredWidth / hl.M(72.0f);
        this.d = M;
        a34Var2.F0.x1(M);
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
        ArrayList arrayList2 = a34Var2.e1;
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
                a34Var = a34Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    qu6 d0 = qu6.d0(i4);
                    SharedPreferences sharedPreferences = ef7.s1(i4).Z3;
                    ArrayList arrayList3 = d0.t0[i5];
                    if (a34Var2.n1.isEmpty()) {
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
                            a34Var = a34Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    a34Var = a34Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = a34Var2.l1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = a34Var2.k1;
                        if (!arrayList.isEmpty() && !a34Var2.S2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !a34Var2.S2) {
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
                            if (i == a34Var2.f1) {
                                a34Var2.g1 = this.s;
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
                                    a34Var = a34Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                a34Var = a34Var2;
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
                            a34Var = a34Var2;
                        }
                        a34Var = a34Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == a34Var2.f1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    a34Var = a34Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            a34Var2 = a34Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // xa9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // xa9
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

    @Override // xa9
    public final void f() {
        G();
        super.f();
    }

    @Override // xa9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        a34 a34Var = this.w;
        int i2 = a34Var.d1;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            s6b s6bVar = (s6b) view;
            s6bVar.d(document, null, this.n.get(i), null, false, false);
            s6bVar.setRecent(a34Var.k1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            f34 f34Var = (f34) view;
            if (i != this.s) {
                f34Var.setHeight(hl.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                f34Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? a34Var.k1 : a34Var.l1;
            }
            if (arrayList == null) {
                f34Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                f34Var.setHeight(hl.M(8.0f));
                return;
            } else {
                int height = a34Var.h.getHeight() - (hl.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                f34Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((m7b) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((p7b) view).b(xd6.M0(qu6.d0(i2).s0 ? 2131750789 : 2131750790, null), R.drawable.msg_close, xd6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        p7b p7bVar = (p7b) view;
        p7bVar.setHeaderOnClick(null);
        if (i == a34Var.g1) {
            int i5 = (a34Var.h1 && a34Var.i1 == null) ? 0 : a34Var.i1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            TLRPC.Chat M0 = a34Var.K1 != null ? ef7.s1(i2).M0(Long.valueOf(a34Var.K1.id)) : null;
            p7bVar.a(i5, xd6.a0("CurrentGroupStickers", null, 2131751651, M0 != null ? M0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                p7bVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !a34Var.S2) {
                    p7bVar.setEdit(new View.OnClickListener(this) { // from class: q24
                        public final /* synthetic */ s24 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            s24 s24Var = this.b;
                            switch (b2) {
                                case 0:
                                    s24Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    s24Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                p7bVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: q24
                    public final /* synthetic */ s24 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        s24 s24Var = this.b;
                        switch (b2) {
                            case 0:
                                s24Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                s24Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == a34Var.k1) {
            p7bVar.b(xd6.M0(2131746083, null), R.drawable.msg_close, xd6.M0(2131752020, null), 0, 0);
        } else if (obj2 == a34Var.l1) {
            p7bVar.a(0, xd6.M0(2131750798, null));
        } else if (obj2 == a34Var.m1) {
            p7bVar.a(0, xd6.M0(2131746668, null));
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        a34 a34Var = this.w;
        trb trbVar = a34Var.a2;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new r24(context, z ? 1 : 0, trbVar, b);
                break;
            case 1:
                view = new f34(context);
                break;
            case 2:
                p7b p7bVar = new p7b(this.c, false, false, a34Var.a2, a34Var.j2);
                p7bVar.setOnIconClickListener(new ve3(this, p7bVar, (byte) 10));
                view = p7bVar;
                break;
            case 3:
                m7b m7bVar = new m7b(context);
                m7bVar.setOrientation(1);
                TextView textView = new TextView(context);
                vsb.X(textView, xrb.Of, null);
                ls2.q(14.0f, 1, 2131749142, textView, null);
                m7bVar.addView(textView, rwe.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                m7bVar.a = textView2;
                textView2.setPadding(hl.M(17.0f), 0, hl.M(17.0f), 0);
                textView2.setGravity(17);
                se4.x(textView2, xrb.Ji, null, 1, 14.0f);
                textView2.setBackground(prb.f(xrb.Fi, 4.0f));
                textView2.setText(xd6.M0(2131752073, null).toUpperCase());
                m7bVar.addView(textView2, rwe.t(-2, 28, 51, 17, 10, 14, 8));
                m7bVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: p24
                    public final /* synthetic */ s24 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        s24 s24Var = this.b;
                        switch (b3) {
                            case 0:
                                a34 a34Var2 = s24Var.w;
                                b24 b24Var = a34Var2.u1;
                                if (b24Var != null) {
                                    b24Var.y(a34Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                a34 a34Var3 = s24Var.w;
                                int i2 = a34Var3.d1;
                                ArrayList arrayList = qu6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ef7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    s24 s24Var2 = a34Var3.z0;
                                    if (s24Var2 != null) {
                                        s24Var2.q(1, 2);
                                    }
                                    a34Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = s24Var.w.Z1;
                                if (eVar instanceof cv1) {
                                    ((cv1) eVar).ma();
                                    break;
                                }
                                break;
                        }
                    }
                });
                m7bVar.setLayoutParams(new gb9(-1, -2));
                view = m7bVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new gb9(-1, a34Var.c1));
                view = view2;
                break;
            case 5:
                p7b p7bVar2 = new p7b(this.c, false, false, a34Var.a2, a34Var.j2);
                p7bVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: p24
                    public final /* synthetic */ s24 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b3 = b2;
                        s24 s24Var = this.b;
                        switch (b3) {
                            case 0:
                                a34 a34Var2 = s24Var.w;
                                b24 b24Var = a34Var2.u1;
                                if (b24Var != null) {
                                    b24Var.y(a34Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                a34 a34Var3 = s24Var.w;
                                int i2 = a34Var3.d1;
                                ArrayList arrayList = qu6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ef7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    s24 s24Var2 = a34Var3.z0;
                                    if (s24Var2 != null) {
                                        s24Var2.q(1, 2);
                                    }
                                    a34Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = s24Var.w.Z1;
                                if (eVar instanceof cv1) {
                                    ((cv1) eVar).ma();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = p7bVar2;
                break;
            case 6:
                y24 y24Var = new y24(a34Var, false);
                a34Var.G0 = y24Var;
                fu fuVar = new fu(a34Var, context, y24Var);
                fuVar.setPadding(hl.M(8.0f), hl.M(4.0f), hl.M(8.0f), 0);
                fuVar.setClipToPadding(false);
                fuVar.i(new dr1((byte) 3));
                fuVar.setOnItemClickListener(new u(this, (byte) 25));
                fuVar.setLayoutParams(new gb9(-1, hl.M(52.0f)));
                view = fuVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = hl.M(13.0f);
                int i2 = xrb.Ef;
                ShapeDrawable b0 = xrb.b0(M, xrb.p1(0.12f, a34Var.x(i2)));
                rsb K = vsb.K(0.12f, i2);
                linearLayout.setBackground(b0);
                vsb.j(linearLayout, b0, K, null, trbVar);
                c3f.b(linearLayout, 0.1f, 1.5f);
                final byte b3 = 2;
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: p24
                    public final /* synthetic */ s24 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b32 = b3;
                        s24 s24Var = this.b;
                        switch (b32) {
                            case 0:
                                a34 a34Var2 = s24Var.w;
                                b24 b24Var = a34Var2.u1;
                                if (b24Var != null) {
                                    b24Var.y(a34Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                a34 a34Var3 = s24Var.w;
                                int i22 = a34Var3.d1;
                                ArrayList arrayList = qu6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    ef7.s1(i22).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    s24 s24Var2 = a34Var3.z0;
                                    if (s24Var2 != null) {
                                        s24Var2.q(1, 2);
                                    }
                                    a34Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = s24Var.w.Z1;
                                if (eVar instanceof cv1) {
                                    ((cv1) eVar).ma();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                vsb.s(imageView, i2, trbVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, rwe.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                se4.x(textView3, i2, trbVar, 1, 11.0f);
                textView3.setText(xd6.M0(2131751710, null));
                linearLayout.addView(textView3, rwe.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, rwe.d(-1, -1.0f, lq7.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new ba9(view);
    }
}
