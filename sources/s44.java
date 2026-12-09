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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class s44 extends gf9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ a54 w;

    public s44(a54 a54Var, Context context) {
        this.w = a54Var;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.a instanceof hf9;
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
        a54 a54Var = this.w;
        ArrayList arrayList = a54Var.e1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = a54Var.H1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = a54Var.G1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = a54Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            this.d = measuredWidth / bm.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = a54Var.F1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? a54Var.J1 : "recent".equals(obj2) ? a54Var.G1 : a54Var.H1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = a54Var.F1;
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
        a54 a54Var;
        HashMap hashMap;
        int i3;
        a54 a54Var2 = this.w;
        int i4 = a54Var2.d1;
        if (a54Var2.T2) {
            return;
        }
        int measuredWidth = a54Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = bm.q.x;
        }
        int M = measuredWidth / bm.M(72.0f);
        this.d = M;
        a54Var2.F0.x1(M);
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
        ArrayList arrayList2 = a54Var2.e1;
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
                a54Var = a54Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    dy6 d0 = dy6.d0(i4);
                    SharedPreferences sharedPreferences = xi7.s1(i4).b4;
                    ArrayList arrayList3 = d0.t0[i5];
                    if (a54Var2.n1.isEmpty()) {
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
                            a54Var = a54Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    a54Var = a54Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = a54Var2.l1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = a54Var2.k1;
                        if (!arrayList.isEmpty() && !a54Var2.S2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !a54Var2.S2) {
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
                            if (i == a54Var2.f1) {
                                a54Var2.g1 = this.s;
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
                                    a54Var = a54Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                a54Var = a54Var2;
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
                            a54Var = a54Var2;
                        }
                        a54Var = a54Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == a54Var2.f1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    a54Var = a54Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            a54Var2 = a54Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // mf9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // mf9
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

    @Override // mf9
    public final void f() {
        G();
        super.f();
    }

    @Override // mf9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        a54 a54Var = this.w;
        int i2 = a54Var.d1;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            ibb ibbVar = (ibb) view;
            ibbVar.d(document, null, this.n.get(i), null, false, false);
            ibbVar.setRecent(a54Var.k1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            f54 f54Var = (f54) view;
            if (i != this.s) {
                f54Var.setHeight(bm.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                f54Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? a54Var.k1 : a54Var.l1;
            }
            if (arrayList == null) {
                f54Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                f54Var.setHeight(bm.M(8.0f));
                return;
            } else {
                int height = a54Var.h.getHeight() - (bm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                f54Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((ccb) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((fcb) view).b(kh6.M0(dy6.d0(i2).s0 ? 2131750790 : 2131750791, null), R.drawable.msg_close, kh6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        fcb fcbVar = (fcb) view;
        fcbVar.setHeaderOnClick(null);
        if (i == a54Var.g1) {
            int i5 = (a54Var.h1 && a54Var.i1 == null) ? 0 : a54Var.i1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            TLRPC.Chat M0 = a54Var.K1 != null ? xi7.s1(i2).M0(Long.valueOf(a54Var.K1.id)) : null;
            fcbVar.a(i5, kh6.a0("CurrentGroupStickers", null, 2131751652, M0 != null ? M0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                fcbVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !a54Var.S2) {
                    fcbVar.setEdit(new View.OnClickListener(this) { // from class: q44
                        public final /* synthetic */ s44 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            s44 s44Var = this.b;
                            switch (b2) {
                                case 0:
                                    s44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    s44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                fcbVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: q44
                    public final /* synthetic */ s44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        s44 s44Var = this.b;
                        switch (b2) {
                            case 0:
                                s44Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                s44Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == a54Var.k1) {
            fcbVar.b(kh6.M0(2131746030, null), R.drawable.msg_close, kh6.M0(2131752021, null), 0, 0);
        } else if (obj2 == a54Var.l1) {
            fcbVar.a(0, kh6.M0(2131750799, null));
        } else if (obj2 == a54Var.m1) {
            fcbVar.a(0, kh6.M0(2131746615, null));
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        a54 a54Var = this.w;
        iwb iwbVar = a54Var.a2;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new r44(context, z ? 1 : 0, iwbVar, b);
                break;
            case 1:
                view = new f54(context);
                break;
            case 2:
                fcb fcbVar = new fcb(this.c, false, false, a54Var.a2, a54Var.j2);
                fcbVar.setOnIconClickListener(new tg3(this, fcbVar, (byte) 10));
                view = fcbVar;
                break;
            case 3:
                ccb ccbVar = new ccb(context);
                ccbVar.setOrientation(1);
                TextView textView = new TextView(context);
                lxb.X(textView, nwb.Of, null);
                lu2.q(14.0f, 1, 2131749134, textView, null);
                ccbVar.addView(textView, k1f.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                ccbVar.a = textView2;
                textView2.setPadding(bm.M(17.0f), 0, bm.M(17.0f), 0);
                textView2.setGravity(17);
                bh4.w(textView2, nwb.Hi, null, 1, 14.0f);
                textView2.setBackground(ewb.f(nwb.Di, 4.0f));
                textView2.setText(kh6.M0(2131752074, null).toUpperCase());
                ccbVar.addView(textView2, k1f.t(-2, 28, 51, 17, 10, 14, 8));
                ccbVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: p44
                    public final /* synthetic */ s44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        s44 s44Var = this.b;
                        switch (b3) {
                            case 0:
                                a54 a54Var2 = s44Var.w;
                                b44 b44Var = a54Var2.u1;
                                if (b44Var != null) {
                                    b44Var.y(a54Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                a54 a54Var3 = s44Var.w;
                                int i2 = a54Var3.d1;
                                ArrayList arrayList = dy6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    xi7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    s44 s44Var2 = a54Var3.z0;
                                    if (s44Var2 != null) {
                                        s44Var2.q(1, 2);
                                    }
                                    a54Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = s44Var.w.Z1;
                                if (eVar instanceof kw1) {
                                    ((kw1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ccbVar.setLayoutParams(new uf9(-1, -2));
                view = ccbVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new uf9(-1, a54Var.c1));
                view = view2;
                break;
            case 5:
                fcb fcbVar2 = new fcb(this.c, false, false, a54Var.a2, a54Var.j2);
                fcbVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: p44
                    public final /* synthetic */ s44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b3 = b2;
                        s44 s44Var = this.b;
                        switch (b3) {
                            case 0:
                                a54 a54Var2 = s44Var.w;
                                b44 b44Var = a54Var2.u1;
                                if (b44Var != null) {
                                    b44Var.y(a54Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                a54 a54Var3 = s44Var.w;
                                int i2 = a54Var3.d1;
                                ArrayList arrayList = dy6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    xi7.s1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    s44 s44Var2 = a54Var3.z0;
                                    if (s44Var2 != null) {
                                        s44Var2.q(1, 2);
                                    }
                                    a54Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = s44Var.w.Z1;
                                if (eVar instanceof kw1) {
                                    ((kw1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = fcbVar2;
                break;
            case 6:
                y44 y44Var = new y44(a54Var, false);
                a54Var.G0 = y44Var;
                cv cvVar = new cv(a54Var, context, y44Var);
                cvVar.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                cvVar.setClipToPadding(false);
                cvVar.i(new ms1((byte) 3));
                cvVar.setOnItemClickListener(new u(this, (byte) 25));
                cvVar.setLayoutParams(new uf9(-1, bm.M(52.0f)));
                view = cvVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = bm.M(13.0f);
                int i2 = nwb.Ef;
                ShapeDrawable b0 = nwb.b0(M, nwb.r1(0.12f, a54Var.y(i2)));
                hxb K = lxb.K(0.12f, i2);
                linearLayout.setBackground(b0);
                lxb.j(linearLayout, b0, K, null, iwbVar);
                w7f.b(linearLayout, 0.1f, 1.5f);
                final byte b3 = 2;
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: p44
                    public final /* synthetic */ s44 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b32 = b3;
                        s44 s44Var = this.b;
                        switch (b32) {
                            case 0:
                                a54 a54Var2 = s44Var.w;
                                b44 b44Var = a54Var2.u1;
                                if (b44Var != null) {
                                    b44Var.y(a54Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                a54 a54Var3 = s44Var.w;
                                int i22 = a54Var3.d1;
                                ArrayList arrayList = dy6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    xi7.s1(i22).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    s44 s44Var2 = a54Var3.z0;
                                    if (s44Var2 != null) {
                                        s44Var2.q(1, 2);
                                    }
                                    a54Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = s44Var.w.Z1;
                                if (eVar instanceof kw1) {
                                    ((kw1) eVar).na();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, k1f.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                bh4.w(textView3, i2, iwbVar, 1, 11.0f);
                textView3.setText(kh6.M0(2131751711, null));
                linearLayout.addView(textView3, k1f.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, k1f.d(-1, -1.0f, dv7.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new re9(view);
    }
}
