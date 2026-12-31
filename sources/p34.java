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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p34 extends qb9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ w34 w;

    public p34(w34 w34Var, Context context) {
        this.w = w34Var;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return rc9Var.a instanceof rb9;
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
        w34 w34Var = this.w;
        ArrayList arrayList = w34Var.h1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = w34Var.K1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = w34Var.J1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = w34Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pm.q.x;
            }
            this.d = measuredWidth / pm.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = w34Var.I1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? w34Var.M1 : "recent".equals(obj2) ? w34Var.J1 : w34Var.K1;
            }
            indexOf = arrayList.indexOf((dpd) obj2);
            i2 = w34Var.I1;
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
        dpd dpdVar;
        ArrayList<TLRPC.Document> arrayList;
        Object obj;
        int i2;
        w34 w34Var;
        HashMap hashMap;
        int i3;
        w34 w34Var2 = this.w;
        int i4 = w34Var2.g1;
        if (w34Var2.V2) {
            return;
        }
        int measuredWidth = w34Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = pm.q.x;
        }
        int M = measuredWidth / pm.M(72.0f);
        this.d = M;
        w34Var2.I0.x1(M);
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
        ArrayList arrayList2 = w34Var2.h1;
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
                w34Var = w34Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    cw6 e0 = cw6.e0(i4);
                    SharedPreferences sharedPreferences = gg7.w1(i4).e4;
                    ArrayList arrayList3 = e0.w0[i5];
                    if (w34Var2.q1.isEmpty()) {
                        i = i8;
                    } else {
                        int i10 = i8;
                        if (sharedPreferences.getLong("featured_hidden", 0L) != ((szc) arrayList3.get(i5)).set.id) {
                            int i11 = this.s;
                            this.s = i11 + 1;
                            sparseArray2.put(i11, "trend1");
                            int i12 = this.s;
                            this.s = i12 + 1;
                            sparseArray2.put(i12, "trend2");
                            i7 += 2;
                            w34Var = w34Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    w34Var = w34Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = w34Var2.o1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = w34Var2.n1;
                        if (!arrayList.isEmpty() && !w34Var2.U2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            dpd dpdVar2 = (dpd) arrayList2.get(i);
                            ArrayList<TLRPC.Document> arrayList4 = dpdVar2.documents;
                            if (!z && !w34Var2.U2) {
                                ArrayList<TLRPC.Document> arrayList5 = new ArrayList<>(arrayList4);
                                arrayList5.add(0, new TLRPC.TL_documentEmpty());
                                arrayList4 = arrayList5;
                                z = true;
                            }
                            hashMap2.put(dpdVar2, Integer.valueOf(this.s));
                            ArrayList<TLRPC.Document> arrayList6 = arrayList4;
                            dpdVar = dpdVar2;
                            arrayList = arrayList6;
                            obj = null;
                            i2 = i4;
                            if (i == w34Var2.i1) {
                                w34Var2.j1 = this.s;
                                if (arrayList.isEmpty()) {
                                    sparseArray.put(i7, dpdVar);
                                    int i13 = i7 + 1;
                                    sparseIntArray.put(this.s, i7);
                                    sparseArray.put(i13, dpdVar);
                                    i7 += 2;
                                    sparseIntArray.put(this.s + 1, i13);
                                    int i14 = this.s;
                                    this.s = i14 + 1;
                                    sparseArray2.put(i14, dpdVar);
                                    int i15 = this.s;
                                    this.s = i15 + 1;
                                    sparseArray2.put(i15, "group");
                                    w34Var = w34Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                w34Var = w34Var2;
                                int ceil = (int) Math.ceil(arrayList.size() / this.d);
                                int i16 = this.s;
                                if (dpdVar != null) {
                                    sparseArray2.put(i16, dpdVar);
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
                                    if (dpdVar != null) {
                                        sparseArray3.put(i19, dpdVar);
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
                                    if (dpdVar != null) {
                                        sparseArray.put(i7 + i20, dpdVar);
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
                            w34Var = w34Var2;
                        }
                        w34Var = w34Var2;
                        i2 = i4;
                    }
                    dpdVar = null;
                    i2 = i4;
                    if (i == w34Var2.i1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    w34Var = w34Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            w34Var2 = w34Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // vb9
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // vb9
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

    @Override // vb9
    public final void f() {
        G();
        super.f();
    }

    @Override // vb9
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        w34 w34Var = this.w;
        int i2 = w34Var.g1;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            p5b p5bVar = (p5b) view;
            p5bVar.d(document, null, this.n.get(i), null, false, false);
            p5bVar.setRecent(w34Var.n1.contains(document));
            return;
        }
        ArrayList<TLRPC.Document> arrayList = null;
        if (i3 == 1) {
            b44 b44Var = (b44) view;
            if (i != this.s) {
                b44Var.setHeight(pm.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                b44Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof dpd) {
                arrayList = ((dpd) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? w34Var.n1 : w34Var.o1;
            }
            if (arrayList == null) {
                b44Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                b44Var.setHeight(pm.M(8.0f));
                return;
            } else {
                int height = w34Var.h.getHeight() - (pm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                b44Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((k6b) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((n6b) view).b(rf6.M0(cw6.e0(i2).v0 ? 2131750755 : 2131750756, null), R.drawable.msg_close, rf6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        n6b n6bVar = (n6b) view;
        n6bVar.setHeaderOnClick(null);
        if (i == w34Var.j1) {
            int i5 = (w34Var.k1 && w34Var.l1 == null) ? 0 : w34Var.l1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            iqb O0 = w34Var.N1 != null ? gg7.w1(i2).O0(Long.valueOf(w34Var.N1.id)) : null;
            n6bVar.a(i5, rf6.a0("CurrentGroupStickers", null, 2131751617, O0 != null ? O0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof dpd) {
            final dpd dpdVar = (dpd) obj2;
            rzc rzcVar = dpdVar.set;
            if (rzcVar != null) {
                n6bVar.a(0, rzcVar.title);
                if (dpdVar.set.creator && !w34Var.U2) {
                    n6bVar.setEdit(new View.OnClickListener(this) { // from class: n34
                        public final /* synthetic */ p34 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            dpd dpdVar2 = dpdVar;
                            p34 p34Var = this.b;
                            switch (b2) {
                                case 0:
                                    p34Var.w.x1.w(dpdVar2.set, null, true);
                                    break;
                                default:
                                    p34Var.w.x1.w(dpdVar2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                n6bVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: n34
                    public final /* synthetic */ p34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        dpd dpdVar2 = dpdVar;
                        p34 p34Var = this.b;
                        switch (b2) {
                            case 0:
                                p34Var.w.x1.w(dpdVar2.set, null, true);
                                break;
                            default:
                                p34Var.w.x1.w(dpdVar2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == w34Var.n1) {
            n6bVar.b(rf6.M0(2131745895, null), R.drawable.msg_close, rf6.M0(2131751986, null), 0, 0);
        } else if (obj2 == w34Var.o1) {
            n6bVar.a(0, rf6.M0(2131750764, null));
        } else if (obj2 == w34Var.p1) {
            n6bVar.a(0, rf6.M0(2131746480, null));
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        w34 w34Var = this.w;
        wue wueVar = w34Var.d2;
        final byte b = 2;
        final byte b2 = 0;
        final byte b3 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new o34(context, z ? 1 : 0, wueVar, b2);
                break;
            case 1:
                view = new b44(context);
                break;
            case 2:
                n6b n6bVar = new n6b(this.c, false, false, w34Var.d2, w34Var.l2);
                n6bVar.setOnIconClickListener(new ug3(this, n6bVar, (byte) 9));
                view = n6bVar;
                break;
            case 3:
                k6b k6bVar = new k6b(context);
                k6bVar.setOrientation(1);
                TextView textView = new TextView(context);
                bwe.X(textView, ave.If, null);
                os2.q(14.0f, 1, 2131749038, textView, null);
                k6bVar.addView(textView, g2i.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                k6bVar.a = textView2;
                textView2.setPadding(pm.M(17.0f), 0, pm.M(17.0f), 0);
                textView2.setGravity(17);
                of4.x(textView2, ave.Bi, null, 1, 14.0f);
                textView2.setBackground(sue.f(ave.xi, 4.0f));
                textView2.setText(rf6.M0(2131752039, null).toUpperCase());
                k6bVar.addView(textView2, g2i.t(-2, 28, 51, 17, 10, 14, 8));
                k6bVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: m34
                    public final /* synthetic */ p34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b4 = b2;
                        p34 p34Var = this.b;
                        switch (b4) {
                            case 0:
                                w34 w34Var2 = p34Var.w;
                                a34 a34Var = w34Var2.x1;
                                if (a34Var != null) {
                                    a34Var.x(w34Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                w34 w34Var3 = p34Var.w;
                                int i2 = w34Var3.g1;
                                ArrayList arrayList = cw6.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    gg7.w1(i2).e4.edit().putLong("featured_hidden", ((szc) arrayList.get(0)).set.id).commit();
                                    p34 p34Var2 = w34Var3.C0;
                                    if (p34Var2 != null) {
                                        p34Var2.q(1, 2);
                                    }
                                    w34Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = p34Var.w.c2;
                                if (eVar instanceof wu1) {
                                    ((wu1) eVar).ya();
                                    break;
                                }
                                break;
                        }
                    }
                });
                k6bVar.setLayoutParams(new dc9(-1, -2));
                view = k6bVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new dc9(-1, w34Var.f1));
                view = view2;
                break;
            case 5:
                n6b n6bVar2 = new n6b(this.c, false, false, w34Var.d2, w34Var.l2);
                n6bVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: m34
                    public final /* synthetic */ p34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b3;
                        p34 p34Var = this.b;
                        switch (b4) {
                            case 0:
                                w34 w34Var2 = p34Var.w;
                                a34 a34Var = w34Var2.x1;
                                if (a34Var != null) {
                                    a34Var.x(w34Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                w34 w34Var3 = p34Var.w;
                                int i2 = w34Var3.g1;
                                ArrayList arrayList = cw6.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    gg7.w1(i2).e4.edit().putLong("featured_hidden", ((szc) arrayList.get(0)).set.id).commit();
                                    p34 p34Var2 = w34Var3.C0;
                                    if (p34Var2 != null) {
                                        p34Var2.q(1, 2);
                                    }
                                    w34Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = p34Var.w.c2;
                                if (eVar instanceof wu1) {
                                    ((wu1) eVar).ya();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = n6bVar2;
                break;
            case 6:
                u34 u34Var = new u34(w34Var, false);
                w34Var.J0 = u34Var;
                pv pvVar = new pv(w34Var, context, u34Var);
                pvVar.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), 0);
                pvVar.setClipToPadding(false);
                pvVar.i(new di3(b));
                pvVar.setOnItemClickListener(new t(this, (byte) 26));
                pvVar.setLayoutParams(new dc9(-1, pm.M(52.0f)));
                view = pvVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = pm.M(13.0f);
                int i2 = ave.yf;
                ShapeDrawable Z = ave.Z(M, ave.q1(0.12f, w34Var.x(i2)));
                xve K = bwe.K(0.12f, i2);
                linearLayout.setBackground(Z);
                bwe.j(linearLayout, Z, K, null, wueVar);
                u8i.b(linearLayout, 0.1f, 1.5f);
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: m34
                    public final /* synthetic */ p34 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b;
                        p34 p34Var = this.b;
                        switch (b4) {
                            case 0:
                                w34 w34Var2 = p34Var.w;
                                a34 a34Var = w34Var2.x1;
                                if (a34Var != null) {
                                    a34Var.x(w34Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                w34 w34Var3 = p34Var.w;
                                int i22 = w34Var3.g1;
                                ArrayList arrayList = cw6.e0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    gg7.w1(i22).e4.edit().putLong("featured_hidden", ((szc) arrayList.get(0)).set.id).commit();
                                    p34 p34Var2 = w34Var3.C0;
                                    if (p34Var2 != null) {
                                        p34Var2.q(1, 2);
                                    }
                                    w34Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = p34Var.w.c2;
                                if (eVar instanceof wu1) {
                                    ((wu1) eVar).ya();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                bwe.s(imageView, i2, wueVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, g2i.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                of4.x(textView3, i2, wueVar, 1, 11.0f);
                textView3.setText(rf6.M0(2131751676, null));
                linearLayout.addView(textView3, g2i.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, g2i.d(-1, -1.0f, ws7.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new bb9(view);
    }
}
