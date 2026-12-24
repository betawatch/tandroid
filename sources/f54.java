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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class f54 extends ai9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ n54 w;

    public f54(n54 n54Var, Context context) {
        this.w = n54Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.a instanceof bi9;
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
        n54 n54Var = this.w;
        ArrayList arrayList = n54Var.e1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = n54Var.H1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = n54Var.G1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = n54Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            this.d = measuredWidth / bm.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = n54Var.F1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? n54Var.J1 : "recent".equals(obj2) ? n54Var.G1 : n54Var.H1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = n54Var.F1;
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
        n54 n54Var;
        HashMap hashMap;
        int i3;
        n54 n54Var2 = this.w;
        int i4 = n54Var2.d1;
        if (n54Var2.S2) {
            return;
        }
        int measuredWidth = n54Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = bm.q.x;
        }
        int M = measuredWidth / bm.M(72.0f);
        this.d = M;
        n54Var2.F0.x1(M);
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
        ArrayList arrayList2 = n54Var2.e1;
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
                n54Var = n54Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    uz6 e0 = uz6.e0(i4);
                    SharedPreferences sharedPreferences = pk7.u1(i4).b4;
                    ArrayList arrayList3 = e0.t0[i5];
                    if (n54Var2.n1.isEmpty()) {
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
                            n54Var = n54Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    n54Var = n54Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = n54Var2.l1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = n54Var2.k1;
                        if (!arrayList.isEmpty() && !n54Var2.R2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !n54Var2.R2) {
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
                            if (i == n54Var2.f1) {
                                n54Var2.g1 = this.s;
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
                                    n54Var = n54Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                n54Var = n54Var2;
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
                            n54Var = n54Var2;
                        }
                        n54Var = n54Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == n54Var2.f1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    n54Var = n54Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            n54Var2 = n54Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // gi9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // gi9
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

    @Override // gi9
    public final void f() {
        G();
        super.f();
    }

    @Override // gi9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        n54 n54Var = this.w;
        int i2 = n54Var.d1;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            reb rebVar = (reb) view;
            rebVar.d(document, null, this.n.get(i), null, false, false);
            rebVar.setRecent(n54Var.k1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            s54 s54Var = (s54) view;
            if (i != this.s) {
                s54Var.setHeight(bm.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                s54Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? n54Var.k1 : n54Var.l1;
            }
            if (arrayList == null) {
                s54Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                s54Var.setHeight(bm.M(8.0f));
                return;
            } else {
                int height = n54Var.h.getHeight() - (bm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                s54Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((mfb) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((pfb) view).b(wi6.M0(uz6.e0(i2).s0 ? 2131750788 : 2131750789, null), R.drawable.msg_close, wi6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        pfb pfbVar = (pfb) view;
        pfbVar.setHeaderOnClick(null);
        if (i == n54Var.g1) {
            int i5 = (n54Var.h1 && n54Var.i1 == null) ? 0 : n54Var.i1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            TLRPC.Chat M0 = n54Var.K1 != null ? pk7.u1(i2).M0(Long.valueOf(n54Var.K1.id)) : null;
            pfbVar.a(i5, wi6.a0("CurrentGroupStickers", null, 2131751650, M0 != null ? M0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                pfbVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !n54Var.R2) {
                    pfbVar.setEdit(new View.OnClickListener(this) { // from class: d54
                        public final /* synthetic */ f54 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            f54 f54Var = this.b;
                            switch (b2) {
                                case 0:
                                    f54Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    f54Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                pfbVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: d54
                    public final /* synthetic */ f54 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        f54 f54Var = this.b;
                        switch (b2) {
                            case 0:
                                f54Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                f54Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == n54Var.k1) {
            pfbVar.b(wi6.M0(2131745956, null), R.drawable.msg_close, wi6.M0(2131752019, null), 0, 0);
        } else if (obj2 == n54Var.l1) {
            pfbVar.a(0, wi6.M0(2131750797, null));
        } else if (obj2 == n54Var.m1) {
            pfbVar.a(0, wi6.M0(2131746541, null));
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        n54 n54Var = this.w;
        k0c k0cVar = n54Var.a2;
        final byte b = 2;
        final byte b2 = 0;
        final byte b3 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new e54(context, z ? 1 : 0, k0cVar, b2);
                break;
            case 1:
                view = new s54(context);
                break;
            case 2:
                pfb pfbVar = new pfb(this.c, false, false, n54Var.a2, n54Var.i2);
                pfbVar.setOnIconClickListener(new bh3(this, pfbVar, (byte) 10));
                view = pfbVar;
                break;
            case 3:
                mfb mfbVar = new mfb(context);
                mfbVar.setOrientation(1);
                TextView textView = new TextView(context);
                r1c.X(textView, p0c.If, null);
                xu2.p(14.0f, 1, 2131749068, textView, null);
                mfbVar.addView(textView, o6f.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                mfbVar.a = textView2;
                textView2.setPadding(bm.M(17.0f), 0, bm.M(17.0f), 0);
                textView2.setGravity(17);
                xu2.s(textView2, p0c.Bi, null, 1, 14.0f);
                textView2.setBackground(g0c.f(p0c.xi, 4.0f));
                textView2.setText(wi6.M0(2131752072, null).toUpperCase());
                mfbVar.addView(textView2, o6f.t(-2, 28, 51, 17, 10, 14, 8));
                mfbVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: c54
                    public final /* synthetic */ f54 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b4 = b2;
                        f54 f54Var = this.b;
                        switch (b4) {
                            case 0:
                                n54 n54Var2 = f54Var.w;
                                o44 o44Var = n54Var2.u1;
                                if (o44Var != null) {
                                    o44Var.y(n54Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                n54 n54Var3 = f54Var.w;
                                int i2 = n54Var3.d1;
                                ArrayList arrayList = uz6.e0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    pk7.u1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    f54 f54Var2 = n54Var3.z0;
                                    if (f54Var2 != null) {
                                        f54Var2.q(1, 2);
                                    }
                                    n54Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = f54Var.w.Z1;
                                if (eVar instanceof zv1) {
                                    ((zv1) eVar).ma();
                                    break;
                                }
                                break;
                        }
                    }
                });
                mfbVar.setLayoutParams(new oi9(-1, -2));
                view = mfbVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new oi9(-1, n54Var.c1));
                view = view2;
                break;
            case 5:
                pfb pfbVar2 = new pfb(this.c, false, false, n54Var.a2, n54Var.i2);
                pfbVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: c54
                    public final /* synthetic */ f54 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b3;
                        f54 f54Var = this.b;
                        switch (b4) {
                            case 0:
                                n54 n54Var2 = f54Var.w;
                                o44 o44Var = n54Var2.u1;
                                if (o44Var != null) {
                                    o44Var.y(n54Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                n54 n54Var3 = f54Var.w;
                                int i2 = n54Var3.d1;
                                ArrayList arrayList = uz6.e0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    pk7.u1(i2).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    f54 f54Var2 = n54Var3.z0;
                                    if (f54Var2 != null) {
                                        f54Var2.q(1, 2);
                                    }
                                    n54Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = f54Var.w.Z1;
                                if (eVar instanceof zv1) {
                                    ((zv1) eVar).ma();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = pfbVar2;
                break;
            case 6:
                l54 l54Var = new l54(n54Var, false);
                n54Var.G0 = l54Var;
                cv cvVar = new cv(n54Var, context, l54Var);
                cvVar.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                cvVar.setClipToPadding(false);
                cvVar.i(new ej3(b));
                cvVar.setOnItemClickListener(new u(this, (byte) 25));
                cvVar.setLayoutParams(new oi9(-1, bm.M(52.0f)));
                view = cvVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = bm.M(13.0f);
                int i2 = p0c.yf;
                ShapeDrawable Z = p0c.Z(M, p0c.p1(0.12f, n54Var.x(i2)));
                n1c K = r1c.K(0.12f, i2);
                linearLayout.setBackground(Z);
                r1c.j(linearLayout, Z, K, null, k0cVar);
                cdf.b(linearLayout, 0.1f, 1.5f);
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: c54
                    public final /* synthetic */ f54 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b;
                        f54 f54Var = this.b;
                        switch (b4) {
                            case 0:
                                n54 n54Var2 = f54Var.w;
                                o44 o44Var = n54Var2.u1;
                                if (o44Var != null) {
                                    o44Var.y(n54Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                n54 n54Var3 = f54Var.w;
                                int i22 = n54Var3.d1;
                                ArrayList arrayList = uz6.e0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    pk7.u1(i22).b4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    f54 f54Var2 = n54Var3.z0;
                                    if (f54Var2 != null) {
                                        f54Var2.q(1, 2);
                                    }
                                    n54Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = f54Var.w.Z1;
                                if (eVar instanceof zv1) {
                                    ((zv1) eVar).ma();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                r1c.s(imageView, i2, k0cVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, o6f.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                xu2.s(textView3, i2, k0cVar, 1, 11.0f);
                textView3.setText(wi6.M0(2131751709, null));
                linearLayout.addView(textView3, o6f.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, o6f.d(-1, -1.0f, xw7.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new lh9(view);
    }
}
