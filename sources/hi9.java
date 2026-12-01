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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hi9 extends zy0 {
    public static final /* synthetic */ int b2 = 0;
    public final String O1;
    public final gi9 P1;
    public final HorizontalScrollView Q1;
    public final rh9 R1;
    public final rh9 S1;
    public final rh9 T1;
    public final rh9 U1;
    public final hya V1;
    public n72 W1;
    public final HashSet X1;
    public boolean Y1;
    public vb Z1;
    public boolean a2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi9(final Context context, String str, final gi9 gi9Var) {
        super(2, (ysb) null, context, false);
        final byte b = 2;
        final byte b3 = 0;
        this.X1 = new HashSet();
        this.A1 = gl.M(12.0f);
        G();
        this.O1 = str;
        this.P1 = gi9Var;
        this.k1.setTitle(E0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(gl.M(11.0f), gl.M(6.0f), gl.M(11.0f), gl.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.Q1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        rh9 rh9Var = new rh9(this.H0, context, false);
        this.R1 = rh9Var;
        rh9Var.setSorting(gi9Var.c.q);
        linearLayout.addView(rh9Var, uxe.t(-2, -2, 16, 0, 0, 6, 0));
        rh9Var.setOnClickListener(new e29(this, gi9Var, (byte) 5));
        rh9 rh9Var2 = new rh9(this.H0, context, false);
        this.S1 = rh9Var2;
        rh9Var2.setValue(ve6.M0(2131750340, null));
        linearLayout.addView(rh9Var2, uxe.t(-2, -2, 16, 0, 0, 6, 0));
        rh9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: fi9
            public final /* synthetic */ hi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                final gi9 gi9Var2 = gi9Var;
                hi9 hi9Var = this.b;
                switch (b4) {
                    case 0:
                        zh9 zh9Var = gi9Var2.c;
                        if (!zh9Var.g.isEmpty()) {
                            final ix5 ix5Var = new ix5(hi9Var.c, hi9Var.H0, hi9Var.S1, false, true, false);
                            ix5Var.t = false;
                            ix5Var.j0 = true;
                            ix5Var.d0(0.0f, gl.M(-8.0f));
                            ix5Var.c0 = true;
                            ix5Var.p = new jo1(ix5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(zh9Var.g);
                            final byte b5 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: ai9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b6 = b5;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b6) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = hi9Var.a;
                            lhc lhcVar = new lhc() { // from class: bi9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // lhc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b6 = b5;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList2 = arrayList;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b6) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var2 = gi9Var3.c;
                                            boolean isEmpty = zh9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i2 = 0;
                                            while (i2 < size) {
                                                Object obj3 = arrayList2.get(i2);
                                                i2++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || mm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = th9.b;
                                                    fdc L = fdc.L(th9.class);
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
                                                arrayList3.add(ph9.i(ve6.M0(2131749949, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var3 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList2.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mm9.s(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(J32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) zh9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = jh9.b;
                                                fdc L2 = fdc.L(jh9.class);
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
                                                arrayList4.add(ph9.i(ve6.M0(2131749955, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList2.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(J33) || mm9.s(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(J33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = wh9.b;
                                                fdc L3 = fdc.L(wh9.class);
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
                                                arrayList5.add(ph9.i(ve6.M0(2131749947, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            qhc qhcVar = new qhc() { // from class: ci9
                                @Override // qhc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b6 = b5;
                                    int i2 = 0;
                                    ix5 ix5Var2 = ix5Var;
                                    gi9 gi9Var3 = gi9Var2;
                                    fdc fdcVar = (fdc) obj;
                                    switch (b6) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) fdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var2 = gi9Var3.c;
                                            if (contains) {
                                                zh9Var2.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = zh9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = zh9Var2.g;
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
                                            zh9Var2.p();
                                            ix5Var2.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) fdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i3));
                                            zh9 zh9Var3 = gi9Var3.c;
                                            if (contains2) {
                                                zh9Var3.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = zh9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = zh9Var3.h;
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
                                            zh9Var3.p();
                                            ix5Var2.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) fdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (contains3) {
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                            zh9Var4.p();
                                            ix5Var2.v();
                                            break;
                                    }
                                }
                            };
                            ysb ysbVar = hi9Var.H0;
                            Context context2 = context;
                            m44 m44Var = new m44(context2, i, 0, false, lhcVar, qhcVar, null, ysbVar, (byte) 6);
                            m44Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            aub.s(imageView, ctb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, uxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var = new gv3(context2, hi9Var.H0);
                            gv3Var.setTextSize(1, 16.0f);
                            gv3Var.setInputType(573441);
                            gv3Var.setRawInputType(573441);
                            aub.D(gv3Var, ctb.A6, hi9Var.H0);
                            aub.l(gv3Var, 30, ctb.G6, hi9Var.H0);
                            gv3Var.setCursorSize(gl.M(19.0f));
                            gv3Var.setCursorWidth(1.5f);
                            gv3Var.setHint(ve6.M0(2131749948, null));
                            aub.X(gv3Var, ctb.E8, hi9Var.H0);
                            gv3Var.setBackground(null);
                            frameLayout.addView(gv3Var, uxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var.addTextChangedListener(new cz(strArr, m44Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                ix5Var.r(frameLayout, uxe.o(-1, 44));
                                ix5Var.k();
                            }
                            if (!zh9Var.k.isEmpty()) {
                                ix5Var.b(R.drawable.msg_select, ve6.M0(2131745390, null), new di9(gi9Var2, (byte) 0), false);
                            }
                            ix5Var.q(m44Var);
                            ix5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        zh9 zh9Var2 = gi9Var2.c;
                        if (!zh9Var2.h.isEmpty()) {
                            final ix5 ix5Var2 = new ix5(hi9Var.c, hi9Var.H0, hi9Var.T1, false, true, false);
                            ix5Var2.t = false;
                            ix5Var2.j0 = true;
                            ix5Var2.d0(0.0f, gl.M(-8.0f));
                            ix5Var2.c0 = true;
                            ix5Var2.p = new jo1(ix5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(zh9Var2.h);
                            final byte b6 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: ai9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b6;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = hi9Var.a;
                            lhc lhcVar2 = new lhc() { // from class: bi9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // lhc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b6;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || mm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = th9.b;
                                                    fdc L = fdc.L(th9.class);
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
                                                arrayList3.add(ph9.i(ve6.M0(2131749949, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var3 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mm9.s(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(J32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) zh9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = jh9.b;
                                                fdc L2 = fdc.L(jh9.class);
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
                                                arrayList4.add(ph9.i(ve6.M0(2131749955, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(J33) || mm9.s(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(J33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = wh9.b;
                                                fdc L3 = fdc.L(wh9.class);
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
                                                arrayList5.add(ph9.i(ve6.M0(2131749947, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            qhc qhcVar2 = new qhc() { // from class: ci9
                                @Override // qhc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b6;
                                    int i22 = 0;
                                    ix5 ix5Var22 = ix5Var2;
                                    gi9 gi9Var3 = gi9Var2;
                                    fdc fdcVar = (fdc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) fdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (contains) {
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                            zh9Var22.p();
                                            ix5Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) fdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i3));
                                            zh9 zh9Var3 = gi9Var3.c;
                                            if (contains2) {
                                                zh9Var3.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = zh9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = zh9Var3.h;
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
                                            zh9Var3.p();
                                            ix5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) fdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (contains3) {
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                            zh9Var4.p();
                                            ix5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ysb ysbVar2 = hi9Var.H0;
                            Context context3 = context;
                            m44 m44Var2 = new m44(context3, i2, 0, false, lhcVar2, qhcVar2, null, ysbVar2, (byte) 7);
                            m44Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            aub.s(imageView2, ctb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, uxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var2 = new gv3(context3, hi9Var.H0);
                            gv3Var2.setTextSize(1, 16.0f);
                            gv3Var2.setInputType(573441);
                            gv3Var2.setRawInputType(573441);
                            aub.D(gv3Var2, ctb.A6, hi9Var.H0);
                            aub.l(gv3Var2, 30, ctb.G6, hi9Var.H0);
                            gv3Var2.setCursorSize(gl.M(19.0f));
                            gv3Var2.setCursorWidth(1.5f);
                            gv3Var2.setHint(ve6.M0(2131749948, null));
                            aub.X(gv3Var2, ctb.E8, hi9Var.H0);
                            gv3Var2.setBackground(null);
                            frameLayout2.addView(gv3Var2, uxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var2.addTextChangedListener(new cz(strArr2, m44Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                ix5Var2.r(frameLayout2, uxe.o(-1, 44));
                                ix5Var2.k();
                            }
                            if (!zh9Var2.l.isEmpty()) {
                                ix5Var2.b(R.drawable.msg_select, ve6.M0(2131745390, null), new di9(gi9Var2, (byte) 1), false);
                            }
                            ix5Var2.q(m44Var2);
                            ix5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        zh9 zh9Var3 = gi9Var2.c;
                        if (!zh9Var3.i.isEmpty()) {
                            final ix5 ix5Var3 = new ix5(hi9Var.c, hi9Var.H0, hi9Var.U1, false, true, false);
                            ix5Var3.t = false;
                            ix5Var3.j0 = true;
                            ix5Var3.d0(0.0f, gl.M(-8.0f));
                            ix5Var3.c0 = true;
                            ix5Var3.p = new jo1(ix5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(zh9Var3.i);
                            final byte b7 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: ai9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b7;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = hi9Var.a;
                            lhc lhcVar3 = new lhc() { // from class: bi9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // lhc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b7;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || mm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = th9.b;
                                                    fdc L = fdc.L(th9.class);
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
                                                arrayList32.add(ph9.i(ve6.M0(2131749949, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mm9.s(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(J32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = jh9.b;
                                                fdc L2 = fdc.L(jh9.class);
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
                                                arrayList4.add(ph9.i(ve6.M0(2131749955, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(J33) || mm9.s(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(J33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = wh9.b;
                                                fdc L3 = fdc.L(wh9.class);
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
                                                arrayList5.add(ph9.i(ve6.M0(2131749947, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            qhc qhcVar3 = new qhc() { // from class: ci9
                                @Override // qhc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b7;
                                    int i22 = 0;
                                    ix5 ix5Var22 = ix5Var3;
                                    gi9 gi9Var3 = gi9Var2;
                                    fdc fdcVar = (fdc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) fdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (contains) {
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                            zh9Var22.p();
                                            ix5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) fdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (contains2) {
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                            zh9Var32.p();
                                            ix5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) fdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (contains3) {
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                            zh9Var4.p();
                                            ix5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ysb ysbVar3 = hi9Var.H0;
                            Context context4 = context;
                            m44 m44Var3 = new m44(context4, i3, 0, false, lhcVar3, qhcVar3, null, ysbVar3, (byte) 8);
                            m44Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            aub.s(imageView3, ctb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, uxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var3 = new gv3(context4, hi9Var.H0);
                            gv3Var3.setTextSize(1, 16.0f);
                            gv3Var3.setInputType(573441);
                            gv3Var3.setRawInputType(573441);
                            aub.D(gv3Var3, ctb.A6, hi9Var.H0);
                            aub.l(gv3Var3, 30, ctb.G6, hi9Var.H0);
                            gv3Var3.setCursorSize(gl.M(19.0f));
                            gv3Var3.setCursorWidth(1.5f);
                            gv3Var3.setHint(ve6.M0(2131749948, null));
                            aub.X(gv3Var3, ctb.E8, hi9Var.H0);
                            gv3Var3.setBackground(null);
                            frameLayout3.addView(gv3Var3, uxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var3.addTextChangedListener(new cz(strArr3, m44Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                ix5Var3.r(frameLayout3, uxe.o(-1, 44));
                                ix5Var3.k();
                            }
                            if (!zh9Var3.m.isEmpty()) {
                                ix5Var3.b(R.drawable.msg_select, ve6.M0(2131745390, null), new di9(gi9Var2, (byte) 2), false);
                            }
                            ix5Var3.q(m44Var3);
                            ix5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        rh9 rh9Var3 = new rh9(this.H0, context, false);
        this.T1 = rh9Var3;
        rh9Var3.setValue(ve6.M0(2131750341, null));
        linearLayout.addView(rh9Var3, uxe.t(-2, -2, 16, 0, 0, 6, 0));
        final byte b4 = 1;
        rh9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: fi9
            public final /* synthetic */ hi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                final gi9 gi9Var2 = gi9Var;
                hi9 hi9Var = this.b;
                switch (b42) {
                    case 0:
                        zh9 zh9Var = gi9Var2.c;
                        if (!zh9Var.g.isEmpty()) {
                            final ix5 ix5Var = new ix5(hi9Var.c, hi9Var.H0, hi9Var.S1, false, true, false);
                            ix5Var.t = false;
                            ix5Var.j0 = true;
                            ix5Var.d0(0.0f, gl.M(-8.0f));
                            ix5Var.c0 = true;
                            ix5Var.p = new jo1(ix5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(zh9Var.g);
                            final byte b5 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: ai9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b5;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = hi9Var.a;
                            lhc lhcVar = new lhc() { // from class: bi9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // lhc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b5;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || mm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = th9.b;
                                                    fdc L = fdc.L(th9.class);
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
                                                arrayList32.add(ph9.i(ve6.M0(2131749949, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mm9.s(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(J32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = jh9.b;
                                                fdc L2 = fdc.L(jh9.class);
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
                                                arrayList4.add(ph9.i(ve6.M0(2131749955, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(J33) || mm9.s(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(J33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = wh9.b;
                                                fdc L3 = fdc.L(wh9.class);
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
                                                arrayList5.add(ph9.i(ve6.M0(2131749947, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            qhc qhcVar = new qhc() { // from class: ci9
                                @Override // qhc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b5;
                                    int i22 = 0;
                                    ix5 ix5Var22 = ix5Var;
                                    gi9 gi9Var3 = gi9Var2;
                                    fdc fdcVar = (fdc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) fdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (contains) {
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                            zh9Var22.p();
                                            ix5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) fdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (contains2) {
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                            zh9Var32.p();
                                            ix5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) fdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (contains3) {
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                            zh9Var4.p();
                                            ix5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ysb ysbVar = hi9Var.H0;
                            Context context2 = context;
                            m44 m44Var = new m44(context2, i, 0, false, lhcVar, qhcVar, null, ysbVar, (byte) 6);
                            m44Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            aub.s(imageView, ctb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, uxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var = new gv3(context2, hi9Var.H0);
                            gv3Var.setTextSize(1, 16.0f);
                            gv3Var.setInputType(573441);
                            gv3Var.setRawInputType(573441);
                            aub.D(gv3Var, ctb.A6, hi9Var.H0);
                            aub.l(gv3Var, 30, ctb.G6, hi9Var.H0);
                            gv3Var.setCursorSize(gl.M(19.0f));
                            gv3Var.setCursorWidth(1.5f);
                            gv3Var.setHint(ve6.M0(2131749948, null));
                            aub.X(gv3Var, ctb.E8, hi9Var.H0);
                            gv3Var.setBackground(null);
                            frameLayout.addView(gv3Var, uxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var.addTextChangedListener(new cz(strArr, m44Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                ix5Var.r(frameLayout, uxe.o(-1, 44));
                                ix5Var.k();
                            }
                            if (!zh9Var.k.isEmpty()) {
                                ix5Var.b(R.drawable.msg_select, ve6.M0(2131745390, null), new di9(gi9Var2, (byte) 0), false);
                            }
                            ix5Var.q(m44Var);
                            ix5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        zh9 zh9Var2 = gi9Var2.c;
                        if (!zh9Var2.h.isEmpty()) {
                            final ix5 ix5Var2 = new ix5(hi9Var.c, hi9Var.H0, hi9Var.T1, false, true, false);
                            ix5Var2.t = false;
                            ix5Var2.j0 = true;
                            ix5Var2.d0(0.0f, gl.M(-8.0f));
                            ix5Var2.c0 = true;
                            ix5Var2.p = new jo1(ix5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(zh9Var2.h);
                            final byte b6 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: ai9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b6;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = hi9Var.a;
                            lhc lhcVar2 = new lhc() { // from class: bi9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // lhc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b6;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || mm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = th9.b;
                                                    fdc L = fdc.L(th9.class);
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
                                                arrayList32.add(ph9.i(ve6.M0(2131749949, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mm9.s(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(J32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = jh9.b;
                                                fdc L2 = fdc.L(jh9.class);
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
                                                arrayList4.add(ph9.i(ve6.M0(2131749955, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(J33) || mm9.s(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(J33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = wh9.b;
                                                fdc L3 = fdc.L(wh9.class);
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
                                                arrayList5.add(ph9.i(ve6.M0(2131749947, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            qhc qhcVar2 = new qhc() { // from class: ci9
                                @Override // qhc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b6;
                                    int i22 = 0;
                                    ix5 ix5Var22 = ix5Var2;
                                    gi9 gi9Var3 = gi9Var2;
                                    fdc fdcVar = (fdc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) fdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (contains) {
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                            zh9Var22.p();
                                            ix5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) fdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (contains2) {
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                            zh9Var32.p();
                                            ix5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) fdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (contains3) {
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                            zh9Var4.p();
                                            ix5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ysb ysbVar2 = hi9Var.H0;
                            Context context3 = context;
                            m44 m44Var2 = new m44(context3, i2, 0, false, lhcVar2, qhcVar2, null, ysbVar2, (byte) 7);
                            m44Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            aub.s(imageView2, ctb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, uxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var2 = new gv3(context3, hi9Var.H0);
                            gv3Var2.setTextSize(1, 16.0f);
                            gv3Var2.setInputType(573441);
                            gv3Var2.setRawInputType(573441);
                            aub.D(gv3Var2, ctb.A6, hi9Var.H0);
                            aub.l(gv3Var2, 30, ctb.G6, hi9Var.H0);
                            gv3Var2.setCursorSize(gl.M(19.0f));
                            gv3Var2.setCursorWidth(1.5f);
                            gv3Var2.setHint(ve6.M0(2131749948, null));
                            aub.X(gv3Var2, ctb.E8, hi9Var.H0);
                            gv3Var2.setBackground(null);
                            frameLayout2.addView(gv3Var2, uxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var2.addTextChangedListener(new cz(strArr2, m44Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                ix5Var2.r(frameLayout2, uxe.o(-1, 44));
                                ix5Var2.k();
                            }
                            if (!zh9Var2.l.isEmpty()) {
                                ix5Var2.b(R.drawable.msg_select, ve6.M0(2131745390, null), new di9(gi9Var2, (byte) 1), false);
                            }
                            ix5Var2.q(m44Var2);
                            ix5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        zh9 zh9Var3 = gi9Var2.c;
                        if (!zh9Var3.i.isEmpty()) {
                            final ix5 ix5Var3 = new ix5(hi9Var.c, hi9Var.H0, hi9Var.U1, false, true, false);
                            ix5Var3.t = false;
                            ix5Var3.j0 = true;
                            ix5Var3.d0(0.0f, gl.M(-8.0f));
                            ix5Var3.c0 = true;
                            ix5Var3.p = new jo1(ix5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(zh9Var3.i);
                            final byte b7 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: ai9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b7;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = hi9Var.a;
                            lhc lhcVar3 = new lhc() { // from class: bi9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // lhc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b7;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || mm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = th9.b;
                                                    fdc L = fdc.L(th9.class);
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
                                                arrayList32.add(ph9.i(ve6.M0(2131749949, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mm9.s(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(J32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = jh9.b;
                                                fdc L2 = fdc.L(jh9.class);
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
                                                arrayList4.add(ph9.i(ve6.M0(2131749955, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(J33) || mm9.s(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(J33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = wh9.b;
                                                fdc L3 = fdc.L(wh9.class);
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
                                                arrayList5.add(ph9.i(ve6.M0(2131749947, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            qhc qhcVar3 = new qhc() { // from class: ci9
                                @Override // qhc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b7;
                                    int i22 = 0;
                                    ix5 ix5Var22 = ix5Var3;
                                    gi9 gi9Var3 = gi9Var2;
                                    fdc fdcVar = (fdc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) fdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (contains) {
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                            zh9Var22.p();
                                            ix5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) fdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (contains2) {
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                            zh9Var32.p();
                                            ix5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) fdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (contains3) {
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                            zh9Var4.p();
                                            ix5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ysb ysbVar3 = hi9Var.H0;
                            Context context4 = context;
                            m44 m44Var3 = new m44(context4, i3, 0, false, lhcVar3, qhcVar3, null, ysbVar3, (byte) 8);
                            m44Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            aub.s(imageView3, ctb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, uxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var3 = new gv3(context4, hi9Var.H0);
                            gv3Var3.setTextSize(1, 16.0f);
                            gv3Var3.setInputType(573441);
                            gv3Var3.setRawInputType(573441);
                            aub.D(gv3Var3, ctb.A6, hi9Var.H0);
                            aub.l(gv3Var3, 30, ctb.G6, hi9Var.H0);
                            gv3Var3.setCursorSize(gl.M(19.0f));
                            gv3Var3.setCursorWidth(1.5f);
                            gv3Var3.setHint(ve6.M0(2131749948, null));
                            aub.X(gv3Var3, ctb.E8, hi9Var.H0);
                            gv3Var3.setBackground(null);
                            frameLayout3.addView(gv3Var3, uxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var3.addTextChangedListener(new cz(strArr3, m44Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                ix5Var3.r(frameLayout3, uxe.o(-1, 44));
                                ix5Var3.k();
                            }
                            if (!zh9Var3.m.isEmpty()) {
                                ix5Var3.b(R.drawable.msg_select, ve6.M0(2131745390, null), new di9(gi9Var2, (byte) 2), false);
                            }
                            ix5Var3.q(m44Var3);
                            ix5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        rh9 rh9Var4 = new rh9(this.H0, context, false);
        this.U1 = rh9Var4;
        rh9Var4.setValue(ve6.M0(2131750333, null));
        linearLayout.addView(rh9Var4, uxe.t(-2, -2, 16, 0, 0, 0, 0));
        rh9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: fi9
            public final /* synthetic */ hi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b;
                final gi9 gi9Var2 = gi9Var;
                hi9 hi9Var = this.b;
                switch (b42) {
                    case 0:
                        zh9 zh9Var = gi9Var2.c;
                        if (!zh9Var.g.isEmpty()) {
                            final ix5 ix5Var = new ix5(hi9Var.c, hi9Var.H0, hi9Var.S1, false, true, false);
                            ix5Var.t = false;
                            ix5Var.j0 = true;
                            ix5Var.d0(0.0f, gl.M(-8.0f));
                            ix5Var.c0 = true;
                            ix5Var.p = new jo1(ix5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(zh9Var.g);
                            final byte b5 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: ai9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b5;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = hi9Var.a;
                            lhc lhcVar = new lhc() { // from class: bi9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // lhc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b5;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || mm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = th9.b;
                                                    fdc L = fdc.L(th9.class);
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
                                                arrayList32.add(ph9.i(ve6.M0(2131749949, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mm9.s(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(J32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = jh9.b;
                                                fdc L2 = fdc.L(jh9.class);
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
                                                arrayList4.add(ph9.i(ve6.M0(2131749955, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(J33) || mm9.s(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(J33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = wh9.b;
                                                fdc L3 = fdc.L(wh9.class);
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
                                                arrayList5.add(ph9.i(ve6.M0(2131749947, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            qhc qhcVar = new qhc() { // from class: ci9
                                @Override // qhc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b5;
                                    int i22 = 0;
                                    ix5 ix5Var22 = ix5Var;
                                    gi9 gi9Var3 = gi9Var2;
                                    fdc fdcVar = (fdc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) fdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (contains) {
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                            zh9Var22.p();
                                            ix5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) fdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (contains2) {
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                            zh9Var32.p();
                                            ix5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) fdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (contains3) {
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                            zh9Var4.p();
                                            ix5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ysb ysbVar = hi9Var.H0;
                            Context context2 = context;
                            m44 m44Var = new m44(context2, i, 0, false, lhcVar, qhcVar, null, ysbVar, (byte) 6);
                            m44Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            aub.s(imageView, ctb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, uxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var = new gv3(context2, hi9Var.H0);
                            gv3Var.setTextSize(1, 16.0f);
                            gv3Var.setInputType(573441);
                            gv3Var.setRawInputType(573441);
                            aub.D(gv3Var, ctb.A6, hi9Var.H0);
                            aub.l(gv3Var, 30, ctb.G6, hi9Var.H0);
                            gv3Var.setCursorSize(gl.M(19.0f));
                            gv3Var.setCursorWidth(1.5f);
                            gv3Var.setHint(ve6.M0(2131749948, null));
                            aub.X(gv3Var, ctb.E8, hi9Var.H0);
                            gv3Var.setBackground(null);
                            frameLayout.addView(gv3Var, uxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var.addTextChangedListener(new cz(strArr, m44Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                ix5Var.r(frameLayout, uxe.o(-1, 44));
                                ix5Var.k();
                            }
                            if (!zh9Var.k.isEmpty()) {
                                ix5Var.b(R.drawable.msg_select, ve6.M0(2131745390, null), new di9(gi9Var2, (byte) 0), false);
                            }
                            ix5Var.q(m44Var);
                            ix5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        zh9 zh9Var2 = gi9Var2.c;
                        if (!zh9Var2.h.isEmpty()) {
                            final ix5 ix5Var2 = new ix5(hi9Var.c, hi9Var.H0, hi9Var.T1, false, true, false);
                            ix5Var2.t = false;
                            ix5Var2.j0 = true;
                            ix5Var2.d0(0.0f, gl.M(-8.0f));
                            ix5Var2.c0 = true;
                            ix5Var2.p = new jo1(ix5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(zh9Var2.h);
                            final byte b6 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: ai9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b6;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = hi9Var.a;
                            lhc lhcVar2 = new lhc() { // from class: bi9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // lhc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b6;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || mm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = th9.b;
                                                    fdc L = fdc.L(th9.class);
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
                                                arrayList32.add(ph9.i(ve6.M0(2131749949, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mm9.s(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(J32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = jh9.b;
                                                fdc L2 = fdc.L(jh9.class);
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
                                                arrayList4.add(ph9.i(ve6.M0(2131749955, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(J33) || mm9.s(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(J33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = wh9.b;
                                                fdc L3 = fdc.L(wh9.class);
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
                                                arrayList5.add(ph9.i(ve6.M0(2131749947, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            qhc qhcVar2 = new qhc() { // from class: ci9
                                @Override // qhc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b6;
                                    int i22 = 0;
                                    ix5 ix5Var22 = ix5Var2;
                                    gi9 gi9Var3 = gi9Var2;
                                    fdc fdcVar = (fdc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) fdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (contains) {
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                            zh9Var22.p();
                                            ix5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) fdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (contains2) {
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                            zh9Var32.p();
                                            ix5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) fdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (contains3) {
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                            zh9Var4.p();
                                            ix5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ysb ysbVar2 = hi9Var.H0;
                            Context context3 = context;
                            m44 m44Var2 = new m44(context3, i2, 0, false, lhcVar2, qhcVar2, null, ysbVar2, (byte) 7);
                            m44Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            aub.s(imageView2, ctb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, uxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var2 = new gv3(context3, hi9Var.H0);
                            gv3Var2.setTextSize(1, 16.0f);
                            gv3Var2.setInputType(573441);
                            gv3Var2.setRawInputType(573441);
                            aub.D(gv3Var2, ctb.A6, hi9Var.H0);
                            aub.l(gv3Var2, 30, ctb.G6, hi9Var.H0);
                            gv3Var2.setCursorSize(gl.M(19.0f));
                            gv3Var2.setCursorWidth(1.5f);
                            gv3Var2.setHint(ve6.M0(2131749948, null));
                            aub.X(gv3Var2, ctb.E8, hi9Var.H0);
                            gv3Var2.setBackground(null);
                            frameLayout2.addView(gv3Var2, uxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var2.addTextChangedListener(new cz(strArr2, m44Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                ix5Var2.r(frameLayout2, uxe.o(-1, 44));
                                ix5Var2.k();
                            }
                            if (!zh9Var2.l.isEmpty()) {
                                ix5Var2.b(R.drawable.msg_select, ve6.M0(2131745390, null), new di9(gi9Var2, (byte) 1), false);
                            }
                            ix5Var2.q(m44Var2);
                            ix5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        zh9 zh9Var3 = gi9Var2.c;
                        if (!zh9Var3.i.isEmpty()) {
                            final ix5 ix5Var3 = new ix5(hi9Var.c, hi9Var.H0, hi9Var.U1, false, true, false);
                            ix5Var3.t = false;
                            ix5Var3.j0 = true;
                            ix5Var3.d0(0.0f, gl.M(-8.0f));
                            ix5Var3.c0 = true;
                            ix5Var3.p = new jo1(ix5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(zh9Var3.i);
                            final byte b7 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: ai9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b7;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = hi9Var.a;
                            lhc lhcVar3 = new lhc() { // from class: bi9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v12, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v14 */
                                /* JADX WARN: Type inference failed for: r3v18 */
                                @Override // lhc
                                public final void a(Object obj, Object obj2) {
                                    String str2;
                                    String str3;
                                    boolean z;
                                    String str4;
                                    byte b62 = b7;
                                    boolean z2 = false;
                                    String str5 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || mm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = th9.b;
                                                    fdc L = fdc.L(th9.class);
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
                                                arrayList32.add(ph9.i(ve6.M0(2131749949, null)));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj4 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str3 = str2;
                                                } else {
                                                    str3 = str2;
                                                    str2 = (mm9.s(str3, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(str3.concat(J32))) ? " " : str3;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                int intValue2 = num2 == null ? 0 : num2.intValue();
                                                int i5 = jh9.b;
                                                fdc L2 = fdc.L(jh9.class);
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
                                                arrayList4.add(ph9.i(ve6.M0(2131749955, null)));
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj5 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(J33) || mm9.s(str5, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                } else {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str5.concat(J33))) {
                                                        str4 = str5;
                                                        z2 = z;
                                                        str5 = str4;
                                                    }
                                                }
                                                str4 = str5;
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                ?? intValue3 = num3 == null ? z : num3.intValue();
                                                int i7 = wh9.b;
                                                fdc L3 = fdc.L(wh9.class);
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
                                                arrayList5.add(ph9.i(ve6.M0(2131749947, null)));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            qhc qhcVar3 = new qhc() { // from class: ci9
                                @Override // qhc
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b7;
                                    int i22 = 0;
                                    ix5 ix5Var22 = ix5Var3;
                                    gi9 gi9Var3 = gi9Var2;
                                    fdc fdcVar = (fdc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) fdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (contains) {
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                            zh9Var22.p();
                                            ix5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) fdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (contains2) {
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                            zh9Var32.p();
                                            ix5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) fdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (contains3) {
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                            zh9Var4.p();
                                            ix5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ysb ysbVar3 = hi9Var.H0;
                            Context context4 = context;
                            m44 m44Var3 = new m44(context4, i3, 0, false, lhcVar3, qhcVar3, null, ysbVar3, (byte) 8);
                            m44Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            aub.s(imageView3, ctb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, uxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            gv3 gv3Var3 = new gv3(context4, hi9Var.H0);
                            gv3Var3.setTextSize(1, 16.0f);
                            gv3Var3.setInputType(573441);
                            gv3Var3.setRawInputType(573441);
                            aub.D(gv3Var3, ctb.A6, hi9Var.H0);
                            aub.l(gv3Var3, 30, ctb.G6, hi9Var.H0);
                            gv3Var3.setCursorSize(gl.M(19.0f));
                            gv3Var3.setCursorWidth(1.5f);
                            gv3Var3.setHint(ve6.M0(2131749948, null));
                            aub.X(gv3Var3, ctb.E8, hi9Var.H0);
                            gv3Var3.setBackground(null);
                            frameLayout3.addView(gv3Var3, uxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            gv3Var3.addTextChangedListener(new cz(strArr3, m44Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                ix5Var3.r(frameLayout3, uxe.o(-1, 44));
                                ix5Var3.k();
                            }
                            if (!zh9Var3.m.isEmpty()) {
                                ix5Var3.b(R.drawable.msg_select, ve6.M0(2131745390, null), new di9(gi9Var2, (byte) 2), false);
                            }
                            ix5Var3.q(m44Var3);
                            ix5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        getContext();
        s85 s85Var = new s85(3);
        s85Var.O = new nr1(this, (byte) 14);
        this.j1.setLayoutManager(s85Var);
        this.j1.setOnItemClickListener(new vc8((Object) this, (Object) gi9Var, (byte) 21));
        this.j1.setPadding(gl.M(8.0f) + this.s0, 0, gl.M(8.0f) + this.s0, 0);
        this.j1.setOnScrollListener(new vt7(this, (byte) 13));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        this.j1.setItemSelectorColorProvider(new ze8((byte) 20));
        hya hyaVar = new hya(context);
        this.V1 = hyaVar;
        int M = gl.M(20.0f);
        int M2 = gl.M(9.0f);
        hyaVar.h = M;
        hyaVar.n = M2;
        hyaVar.setRoundRadius(gl.M(22.0f));
        hyaVar.setFullRect(true);
        gl.l2(new km9(hyaVar, (byte) 8), 12.0f, 12, new ArrayList());
        hyaVar.setPivotY(0.0f);
        this.c.addView(hyaVar, uxe.e(-1, -2, 55));
        this.Z1.O(false);
        gi9Var.d = new ei9(this, b4);
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        vb vbVar = new vb(this, tb9Var, getContext(), this.a, new bn8(this, (byte) 10), this.H0, (byte) 3);
        this.Z1 = vbVar;
        return vbVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        String str = this.O1;
        return str != null ? str : ve6.M0(2131749709, null);
    }

    @Override // zy0
    public final void J0(float f) {
        float y = this.b.getY() + f;
        hya hyaVar = this.V1;
        float measuredHeight = y - hyaVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + gl.M(8.0f)) / hyaVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / gl.O(128.0f))));
        }
        hyaVar.setScaleX(l);
        hyaVar.setScaleY(l);
        hyaVar.setAlpha(gl.y1(l, 0.5f, 1.0f));
        hyaVar.setTranslationY(measuredHeight);
    }

    public final void T0() {
        int S;
        fdc G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            tb9 tb9Var = this.j1;
            if (i >= tb9Var.getChildCount()) {
                break;
            }
            View childAt = tb9Var.getChildAt(i);
            if ((childAt instanceof sm4) && (S = RecyclerView.S(childAt) - 1) >= 0 && (G = this.Z1.G(S)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        gi9 gi9Var = this.P1;
        if (z) {
            gi9Var.b.a();
        }
        if (z2) {
            gi9Var.c.o(false);
        }
    }
}
