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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b94 extends no9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ j94 w;

    public b94(j94 j94Var, Context context) {
        this.w = j94Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.a instanceof oo9;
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
        j94 j94Var = this.w;
        ArrayList arrayList = j94Var.h1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = j94Var.K1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = j94Var.J1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = j94Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = an.q.x;
            }
            this.d = measuredWidth / an.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = j94Var.I1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? j94Var.M1 : "recent".equals(obj2) ? j94Var.J1 : j94Var.K1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = j94Var.I1;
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
        j94 j94Var;
        HashMap hashMap;
        int i3;
        j94 j94Var2 = this.w;
        int i4 = j94Var2.g1;
        if (j94Var2.V2) {
            return;
        }
        int measuredWidth = j94Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = an.q.x;
        }
        int M = measuredWidth / an.M(72.0f);
        this.d = M;
        j94Var2.I0.x1(M);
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
        ArrayList arrayList2 = j94Var2.h1;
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
                j94Var = j94Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    q57 e0 = q57.e0(i4);
                    SharedPreferences sharedPreferences = kq7.w1(i4).e4;
                    ArrayList arrayList3 = e0.w0[i5];
                    if (j94Var2.q1.isEmpty()) {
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
                            j94Var = j94Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    j94Var = j94Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = j94Var2.o1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = j94Var2.n1;
                        if (!arrayList.isEmpty() && !j94Var2.U2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !j94Var2.U2) {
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
                            if (i == j94Var2.i1) {
                                j94Var2.j1 = this.s;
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
                                    j94Var = j94Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                j94Var = j94Var2;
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
                            j94Var = j94Var2;
                        }
                        j94Var = j94Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == j94Var2.i1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    j94Var = j94Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            j94Var2 = j94Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // to9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // to9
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

    @Override // to9
    public final void f() {
        G();
        super.f();
    }

    @Override // to9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        j94 j94Var = this.w;
        int i2 = j94Var.g1;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            fmb fmbVar = (fmb) view;
            fmbVar.d(document, null, this.n.get(i), null, false, false);
            fmbVar.setRecent(j94Var.n1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            o94 o94Var = (o94) view;
            if (i != this.s) {
                o94Var.setHeight(an.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                o94Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? j94Var.n1 : j94Var.o1;
            }
            if (arrayList == null) {
                o94Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                o94Var.setHeight(an.M(8.0f));
                return;
            } else {
                int height = j94Var.h.getHeight() - (an.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                o94Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((anb) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((dnb) view).b(qo6.M0(q57.e0(i2).v0 ? 2131750755 : 2131750756, null), R.drawable.msg_close, qo6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        dnb dnbVar = (dnb) view;
        dnbVar.setHeaderOnClick(null);
        if (i == j94Var.j1) {
            int i5 = (j94Var.k1 && j94Var.l1 == null) ? 0 : j94Var.l1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            TLRPC.Chat O0 = j94Var.N1 != null ? kq7.w1(i2).O0(Long.valueOf(j94Var.N1.id)) : null;
            dnbVar.a(i5, qo6.a0("CurrentGroupStickers", null, 2131751617, O0 != null ? O0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                dnbVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !j94Var.U2) {
                    dnbVar.setEdit(new View.OnClickListener(this) { // from class: z84
                        public final /* synthetic */ b94 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            b94 b94Var = this.b;
                            switch (b2) {
                                case 0:
                                    b94Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    b94Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                dnbVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: z84
                    public final /* synthetic */ b94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        b94 b94Var = this.b;
                        switch (b2) {
                            case 0:
                                b94Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                b94Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == j94Var.n1) {
            dnbVar.b(qo6.M0(2131745928, null), R.drawable.msg_close, qo6.M0(2131751986, null), 0, 0);
        } else if (obj2 == j94Var.o1) {
            dnbVar.a(0, qo6.M0(2131750764, null));
        } else if (obj2 == j94Var.p1) {
            dnbVar.a(0, qo6.M0(2131746513, null));
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        j94 j94Var = this.w;
        krd krdVar = j94Var.d2;
        final byte b = 2;
        final byte b2 = 0;
        final byte b3 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new a94(context, z ? 1 : 0, krdVar, b2);
                break;
            case 1:
                view = new o94(context);
                break;
            case 2:
                dnb dnbVar = new dnb(this.c, false, false, j94Var.d2, j94Var.l2);
                dnbVar.setOnIconClickListener(new qk3(this, dnbVar, (byte) 10));
                view = dnbVar;
                break;
            case 3:
                anb anbVar = new anb(context);
                anbVar.setOrientation(1);
                TextView textView = new TextView(context);
                qsd.X(textView, ord.If, null);
                sw2.q(14.0f, 1, 2131749038, textView, null);
                anbVar.addView(textView, tzg.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                anbVar.a = textView2;
                textView2.setPadding(an.M(17.0f), 0, an.M(17.0f), 0);
                textView2.setGravity(17);
                kl4.w(textView2, ord.Bi, null, 1, 14.0f);
                textView2.setBackground(grd.f(ord.xi, 4.0f));
                textView2.setText(qo6.M0(2131752039, null).toUpperCase());
                anbVar.addView(textView2, tzg.t(-2, 28, 51, 17, 10, 14, 8));
                anbVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: y84
                    public final /* synthetic */ b94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b4 = b2;
                        b94 b94Var = this.b;
                        switch (b4) {
                            case 0:
                                j94 j94Var2 = b94Var.w;
                                k84 k84Var = j94Var2.x1;
                                if (k84Var != null) {
                                    k84Var.y(j94Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                j94 j94Var3 = b94Var.w;
                                int i2 = j94Var3.g1;
                                ArrayList arrayList = q57.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    kq7.w1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    b94 b94Var2 = j94Var3.C0;
                                    if (b94Var2 != null) {
                                        b94Var2.q(1, 2);
                                    }
                                    j94Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = b94Var.w.c2;
                                if (eVar instanceof rx1) {
                                    ((rx1) eVar).ya();
                                    break;
                                }
                                break;
                        }
                    }
                });
                anbVar.setLayoutParams(new bp9(-1, -2));
                view = anbVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new bp9(-1, j94Var.f1));
                view = view2;
                break;
            case 5:
                dnb dnbVar2 = new dnb(this.c, false, false, j94Var.d2, j94Var.l2);
                dnbVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: y84
                    public final /* synthetic */ b94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b3;
                        b94 b94Var = this.b;
                        switch (b4) {
                            case 0:
                                j94 j94Var2 = b94Var.w;
                                k84 k84Var = j94Var2.x1;
                                if (k84Var != null) {
                                    k84Var.y(j94Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                j94 j94Var3 = b94Var.w;
                                int i2 = j94Var3.g1;
                                ArrayList arrayList = q57.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    kq7.w1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    b94 b94Var2 = j94Var3.C0;
                                    if (b94Var2 != null) {
                                        b94Var2.q(1, 2);
                                    }
                                    j94Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = b94Var.w.c2;
                                if (eVar instanceof rx1) {
                                    ((rx1) eVar).ya();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = dnbVar2;
                break;
            case 6:
                h94 h94Var = new h94(j94Var, false);
                j94Var.J0 = h94Var;
                cw cwVar = new cw(j94Var, context, h94Var);
                cwVar.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), 0);
                cwVar.setClipToPadding(false);
                cwVar.i(new rm3(b));
                cwVar.setOnItemClickListener(new t(this, (byte) 26));
                cwVar.setLayoutParams(new bp9(-1, an.M(52.0f)));
                view = cwVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = an.M(13.0f);
                int i2 = ord.yf;
                ShapeDrawable Z = ord.Z(M, ord.q1(0.12f, j94Var.x(i2)));
                msd K = qsd.K(0.12f, i2);
                linearLayout.setBackground(Z);
                qsd.j(linearLayout, Z, K, null, krdVar);
                m6h.b(linearLayout, 0.1f, 1.5f);
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: y84
                    public final /* synthetic */ b94 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b;
                        b94 b94Var = this.b;
                        switch (b4) {
                            case 0:
                                j94 j94Var2 = b94Var.w;
                                k84 k84Var = j94Var2.x1;
                                if (k84Var != null) {
                                    k84Var.y(j94Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                j94 j94Var3 = b94Var.w;
                                int i22 = j94Var3.g1;
                                ArrayList arrayList = q57.e0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    kq7.w1(i22).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    b94 b94Var2 = j94Var3.C0;
                                    if (b94Var2 != null) {
                                        b94Var2.q(1, 2);
                                    }
                                    j94Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = b94Var.w.c2;
                                if (eVar instanceof rx1) {
                                    ((rx1) eVar).ya();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                qsd.s(imageView, i2, krdVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, tzg.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                kl4.w(textView3, i2, krdVar, 1, 11.0f);
                textView3.setText(qo6.M0(2131751676, null));
                linearLayout.addView(textView3, tzg.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, tzg.d(-1, -1.0f, e38.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new yn9(view);
    }
}
