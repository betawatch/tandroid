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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a84 extends an9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ i84 w;

    public a84(i84 i84Var, Context context) {
        this.w = i84Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.a instanceof bn9;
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
        i84 i84Var = this.w;
        ArrayList arrayList = i84Var.h1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = i84Var.K1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = i84Var.J1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = i84Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = cm.q.x;
            }
            this.d = measuredWidth / cm.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = i84Var.I1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? i84Var.M1 : "recent".equals(obj2) ? i84Var.J1 : i84Var.K1;
            }
            indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
            i2 = i84Var.I1;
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
        i84 i84Var;
        HashMap hashMap;
        int i3;
        i84 i84Var2 = this.w;
        int i4 = i84Var2.g1;
        if (i84Var2.V2) {
            return;
        }
        int measuredWidth = i84Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = cm.q.x;
        }
        int M = measuredWidth / cm.M(72.0f);
        this.d = M;
        i84Var2.I0.x1(M);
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
        ArrayList arrayList2 = i84Var2.h1;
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
                i84Var = i84Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    l47 d0 = l47.d0(i4);
                    SharedPreferences sharedPreferences = ep7.s1(i4).e4;
                    ArrayList arrayList3 = d0.w0[i5];
                    if (i84Var2.q1.isEmpty()) {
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
                            i84Var = i84Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    i84Var = i84Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = i84Var2.o1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = i84Var2.n1;
                        if (!arrayList.isEmpty() && !i84Var2.U2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = tL_messages_stickerSet2.documents;
                            if (!z && !i84Var2.U2) {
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
                            if (i == i84Var2.i1) {
                                i84Var2.j1 = this.s;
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
                                    i84Var = i84Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                i84Var = i84Var2;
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
                            i84Var = i84Var2;
                        }
                        i84Var = i84Var2;
                        i2 = i4;
                    }
                    tL_messages_stickerSet = null;
                    i2 = i4;
                    if (i == i84Var2.i1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    i84Var = i84Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            i84Var2 = i84Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // gn9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // gn9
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

    @Override // gn9
    public final void f() {
        G();
        super.f();
    }

    @Override // gn9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gn9
    public final void t(co9 co9Var, int i) {
        i84 i84Var = this.w;
        int i2 = i84Var.g1;
        int i3 = co9Var.f;
        View view = co9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            pkb pkbVar = (pkb) view;
            pkbVar.d(document, null, this.n.get(i), null, false, false);
            pkbVar.setRecent(i84Var.n1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            n84 n84Var = (n84) view;
            if (i != this.s) {
                n84Var.setHeight(cm.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                n84Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                arrayList = ((TLRPC.TL_messages_stickerSet) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? i84Var.n1 : i84Var.o1;
            }
            if (arrayList == null) {
                n84Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                n84Var.setHeight(cm.M(8.0f));
                return;
            } else {
                int height = i84Var.h.getHeight() - (cm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                n84Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((jlb) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((mlb) view).b(on6.M0(l47.d0(i2).v0 ? 2131750791 : 2131750792, null), R.drawable.msg_close, on6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        mlb mlbVar = (mlb) view;
        mlbVar.setHeaderOnClick(null);
        if (i == i84Var.j1) {
            int i5 = (i84Var.k1 && i84Var.l1 == null) ? 0 : i84Var.l1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            TLRPC.Chat M0 = i84Var.N1 != null ? ep7.s1(i2).M0(Long.valueOf(i84Var.N1.id)) : null;
            mlbVar.a(i5, on6.a0("CurrentGroupStickers", null, 2131751653, M0 != null ? M0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null) {
                mlbVar.a(0, stickerSet.title);
                if (tL_messages_stickerSet.set.creator && !i84Var.U2) {
                    mlbVar.setEdit(new View.OnClickListener(this) { // from class: y74
                        public final /* synthetic */ a84 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                            a84 a84Var = this.b;
                            switch (b2) {
                                case 0:
                                    a84Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                    break;
                                default:
                                    a84Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                mlbVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: y74
                    public final /* synthetic */ a84 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        a84 a84Var = this.b;
                        switch (b2) {
                            case 0:
                                a84Var.w.x1.c(tL_messages_stickerSet2.set, null, true);
                                break;
                            default:
                                a84Var.w.x1.c(tL_messages_stickerSet2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == i84Var.n1) {
            mlbVar.b(on6.M0(2131745970, null), R.drawable.msg_close, on6.M0(2131752022, null), 0, 0);
        } else if (obj2 == i84Var.o1) {
            mlbVar.a(0, on6.M0(2131750800, null));
        } else if (obj2 == i84Var.p1) {
            mlbVar.a(0, on6.M0(2131746555, null));
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        i84 i84Var = this.w;
        f6c f6cVar = i84Var.d2;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new z74(context, z ? 1 : 0, f6cVar, b);
                break;
            case 1:
                view = new n84(context);
                break;
            case 2:
                mlb mlbVar = new mlb(this.c, false, false, i84Var.d2, i84Var.l2);
                mlbVar.setOnIconClickListener(new tj3(this, mlbVar, (byte) 10));
                view = mlbVar;
                break;
            case 3:
                jlb jlbVar = new jlb(context);
                jlbVar.setOrientation(1);
                TextView textView = new TextView(context);
                m7c.X(textView, j6c.If, null);
                xv2.q(14.0f, 1, 2131749081, textView, null);
                jlbVar.addView(textView, zdf.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                jlbVar.a = textView2;
                textView2.setPadding(cm.M(17.0f), 0, cm.M(17.0f), 0);
                textView2.setGravity(17);
                nk4.w(textView2, j6c.Bi, null, 1, 14.0f);
                textView2.setBackground(b6c.f(j6c.xi, 4.0f));
                textView2.setText(on6.M0(2131752075, null).toUpperCase());
                jlbVar.addView(textView2, zdf.t(-2, 28, 51, 17, 10, 14, 8));
                jlbVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: x74
                    public final /* synthetic */ a84 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        a84 a84Var = this.b;
                        switch (b3) {
                            case 0:
                                i84 i84Var2 = a84Var.w;
                                j74 j74Var = i84Var2.x1;
                                if (j74Var != null) {
                                    j74Var.y(i84Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                i84 i84Var3 = a84Var.w;
                                int i2 = i84Var3.g1;
                                ArrayList arrayList = l47.d0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    ep7.s1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    a84 a84Var2 = i84Var3.C0;
                                    if (a84Var2 != null) {
                                        a84Var2.q(1, 2);
                                    }
                                    i84Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = a84Var.w.c2;
                                if (eVar instanceof zw1) {
                                    ((zw1) eVar).ra();
                                    break;
                                }
                                break;
                        }
                    }
                });
                jlbVar.setLayoutParams(new on9(-1, -2));
                view = jlbVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new on9(-1, i84Var.f1));
                view = view2;
                break;
            case 5:
                mlb mlbVar2 = new mlb(this.c, false, false, i84Var.d2, i84Var.l2);
                mlbVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: x74
                    public final /* synthetic */ a84 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b3 = b2;
                        a84 a84Var = this.b;
                        switch (b3) {
                            case 0:
                                i84 i84Var2 = a84Var.w;
                                j74 j74Var = i84Var2.x1;
                                if (j74Var != null) {
                                    j74Var.y(i84Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                i84 i84Var3 = a84Var.w;
                                int i2 = i84Var3.g1;
                                ArrayList arrayList = l47.d0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    ep7.s1(i2).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    a84 a84Var2 = i84Var3.C0;
                                    if (a84Var2 != null) {
                                        a84Var2.q(1, 2);
                                    }
                                    i84Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = a84Var.w.c2;
                                if (eVar instanceof zw1) {
                                    ((zw1) eVar).ra();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = mlbVar2;
                break;
            case 6:
                g84 g84Var = new g84(i84Var, false);
                i84Var.J0 = g84Var;
                ev evVar = new ev(i84Var, context, g84Var);
                evVar.setPadding(cm.M(8.0f), cm.M(4.0f), cm.M(8.0f), 0);
                evVar.setClipToPadding(false);
                evVar.i(new bt1((byte) 3));
                evVar.setOnItemClickListener(new t(this, (byte) 25));
                evVar.setLayoutParams(new on9(-1, cm.M(52.0f)));
                view = evVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = cm.M(13.0f);
                int i2 = j6c.yf;
                ShapeDrawable Y = j6c.Y(M, j6c.p1(0.12f, i84Var.x(i2)));
                i7c K = m7c.K(0.12f, i2);
                linearLayout.setBackground(Y);
                m7c.j(linearLayout, Y, K, null, f6cVar);
                nkf.b(linearLayout, 0.1f, 1.5f);
                final byte b3 = 2;
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: x74
                    public final /* synthetic */ a84 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b32 = b3;
                        a84 a84Var = this.b;
                        switch (b32) {
                            case 0:
                                i84 i84Var2 = a84Var.w;
                                j74 j74Var = i84Var2.x1;
                                if (j74Var != null) {
                                    j74Var.y(i84Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                i84 i84Var3 = a84Var.w;
                                int i22 = i84Var3.g1;
                                ArrayList arrayList = l47.d0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    ep7.s1(i22).e4.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    a84 a84Var2 = i84Var3.C0;
                                    if (a84Var2 != null) {
                                        a84Var2.q(1, 2);
                                    }
                                    i84Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = a84Var.w.c2;
                                if (eVar instanceof zw1) {
                                    ((zw1) eVar).ra();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, zdf.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                nk4.w(textView3, i2, f6cVar, 1, 11.0f);
                textView3.setText(on6.M0(2131751712, null));
                linearLayout.addView(textView3, zdf.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, zdf.d(-1, -1.0f, v18.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new lm9(view);
    }
}
