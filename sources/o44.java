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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o44 extends be9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ w44 w;

    public o44(w44 w44Var, Context context) {
        this.w = w44Var;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.a instanceof ce9;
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
        w44 w44Var = this.w;
        ArrayList arrayList = w44Var.e1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = w44Var.H1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = w44Var.G1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = w44Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = ul.q.x;
            }
            this.d = measuredWidth / ul.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = w44Var.F1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? w44Var.J1 : "recent".equals(obj2) ? w44Var.G1 : w44Var.H1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = w44Var.F1;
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
        w44 w44Var;
        HashMap hashMap;
        int i3;
        w44 w44Var2 = this.w;
        int i4 = w44Var2.d1;
        if (w44Var2.T2) {
            return;
        }
        int measuredWidth = w44Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = ul.q.x;
        }
        int M = measuredWidth / ul.M(72.0f);
        this.d = M;
        w44Var2.F0.x1(M);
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
        ArrayList arrayList2 = w44Var2.e1;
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
                w44Var = w44Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    yw6 d0 = yw6.d0(i4);
                    SharedPreferences sharedPreferences = qh7.s1(i4).b4;
                    ArrayList arrayList3 = d0.t0[i5];
                    if (w44Var2.n1.isEmpty()) {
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
                            w44Var = w44Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    w44Var = w44Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = w44Var2.l1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = w44Var2.k1;
                        if (!arrayList.isEmpty() && !w44Var2.S2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !w44Var2.S2) {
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
                            if (i == w44Var2.f1) {
                                w44Var2.g1 = this.s;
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
                                    w44Var = w44Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                w44Var = w44Var2;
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
                            w44Var = w44Var2;
                        }
                        w44Var = w44Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == w44Var2.f1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    w44Var = w44Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            w44Var2 = w44Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // ie9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // ie9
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

    @Override // ie9
    public final void f() {
        G();
        super.f();
    }

    @Override // ie9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        w44 w44Var = this.w;
        int i2 = w44Var.d1;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            nab nabVar = (nab) view;
            nabVar.d(document, null, this.n.get(i), null, false, false);
            nabVar.setRecent(w44Var.k1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            b54 b54Var = (b54) view;
            if (i != this.s) {
                b54Var.setHeight(ul.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                b54Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? w44Var.k1 : w44Var.l1;
            }
            if (arrayList == null) {
                b54Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                b54Var.setHeight(ul.M(8.0f));
                return;
            } else {
                int height = w44Var.h.getHeight() - (ul.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                b54Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((hbb) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((kbb) view).b(fg6.M0(yw6.d0(i2).s0 ? 2131750790 : 2131750791, null), R.drawable.msg_close, fg6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        kbb kbbVar = (kbb) view;
        kbbVar.setHeaderOnClick(null);
        if (i == w44Var.g1) {
            int i5 = (w44Var.h1 && w44Var.i1 == null) ? 0 : w44Var.i1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            TLRPC.Chat M0 = w44Var.K1 != null ? qh7.s1(i2).M0(Long.valueOf(w44Var.K1.id)) : null;
            kbbVar.a(i5, fg6.a0("CurrentGroupStickers", null, 2131751652, M0 != null ? M0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                kbbVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !w44Var.S2) {
                    kbbVar.setEdit(new View.OnClickListener(this) { // from class: m44
                        public final /* synthetic */ o44 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            o44 o44Var = this.b;
                            switch (b2) {
                                case 0:
                                    o44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    o44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                kbbVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: m44
                    public final /* synthetic */ o44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        o44 o44Var = this.b;
                        switch (b2) {
                            case 0:
                                o44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                o44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == w44Var.k1) {
            kbbVar.b(fg6.M0(2131746039, null), R.drawable.msg_close, fg6.M0(2131752021, null), 0, 0);
        } else if (obj2 == w44Var.l1) {
            kbbVar.a(0, fg6.M0(2131750799, null));
        } else if (obj2 == w44Var.m1) {
            kbbVar.a(0, fg6.M0(2131746624, null));
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        w44 w44Var = this.w;
        nvb nvbVar = w44Var.a2;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new n44(context, z ? 1 : 0, nvbVar, b);
                break;
            case 1:
                view = new b54(context);
                break;
            case 2:
                kbb kbbVar = new kbb(this.c, false, false, w44Var.a2, w44Var.j2);
                kbbVar.setOnIconClickListener(new og3(this, kbbVar, (byte) 10));
                view = kbbVar;
                break;
            case 3:
                hbb hbbVar = new hbb(context);
                hbbVar.setOrientation(1);
                TextView textView = new TextView(context);
                qwb.X(textView, svb.Of, null);
                gu2.q(14.0f, 1, 2131749143, textView, null);
                hbbVar.addView(textView, n0f.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                hbbVar.a = textView2;
                textView2.setPadding(ul.M(17.0f), 0, ul.M(17.0f), 0);
                textView2.setGravity(17);
                xg4.w(textView2, svb.Hi, null, 1, 14.0f);
                textView2.setBackground(jvb.f(svb.Di, 4.0f));
                textView2.setText(fg6.M0(2131752074, null).toUpperCase());
                hbbVar.addView(textView2, n0f.t(-2, 28, 51, 17, 10, 14, 8));
                hbbVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: l44
                    public final /* synthetic */ o44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        o44 o44Var = this.b;
                        switch (b3) {
                            case 0:
                                w44 w44Var2 = o44Var.w;
                                x34 x34Var = w44Var2.u1;
                                if (x34Var != null) {
                                    x34Var.y(w44Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                w44 w44Var3 = o44Var.w;
                                int i2 = w44Var3.d1;
                                ArrayList arrayList = yw6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    qh7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    o44 o44Var2 = w44Var3.z0;
                                    if (o44Var2 != null) {
                                        o44Var2.q(1, 2);
                                    }
                                    w44Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = o44Var.w.Z1;
                                if (eVar instanceof gw1) {
                                    ((gw1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                hbbVar.setLayoutParams(new qe9(-1, -2));
                view = hbbVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new qe9(-1, w44Var.c1));
                view = view2;
                break;
            case 5:
                kbb kbbVar2 = new kbb(this.c, false, false, w44Var.a2, w44Var.j2);
                kbbVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: l44
                    public final /* synthetic */ o44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b3 = b2;
                        o44 o44Var = this.b;
                        switch (b3) {
                            case 0:
                                w44 w44Var2 = o44Var.w;
                                x34 x34Var = w44Var2.u1;
                                if (x34Var != null) {
                                    x34Var.y(w44Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                w44 w44Var3 = o44Var.w;
                                int i2 = w44Var3.d1;
                                ArrayList arrayList = yw6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    qh7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    o44 o44Var2 = w44Var3.z0;
                                    if (o44Var2 != null) {
                                        o44Var2.q(1, 2);
                                    }
                                    w44Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = o44Var.w.Z1;
                                if (eVar instanceof gw1) {
                                    ((gw1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = kbbVar2;
                break;
            case 6:
                u44 u44Var = new u44(w44Var, false);
                w44Var.G0 = u44Var;
                xu xuVar = new xu(w44Var, context, u44Var);
                xuVar.setPadding(ul.M(8.0f), ul.M(4.0f), ul.M(8.0f), 0);
                xuVar.setClipToPadding(false);
                xuVar.i(new hs1((byte) 3));
                xuVar.setOnItemClickListener(new u(this, (byte) 25));
                xuVar.setLayoutParams(new qe9(-1, ul.M(52.0f)));
                view = xuVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = ul.M(13.0f);
                int i2 = svb.Ef;
                ShapeDrawable b0 = svb.b0(M, svb.r1(0.12f, w44Var.y(i2)));
                mwb K = qwb.K(0.12f, i2);
                linearLayout.setBackground(b0);
                qwb.j(linearLayout, b0, K, null, nvbVar);
                b7f.b(linearLayout, 0.1f, 1.5f);
                final byte b3 = 2;
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: l44
                    public final /* synthetic */ o44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b32 = b3;
                        o44 o44Var = this.b;
                        switch (b32) {
                            case 0:
                                w44 w44Var2 = o44Var.w;
                                x34 x34Var = w44Var2.u1;
                                if (x34Var != null) {
                                    x34Var.y(w44Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                w44 w44Var3 = o44Var.w;
                                int i22 = w44Var3.d1;
                                ArrayList arrayList = yw6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    qh7.s1(i22).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    o44 o44Var2 = w44Var3.z0;
                                    if (o44Var2 != null) {
                                        o44Var2.q(1, 2);
                                    }
                                    w44Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = o44Var.w.Z1;
                                if (eVar instanceof gw1) {
                                    ((gw1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                qwb.s(imageView, i2, nvbVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, n0f.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                xg4.w(textView3, i2, nvbVar, 1, 11.0f);
                textView3.setText(fg6.M0(2131751711, null));
                linearLayout.addView(textView3, n0f.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, n0f.d(-1, -1.0f, yt7.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new md9(view);
    }
}
