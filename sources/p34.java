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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p34 extends sb9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ x34 w;

    public p34(x34 x34Var, Context context) {
        this.w = x34Var;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.a instanceof tb9;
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
        x34 x34Var = this.w;
        ArrayList arrayList = x34Var.e1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = x34Var.H1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = x34Var.G1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = x34Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = gl.q.x;
            }
            this.d = measuredWidth / gl.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = x34Var.F1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? x34Var.J1 : "recent".equals(obj2) ? x34Var.G1 : x34Var.H1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = x34Var.F1;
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
        x34 x34Var;
        HashMap hashMap;
        int i3;
        x34 x34Var2 = this.w;
        int i4 = x34Var2.d1;
        if (x34Var2.T2) {
            return;
        }
        int measuredWidth = x34Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = gl.q.x;
        }
        int M = measuredWidth / gl.M(72.0f);
        this.d = M;
        x34Var2.F0.x1(M);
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
        ArrayList arrayList2 = x34Var2.e1;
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
                x34Var = x34Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    ov6 d0 = ov6.d0(i4);
                    SharedPreferences sharedPreferences = fg7.s1(i4).Z3;
                    ArrayList arrayList3 = d0.t0[i5];
                    if (x34Var2.n1.isEmpty()) {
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
                            x34Var = x34Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    x34Var = x34Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = x34Var2.l1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = x34Var2.k1;
                        if (!arrayList.isEmpty() && !x34Var2.S2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !x34Var2.S2) {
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
                            if (i == x34Var2.f1) {
                                x34Var2.g1 = this.s;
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
                                    x34Var = x34Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                x34Var = x34Var2;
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
                            x34Var = x34Var2;
                        }
                        x34Var = x34Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == x34Var2.f1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    x34Var = x34Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            x34Var2 = x34Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // bc9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // bc9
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

    @Override // bc9
    public final void f() {
        G();
        super.f();
    }

    @Override // bc9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        x34 x34Var = this.w;
        int i2 = x34Var.d1;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            x7b x7bVar = (x7b) view;
            x7bVar.d(document, null, this.n.get(i), null, false, false);
            x7bVar.setRecent(x34Var.k1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            c44 c44Var = (c44) view;
            if (i != this.s) {
                c44Var.setHeight(gl.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                c44Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? x34Var.k1 : x34Var.l1;
            }
            if (arrayList == null) {
                c44Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                c44Var.setHeight(gl.M(8.0f));
                return;
            } else {
                int height = x34Var.h.getHeight() - (gl.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                c44Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((r8b) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((u8b) view).b(ve6.M0(ov6.d0(i2).s0 ? 2131750789 : 2131750790, null), R.drawable.msg_close, ve6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        u8b u8bVar = (u8b) view;
        u8bVar.setHeaderOnClick(null);
        if (i == x34Var.g1) {
            int i5 = (x34Var.h1 && x34Var.i1 == null) ? 0 : x34Var.i1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            TLRPC.Chat M0 = x34Var.K1 != null ? fg7.s1(i2).M0(Long.valueOf(x34Var.K1.id)) : null;
            u8bVar.a(i5, ve6.a0("CurrentGroupStickers", null, 2131751651, M0 != null ? M0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                u8bVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !x34Var.S2) {
                    u8bVar.setEdit(new View.OnClickListener(this) { // from class: n34
                        public final /* synthetic */ p34 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            p34 p34Var = this.b;
                            switch (b2) {
                                case 0:
                                    p34Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    p34Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                u8bVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: n34
                    public final /* synthetic */ p34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        p34 p34Var = this.b;
                        switch (b2) {
                            case 0:
                                p34Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                p34Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == x34Var.k1) {
            u8bVar.b(ve6.M0(2131746083, null), R.drawable.msg_close, ve6.M0(2131752020, null), 0, 0);
        } else if (obj2 == x34Var.l1) {
            u8bVar.a(0, ve6.M0(2131750798, null));
        } else if (obj2 == x34Var.m1) {
            u8bVar.a(0, ve6.M0(2131746668, null));
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        x34 x34Var = this.w;
        ysb ysbVar = x34Var.a2;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new o34(context, z ? 1 : 0, ysbVar, b);
                break;
            case 1:
                view = new c44(context);
                break;
            case 2:
                u8b u8bVar = new u8b(this.c, false, false, x34Var.a2, x34Var.j2);
                u8bVar.setOnIconClickListener(new pf3(this, u8bVar, (byte) 10));
                view = u8bVar;
                break;
            case 3:
                r8b r8bVar = new r8b(context);
                r8bVar.setOrientation(1);
                TextView textView = new TextView(context);
                aub.X(textView, ctb.Of, null);
                et2.q(14.0f, 1, 2131749142, textView, null);
                r8bVar.addView(textView, uxe.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                r8bVar.a = textView2;
                textView2.setPadding(gl.M(17.0f), 0, gl.M(17.0f), 0);
                textView2.setGravity(17);
                of4.x(textView2, ctb.Ji, null, 1, 14.0f);
                textView2.setBackground(usb.f(ctb.Fi, 4.0f));
                textView2.setText(ve6.M0(2131752073, null).toUpperCase());
                r8bVar.addView(textView2, uxe.t(-2, 28, 51, 17, 10, 14, 8));
                r8bVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: m34
                    public final /* synthetic */ p34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        p34 p34Var = this.b;
                        switch (b3) {
                            case 0:
                                x34 x34Var2 = p34Var.w;
                                y24 y24Var = x34Var2.u1;
                                if (y24Var != null) {
                                    y24Var.y(x34Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                x34 x34Var3 = p34Var.w;
                                int i2 = x34Var3.d1;
                                ArrayList arrayList = ov6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    fg7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    p34 p34Var2 = x34Var3.z0;
                                    if (p34Var2 != null) {
                                        p34Var2.q(1, 2);
                                    }
                                    x34Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = p34Var.w.Z1;
                                if (eVar instanceof ov1) {
                                    ((ov1) eVar).ma();
                                    break;
                                }
                                break;
                        }
                    }
                });
                r8bVar.setLayoutParams(new kc9(-1, -2));
                view = r8bVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new kc9(-1, x34Var.c1));
                view = view2;
                break;
            case 5:
                u8b u8bVar2 = new u8b(this.c, false, false, x34Var.a2, x34Var.j2);
                u8bVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: m34
                    public final /* synthetic */ p34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b3 = b2;
                        p34 p34Var = this.b;
                        switch (b3) {
                            case 0:
                                x34 x34Var2 = p34Var.w;
                                y24 y24Var = x34Var2.u1;
                                if (y24Var != null) {
                                    y24Var.y(x34Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                x34 x34Var3 = p34Var.w;
                                int i2 = x34Var3.d1;
                                ArrayList arrayList = ov6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    fg7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    p34 p34Var2 = x34Var3.z0;
                                    if (p34Var2 != null) {
                                        p34Var2.q(1, 2);
                                    }
                                    x34Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = p34Var.w.Z1;
                                if (eVar instanceof ov1) {
                                    ((ov1) eVar).ma();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = u8bVar2;
                break;
            case 6:
                v34 v34Var = new v34(x34Var, false);
                x34Var.G0 = v34Var;
                eu euVar = new eu(x34Var, context, v34Var);
                euVar.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
                euVar.setClipToPadding(false);
                euVar.i(new or1((byte) 3));
                euVar.setOnItemClickListener(new u(this, (byte) 25));
                euVar.setLayoutParams(new kc9(-1, gl.M(52.0f)));
                view = euVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = gl.M(13.0f);
                int i2 = ctb.Ef;
                ShapeDrawable b0 = ctb.b0(M, ctb.p1(0.12f, x34Var.y(i2)));
                wtb K = aub.K(0.12f, i2);
                linearLayout.setBackground(b0);
                aub.j(linearLayout, b0, K, null, ysbVar);
                f4f.b(linearLayout, 0.1f, 1.5f);
                final byte b3 = 2;
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: m34
                    public final /* synthetic */ p34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b32 = b3;
                        p34 p34Var = this.b;
                        switch (b32) {
                            case 0:
                                x34 x34Var2 = p34Var.w;
                                y24 y24Var = x34Var2.u1;
                                if (y24Var != null) {
                                    y24Var.y(x34Var2.K1.id);
                                    break;
                                }
                                break;
                            case 1:
                                x34 x34Var3 = p34Var.w;
                                int i22 = x34Var3.d1;
                                ArrayList arrayList = ov6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    fg7.s1(i22).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    p34 p34Var2 = x34Var3.z0;
                                    if (p34Var2 != null) {
                                        p34Var2.q(1, 2);
                                    }
                                    x34Var3.Y(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = p34Var.w.Z1;
                                if (eVar instanceof ov1) {
                                    ((ov1) eVar).ma();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                aub.s(imageView, i2, ysbVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, uxe.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                of4.x(textView3, i2, ysbVar, 1, 11.0f);
                textView3.setText(ve6.M0(2131751710, null));
                linearLayout.addView(textView3, uxe.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, uxe.d(-1, -1.0f, nr7.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new db9(view);
    }
}
