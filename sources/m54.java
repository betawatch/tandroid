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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class m54 extends bh9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ u54 w;

    public m54(u54 u54Var, Context context) {
        this.w = u54Var;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.a instanceof ch9;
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
        u54 u54Var = this.w;
        ArrayList arrayList = u54Var.h1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = u54Var.K1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = u54Var.J1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = u54Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = nm.q.x;
            }
            this.d = measuredWidth / nm.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = u54Var.I1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? u54Var.M1 : "recent".equals(obj2) ? u54Var.J1 : u54Var.K1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = u54Var.I1;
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
        u54 u54Var;
        HashMap hashMap;
        int i3;
        u54 u54Var2 = this.w;
        int i4 = u54Var2.g1;
        if (u54Var2.V2) {
            return;
        }
        int measuredWidth = u54Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = nm.q.x;
        }
        int M = measuredWidth / nm.M(72.0f);
        this.d = M;
        u54Var2.I0.x1(M);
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
        ArrayList arrayList2 = u54Var2.h1;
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
                u54Var = u54Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    zz6 e0 = zz6.e0(i4);
                    SharedPreferences sharedPreferences = mk7.w1(i4).e4;
                    ArrayList arrayList3 = e0.w0[i5];
                    if (u54Var2.q1.isEmpty()) {
                        i = i8;
                    } else {
                        int i10 = i8;
                        if (sharedPreferences.getLong("featured_hidden", 0L) != ((juc) arrayList3.get(i5)).set.id) {
                            int i11 = this.s;
                            this.s = i11 + 1;
                            sparseArray2.put(i11, "trend1");
                            int i12 = this.s;
                            this.s = i12 + 1;
                            sparseArray2.put(i12, "trend2");
                            i7 += 2;
                            u54Var = u54Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    u54Var = u54Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = u54Var2.o1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = u54Var2.n1;
                        if (!arrayList.isEmpty() && !u54Var2.U2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !u54Var2.U2) {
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
                            if (i == u54Var2.i1) {
                                u54Var2.j1 = this.s;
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
                                    u54Var = u54Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                u54Var = u54Var2;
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
                            u54Var = u54Var2;
                        }
                        u54Var = u54Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == u54Var2.i1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    u54Var = u54Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            u54Var2 = u54Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // gh9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // gh9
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

    @Override // gh9
    public final void f() {
        G();
        super.f();
    }

    @Override // gh9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        u54 u54Var = this.w;
        int i2 = u54Var.g1;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            qcb qcbVar = (qcb) view;
            qcbVar.d(document, null, this.n.get(i), null, false, false);
            qcbVar.setRecent(u54Var.n1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            z54 z54Var = (z54) view;
            if (i != this.s) {
                z54Var.setHeight(nm.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                z54Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? u54Var.n1 : u54Var.o1;
            }
            if (arrayList == null) {
                z54Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                z54Var.setHeight(nm.M(8.0f));
                return;
            } else {
                int height = u54Var.h.getHeight() - (nm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                z54Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((ldb) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((odb) view).b(fj6.M0(zz6.e0(i2).v0 ? 2131750755 : 2131750756, null), R.drawable.msg_close, fj6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        odb odbVar = (odb) view;
        odbVar.setHeaderOnClick(null);
        if (i == u54Var.j1) {
            int i5 = (u54Var.k1 && u54Var.l1 == null) ? 0 : u54Var.l1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            bxb O0 = u54Var.N1 != null ? mk7.w1(i2).O0(Long.valueOf(u54Var.N1.id)) : null;
            odbVar.a(i5, fj6.a0("CurrentGroupStickers", null, 2131751617, O0 != null ? O0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                odbVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !u54Var.U2) {
                    odbVar.setEdit(new View.OnClickListener(this) { // from class: k54
                        public final /* synthetic */ m54 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            m54 m54Var = this.b;
                            switch (b2) {
                                case 0:
                                    m54Var.w.x1.l(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    m54Var.w.x1.l(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                odbVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: k54
                    public final /* synthetic */ m54 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        m54 m54Var = this.b;
                        switch (b2) {
                            case 0:
                                m54Var.w.x1.l(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                m54Var.w.x1.l(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == u54Var.n1) {
            odbVar.b(fj6.M0(2131745895, null), R.drawable.msg_close, fj6.M0(2131751986, null), 0, 0);
        } else if (obj2 == u54Var.o1) {
            odbVar.a(0, fj6.M0(2131750764, null));
        } else if (obj2 == u54Var.p1) {
            odbVar.a(0, fj6.M0(2131746480, null));
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        u54 u54Var = this.w;
        ule uleVar = u54Var.d2;
        final byte b = 2;
        final byte b2 = 0;
        final byte b3 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new l54(context, z ? 1 : 0, uleVar, b2);
                break;
            case 1:
                view = new z54(context);
                break;
            case 2:
                odb odbVar = new odb(this.c, false, false, u54Var.d2, u54Var.l2);
                odbVar.setOnIconClickListener(new vh3(this, odbVar, (byte) 10));
                view = odbVar;
                break;
            case 3:
                ldb ldbVar = new ldb(context);
                ldbVar.setOrientation(1);
                TextView textView = new TextView(context);
                ane.X(textView, yle.If, null);
                eu2.q(14.0f, 1, 2131749038, textView, null);
                ldbVar.addView(textView, euh.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                ldbVar.a = textView2;
                textView2.setPadding(nm.M(17.0f), 0, nm.M(17.0f), 0);
                textView2.setGravity(17);
                sh4.w(textView2, yle.Bi, null, 1, 14.0f);
                textView2.setBackground(qle.f(yle.xi, 4.0f));
                textView2.setText(fj6.M0(2131752039, null).toUpperCase());
                ldbVar.addView(textView2, euh.t(-2, 28, 51, 17, 10, 14, 8));
                ldbVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: j54
                    public final /* synthetic */ m54 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b4 = b2;
                        m54 m54Var = this.b;
                        switch (b4) {
                            case 0:
                                u54 u54Var2 = m54Var.w;
                                w44 w44Var = u54Var2.x1;
                                if (w44Var != null) {
                                    w44Var.x(u54Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                u54 u54Var3 = m54Var.w;
                                int i2 = u54Var3.g1;
                                ArrayList arrayList = zz6.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    mk7.w1(i2).e4.edit().putLong("featured_hidden", ((juc) arrayList.get(0)).set.id).commit();
                                    m54 m54Var2 = u54Var3.C0;
                                    if (m54Var2 != null) {
                                        m54Var2.q(1, 2);
                                    }
                                    u54Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = m54Var.w.c2;
                                if (eVar instanceof yv1) {
                                    ((yv1) eVar).ya();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ldbVar.setLayoutParams(new oh9(-1, -2));
                view = ldbVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new oh9(-1, u54Var.f1));
                view = view2;
                break;
            case 5:
                odb odbVar2 = new odb(this.c, false, false, u54Var.d2, u54Var.l2);
                odbVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: j54
                    public final /* synthetic */ m54 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b3;
                        m54 m54Var = this.b;
                        switch (b4) {
                            case 0:
                                u54 u54Var2 = m54Var.w;
                                w44 w44Var = u54Var2.x1;
                                if (w44Var != null) {
                                    w44Var.x(u54Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                u54 u54Var3 = m54Var.w;
                                int i2 = u54Var3.g1;
                                ArrayList arrayList = zz6.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    mk7.w1(i2).e4.edit().putLong("featured_hidden", ((juc) arrayList.get(0)).set.id).commit();
                                    m54 m54Var2 = u54Var3.C0;
                                    if (m54Var2 != null) {
                                        m54Var2.q(1, 2);
                                    }
                                    u54Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = m54Var.w.c2;
                                if (eVar instanceof yv1) {
                                    ((yv1) eVar).ya();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = odbVar2;
                break;
            case 6:
                s54 s54Var = new s54(u54Var, false);
                u54Var.J0 = s54Var;
                ov ovVar = new ov(u54Var, context, s54Var);
                ovVar.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), 0);
                ovVar.setClipToPadding(false);
                ovVar.i(new uj3(b));
                ovVar.setOnItemClickListener(new t(this, (byte) 26));
                ovVar.setLayoutParams(new oh9(-1, nm.M(52.0f)));
                view = ovVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = nm.M(13.0f);
                int i2 = yle.yf;
                ShapeDrawable Z = yle.Z(M, yle.q1(0.12f, u54Var.x(i2)));
                wme K = ane.K(0.12f, i2);
                linearLayout.setBackground(Z);
                ane.j(linearLayout, Z, K, null, uleVar);
                u0i.b(linearLayout, 0.1f, 1.5f);
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: j54
                    public final /* synthetic */ m54 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b;
                        m54 m54Var = this.b;
                        switch (b4) {
                            case 0:
                                u54 u54Var2 = m54Var.w;
                                w44 w44Var = u54Var2.x1;
                                if (w44Var != null) {
                                    w44Var.x(u54Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                u54 u54Var3 = m54Var.w;
                                int i22 = u54Var3.g1;
                                ArrayList arrayList = zz6.e0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    mk7.w1(i22).e4.edit().putLong("featured_hidden", ((juc) arrayList.get(0)).set.id).commit();
                                    m54 m54Var2 = u54Var3.C0;
                                    if (m54Var2 != null) {
                                        m54Var2.q(1, 2);
                                    }
                                    u54Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = m54Var.w.c2;
                                if (eVar instanceof yv1) {
                                    ((yv1) eVar).ya();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                ane.s(imageView, i2, uleVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, euh.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                sh4.w(textView3, i2, uleVar, 1, 11.0f);
                textView3.setText(fj6.M0(2131751676, null));
                linearLayout.addView(textView3, euh.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, euh.d(-1, -1.0f, ex7.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new mg9(view);
    }
}
