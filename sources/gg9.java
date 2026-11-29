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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gg9 extends nz0 {
    public static final /* synthetic */ int f2 = 0;
    public final String S1;
    public final fg9 T1;
    public final HorizontalScrollView U1;
    public final qf9 V1;
    public final qf9 W1;
    public final qf9 X1;
    public final qf9 Y1;
    public final cwa Z1;
    public p72 a2;
    public final HashSet b2;
    public boolean c2;
    public wb d2;
    public boolean e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg9(final Context context, String str, final fg9 fg9Var) {
        super(2, (wqb) null, context, false);
        final byte b = 2;
        final byte b2 = 0;
        this.b2 = new HashSet();
        this.E1 = hm.L(12.0f);
        J();
        this.S1 = str;
        this.T1 = fg9Var;
        this.o1.setTitle(K0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(hm.L(11.0f), hm.L(6.0f), hm.L(11.0f), hm.L(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.U1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        qf9 qf9Var = new qf9(this.J0, context, false);
        this.V1 = qf9Var;
        qf9Var.setSorting(fg9Var.c.q);
        linearLayout.addView(qf9Var, dve.t(-2, -2, 16, 0, 0, 6, 0));
        qf9Var.setOnClickListener(new y09(this, fg9Var, (byte) 4));
        qf9 qf9Var2 = new qf9(this.J0, context, false);
        this.W1 = qf9Var2;
        qf9Var2.setValue(nd6.M0(2131750316, null));
        linearLayout.addView(qf9Var2, dve.t(-2, -2, 16, 0, 0, 6, 0));
        qf9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: eg9
            public final /* synthetic */ gg9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                final fg9 fg9Var2 = fg9Var;
                gg9 gg9Var = this.b;
                switch (b3) {
                    case 0:
                        yf9 yf9Var = fg9Var2.c;
                        if (!yf9Var.g.isEmpty()) {
                            final bw5 bw5Var = new bw5(gg9Var.c, gg9Var.J0, gg9Var.W1, false, true, false);
                            bw5Var.t = false;
                            bw5Var.e0 = true;
                            bw5Var.b0(0.0f, hm.L(-8.0f));
                            bw5Var.X = true;
                            bw5Var.p = new vo1(bw5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(yf9Var.g);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: zf9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    fg9 fg9Var3 = fg9Var2;
                                    switch (b5) {
                                        case 0:
                                            Integer num = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = gg9Var.a;
                            kfc kfcVar = new kfc() { // from class: ag9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b5 = b4;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList2 = arrayList;
                                    fg9 fg9Var3 = fg9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String I3 = hm.I3(lowerCase);
                                            yf9 yf9Var2 = fg9Var3.c;
                                            boolean isEmpty = yf9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i2 = 0;
                                            while (i2 < size) {
                                                Object obj3 = arrayList2.get(i2);
                                                i2++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yf9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(I3) || mk9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(I3))) {
                                                    Integer num = (Integer) yf9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = sf9.b;
                                                    ebc K = ebc.K(sf9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    K.L(z3);
                                                    arrayList3.add(K);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                arrayList3.add(of9.i(nd6.M0(2131749925, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String I32 = hm.I3(lowerCase2);
                                            yf9 yf9Var3 = fg9Var3.c;
                                            boolean isEmpty2 = yf9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList2.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yf9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(I32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mk9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(I32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) yf9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = if9.b;
                                                ebc K2 = ebc.K(if9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(of9.i(nd6.M0(2131749931, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String I33 = hm.I3(lowerCase3);
                                            yf9 yf9Var4 = fg9Var3.c;
                                            boolean isEmpty3 = yf9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList2.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = yf9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(I33) || mk9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(I33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) yf9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = vf9.b;
                                                ebc K3 = ebc.K(vf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(of9.i(nd6.M0(2131749923, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            pfc pfcVar = new pfc() { // from class: bg9
                                @Override // pfc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b5 = b4;
                                    int i2 = 0;
                                    bw5 bw5Var2 = bw5Var;
                                    fg9 fg9Var3 = fg9Var2;
                                    ebc ebcVar = (ebc) obj;
                                    switch (b5) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ebcVar.H).document.id;
                                            boolean contains = fg9Var3.c.k.contains(Long.valueOf(j));
                                            yf9 yf9Var2 = fg9Var3.c;
                                            if (contains) {
                                                yf9Var2.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yf9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = yf9Var2.g;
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
                                            yf9Var2.p();
                                            bw5Var2.u();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) ebcVar.H).backdrop_id;
                                            boolean contains2 = fg9Var3.c.l.contains(Integer.valueOf(i3));
                                            yf9 yf9Var3 = fg9Var3.c;
                                            if (contains2) {
                                                yf9Var3.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = yf9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = yf9Var3.h;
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
                                            yf9Var3.p();
                                            bw5Var2.u();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ebcVar.H).document.id;
                                            boolean contains3 = fg9Var3.c.m.contains(Long.valueOf(j3));
                                            yf9 yf9Var4 = fg9Var3.c;
                                            if (contains3) {
                                                yf9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yf9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yf9Var4.i;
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
                                            yf9Var4.p();
                                            bw5Var2.u();
                                            break;
                                    }
                                }
                            };
                            wqb wqbVar = gg9Var.J0;
                            Context context2 = context;
                            i44 i44Var = new i44(context2, i, 0, false, kfcVar, pfcVar, null, wqbVar, (byte) 6);
                            i44Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            asb.s(imageView, brb.F8, gg9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, dve.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var = new gv3(context2, gg9Var.J0);
                            gv3Var.setTextSize(1, 16.0f);
                            gv3Var.setInputType(573441);
                            gv3Var.setRawInputType(573441);
                            asb.D(gv3Var, brb.A6, gg9Var.J0);
                            asb.l(gv3Var, 30, brb.G6, gg9Var.J0);
                            gv3Var.setCursorSize(hm.L(19.0f));
                            gv3Var.setCursorWidth(1.5f);
                            gv3Var.setHint(nd6.M0(2131749924, null));
                            asb.X(gv3Var, brb.E8, gg9Var.J0);
                            gv3Var.setBackground(null);
                            frameLayout.addView(gv3Var, dve.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var.addTextChangedListener(new qz(strArr, i44Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                bw5Var.q(frameLayout, dve.o(-1, 44));
                                bw5Var.j();
                            }
                            if (!yf9Var.k.isEmpty()) {
                                bw5Var.b(R.drawable.msg_select, nd6.M0(2131745366, null), new cg9(fg9Var2, (byte) 0), false);
                            }
                            bw5Var.p(i44Var);
                            bw5Var.a0();
                            break;
                        }
                        break;
                    case 1:
                        yf9 yf9Var2 = fg9Var2.c;
                        if (!yf9Var2.h.isEmpty()) {
                            final bw5 bw5Var2 = new bw5(gg9Var.c, gg9Var.J0, gg9Var.X1, false, true, false);
                            bw5Var2.t = false;
                            bw5Var2.e0 = true;
                            bw5Var2.b0(0.0f, hm.L(-8.0f));
                            bw5Var2.X = true;
                            bw5Var2.p = new vo1(bw5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(yf9Var2.h);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: zf9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    fg9 fg9Var3 = fg9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = gg9Var.a;
                            kfc kfcVar2 = new kfc() { // from class: ag9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b52 = b5;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    fg9 fg9Var3 = fg9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String I3 = hm.I3(lowerCase);
                                            yf9 yf9Var22 = fg9Var3.c;
                                            boolean isEmpty = yf9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yf9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(I3) || mk9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(I3))) {
                                                    Integer num = (Integer) yf9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = sf9.b;
                                                    ebc K = ebc.K(sf9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    K.L(z3);
                                                    arrayList3.add(K);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                arrayList3.add(of9.i(nd6.M0(2131749925, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String I32 = hm.I3(lowerCase2);
                                            yf9 yf9Var3 = fg9Var3.c;
                                            boolean isEmpty2 = yf9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yf9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(I32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mk9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(I32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) yf9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = if9.b;
                                                ebc K2 = ebc.K(if9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(of9.i(nd6.M0(2131749931, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String I33 = hm.I3(lowerCase3);
                                            yf9 yf9Var4 = fg9Var3.c;
                                            boolean isEmpty3 = yf9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = yf9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(I33) || mk9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(I33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) yf9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = vf9.b;
                                                ebc K3 = ebc.K(vf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(of9.i(nd6.M0(2131749923, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            pfc pfcVar2 = new pfc() { // from class: bg9
                                @Override // pfc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i22 = 0;
                                    bw5 bw5Var22 = bw5Var2;
                                    fg9 fg9Var3 = fg9Var2;
                                    ebc ebcVar = (ebc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ebcVar.H).document.id;
                                            boolean contains = fg9Var3.c.k.contains(Long.valueOf(j));
                                            yf9 yf9Var22 = fg9Var3.c;
                                            if (contains) {
                                                yf9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yf9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yf9Var22.g;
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
                                            yf9Var22.p();
                                            bw5Var22.u();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) ebcVar.H).backdrop_id;
                                            boolean contains2 = fg9Var3.c.l.contains(Integer.valueOf(i3));
                                            yf9 yf9Var3 = fg9Var3.c;
                                            if (contains2) {
                                                yf9Var3.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = yf9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = yf9Var3.h;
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
                                            yf9Var3.p();
                                            bw5Var22.u();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ebcVar.H).document.id;
                                            boolean contains3 = fg9Var3.c.m.contains(Long.valueOf(j3));
                                            yf9 yf9Var4 = fg9Var3.c;
                                            if (contains3) {
                                                yf9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yf9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yf9Var4.i;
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
                                            yf9Var4.p();
                                            bw5Var22.u();
                                            break;
                                    }
                                }
                            };
                            wqb wqbVar2 = gg9Var.J0;
                            Context context3 = context;
                            i44 i44Var2 = new i44(context3, i2, 0, false, kfcVar2, pfcVar2, null, wqbVar2, (byte) 7);
                            i44Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            asb.s(imageView2, brb.F8, gg9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, dve.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var2 = new gv3(context3, gg9Var.J0);
                            gv3Var2.setTextSize(1, 16.0f);
                            gv3Var2.setInputType(573441);
                            gv3Var2.setRawInputType(573441);
                            asb.D(gv3Var2, brb.A6, gg9Var.J0);
                            asb.l(gv3Var2, 30, brb.G6, gg9Var.J0);
                            gv3Var2.setCursorSize(hm.L(19.0f));
                            gv3Var2.setCursorWidth(1.5f);
                            gv3Var2.setHint(nd6.M0(2131749924, null));
                            asb.X(gv3Var2, brb.E8, gg9Var.J0);
                            gv3Var2.setBackground(null);
                            frameLayout2.addView(gv3Var2, dve.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var2.addTextChangedListener(new qz(strArr2, i44Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                bw5Var2.q(frameLayout2, dve.o(-1, 44));
                                bw5Var2.j();
                            }
                            if (!yf9Var2.l.isEmpty()) {
                                bw5Var2.b(R.drawable.msg_select, nd6.M0(2131745366, null), new cg9(fg9Var2, (byte) 1), false);
                            }
                            bw5Var2.p(i44Var2);
                            bw5Var2.a0();
                            break;
                        }
                        break;
                    default:
                        yf9 yf9Var3 = fg9Var2.c;
                        if (!yf9Var3.i.isEmpty()) {
                            final bw5 bw5Var3 = new bw5(gg9Var.c, gg9Var.J0, gg9Var.Y1, false, true, false);
                            bw5Var3.t = false;
                            bw5Var3.e0 = true;
                            bw5Var3.b0(0.0f, hm.L(-8.0f));
                            bw5Var3.X = true;
                            bw5Var3.p = new vo1(bw5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(yf9Var3.i);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: zf9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    fg9 fg9Var3 = fg9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = gg9Var.a;
                            kfc kfcVar3 = new kfc() { // from class: ag9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b52 = b6;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    fg9 fg9Var3 = fg9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String I3 = hm.I3(lowerCase);
                                            yf9 yf9Var22 = fg9Var3.c;
                                            boolean isEmpty = yf9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yf9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(I3) || mk9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(I3))) {
                                                    Integer num = (Integer) yf9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = sf9.b;
                                                    ebc K = ebc.K(sf9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(of9.i(nd6.M0(2131749925, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String I32 = hm.I3(lowerCase2);
                                            yf9 yf9Var32 = fg9Var3.c;
                                            boolean isEmpty2 = yf9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yf9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(I32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mk9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(I32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) yf9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = if9.b;
                                                ebc K2 = ebc.K(if9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(of9.i(nd6.M0(2131749931, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String I33 = hm.I3(lowerCase3);
                                            yf9 yf9Var4 = fg9Var3.c;
                                            boolean isEmpty3 = yf9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = yf9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(I33) || mk9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(I33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) yf9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = vf9.b;
                                                ebc K3 = ebc.K(vf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(of9.i(nd6.M0(2131749923, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            pfc pfcVar3 = new pfc() { // from class: bg9
                                @Override // pfc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i22 = 0;
                                    bw5 bw5Var22 = bw5Var3;
                                    fg9 fg9Var3 = fg9Var2;
                                    ebc ebcVar = (ebc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ebcVar.H).document.id;
                                            boolean contains = fg9Var3.c.k.contains(Long.valueOf(j));
                                            yf9 yf9Var22 = fg9Var3.c;
                                            if (contains) {
                                                yf9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yf9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yf9Var22.g;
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
                                            yf9Var22.p();
                                            bw5Var22.u();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ebcVar.H).backdrop_id;
                                            boolean contains2 = fg9Var3.c.l.contains(Integer.valueOf(i32));
                                            yf9 yf9Var32 = fg9Var3.c;
                                            if (contains2) {
                                                yf9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = yf9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yf9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            }
                                            yf9Var32.p();
                                            bw5Var22.u();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ebcVar.H).document.id;
                                            boolean contains3 = fg9Var3.c.m.contains(Long.valueOf(j3));
                                            yf9 yf9Var4 = fg9Var3.c;
                                            if (contains3) {
                                                yf9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yf9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yf9Var4.i;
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
                                            yf9Var4.p();
                                            bw5Var22.u();
                                            break;
                                    }
                                }
                            };
                            wqb wqbVar3 = gg9Var.J0;
                            Context context4 = context;
                            i44 i44Var3 = new i44(context4, i3, 0, false, kfcVar3, pfcVar3, null, wqbVar3, (byte) 8);
                            i44Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            asb.s(imageView3, brb.F8, gg9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, dve.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var3 = new gv3(context4, gg9Var.J0);
                            gv3Var3.setTextSize(1, 16.0f);
                            gv3Var3.setInputType(573441);
                            gv3Var3.setRawInputType(573441);
                            asb.D(gv3Var3, brb.A6, gg9Var.J0);
                            asb.l(gv3Var3, 30, brb.G6, gg9Var.J0);
                            gv3Var3.setCursorSize(hm.L(19.0f));
                            gv3Var3.setCursorWidth(1.5f);
                            gv3Var3.setHint(nd6.M0(2131749924, null));
                            asb.X(gv3Var3, brb.E8, gg9Var.J0);
                            gv3Var3.setBackground(null);
                            frameLayout3.addView(gv3Var3, dve.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var3.addTextChangedListener(new qz(strArr3, i44Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                bw5Var3.q(frameLayout3, dve.o(-1, 44));
                                bw5Var3.j();
                            }
                            if (!yf9Var3.m.isEmpty()) {
                                bw5Var3.b(R.drawable.msg_select, nd6.M0(2131745366, null), new cg9(fg9Var2, (byte) 2), false);
                            }
                            bw5Var3.p(i44Var3);
                            bw5Var3.a0();
                            break;
                        }
                        break;
                }
            }
        });
        qf9 qf9Var3 = new qf9(this.J0, context, false);
        this.X1 = qf9Var3;
        qf9Var3.setValue(nd6.M0(2131750317, null));
        linearLayout.addView(qf9Var3, dve.t(-2, -2, 16, 0, 0, 6, 0));
        final byte b3 = 1;
        qf9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: eg9
            public final /* synthetic */ gg9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                final fg9 fg9Var2 = fg9Var;
                gg9 gg9Var = this.b;
                switch (b32) {
                    case 0:
                        yf9 yf9Var = fg9Var2.c;
                        if (!yf9Var.g.isEmpty()) {
                            final bw5 bw5Var = new bw5(gg9Var.c, gg9Var.J0, gg9Var.W1, false, true, false);
                            bw5Var.t = false;
                            bw5Var.e0 = true;
                            bw5Var.b0(0.0f, hm.L(-8.0f));
                            bw5Var.X = true;
                            bw5Var.p = new vo1(bw5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(yf9Var.g);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: zf9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    fg9 fg9Var3 = fg9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = gg9Var.a;
                            kfc kfcVar = new kfc() { // from class: ag9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b52 = b4;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    fg9 fg9Var3 = fg9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String I3 = hm.I3(lowerCase);
                                            yf9 yf9Var22 = fg9Var3.c;
                                            boolean isEmpty = yf9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yf9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(I3) || mk9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(I3))) {
                                                    Integer num = (Integer) yf9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = sf9.b;
                                                    ebc K = ebc.K(sf9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(of9.i(nd6.M0(2131749925, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String I32 = hm.I3(lowerCase2);
                                            yf9 yf9Var32 = fg9Var3.c;
                                            boolean isEmpty2 = yf9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yf9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(I32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mk9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(I32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) yf9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = if9.b;
                                                ebc K2 = ebc.K(if9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(of9.i(nd6.M0(2131749931, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String I33 = hm.I3(lowerCase3);
                                            yf9 yf9Var4 = fg9Var3.c;
                                            boolean isEmpty3 = yf9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = yf9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(I33) || mk9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(I33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) yf9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = vf9.b;
                                                ebc K3 = ebc.K(vf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(of9.i(nd6.M0(2131749923, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            pfc pfcVar = new pfc() { // from class: bg9
                                @Override // pfc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    int i22 = 0;
                                    bw5 bw5Var22 = bw5Var;
                                    fg9 fg9Var3 = fg9Var2;
                                    ebc ebcVar = (ebc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ebcVar.H).document.id;
                                            boolean contains = fg9Var3.c.k.contains(Long.valueOf(j));
                                            yf9 yf9Var22 = fg9Var3.c;
                                            if (contains) {
                                                yf9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yf9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yf9Var22.g;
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
                                            yf9Var22.p();
                                            bw5Var22.u();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ebcVar.H).backdrop_id;
                                            boolean contains2 = fg9Var3.c.l.contains(Integer.valueOf(i32));
                                            yf9 yf9Var32 = fg9Var3.c;
                                            if (contains2) {
                                                yf9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = yf9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yf9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            }
                                            yf9Var32.p();
                                            bw5Var22.u();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ebcVar.H).document.id;
                                            boolean contains3 = fg9Var3.c.m.contains(Long.valueOf(j3));
                                            yf9 yf9Var4 = fg9Var3.c;
                                            if (contains3) {
                                                yf9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yf9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yf9Var4.i;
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
                                            yf9Var4.p();
                                            bw5Var22.u();
                                            break;
                                    }
                                }
                            };
                            wqb wqbVar = gg9Var.J0;
                            Context context2 = context;
                            i44 i44Var = new i44(context2, i, 0, false, kfcVar, pfcVar, null, wqbVar, (byte) 6);
                            i44Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            asb.s(imageView, brb.F8, gg9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, dve.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var = new gv3(context2, gg9Var.J0);
                            gv3Var.setTextSize(1, 16.0f);
                            gv3Var.setInputType(573441);
                            gv3Var.setRawInputType(573441);
                            asb.D(gv3Var, brb.A6, gg9Var.J0);
                            asb.l(gv3Var, 30, brb.G6, gg9Var.J0);
                            gv3Var.setCursorSize(hm.L(19.0f));
                            gv3Var.setCursorWidth(1.5f);
                            gv3Var.setHint(nd6.M0(2131749924, null));
                            asb.X(gv3Var, brb.E8, gg9Var.J0);
                            gv3Var.setBackground(null);
                            frameLayout.addView(gv3Var, dve.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var.addTextChangedListener(new qz(strArr, i44Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                bw5Var.q(frameLayout, dve.o(-1, 44));
                                bw5Var.j();
                            }
                            if (!yf9Var.k.isEmpty()) {
                                bw5Var.b(R.drawable.msg_select, nd6.M0(2131745366, null), new cg9(fg9Var2, (byte) 0), false);
                            }
                            bw5Var.p(i44Var);
                            bw5Var.a0();
                            break;
                        }
                        break;
                    case 1:
                        yf9 yf9Var2 = fg9Var2.c;
                        if (!yf9Var2.h.isEmpty()) {
                            final bw5 bw5Var2 = new bw5(gg9Var.c, gg9Var.J0, gg9Var.X1, false, true, false);
                            bw5Var2.t = false;
                            bw5Var2.e0 = true;
                            bw5Var2.b0(0.0f, hm.L(-8.0f));
                            bw5Var2.X = true;
                            bw5Var2.p = new vo1(bw5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(yf9Var2.h);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: zf9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    fg9 fg9Var3 = fg9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = gg9Var.a;
                            kfc kfcVar2 = new kfc() { // from class: ag9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b52 = b5;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    fg9 fg9Var3 = fg9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String I3 = hm.I3(lowerCase);
                                            yf9 yf9Var22 = fg9Var3.c;
                                            boolean isEmpty = yf9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yf9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(I3) || mk9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(I3))) {
                                                    Integer num = (Integer) yf9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = sf9.b;
                                                    ebc K = ebc.K(sf9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(of9.i(nd6.M0(2131749925, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String I32 = hm.I3(lowerCase2);
                                            yf9 yf9Var32 = fg9Var3.c;
                                            boolean isEmpty2 = yf9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yf9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(I32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mk9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(I32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) yf9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = if9.b;
                                                ebc K2 = ebc.K(if9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(of9.i(nd6.M0(2131749931, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String I33 = hm.I3(lowerCase3);
                                            yf9 yf9Var4 = fg9Var3.c;
                                            boolean isEmpty3 = yf9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = yf9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(I33) || mk9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(I33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) yf9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = vf9.b;
                                                ebc K3 = ebc.K(vf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(of9.i(nd6.M0(2131749923, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            pfc pfcVar2 = new pfc() { // from class: bg9
                                @Override // pfc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i22 = 0;
                                    bw5 bw5Var22 = bw5Var2;
                                    fg9 fg9Var3 = fg9Var2;
                                    ebc ebcVar = (ebc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ebcVar.H).document.id;
                                            boolean contains = fg9Var3.c.k.contains(Long.valueOf(j));
                                            yf9 yf9Var22 = fg9Var3.c;
                                            if (contains) {
                                                yf9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yf9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yf9Var22.g;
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
                                            yf9Var22.p();
                                            bw5Var22.u();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ebcVar.H).backdrop_id;
                                            boolean contains2 = fg9Var3.c.l.contains(Integer.valueOf(i32));
                                            yf9 yf9Var32 = fg9Var3.c;
                                            if (contains2) {
                                                yf9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = yf9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yf9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            }
                                            yf9Var32.p();
                                            bw5Var22.u();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ebcVar.H).document.id;
                                            boolean contains3 = fg9Var3.c.m.contains(Long.valueOf(j3));
                                            yf9 yf9Var4 = fg9Var3.c;
                                            if (contains3) {
                                                yf9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yf9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yf9Var4.i;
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
                                            yf9Var4.p();
                                            bw5Var22.u();
                                            break;
                                    }
                                }
                            };
                            wqb wqbVar2 = gg9Var.J0;
                            Context context3 = context;
                            i44 i44Var2 = new i44(context3, i2, 0, false, kfcVar2, pfcVar2, null, wqbVar2, (byte) 7);
                            i44Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            asb.s(imageView2, brb.F8, gg9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, dve.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var2 = new gv3(context3, gg9Var.J0);
                            gv3Var2.setTextSize(1, 16.0f);
                            gv3Var2.setInputType(573441);
                            gv3Var2.setRawInputType(573441);
                            asb.D(gv3Var2, brb.A6, gg9Var.J0);
                            asb.l(gv3Var2, 30, brb.G6, gg9Var.J0);
                            gv3Var2.setCursorSize(hm.L(19.0f));
                            gv3Var2.setCursorWidth(1.5f);
                            gv3Var2.setHint(nd6.M0(2131749924, null));
                            asb.X(gv3Var2, brb.E8, gg9Var.J0);
                            gv3Var2.setBackground(null);
                            frameLayout2.addView(gv3Var2, dve.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var2.addTextChangedListener(new qz(strArr2, i44Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                bw5Var2.q(frameLayout2, dve.o(-1, 44));
                                bw5Var2.j();
                            }
                            if (!yf9Var2.l.isEmpty()) {
                                bw5Var2.b(R.drawable.msg_select, nd6.M0(2131745366, null), new cg9(fg9Var2, (byte) 1), false);
                            }
                            bw5Var2.p(i44Var2);
                            bw5Var2.a0();
                            break;
                        }
                        break;
                    default:
                        yf9 yf9Var3 = fg9Var2.c;
                        if (!yf9Var3.i.isEmpty()) {
                            final bw5 bw5Var3 = new bw5(gg9Var.c, gg9Var.J0, gg9Var.Y1, false, true, false);
                            bw5Var3.t = false;
                            bw5Var3.e0 = true;
                            bw5Var3.b0(0.0f, hm.L(-8.0f));
                            bw5Var3.X = true;
                            bw5Var3.p = new vo1(bw5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(yf9Var3.i);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: zf9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    fg9 fg9Var3 = fg9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = gg9Var.a;
                            kfc kfcVar3 = new kfc() { // from class: ag9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b52 = b6;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    fg9 fg9Var3 = fg9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String I3 = hm.I3(lowerCase);
                                            yf9 yf9Var22 = fg9Var3.c;
                                            boolean isEmpty = yf9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yf9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(I3) || mk9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(I3))) {
                                                    Integer num = (Integer) yf9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = sf9.b;
                                                    ebc K = ebc.K(sf9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(of9.i(nd6.M0(2131749925, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String I32 = hm.I3(lowerCase2);
                                            yf9 yf9Var32 = fg9Var3.c;
                                            boolean isEmpty2 = yf9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yf9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(I32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mk9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(I32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) yf9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = if9.b;
                                                ebc K2 = ebc.K(if9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(of9.i(nd6.M0(2131749931, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String I33 = hm.I3(lowerCase3);
                                            yf9 yf9Var4 = fg9Var3.c;
                                            boolean isEmpty3 = yf9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = yf9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(I33) || mk9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(I33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) yf9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = vf9.b;
                                                ebc K3 = ebc.K(vf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(of9.i(nd6.M0(2131749923, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            pfc pfcVar3 = new pfc() { // from class: bg9
                                @Override // pfc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i22 = 0;
                                    bw5 bw5Var22 = bw5Var3;
                                    fg9 fg9Var3 = fg9Var2;
                                    ebc ebcVar = (ebc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ebcVar.H).document.id;
                                            boolean contains = fg9Var3.c.k.contains(Long.valueOf(j));
                                            yf9 yf9Var22 = fg9Var3.c;
                                            if (contains) {
                                                yf9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yf9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yf9Var22.g;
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
                                            yf9Var22.p();
                                            bw5Var22.u();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ebcVar.H).backdrop_id;
                                            boolean contains2 = fg9Var3.c.l.contains(Integer.valueOf(i32));
                                            yf9 yf9Var32 = fg9Var3.c;
                                            if (contains2) {
                                                yf9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = yf9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yf9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            }
                                            yf9Var32.p();
                                            bw5Var22.u();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ebcVar.H).document.id;
                                            boolean contains3 = fg9Var3.c.m.contains(Long.valueOf(j3));
                                            yf9 yf9Var4 = fg9Var3.c;
                                            if (contains3) {
                                                yf9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yf9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yf9Var4.i;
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
                                            yf9Var4.p();
                                            bw5Var22.u();
                                            break;
                                    }
                                }
                            };
                            wqb wqbVar3 = gg9Var.J0;
                            Context context4 = context;
                            i44 i44Var3 = new i44(context4, i3, 0, false, kfcVar3, pfcVar3, null, wqbVar3, (byte) 8);
                            i44Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            asb.s(imageView3, brb.F8, gg9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, dve.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var3 = new gv3(context4, gg9Var.J0);
                            gv3Var3.setTextSize(1, 16.0f);
                            gv3Var3.setInputType(573441);
                            gv3Var3.setRawInputType(573441);
                            asb.D(gv3Var3, brb.A6, gg9Var.J0);
                            asb.l(gv3Var3, 30, brb.G6, gg9Var.J0);
                            gv3Var3.setCursorSize(hm.L(19.0f));
                            gv3Var3.setCursorWidth(1.5f);
                            gv3Var3.setHint(nd6.M0(2131749924, null));
                            asb.X(gv3Var3, brb.E8, gg9Var.J0);
                            gv3Var3.setBackground(null);
                            frameLayout3.addView(gv3Var3, dve.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var3.addTextChangedListener(new qz(strArr3, i44Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                bw5Var3.q(frameLayout3, dve.o(-1, 44));
                                bw5Var3.j();
                            }
                            if (!yf9Var3.m.isEmpty()) {
                                bw5Var3.b(R.drawable.msg_select, nd6.M0(2131745366, null), new cg9(fg9Var2, (byte) 2), false);
                            }
                            bw5Var3.p(i44Var3);
                            bw5Var3.a0();
                            break;
                        }
                        break;
                }
            }
        });
        qf9 qf9Var4 = new qf9(this.J0, context, false);
        this.Y1 = qf9Var4;
        qf9Var4.setValue(nd6.M0(2131750309, null));
        linearLayout.addView(qf9Var4, dve.t(-2, -2, 16, 0, 0, 0, 0));
        qf9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: eg9
            public final /* synthetic */ gg9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                final fg9 fg9Var2 = fg9Var;
                gg9 gg9Var = this.b;
                switch (b32) {
                    case 0:
                        yf9 yf9Var = fg9Var2.c;
                        if (!yf9Var.g.isEmpty()) {
                            final bw5 bw5Var = new bw5(gg9Var.c, gg9Var.J0, gg9Var.W1, false, true, false);
                            bw5Var.t = false;
                            bw5Var.e0 = true;
                            bw5Var.b0(0.0f, hm.L(-8.0f));
                            bw5Var.X = true;
                            bw5Var.p = new vo1(bw5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(yf9Var.g);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: zf9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    fg9 fg9Var3 = fg9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = gg9Var.a;
                            kfc kfcVar = new kfc() { // from class: ag9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b52 = b4;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    fg9 fg9Var3 = fg9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String I3 = hm.I3(lowerCase);
                                            yf9 yf9Var22 = fg9Var3.c;
                                            boolean isEmpty = yf9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yf9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(I3) || mk9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(I3))) {
                                                    Integer num = (Integer) yf9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = sf9.b;
                                                    ebc K = ebc.K(sf9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(of9.i(nd6.M0(2131749925, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String I32 = hm.I3(lowerCase2);
                                            yf9 yf9Var32 = fg9Var3.c;
                                            boolean isEmpty2 = yf9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yf9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(I32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mk9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(I32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) yf9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = if9.b;
                                                ebc K2 = ebc.K(if9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(of9.i(nd6.M0(2131749931, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String I33 = hm.I3(lowerCase3);
                                            yf9 yf9Var4 = fg9Var3.c;
                                            boolean isEmpty3 = yf9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = yf9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(I33) || mk9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(I33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) yf9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = vf9.b;
                                                ebc K3 = ebc.K(vf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(of9.i(nd6.M0(2131749923, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            pfc pfcVar = new pfc() { // from class: bg9
                                @Override // pfc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    int i22 = 0;
                                    bw5 bw5Var22 = bw5Var;
                                    fg9 fg9Var3 = fg9Var2;
                                    ebc ebcVar = (ebc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ebcVar.H).document.id;
                                            boolean contains = fg9Var3.c.k.contains(Long.valueOf(j));
                                            yf9 yf9Var22 = fg9Var3.c;
                                            if (contains) {
                                                yf9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yf9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yf9Var22.g;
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
                                            yf9Var22.p();
                                            bw5Var22.u();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ebcVar.H).backdrop_id;
                                            boolean contains2 = fg9Var3.c.l.contains(Integer.valueOf(i32));
                                            yf9 yf9Var32 = fg9Var3.c;
                                            if (contains2) {
                                                yf9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = yf9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yf9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            }
                                            yf9Var32.p();
                                            bw5Var22.u();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ebcVar.H).document.id;
                                            boolean contains3 = fg9Var3.c.m.contains(Long.valueOf(j3));
                                            yf9 yf9Var4 = fg9Var3.c;
                                            if (contains3) {
                                                yf9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yf9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yf9Var4.i;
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
                                            yf9Var4.p();
                                            bw5Var22.u();
                                            break;
                                    }
                                }
                            };
                            wqb wqbVar = gg9Var.J0;
                            Context context2 = context;
                            i44 i44Var = new i44(context2, i, 0, false, kfcVar, pfcVar, null, wqbVar, (byte) 6);
                            i44Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            asb.s(imageView, brb.F8, gg9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, dve.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var = new gv3(context2, gg9Var.J0);
                            gv3Var.setTextSize(1, 16.0f);
                            gv3Var.setInputType(573441);
                            gv3Var.setRawInputType(573441);
                            asb.D(gv3Var, brb.A6, gg9Var.J0);
                            asb.l(gv3Var, 30, brb.G6, gg9Var.J0);
                            gv3Var.setCursorSize(hm.L(19.0f));
                            gv3Var.setCursorWidth(1.5f);
                            gv3Var.setHint(nd6.M0(2131749924, null));
                            asb.X(gv3Var, brb.E8, gg9Var.J0);
                            gv3Var.setBackground(null);
                            frameLayout.addView(gv3Var, dve.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var.addTextChangedListener(new qz(strArr, i44Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                bw5Var.q(frameLayout, dve.o(-1, 44));
                                bw5Var.j();
                            }
                            if (!yf9Var.k.isEmpty()) {
                                bw5Var.b(R.drawable.msg_select, nd6.M0(2131745366, null), new cg9(fg9Var2, (byte) 0), false);
                            }
                            bw5Var.p(i44Var);
                            bw5Var.a0();
                            break;
                        }
                        break;
                    case 1:
                        yf9 yf9Var2 = fg9Var2.c;
                        if (!yf9Var2.h.isEmpty()) {
                            final bw5 bw5Var2 = new bw5(gg9Var.c, gg9Var.J0, gg9Var.X1, false, true, false);
                            bw5Var2.t = false;
                            bw5Var2.e0 = true;
                            bw5Var2.b0(0.0f, hm.L(-8.0f));
                            bw5Var2.X = true;
                            bw5Var2.p = new vo1(bw5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(yf9Var2.h);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: zf9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    fg9 fg9Var3 = fg9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = gg9Var.a;
                            kfc kfcVar2 = new kfc() { // from class: ag9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b52 = b5;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    fg9 fg9Var3 = fg9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String I3 = hm.I3(lowerCase);
                                            yf9 yf9Var22 = fg9Var3.c;
                                            boolean isEmpty = yf9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yf9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(I3) || mk9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(I3))) {
                                                    Integer num = (Integer) yf9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = sf9.b;
                                                    ebc K = ebc.K(sf9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(of9.i(nd6.M0(2131749925, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String I32 = hm.I3(lowerCase2);
                                            yf9 yf9Var32 = fg9Var3.c;
                                            boolean isEmpty2 = yf9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yf9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(I32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mk9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(I32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) yf9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = if9.b;
                                                ebc K2 = ebc.K(if9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(of9.i(nd6.M0(2131749931, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String I33 = hm.I3(lowerCase3);
                                            yf9 yf9Var4 = fg9Var3.c;
                                            boolean isEmpty3 = yf9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = yf9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(I33) || mk9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(I33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) yf9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = vf9.b;
                                                ebc K3 = ebc.K(vf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(of9.i(nd6.M0(2131749923, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            pfc pfcVar2 = new pfc() { // from class: bg9
                                @Override // pfc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i22 = 0;
                                    bw5 bw5Var22 = bw5Var2;
                                    fg9 fg9Var3 = fg9Var2;
                                    ebc ebcVar = (ebc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ebcVar.H).document.id;
                                            boolean contains = fg9Var3.c.k.contains(Long.valueOf(j));
                                            yf9 yf9Var22 = fg9Var3.c;
                                            if (contains) {
                                                yf9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yf9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yf9Var22.g;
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
                                            yf9Var22.p();
                                            bw5Var22.u();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ebcVar.H).backdrop_id;
                                            boolean contains2 = fg9Var3.c.l.contains(Integer.valueOf(i32));
                                            yf9 yf9Var32 = fg9Var3.c;
                                            if (contains2) {
                                                yf9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = yf9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yf9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            }
                                            yf9Var32.p();
                                            bw5Var22.u();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ebcVar.H).document.id;
                                            boolean contains3 = fg9Var3.c.m.contains(Long.valueOf(j3));
                                            yf9 yf9Var4 = fg9Var3.c;
                                            if (contains3) {
                                                yf9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yf9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yf9Var4.i;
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
                                            yf9Var4.p();
                                            bw5Var22.u();
                                            break;
                                    }
                                }
                            };
                            wqb wqbVar2 = gg9Var.J0;
                            Context context3 = context;
                            i44 i44Var2 = new i44(context3, i2, 0, false, kfcVar2, pfcVar2, null, wqbVar2, (byte) 7);
                            i44Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            asb.s(imageView2, brb.F8, gg9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, dve.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var2 = new gv3(context3, gg9Var.J0);
                            gv3Var2.setTextSize(1, 16.0f);
                            gv3Var2.setInputType(573441);
                            gv3Var2.setRawInputType(573441);
                            asb.D(gv3Var2, brb.A6, gg9Var.J0);
                            asb.l(gv3Var2, 30, brb.G6, gg9Var.J0);
                            gv3Var2.setCursorSize(hm.L(19.0f));
                            gv3Var2.setCursorWidth(1.5f);
                            gv3Var2.setHint(nd6.M0(2131749924, null));
                            asb.X(gv3Var2, brb.E8, gg9Var.J0);
                            gv3Var2.setBackground(null);
                            frameLayout2.addView(gv3Var2, dve.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var2.addTextChangedListener(new qz(strArr2, i44Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                bw5Var2.q(frameLayout2, dve.o(-1, 44));
                                bw5Var2.j();
                            }
                            if (!yf9Var2.l.isEmpty()) {
                                bw5Var2.b(R.drawable.msg_select, nd6.M0(2131745366, null), new cg9(fg9Var2, (byte) 1), false);
                            }
                            bw5Var2.p(i44Var2);
                            bw5Var2.a0();
                            break;
                        }
                        break;
                    default:
                        yf9 yf9Var3 = fg9Var2.c;
                        if (!yf9Var3.i.isEmpty()) {
                            final bw5 bw5Var3 = new bw5(gg9Var.c, gg9Var.J0, gg9Var.Y1, false, true, false);
                            bw5Var3.t = false;
                            bw5Var3.e0 = true;
                            bw5Var3.b0(0.0f, hm.L(-8.0f));
                            bw5Var3.X = true;
                            bw5Var3.p = new vo1(bw5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(yf9Var3.i);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: zf9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    fg9 fg9Var3 = fg9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fg9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fg9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fg9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = gg9Var.a;
                            kfc kfcVar3 = new kfc() { // from class: ag9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b52 = b6;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    fg9 fg9Var3 = fg9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String I3 = hm.I3(lowerCase);
                                            yf9 yf9Var22 = fg9Var3.c;
                                            boolean isEmpty = yf9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = yf9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(I3) || mk9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(I3))) {
                                                    Integer num = (Integer) yf9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = sf9.b;
                                                    ebc K = ebc.K(sf9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(of9.i(nd6.M0(2131749925, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String I32 = hm.I3(lowerCase2);
                                            yf9 yf9Var32 = fg9Var3.c;
                                            boolean isEmpty2 = yf9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = yf9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(I32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mk9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(I32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) yf9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = if9.b;
                                                ebc K2 = ebc.K(if9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(of9.i(nd6.M0(2131749931, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String I33 = hm.I3(lowerCase3);
                                            yf9 yf9Var4 = fg9Var3.c;
                                            boolean isEmpty3 = yf9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = yf9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(I33) || mk9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(I33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) yf9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = vf9.b;
                                                ebc K3 = ebc.K(vf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(of9.i(nd6.M0(2131749923, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            pfc pfcVar3 = new pfc() { // from class: bg9
                                @Override // pfc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i22 = 0;
                                    bw5 bw5Var22 = bw5Var3;
                                    fg9 fg9Var3 = fg9Var2;
                                    ebc ebcVar = (ebc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ebcVar.H).document.id;
                                            boolean contains = fg9Var3.c.k.contains(Long.valueOf(j));
                                            yf9 yf9Var22 = fg9Var3.c;
                                            if (contains) {
                                                yf9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = yf9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = yf9Var22.g;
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
                                            yf9Var22.p();
                                            bw5Var22.u();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ebcVar.H).backdrop_id;
                                            boolean contains2 = fg9Var3.c.l.contains(Integer.valueOf(i32));
                                            yf9 yf9Var32 = fg9Var3.c;
                                            if (contains2) {
                                                yf9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = yf9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = yf9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            }
                                            yf9Var32.p();
                                            bw5Var22.u();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ebcVar.H).document.id;
                                            boolean contains3 = fg9Var3.c.m.contains(Long.valueOf(j3));
                                            yf9 yf9Var4 = fg9Var3.c;
                                            if (contains3) {
                                                yf9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = yf9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = yf9Var4.i;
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
                                            yf9Var4.p();
                                            bw5Var22.u();
                                            break;
                                    }
                                }
                            };
                            wqb wqbVar3 = gg9Var.J0;
                            Context context4 = context;
                            i44 i44Var3 = new i44(context4, i3, 0, false, kfcVar3, pfcVar3, null, wqbVar3, (byte) 8);
                            i44Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            asb.s(imageView3, brb.F8, gg9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, dve.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var3 = new gv3(context4, gg9Var.J0);
                            gv3Var3.setTextSize(1, 16.0f);
                            gv3Var3.setInputType(573441);
                            gv3Var3.setRawInputType(573441);
                            asb.D(gv3Var3, brb.A6, gg9Var.J0);
                            asb.l(gv3Var3, 30, brb.G6, gg9Var.J0);
                            gv3Var3.setCursorSize(hm.L(19.0f));
                            gv3Var3.setCursorWidth(1.5f);
                            gv3Var3.setHint(nd6.M0(2131749924, null));
                            asb.X(gv3Var3, brb.E8, gg9Var.J0);
                            gv3Var3.setBackground(null);
                            frameLayout3.addView(gv3Var3, dve.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var3.addTextChangedListener(new qz(strArr3, i44Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                bw5Var3.q(frameLayout3, dve.o(-1, 44));
                                bw5Var3.j();
                            }
                            if (!yf9Var3.m.isEmpty()) {
                                bw5Var3.b(R.drawable.msg_select, nd6.M0(2131745366, null), new cg9(fg9Var2, (byte) 2), false);
                            }
                            bw5Var3.p(i44Var3);
                            bw5Var3.a0();
                            break;
                        }
                        break;
                }
            }
        });
        getContext();
        m75 m75Var = new m75(3);
        m75Var.O = new as1(this, (byte) 14);
        this.n1.setLayoutManager(m75Var);
        this.n1.setOnItemClickListener(new va8((Object) this, (Object) fg9Var, (byte) 21));
        this.n1.setPadding(hm.L(8.0f) + this.u0, 0, hm.L(8.0f) + this.u0, 0);
        this.n1.setOnScrollListener(new ur7(this, (byte) 13));
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.n1.setItemAnimator(hd3Var);
        this.n1.setItemSelectorColorProvider(new vr8((byte) 15));
        cwa cwaVar = new cwa(context);
        this.Z1 = cwaVar;
        int L = hm.L(20.0f);
        int L2 = hm.L(9.0f);
        cwaVar.h = L;
        cwaVar.n = L2;
        cwaVar.setRoundRadius(hm.L(22.0f));
        cwaVar.setFullRect(true);
        hm.k2(new kk9(cwaVar, (byte) 8), 12.0f, 12, new ArrayList());
        cwaVar.setPivotY(0.0f);
        this.c.addView(cwaVar, dve.e(-1, -2, 55));
        this.d2.O(false);
        fg9Var.d = new dg9(this, b3);
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        wb wbVar = new wb(this, u99Var, getContext(), this.a, new tl8(this, (byte) 9), this.J0, (byte) 3);
        this.d2 = wbVar;
        return wbVar;
    }

    @Override // nz0
    public final CharSequence K0() {
        String str = this.S1;
        return str != null ? str : nd6.M0(2131749685, null);
    }

    @Override // nz0
    public final void P0(float f) {
        float y = this.b.getY() + f;
        cwa cwaVar = this.Z1;
        float measuredHeight = y - cwaVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + hm.L(8.0f)) / cwaVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / hm.N(128.0f))));
        }
        cwaVar.setScaleX(l);
        cwaVar.setScaleY(l);
        cwaVar.setAlpha(hm.x1(l, 0.5f, 1.0f));
        cwaVar.setTranslationY(measuredHeight);
    }

    public final void Z0() {
        int S;
        ebc G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            u99 u99Var = this.n1;
            if (i >= u99Var.getChildCount()) {
                break;
            }
            View childAt = u99Var.getChildAt(i);
            if ((childAt instanceof xl4) && (S = RecyclerView.S(childAt) - 1) >= 0 && (G = this.d2.G(S)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        fg9 fg9Var = this.T1;
        if (z) {
            fg9Var.b.a();
        }
        if (z2) {
            fg9Var.c.o(false);
        }
    }
}
