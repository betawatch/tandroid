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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class go9 extends sz0 {
    public static final /* synthetic */ int f2 = 0;
    public final String O1;
    public final fo9 P1;
    public final HorizontalScrollView Q1;
    public final mn9 R1;
    public final mn9 S1;
    public final mn9 T1;
    public final mn9 U1;
    public final y4b V1;
    public boolean W1;
    public f3b X1;
    public y2b Y1;
    public b82 Z1;
    public lp1 a2;
    public final HashSet b2;
    public boolean c2;
    public zb d2;
    public boolean e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go9(final Context context, String str, final fo9 fo9Var) {
        super(2, (k0c) null, context, false);
        final byte b = 2;
        final byte b2 = 0;
        this.b2 = new HashSet();
        this.A1 = bm.M(12.0f);
        F();
        this.O1 = str;
        this.P1 = fo9Var;
        this.k1.setTitle(F0());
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
        mn9 mn9Var = new mn9(context, this.H0);
        this.R1 = mn9Var;
        mn9Var.setSorting(fo9Var.d.r);
        linearLayout.addView(mn9Var, o6f.t(-2, -2, 16, 0, 0, 6, 0));
        mn9Var.setOnClickListener(new b09(this, fo9Var, (byte) 7));
        mn9 mn9Var2 = new mn9(context, this.H0);
        this.S1 = mn9Var2;
        mn9Var2.setValue(wi6.M0(2131750301, null));
        linearLayout.addView(mn9Var2, o6f.t(-2, -2, 16, 0, 0, 6, 0));
        mn9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: eo9
            public final /* synthetic */ go9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                final fo9 fo9Var2 = fo9Var;
                go9 go9Var = this.b;
                switch (b3) {
                    case 0:
                        wn9 wn9Var = fo9Var2.d;
                        if (!wn9Var.h.isEmpty()) {
                            final g16 g16Var = new g16(go9Var.c, go9Var.H0, go9Var.S1, false, true, false);
                            g16Var.t = false;
                            g16Var.q0 = true;
                            g16Var.d0(0.0f, bm.M(-8.0f));
                            g16Var.i0 = true;
                            g16Var.p = new mo1(g16Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(wn9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: xn9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    fo9 fo9Var3 = fo9Var2;
                                    switch (b5) {
                                        case 0:
                                            Integer num = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = go9Var.a;
                            Context context2 = context;
                            c64 c64Var = new c64(context2, i, 0, false, new vpc() { // from class: yn9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    ArrayList arrayList2 = arrayList;
                                    fo9 fo9Var3 = fo9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String M3 = bm.M3(lowerCase);
                                            wn9 wn9Var2 = fo9Var3.d;
                                            boolean isEmpty = wn9Var2.l.isEmpty();
                                            int size = arrayList2.size();
                                            int i2 = 0;
                                            while (i2 < size) {
                                                Object obj3 = arrayList2.get(i2);
                                                i2++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wn9Var2.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || nu9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) wn9Var2.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = qn9.b;
                                                    ykc M = ykc.M(qn9.class);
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
                                                String M0 = wi6.M0(2131749910, null);
                                                int i4 = kn9.b;
                                                ykc M2 = ykc.M(kn9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String M32 = bm.M3(lowerCase2);
                                            wn9 wn9Var3 = fo9Var3.d;
                                            boolean isEmpty2 = wn9Var3.m.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList2.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wn9Var3.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || nu9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) wn9Var3.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = hn9.b;
                                                    ykc M4 = ykc.M(hn9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = wi6.M0(2131749916, null);
                                                int i7 = kn9.b;
                                                ykc M5 = ykc.M(kn9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String M33 = bm.M3(lowerCase3);
                                            wn9 wn9Var4 = fo9Var3.d;
                                            boolean isEmpty3 = wn9Var4.n.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList2.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = wn9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || nu9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) wn9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = tn9.b;
                                                    ykc M6 = ykc.M(tn9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = wi6.M0(2131749908, null);
                                                int i10 = kn9.b;
                                                ykc M7 = ykc.M(kn9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new aqc() { // from class: zn9
                                @Override // aqc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b5 = b4;
                                    int i2 = 0;
                                    g16 g16Var2 = g16Var;
                                    fo9 fo9Var3 = fo9Var2;
                                    ykc ykcVar = (ykc) obj;
                                    switch (b5) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ykcVar.H).document.id;
                                            boolean contains = fo9Var3.d.l.contains(Long.valueOf(j));
                                            wn9 wn9Var2 = fo9Var3.d;
                                            if (contains) {
                                                wn9Var2.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = wn9Var2.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = wn9Var2.h;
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
                                            wn9Var2.r();
                                            g16Var2.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) ykcVar.H).backdrop_id;
                                            boolean contains2 = fo9Var3.d.m.contains(Integer.valueOf(i3));
                                            wn9 wn9Var3 = fo9Var3.d;
                                            if (contains2) {
                                                wn9Var3.m.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = wn9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = wn9Var3.i;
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
                                            wn9Var3.r();
                                            g16Var2.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ykcVar.H).document.id;
                                            boolean contains3 = fo9Var3.d.n.contains(Long.valueOf(j3));
                                            wn9 wn9Var4 = fo9Var3.d;
                                            if (contains3) {
                                                wn9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = wn9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wn9Var4.j;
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
                                            wn9Var4.r();
                                            g16Var2.v();
                                            break;
                                    }
                                }
                            }, null, go9Var.H0, (byte) 1);
                            c64Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            r1c.s(imageView, p0c.z8, go9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, o6f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zw3 zw3Var = new zw3(context2, go9Var.H0);
                            zw3Var.setTextSize(1, 16.0f);
                            zw3Var.setInputType(573441);
                            zw3Var.setRawInputType(573441);
                            r1c.D(zw3Var, p0c.u6, go9Var.H0);
                            r1c.l(zw3Var, 30, p0c.A6, go9Var.H0);
                            zw3Var.setCursorSize(bm.M(19.0f));
                            zw3Var.setCursorWidth(1.5f);
                            zw3Var.setHint(wi6.M0(2131749909, null));
                            r1c.X(zw3Var, p0c.y8, go9Var.H0);
                            zw3Var.setBackground(null);
                            frameLayout.addView(zw3Var, o6f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zw3Var.addTextChangedListener(new c00(strArr, c64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                g16Var.r(frameLayout, o6f.o(-1, 44));
                                g16Var.k();
                            }
                            if (!wn9Var.l.isEmpty()) {
                                g16Var.b(R.drawable.msg_select, wi6.M0(2131745254, null), new ao9(fo9Var2, (byte) 0), false);
                            }
                            g16Var.q(c64Var);
                            g16Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        wn9 wn9Var2 = fo9Var2.d;
                        if (!wn9Var2.i.isEmpty()) {
                            final g16 g16Var2 = new g16(go9Var.c, go9Var.H0, go9Var.T1, false, true, false);
                            g16Var2.t = false;
                            g16Var2.q0 = true;
                            g16Var2.d0(0.0f, bm.M(-8.0f));
                            g16Var2.i0 = true;
                            g16Var2.p = new mo1(g16Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(wn9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: xn9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    fo9 fo9Var3 = fo9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = go9Var.a;
                            Context context3 = context;
                            c64 c64Var2 = new c64(context3, i2, 0, false, new vpc() { // from class: yn9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    fo9 fo9Var3 = fo9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = bm.M3(lowerCase);
                                            wn9 wn9Var22 = fo9Var3.d;
                                            boolean isEmpty = wn9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wn9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || nu9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) wn9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = qn9.b;
                                                    ykc M = ykc.M(qn9.class);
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
                                                String M0 = wi6.M0(2131749910, null);
                                                int i4 = kn9.b;
                                                ykc M2 = ykc.M(kn9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = bm.M3(lowerCase2);
                                            wn9 wn9Var3 = fo9Var3.d;
                                            boolean isEmpty2 = wn9Var3.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wn9Var3.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || nu9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) wn9Var3.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = hn9.b;
                                                    ykc M4 = ykc.M(hn9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = wi6.M0(2131749916, null);
                                                int i7 = kn9.b;
                                                ykc M5 = ykc.M(kn9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = bm.M3(lowerCase3);
                                            wn9 wn9Var4 = fo9Var3.d;
                                            boolean isEmpty3 = wn9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = wn9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || nu9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) wn9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = tn9.b;
                                                    ykc M6 = ykc.M(tn9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = wi6.M0(2131749908, null);
                                                int i10 = kn9.b;
                                                ykc M7 = ykc.M(kn9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new aqc() { // from class: zn9
                                @Override // aqc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i22 = 0;
                                    g16 g16Var22 = g16Var2;
                                    fo9 fo9Var3 = fo9Var2;
                                    ykc ykcVar = (ykc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ykcVar.H).document.id;
                                            boolean contains = fo9Var3.d.l.contains(Long.valueOf(j));
                                            wn9 wn9Var22 = fo9Var3.d;
                                            if (contains) {
                                                wn9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = wn9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wn9Var22.h;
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
                                            wn9Var22.r();
                                            g16Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) ykcVar.H).backdrop_id;
                                            boolean contains2 = fo9Var3.d.m.contains(Integer.valueOf(i3));
                                            wn9 wn9Var3 = fo9Var3.d;
                                            if (contains2) {
                                                wn9Var3.m.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = wn9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = wn9Var3.i;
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
                                            wn9Var3.r();
                                            g16Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ykcVar.H).document.id;
                                            boolean contains3 = fo9Var3.d.n.contains(Long.valueOf(j3));
                                            wn9 wn9Var4 = fo9Var3.d;
                                            if (contains3) {
                                                wn9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = wn9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wn9Var4.j;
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
                                            wn9Var4.r();
                                            g16Var22.v();
                                            break;
                                    }
                                }
                            }, null, go9Var.H0, (byte) 2);
                            c64Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            r1c.s(imageView2, p0c.z8, go9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, o6f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zw3 zw3Var2 = new zw3(context3, go9Var.H0);
                            zw3Var2.setTextSize(1, 16.0f);
                            zw3Var2.setInputType(573441);
                            zw3Var2.setRawInputType(573441);
                            r1c.D(zw3Var2, p0c.u6, go9Var.H0);
                            r1c.l(zw3Var2, 30, p0c.A6, go9Var.H0);
                            zw3Var2.setCursorSize(bm.M(19.0f));
                            zw3Var2.setCursorWidth(1.5f);
                            zw3Var2.setHint(wi6.M0(2131749909, null));
                            r1c.X(zw3Var2, p0c.y8, go9Var.H0);
                            zw3Var2.setBackground(null);
                            frameLayout2.addView(zw3Var2, o6f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zw3Var2.addTextChangedListener(new c00(strArr2, c64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                g16Var2.r(frameLayout2, o6f.o(-1, 44));
                                g16Var2.k();
                            }
                            if (!wn9Var2.m.isEmpty()) {
                                g16Var2.b(R.drawable.msg_select, wi6.M0(2131745254, null), new ao9(fo9Var2, (byte) 1), false);
                            }
                            g16Var2.q(c64Var2);
                            g16Var2.c0();
                            break;
                        }
                        break;
                    default:
                        wn9 wn9Var3 = fo9Var2.d;
                        if (!wn9Var3.j.isEmpty()) {
                            final g16 g16Var3 = new g16(go9Var.c, go9Var.H0, go9Var.U1, false, true, false);
                            g16Var3.t = false;
                            g16Var3.q0 = true;
                            g16Var3.d0(0.0f, bm.M(-8.0f));
                            g16Var3.i0 = true;
                            g16Var3.p = new mo1(g16Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(wn9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: xn9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    fo9 fo9Var3 = fo9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            c64 c64Var3 = new c64(context4, go9Var.a, 0, false, new vpc() { // from class: yn9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    fo9 fo9Var3 = fo9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = bm.M3(lowerCase);
                                            wn9 wn9Var22 = fo9Var3.d;
                                            boolean isEmpty = wn9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wn9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || nu9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) wn9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = qn9.b;
                                                    ykc M = ykc.M(qn9.class);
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
                                                String M0 = wi6.M0(2131749910, null);
                                                int i4 = kn9.b;
                                                ykc M2 = ykc.M(kn9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = bm.M3(lowerCase2);
                                            wn9 wn9Var32 = fo9Var3.d;
                                            boolean isEmpty2 = wn9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wn9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || nu9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) wn9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = hn9.b;
                                                    ykc M4 = ykc.M(hn9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = wi6.M0(2131749916, null);
                                                int i7 = kn9.b;
                                                ykc M5 = ykc.M(kn9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = bm.M3(lowerCase3);
                                            wn9 wn9Var4 = fo9Var3.d;
                                            boolean isEmpty3 = wn9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = wn9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || nu9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) wn9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = tn9.b;
                                                    ykc M6 = ykc.M(tn9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = wi6.M0(2131749908, null);
                                                int i10 = kn9.b;
                                                ykc M7 = ykc.M(kn9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new aqc() { // from class: zn9
                                @Override // aqc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i22 = 0;
                                    g16 g16Var22 = g16Var3;
                                    fo9 fo9Var3 = fo9Var2;
                                    ykc ykcVar = (ykc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ykcVar.H).document.id;
                                            boolean contains = fo9Var3.d.l.contains(Long.valueOf(j));
                                            wn9 wn9Var22 = fo9Var3.d;
                                            if (contains) {
                                                wn9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = wn9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wn9Var22.h;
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
                                            wn9Var22.r();
                                            g16Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) ykcVar.H).backdrop_id;
                                            boolean contains2 = fo9Var3.d.m.contains(Integer.valueOf(i3));
                                            wn9 wn9Var32 = fo9Var3.d;
                                            if (contains2) {
                                                wn9Var32.m.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = wn9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wn9Var32.i;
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
                                            wn9Var32.r();
                                            g16Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ykcVar.H).document.id;
                                            boolean contains3 = fo9Var3.d.n.contains(Long.valueOf(j3));
                                            wn9 wn9Var4 = fo9Var3.d;
                                            if (contains3) {
                                                wn9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = wn9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wn9Var4.j;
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
                                            wn9Var4.r();
                                            g16Var22.v();
                                            break;
                                    }
                                }
                            }, null, go9Var.H0, (byte) 3);
                            c64Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            r1c.s(imageView3, p0c.z8, go9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, o6f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zw3 zw3Var3 = new zw3(context4, go9Var.H0);
                            zw3Var3.setTextSize(1, 16.0f);
                            zw3Var3.setInputType(573441);
                            zw3Var3.setRawInputType(573441);
                            r1c.D(zw3Var3, p0c.u6, go9Var.H0);
                            r1c.l(zw3Var3, 30, p0c.A6, go9Var.H0);
                            zw3Var3.setCursorSize(bm.M(19.0f));
                            zw3Var3.setCursorWidth(1.5f);
                            zw3Var3.setHint(wi6.M0(2131749909, null));
                            r1c.X(zw3Var3, p0c.y8, go9Var.H0);
                            zw3Var3.setBackground(null);
                            frameLayout3.addView(zw3Var3, o6f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zw3Var3.addTextChangedListener(new c00(strArr3, c64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                g16Var3.r(frameLayout3, o6f.o(-1, 44));
                                g16Var3.k();
                            }
                            if (!wn9Var3.n.isEmpty()) {
                                g16Var3.b(R.drawable.msg_select, wi6.M0(2131745254, null), new ao9(fo9Var2, (byte) 2), false);
                            }
                            g16Var3.q(c64Var3);
                            g16Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        mn9 mn9Var3 = new mn9(context, this.H0);
        this.T1 = mn9Var3;
        mn9Var3.setValue(wi6.M0(2131750302, null));
        linearLayout.addView(mn9Var3, o6f.t(-2, -2, 16, 0, 0, 6, 0));
        final byte b3 = 1;
        mn9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: eo9
            public final /* synthetic */ go9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                final fo9 fo9Var2 = fo9Var;
                go9 go9Var = this.b;
                switch (b32) {
                    case 0:
                        wn9 wn9Var = fo9Var2.d;
                        if (!wn9Var.h.isEmpty()) {
                            final g16 g16Var = new g16(go9Var.c, go9Var.H0, go9Var.S1, false, true, false);
                            g16Var.t = false;
                            g16Var.q0 = true;
                            g16Var.d0(0.0f, bm.M(-8.0f));
                            g16Var.i0 = true;
                            g16Var.p = new mo1(g16Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(wn9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: xn9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    fo9 fo9Var3 = fo9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = go9Var.a;
                            Context context2 = context;
                            c64 c64Var = new c64(context2, i, 0, false, new vpc() { // from class: yn9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    fo9 fo9Var3 = fo9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = bm.M3(lowerCase);
                                            wn9 wn9Var22 = fo9Var3.d;
                                            boolean isEmpty = wn9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wn9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || nu9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) wn9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = qn9.b;
                                                    ykc M = ykc.M(qn9.class);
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
                                                String M0 = wi6.M0(2131749910, null);
                                                int i4 = kn9.b;
                                                ykc M2 = ykc.M(kn9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = bm.M3(lowerCase2);
                                            wn9 wn9Var32 = fo9Var3.d;
                                            boolean isEmpty2 = wn9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wn9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || nu9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) wn9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = hn9.b;
                                                    ykc M4 = ykc.M(hn9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = wi6.M0(2131749916, null);
                                                int i7 = kn9.b;
                                                ykc M5 = ykc.M(kn9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = bm.M3(lowerCase3);
                                            wn9 wn9Var4 = fo9Var3.d;
                                            boolean isEmpty3 = wn9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = wn9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || nu9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) wn9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = tn9.b;
                                                    ykc M6 = ykc.M(tn9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = wi6.M0(2131749908, null);
                                                int i10 = kn9.b;
                                                ykc M7 = ykc.M(kn9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new aqc() { // from class: zn9
                                @Override // aqc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    int i22 = 0;
                                    g16 g16Var22 = g16Var;
                                    fo9 fo9Var3 = fo9Var2;
                                    ykc ykcVar = (ykc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ykcVar.H).document.id;
                                            boolean contains = fo9Var3.d.l.contains(Long.valueOf(j));
                                            wn9 wn9Var22 = fo9Var3.d;
                                            if (contains) {
                                                wn9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = wn9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wn9Var22.h;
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
                                            wn9Var22.r();
                                            g16Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) ykcVar.H).backdrop_id;
                                            boolean contains2 = fo9Var3.d.m.contains(Integer.valueOf(i3));
                                            wn9 wn9Var32 = fo9Var3.d;
                                            if (contains2) {
                                                wn9Var32.m.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = wn9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wn9Var32.i;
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
                                            wn9Var32.r();
                                            g16Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ykcVar.H).document.id;
                                            boolean contains3 = fo9Var3.d.n.contains(Long.valueOf(j3));
                                            wn9 wn9Var4 = fo9Var3.d;
                                            if (contains3) {
                                                wn9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = wn9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wn9Var4.j;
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
                                            wn9Var4.r();
                                            g16Var22.v();
                                            break;
                                    }
                                }
                            }, null, go9Var.H0, (byte) 1);
                            c64Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            r1c.s(imageView, p0c.z8, go9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, o6f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zw3 zw3Var = new zw3(context2, go9Var.H0);
                            zw3Var.setTextSize(1, 16.0f);
                            zw3Var.setInputType(573441);
                            zw3Var.setRawInputType(573441);
                            r1c.D(zw3Var, p0c.u6, go9Var.H0);
                            r1c.l(zw3Var, 30, p0c.A6, go9Var.H0);
                            zw3Var.setCursorSize(bm.M(19.0f));
                            zw3Var.setCursorWidth(1.5f);
                            zw3Var.setHint(wi6.M0(2131749909, null));
                            r1c.X(zw3Var, p0c.y8, go9Var.H0);
                            zw3Var.setBackground(null);
                            frameLayout.addView(zw3Var, o6f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zw3Var.addTextChangedListener(new c00(strArr, c64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                g16Var.r(frameLayout, o6f.o(-1, 44));
                                g16Var.k();
                            }
                            if (!wn9Var.l.isEmpty()) {
                                g16Var.b(R.drawable.msg_select, wi6.M0(2131745254, null), new ao9(fo9Var2, (byte) 0), false);
                            }
                            g16Var.q(c64Var);
                            g16Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        wn9 wn9Var2 = fo9Var2.d;
                        if (!wn9Var2.i.isEmpty()) {
                            final g16 g16Var2 = new g16(go9Var.c, go9Var.H0, go9Var.T1, false, true, false);
                            g16Var2.t = false;
                            g16Var2.q0 = true;
                            g16Var2.d0(0.0f, bm.M(-8.0f));
                            g16Var2.i0 = true;
                            g16Var2.p = new mo1(g16Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(wn9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: xn9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    fo9 fo9Var3 = fo9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = go9Var.a;
                            Context context3 = context;
                            c64 c64Var2 = new c64(context3, i2, 0, false, new vpc() { // from class: yn9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    fo9 fo9Var3 = fo9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = bm.M3(lowerCase);
                                            wn9 wn9Var22 = fo9Var3.d;
                                            boolean isEmpty = wn9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wn9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || nu9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) wn9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = qn9.b;
                                                    ykc M = ykc.M(qn9.class);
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
                                                String M0 = wi6.M0(2131749910, null);
                                                int i4 = kn9.b;
                                                ykc M2 = ykc.M(kn9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = bm.M3(lowerCase2);
                                            wn9 wn9Var32 = fo9Var3.d;
                                            boolean isEmpty2 = wn9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wn9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || nu9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) wn9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = hn9.b;
                                                    ykc M4 = ykc.M(hn9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = wi6.M0(2131749916, null);
                                                int i7 = kn9.b;
                                                ykc M5 = ykc.M(kn9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = bm.M3(lowerCase3);
                                            wn9 wn9Var4 = fo9Var3.d;
                                            boolean isEmpty3 = wn9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = wn9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || nu9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) wn9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = tn9.b;
                                                    ykc M6 = ykc.M(tn9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = wi6.M0(2131749908, null);
                                                int i10 = kn9.b;
                                                ykc M7 = ykc.M(kn9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new aqc() { // from class: zn9
                                @Override // aqc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i22 = 0;
                                    g16 g16Var22 = g16Var2;
                                    fo9 fo9Var3 = fo9Var2;
                                    ykc ykcVar = (ykc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ykcVar.H).document.id;
                                            boolean contains = fo9Var3.d.l.contains(Long.valueOf(j));
                                            wn9 wn9Var22 = fo9Var3.d;
                                            if (contains) {
                                                wn9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = wn9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wn9Var22.h;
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
                                            wn9Var22.r();
                                            g16Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) ykcVar.H).backdrop_id;
                                            boolean contains2 = fo9Var3.d.m.contains(Integer.valueOf(i3));
                                            wn9 wn9Var32 = fo9Var3.d;
                                            if (contains2) {
                                                wn9Var32.m.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = wn9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wn9Var32.i;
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
                                            wn9Var32.r();
                                            g16Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ykcVar.H).document.id;
                                            boolean contains3 = fo9Var3.d.n.contains(Long.valueOf(j3));
                                            wn9 wn9Var4 = fo9Var3.d;
                                            if (contains3) {
                                                wn9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = wn9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wn9Var4.j;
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
                                            wn9Var4.r();
                                            g16Var22.v();
                                            break;
                                    }
                                }
                            }, null, go9Var.H0, (byte) 2);
                            c64Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            r1c.s(imageView2, p0c.z8, go9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, o6f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zw3 zw3Var2 = new zw3(context3, go9Var.H0);
                            zw3Var2.setTextSize(1, 16.0f);
                            zw3Var2.setInputType(573441);
                            zw3Var2.setRawInputType(573441);
                            r1c.D(zw3Var2, p0c.u6, go9Var.H0);
                            r1c.l(zw3Var2, 30, p0c.A6, go9Var.H0);
                            zw3Var2.setCursorSize(bm.M(19.0f));
                            zw3Var2.setCursorWidth(1.5f);
                            zw3Var2.setHint(wi6.M0(2131749909, null));
                            r1c.X(zw3Var2, p0c.y8, go9Var.H0);
                            zw3Var2.setBackground(null);
                            frameLayout2.addView(zw3Var2, o6f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zw3Var2.addTextChangedListener(new c00(strArr2, c64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                g16Var2.r(frameLayout2, o6f.o(-1, 44));
                                g16Var2.k();
                            }
                            if (!wn9Var2.m.isEmpty()) {
                                g16Var2.b(R.drawable.msg_select, wi6.M0(2131745254, null), new ao9(fo9Var2, (byte) 1), false);
                            }
                            g16Var2.q(c64Var2);
                            g16Var2.c0();
                            break;
                        }
                        break;
                    default:
                        wn9 wn9Var3 = fo9Var2.d;
                        if (!wn9Var3.j.isEmpty()) {
                            final g16 g16Var3 = new g16(go9Var.c, go9Var.H0, go9Var.U1, false, true, false);
                            g16Var3.t = false;
                            g16Var3.q0 = true;
                            g16Var3.d0(0.0f, bm.M(-8.0f));
                            g16Var3.i0 = true;
                            g16Var3.p = new mo1(g16Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(wn9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: xn9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    fo9 fo9Var3 = fo9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            c64 c64Var3 = new c64(context4, go9Var.a, 0, false, new vpc() { // from class: yn9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    fo9 fo9Var3 = fo9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = bm.M3(lowerCase);
                                            wn9 wn9Var22 = fo9Var3.d;
                                            boolean isEmpty = wn9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wn9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || nu9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) wn9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = qn9.b;
                                                    ykc M = ykc.M(qn9.class);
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
                                                String M0 = wi6.M0(2131749910, null);
                                                int i4 = kn9.b;
                                                ykc M2 = ykc.M(kn9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = bm.M3(lowerCase2);
                                            wn9 wn9Var32 = fo9Var3.d;
                                            boolean isEmpty2 = wn9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wn9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || nu9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) wn9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = hn9.b;
                                                    ykc M4 = ykc.M(hn9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = wi6.M0(2131749916, null);
                                                int i7 = kn9.b;
                                                ykc M5 = ykc.M(kn9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = bm.M3(lowerCase3);
                                            wn9 wn9Var4 = fo9Var3.d;
                                            boolean isEmpty3 = wn9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = wn9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || nu9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) wn9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = tn9.b;
                                                    ykc M6 = ykc.M(tn9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = wi6.M0(2131749908, null);
                                                int i10 = kn9.b;
                                                ykc M7 = ykc.M(kn9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new aqc() { // from class: zn9
                                @Override // aqc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i22 = 0;
                                    g16 g16Var22 = g16Var3;
                                    fo9 fo9Var3 = fo9Var2;
                                    ykc ykcVar = (ykc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ykcVar.H).document.id;
                                            boolean contains = fo9Var3.d.l.contains(Long.valueOf(j));
                                            wn9 wn9Var22 = fo9Var3.d;
                                            if (contains) {
                                                wn9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = wn9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wn9Var22.h;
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
                                            wn9Var22.r();
                                            g16Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) ykcVar.H).backdrop_id;
                                            boolean contains2 = fo9Var3.d.m.contains(Integer.valueOf(i3));
                                            wn9 wn9Var32 = fo9Var3.d;
                                            if (contains2) {
                                                wn9Var32.m.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = wn9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wn9Var32.i;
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
                                            wn9Var32.r();
                                            g16Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ykcVar.H).document.id;
                                            boolean contains3 = fo9Var3.d.n.contains(Long.valueOf(j3));
                                            wn9 wn9Var4 = fo9Var3.d;
                                            if (contains3) {
                                                wn9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = wn9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wn9Var4.j;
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
                                            wn9Var4.r();
                                            g16Var22.v();
                                            break;
                                    }
                                }
                            }, null, go9Var.H0, (byte) 3);
                            c64Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            r1c.s(imageView3, p0c.z8, go9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, o6f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zw3 zw3Var3 = new zw3(context4, go9Var.H0);
                            zw3Var3.setTextSize(1, 16.0f);
                            zw3Var3.setInputType(573441);
                            zw3Var3.setRawInputType(573441);
                            r1c.D(zw3Var3, p0c.u6, go9Var.H0);
                            r1c.l(zw3Var3, 30, p0c.A6, go9Var.H0);
                            zw3Var3.setCursorSize(bm.M(19.0f));
                            zw3Var3.setCursorWidth(1.5f);
                            zw3Var3.setHint(wi6.M0(2131749909, null));
                            r1c.X(zw3Var3, p0c.y8, go9Var.H0);
                            zw3Var3.setBackground(null);
                            frameLayout3.addView(zw3Var3, o6f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zw3Var3.addTextChangedListener(new c00(strArr3, c64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                g16Var3.r(frameLayout3, o6f.o(-1, 44));
                                g16Var3.k();
                            }
                            if (!wn9Var3.n.isEmpty()) {
                                g16Var3.b(R.drawable.msg_select, wi6.M0(2131745254, null), new ao9(fo9Var2, (byte) 2), false);
                            }
                            g16Var3.q(c64Var3);
                            g16Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        mn9 mn9Var4 = new mn9(context, this.H0);
        this.U1 = mn9Var4;
        mn9Var4.setValue(wi6.M0(2131750294, null));
        linearLayout.addView(mn9Var4, o6f.t(-2, -2, 16, 0, 0, 0, 0));
        mn9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: eo9
            public final /* synthetic */ go9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                final fo9 fo9Var2 = fo9Var;
                go9 go9Var = this.b;
                switch (b32) {
                    case 0:
                        wn9 wn9Var = fo9Var2.d;
                        if (!wn9Var.h.isEmpty()) {
                            final g16 g16Var = new g16(go9Var.c, go9Var.H0, go9Var.S1, false, true, false);
                            g16Var.t = false;
                            g16Var.q0 = true;
                            g16Var.d0(0.0f, bm.M(-8.0f));
                            g16Var.i0 = true;
                            g16Var.p = new mo1(g16Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(wn9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: xn9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    fo9 fo9Var3 = fo9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = go9Var.a;
                            Context context2 = context;
                            c64 c64Var = new c64(context2, i, 0, false, new vpc() { // from class: yn9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    fo9 fo9Var3 = fo9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = bm.M3(lowerCase);
                                            wn9 wn9Var22 = fo9Var3.d;
                                            boolean isEmpty = wn9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wn9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || nu9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) wn9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = qn9.b;
                                                    ykc M = ykc.M(qn9.class);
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
                                                String M0 = wi6.M0(2131749910, null);
                                                int i4 = kn9.b;
                                                ykc M2 = ykc.M(kn9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = bm.M3(lowerCase2);
                                            wn9 wn9Var32 = fo9Var3.d;
                                            boolean isEmpty2 = wn9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wn9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || nu9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) wn9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = hn9.b;
                                                    ykc M4 = ykc.M(hn9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = wi6.M0(2131749916, null);
                                                int i7 = kn9.b;
                                                ykc M5 = ykc.M(kn9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = bm.M3(lowerCase3);
                                            wn9 wn9Var4 = fo9Var3.d;
                                            boolean isEmpty3 = wn9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = wn9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || nu9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) wn9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = tn9.b;
                                                    ykc M6 = ykc.M(tn9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = wi6.M0(2131749908, null);
                                                int i10 = kn9.b;
                                                ykc M7 = ykc.M(kn9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new aqc() { // from class: zn9
                                @Override // aqc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    int i22 = 0;
                                    g16 g16Var22 = g16Var;
                                    fo9 fo9Var3 = fo9Var2;
                                    ykc ykcVar = (ykc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ykcVar.H).document.id;
                                            boolean contains = fo9Var3.d.l.contains(Long.valueOf(j));
                                            wn9 wn9Var22 = fo9Var3.d;
                                            if (contains) {
                                                wn9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = wn9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wn9Var22.h;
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
                                            wn9Var22.r();
                                            g16Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) ykcVar.H).backdrop_id;
                                            boolean contains2 = fo9Var3.d.m.contains(Integer.valueOf(i3));
                                            wn9 wn9Var32 = fo9Var3.d;
                                            if (contains2) {
                                                wn9Var32.m.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = wn9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wn9Var32.i;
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
                                            wn9Var32.r();
                                            g16Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ykcVar.H).document.id;
                                            boolean contains3 = fo9Var3.d.n.contains(Long.valueOf(j3));
                                            wn9 wn9Var4 = fo9Var3.d;
                                            if (contains3) {
                                                wn9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = wn9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wn9Var4.j;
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
                                            wn9Var4.r();
                                            g16Var22.v();
                                            break;
                                    }
                                }
                            }, null, go9Var.H0, (byte) 1);
                            c64Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            r1c.s(imageView, p0c.z8, go9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, o6f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zw3 zw3Var = new zw3(context2, go9Var.H0);
                            zw3Var.setTextSize(1, 16.0f);
                            zw3Var.setInputType(573441);
                            zw3Var.setRawInputType(573441);
                            r1c.D(zw3Var, p0c.u6, go9Var.H0);
                            r1c.l(zw3Var, 30, p0c.A6, go9Var.H0);
                            zw3Var.setCursorSize(bm.M(19.0f));
                            zw3Var.setCursorWidth(1.5f);
                            zw3Var.setHint(wi6.M0(2131749909, null));
                            r1c.X(zw3Var, p0c.y8, go9Var.H0);
                            zw3Var.setBackground(null);
                            frameLayout.addView(zw3Var, o6f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zw3Var.addTextChangedListener(new c00(strArr, c64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                g16Var.r(frameLayout, o6f.o(-1, 44));
                                g16Var.k();
                            }
                            if (!wn9Var.l.isEmpty()) {
                                g16Var.b(R.drawable.msg_select, wi6.M0(2131745254, null), new ao9(fo9Var2, (byte) 0), false);
                            }
                            g16Var.q(c64Var);
                            g16Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        wn9 wn9Var2 = fo9Var2.d;
                        if (!wn9Var2.i.isEmpty()) {
                            final g16 g16Var2 = new g16(go9Var.c, go9Var.H0, go9Var.T1, false, true, false);
                            g16Var2.t = false;
                            g16Var2.q0 = true;
                            g16Var2.d0(0.0f, bm.M(-8.0f));
                            g16Var2.i0 = true;
                            g16Var2.p = new mo1(g16Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(wn9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: xn9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    fo9 fo9Var3 = fo9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = go9Var.a;
                            Context context3 = context;
                            c64 c64Var2 = new c64(context3, i2, 0, false, new vpc() { // from class: yn9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    fo9 fo9Var3 = fo9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = bm.M3(lowerCase);
                                            wn9 wn9Var22 = fo9Var3.d;
                                            boolean isEmpty = wn9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wn9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || nu9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) wn9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = qn9.b;
                                                    ykc M = ykc.M(qn9.class);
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
                                                String M0 = wi6.M0(2131749910, null);
                                                int i4 = kn9.b;
                                                ykc M2 = ykc.M(kn9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = bm.M3(lowerCase2);
                                            wn9 wn9Var32 = fo9Var3.d;
                                            boolean isEmpty2 = wn9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wn9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || nu9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) wn9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = hn9.b;
                                                    ykc M4 = ykc.M(hn9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = wi6.M0(2131749916, null);
                                                int i7 = kn9.b;
                                                ykc M5 = ykc.M(kn9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = bm.M3(lowerCase3);
                                            wn9 wn9Var4 = fo9Var3.d;
                                            boolean isEmpty3 = wn9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = wn9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || nu9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) wn9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = tn9.b;
                                                    ykc M6 = ykc.M(tn9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = wi6.M0(2131749908, null);
                                                int i10 = kn9.b;
                                                ykc M7 = ykc.M(kn9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new aqc() { // from class: zn9
                                @Override // aqc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i22 = 0;
                                    g16 g16Var22 = g16Var2;
                                    fo9 fo9Var3 = fo9Var2;
                                    ykc ykcVar = (ykc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ykcVar.H).document.id;
                                            boolean contains = fo9Var3.d.l.contains(Long.valueOf(j));
                                            wn9 wn9Var22 = fo9Var3.d;
                                            if (contains) {
                                                wn9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = wn9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wn9Var22.h;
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
                                            wn9Var22.r();
                                            g16Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) ykcVar.H).backdrop_id;
                                            boolean contains2 = fo9Var3.d.m.contains(Integer.valueOf(i3));
                                            wn9 wn9Var32 = fo9Var3.d;
                                            if (contains2) {
                                                wn9Var32.m.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = wn9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wn9Var32.i;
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
                                            wn9Var32.r();
                                            g16Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ykcVar.H).document.id;
                                            boolean contains3 = fo9Var3.d.n.contains(Long.valueOf(j3));
                                            wn9 wn9Var4 = fo9Var3.d;
                                            if (contains3) {
                                                wn9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = wn9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wn9Var4.j;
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
                                            wn9Var4.r();
                                            g16Var22.v();
                                            break;
                                    }
                                }
                            }, null, go9Var.H0, (byte) 2);
                            c64Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            r1c.s(imageView2, p0c.z8, go9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, o6f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zw3 zw3Var2 = new zw3(context3, go9Var.H0);
                            zw3Var2.setTextSize(1, 16.0f);
                            zw3Var2.setInputType(573441);
                            zw3Var2.setRawInputType(573441);
                            r1c.D(zw3Var2, p0c.u6, go9Var.H0);
                            r1c.l(zw3Var2, 30, p0c.A6, go9Var.H0);
                            zw3Var2.setCursorSize(bm.M(19.0f));
                            zw3Var2.setCursorWidth(1.5f);
                            zw3Var2.setHint(wi6.M0(2131749909, null));
                            r1c.X(zw3Var2, p0c.y8, go9Var.H0);
                            zw3Var2.setBackground(null);
                            frameLayout2.addView(zw3Var2, o6f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zw3Var2.addTextChangedListener(new c00(strArr2, c64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                g16Var2.r(frameLayout2, o6f.o(-1, 44));
                                g16Var2.k();
                            }
                            if (!wn9Var2.m.isEmpty()) {
                                g16Var2.b(R.drawable.msg_select, wi6.M0(2131745254, null), new ao9(fo9Var2, (byte) 1), false);
                            }
                            g16Var2.q(c64Var2);
                            g16Var2.c0();
                            break;
                        }
                        break;
                    default:
                        wn9 wn9Var3 = fo9Var2.d;
                        if (!wn9Var3.j.isEmpty()) {
                            final g16 g16Var3 = new g16(go9Var.c, go9Var.H0, go9Var.U1, false, true, false);
                            g16Var3.t = false;
                            g16Var3.q0 = true;
                            g16Var3.d0(0.0f, bm.M(-8.0f));
                            g16Var3.i0 = true;
                            g16Var3.p = new mo1(g16Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(wn9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: xn9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    fo9 fo9Var3 = fo9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fo9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fo9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fo9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            c64 c64Var3 = new c64(context4, go9Var.a, 0, false, new vpc() { // from class: yn9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // vpc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    fo9 fo9Var3 = fo9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = bm.M3(lowerCase);
                                            wn9 wn9Var22 = fo9Var3.d;
                                            boolean isEmpty = wn9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wn9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || nu9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) wn9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = qn9.b;
                                                    ykc M = ykc.M(qn9.class);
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
                                                String M0 = wi6.M0(2131749910, null);
                                                int i4 = kn9.b;
                                                ykc M2 = ykc.M(kn9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = bm.M3(lowerCase2);
                                            wn9 wn9Var32 = fo9Var3.d;
                                            boolean isEmpty2 = wn9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wn9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || nu9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) wn9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = hn9.b;
                                                    ykc M4 = ykc.M(hn9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = wi6.M0(2131749916, null);
                                                int i7 = kn9.b;
                                                ykc M5 = ykc.M(kn9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = bm.M3(lowerCase3);
                                            wn9 wn9Var4 = fo9Var3.d;
                                            boolean isEmpty3 = wn9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = wn9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || nu9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) wn9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = tn9.b;
                                                    ykc M6 = ykc.M(tn9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = wi6.M0(2131749908, null);
                                                int i10 = kn9.b;
                                                ykc M7 = ykc.M(kn9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new aqc() { // from class: zn9
                                @Override // aqc
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i22 = 0;
                                    g16 g16Var22 = g16Var3;
                                    fo9 fo9Var3 = fo9Var2;
                                    ykc ykcVar = (ykc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ykcVar.H).document.id;
                                            boolean contains = fo9Var3.d.l.contains(Long.valueOf(j));
                                            wn9 wn9Var22 = fo9Var3.d;
                                            if (contains) {
                                                wn9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = wn9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wn9Var22.h;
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
                                            wn9Var22.r();
                                            g16Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) ykcVar.H).backdrop_id;
                                            boolean contains2 = fo9Var3.d.m.contains(Integer.valueOf(i3));
                                            wn9 wn9Var32 = fo9Var3.d;
                                            if (contains2) {
                                                wn9Var32.m.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = wn9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wn9Var32.i;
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
                                            wn9Var32.r();
                                            g16Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ykcVar.H).document.id;
                                            boolean contains3 = fo9Var3.d.n.contains(Long.valueOf(j3));
                                            wn9 wn9Var4 = fo9Var3.d;
                                            if (contains3) {
                                                wn9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = wn9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wn9Var4.j;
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
                                            wn9Var4.r();
                                            g16Var22.v();
                                            break;
                                    }
                                }
                            }, null, go9Var.H0, (byte) 3);
                            c64Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            r1c.s(imageView3, p0c.z8, go9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, o6f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zw3 zw3Var3 = new zw3(context4, go9Var.H0);
                            zw3Var3.setTextSize(1, 16.0f);
                            zw3Var3.setInputType(573441);
                            zw3Var3.setRawInputType(573441);
                            r1c.D(zw3Var3, p0c.u6, go9Var.H0);
                            r1c.l(zw3Var3, 30, p0c.A6, go9Var.H0);
                            zw3Var3.setCursorSize(bm.M(19.0f));
                            zw3Var3.setCursorWidth(1.5f);
                            zw3Var3.setHint(wi6.M0(2131749909, null));
                            r1c.X(zw3Var3, p0c.y8, go9Var.H0);
                            zw3Var3.setBackground(null);
                            frameLayout3.addView(zw3Var3, o6f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zw3Var3.addTextChangedListener(new c00(strArr3, c64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                g16Var3.r(frameLayout3, o6f.o(-1, 44));
                                g16Var3.k();
                            }
                            if (!wn9Var3.n.isEmpty()) {
                                g16Var3.b(R.drawable.msg_select, wi6.M0(2131745254, null), new ao9(fo9Var2, (byte) 2), false);
                            }
                            g16Var3.q(c64Var3);
                            g16Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        getContext();
        jc5 jc5Var = new jc5(3);
        byte b4 = 15;
        jc5Var.O = new es0(this, b4);
        this.j1.setLayoutManager(jc5Var);
        this.j1.setOnItemClickListener(new if8((Object) this, (Object) fo9Var, (byte) 23));
        this.j1.setPadding(bm.M(8.0f) + this.s0, 0, bm.M(8.0f) + this.s0, 0);
        this.j1.setOnScrollListener(new eq7(this, b4));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.j1.setItemAnimator(qe3Var);
        this.j1.setItemSelectorColorProvider(new ze8((byte) 24));
        y4b y4bVar = new y4b(context);
        this.V1 = y4bVar;
        int M = bm.M(20.0f);
        int M2 = bm.M(9.0f);
        y4bVar.h = M;
        y4bVar.n = M2;
        y4bVar.setRoundRadius(bm.M(22.0f));
        y4bVar.setFullRect(true);
        bm.o2(new gr9(y4bVar, (byte) 13), 12.0f, 12, new ArrayList());
        y4bVar.setPivotY(0.0f);
        this.c.addView(y4bVar, o6f.e(-1, -2, 55));
        this.d2.O(false);
        fo9Var.h = new bo9(this, (byte) 1);
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        zb zbVar = new zb(this, bi9Var, getContext(), this.a, new ys8(this, (byte) 11), this.H0, (byte) 3);
        this.d2 = zbVar;
        return zbVar;
    }

    @Override // sz0
    public final CharSequence F0() {
        String str = this.O1;
        return str != null ? str : wi6.M0(2131749668, null);
    }

    @Override // sz0
    public final void K0(float f) {
        float y = this.b.getY() + f;
        y4b y4bVar = this.V1;
        float measuredHeight = y - y4bVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + bm.M(8.0f)) / y4bVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / bm.O(128.0f))));
        }
        y4bVar.setScaleX(l);
        y4bVar.setScaleY(l);
        y4bVar.setAlpha(bm.B1(l, 0.5f, 1.0f));
        y4bVar.setTranslationY(measuredHeight);
    }

    public final void U0() {
        int U;
        ykc G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            bi9 bi9Var = this.j1;
            if (i >= bi9Var.getChildCount()) {
                break;
            }
            View childAt = bi9Var.getChildAt(i);
            if ((childAt instanceof po4) && (U = RecyclerView.U(childAt) - 1) >= 0 && (G = this.d2.G(U)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        fo9 fo9Var = this.P1;
        if (z) {
            fo9Var.c.a();
        }
        if (z2) {
            fo9Var.d.q(false);
        }
    }
}
