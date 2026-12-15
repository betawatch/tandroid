// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hm9 extends wz0 {
    public static final /* synthetic */ int f2 = 0;
    public final String O1;
    public final gm9 P1;
    public final HorizontalScrollView Q1;
    public final ql9 R1;
    public final ql9 S1;
    public final ql9 T1;
    public final ql9 U1;
    public final c3b V1;
    public boolean W1;
    public m1b X1;
    public b1b Y1;
    public g82 Z1;
    public op1 a2;
    public final HashSet b2;
    public boolean c2;
    public zb d2;
    public boolean e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm9(final Context context, String str, final gm9 gm9Var) {
        super(2, (ayb) null, context, false);
        final byte b = 2;
        final byte b2 = 0;
        this.b2 = new HashSet();
        this.A1 = bm.M(12.0f);
        G();
        this.O1 = str;
        this.P1 = gm9Var;
        this.k1.setTitle(E0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(bm.M(11.0f), bm.M(6.0f), bm.M(11.0f), bm.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.Q1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        ql9 ql9Var = new ql9(context, this.H0);
        this.R1 = ql9Var;
        ql9Var.setSorting(gm9Var.c.q);
        linearLayout.addView(ql9Var, j3f.t(-2, -2, 16, 0, 0, 6, 0));
        ql9Var.setOnClickListener(new ly8(this, gm9Var, (byte) 7));
        ql9 ql9Var2 = new ql9(context, this.H0);
        this.S1 = ql9Var2;
        ql9Var2.setValue(ii6.M0(2131750338, null));
        linearLayout.addView(ql9Var2, j3f.t(-2, -2, 16, 0, 0, 6, 0));
        ql9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: fm9
            public final /* synthetic */ hm9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                final gm9 gm9Var2 = gm9Var;
                hm9 hm9Var = this.b;
                switch (b3) {
                    case 0:
                        yl9 yl9Var = gm9Var2.c;
                        if (!yl9Var.g.isEmpty()) {
                            final t06 t06Var = new t06(hm9Var.c, hm9Var.H0, hm9Var.S1, false, true, false);
                            t06Var.t = false;
                            t06Var.q0 = true;
                            t06Var.d0(0.0f, bm.M(-8.0f));
                            t06Var.i0 = true;
                            t06Var.p = new uo1(t06Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(yl9Var.g);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: zl9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    gm9 gm9Var3 = gm9Var2;
                                    switch (b5) {
                                        case 0:
                                            Integer num = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            int i = hm9Var.a;
                            Context context2 = context;
                            e64 e64Var = new e64(context2, i, 0, false, new smc() { // from class: am9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    ArrayList arrayList2 = arrayList;
                                    gm9 gm9Var3 = gm9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            yl9 yl9Var2 = gm9Var3.c;
                                            boolean isEmpty = yl9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i2 = 0;
                                            while (i2 < size) {
                                                Object obj3 = arrayList2.get(i2);
                                                i2++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yl9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || qs9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) yl9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = sl9.b;
                                                    iic M = iic.M(sl9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList3.add(M);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = ii6.M0(2131749947, null);
                                                int i4 = ol9.b;
                                                iic M2 = iic.M(ol9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            yl9 yl9Var3 = gm9Var3.c;
                                            boolean isEmpty2 = yl9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList2.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yl9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || qs9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) yl9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = ll9.b;
                                                    iic M3 = iic.M(ll9.class);
                                                    M3.H = stargiftattributebackdrop;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ii6.M0(2131749953, null);
                                                int i7 = ol9.b;
                                                iic M4 = iic.M(ol9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            yl9 yl9Var4 = gm9Var3.c;
                                            boolean isEmpty3 = yl9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList2.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = yl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || qs9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) yl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = vl9.b;
                                                    iic M5 = iic.M(vl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ii6.M0(2131749945, null);
                                                int i10 = ol9.b;
                                                iic M6 = iic.M(ol9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new xmc() { // from class: bm9
                                @Override // xmc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b5 = b4;
                                    int i2 = 0;
                                    t06 t06Var2 = t06Var;
                                    gm9 gm9Var3 = gm9Var2;
                                    iic iicVar = (iic) obj;
                                    switch (b5) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) iicVar.H).document.id;
                                            boolean contains = gm9Var3.c.k.contains(Long.valueOf(j));
                                            yl9 yl9Var2 = gm9Var3.c;
                                            if (contains) {
                                                yl9Var2.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yl9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = yl9Var2.g;
                                                    int size = arrayList2.size();
                                                    while (i2 < size) {
                                                        Object obj3 = arrayList2.get(i2);
                                                        i2++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            yl9Var2.r();
                                            t06Var2.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) iicVar.H).backdrop_id;
                                            boolean contains2 = gm9Var3.c.l.contains(Integer.valueOf(i3));
                                            yl9 yl9Var3 = gm9Var3.c;
                                            if (contains2) {
                                                yl9Var3.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = yl9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = yl9Var3.h;
                                                    int size2 = arrayList3.size();
                                                    while (i2 < size2) {
                                                        Object obj4 = arrayList3.get(i2);
                                                        i2++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i3) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i3));
                                                }
                                            }
                                            yl9Var3.r();
                                            t06Var2.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) iicVar.H).document.id;
                                            boolean contains3 = gm9Var3.c.m.contains(Long.valueOf(j3));
                                            yl9 yl9Var4 = gm9Var3.c;
                                            if (contains3) {
                                                yl9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yl9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i2 < size3) {
                                                        Object obj5 = arrayList4.get(i2);
                                                        i2++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            yl9Var4.r();
                                            t06Var2.v();
                                            break;
                                    }
                                }
                            }, null, hm9Var.H0, (byte) 1);
                            e64Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            gzb.s(imageView, eyb.z8, hm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, j3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var = new yw3(context2, hm9Var.H0);
                            yw3Var.setTextSize(1, 16.0f);
                            yw3Var.setInputType(573441);
                            yw3Var.setRawInputType(573441);
                            gzb.D(yw3Var, eyb.u6, hm9Var.H0);
                            gzb.l(yw3Var, 30, eyb.A6, hm9Var.H0);
                            yw3Var.setCursorSize(bm.M(19.0f));
                            yw3Var.setCursorWidth(1.5f);
                            yw3Var.setHint(ii6.M0(2131749946, null));
                            gzb.X(yw3Var, eyb.y8, hm9Var.H0);
                            yw3Var.setBackground(null);
                            frameLayout.addView(yw3Var, j3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var.addTextChangedListener(new b00(strArr, e64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                t06Var.r(frameLayout, j3f.o(-1, 44));
                                t06Var.k();
                            }
                            if (!yl9Var.k.isEmpty()) {
                                t06Var.b(R.drawable.msg_select, ii6.M0(2131745304, null), new cm9(gm9Var2, (byte) 0), false);
                            }
                            t06Var.q(e64Var);
                            t06Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        yl9 yl9Var2 = gm9Var2.c;
                        if (!yl9Var2.h.isEmpty()) {
                            final t06 t06Var2 = new t06(hm9Var.c, hm9Var.H0, hm9Var.T1, false, true, false);
                            t06Var2.t = false;
                            t06Var2.q0 = true;
                            t06Var2.d0(0.0f, bm.M(-8.0f));
                            t06Var2.i0 = true;
                            t06Var2.p = new uo1(t06Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(yl9Var2.h);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: zl9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    gm9 gm9Var3 = gm9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            int i2 = hm9Var.a;
                            Context context3 = context;
                            e64 e64Var2 = new e64(context3, i2, 0, false, new smc() { // from class: am9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    gm9 gm9Var3 = gm9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            yl9 yl9Var22 = gm9Var3.c;
                                            boolean isEmpty = yl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || qs9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) yl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = sl9.b;
                                                    iic M = iic.M(sl9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList3.add(M);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = ii6.M0(2131749947, null);
                                                int i4 = ol9.b;
                                                iic M2 = iic.M(ol9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            yl9 yl9Var3 = gm9Var3.c;
                                            boolean isEmpty2 = yl9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yl9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || qs9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) yl9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = ll9.b;
                                                    iic M3 = iic.M(ll9.class);
                                                    M3.H = stargiftattributebackdrop;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ii6.M0(2131749953, null);
                                                int i7 = ol9.b;
                                                iic M4 = iic.M(ol9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            yl9 yl9Var4 = gm9Var3.c;
                                            boolean isEmpty3 = yl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = yl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || qs9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) yl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = vl9.b;
                                                    iic M5 = iic.M(vl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ii6.M0(2131749945, null);
                                                int i10 = ol9.b;
                                                iic M6 = iic.M(ol9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new xmc() { // from class: bm9
                                @Override // xmc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i22 = 0;
                                    t06 t06Var22 = t06Var2;
                                    gm9 gm9Var3 = gm9Var2;
                                    iic iicVar = (iic) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) iicVar.H).document.id;
                                            boolean contains = gm9Var3.c.k.contains(Long.valueOf(j));
                                            yl9 yl9Var22 = gm9Var3.c;
                                            if (contains) {
                                                yl9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yl9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            yl9Var22.r();
                                            t06Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) iicVar.H).backdrop_id;
                                            boolean contains2 = gm9Var3.c.l.contains(Integer.valueOf(i3));
                                            yl9 yl9Var3 = gm9Var3.c;
                                            if (contains2) {
                                                yl9Var3.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = yl9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = yl9Var3.h;
                                                    int size2 = arrayList3.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList3.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i3) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i3));
                                                }
                                            }
                                            yl9Var3.r();
                                            t06Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) iicVar.H).document.id;
                                            boolean contains3 = gm9Var3.c.m.contains(Long.valueOf(j3));
                                            yl9 yl9Var4 = gm9Var3.c;
                                            if (contains3) {
                                                yl9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yl9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            yl9Var4.r();
                                            t06Var22.v();
                                            break;
                                    }
                                }
                            }, null, hm9Var.H0, (byte) 2);
                            e64Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            gzb.s(imageView2, eyb.z8, hm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, j3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var2 = new yw3(context3, hm9Var.H0);
                            yw3Var2.setTextSize(1, 16.0f);
                            yw3Var2.setInputType(573441);
                            yw3Var2.setRawInputType(573441);
                            gzb.D(yw3Var2, eyb.u6, hm9Var.H0);
                            gzb.l(yw3Var2, 30, eyb.A6, hm9Var.H0);
                            yw3Var2.setCursorSize(bm.M(19.0f));
                            yw3Var2.setCursorWidth(1.5f);
                            yw3Var2.setHint(ii6.M0(2131749946, null));
                            gzb.X(yw3Var2, eyb.y8, hm9Var.H0);
                            yw3Var2.setBackground(null);
                            frameLayout2.addView(yw3Var2, j3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var2.addTextChangedListener(new b00(strArr2, e64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                t06Var2.r(frameLayout2, j3f.o(-1, 44));
                                t06Var2.k();
                            }
                            if (!yl9Var2.l.isEmpty()) {
                                t06Var2.b(R.drawable.msg_select, ii6.M0(2131745304, null), new cm9(gm9Var2, (byte) 1), false);
                            }
                            t06Var2.q(e64Var2);
                            t06Var2.c0();
                            break;
                        }
                        break;
                    default:
                        yl9 yl9Var3 = gm9Var2.c;
                        if (!yl9Var3.i.isEmpty()) {
                            final t06 t06Var3 = new t06(hm9Var.c, hm9Var.H0, hm9Var.U1, false, true, false);
                            t06Var3.t = false;
                            t06Var3.q0 = true;
                            t06Var3.d0(0.0f, bm.M(-8.0f));
                            t06Var3.i0 = true;
                            t06Var3.p = new uo1(t06Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(yl9Var3.i);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: zl9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    gm9 gm9Var3 = gm9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            Context context4 = context;
                            e64 e64Var3 = new e64(context4, hm9Var.a, 0, false, new smc() { // from class: am9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    gm9 gm9Var3 = gm9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            yl9 yl9Var22 = gm9Var3.c;
                                            boolean isEmpty = yl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || qs9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) yl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = sl9.b;
                                                    iic M = iic.M(sl9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ii6.M0(2131749947, null);
                                                int i4 = ol9.b;
                                                iic M2 = iic.M(ol9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            yl9 yl9Var32 = gm9Var3.c;
                                            boolean isEmpty2 = yl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || qs9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) yl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = ll9.b;
                                                    iic M3 = iic.M(ll9.class);
                                                    M3.H = stargiftattributebackdrop;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ii6.M0(2131749953, null);
                                                int i7 = ol9.b;
                                                iic M4 = iic.M(ol9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            yl9 yl9Var4 = gm9Var3.c;
                                            boolean isEmpty3 = yl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = yl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || qs9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) yl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = vl9.b;
                                                    iic M5 = iic.M(vl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ii6.M0(2131749945, null);
                                                int i10 = ol9.b;
                                                iic M6 = iic.M(ol9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new xmc() { // from class: bm9
                                @Override // xmc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i22 = 0;
                                    t06 t06Var22 = t06Var3;
                                    gm9 gm9Var3 = gm9Var2;
                                    iic iicVar = (iic) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) iicVar.H).document.id;
                                            boolean contains = gm9Var3.c.k.contains(Long.valueOf(j));
                                            yl9 yl9Var22 = gm9Var3.c;
                                            if (contains) {
                                                yl9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yl9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            yl9Var22.r();
                                            t06Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) iicVar.H).backdrop_id;
                                            boolean contains2 = gm9Var3.c.l.contains(Integer.valueOf(i3));
                                            yl9 yl9Var32 = gm9Var3.c;
                                            if (contains2) {
                                                yl9Var32.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = yl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yl9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i3) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i3));
                                                }
                                            }
                                            yl9Var32.r();
                                            t06Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) iicVar.H).document.id;
                                            boolean contains3 = gm9Var3.c.m.contains(Long.valueOf(j3));
                                            yl9 yl9Var4 = gm9Var3.c;
                                            if (contains3) {
                                                yl9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yl9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            yl9Var4.r();
                                            t06Var22.v();
                                            break;
                                    }
                                }
                            }, null, hm9Var.H0, (byte) 3);
                            e64Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            gzb.s(imageView3, eyb.z8, hm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, j3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var3 = new yw3(context4, hm9Var.H0);
                            yw3Var3.setTextSize(1, 16.0f);
                            yw3Var3.setInputType(573441);
                            yw3Var3.setRawInputType(573441);
                            gzb.D(yw3Var3, eyb.u6, hm9Var.H0);
                            gzb.l(yw3Var3, 30, eyb.A6, hm9Var.H0);
                            yw3Var3.setCursorSize(bm.M(19.0f));
                            yw3Var3.setCursorWidth(1.5f);
                            yw3Var3.setHint(ii6.M0(2131749946, null));
                            gzb.X(yw3Var3, eyb.y8, hm9Var.H0);
                            yw3Var3.setBackground(null);
                            frameLayout3.addView(yw3Var3, j3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var3.addTextChangedListener(new b00(strArr3, e64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                t06Var3.r(frameLayout3, j3f.o(-1, 44));
                                t06Var3.k();
                            }
                            if (!yl9Var3.m.isEmpty()) {
                                t06Var3.b(R.drawable.msg_select, ii6.M0(2131745304, null), new cm9(gm9Var2, (byte) 2), false);
                            }
                            t06Var3.q(e64Var3);
                            t06Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        ql9 ql9Var3 = new ql9(context, this.H0);
        this.T1 = ql9Var3;
        ql9Var3.setValue(ii6.M0(2131750339, null));
        linearLayout.addView(ql9Var3, j3f.t(-2, -2, 16, 0, 0, 6, 0));
        final byte b3 = 1;
        ql9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: fm9
            public final /* synthetic */ hm9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                final gm9 gm9Var2 = gm9Var;
                hm9 hm9Var = this.b;
                switch (b32) {
                    case 0:
                        yl9 yl9Var = gm9Var2.c;
                        if (!yl9Var.g.isEmpty()) {
                            final t06 t06Var = new t06(hm9Var.c, hm9Var.H0, hm9Var.S1, false, true, false);
                            t06Var.t = false;
                            t06Var.q0 = true;
                            t06Var.d0(0.0f, bm.M(-8.0f));
                            t06Var.i0 = true;
                            t06Var.p = new uo1(t06Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(yl9Var.g);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: zl9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    gm9 gm9Var3 = gm9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            int i = hm9Var.a;
                            Context context2 = context;
                            e64 e64Var = new e64(context2, i, 0, false, new smc() { // from class: am9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    gm9 gm9Var3 = gm9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            yl9 yl9Var22 = gm9Var3.c;
                                            boolean isEmpty = yl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || qs9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) yl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = sl9.b;
                                                    iic M = iic.M(sl9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ii6.M0(2131749947, null);
                                                int i4 = ol9.b;
                                                iic M2 = iic.M(ol9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            yl9 yl9Var32 = gm9Var3.c;
                                            boolean isEmpty2 = yl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || qs9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) yl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = ll9.b;
                                                    iic M3 = iic.M(ll9.class);
                                                    M3.H = stargiftattributebackdrop;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ii6.M0(2131749953, null);
                                                int i7 = ol9.b;
                                                iic M4 = iic.M(ol9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            yl9 yl9Var4 = gm9Var3.c;
                                            boolean isEmpty3 = yl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = yl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || qs9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) yl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = vl9.b;
                                                    iic M5 = iic.M(vl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ii6.M0(2131749945, null);
                                                int i10 = ol9.b;
                                                iic M6 = iic.M(ol9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new xmc() { // from class: bm9
                                @Override // xmc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    int i22 = 0;
                                    t06 t06Var22 = t06Var;
                                    gm9 gm9Var3 = gm9Var2;
                                    iic iicVar = (iic) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) iicVar.H).document.id;
                                            boolean contains = gm9Var3.c.k.contains(Long.valueOf(j));
                                            yl9 yl9Var22 = gm9Var3.c;
                                            if (contains) {
                                                yl9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yl9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            yl9Var22.r();
                                            t06Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) iicVar.H).backdrop_id;
                                            boolean contains2 = gm9Var3.c.l.contains(Integer.valueOf(i3));
                                            yl9 yl9Var32 = gm9Var3.c;
                                            if (contains2) {
                                                yl9Var32.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = yl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yl9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i3) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i3));
                                                }
                                            }
                                            yl9Var32.r();
                                            t06Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) iicVar.H).document.id;
                                            boolean contains3 = gm9Var3.c.m.contains(Long.valueOf(j3));
                                            yl9 yl9Var4 = gm9Var3.c;
                                            if (contains3) {
                                                yl9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yl9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            yl9Var4.r();
                                            t06Var22.v();
                                            break;
                                    }
                                }
                            }, null, hm9Var.H0, (byte) 1);
                            e64Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            gzb.s(imageView, eyb.z8, hm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, j3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var = new yw3(context2, hm9Var.H0);
                            yw3Var.setTextSize(1, 16.0f);
                            yw3Var.setInputType(573441);
                            yw3Var.setRawInputType(573441);
                            gzb.D(yw3Var, eyb.u6, hm9Var.H0);
                            gzb.l(yw3Var, 30, eyb.A6, hm9Var.H0);
                            yw3Var.setCursorSize(bm.M(19.0f));
                            yw3Var.setCursorWidth(1.5f);
                            yw3Var.setHint(ii6.M0(2131749946, null));
                            gzb.X(yw3Var, eyb.y8, hm9Var.H0);
                            yw3Var.setBackground(null);
                            frameLayout.addView(yw3Var, j3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var.addTextChangedListener(new b00(strArr, e64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                t06Var.r(frameLayout, j3f.o(-1, 44));
                                t06Var.k();
                            }
                            if (!yl9Var.k.isEmpty()) {
                                t06Var.b(R.drawable.msg_select, ii6.M0(2131745304, null), new cm9(gm9Var2, (byte) 0), false);
                            }
                            t06Var.q(e64Var);
                            t06Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        yl9 yl9Var2 = gm9Var2.c;
                        if (!yl9Var2.h.isEmpty()) {
                            final t06 t06Var2 = new t06(hm9Var.c, hm9Var.H0, hm9Var.T1, false, true, false);
                            t06Var2.t = false;
                            t06Var2.q0 = true;
                            t06Var2.d0(0.0f, bm.M(-8.0f));
                            t06Var2.i0 = true;
                            t06Var2.p = new uo1(t06Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(yl9Var2.h);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: zl9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    gm9 gm9Var3 = gm9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            int i2 = hm9Var.a;
                            Context context3 = context;
                            e64 e64Var2 = new e64(context3, i2, 0, false, new smc() { // from class: am9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    gm9 gm9Var3 = gm9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            yl9 yl9Var22 = gm9Var3.c;
                                            boolean isEmpty = yl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || qs9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) yl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = sl9.b;
                                                    iic M = iic.M(sl9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ii6.M0(2131749947, null);
                                                int i4 = ol9.b;
                                                iic M2 = iic.M(ol9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            yl9 yl9Var32 = gm9Var3.c;
                                            boolean isEmpty2 = yl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || qs9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) yl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = ll9.b;
                                                    iic M3 = iic.M(ll9.class);
                                                    M3.H = stargiftattributebackdrop;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ii6.M0(2131749953, null);
                                                int i7 = ol9.b;
                                                iic M4 = iic.M(ol9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            yl9 yl9Var4 = gm9Var3.c;
                                            boolean isEmpty3 = yl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = yl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || qs9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) yl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = vl9.b;
                                                    iic M5 = iic.M(vl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ii6.M0(2131749945, null);
                                                int i10 = ol9.b;
                                                iic M6 = iic.M(ol9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new xmc() { // from class: bm9
                                @Override // xmc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i22 = 0;
                                    t06 t06Var22 = t06Var2;
                                    gm9 gm9Var3 = gm9Var2;
                                    iic iicVar = (iic) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) iicVar.H).document.id;
                                            boolean contains = gm9Var3.c.k.contains(Long.valueOf(j));
                                            yl9 yl9Var22 = gm9Var3.c;
                                            if (contains) {
                                                yl9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yl9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            yl9Var22.r();
                                            t06Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) iicVar.H).backdrop_id;
                                            boolean contains2 = gm9Var3.c.l.contains(Integer.valueOf(i3));
                                            yl9 yl9Var32 = gm9Var3.c;
                                            if (contains2) {
                                                yl9Var32.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = yl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yl9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i3) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i3));
                                                }
                                            }
                                            yl9Var32.r();
                                            t06Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) iicVar.H).document.id;
                                            boolean contains3 = gm9Var3.c.m.contains(Long.valueOf(j3));
                                            yl9 yl9Var4 = gm9Var3.c;
                                            if (contains3) {
                                                yl9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yl9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            yl9Var4.r();
                                            t06Var22.v();
                                            break;
                                    }
                                }
                            }, null, hm9Var.H0, (byte) 2);
                            e64Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            gzb.s(imageView2, eyb.z8, hm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, j3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var2 = new yw3(context3, hm9Var.H0);
                            yw3Var2.setTextSize(1, 16.0f);
                            yw3Var2.setInputType(573441);
                            yw3Var2.setRawInputType(573441);
                            gzb.D(yw3Var2, eyb.u6, hm9Var.H0);
                            gzb.l(yw3Var2, 30, eyb.A6, hm9Var.H0);
                            yw3Var2.setCursorSize(bm.M(19.0f));
                            yw3Var2.setCursorWidth(1.5f);
                            yw3Var2.setHint(ii6.M0(2131749946, null));
                            gzb.X(yw3Var2, eyb.y8, hm9Var.H0);
                            yw3Var2.setBackground(null);
                            frameLayout2.addView(yw3Var2, j3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var2.addTextChangedListener(new b00(strArr2, e64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                t06Var2.r(frameLayout2, j3f.o(-1, 44));
                                t06Var2.k();
                            }
                            if (!yl9Var2.l.isEmpty()) {
                                t06Var2.b(R.drawable.msg_select, ii6.M0(2131745304, null), new cm9(gm9Var2, (byte) 1), false);
                            }
                            t06Var2.q(e64Var2);
                            t06Var2.c0();
                            break;
                        }
                        break;
                    default:
                        yl9 yl9Var3 = gm9Var2.c;
                        if (!yl9Var3.i.isEmpty()) {
                            final t06 t06Var3 = new t06(hm9Var.c, hm9Var.H0, hm9Var.U1, false, true, false);
                            t06Var3.t = false;
                            t06Var3.q0 = true;
                            t06Var3.d0(0.0f, bm.M(-8.0f));
                            t06Var3.i0 = true;
                            t06Var3.p = new uo1(t06Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(yl9Var3.i);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: zl9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    gm9 gm9Var3 = gm9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            Context context4 = context;
                            e64 e64Var3 = new e64(context4, hm9Var.a, 0, false, new smc() { // from class: am9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    gm9 gm9Var3 = gm9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            yl9 yl9Var22 = gm9Var3.c;
                                            boolean isEmpty = yl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || qs9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) yl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = sl9.b;
                                                    iic M = iic.M(sl9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ii6.M0(2131749947, null);
                                                int i4 = ol9.b;
                                                iic M2 = iic.M(ol9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            yl9 yl9Var32 = gm9Var3.c;
                                            boolean isEmpty2 = yl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || qs9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) yl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = ll9.b;
                                                    iic M3 = iic.M(ll9.class);
                                                    M3.H = stargiftattributebackdrop;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ii6.M0(2131749953, null);
                                                int i7 = ol9.b;
                                                iic M4 = iic.M(ol9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            yl9 yl9Var4 = gm9Var3.c;
                                            boolean isEmpty3 = yl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = yl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || qs9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) yl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = vl9.b;
                                                    iic M5 = iic.M(vl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ii6.M0(2131749945, null);
                                                int i10 = ol9.b;
                                                iic M6 = iic.M(ol9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new xmc() { // from class: bm9
                                @Override // xmc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i22 = 0;
                                    t06 t06Var22 = t06Var3;
                                    gm9 gm9Var3 = gm9Var2;
                                    iic iicVar = (iic) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) iicVar.H).document.id;
                                            boolean contains = gm9Var3.c.k.contains(Long.valueOf(j));
                                            yl9 yl9Var22 = gm9Var3.c;
                                            if (contains) {
                                                yl9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yl9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            yl9Var22.r();
                                            t06Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) iicVar.H).backdrop_id;
                                            boolean contains2 = gm9Var3.c.l.contains(Integer.valueOf(i3));
                                            yl9 yl9Var32 = gm9Var3.c;
                                            if (contains2) {
                                                yl9Var32.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = yl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yl9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i3) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i3));
                                                }
                                            }
                                            yl9Var32.r();
                                            t06Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) iicVar.H).document.id;
                                            boolean contains3 = gm9Var3.c.m.contains(Long.valueOf(j3));
                                            yl9 yl9Var4 = gm9Var3.c;
                                            if (contains3) {
                                                yl9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yl9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            yl9Var4.r();
                                            t06Var22.v();
                                            break;
                                    }
                                }
                            }, null, hm9Var.H0, (byte) 3);
                            e64Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            gzb.s(imageView3, eyb.z8, hm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, j3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var3 = new yw3(context4, hm9Var.H0);
                            yw3Var3.setTextSize(1, 16.0f);
                            yw3Var3.setInputType(573441);
                            yw3Var3.setRawInputType(573441);
                            gzb.D(yw3Var3, eyb.u6, hm9Var.H0);
                            gzb.l(yw3Var3, 30, eyb.A6, hm9Var.H0);
                            yw3Var3.setCursorSize(bm.M(19.0f));
                            yw3Var3.setCursorWidth(1.5f);
                            yw3Var3.setHint(ii6.M0(2131749946, null));
                            gzb.X(yw3Var3, eyb.y8, hm9Var.H0);
                            yw3Var3.setBackground(null);
                            frameLayout3.addView(yw3Var3, j3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var3.addTextChangedListener(new b00(strArr3, e64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                t06Var3.r(frameLayout3, j3f.o(-1, 44));
                                t06Var3.k();
                            }
                            if (!yl9Var3.m.isEmpty()) {
                                t06Var3.b(R.drawable.msg_select, ii6.M0(2131745304, null), new cm9(gm9Var2, (byte) 2), false);
                            }
                            t06Var3.q(e64Var3);
                            t06Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        ql9 ql9Var4 = new ql9(context, this.H0);
        this.U1 = ql9Var4;
        ql9Var4.setValue(ii6.M0(2131750331, null));
        linearLayout.addView(ql9Var4, j3f.t(-2, -2, 16, 0, 0, 0, 0));
        ql9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: fm9
            public final /* synthetic */ hm9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                final gm9 gm9Var2 = gm9Var;
                hm9 hm9Var = this.b;
                switch (b32) {
                    case 0:
                        yl9 yl9Var = gm9Var2.c;
                        if (!yl9Var.g.isEmpty()) {
                            final t06 t06Var = new t06(hm9Var.c, hm9Var.H0, hm9Var.S1, false, true, false);
                            t06Var.t = false;
                            t06Var.q0 = true;
                            t06Var.d0(0.0f, bm.M(-8.0f));
                            t06Var.i0 = true;
                            t06Var.p = new uo1(t06Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(yl9Var.g);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: zl9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    gm9 gm9Var3 = gm9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            int i = hm9Var.a;
                            Context context2 = context;
                            e64 e64Var = new e64(context2, i, 0, false, new smc() { // from class: am9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    gm9 gm9Var3 = gm9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            yl9 yl9Var22 = gm9Var3.c;
                                            boolean isEmpty = yl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || qs9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) yl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = sl9.b;
                                                    iic M = iic.M(sl9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ii6.M0(2131749947, null);
                                                int i4 = ol9.b;
                                                iic M2 = iic.M(ol9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            yl9 yl9Var32 = gm9Var3.c;
                                            boolean isEmpty2 = yl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || qs9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) yl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = ll9.b;
                                                    iic M3 = iic.M(ll9.class);
                                                    M3.H = stargiftattributebackdrop;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ii6.M0(2131749953, null);
                                                int i7 = ol9.b;
                                                iic M4 = iic.M(ol9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            yl9 yl9Var4 = gm9Var3.c;
                                            boolean isEmpty3 = yl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = yl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || qs9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) yl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = vl9.b;
                                                    iic M5 = iic.M(vl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ii6.M0(2131749945, null);
                                                int i10 = ol9.b;
                                                iic M6 = iic.M(ol9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new xmc() { // from class: bm9
                                @Override // xmc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    int i22 = 0;
                                    t06 t06Var22 = t06Var;
                                    gm9 gm9Var3 = gm9Var2;
                                    iic iicVar = (iic) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) iicVar.H).document.id;
                                            boolean contains = gm9Var3.c.k.contains(Long.valueOf(j));
                                            yl9 yl9Var22 = gm9Var3.c;
                                            if (contains) {
                                                yl9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yl9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            yl9Var22.r();
                                            t06Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) iicVar.H).backdrop_id;
                                            boolean contains2 = gm9Var3.c.l.contains(Integer.valueOf(i3));
                                            yl9 yl9Var32 = gm9Var3.c;
                                            if (contains2) {
                                                yl9Var32.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = yl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yl9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i3) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i3));
                                                }
                                            }
                                            yl9Var32.r();
                                            t06Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) iicVar.H).document.id;
                                            boolean contains3 = gm9Var3.c.m.contains(Long.valueOf(j3));
                                            yl9 yl9Var4 = gm9Var3.c;
                                            if (contains3) {
                                                yl9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yl9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            yl9Var4.r();
                                            t06Var22.v();
                                            break;
                                    }
                                }
                            }, null, hm9Var.H0, (byte) 1);
                            e64Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            gzb.s(imageView, eyb.z8, hm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, j3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var = new yw3(context2, hm9Var.H0);
                            yw3Var.setTextSize(1, 16.0f);
                            yw3Var.setInputType(573441);
                            yw3Var.setRawInputType(573441);
                            gzb.D(yw3Var, eyb.u6, hm9Var.H0);
                            gzb.l(yw3Var, 30, eyb.A6, hm9Var.H0);
                            yw3Var.setCursorSize(bm.M(19.0f));
                            yw3Var.setCursorWidth(1.5f);
                            yw3Var.setHint(ii6.M0(2131749946, null));
                            gzb.X(yw3Var, eyb.y8, hm9Var.H0);
                            yw3Var.setBackground(null);
                            frameLayout.addView(yw3Var, j3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var.addTextChangedListener(new b00(strArr, e64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                t06Var.r(frameLayout, j3f.o(-1, 44));
                                t06Var.k();
                            }
                            if (!yl9Var.k.isEmpty()) {
                                t06Var.b(R.drawable.msg_select, ii6.M0(2131745304, null), new cm9(gm9Var2, (byte) 0), false);
                            }
                            t06Var.q(e64Var);
                            t06Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        yl9 yl9Var2 = gm9Var2.c;
                        if (!yl9Var2.h.isEmpty()) {
                            final t06 t06Var2 = new t06(hm9Var.c, hm9Var.H0, hm9Var.T1, false, true, false);
                            t06Var2.t = false;
                            t06Var2.q0 = true;
                            t06Var2.d0(0.0f, bm.M(-8.0f));
                            t06Var2.i0 = true;
                            t06Var2.p = new uo1(t06Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(yl9Var2.h);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: zl9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    gm9 gm9Var3 = gm9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            int i2 = hm9Var.a;
                            Context context3 = context;
                            e64 e64Var2 = new e64(context3, i2, 0, false, new smc() { // from class: am9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    gm9 gm9Var3 = gm9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            yl9 yl9Var22 = gm9Var3.c;
                                            boolean isEmpty = yl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || qs9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) yl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = sl9.b;
                                                    iic M = iic.M(sl9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ii6.M0(2131749947, null);
                                                int i4 = ol9.b;
                                                iic M2 = iic.M(ol9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            yl9 yl9Var32 = gm9Var3.c;
                                            boolean isEmpty2 = yl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || qs9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) yl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = ll9.b;
                                                    iic M3 = iic.M(ll9.class);
                                                    M3.H = stargiftattributebackdrop;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ii6.M0(2131749953, null);
                                                int i7 = ol9.b;
                                                iic M4 = iic.M(ol9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            yl9 yl9Var4 = gm9Var3.c;
                                            boolean isEmpty3 = yl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = yl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || qs9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) yl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = vl9.b;
                                                    iic M5 = iic.M(vl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ii6.M0(2131749945, null);
                                                int i10 = ol9.b;
                                                iic M6 = iic.M(ol9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new xmc() { // from class: bm9
                                @Override // xmc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i22 = 0;
                                    t06 t06Var22 = t06Var2;
                                    gm9 gm9Var3 = gm9Var2;
                                    iic iicVar = (iic) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) iicVar.H).document.id;
                                            boolean contains = gm9Var3.c.k.contains(Long.valueOf(j));
                                            yl9 yl9Var22 = gm9Var3.c;
                                            if (contains) {
                                                yl9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yl9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            yl9Var22.r();
                                            t06Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) iicVar.H).backdrop_id;
                                            boolean contains2 = gm9Var3.c.l.contains(Integer.valueOf(i3));
                                            yl9 yl9Var32 = gm9Var3.c;
                                            if (contains2) {
                                                yl9Var32.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = yl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yl9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i3) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i3));
                                                }
                                            }
                                            yl9Var32.r();
                                            t06Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) iicVar.H).document.id;
                                            boolean contains3 = gm9Var3.c.m.contains(Long.valueOf(j3));
                                            yl9 yl9Var4 = gm9Var3.c;
                                            if (contains3) {
                                                yl9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yl9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            yl9Var4.r();
                                            t06Var22.v();
                                            break;
                                    }
                                }
                            }, null, hm9Var.H0, (byte) 2);
                            e64Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            gzb.s(imageView2, eyb.z8, hm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, j3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var2 = new yw3(context3, hm9Var.H0);
                            yw3Var2.setTextSize(1, 16.0f);
                            yw3Var2.setInputType(573441);
                            yw3Var2.setRawInputType(573441);
                            gzb.D(yw3Var2, eyb.u6, hm9Var.H0);
                            gzb.l(yw3Var2, 30, eyb.A6, hm9Var.H0);
                            yw3Var2.setCursorSize(bm.M(19.0f));
                            yw3Var2.setCursorWidth(1.5f);
                            yw3Var2.setHint(ii6.M0(2131749946, null));
                            gzb.X(yw3Var2, eyb.y8, hm9Var.H0);
                            yw3Var2.setBackground(null);
                            frameLayout2.addView(yw3Var2, j3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var2.addTextChangedListener(new b00(strArr2, e64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                t06Var2.r(frameLayout2, j3f.o(-1, 44));
                                t06Var2.k();
                            }
                            if (!yl9Var2.l.isEmpty()) {
                                t06Var2.b(R.drawable.msg_select, ii6.M0(2131745304, null), new cm9(gm9Var2, (byte) 1), false);
                            }
                            t06Var2.q(e64Var2);
                            t06Var2.c0();
                            break;
                        }
                        break;
                    default:
                        yl9 yl9Var3 = gm9Var2.c;
                        if (!yl9Var3.i.isEmpty()) {
                            final t06 t06Var3 = new t06(hm9Var.c, hm9Var.H0, hm9Var.U1, false, true, false);
                            t06Var3.t = false;
                            t06Var3.q0 = true;
                            t06Var3.d0(0.0f, bm.M(-8.0f));
                            t06Var3.i0 = true;
                            t06Var3.p = new uo1(t06Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(yl9Var3.i);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: zl9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    gm9 gm9Var3 = gm9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            Context context4 = context;
                            e64 e64Var3 = new e64(context4, hm9Var.a, 0, false, new smc() { // from class: am9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // smc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    gm9 gm9Var3 = gm9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            yl9 yl9Var22 = gm9Var3.c;
                                            boolean isEmpty = yl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || qs9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) yl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = sl9.b;
                                                    iic M = iic.M(sl9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ii6.M0(2131749947, null);
                                                int i4 = ol9.b;
                                                iic M2 = iic.M(ol9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            yl9 yl9Var32 = gm9Var3.c;
                                            boolean isEmpty2 = yl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || qs9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) yl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = ll9.b;
                                                    iic M3 = iic.M(ll9.class);
                                                    M3.H = stargiftattributebackdrop;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ii6.M0(2131749953, null);
                                                int i7 = ol9.b;
                                                iic M4 = iic.M(ol9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            yl9 yl9Var4 = gm9Var3.c;
                                            boolean isEmpty3 = yl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = yl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || qs9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) yl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = vl9.b;
                                                    iic M5 = iic.M(vl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ii6.M0(2131749945, null);
                                                int i10 = ol9.b;
                                                iic M6 = iic.M(ol9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new xmc() { // from class: bm9
                                @Override // xmc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i22 = 0;
                                    t06 t06Var22 = t06Var3;
                                    gm9 gm9Var3 = gm9Var2;
                                    iic iicVar = (iic) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) iicVar.H).document.id;
                                            boolean contains = gm9Var3.c.k.contains(Long.valueOf(j));
                                            yl9 yl9Var22 = gm9Var3.c;
                                            if (contains) {
                                                yl9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yl9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            yl9Var22.r();
                                            t06Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) iicVar.H).backdrop_id;
                                            boolean contains2 = gm9Var3.c.l.contains(Integer.valueOf(i3));
                                            yl9 yl9Var32 = gm9Var3.c;
                                            if (contains2) {
                                                yl9Var32.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = yl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yl9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i3) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i3));
                                                }
                                            }
                                            yl9Var32.r();
                                            t06Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) iicVar.H).document.id;
                                            boolean contains3 = gm9Var3.c.m.contains(Long.valueOf(j3));
                                            yl9 yl9Var4 = gm9Var3.c;
                                            if (contains3) {
                                                yl9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yl9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            yl9Var4.r();
                                            t06Var22.v();
                                            break;
                                    }
                                }
                            }, null, hm9Var.H0, (byte) 3);
                            e64Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            gzb.s(imageView3, eyb.z8, hm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, j3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var3 = new yw3(context4, hm9Var.H0);
                            yw3Var3.setTextSize(1, 16.0f);
                            yw3Var3.setInputType(573441);
                            yw3Var3.setRawInputType(573441);
                            gzb.D(yw3Var3, eyb.u6, hm9Var.H0);
                            gzb.l(yw3Var3, 30, eyb.A6, hm9Var.H0);
                            yw3Var3.setCursorSize(bm.M(19.0f));
                            yw3Var3.setCursorWidth(1.5f);
                            yw3Var3.setHint(ii6.M0(2131749946, null));
                            gzb.X(yw3Var3, eyb.y8, hm9Var.H0);
                            yw3Var3.setBackground(null);
                            frameLayout3.addView(yw3Var3, j3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var3.addTextChangedListener(new b00(strArr3, e64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                t06Var3.r(frameLayout3, j3f.o(-1, 44));
                                t06Var3.k();
                            }
                            if (!yl9Var3.m.isEmpty()) {
                                t06Var3.b(R.drawable.msg_select, ii6.M0(2131745304, null), new cm9(gm9Var2, (byte) 2), false);
                            }
                            t06Var3.q(e64Var3);
                            t06Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        getContext();
        bc5 bc5Var = new bc5(3);
        bc5Var.O = new is1(this, (byte) 14);
        this.j1.setLayoutManager(bc5Var);
        this.j1.setOnItemClickListener(new qe8((Object) this, (Object) gm9Var, (byte) 22));
        this.j1.setPadding(bm.M(8.0f) + this.s0, 0, bm.M(8.0f) + this.s0, 0);
        this.j1.setOnScrollListener(new ap7(this, (byte) 15));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        this.j1.setItemSelectorColorProvider(new jd8((byte) 24));
        c3b c3bVar = new c3b(context);
        this.V1 = c3bVar;
        int M = bm.M(20.0f);
        int M2 = bm.M(9.0f);
        c3bVar.h = M;
        c3bVar.n = M2;
        c3bVar.setRoundRadius(bm.M(22.0f));
        c3bVar.setFullRect(true);
        bm.n2(new ip9(c3bVar, (byte) 10), 12.0f, 12, new ArrayList());
        c3bVar.setPivotY(0.0f);
        this.c.addView(c3bVar, j3f.e(-1, -2, 55));
        this.d2.O(false);
        gm9Var.d = new dm9(this, b3);
    }

    @Override // wz0
    public final dg9 B0(eg9 eg9Var) {
        zb zbVar = new zb(this, eg9Var, getContext(), this.a, new gr8(this, (byte) 11), this.H0, (byte) 3);
        this.d2 = zbVar;
        return zbVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        String str = this.O1;
        return str != null ? str : ii6.M0(2131749705, null);
    }

    @Override // wz0
    public final void J0(float f) {
        float y = this.b.getY() + f;
        c3b c3bVar = this.V1;
        float measuredHeight = y - c3bVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + bm.M(8.0f)) / c3bVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / bm.O(128.0f))));
        }
        c3bVar.setScaleX(l);
        c3bVar.setScaleY(l);
        c3bVar.setAlpha(bm.A1(l, 0.5f, 1.0f));
        c3bVar.setTranslationY(measuredHeight);
    }

    public final void T0() {
        int T;
        iic G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            eg9 eg9Var = this.j1;
            if (i >= eg9Var.getChildCount()) {
                break;
            }
            View childAt = eg9Var.getChildAt(i);
            if ((childAt instanceof ro4) && (T = RecyclerView.T(childAt) - 1) >= 0 && (G = this.d2.G(T)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        gm9 gm9Var = this.P1;
        if (z) {
            gm9Var.b.a();
        }
        if (z2) {
            gm9Var.c.q(false);
        }
    }
}
