// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p54 extends bh9 {
    public boolean H;
    public int P;
    public int Q;
    public String R;
    public final /* synthetic */ u54 U;
    public final q44 c;
    public long d;
    public TLRPC.StickerSet e;
    public ArrayList f;
    public final Context h;
    public int y;
    public final SparseArray n = new SparseArray();
    public final SparseArray r = new SparseArray();
    public final SparseArray s = new SparseArray();
    public final SparseIntArray w = new SparseIntArray();
    public final SparseArray x = new SparseArray();
    public ArrayList I = new ArrayList();
    public HashMap J = new HashMap();
    public HashMap K = new HashMap();
    public HashMap L = new HashMap();
    public ArrayList M = new ArrayList();
    public ArrayList N = new ArrayList();
    public ArrayList O = new ArrayList();
    public final o54 S = new o54(this);
    public int T = -1;

    public p54(u54 u54Var, Context context) {
        this.U = u54Var;
        this.h = context;
        q44 q44Var = new q44(context, u54Var.g1, new ga2(this, (byte) 26), new uu3(this, (byte) 8), u54Var.d2);
        this.c = q44Var;
        q44Var.setPadding(nm.M(10.0f), 0, nm.M(10.0f), nm.M(5.0f));
        q44Var.setClipToPadding(false);
        q44Var.j3.r = false;
        q44Var.setNestedScrollingEnabled(false);
        q44Var.setDrawSelection(false);
        q44Var.setOnTouchListener(new r44(this, (byte) 2));
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f == 7;
    }

    @Override // gh9
    public final int b() {
        int i = this.y;
        if (i != 1) {
            return i + 1;
        }
        return 2;
    }

    @Override // gh9
    public final int d(int i) {
        if (this.d != 0 && i == b() - 1) {
            return 8;
        }
        if (i == this.T) {
            return 7;
        }
        if (i == 0) {
            return 4;
        }
        if (i == 1 && this.y == 1) {
            return 5;
        }
        Object obj = this.r.get(i);
        if (obj == null) {
            return 1;
        }
        if (obj instanceof TLRPC.Document) {
            return 0;
        }
        return obj instanceof juc ? 3 : 2;
    }

    @Override // gh9
    public final void f() {
        int i;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        u54 u54Var = this.U;
        int i5 = u54Var.g1;
        m54 m54Var = u54Var.C0;
        this.T = -1;
        SparseArray sparseArray = this.n;
        sparseArray.clear();
        SparseIntArray sparseIntArray = this.w;
        sparseIntArray.clear();
        SparseArray sparseArray2 = this.r;
        sparseArray2.clear();
        SparseArray sparseArray3 = this.x;
        sparseArray3.clear();
        this.y = 0;
        int size = this.K.size() + this.I.size();
        this.c.j3.O(false);
        long j = this.d;
        String str = "";
        SparseArray sparseArray4 = this.s;
        if (j != 0) {
            ArrayList arrayList = this.f;
            int i6 = this.y;
            this.y = i6 + 1;
            sparseArray2.put(i6, "search");
            if (size > 0) {
                int i7 = this.y;
                this.y = i7 + 1;
                this.T = i7;
                sparseArray2.put(i7, "packs");
                int i8 = this.y;
                this.y = i8 + 1;
                sparseArray2.put(i8, fj6.G(this.e.count, "Stickers", new Object[0]));
                i4 = 3;
            } else {
                i4 = 1;
            }
            String str2 = (String) this.L.get(arrayList);
            if (str2 != null && !"".equals(str2)) {
                sparseArray3.put(this.y, str2);
            }
            int size2 = arrayList.size();
            int i9 = 0;
            int i10 = 0;
            while (i9 < size2) {
                int i11 = this.y + i10;
                int i12 = (i10 / m54Var.d) + i4;
                TLRPC.Document document = (TLRPC.Document) arrayList.get(i9);
                sparseArray2.put(i11, document);
                ArrayList arrayList2 = arrayList;
                int i13 = i9;
                TLRPC.TL_messages_stickerSet q0 = zz6.e0(i5).q0(zz6.s0(document));
                if (q0 != null) {
                    sparseArray4.put(i11, q0);
                }
                sparseIntArray.put(i11, i12);
                i10++;
                i9 = i13 + 1;
                arrayList = arrayList2;
            }
            int ceil = (int) Math.ceil(i10 / m54Var.d);
            for (int i14 = 0; i14 < ceil; i14++) {
                sparseArray.put(i4 + i14, Integer.valueOf(i10));
            }
            this.y = (ceil * m54Var.d) + this.y;
        } else {
            boolean isEmpty = this.M.isEmpty();
            ArrayList arrayList3 = this.O;
            boolean z3 = (arrayList3 == null || arrayList3.isEmpty()) ? false : true;
            int i15 = this.y;
            this.y = i15 + 1;
            sparseArray2.put(i15, "search");
            if (size > 0) {
                int i16 = this.y;
                this.y = i16 + 1;
                this.T = i16;
                sparseArray2.put(i16, "packs");
                i = 2;
            } else {
                i = 1;
            }
            if (isEmpty) {
                i2 = i5;
                z = isEmpty;
                z2 = z3;
                i3 = size;
            } else {
                int i17 = this.y;
                this.y = i17 + 1;
                sparseArray2.put(i17, fj6.M0(2131744294, null));
                int i18 = i + 1;
                int size3 = this.M.size();
                int i19 = 0;
                int i20 = 0;
                while (true) {
                    i2 = i5;
                    if (i20 >= size3) {
                        break;
                    }
                    ArrayList arrayList4 = (ArrayList) this.M.get(i20);
                    boolean z4 = isEmpty;
                    String str3 = (String) this.L.get(arrayList4);
                    if (str3 != null && !str.equals(str3)) {
                        sparseArray3.put(this.y + i19, str3);
                        str = str3;
                    }
                    int size4 = arrayList4.size();
                    boolean z5 = z3;
                    int i21 = 0;
                    while (i21 < size4) {
                        int i22 = size4;
                        int i23 = this.y + i19;
                        int i24 = size;
                        int i25 = (i19 / m54Var.d) + i18;
                        ArrayList arrayList5 = arrayList4;
                        TLRPC.Document document2 = (TLRPC.Document) arrayList4.get(i21);
                        sparseArray2.put(i23, document2);
                        String str4 = str;
                        int i26 = i18;
                        TLRPC.TL_messages_stickerSet q02 = zz6.e0(i2).q0(zz6.s0(document2));
                        if (q02 != null) {
                            sparseArray4.put(i23, q02);
                        }
                        sparseIntArray.put(i23, i25);
                        i19++;
                        i21++;
                        size4 = i22;
                        size = i24;
                        arrayList4 = arrayList5;
                        i18 = i26;
                        str = str4;
                    }
                    i20++;
                    i5 = i2;
                    isEmpty = z4;
                    z3 = z5;
                }
                z = isEmpty;
                z2 = z3;
                i3 = size;
                int i27 = i18;
                int ceil2 = (int) Math.ceil(i19 / m54Var.d);
                for (int i28 = 0; i28 < ceil2; i28++) {
                    sparseArray.put(i27 + i28, Integer.valueOf(i19));
                }
                this.y = (m54Var.d * ceil2) + this.y;
                i = i27 + ceil2;
            }
            if (z2) {
                int i29 = this.y;
                this.y = i29 + 1;
                sparseArray2.put(i29, fj6.M0(2131744295, null));
                int i30 = i + 1;
                String str5 = (String) this.L.get(this.O);
                if (str5 != null) {
                    sparseArray3.put(this.y, str5);
                }
                int size5 = this.O.size();
                int i31 = 0;
                for (int i32 = 0; i32 < size5; i32++) {
                    int i33 = this.y + i31;
                    int i34 = (i31 / m54Var.d) + i30;
                    TLRPC.Document document3 = (TLRPC.Document) this.O.get(i32);
                    sparseArray2.put(i33, document3);
                    TLRPC.TL_messages_stickerSet q03 = zz6.e0(i2).q0(zz6.s0(document3));
                    if (q03 != null) {
                        sparseArray4.put(i33, q03);
                    }
                    sparseIntArray.put(i33, i34);
                    i31++;
                }
                int ceil3 = (int) Math.ceil(i31 / m54Var.d);
                for (int i35 = 0; i35 < ceil3; i35++) {
                    sparseArray.put(i30 + i35, Integer.valueOf(i31));
                }
                this.y = (ceil3 * m54Var.d) + this.y;
            }
            if (z && !z2 && i3 == 0) {
                this.y = 1;
            }
        }
        super.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r8 != 0) goto L23;
     */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        u54 u54Var = this.U;
        LongSparseArray longSparseArray = u54Var.D1;
        LongSparseArray longSparseArray2 = u54Var.C1;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        SparseArray sparseArray = this.r;
        boolean z = true;
        z = true;
        if (i2 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            qcb qcbVar = (qcb) view;
            qcbVar.d(document, null, this.s.get(i), (String) this.x.get(i), false, false);
            if (!u54Var.n1.contains(document) && !u54Var.o1.contains(document)) {
                z = false;
            }
            qcbVar.setRecent(z);
            return;
        }
        Integer num = null;
        if (i2 == 1) {
            z54 z54Var = (z54) view;
            if (i != this.y) {
                z54Var.setHeight(nm.M(82.0f));
                return;
            }
            int i3 = this.w.get(i - 1, TLObject.FLAG_31);
            if (i3 == Integer.MIN_VALUE) {
                z54Var.setHeight(1);
                return;
            }
            Object obj = this.n.get(i3);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                num = Integer.valueOf(((TLRPC.TL_messages_stickerSet) obj).documents.size());
            } else if (obj instanceof Integer) {
                num = (Integer) obj;
            }
            if (num == null) {
                z54Var.setHeight(1);
                return;
            } else if (num.intValue() == 0) {
                z54Var.setHeight(nm.M(8.0f));
                return;
            } else {
                int height = u54Var.h.getHeight() - (nm.M(82.0f) * ((int) Math.ceil(num.intValue() / u54Var.C0.d)));
                z54Var.setHeight(height > 0 ? height : 1);
                return;
            }
        }
        if (i2 == 2) {
            odb odbVar = (odb) view;
            Object obj2 = sparseArray.get(i);
            if (!(obj2 instanceof TLRPC.TL_messages_stickerSet)) {
                if (obj2 instanceof String) {
                    odbVar.a(0, (String) obj2);
                    odbVar.c(0, null);
                    return;
                }
                return;
            }
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            if (!TextUtils.isEmpty(this.R) && this.J.containsKey(tL_messages_stickerSet)) {
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                if (stickerSet != null) {
                    odbVar.a(0, stickerSet.title);
                }
                odbVar.c(this.R.length(), tL_messages_stickerSet.set.short_name);
                return;
            }
            Integer num2 = (Integer) this.K.get(tL_messages_stickerSet);
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            if (stickerSet2 != null && num2 != null) {
                odbVar.b(stickerSet2.title, 0, null, num2.intValue(), !TextUtils.isEmpty(this.R) ? this.R.length() : 0);
            }
            odbVar.c(0, null);
            return;
        }
        if (i2 == 3) {
            juc jucVar = (juc) sparseArray.get(i);
            yc4 yc4Var = (yc4) view;
            boolean z2 = longSparseArray2.indexOfKey(jucVar.set.id) >= 0;
            char c = longSparseArray.indexOfKey(jucVar.set.id) < 0 ? (char) 0 : (char) 1;
            if (z2) {
                if (yc4Var.r) {
                    longSparseArray2.remove(jucVar.set.id);
                    z2 = false;
                }
                if (c != 0 && !yc4Var.r) {
                    longSparseArray.remove(jucVar.set.id);
                }
            }
            yc4Var.b(z2, false);
            int C1 = TextUtils.isEmpty(this.R) ? -1 : nm.C1(jucVar.set.title, this.R);
            if (C1 >= 0) {
                yc4Var.c(jucVar, false, false, C1, this.R.length(), false);
                return;
            }
            yc4Var.c(jucVar, false, false, 0, 0, false);
            if (TextUtils.isEmpty(this.R) || nm.C1(jucVar.set.short_name, this.R) != 0) {
                return;
            }
            yc4Var.d(this.R.length(), jucVar.set.short_name);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        u54 u54Var = this.U;
        ule uleVar = u54Var.d2;
        boolean z = true;
        char c = 1;
        Context context = this.h;
        View view = null;
        switch (i) {
            case 0:
                view = new l54(context, z, uleVar, c == true ? 1 : 0);
                break;
            case 1:
                view = new z54(context);
                break;
            case 2:
                view = new odb(this.h, false, false, u54Var.d2, u54Var.l2);
                break;
            case 3:
                yc4 yc4Var = new yc4(17, u54Var.d2, this.h, false, true);
                yc4Var.setAddOnClickListener(new uh3(this, (byte) 10));
                view = yc4Var;
                break;
            case 4:
                view = new View(context);
                view.setLayoutParams(new oh9(-1, u54Var.f1));
                break;
            case 5:
                ie ieVar = new ie((byte) 20, context, this);
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.stickers_empty);
                int i2 = yle.xf;
                ane.s(imageView, i2, uleVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTranslationY(-nm.M(24.0f));
                ieVar.addView(imageView, euh.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 28.0f));
                TextView textView = new TextView(context);
                sh4.u(16.0f, 2131747685, 1, textView, null);
                ane.X(textView, i2, uleVar);
                ieVar.addView(textView, euh.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 9.0f));
                ieVar.setLayoutParams(new oh9(-1, -2));
                view = ieVar;
                break;
            case 7:
                oh9 oh9Var = new oh9(-1, nm.M(79.0f));
                view = this.c;
                view.setLayoutParams(oh9Var);
                break;
            case 8:
                view = new View(u54Var.getContext());
                view.setLayoutParams(new oh9(-1, nm.M(68.0f)));
                break;
        }
        return new mg9(view);
    }
}
