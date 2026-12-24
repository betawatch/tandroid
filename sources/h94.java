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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h94 extends to9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ p94 w;

    public h94(p94 p94Var, Context context) {
        this.w = p94Var;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.a instanceof uo9;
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
        p94 p94Var = this.w;
        ArrayList arrayList = p94Var.h1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = p94Var.K1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = p94Var.J1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = p94Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = cn.q.x;
            }
            this.d = measuredWidth / cn.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = p94Var.I1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? p94Var.M1 : "recent".equals(obj2) ? p94Var.J1 : p94Var.K1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = p94Var.I1;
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
        p94 p94Var;
        HashMap hashMap;
        int i3;
        p94 p94Var2 = this.w;
        int i4 = p94Var2.g1;
        if (p94Var2.V2) {
            return;
        }
        int measuredWidth = p94Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = cn.q.x;
        }
        int M = measuredWidth / cn.M(72.0f);
        this.d = M;
        p94Var2.I0.x1(M);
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
        ArrayList arrayList2 = p94Var2.h1;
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
                p94Var = p94Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    x57 e0 = x57.e0(i4);
                    SharedPreferences sharedPreferences = pq7.v1(i4).e4;
                    ArrayList arrayList3 = e0.w0[i5];
                    if (p94Var2.q1.isEmpty()) {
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
                            p94Var = p94Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    p94Var = p94Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = p94Var2.o1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = p94Var2.n1;
                        if (!arrayList.isEmpty() && !p94Var2.U2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !p94Var2.U2) {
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
                            if (i == p94Var2.i1) {
                                p94Var2.j1 = this.s;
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
                                    p94Var = p94Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                p94Var = p94Var2;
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
                            p94Var = p94Var2;
                        }
                        p94Var = p94Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == p94Var2.i1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    p94Var = p94Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            p94Var2 = p94Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // zo9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // zo9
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

    @Override // zo9
    public final void f() {
        G();
        super.f();
    }

    @Override // zo9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        p94 p94Var = this.w;
        int i2 = p94Var.g1;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            mmb mmbVar = (mmb) view;
            mmbVar.d(document, null, this.n.get(i), null, false, false);
            mmbVar.setRecent(p94Var.n1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            u94 u94Var = (u94) view;
            if (i != this.s) {
                u94Var.setHeight(cn.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                u94Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? p94Var.n1 : p94Var.o1;
            }
            if (arrayList == null) {
                u94Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                u94Var.setHeight(cn.M(8.0f));
                return;
            } else {
                int height = p94Var.h.getHeight() - (cn.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                u94Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((hnb) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((knb) view).b(xo6.M0(x57.e0(i2).v0 ? 2131750755 : 2131750756, null), R.drawable.msg_close, xo6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        knb knbVar = (knb) view;
        knbVar.setHeaderOnClick(null);
        if (i == p94Var.j1) {
            int i5 = (p94Var.k1 && p94Var.l1 == null) ? 0 : p94Var.l1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            TLRPC.Chat N0 = p94Var.N1 != null ? pq7.v1(i2).N0(Long.valueOf(p94Var.N1.id)) : null;
            knbVar.a(i5, xo6.a0("CurrentGroupStickers", null, 2131751617, N0 != null ? N0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                knbVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !p94Var.U2) {
                    knbVar.setEdit(new View.OnClickListener(this) { // from class: f94
                        public final /* synthetic */ h94 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            h94 h94Var = this.b;
                            switch (b2) {
                                case 0:
                                    h94Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    h94Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                knbVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: f94
                    public final /* synthetic */ h94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        h94 h94Var = this.b;
                        switch (b2) {
                            case 0:
                                h94Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                h94Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == p94Var.n1) {
            knbVar.b(xo6.M0(2131745925, null), R.drawable.msg_close, xo6.M0(2131751986, null), 0, 0);
        } else if (obj2 == p94Var.o1) {
            knbVar.a(0, xo6.M0(2131750764, null));
        } else if (obj2 == p94Var.p1) {
            knbVar.a(0, xo6.M0(2131746510, null));
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        p94 p94Var = this.w;
        h8c h8cVar = p94Var.d2;
        final byte b = 2;
        final byte b2 = 0;
        final byte b3 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new g94(context, z ? 1 : 0, h8cVar, b2);
                break;
            case 1:
                view = new u94(context);
                break;
            case 2:
                knb knbVar = new knb(this.c, false, false, p94Var.d2, p94Var.l2);
                knbVar.setOnIconClickListener(new yk3(this, knbVar, (byte) 10));
                view = knbVar;
                break;
            case 3:
                hnb hnbVar = new hnb(context);
                hnbVar.setOrientation(1);
                TextView textView = new TextView(context);
                n9c.X(textView, l8c.If, null);
                ax2.q(14.0f, 1, 2131749035, textView, null);
                hnbVar.addView(textView, mgf.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                hnbVar.a = textView2;
                textView2.setPadding(cn.M(17.0f), 0, cn.M(17.0f), 0);
                textView2.setGravity(17);
                rl4.w(textView2, l8c.Bi, null, 1, 14.0f);
                textView2.setBackground(d8c.f(l8c.xi, 4.0f));
                textView2.setText(xo6.M0(2131752039, null).toUpperCase());
                hnbVar.addView(textView2, mgf.t(-2, 28, 51, 17, 10, 14, 8));
                hnbVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: e94
                    public final /* synthetic */ h94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b4 = b2;
                        h94 h94Var = this.b;
                        switch (b4) {
                            case 0:
                                p94 p94Var2 = h94Var.w;
                                q84 q84Var = p94Var2.x1;
                                if (q84Var != null) {
                                    q84Var.y(p94Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                p94 p94Var3 = h94Var.w;
                                int i2 = p94Var3.g1;
                                ArrayList arrayList = x57.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    pq7.v1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    h94 h94Var2 = p94Var3.C0;
                                    if (h94Var2 != null) {
                                        h94Var2.q(1, 2);
                                    }
                                    p94Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = h94Var.w.c2;
                                if (eVar instanceof yx1) {
                                    ((yx1) eVar).ua();
                                    break;
                                }
                                break;
                        }
                    }
                });
                hnbVar.setLayoutParams(new hp9(-1, -2));
                view = hnbVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new hp9(-1, p94Var.f1));
                view = view2;
                break;
            case 5:
                knb knbVar2 = new knb(this.c, false, false, p94Var.d2, p94Var.l2);
                knbVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: e94
                    public final /* synthetic */ h94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b3;
                        h94 h94Var = this.b;
                        switch (b4) {
                            case 0:
                                p94 p94Var2 = h94Var.w;
                                q84 q84Var = p94Var2.x1;
                                if (q84Var != null) {
                                    q84Var.y(p94Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                p94 p94Var3 = h94Var.w;
                                int i2 = p94Var3.g1;
                                ArrayList arrayList = x57.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    pq7.v1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    h94 h94Var2 = p94Var3.C0;
                                    if (h94Var2 != null) {
                                        h94Var2.q(1, 2);
                                    }
                                    p94Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = h94Var.w.c2;
                                if (eVar instanceof yx1) {
                                    ((yx1) eVar).ua();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = knbVar2;
                break;
            case 6:
                n94 n94Var = new n94(p94Var, false);
                p94Var.J0 = n94Var;
                ew ewVar = new ew(p94Var, context, n94Var);
                ewVar.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
                ewVar.setClipToPadding(false);
                ewVar.i(new ym3(b));
                ewVar.setOnItemClickListener(new t(this, (byte) 26));
                ewVar.setLayoutParams(new hp9(-1, cn.M(52.0f)));
                view = ewVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = cn.M(13.0f);
                int i2 = l8c.yf;
                ShapeDrawable Z = l8c.Z(M, l8c.q1(0.12f, p94Var.y(i2)));
                j9c K = n9c.K(0.12f, i2);
                linearLayout.setBackground(Z);
                n9c.j(linearLayout, Z, K, null, h8cVar);
                anf.b(linearLayout, 0.1f, 1.5f);
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: e94
                    public final /* synthetic */ h94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b;
                        h94 h94Var = this.b;
                        switch (b4) {
                            case 0:
                                p94 p94Var2 = h94Var.w;
                                q84 q84Var = p94Var2.x1;
                                if (q84Var != null) {
                                    q84Var.y(p94Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                p94 p94Var3 = h94Var.w;
                                int i22 = p94Var3.g1;
                                ArrayList arrayList = x57.e0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    pq7.v1(i22).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    h94 h94Var2 = p94Var3.C0;
                                    if (h94Var2 != null) {
                                        h94Var2.q(1, 2);
                                    }
                                    p94Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = h94Var.w.c2;
                                if (eVar instanceof yx1) {
                                    ((yx1) eVar).ua();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                n9c.s(imageView, i2, h8cVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, mgf.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                rl4.w(textView3, i2, h8cVar, 1, 11.0f);
                textView3.setText(xo6.M0(2131751676, null));
                linearLayout.addView(textView3, mgf.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, mgf.d(-1, -1.0f, j38.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new eo9(view);
    }
}
