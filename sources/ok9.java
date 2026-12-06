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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ok9 extends rz0 {
    public static final /* synthetic */ int b2 = 0;
    public final String O1;
    public final nk9 P1;
    public final HorizontalScrollView Q1;
    public final yj9 R1;
    public final yj9 S1;
    public final yj9 T1;
    public final yj9 U1;
    public final x0b V1;
    public f82 W1;
    public final HashSet X1;
    public boolean Y1;
    public yb Z1;
    public boolean a2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok9(final Context context, String str, final nk9 nk9Var) {
        super(2, (nvb) null, context, false);
        final byte b = 2;
        final byte b3 = 0;
        this.X1 = new HashSet();
        this.A1 = ul.M(12.0f);
        F();
        this.O1 = str;
        this.P1 = nk9Var;
        this.k1.setTitle(E0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(ul.M(11.0f), ul.M(6.0f), ul.M(11.0f), ul.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.Q1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        yj9 yj9Var = new yj9(this.H0, context, false);
        this.R1 = yj9Var;
        yj9Var.setSorting(nk9Var.c.q);
        linearLayout.addView(yj9Var, n0f.t(-2, -2, 16, 0, 0, 6, 0));
        yj9Var.setOnClickListener(new x39(this, nk9Var, (byte) 6));
        yj9 yj9Var2 = new yj9(this.H0, context, false);
        this.S1 = yj9Var2;
        yj9Var2.setValue(fg6.M0(2131750341, null));
        linearLayout.addView(yj9Var2, n0f.t(-2, -2, 16, 0, 0, 6, 0));
        yj9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: mk9
            public final /* synthetic */ ok9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                final nk9 nk9Var2 = nk9Var;
                ok9 ok9Var = this.b;
                switch (b4) {
                    case 0:
                        gk9 gk9Var = nk9Var2.c;
                        if (!gk9Var.g.isEmpty()) {
                            final sy5 sy5Var = new sy5(ok9Var.c, ok9Var.H0, ok9Var.S1, false, true, false);
                            sy5Var.t = false;
                            sy5Var.q0 = true;
                            sy5Var.d0(0.0f, ul.M(-8.0f));
                            sy5Var.i0 = true;
                            sy5Var.p = new uo1(sy5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(gk9Var.g);
                            final byte b5 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: hk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b6 = b5;
                                    nk9 nk9Var3 = nk9Var2;
                                    switch (b6) {
                                        case 0:
                                            Integer num = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = ok9Var.a;
                            fkc fkcVar = new fkc() { // from class: ik9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b6 = b5;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList2 = arrayList;
                                    nk9 nk9Var3 = nk9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b6) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String K3 = ul.K3(lowerCase);
                                            gk9 gk9Var2 = nk9Var3.c;
                                            boolean isEmpty = gk9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i2 = 0;
                                            while (i2 < size) {
                                                Object obj3 = arrayList2.get(i2);
                                                i2++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = gk9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || to9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) gk9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = ak9.b;
                                                    yfc L = yfc.L(ak9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z3);
                                                    arrayList3.add(L);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                arrayList3.add(wj9.i(fg6.M0(2131749950, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String K32 = ul.K3(lowerCase2);
                                            gk9 gk9Var3 = nk9Var3.c;
                                            boolean isEmpty2 = gk9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList2.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = gk9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (to9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(K32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) gk9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = qj9.b;
                                                yfc L2 = yfc.L(qj9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(wj9.i(fg6.M0(2131749956, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String K33 = ul.K3(lowerCase3);
                                            gk9 gk9Var4 = nk9Var3.c;
                                            boolean isEmpty3 = gk9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList2.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = gk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(K33) || to9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(K33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) gk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = dk9.b;
                                                yfc L3 = yfc.L(dk9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(wj9.i(fg6.M0(2131749948, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            kkc kkcVar = new kkc() { // from class: jk9
                                @Override // kkc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b6 = b5;
                                    int i2 = 0;
                                    sy5 sy5Var2 = sy5Var;
                                    nk9 nk9Var3 = nk9Var2;
                                    yfc yfcVar = (yfc) obj;
                                    switch (b6) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yfcVar.H).document.id;
                                            boolean contains = nk9Var3.c.k.contains(Long.valueOf(j));
                                            gk9 gk9Var2 = nk9Var3.c;
                                            if (contains) {
                                                gk9Var2.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = gk9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = gk9Var2.g;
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
                                            gk9Var2.p();
                                            sy5Var2.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) yfcVar.H).backdrop_id;
                                            boolean contains2 = nk9Var3.c.l.contains(Integer.valueOf(i3));
                                            gk9 gk9Var3 = nk9Var3.c;
                                            if (contains2) {
                                                gk9Var3.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = gk9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = gk9Var3.h;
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
                                            gk9Var3.p();
                                            sy5Var2.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yfcVar.H).document.id;
                                            boolean contains3 = nk9Var3.c.m.contains(Long.valueOf(j3));
                                            gk9 gk9Var4 = nk9Var3.c;
                                            if (contains3) {
                                                gk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = gk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = gk9Var4.i;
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
                                            gk9Var4.p();
                                            sy5Var2.v();
                                            break;
                                    }
                                }
                            };
                            nvb nvbVar = ok9Var.H0;
                            Context context2 = context;
                            l54 l54Var = new l54(context2, i, 0, false, fkcVar, kkcVar, null, nvbVar, (byte) 6);
                            l54Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            qwb.s(imageView, svb.F8, ok9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, n0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fw3 fw3Var = new fw3(context2, ok9Var.H0);
                            fw3Var.setTextSize(1, 16.0f);
                            fw3Var.setInputType(573441);
                            fw3Var.setRawInputType(573441);
                            qwb.D(fw3Var, svb.A6, ok9Var.H0);
                            qwb.l(fw3Var, 30, svb.G6, ok9Var.H0);
                            fw3Var.setCursorSize(ul.M(19.0f));
                            fw3Var.setCursorWidth(1.5f);
                            fw3Var.setHint(fg6.M0(2131749949, null));
                            qwb.X(fw3Var, svb.E8, ok9Var.H0);
                            fw3Var.setBackground(null);
                            frameLayout.addView(fw3Var, n0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fw3Var.addTextChangedListener(new vz(strArr, l54Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                sy5Var.r(frameLayout, n0f.o(-1, 44));
                                sy5Var.k();
                            }
                            if (!gk9Var.k.isEmpty()) {
                                sy5Var.b(R.drawable.msg_select, fg6.M0(2131745343, null), new kk9(nk9Var2, (byte) 0), false);
                            }
                            sy5Var.q(l54Var);
                            sy5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        gk9 gk9Var2 = nk9Var2.c;
                        if (!gk9Var2.h.isEmpty()) {
                            final sy5 sy5Var2 = new sy5(ok9Var.c, ok9Var.H0, ok9Var.T1, false, true, false);
                            sy5Var2.t = false;
                            sy5Var2.q0 = true;
                            sy5Var2.d0(0.0f, ul.M(-8.0f));
                            sy5Var2.i0 = true;
                            sy5Var2.p = new uo1(sy5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(gk9Var2.h);
                            final byte b6 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: hk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b6;
                                    nk9 nk9Var3 = nk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = ok9Var.a;
                            fkc fkcVar2 = new fkc() { // from class: ik9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b6;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    nk9 nk9Var3 = nk9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = ul.K3(lowerCase);
                                            gk9 gk9Var22 = nk9Var3.c;
                                            boolean isEmpty = gk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = gk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || to9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) gk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = ak9.b;
                                                    yfc L = yfc.L(ak9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z3);
                                                    arrayList3.add(L);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                arrayList3.add(wj9.i(fg6.M0(2131749950, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = ul.K3(lowerCase2);
                                            gk9 gk9Var3 = nk9Var3.c;
                                            boolean isEmpty2 = gk9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = gk9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (to9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(K32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) gk9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = qj9.b;
                                                yfc L2 = yfc.L(qj9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(wj9.i(fg6.M0(2131749956, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = ul.K3(lowerCase3);
                                            gk9 gk9Var4 = nk9Var3.c;
                                            boolean isEmpty3 = gk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = gk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(K33) || to9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(K33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) gk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = dk9.b;
                                                yfc L3 = yfc.L(dk9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(wj9.i(fg6.M0(2131749948, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            kkc kkcVar2 = new kkc() { // from class: jk9
                                @Override // kkc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b6;
                                    int i22 = 0;
                                    sy5 sy5Var22 = sy5Var2;
                                    nk9 nk9Var3 = nk9Var2;
                                    yfc yfcVar = (yfc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yfcVar.H).document.id;
                                            boolean contains = nk9Var3.c.k.contains(Long.valueOf(j));
                                            gk9 gk9Var22 = nk9Var3.c;
                                            if (contains) {
                                                gk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = gk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = gk9Var22.g;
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
                                            gk9Var22.p();
                                            sy5Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) yfcVar.H).backdrop_id;
                                            boolean contains2 = nk9Var3.c.l.contains(Integer.valueOf(i3));
                                            gk9 gk9Var3 = nk9Var3.c;
                                            if (contains2) {
                                                gk9Var3.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = gk9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = gk9Var3.h;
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
                                            gk9Var3.p();
                                            sy5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yfcVar.H).document.id;
                                            boolean contains3 = nk9Var3.c.m.contains(Long.valueOf(j3));
                                            gk9 gk9Var4 = nk9Var3.c;
                                            if (contains3) {
                                                gk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = gk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = gk9Var4.i;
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
                                            gk9Var4.p();
                                            sy5Var22.v();
                                            break;
                                    }
                                }
                            };
                            nvb nvbVar2 = ok9Var.H0;
                            Context context3 = context;
                            l54 l54Var2 = new l54(context3, i2, 0, false, fkcVar2, kkcVar2, null, nvbVar2, (byte) 7);
                            l54Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            qwb.s(imageView2, svb.F8, ok9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, n0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fw3 fw3Var2 = new fw3(context3, ok9Var.H0);
                            fw3Var2.setTextSize(1, 16.0f);
                            fw3Var2.setInputType(573441);
                            fw3Var2.setRawInputType(573441);
                            qwb.D(fw3Var2, svb.A6, ok9Var.H0);
                            qwb.l(fw3Var2, 30, svb.G6, ok9Var.H0);
                            fw3Var2.setCursorSize(ul.M(19.0f));
                            fw3Var2.setCursorWidth(1.5f);
                            fw3Var2.setHint(fg6.M0(2131749949, null));
                            qwb.X(fw3Var2, svb.E8, ok9Var.H0);
                            fw3Var2.setBackground(null);
                            frameLayout2.addView(fw3Var2, n0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fw3Var2.addTextChangedListener(new vz(strArr2, l54Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                sy5Var2.r(frameLayout2, n0f.o(-1, 44));
                                sy5Var2.k();
                            }
                            if (!gk9Var2.l.isEmpty()) {
                                sy5Var2.b(R.drawable.msg_select, fg6.M0(2131745343, null), new kk9(nk9Var2, (byte) 1), false);
                            }
                            sy5Var2.q(l54Var2);
                            sy5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        gk9 gk9Var3 = nk9Var2.c;
                        if (!gk9Var3.i.isEmpty()) {
                            final sy5 sy5Var3 = new sy5(ok9Var.c, ok9Var.H0, ok9Var.U1, false, true, false);
                            sy5Var3.t = false;
                            sy5Var3.q0 = true;
                            sy5Var3.d0(0.0f, ul.M(-8.0f));
                            sy5Var3.i0 = true;
                            sy5Var3.p = new uo1(sy5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(gk9Var3.i);
                            final byte b7 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: hk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b7;
                                    nk9 nk9Var3 = nk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = ok9Var.a;
                            fkc fkcVar3 = new fkc() { // from class: ik9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b7;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    nk9 nk9Var3 = nk9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = ul.K3(lowerCase);
                                            gk9 gk9Var22 = nk9Var3.c;
                                            boolean isEmpty = gk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = gk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || to9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) gk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = ak9.b;
                                                    yfc L = yfc.L(ak9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(wj9.i(fg6.M0(2131749950, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = ul.K3(lowerCase2);
                                            gk9 gk9Var32 = nk9Var3.c;
                                            boolean isEmpty2 = gk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = gk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (to9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(K32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) gk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = qj9.b;
                                                yfc L2 = yfc.L(qj9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(wj9.i(fg6.M0(2131749956, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = ul.K3(lowerCase3);
                                            gk9 gk9Var4 = nk9Var3.c;
                                            boolean isEmpty3 = gk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = gk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(K33) || to9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(K33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) gk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = dk9.b;
                                                yfc L3 = yfc.L(dk9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(wj9.i(fg6.M0(2131749948, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            kkc kkcVar3 = new kkc() { // from class: jk9
                                @Override // kkc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b7;
                                    int i22 = 0;
                                    sy5 sy5Var22 = sy5Var3;
                                    nk9 nk9Var3 = nk9Var2;
                                    yfc yfcVar = (yfc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yfcVar.H).document.id;
                                            boolean contains = nk9Var3.c.k.contains(Long.valueOf(j));
                                            gk9 gk9Var22 = nk9Var3.c;
                                            if (contains) {
                                                gk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = gk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = gk9Var22.g;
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
                                            gk9Var22.p();
                                            sy5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) yfcVar.H).backdrop_id;
                                            boolean contains2 = nk9Var3.c.l.contains(Integer.valueOf(i32));
                                            gk9 gk9Var32 = nk9Var3.c;
                                            if (contains2) {
                                                gk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = gk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = gk9Var32.h;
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
                                            gk9Var32.p();
                                            sy5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yfcVar.H).document.id;
                                            boolean contains3 = nk9Var3.c.m.contains(Long.valueOf(j3));
                                            gk9 gk9Var4 = nk9Var3.c;
                                            if (contains3) {
                                                gk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = gk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = gk9Var4.i;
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
                                            gk9Var4.p();
                                            sy5Var22.v();
                                            break;
                                    }
                                }
                            };
                            nvb nvbVar3 = ok9Var.H0;
                            Context context4 = context;
                            l54 l54Var3 = new l54(context4, i3, 0, false, fkcVar3, kkcVar3, null, nvbVar3, (byte) 8);
                            l54Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            qwb.s(imageView3, svb.F8, ok9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, n0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fw3 fw3Var3 = new fw3(context4, ok9Var.H0);
                            fw3Var3.setTextSize(1, 16.0f);
                            fw3Var3.setInputType(573441);
                            fw3Var3.setRawInputType(573441);
                            qwb.D(fw3Var3, svb.A6, ok9Var.H0);
                            qwb.l(fw3Var3, 30, svb.G6, ok9Var.H0);
                            fw3Var3.setCursorSize(ul.M(19.0f));
                            fw3Var3.setCursorWidth(1.5f);
                            fw3Var3.setHint(fg6.M0(2131749949, null));
                            qwb.X(fw3Var3, svb.E8, ok9Var.H0);
                            fw3Var3.setBackground(null);
                            frameLayout3.addView(fw3Var3, n0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fw3Var3.addTextChangedListener(new vz(strArr3, l54Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                sy5Var3.r(frameLayout3, n0f.o(-1, 44));
                                sy5Var3.k();
                            }
                            if (!gk9Var3.m.isEmpty()) {
                                sy5Var3.b(R.drawable.msg_select, fg6.M0(2131745343, null), new kk9(nk9Var2, (byte) 2), false);
                            }
                            sy5Var3.q(l54Var3);
                            sy5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        yj9 yj9Var3 = new yj9(this.H0, context, false);
        this.T1 = yj9Var3;
        yj9Var3.setValue(fg6.M0(2131750342, null));
        linearLayout.addView(yj9Var3, n0f.t(-2, -2, 16, 0, 0, 6, 0));
        final byte b4 = 1;
        yj9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: mk9
            public final /* synthetic */ ok9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                final nk9 nk9Var2 = nk9Var;
                ok9 ok9Var = this.b;
                switch (b42) {
                    case 0:
                        gk9 gk9Var = nk9Var2.c;
                        if (!gk9Var.g.isEmpty()) {
                            final sy5 sy5Var = new sy5(ok9Var.c, ok9Var.H0, ok9Var.S1, false, true, false);
                            sy5Var.t = false;
                            sy5Var.q0 = true;
                            sy5Var.d0(0.0f, ul.M(-8.0f));
                            sy5Var.i0 = true;
                            sy5Var.p = new uo1(sy5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(gk9Var.g);
                            final byte b5 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: hk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b5;
                                    nk9 nk9Var3 = nk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = ok9Var.a;
                            fkc fkcVar = new fkc() { // from class: ik9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b5;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    nk9 nk9Var3 = nk9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = ul.K3(lowerCase);
                                            gk9 gk9Var22 = nk9Var3.c;
                                            boolean isEmpty = gk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = gk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || to9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) gk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = ak9.b;
                                                    yfc L = yfc.L(ak9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(wj9.i(fg6.M0(2131749950, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = ul.K3(lowerCase2);
                                            gk9 gk9Var32 = nk9Var3.c;
                                            boolean isEmpty2 = gk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = gk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (to9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(K32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) gk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = qj9.b;
                                                yfc L2 = yfc.L(qj9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(wj9.i(fg6.M0(2131749956, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = ul.K3(lowerCase3);
                                            gk9 gk9Var4 = nk9Var3.c;
                                            boolean isEmpty3 = gk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = gk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(K33) || to9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(K33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) gk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = dk9.b;
                                                yfc L3 = yfc.L(dk9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(wj9.i(fg6.M0(2131749948, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            kkc kkcVar = new kkc() { // from class: jk9
                                @Override // kkc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b5;
                                    int i22 = 0;
                                    sy5 sy5Var22 = sy5Var;
                                    nk9 nk9Var3 = nk9Var2;
                                    yfc yfcVar = (yfc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yfcVar.H).document.id;
                                            boolean contains = nk9Var3.c.k.contains(Long.valueOf(j));
                                            gk9 gk9Var22 = nk9Var3.c;
                                            if (contains) {
                                                gk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = gk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = gk9Var22.g;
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
                                            gk9Var22.p();
                                            sy5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) yfcVar.H).backdrop_id;
                                            boolean contains2 = nk9Var3.c.l.contains(Integer.valueOf(i32));
                                            gk9 gk9Var32 = nk9Var3.c;
                                            if (contains2) {
                                                gk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = gk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = gk9Var32.h;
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
                                            gk9Var32.p();
                                            sy5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yfcVar.H).document.id;
                                            boolean contains3 = nk9Var3.c.m.contains(Long.valueOf(j3));
                                            gk9 gk9Var4 = nk9Var3.c;
                                            if (contains3) {
                                                gk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = gk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = gk9Var4.i;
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
                                            gk9Var4.p();
                                            sy5Var22.v();
                                            break;
                                    }
                                }
                            };
                            nvb nvbVar = ok9Var.H0;
                            Context context2 = context;
                            l54 l54Var = new l54(context2, i, 0, false, fkcVar, kkcVar, null, nvbVar, (byte) 6);
                            l54Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            qwb.s(imageView, svb.F8, ok9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, n0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fw3 fw3Var = new fw3(context2, ok9Var.H0);
                            fw3Var.setTextSize(1, 16.0f);
                            fw3Var.setInputType(573441);
                            fw3Var.setRawInputType(573441);
                            qwb.D(fw3Var, svb.A6, ok9Var.H0);
                            qwb.l(fw3Var, 30, svb.G6, ok9Var.H0);
                            fw3Var.setCursorSize(ul.M(19.0f));
                            fw3Var.setCursorWidth(1.5f);
                            fw3Var.setHint(fg6.M0(2131749949, null));
                            qwb.X(fw3Var, svb.E8, ok9Var.H0);
                            fw3Var.setBackground(null);
                            frameLayout.addView(fw3Var, n0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fw3Var.addTextChangedListener(new vz(strArr, l54Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                sy5Var.r(frameLayout, n0f.o(-1, 44));
                                sy5Var.k();
                            }
                            if (!gk9Var.k.isEmpty()) {
                                sy5Var.b(R.drawable.msg_select, fg6.M0(2131745343, null), new kk9(nk9Var2, (byte) 0), false);
                            }
                            sy5Var.q(l54Var);
                            sy5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        gk9 gk9Var2 = nk9Var2.c;
                        if (!gk9Var2.h.isEmpty()) {
                            final sy5 sy5Var2 = new sy5(ok9Var.c, ok9Var.H0, ok9Var.T1, false, true, false);
                            sy5Var2.t = false;
                            sy5Var2.q0 = true;
                            sy5Var2.d0(0.0f, ul.M(-8.0f));
                            sy5Var2.i0 = true;
                            sy5Var2.p = new uo1(sy5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(gk9Var2.h);
                            final byte b6 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: hk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b6;
                                    nk9 nk9Var3 = nk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = ok9Var.a;
                            fkc fkcVar2 = new fkc() { // from class: ik9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b6;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    nk9 nk9Var3 = nk9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = ul.K3(lowerCase);
                                            gk9 gk9Var22 = nk9Var3.c;
                                            boolean isEmpty = gk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = gk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || to9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) gk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = ak9.b;
                                                    yfc L = yfc.L(ak9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(wj9.i(fg6.M0(2131749950, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = ul.K3(lowerCase2);
                                            gk9 gk9Var32 = nk9Var3.c;
                                            boolean isEmpty2 = gk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = gk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (to9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(K32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) gk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = qj9.b;
                                                yfc L2 = yfc.L(qj9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(wj9.i(fg6.M0(2131749956, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = ul.K3(lowerCase3);
                                            gk9 gk9Var4 = nk9Var3.c;
                                            boolean isEmpty3 = gk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = gk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(K33) || to9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(K33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) gk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = dk9.b;
                                                yfc L3 = yfc.L(dk9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(wj9.i(fg6.M0(2131749948, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            kkc kkcVar2 = new kkc() { // from class: jk9
                                @Override // kkc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b6;
                                    int i22 = 0;
                                    sy5 sy5Var22 = sy5Var2;
                                    nk9 nk9Var3 = nk9Var2;
                                    yfc yfcVar = (yfc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yfcVar.H).document.id;
                                            boolean contains = nk9Var3.c.k.contains(Long.valueOf(j));
                                            gk9 gk9Var22 = nk9Var3.c;
                                            if (contains) {
                                                gk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = gk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = gk9Var22.g;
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
                                            gk9Var22.p();
                                            sy5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) yfcVar.H).backdrop_id;
                                            boolean contains2 = nk9Var3.c.l.contains(Integer.valueOf(i32));
                                            gk9 gk9Var32 = nk9Var3.c;
                                            if (contains2) {
                                                gk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = gk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = gk9Var32.h;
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
                                            gk9Var32.p();
                                            sy5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yfcVar.H).document.id;
                                            boolean contains3 = nk9Var3.c.m.contains(Long.valueOf(j3));
                                            gk9 gk9Var4 = nk9Var3.c;
                                            if (contains3) {
                                                gk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = gk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = gk9Var4.i;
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
                                            gk9Var4.p();
                                            sy5Var22.v();
                                            break;
                                    }
                                }
                            };
                            nvb nvbVar2 = ok9Var.H0;
                            Context context3 = context;
                            l54 l54Var2 = new l54(context3, i2, 0, false, fkcVar2, kkcVar2, null, nvbVar2, (byte) 7);
                            l54Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            qwb.s(imageView2, svb.F8, ok9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, n0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fw3 fw3Var2 = new fw3(context3, ok9Var.H0);
                            fw3Var2.setTextSize(1, 16.0f);
                            fw3Var2.setInputType(573441);
                            fw3Var2.setRawInputType(573441);
                            qwb.D(fw3Var2, svb.A6, ok9Var.H0);
                            qwb.l(fw3Var2, 30, svb.G6, ok9Var.H0);
                            fw3Var2.setCursorSize(ul.M(19.0f));
                            fw3Var2.setCursorWidth(1.5f);
                            fw3Var2.setHint(fg6.M0(2131749949, null));
                            qwb.X(fw3Var2, svb.E8, ok9Var.H0);
                            fw3Var2.setBackground(null);
                            frameLayout2.addView(fw3Var2, n0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fw3Var2.addTextChangedListener(new vz(strArr2, l54Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                sy5Var2.r(frameLayout2, n0f.o(-1, 44));
                                sy5Var2.k();
                            }
                            if (!gk9Var2.l.isEmpty()) {
                                sy5Var2.b(R.drawable.msg_select, fg6.M0(2131745343, null), new kk9(nk9Var2, (byte) 1), false);
                            }
                            sy5Var2.q(l54Var2);
                            sy5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        gk9 gk9Var3 = nk9Var2.c;
                        if (!gk9Var3.i.isEmpty()) {
                            final sy5 sy5Var3 = new sy5(ok9Var.c, ok9Var.H0, ok9Var.U1, false, true, false);
                            sy5Var3.t = false;
                            sy5Var3.q0 = true;
                            sy5Var3.d0(0.0f, ul.M(-8.0f));
                            sy5Var3.i0 = true;
                            sy5Var3.p = new uo1(sy5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(gk9Var3.i);
                            final byte b7 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: hk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b7;
                                    nk9 nk9Var3 = nk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = ok9Var.a;
                            fkc fkcVar3 = new fkc() { // from class: ik9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b7;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    nk9 nk9Var3 = nk9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = ul.K3(lowerCase);
                                            gk9 gk9Var22 = nk9Var3.c;
                                            boolean isEmpty = gk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = gk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || to9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) gk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = ak9.b;
                                                    yfc L = yfc.L(ak9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(wj9.i(fg6.M0(2131749950, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = ul.K3(lowerCase2);
                                            gk9 gk9Var32 = nk9Var3.c;
                                            boolean isEmpty2 = gk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = gk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (to9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(K32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) gk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = qj9.b;
                                                yfc L2 = yfc.L(qj9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(wj9.i(fg6.M0(2131749956, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = ul.K3(lowerCase3);
                                            gk9 gk9Var4 = nk9Var3.c;
                                            boolean isEmpty3 = gk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = gk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(K33) || to9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(K33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) gk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = dk9.b;
                                                yfc L3 = yfc.L(dk9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(wj9.i(fg6.M0(2131749948, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            kkc kkcVar3 = new kkc() { // from class: jk9
                                @Override // kkc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b7;
                                    int i22 = 0;
                                    sy5 sy5Var22 = sy5Var3;
                                    nk9 nk9Var3 = nk9Var2;
                                    yfc yfcVar = (yfc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yfcVar.H).document.id;
                                            boolean contains = nk9Var3.c.k.contains(Long.valueOf(j));
                                            gk9 gk9Var22 = nk9Var3.c;
                                            if (contains) {
                                                gk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = gk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = gk9Var22.g;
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
                                            gk9Var22.p();
                                            sy5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) yfcVar.H).backdrop_id;
                                            boolean contains2 = nk9Var3.c.l.contains(Integer.valueOf(i32));
                                            gk9 gk9Var32 = nk9Var3.c;
                                            if (contains2) {
                                                gk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = gk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = gk9Var32.h;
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
                                            gk9Var32.p();
                                            sy5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yfcVar.H).document.id;
                                            boolean contains3 = nk9Var3.c.m.contains(Long.valueOf(j3));
                                            gk9 gk9Var4 = nk9Var3.c;
                                            if (contains3) {
                                                gk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = gk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = gk9Var4.i;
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
                                            gk9Var4.p();
                                            sy5Var22.v();
                                            break;
                                    }
                                }
                            };
                            nvb nvbVar3 = ok9Var.H0;
                            Context context4 = context;
                            l54 l54Var3 = new l54(context4, i3, 0, false, fkcVar3, kkcVar3, null, nvbVar3, (byte) 8);
                            l54Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            qwb.s(imageView3, svb.F8, ok9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, n0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fw3 fw3Var3 = new fw3(context4, ok9Var.H0);
                            fw3Var3.setTextSize(1, 16.0f);
                            fw3Var3.setInputType(573441);
                            fw3Var3.setRawInputType(573441);
                            qwb.D(fw3Var3, svb.A6, ok9Var.H0);
                            qwb.l(fw3Var3, 30, svb.G6, ok9Var.H0);
                            fw3Var3.setCursorSize(ul.M(19.0f));
                            fw3Var3.setCursorWidth(1.5f);
                            fw3Var3.setHint(fg6.M0(2131749949, null));
                            qwb.X(fw3Var3, svb.E8, ok9Var.H0);
                            fw3Var3.setBackground(null);
                            frameLayout3.addView(fw3Var3, n0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fw3Var3.addTextChangedListener(new vz(strArr3, l54Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                sy5Var3.r(frameLayout3, n0f.o(-1, 44));
                                sy5Var3.k();
                            }
                            if (!gk9Var3.m.isEmpty()) {
                                sy5Var3.b(R.drawable.msg_select, fg6.M0(2131745343, null), new kk9(nk9Var2, (byte) 2), false);
                            }
                            sy5Var3.q(l54Var3);
                            sy5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        yj9 yj9Var4 = new yj9(this.H0, context, false);
        this.U1 = yj9Var4;
        yj9Var4.setValue(fg6.M0(2131750334, null));
        linearLayout.addView(yj9Var4, n0f.t(-2, -2, 16, 0, 0, 0, 0));
        yj9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: mk9
            public final /* synthetic */ ok9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b;
                final nk9 nk9Var2 = nk9Var;
                ok9 ok9Var = this.b;
                switch (b42) {
                    case 0:
                        gk9 gk9Var = nk9Var2.c;
                        if (!gk9Var.g.isEmpty()) {
                            final sy5 sy5Var = new sy5(ok9Var.c, ok9Var.H0, ok9Var.S1, false, true, false);
                            sy5Var.t = false;
                            sy5Var.q0 = true;
                            sy5Var.d0(0.0f, ul.M(-8.0f));
                            sy5Var.i0 = true;
                            sy5Var.p = new uo1(sy5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(gk9Var.g);
                            final byte b5 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: hk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b5;
                                    nk9 nk9Var3 = nk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = ok9Var.a;
                            fkc fkcVar = new fkc() { // from class: ik9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b5;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    nk9 nk9Var3 = nk9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = ul.K3(lowerCase);
                                            gk9 gk9Var22 = nk9Var3.c;
                                            boolean isEmpty = gk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = gk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || to9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) gk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = ak9.b;
                                                    yfc L = yfc.L(ak9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(wj9.i(fg6.M0(2131749950, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = ul.K3(lowerCase2);
                                            gk9 gk9Var32 = nk9Var3.c;
                                            boolean isEmpty2 = gk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = gk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (to9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(K32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) gk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = qj9.b;
                                                yfc L2 = yfc.L(qj9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(wj9.i(fg6.M0(2131749956, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = ul.K3(lowerCase3);
                                            gk9 gk9Var4 = nk9Var3.c;
                                            boolean isEmpty3 = gk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = gk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(K33) || to9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(K33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) gk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = dk9.b;
                                                yfc L3 = yfc.L(dk9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(wj9.i(fg6.M0(2131749948, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            kkc kkcVar = new kkc() { // from class: jk9
                                @Override // kkc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b5;
                                    int i22 = 0;
                                    sy5 sy5Var22 = sy5Var;
                                    nk9 nk9Var3 = nk9Var2;
                                    yfc yfcVar = (yfc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yfcVar.H).document.id;
                                            boolean contains = nk9Var3.c.k.contains(Long.valueOf(j));
                                            gk9 gk9Var22 = nk9Var3.c;
                                            if (contains) {
                                                gk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = gk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = gk9Var22.g;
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
                                            gk9Var22.p();
                                            sy5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) yfcVar.H).backdrop_id;
                                            boolean contains2 = nk9Var3.c.l.contains(Integer.valueOf(i32));
                                            gk9 gk9Var32 = nk9Var3.c;
                                            if (contains2) {
                                                gk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = gk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = gk9Var32.h;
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
                                            gk9Var32.p();
                                            sy5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yfcVar.H).document.id;
                                            boolean contains3 = nk9Var3.c.m.contains(Long.valueOf(j3));
                                            gk9 gk9Var4 = nk9Var3.c;
                                            if (contains3) {
                                                gk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = gk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = gk9Var4.i;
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
                                            gk9Var4.p();
                                            sy5Var22.v();
                                            break;
                                    }
                                }
                            };
                            nvb nvbVar = ok9Var.H0;
                            Context context2 = context;
                            l54 l54Var = new l54(context2, i, 0, false, fkcVar, kkcVar, null, nvbVar, (byte) 6);
                            l54Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            qwb.s(imageView, svb.F8, ok9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, n0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fw3 fw3Var = new fw3(context2, ok9Var.H0);
                            fw3Var.setTextSize(1, 16.0f);
                            fw3Var.setInputType(573441);
                            fw3Var.setRawInputType(573441);
                            qwb.D(fw3Var, svb.A6, ok9Var.H0);
                            qwb.l(fw3Var, 30, svb.G6, ok9Var.H0);
                            fw3Var.setCursorSize(ul.M(19.0f));
                            fw3Var.setCursorWidth(1.5f);
                            fw3Var.setHint(fg6.M0(2131749949, null));
                            qwb.X(fw3Var, svb.E8, ok9Var.H0);
                            fw3Var.setBackground(null);
                            frameLayout.addView(fw3Var, n0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fw3Var.addTextChangedListener(new vz(strArr, l54Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                sy5Var.r(frameLayout, n0f.o(-1, 44));
                                sy5Var.k();
                            }
                            if (!gk9Var.k.isEmpty()) {
                                sy5Var.b(R.drawable.msg_select, fg6.M0(2131745343, null), new kk9(nk9Var2, (byte) 0), false);
                            }
                            sy5Var.q(l54Var);
                            sy5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        gk9 gk9Var2 = nk9Var2.c;
                        if (!gk9Var2.h.isEmpty()) {
                            final sy5 sy5Var2 = new sy5(ok9Var.c, ok9Var.H0, ok9Var.T1, false, true, false);
                            sy5Var2.t = false;
                            sy5Var2.q0 = true;
                            sy5Var2.d0(0.0f, ul.M(-8.0f));
                            sy5Var2.i0 = true;
                            sy5Var2.p = new uo1(sy5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(gk9Var2.h);
                            final byte b6 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: hk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b6;
                                    nk9 nk9Var3 = nk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = ok9Var.a;
                            fkc fkcVar2 = new fkc() { // from class: ik9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b6;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    nk9 nk9Var3 = nk9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = ul.K3(lowerCase);
                                            gk9 gk9Var22 = nk9Var3.c;
                                            boolean isEmpty = gk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = gk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || to9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) gk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = ak9.b;
                                                    yfc L = yfc.L(ak9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(wj9.i(fg6.M0(2131749950, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = ul.K3(lowerCase2);
                                            gk9 gk9Var32 = nk9Var3.c;
                                            boolean isEmpty2 = gk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = gk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (to9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(K32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) gk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = qj9.b;
                                                yfc L2 = yfc.L(qj9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(wj9.i(fg6.M0(2131749956, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = ul.K3(lowerCase3);
                                            gk9 gk9Var4 = nk9Var3.c;
                                            boolean isEmpty3 = gk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = gk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(K33) || to9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(K33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) gk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = dk9.b;
                                                yfc L3 = yfc.L(dk9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(wj9.i(fg6.M0(2131749948, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            kkc kkcVar2 = new kkc() { // from class: jk9
                                @Override // kkc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b6;
                                    int i22 = 0;
                                    sy5 sy5Var22 = sy5Var2;
                                    nk9 nk9Var3 = nk9Var2;
                                    yfc yfcVar = (yfc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yfcVar.H).document.id;
                                            boolean contains = nk9Var3.c.k.contains(Long.valueOf(j));
                                            gk9 gk9Var22 = nk9Var3.c;
                                            if (contains) {
                                                gk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = gk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = gk9Var22.g;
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
                                            gk9Var22.p();
                                            sy5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) yfcVar.H).backdrop_id;
                                            boolean contains2 = nk9Var3.c.l.contains(Integer.valueOf(i32));
                                            gk9 gk9Var32 = nk9Var3.c;
                                            if (contains2) {
                                                gk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = gk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = gk9Var32.h;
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
                                            gk9Var32.p();
                                            sy5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yfcVar.H).document.id;
                                            boolean contains3 = nk9Var3.c.m.contains(Long.valueOf(j3));
                                            gk9 gk9Var4 = nk9Var3.c;
                                            if (contains3) {
                                                gk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = gk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = gk9Var4.i;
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
                                            gk9Var4.p();
                                            sy5Var22.v();
                                            break;
                                    }
                                }
                            };
                            nvb nvbVar2 = ok9Var.H0;
                            Context context3 = context;
                            l54 l54Var2 = new l54(context3, i2, 0, false, fkcVar2, kkcVar2, null, nvbVar2, (byte) 7);
                            l54Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            qwb.s(imageView2, svb.F8, ok9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, n0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fw3 fw3Var2 = new fw3(context3, ok9Var.H0);
                            fw3Var2.setTextSize(1, 16.0f);
                            fw3Var2.setInputType(573441);
                            fw3Var2.setRawInputType(573441);
                            qwb.D(fw3Var2, svb.A6, ok9Var.H0);
                            qwb.l(fw3Var2, 30, svb.G6, ok9Var.H0);
                            fw3Var2.setCursorSize(ul.M(19.0f));
                            fw3Var2.setCursorWidth(1.5f);
                            fw3Var2.setHint(fg6.M0(2131749949, null));
                            qwb.X(fw3Var2, svb.E8, ok9Var.H0);
                            fw3Var2.setBackground(null);
                            frameLayout2.addView(fw3Var2, n0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fw3Var2.addTextChangedListener(new vz(strArr2, l54Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                sy5Var2.r(frameLayout2, n0f.o(-1, 44));
                                sy5Var2.k();
                            }
                            if (!gk9Var2.l.isEmpty()) {
                                sy5Var2.b(R.drawable.msg_select, fg6.M0(2131745343, null), new kk9(nk9Var2, (byte) 1), false);
                            }
                            sy5Var2.q(l54Var2);
                            sy5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        gk9 gk9Var3 = nk9Var2.c;
                        if (!gk9Var3.i.isEmpty()) {
                            final sy5 sy5Var3 = new sy5(ok9Var.c, ok9Var.H0, ok9Var.U1, false, true, false);
                            sy5Var3.t = false;
                            sy5Var3.q0 = true;
                            sy5Var3.d0(0.0f, ul.M(-8.0f));
                            sy5Var3.i0 = true;
                            sy5Var3.p = new uo1(sy5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(gk9Var3.i);
                            final byte b7 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: hk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b7;
                                    nk9 nk9Var3 = nk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) nk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) nk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) nk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = ok9Var.a;
                            fkc fkcVar3 = new fkc() { // from class: ik9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // fkc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b7;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    nk9 nk9Var3 = nk9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = ul.K3(lowerCase);
                                            gk9 gk9Var22 = nk9Var3.c;
                                            boolean isEmpty = gk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = gk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || to9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) gk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = ak9.b;
                                                    yfc L = yfc.L(ak9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z3 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(wj9.i(fg6.M0(2131749950, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = ul.K3(lowerCase2);
                                            gk9 gk9Var32 = nk9Var3.c;
                                            boolean isEmpty2 = gk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = gk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (to9.t(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(K32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) gk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = qj9.b;
                                                yfc L2 = yfc.L(qj9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    z4 = (isEmpty2 || contains2) ? false : true;
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(wj9.i(fg6.M0(2131749956, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = ul.K3(lowerCase3);
                                            gk9 gk9Var4 = nk9Var3.c;
                                            boolean isEmpty3 = gk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = gk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(K33) || to9.t(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(K33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) gk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = dk9.b;
                                                yfc L3 = yfc.L(dk9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    z5 = (isEmpty3 || contains3) ? z : true;
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str5 = str4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(wj9.i(fg6.M0(2131749948, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            kkc kkcVar3 = new kkc() { // from class: jk9
                                @Override // kkc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b7;
                                    int i22 = 0;
                                    sy5 sy5Var22 = sy5Var3;
                                    nk9 nk9Var3 = nk9Var2;
                                    yfc yfcVar = (yfc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yfcVar.H).document.id;
                                            boolean contains = nk9Var3.c.k.contains(Long.valueOf(j));
                                            gk9 gk9Var22 = nk9Var3.c;
                                            if (contains) {
                                                gk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = gk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = gk9Var22.g;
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
                                            gk9Var22.p();
                                            sy5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) yfcVar.H).backdrop_id;
                                            boolean contains2 = nk9Var3.c.l.contains(Integer.valueOf(i32));
                                            gk9 gk9Var32 = nk9Var3.c;
                                            if (contains2) {
                                                gk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = gk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = gk9Var32.h;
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
                                            gk9Var32.p();
                                            sy5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yfcVar.H).document.id;
                                            boolean contains3 = nk9Var3.c.m.contains(Long.valueOf(j3));
                                            gk9 gk9Var4 = nk9Var3.c;
                                            if (contains3) {
                                                gk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = gk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = gk9Var4.i;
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
                                            gk9Var4.p();
                                            sy5Var22.v();
                                            break;
                                    }
                                }
                            };
                            nvb nvbVar3 = ok9Var.H0;
                            Context context4 = context;
                            l54 l54Var3 = new l54(context4, i3, 0, false, fkcVar3, kkcVar3, null, nvbVar3, (byte) 8);
                            l54Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            qwb.s(imageView3, svb.F8, ok9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, n0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fw3 fw3Var3 = new fw3(context4, ok9Var.H0);
                            fw3Var3.setTextSize(1, 16.0f);
                            fw3Var3.setInputType(573441);
                            fw3Var3.setRawInputType(573441);
                            qwb.D(fw3Var3, svb.A6, ok9Var.H0);
                            qwb.l(fw3Var3, 30, svb.G6, ok9Var.H0);
                            fw3Var3.setCursorSize(ul.M(19.0f));
                            fw3Var3.setCursorWidth(1.5f);
                            fw3Var3.setHint(fg6.M0(2131749949, null));
                            qwb.X(fw3Var3, svb.E8, ok9Var.H0);
                            fw3Var3.setBackground(null);
                            frameLayout3.addView(fw3Var3, n0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fw3Var3.addTextChangedListener(new vz(strArr3, l54Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                sy5Var3.r(frameLayout3, n0f.o(-1, 44));
                                sy5Var3.k();
                            }
                            if (!gk9Var3.m.isEmpty()) {
                                sy5Var3.b(R.drawable.msg_select, fg6.M0(2131745343, null), new kk9(nk9Var2, (byte) 2), false);
                            }
                            sy5Var3.q(l54Var3);
                            sy5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        getContext();
        ba5 ba5Var = new ba5(3);
        byte b5 = 14;
        ba5Var.O = new gs1(this, b5);
        this.j1.setLayoutManager(ba5Var);
        this.j1.setOnItemClickListener(new bf8((Object) this, (Object) nk9Var, (byte) 20));
        this.j1.setPadding(ul.M(8.0f) + this.s0, 0, ul.M(8.0f) + this.s0, 0);
        this.j1.setOnScrollListener(new wr7(this, b5));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.j1.setItemAnimator(ee3Var);
        this.j1.setItemSelectorColorProvider(new hb8((byte) 23));
        x0b x0bVar = new x0b(context);
        this.V1 = x0bVar;
        int M = ul.M(20.0f);
        int M2 = ul.M(9.0f);
        x0bVar.h = M;
        x0bVar.n = M2;
        x0bVar.setRoundRadius(ul.M(22.0f));
        x0bVar.setFullRect(true);
        ul.m2(new ax9(x0bVar, (byte) 7), 12.0f, 12, new ArrayList());
        x0bVar.setPivotY(0.0f);
        this.c.addView(x0bVar, n0f.e(-1, -2, 55));
        this.Z1.O(false);
        nk9Var.d = new lk9(this, b4);
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        yb ybVar = new yb(this, ce9Var, getContext(), this.a, new hp8(this, (byte) 11), this.H0, (byte) 3);
        this.Z1 = ybVar;
        return ybVar;
    }

    @Override // rz0
    public final CharSequence E0() {
        String str = this.O1;
        return str != null ? str : fg6.M0(2131749710, null);
    }

    @Override // rz0
    public final void J0(float f) {
        float y = this.b.getY() + f;
        x0b x0bVar = this.V1;
        float measuredHeight = y - x0bVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + ul.M(8.0f)) / x0bVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / ul.O(128.0f))));
        }
        x0bVar.setScaleX(l);
        x0bVar.setScaleY(l);
        x0bVar.setAlpha(ul.z1(l, 0.5f, 1.0f));
        x0bVar.setTranslationY(measuredHeight);
    }

    public final void T0() {
        int S;
        yfc G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            ce9 ce9Var = this.j1;
            if (i >= ce9Var.getChildCount()) {
                break;
            }
            View childAt = ce9Var.getChildAt(i);
            if ((childAt instanceof wn4) && (S = RecyclerView.S(childAt) - 1) >= 0 && (G = this.Z1.G(S)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        nk9 nk9Var = this.P1;
        if (z) {
            nk9Var.b.a();
        }
        if (z2) {
            nk9Var.c.o(false);
        }
    }
}
