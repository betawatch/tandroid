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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i94 extends tn9 {
    public boolean H;
    public int P;
    public int Q;
    public String R;
    public final /* synthetic */ n94 U;
    public final i84 c;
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
    public final h94 S = new h94(this);
    public int T = -1;

    public i94(n94 n94Var, Context context) {
        this.U = n94Var;
        this.h = context;
        i84 i84Var = new i84(context, n94Var.g1, new nc2(this, (byte) 26), new yx3(this, (byte) 8), n94Var.d2);
        this.c = i84Var;
        i84Var.setPadding(cn.M(10.0f), 0, cn.M(10.0f), cn.M(5.0f));
        i84Var.setClipToPadding(false);
        i84Var.j3.r = false;
        i84Var.setNestedScrollingEnabled(false);
        i84Var.setDrawSelection(false);
        i84Var.setOnTouchListener(new j84(this, (byte) 2));
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 7;
    }

    @Override // zn9
    public final int b() {
        int i = this.y;
        if (i != 1) {
            return i + 1;
        }
        return 2;
    }

    @Override // zn9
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
        return obj instanceof TLRPC.StickerSetCovered ? 3 : 2;
    }

    @Override // zn9
    public final void f() {
        int i;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        n94 n94Var = this.U;
        int i5 = n94Var.g1;
        f94 f94Var = n94Var.C0;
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
                sparseArray2.put(i8, uo6.G(this.e.count, "Stickers", new Object[0]));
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
                int i12 = (i10 / f94Var.d) + i4;
                TLRPC.Document document = (TLRPC.Document) arrayList.get(i9);
                sparseArray2.put(i11, document);
                ArrayList arrayList2 = arrayList;
                int i13 = i9;
                TLRPC.TL_messages_stickerSet q0 = i57.e0(i5).q0(i57.s0(document));
                if (q0 != null) {
                    sparseArray4.put(i11, q0);
                }
                sparseIntArray.put(i11, i12);
                i10++;
                i9 = i13 + 1;
                arrayList = arrayList2;
            }
            int ceil = (int) Math.ceil(i10 / f94Var.d);
            for (int i14 = 0; i14 < ceil; i14++) {
                sparseArray.put(i4 + i14, Integer.valueOf(i10));
            }
            this.y = (ceil * f94Var.d) + this.y;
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
                sparseArray2.put(i17, uo6.M0(2131744327, null));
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
                        int i25 = (i19 / f94Var.d) + i18;
                        ArrayList arrayList5 = arrayList4;
                        TLRPC.Document document2 = (TLRPC.Document) arrayList4.get(i21);
                        sparseArray2.put(i23, document2);
                        String str4 = str;
                        int i26 = i18;
                        TLRPC.TL_messages_stickerSet q02 = i57.e0(i2).q0(i57.s0(document2));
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
                int ceil2 = (int) Math.ceil(i19 / f94Var.d);
                for (int i28 = 0; i28 < ceil2; i28++) {
                    sparseArray.put(i27 + i28, Integer.valueOf(i19));
                }
                this.y = (f94Var.d * ceil2) + this.y;
                i = i27 + ceil2;
            }
            if (z2) {
                int i29 = this.y;
                this.y = i29 + 1;
                sparseArray2.put(i29, uo6.M0(2131744328, null));
                int i30 = i + 1;
                String str5 = (String) this.L.get(this.O);
                if (str5 != null) {
                    sparseArray3.put(this.y, str5);
                }
                int size5 = this.O.size();
                int i31 = 0;
                for (int i32 = 0; i32 < size5; i32++) {
                    int i33 = this.y + i31;
                    int i34 = (i31 / f94Var.d) + i30;
                    TLRPC.Document document3 = (TLRPC.Document) this.O.get(i32);
                    sparseArray2.put(i33, document3);
                    TLRPC.TL_messages_stickerSet q03 = i57.e0(i2).q0(i57.s0(document3));
                    if (q03 != null) {
                        sparseArray4.put(i33, q03);
                    }
                    sparseIntArray.put(i33, i34);
                    i31++;
                }
                int ceil3 = (int) Math.ceil(i31 / f94Var.d);
                for (int i35 = 0; i35 < ceil3; i35++) {
                    sparseArray.put(i30 + i35, Integer.valueOf(i31));
                }
                this.y = (ceil3 * f94Var.d) + this.y;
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        n94 n94Var = this.U;
        LongSparseArray longSparseArray = n94Var.D1;
        LongSparseArray longSparseArray2 = n94Var.C1;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        SparseArray sparseArray = this.r;
        boolean z = true;
        z = true;
        if (i2 == 0) {
            TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
            nlb nlbVar = (nlb) view;
            nlbVar.d(document, null, this.s.get(i), (String) this.x.get(i), false, false);
            if (!n94Var.n1.contains(document) && !n94Var.o1.contains(document)) {
                z = false;
            }
            nlbVar.setRecent(z);
            return;
        }
        Integer num = null;
        if (i2 == 1) {
            s94 s94Var = (s94) view;
            if (i != this.y) {
                s94Var.setHeight(cn.M(82.0f));
                return;
            }
            int i3 = this.w.get(i - 1, TLObject.FLAG_31);
            if (i3 == Integer.MIN_VALUE) {
                s94Var.setHeight(1);
                return;
            }
            Object obj = this.n.get(i3);
            if (obj instanceof TLRPC.TL_messages_stickerSet) {
                num = Integer.valueOf(((TLRPC.TL_messages_stickerSet) obj).documents.size());
            } else if (obj instanceof Integer) {
                num = (Integer) obj;
            }
            if (num == null) {
                s94Var.setHeight(1);
                return;
            } else if (num.intValue() == 0) {
                s94Var.setHeight(cn.M(8.0f));
                return;
            } else {
                int height = n94Var.h.getHeight() - (cn.M(82.0f) * ((int) Math.ceil(num.intValue() / n94Var.C0.d)));
                s94Var.setHeight(height > 0 ? height : 1);
                return;
            }
        }
        if (i2 == 2) {
            lmb lmbVar = (lmb) view;
            Object obj2 = sparseArray.get(i);
            if (!(obj2 instanceof TLRPC.TL_messages_stickerSet)) {
                if (obj2 instanceof String) {
                    lmbVar.a(0, (String) obj2);
                    lmbVar.c(0, null);
                    return;
                }
                return;
            }
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
            if (!TextUtils.isEmpty(this.R) && this.J.containsKey(tL_messages_stickerSet)) {
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                if (stickerSet != null) {
                    lmbVar.a(0, stickerSet.title);
                }
                lmbVar.c(this.R.length(), tL_messages_stickerSet.set.short_name);
                return;
            }
            Integer num2 = (Integer) this.K.get(tL_messages_stickerSet);
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            if (stickerSet2 != null && num2 != null) {
                lmbVar.b(stickerSet2.title, 0, null, num2.intValue(), !TextUtils.isEmpty(this.R) ? this.R.length() : 0);
            }
            lmbVar.c(0, null);
            return;
        }
        if (i2 == 3) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) sparseArray.get(i);
            ug4 ug4Var = (ug4) view;
            boolean z2 = longSparseArray2.indexOfKey(stickerSetCovered.set.id) >= 0;
            char c = longSparseArray.indexOfKey(stickerSetCovered.set.id) < 0 ? (char) 0 : (char) 1;
            if (z2) {
                if (ug4Var.r) {
                    longSparseArray2.remove(stickerSetCovered.set.id);
                    z2 = false;
                }
                if (c != 0 && !ug4Var.r) {
                    longSparseArray.remove(stickerSetCovered.set.id);
                }
            }
            ug4Var.b(z2, false);
            int C1 = TextUtils.isEmpty(this.R) ? -1 : cn.C1(stickerSetCovered.set.title, this.R);
            if (C1 >= 0) {
                ug4Var.c(stickerSetCovered, false, false, C1, this.R.length(), false);
                return;
            }
            ug4Var.c(stickerSetCovered, false, false, 0, 0, false);
            if (TextUtils.isEmpty(this.R) || cn.C1(stickerSetCovered.set.short_name, this.R) != 0) {
                return;
            }
            ug4Var.d(this.R.length(), stickerSetCovered.set.short_name);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        n94 n94Var = this.U;
        z6c z6cVar = n94Var.d2;
        boolean z = true;
        char c = 1;
        Context context = this.h;
        View view = null;
        switch (i) {
            case 0:
                view = new e94(context, z, z6cVar, c == true ? 1 : 0);
                break;
            case 1:
                view = new s94(context);
                break;
            case 2:
                view = new lmb(this.h, false, false, n94Var.d2, n94Var.l2);
                break;
            case 3:
                ug4 ug4Var = new ug4(17, n94Var.d2, this.h, false, true);
                ug4Var.setAddOnClickListener(new vk3(this, (byte) 10));
                view = ug4Var;
                break;
            case 4:
                view = new View(context);
                view.setLayoutParams(new ho9(-1, n94Var.f1));
                break;
            case 5:
                me meVar = new me((byte) 19, context, this);
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.stickers_empty);
                int i2 = d7c.xf;
                f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTranslationY(-cn.M(24.0f));
                meVar.addView(imageView, eff.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 28.0f));
                TextView textView = new TextView(context);
                pl4.u(16.0f, 2131747718, 1, textView, null);
                f8c.X(textView, i2, z6cVar);
                meVar.addView(textView, eff.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 9.0f));
                meVar.setLayoutParams(new ho9(-1, -2));
                view = meVar;
                break;
            case 7:
                ho9 ho9Var = new ho9(-1, cn.M(79.0f));
                view = this.c;
                view.setLayoutParams(ho9Var);
                break;
            case 8:
                view = new View(n94Var.getContext());
                view.setLayoutParams(new ho9(-1, cn.M(68.0f)));
                break;
        }
        return new en9(view);
    }
}
