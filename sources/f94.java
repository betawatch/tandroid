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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f94 extends tn9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ n94 w;

    public f94(n94 n94Var, Context context) {
        this.w = n94Var;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.a instanceof un9;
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
        n94 n94Var = this.w;
        ArrayList arrayList = n94Var.h1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = n94Var.K1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = n94Var.J1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = n94Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = cn.q.x;
            }
            this.d = measuredWidth / cn.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = n94Var.I1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? n94Var.M1 : "recent".equals(obj2) ? n94Var.J1 : n94Var.K1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = n94Var.I1;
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
        n94 n94Var;
        HashMap hashMap;
        int i3;
        n94 n94Var2 = this.w;
        int i4 = n94Var2.g1;
        if (n94Var2.V2) {
            return;
        }
        int measuredWidth = n94Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = cn.q.x;
        }
        int M = measuredWidth / cn.M(72.0f);
        this.d = M;
        n94Var2.I0.x1(M);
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
        ArrayList arrayList2 = n94Var2.h1;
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
                n94Var = n94Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    i57 e0 = i57.e0(i4);
                    SharedPreferences sharedPreferences = cq7.w1(i4).e4;
                    ArrayList arrayList3 = e0.w0[i5];
                    if (n94Var2.q1.isEmpty()) {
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
                            n94Var = n94Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    n94Var = n94Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = n94Var2.o1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = n94Var2.n1;
                        if (!arrayList.isEmpty() && !n94Var2.U2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !n94Var2.U2) {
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
                            if (i == n94Var2.i1) {
                                n94Var2.j1 = this.s;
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
                                    n94Var = n94Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                n94Var = n94Var2;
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
                            n94Var = n94Var2;
                        }
                        n94Var = n94Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == n94Var2.i1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    n94Var = n94Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            n94Var2 = n94Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // zn9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // zn9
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

    @Override // zn9
    public final void f() {
        G();
        super.f();
    }

    @Override // zn9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        n94 n94Var = this.w;
        int i2 = n94Var.g1;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            nlb nlbVar = (nlb) view;
            nlbVar.d(document, null, this.n.get(i), null, false, false);
            nlbVar.setRecent(n94Var.n1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            s94 s94Var = (s94) view;
            if (i != this.s) {
                s94Var.setHeight(cn.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                s94Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? n94Var.n1 : n94Var.o1;
            }
            if (arrayList == null) {
                s94Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                s94Var.setHeight(cn.M(8.0f));
                return;
            } else {
                int height = n94Var.h.getHeight() - (cn.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                s94Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((imb) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((lmb) view).b(uo6.M0(i57.e0(i2).v0 ? 2131750755 : 2131750756, null), R.drawable.msg_close, uo6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        lmb lmbVar = (lmb) view;
        lmbVar.setHeaderOnClick(null);
        if (i == n94Var.j1) {
            int i5 = (n94Var.k1 && n94Var.l1 == null) ? 0 : n94Var.l1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            TLRPC.Chat O0 = n94Var.N1 != null ? cq7.w1(i2).O0(Long.valueOf(n94Var.N1.id)) : null;
            lmbVar.a(i5, uo6.a0("CurrentGroupStickers", null, 2131751617, O0 != null ? O0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                lmbVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !n94Var.U2) {
                    lmbVar.setEdit(new View.OnClickListener(this) { // from class: d94
                        public final /* synthetic */ f94 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            f94 f94Var = this.b;
                            switch (b2) {
                                case 0:
                                    f94Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    f94Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                lmbVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: d94
                    public final /* synthetic */ f94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        f94 f94Var = this.b;
                        switch (b2) {
                            case 0:
                                f94Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                f94Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == n94Var.n1) {
            lmbVar.b(uo6.M0(2131745928, null), R.drawable.msg_close, uo6.M0(2131751986, null), 0, 0);
        } else if (obj2 == n94Var.o1) {
            lmbVar.a(0, uo6.M0(2131750764, null));
        } else if (obj2 == n94Var.p1) {
            lmbVar.a(0, uo6.M0(2131746513, null));
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        n94 n94Var = this.w;
        z6c z6cVar = n94Var.d2;
        final byte b = 2;
        final byte b2 = 0;
        final byte b3 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new e94(context, z ? 1 : 0, z6cVar, b2);
                break;
            case 1:
                view = new s94(context);
                break;
            case 2:
                lmb lmbVar = new lmb(this.c, false, false, n94Var.d2, n94Var.l2);
                lmbVar.setOnIconClickListener(new wk3(this, lmbVar, (byte) 10));
                view = lmbVar;
                break;
            case 3:
                imb imbVar = new imb(context);
                imbVar.setOrientation(1);
                TextView textView = new TextView(context);
                f8c.X(textView, d7c.If, null);
                yw2.q(14.0f, 1, 2131749038, textView, null);
                imbVar.addView(textView, eff.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                imbVar.a = textView2;
                textView2.setPadding(cn.M(17.0f), 0, cn.M(17.0f), 0);
                textView2.setGravity(17);
                pl4.w(textView2, d7c.Bi, null, 1, 14.0f);
                textView2.setBackground(v6c.f(d7c.xi, 4.0f));
                textView2.setText(uo6.M0(2131752039, null).toUpperCase());
                imbVar.addView(textView2, eff.t(-2, 28, 51, 17, 10, 14, 8));
                imbVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: c94
                    public final /* synthetic */ f94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b4 = b2;
                        f94 f94Var = this.b;
                        switch (b4) {
                            case 0:
                                n94 n94Var2 = f94Var.w;
                                o84 o84Var = n94Var2.x1;
                                if (o84Var != null) {
                                    o84Var.y(n94Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                n94 n94Var3 = f94Var.w;
                                int i2 = n94Var3.g1;
                                ArrayList arrayList = i57.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    cq7.w1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    f94 f94Var2 = n94Var3.C0;
                                    if (f94Var2 != null) {
                                        f94Var2.q(1, 2);
                                    }
                                    n94Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = f94Var.w.c2;
                                if (eVar instanceof wx1) {
                                    ((wx1) eVar).va();
                                    break;
                                }
                                break;
                        }
                    }
                });
                imbVar.setLayoutParams(new ho9(-1, -2));
                view = imbVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new ho9(-1, n94Var.f1));
                view = view2;
                break;
            case 5:
                lmb lmbVar2 = new lmb(this.c, false, false, n94Var.d2, n94Var.l2);
                lmbVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: c94
                    public final /* synthetic */ f94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b3;
                        f94 f94Var = this.b;
                        switch (b4) {
                            case 0:
                                n94 n94Var2 = f94Var.w;
                                o84 o84Var = n94Var2.x1;
                                if (o84Var != null) {
                                    o84Var.y(n94Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                n94 n94Var3 = f94Var.w;
                                int i2 = n94Var3.g1;
                                ArrayList arrayList = i57.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    cq7.w1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    f94 f94Var2 = n94Var3.C0;
                                    if (f94Var2 != null) {
                                        f94Var2.q(1, 2);
                                    }
                                    n94Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = f94Var.w.c2;
                                if (eVar instanceof wx1) {
                                    ((wx1) eVar).va();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = lmbVar2;
                break;
            case 6:
                l94 l94Var = new l94(n94Var, false);
                n94Var.J0 = l94Var;
                ew ewVar = new ew(n94Var, context, l94Var);
                ewVar.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
                ewVar.setClipToPadding(false);
                ewVar.i(new wm3(b));
                ewVar.setOnItemClickListener(new t(this, (byte) 26));
                ewVar.setLayoutParams(new ho9(-1, cn.M(52.0f)));
                view = ewVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = cn.M(13.0f);
                int i2 = d7c.yf;
                ShapeDrawable Z = d7c.Z(M, d7c.q1(0.12f, n94Var.y(i2)));
                b8c K = f8c.K(0.12f, i2);
                linearLayout.setBackground(Z);
                f8c.j(linearLayout, Z, K, null, z6cVar);
                slf.b(linearLayout, 0.1f, 1.5f);
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: c94
                    public final /* synthetic */ f94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b;
                        f94 f94Var = this.b;
                        switch (b4) {
                            case 0:
                                n94 n94Var2 = f94Var.w;
                                o84 o84Var = n94Var2.x1;
                                if (o84Var != null) {
                                    o84Var.y(n94Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                n94 n94Var3 = f94Var.w;
                                int i22 = n94Var3.g1;
                                ArrayList arrayList = i57.e0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    cq7.w1(i22).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    f94 f94Var2 = n94Var3.C0;
                                    if (f94Var2 != null) {
                                        f94Var2.q(1, 2);
                                    }
                                    n94Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = f94Var.w.c2;
                                if (eVar instanceof wx1) {
                                    ((wx1) eVar).va();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, eff.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                pl4.w(textView3, i2, z6cVar, 1, 11.0f);
                textView3.setText(uo6.M0(2131751676, null));
                linearLayout.addView(textView3, eff.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, eff.d(-1, -1.0f, v28.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new en9(view);
    }
}
