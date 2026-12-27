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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ut9 extends e11 {
    public static final /* synthetic */ int i2 = 0;
    public final String R1;
    public final tt9 S1;
    public final HorizontalScrollView T1;
    public final at9 U1;
    public final at9 V1;
    public final at9 W1;
    public final at9 X1;
    public final pbb Y1;
    public boolean Z1;
    public v9b a2;
    public n9b b2;
    public y92 c2;
    public zq1 d2;
    public final HashSet e2;
    public boolean f2;
    public zb g2;
    public boolean h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut9(final Context context, String str, final tt9 tt9Var) {
        super(2, (bqd) null, context, false);
        final byte b = 2;
        final byte b2 = 0;
        this.e2 = new HashSet();
        this.D1 = an.M(12.0f);
        D();
        this.R1 = str;
        this.S1 = tt9Var;
        this.n1.setTitle(F0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(an.M(11.0f), an.M(6.0f), an.M(11.0f), an.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.T1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        at9 at9Var = new at9(context, this.K0);
        this.U1 = at9Var;
        at9Var.setSorting(tt9Var.d.r);
        linearLayout.addView(at9Var, hyg.t(-2, -2, 16, 0, 0, 6, 0));
        at9Var.setOnClickListener(new o59(this, tt9Var, (byte) 7));
        at9 at9Var2 = new at9(context, this.K0);
        this.V1 = at9Var2;
        at9Var2.setValue(oo6.M0(2131750267, null));
        linearLayout.addView(at9Var2, hyg.t(-2, -2, 16, 0, 0, 6, 0));
        at9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: st9
            public final /* synthetic */ ut9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                final tt9 tt9Var2 = tt9Var;
                ut9 ut9Var = this.b;
                switch (b3) {
                    case 0:
                        kt9 kt9Var = tt9Var2.d;
                        if (!kt9Var.h.isEmpty()) {
                            final w66 w66Var = new w66(ut9Var.c, ut9Var.K0, ut9Var.V1, false, true, false);
                            w66Var.t = false;
                            w66Var.q0 = true;
                            w66Var.d0(0.0f, an.M(-8.0f));
                            w66Var.i0 = true;
                            w66Var.p = new rq1(w66Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(kt9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: lt9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    tt9 tt9Var3 = tt9Var2;
                                    switch (b5) {
                                        case 0:
                                            Integer num = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = ut9Var.a;
                            Context context2 = context;
                            x94 x94Var = new x94(context2, i, 0, false, new xfe() { // from class: mt9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    ArrayList arrayList2 = arrayList;
                                    tt9 tt9Var3 = tt9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            kt9 kt9Var2 = tt9Var3.d;
                                            boolean isEmpty = kt9Var2.l.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = kt9Var2.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || dd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kt9Var2.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dt9.b;
                                                    zae M = zae.M(dt9.class);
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
                                                String M0 = oo6.M0(2131749876, null);
                                                int i5 = ys9.b;
                                                zae M2 = zae.M(ys9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            kt9 kt9Var3 = tt9Var3.d;
                                            boolean isEmpty2 = kt9Var3.m.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList2.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = kt9Var3.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || dd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kt9Var3.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vs9.b;
                                                    zae M3 = zae.M(vs9.class);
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
                                                String M02 = oo6.M0(2131749882, null);
                                                int i8 = ys9.b;
                                                zae M4 = zae.M(ys9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            kt9 kt9Var4 = tt9Var3.d;
                                            boolean isEmpty3 = kt9Var4.n.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList2.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = kt9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || dd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) kt9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = gt9.b;
                                                    zae M5 = zae.M(gt9.class);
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
                                                String M03 = oo6.M0(2131749874, null);
                                                int i11 = ys9.b;
                                                zae M6 = zae.M(ys9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new cge() { // from class: nt9
                                @Override // cge
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b5 = b4;
                                    int i3 = 0;
                                    w66 w66Var2 = w66Var;
                                    tt9 tt9Var3 = tt9Var2;
                                    zae zaeVar = (zae) obj;
                                    switch (b5) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zaeVar.H).document.id;
                                            boolean contains = tt9Var3.d.l.contains(Long.valueOf(j));
                                            kt9 kt9Var2 = tt9Var3.d;
                                            if (contains) {
                                                kt9Var2.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = kt9Var2.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = kt9Var2.h;
                                                    int size = arrayList2.size();
                                                    while (i3 < size) {
                                                        Object obj3 = arrayList2.get(i3);
                                                        i3++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            kt9Var2.r();
                                            w66Var2.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) zaeVar.H).backdrop_id;
                                            boolean contains2 = tt9Var3.d.m.contains(Integer.valueOf(i4));
                                            kt9 kt9Var3 = tt9Var3.d;
                                            if (contains2) {
                                                kt9Var3.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = kt9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = kt9Var3.i;
                                                    int size2 = arrayList3.size();
                                                    while (i3 < size2) {
                                                        Object obj4 = arrayList3.get(i3);
                                                        i3++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            kt9Var3.r();
                                            w66Var2.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zaeVar.H).document.id;
                                            boolean contains3 = tt9Var3.d.n.contains(Long.valueOf(j3));
                                            kt9 kt9Var4 = tt9Var3.d;
                                            if (contains3) {
                                                kt9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = kt9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = kt9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i3 < size3) {
                                                        Object obj5 = arrayList4.get(i3);
                                                        i3++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            kt9Var4.r();
                                            w66Var2.v();
                                            break;
                                    }
                                }
                            }, null, ut9Var.K0, (byte) 1);
                            x94Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            hrd.s(imageView, fqd.z8, ut9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, hyg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            n04 n04Var = new n04(context2, ut9Var.K0);
                            n04Var.setTextSize(1, 16.0f);
                            n04Var.setInputType(573441);
                            n04Var.setRawInputType(573441);
                            hrd.D(n04Var, fqd.u6, ut9Var.K0);
                            hrd.l(n04Var, 30, fqd.A6, ut9Var.K0);
                            n04Var.setCursorSize(an.M(19.0f));
                            n04Var.setCursorWidth(1.5f);
                            n04Var.setHint(oo6.M0(2131749875, null));
                            hrd.X(n04Var, fqd.y8, ut9Var.K0);
                            n04Var.setBackground(null);
                            frameLayout.addView(n04Var, hyg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            n04Var.addTextChangedListener(new f10(strArr, x94Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                w66Var.r(frameLayout, hyg.o(-1, 44));
                                w66Var.k();
                            }
                            if (!kt9Var.l.isEmpty()) {
                                w66Var.b(R.drawable.msg_select, oo6.M0(2131745226, null), new ot9(tt9Var2, (byte) 0), false);
                            }
                            w66Var.q(x94Var);
                            w66Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        kt9 kt9Var2 = tt9Var2.d;
                        if (!kt9Var2.i.isEmpty()) {
                            final w66 w66Var2 = new w66(ut9Var.c, ut9Var.K0, ut9Var.W1, false, true, false);
                            w66Var2.t = false;
                            w66Var2.q0 = true;
                            w66Var2.d0(0.0f, an.M(-8.0f));
                            w66Var2.i0 = true;
                            w66Var2.p = new rq1(w66Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(kt9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: lt9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    tt9 tt9Var3 = tt9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = ut9Var.a;
                            Context context3 = context;
                            x94 x94Var2 = new x94(context3, i3, 0, false, new xfe() { // from class: mt9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    tt9 tt9Var3 = tt9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            kt9 kt9Var22 = tt9Var3.d;
                                            boolean isEmpty = kt9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = kt9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || dd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kt9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dt9.b;
                                                    zae M = zae.M(dt9.class);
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
                                                String M0 = oo6.M0(2131749876, null);
                                                int i5 = ys9.b;
                                                zae M2 = zae.M(ys9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            kt9 kt9Var3 = tt9Var3.d;
                                            boolean isEmpty2 = kt9Var3.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = kt9Var3.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || dd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kt9Var3.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vs9.b;
                                                    zae M3 = zae.M(vs9.class);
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
                                                String M02 = oo6.M0(2131749882, null);
                                                int i8 = ys9.b;
                                                zae M4 = zae.M(ys9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            kt9 kt9Var4 = tt9Var3.d;
                                            boolean isEmpty3 = kt9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = kt9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || dd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) kt9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = gt9.b;
                                                    zae M5 = zae.M(gt9.class);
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
                                                String M03 = oo6.M0(2131749874, null);
                                                int i11 = ys9.b;
                                                zae M6 = zae.M(ys9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new cge() { // from class: nt9
                                @Override // cge
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i32 = 0;
                                    w66 w66Var22 = w66Var2;
                                    tt9 tt9Var3 = tt9Var2;
                                    zae zaeVar = (zae) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zaeVar.H).document.id;
                                            boolean contains = tt9Var3.d.l.contains(Long.valueOf(j));
                                            kt9 kt9Var22 = tt9Var3.d;
                                            if (contains) {
                                                kt9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = kt9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = kt9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            kt9Var22.r();
                                            w66Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) zaeVar.H).backdrop_id;
                                            boolean contains2 = tt9Var3.d.m.contains(Integer.valueOf(i4));
                                            kt9 kt9Var3 = tt9Var3.d;
                                            if (contains2) {
                                                kt9Var3.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = kt9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = kt9Var3.i;
                                                    int size2 = arrayList3.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList3.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            kt9Var3.r();
                                            w66Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zaeVar.H).document.id;
                                            boolean contains3 = tt9Var3.d.n.contains(Long.valueOf(j3));
                                            kt9 kt9Var4 = tt9Var3.d;
                                            if (contains3) {
                                                kt9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = kt9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = kt9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            kt9Var4.r();
                                            w66Var22.v();
                                            break;
                                    }
                                }
                            }, null, ut9Var.K0, (byte) 2);
                            x94Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            hrd.s(imageView2, fqd.z8, ut9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, hyg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            n04 n04Var2 = new n04(context3, ut9Var.K0);
                            n04Var2.setTextSize(1, 16.0f);
                            n04Var2.setInputType(573441);
                            n04Var2.setRawInputType(573441);
                            hrd.D(n04Var2, fqd.u6, ut9Var.K0);
                            hrd.l(n04Var2, 30, fqd.A6, ut9Var.K0);
                            n04Var2.setCursorSize(an.M(19.0f));
                            n04Var2.setCursorWidth(1.5f);
                            n04Var2.setHint(oo6.M0(2131749875, null));
                            hrd.X(n04Var2, fqd.y8, ut9Var.K0);
                            n04Var2.setBackground(null);
                            frameLayout2.addView(n04Var2, hyg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            n04Var2.addTextChangedListener(new f10(strArr2, x94Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                w66Var2.r(frameLayout2, hyg.o(-1, 44));
                                w66Var2.k();
                            }
                            if (!kt9Var2.m.isEmpty()) {
                                w66Var2.b(R.drawable.msg_select, oo6.M0(2131745226, null), new ot9(tt9Var2, (byte) 1), false);
                            }
                            w66Var2.q(x94Var2);
                            w66Var2.c0();
                            break;
                        }
                        break;
                    default:
                        kt9 kt9Var3 = tt9Var2.d;
                        if (!kt9Var3.j.isEmpty()) {
                            final w66 w66Var3 = new w66(ut9Var.c, ut9Var.K0, ut9Var.X1, false, true, false);
                            w66Var3.t = false;
                            w66Var3.q0 = true;
                            w66Var3.d0(0.0f, an.M(-8.0f));
                            w66Var3.i0 = true;
                            w66Var3.p = new rq1(w66Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(kt9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: lt9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    tt9 tt9Var3 = tt9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            x94 x94Var3 = new x94(context4, ut9Var.a, 0, false, new xfe() { // from class: mt9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    tt9 tt9Var3 = tt9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            kt9 kt9Var22 = tt9Var3.d;
                                            boolean isEmpty = kt9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = kt9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || dd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kt9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dt9.b;
                                                    zae M = zae.M(dt9.class);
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
                                                String M0 = oo6.M0(2131749876, null);
                                                int i5 = ys9.b;
                                                zae M2 = zae.M(ys9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            kt9 kt9Var32 = tt9Var3.d;
                                            boolean isEmpty2 = kt9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = kt9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || dd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kt9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vs9.b;
                                                    zae M3 = zae.M(vs9.class);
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
                                                String M02 = oo6.M0(2131749882, null);
                                                int i8 = ys9.b;
                                                zae M4 = zae.M(ys9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            kt9 kt9Var4 = tt9Var3.d;
                                            boolean isEmpty3 = kt9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = kt9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || dd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) kt9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = gt9.b;
                                                    zae M5 = zae.M(gt9.class);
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
                                                String M03 = oo6.M0(2131749874, null);
                                                int i11 = ys9.b;
                                                zae M6 = zae.M(ys9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new cge() { // from class: nt9
                                @Override // cge
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i32 = 0;
                                    w66 w66Var22 = w66Var3;
                                    tt9 tt9Var3 = tt9Var2;
                                    zae zaeVar = (zae) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zaeVar.H).document.id;
                                            boolean contains = tt9Var3.d.l.contains(Long.valueOf(j));
                                            kt9 kt9Var22 = tt9Var3.d;
                                            if (contains) {
                                                kt9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = kt9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = kt9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            kt9Var22.r();
                                            w66Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) zaeVar.H).backdrop_id;
                                            boolean contains2 = tt9Var3.d.m.contains(Integer.valueOf(i4));
                                            kt9 kt9Var32 = tt9Var3.d;
                                            if (contains2) {
                                                kt9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = kt9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = kt9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            kt9Var32.r();
                                            w66Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zaeVar.H).document.id;
                                            boolean contains3 = tt9Var3.d.n.contains(Long.valueOf(j3));
                                            kt9 kt9Var4 = tt9Var3.d;
                                            if (contains3) {
                                                kt9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = kt9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = kt9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            kt9Var4.r();
                                            w66Var22.v();
                                            break;
                                    }
                                }
                            }, null, ut9Var.K0, (byte) 3);
                            x94Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            hrd.s(imageView3, fqd.z8, ut9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, hyg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            n04 n04Var3 = new n04(context4, ut9Var.K0);
                            n04Var3.setTextSize(1, 16.0f);
                            n04Var3.setInputType(573441);
                            n04Var3.setRawInputType(573441);
                            hrd.D(n04Var3, fqd.u6, ut9Var.K0);
                            hrd.l(n04Var3, 30, fqd.A6, ut9Var.K0);
                            n04Var3.setCursorSize(an.M(19.0f));
                            n04Var3.setCursorWidth(1.5f);
                            n04Var3.setHint(oo6.M0(2131749875, null));
                            hrd.X(n04Var3, fqd.y8, ut9Var.K0);
                            n04Var3.setBackground(null);
                            frameLayout3.addView(n04Var3, hyg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            n04Var3.addTextChangedListener(new f10(strArr3, x94Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                w66Var3.r(frameLayout3, hyg.o(-1, 44));
                                w66Var3.k();
                            }
                            if (!kt9Var3.n.isEmpty()) {
                                w66Var3.b(R.drawable.msg_select, oo6.M0(2131745226, null), new ot9(tt9Var2, (byte) 2), false);
                            }
                            w66Var3.q(x94Var3);
                            w66Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        at9 at9Var3 = new at9(context, this.K0);
        this.W1 = at9Var3;
        at9Var3.setValue(oo6.M0(2131750268, null));
        linearLayout.addView(at9Var3, hyg.t(-2, -2, 16, 0, 0, 6, 0));
        final byte b3 = 1;
        at9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: st9
            public final /* synthetic */ ut9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                final tt9 tt9Var2 = tt9Var;
                ut9 ut9Var = this.b;
                switch (b32) {
                    case 0:
                        kt9 kt9Var = tt9Var2.d;
                        if (!kt9Var.h.isEmpty()) {
                            final w66 w66Var = new w66(ut9Var.c, ut9Var.K0, ut9Var.V1, false, true, false);
                            w66Var.t = false;
                            w66Var.q0 = true;
                            w66Var.d0(0.0f, an.M(-8.0f));
                            w66Var.i0 = true;
                            w66Var.p = new rq1(w66Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(kt9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: lt9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    tt9 tt9Var3 = tt9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = ut9Var.a;
                            Context context2 = context;
                            x94 x94Var = new x94(context2, i, 0, false, new xfe() { // from class: mt9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    tt9 tt9Var3 = tt9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            kt9 kt9Var22 = tt9Var3.d;
                                            boolean isEmpty = kt9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = kt9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || dd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kt9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dt9.b;
                                                    zae M = zae.M(dt9.class);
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
                                                String M0 = oo6.M0(2131749876, null);
                                                int i5 = ys9.b;
                                                zae M2 = zae.M(ys9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            kt9 kt9Var32 = tt9Var3.d;
                                            boolean isEmpty2 = kt9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = kt9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || dd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kt9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vs9.b;
                                                    zae M3 = zae.M(vs9.class);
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
                                                String M02 = oo6.M0(2131749882, null);
                                                int i8 = ys9.b;
                                                zae M4 = zae.M(ys9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            kt9 kt9Var4 = tt9Var3.d;
                                            boolean isEmpty3 = kt9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = kt9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || dd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) kt9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = gt9.b;
                                                    zae M5 = zae.M(gt9.class);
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
                                                String M03 = oo6.M0(2131749874, null);
                                                int i11 = ys9.b;
                                                zae M6 = zae.M(ys9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new cge() { // from class: nt9
                                @Override // cge
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    int i32 = 0;
                                    w66 w66Var22 = w66Var;
                                    tt9 tt9Var3 = tt9Var2;
                                    zae zaeVar = (zae) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zaeVar.H).document.id;
                                            boolean contains = tt9Var3.d.l.contains(Long.valueOf(j));
                                            kt9 kt9Var22 = tt9Var3.d;
                                            if (contains) {
                                                kt9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = kt9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = kt9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            kt9Var22.r();
                                            w66Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) zaeVar.H).backdrop_id;
                                            boolean contains2 = tt9Var3.d.m.contains(Integer.valueOf(i4));
                                            kt9 kt9Var32 = tt9Var3.d;
                                            if (contains2) {
                                                kt9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = kt9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = kt9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            kt9Var32.r();
                                            w66Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zaeVar.H).document.id;
                                            boolean contains3 = tt9Var3.d.n.contains(Long.valueOf(j3));
                                            kt9 kt9Var4 = tt9Var3.d;
                                            if (contains3) {
                                                kt9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = kt9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = kt9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            kt9Var4.r();
                                            w66Var22.v();
                                            break;
                                    }
                                }
                            }, null, ut9Var.K0, (byte) 1);
                            x94Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            hrd.s(imageView, fqd.z8, ut9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, hyg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            n04 n04Var = new n04(context2, ut9Var.K0);
                            n04Var.setTextSize(1, 16.0f);
                            n04Var.setInputType(573441);
                            n04Var.setRawInputType(573441);
                            hrd.D(n04Var, fqd.u6, ut9Var.K0);
                            hrd.l(n04Var, 30, fqd.A6, ut9Var.K0);
                            n04Var.setCursorSize(an.M(19.0f));
                            n04Var.setCursorWidth(1.5f);
                            n04Var.setHint(oo6.M0(2131749875, null));
                            hrd.X(n04Var, fqd.y8, ut9Var.K0);
                            n04Var.setBackground(null);
                            frameLayout.addView(n04Var, hyg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            n04Var.addTextChangedListener(new f10(strArr, x94Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                w66Var.r(frameLayout, hyg.o(-1, 44));
                                w66Var.k();
                            }
                            if (!kt9Var.l.isEmpty()) {
                                w66Var.b(R.drawable.msg_select, oo6.M0(2131745226, null), new ot9(tt9Var2, (byte) 0), false);
                            }
                            w66Var.q(x94Var);
                            w66Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        kt9 kt9Var2 = tt9Var2.d;
                        if (!kt9Var2.i.isEmpty()) {
                            final w66 w66Var2 = new w66(ut9Var.c, ut9Var.K0, ut9Var.W1, false, true, false);
                            w66Var2.t = false;
                            w66Var2.q0 = true;
                            w66Var2.d0(0.0f, an.M(-8.0f));
                            w66Var2.i0 = true;
                            w66Var2.p = new rq1(w66Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(kt9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: lt9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    tt9 tt9Var3 = tt9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = ut9Var.a;
                            Context context3 = context;
                            x94 x94Var2 = new x94(context3, i3, 0, false, new xfe() { // from class: mt9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    tt9 tt9Var3 = tt9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            kt9 kt9Var22 = tt9Var3.d;
                                            boolean isEmpty = kt9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = kt9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || dd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kt9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dt9.b;
                                                    zae M = zae.M(dt9.class);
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
                                                String M0 = oo6.M0(2131749876, null);
                                                int i5 = ys9.b;
                                                zae M2 = zae.M(ys9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            kt9 kt9Var32 = tt9Var3.d;
                                            boolean isEmpty2 = kt9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = kt9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || dd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kt9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vs9.b;
                                                    zae M3 = zae.M(vs9.class);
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
                                                String M02 = oo6.M0(2131749882, null);
                                                int i8 = ys9.b;
                                                zae M4 = zae.M(ys9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            kt9 kt9Var4 = tt9Var3.d;
                                            boolean isEmpty3 = kt9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = kt9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || dd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) kt9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = gt9.b;
                                                    zae M5 = zae.M(gt9.class);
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
                                                String M03 = oo6.M0(2131749874, null);
                                                int i11 = ys9.b;
                                                zae M6 = zae.M(ys9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new cge() { // from class: nt9
                                @Override // cge
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i32 = 0;
                                    w66 w66Var22 = w66Var2;
                                    tt9 tt9Var3 = tt9Var2;
                                    zae zaeVar = (zae) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zaeVar.H).document.id;
                                            boolean contains = tt9Var3.d.l.contains(Long.valueOf(j));
                                            kt9 kt9Var22 = tt9Var3.d;
                                            if (contains) {
                                                kt9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = kt9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = kt9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            kt9Var22.r();
                                            w66Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) zaeVar.H).backdrop_id;
                                            boolean contains2 = tt9Var3.d.m.contains(Integer.valueOf(i4));
                                            kt9 kt9Var32 = tt9Var3.d;
                                            if (contains2) {
                                                kt9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = kt9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = kt9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            kt9Var32.r();
                                            w66Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zaeVar.H).document.id;
                                            boolean contains3 = tt9Var3.d.n.contains(Long.valueOf(j3));
                                            kt9 kt9Var4 = tt9Var3.d;
                                            if (contains3) {
                                                kt9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = kt9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = kt9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            kt9Var4.r();
                                            w66Var22.v();
                                            break;
                                    }
                                }
                            }, null, ut9Var.K0, (byte) 2);
                            x94Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            hrd.s(imageView2, fqd.z8, ut9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, hyg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            n04 n04Var2 = new n04(context3, ut9Var.K0);
                            n04Var2.setTextSize(1, 16.0f);
                            n04Var2.setInputType(573441);
                            n04Var2.setRawInputType(573441);
                            hrd.D(n04Var2, fqd.u6, ut9Var.K0);
                            hrd.l(n04Var2, 30, fqd.A6, ut9Var.K0);
                            n04Var2.setCursorSize(an.M(19.0f));
                            n04Var2.setCursorWidth(1.5f);
                            n04Var2.setHint(oo6.M0(2131749875, null));
                            hrd.X(n04Var2, fqd.y8, ut9Var.K0);
                            n04Var2.setBackground(null);
                            frameLayout2.addView(n04Var2, hyg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            n04Var2.addTextChangedListener(new f10(strArr2, x94Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                w66Var2.r(frameLayout2, hyg.o(-1, 44));
                                w66Var2.k();
                            }
                            if (!kt9Var2.m.isEmpty()) {
                                w66Var2.b(R.drawable.msg_select, oo6.M0(2131745226, null), new ot9(tt9Var2, (byte) 1), false);
                            }
                            w66Var2.q(x94Var2);
                            w66Var2.c0();
                            break;
                        }
                        break;
                    default:
                        kt9 kt9Var3 = tt9Var2.d;
                        if (!kt9Var3.j.isEmpty()) {
                            final w66 w66Var3 = new w66(ut9Var.c, ut9Var.K0, ut9Var.X1, false, true, false);
                            w66Var3.t = false;
                            w66Var3.q0 = true;
                            w66Var3.d0(0.0f, an.M(-8.0f));
                            w66Var3.i0 = true;
                            w66Var3.p = new rq1(w66Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(kt9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: lt9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    tt9 tt9Var3 = tt9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            x94 x94Var3 = new x94(context4, ut9Var.a, 0, false, new xfe() { // from class: mt9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    tt9 tt9Var3 = tt9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            kt9 kt9Var22 = tt9Var3.d;
                                            boolean isEmpty = kt9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = kt9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || dd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kt9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dt9.b;
                                                    zae M = zae.M(dt9.class);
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
                                                String M0 = oo6.M0(2131749876, null);
                                                int i5 = ys9.b;
                                                zae M2 = zae.M(ys9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            kt9 kt9Var32 = tt9Var3.d;
                                            boolean isEmpty2 = kt9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = kt9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || dd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kt9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vs9.b;
                                                    zae M3 = zae.M(vs9.class);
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
                                                String M02 = oo6.M0(2131749882, null);
                                                int i8 = ys9.b;
                                                zae M4 = zae.M(ys9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            kt9 kt9Var4 = tt9Var3.d;
                                            boolean isEmpty3 = kt9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = kt9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || dd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) kt9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = gt9.b;
                                                    zae M5 = zae.M(gt9.class);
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
                                                String M03 = oo6.M0(2131749874, null);
                                                int i11 = ys9.b;
                                                zae M6 = zae.M(ys9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new cge() { // from class: nt9
                                @Override // cge
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i32 = 0;
                                    w66 w66Var22 = w66Var3;
                                    tt9 tt9Var3 = tt9Var2;
                                    zae zaeVar = (zae) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zaeVar.H).document.id;
                                            boolean contains = tt9Var3.d.l.contains(Long.valueOf(j));
                                            kt9 kt9Var22 = tt9Var3.d;
                                            if (contains) {
                                                kt9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = kt9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = kt9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            kt9Var22.r();
                                            w66Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) zaeVar.H).backdrop_id;
                                            boolean contains2 = tt9Var3.d.m.contains(Integer.valueOf(i4));
                                            kt9 kt9Var32 = tt9Var3.d;
                                            if (contains2) {
                                                kt9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = kt9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = kt9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            kt9Var32.r();
                                            w66Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zaeVar.H).document.id;
                                            boolean contains3 = tt9Var3.d.n.contains(Long.valueOf(j3));
                                            kt9 kt9Var4 = tt9Var3.d;
                                            if (contains3) {
                                                kt9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = kt9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = kt9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            kt9Var4.r();
                                            w66Var22.v();
                                            break;
                                    }
                                }
                            }, null, ut9Var.K0, (byte) 3);
                            x94Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            hrd.s(imageView3, fqd.z8, ut9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, hyg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            n04 n04Var3 = new n04(context4, ut9Var.K0);
                            n04Var3.setTextSize(1, 16.0f);
                            n04Var3.setInputType(573441);
                            n04Var3.setRawInputType(573441);
                            hrd.D(n04Var3, fqd.u6, ut9Var.K0);
                            hrd.l(n04Var3, 30, fqd.A6, ut9Var.K0);
                            n04Var3.setCursorSize(an.M(19.0f));
                            n04Var3.setCursorWidth(1.5f);
                            n04Var3.setHint(oo6.M0(2131749875, null));
                            hrd.X(n04Var3, fqd.y8, ut9Var.K0);
                            n04Var3.setBackground(null);
                            frameLayout3.addView(n04Var3, hyg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            n04Var3.addTextChangedListener(new f10(strArr3, x94Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                w66Var3.r(frameLayout3, hyg.o(-1, 44));
                                w66Var3.k();
                            }
                            if (!kt9Var3.n.isEmpty()) {
                                w66Var3.b(R.drawable.msg_select, oo6.M0(2131745226, null), new ot9(tt9Var2, (byte) 2), false);
                            }
                            w66Var3.q(x94Var3);
                            w66Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        at9 at9Var4 = new at9(context, this.K0);
        this.X1 = at9Var4;
        at9Var4.setValue(oo6.M0(2131750260, null));
        linearLayout.addView(at9Var4, hyg.t(-2, -2, 16, 0, 0, 0, 0));
        at9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: st9
            public final /* synthetic */ ut9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                final tt9 tt9Var2 = tt9Var;
                ut9 ut9Var = this.b;
                switch (b32) {
                    case 0:
                        kt9 kt9Var = tt9Var2.d;
                        if (!kt9Var.h.isEmpty()) {
                            final w66 w66Var = new w66(ut9Var.c, ut9Var.K0, ut9Var.V1, false, true, false);
                            w66Var.t = false;
                            w66Var.q0 = true;
                            w66Var.d0(0.0f, an.M(-8.0f));
                            w66Var.i0 = true;
                            w66Var.p = new rq1(w66Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(kt9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: lt9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    tt9 tt9Var3 = tt9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = ut9Var.a;
                            Context context2 = context;
                            x94 x94Var = new x94(context2, i, 0, false, new xfe() { // from class: mt9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    tt9 tt9Var3 = tt9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            kt9 kt9Var22 = tt9Var3.d;
                                            boolean isEmpty = kt9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = kt9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || dd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kt9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dt9.b;
                                                    zae M = zae.M(dt9.class);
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
                                                String M0 = oo6.M0(2131749876, null);
                                                int i5 = ys9.b;
                                                zae M2 = zae.M(ys9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            kt9 kt9Var32 = tt9Var3.d;
                                            boolean isEmpty2 = kt9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = kt9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || dd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kt9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vs9.b;
                                                    zae M3 = zae.M(vs9.class);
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
                                                String M02 = oo6.M0(2131749882, null);
                                                int i8 = ys9.b;
                                                zae M4 = zae.M(ys9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            kt9 kt9Var4 = tt9Var3.d;
                                            boolean isEmpty3 = kt9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = kt9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || dd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) kt9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = gt9.b;
                                                    zae M5 = zae.M(gt9.class);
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
                                                String M03 = oo6.M0(2131749874, null);
                                                int i11 = ys9.b;
                                                zae M6 = zae.M(ys9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new cge() { // from class: nt9
                                @Override // cge
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    int i32 = 0;
                                    w66 w66Var22 = w66Var;
                                    tt9 tt9Var3 = tt9Var2;
                                    zae zaeVar = (zae) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zaeVar.H).document.id;
                                            boolean contains = tt9Var3.d.l.contains(Long.valueOf(j));
                                            kt9 kt9Var22 = tt9Var3.d;
                                            if (contains) {
                                                kt9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = kt9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = kt9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            kt9Var22.r();
                                            w66Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) zaeVar.H).backdrop_id;
                                            boolean contains2 = tt9Var3.d.m.contains(Integer.valueOf(i4));
                                            kt9 kt9Var32 = tt9Var3.d;
                                            if (contains2) {
                                                kt9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = kt9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = kt9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            kt9Var32.r();
                                            w66Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zaeVar.H).document.id;
                                            boolean contains3 = tt9Var3.d.n.contains(Long.valueOf(j3));
                                            kt9 kt9Var4 = tt9Var3.d;
                                            if (contains3) {
                                                kt9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = kt9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = kt9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            kt9Var4.r();
                                            w66Var22.v();
                                            break;
                                    }
                                }
                            }, null, ut9Var.K0, (byte) 1);
                            x94Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            hrd.s(imageView, fqd.z8, ut9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, hyg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            n04 n04Var = new n04(context2, ut9Var.K0);
                            n04Var.setTextSize(1, 16.0f);
                            n04Var.setInputType(573441);
                            n04Var.setRawInputType(573441);
                            hrd.D(n04Var, fqd.u6, ut9Var.K0);
                            hrd.l(n04Var, 30, fqd.A6, ut9Var.K0);
                            n04Var.setCursorSize(an.M(19.0f));
                            n04Var.setCursorWidth(1.5f);
                            n04Var.setHint(oo6.M0(2131749875, null));
                            hrd.X(n04Var, fqd.y8, ut9Var.K0);
                            n04Var.setBackground(null);
                            frameLayout.addView(n04Var, hyg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            n04Var.addTextChangedListener(new f10(strArr, x94Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                w66Var.r(frameLayout, hyg.o(-1, 44));
                                w66Var.k();
                            }
                            if (!kt9Var.l.isEmpty()) {
                                w66Var.b(R.drawable.msg_select, oo6.M0(2131745226, null), new ot9(tt9Var2, (byte) 0), false);
                            }
                            w66Var.q(x94Var);
                            w66Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        kt9 kt9Var2 = tt9Var2.d;
                        if (!kt9Var2.i.isEmpty()) {
                            final w66 w66Var2 = new w66(ut9Var.c, ut9Var.K0, ut9Var.W1, false, true, false);
                            w66Var2.t = false;
                            w66Var2.q0 = true;
                            w66Var2.d0(0.0f, an.M(-8.0f));
                            w66Var2.i0 = true;
                            w66Var2.p = new rq1(w66Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(kt9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: lt9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    tt9 tt9Var3 = tt9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = ut9Var.a;
                            Context context3 = context;
                            x94 x94Var2 = new x94(context3, i3, 0, false, new xfe() { // from class: mt9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    tt9 tt9Var3 = tt9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            kt9 kt9Var22 = tt9Var3.d;
                                            boolean isEmpty = kt9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = kt9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || dd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kt9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dt9.b;
                                                    zae M = zae.M(dt9.class);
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
                                                String M0 = oo6.M0(2131749876, null);
                                                int i5 = ys9.b;
                                                zae M2 = zae.M(ys9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            kt9 kt9Var32 = tt9Var3.d;
                                            boolean isEmpty2 = kt9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = kt9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || dd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kt9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vs9.b;
                                                    zae M3 = zae.M(vs9.class);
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
                                                String M02 = oo6.M0(2131749882, null);
                                                int i8 = ys9.b;
                                                zae M4 = zae.M(ys9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            kt9 kt9Var4 = tt9Var3.d;
                                            boolean isEmpty3 = kt9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = kt9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || dd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) kt9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = gt9.b;
                                                    zae M5 = zae.M(gt9.class);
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
                                                String M03 = oo6.M0(2131749874, null);
                                                int i11 = ys9.b;
                                                zae M6 = zae.M(ys9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new cge() { // from class: nt9
                                @Override // cge
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i32 = 0;
                                    w66 w66Var22 = w66Var2;
                                    tt9 tt9Var3 = tt9Var2;
                                    zae zaeVar = (zae) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zaeVar.H).document.id;
                                            boolean contains = tt9Var3.d.l.contains(Long.valueOf(j));
                                            kt9 kt9Var22 = tt9Var3.d;
                                            if (contains) {
                                                kt9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = kt9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = kt9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            kt9Var22.r();
                                            w66Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) zaeVar.H).backdrop_id;
                                            boolean contains2 = tt9Var3.d.m.contains(Integer.valueOf(i4));
                                            kt9 kt9Var32 = tt9Var3.d;
                                            if (contains2) {
                                                kt9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = kt9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = kt9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            kt9Var32.r();
                                            w66Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zaeVar.H).document.id;
                                            boolean contains3 = tt9Var3.d.n.contains(Long.valueOf(j3));
                                            kt9 kt9Var4 = tt9Var3.d;
                                            if (contains3) {
                                                kt9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = kt9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = kt9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            kt9Var4.r();
                                            w66Var22.v();
                                            break;
                                    }
                                }
                            }, null, ut9Var.K0, (byte) 2);
                            x94Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            hrd.s(imageView2, fqd.z8, ut9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, hyg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            n04 n04Var2 = new n04(context3, ut9Var.K0);
                            n04Var2.setTextSize(1, 16.0f);
                            n04Var2.setInputType(573441);
                            n04Var2.setRawInputType(573441);
                            hrd.D(n04Var2, fqd.u6, ut9Var.K0);
                            hrd.l(n04Var2, 30, fqd.A6, ut9Var.K0);
                            n04Var2.setCursorSize(an.M(19.0f));
                            n04Var2.setCursorWidth(1.5f);
                            n04Var2.setHint(oo6.M0(2131749875, null));
                            hrd.X(n04Var2, fqd.y8, ut9Var.K0);
                            n04Var2.setBackground(null);
                            frameLayout2.addView(n04Var2, hyg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            n04Var2.addTextChangedListener(new f10(strArr2, x94Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                w66Var2.r(frameLayout2, hyg.o(-1, 44));
                                w66Var2.k();
                            }
                            if (!kt9Var2.m.isEmpty()) {
                                w66Var2.b(R.drawable.msg_select, oo6.M0(2131745226, null), new ot9(tt9Var2, (byte) 1), false);
                            }
                            w66Var2.q(x94Var2);
                            w66Var2.c0();
                            break;
                        }
                        break;
                    default:
                        kt9 kt9Var3 = tt9Var2.d;
                        if (!kt9Var3.j.isEmpty()) {
                            final w66 w66Var3 = new w66(ut9Var.c, ut9Var.K0, ut9Var.X1, false, true, false);
                            w66Var3.t = false;
                            w66Var3.q0 = true;
                            w66Var3.d0(0.0f, an.M(-8.0f));
                            w66Var3.i0 = true;
                            w66Var3.p = new rq1(w66Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(kt9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: lt9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    tt9 tt9Var3 = tt9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) tt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) tt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) tt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            x94 x94Var3 = new x94(context4, ut9Var.a, 0, false, new xfe() { // from class: mt9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // xfe
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    tt9 tt9Var3 = tt9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            kt9 kt9Var22 = tt9Var3.d;
                                            boolean isEmpty = kt9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = kt9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || dd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kt9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dt9.b;
                                                    zae M = zae.M(dt9.class);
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
                                                String M0 = oo6.M0(2131749876, null);
                                                int i5 = ys9.b;
                                                zae M2 = zae.M(ys9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            kt9 kt9Var32 = tt9Var3.d;
                                            boolean isEmpty2 = kt9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = kt9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || dd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kt9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vs9.b;
                                                    zae M3 = zae.M(vs9.class);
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
                                                String M02 = oo6.M0(2131749882, null);
                                                int i8 = ys9.b;
                                                zae M4 = zae.M(ys9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            kt9 kt9Var4 = tt9Var3.d;
                                            boolean isEmpty3 = kt9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = kt9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || dd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) kt9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = gt9.b;
                                                    zae M5 = zae.M(gt9.class);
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
                                                String M03 = oo6.M0(2131749874, null);
                                                int i11 = ys9.b;
                                                zae M6 = zae.M(ys9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new cge() { // from class: nt9
                                @Override // cge
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i32 = 0;
                                    w66 w66Var22 = w66Var3;
                                    tt9 tt9Var3 = tt9Var2;
                                    zae zaeVar = (zae) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zaeVar.H).document.id;
                                            boolean contains = tt9Var3.d.l.contains(Long.valueOf(j));
                                            kt9 kt9Var22 = tt9Var3.d;
                                            if (contains) {
                                                kt9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = kt9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = kt9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            kt9Var22.r();
                                            w66Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) zaeVar.H).backdrop_id;
                                            boolean contains2 = tt9Var3.d.m.contains(Integer.valueOf(i4));
                                            kt9 kt9Var32 = tt9Var3.d;
                                            if (contains2) {
                                                kt9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = kt9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = kt9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            kt9Var32.r();
                                            w66Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zaeVar.H).document.id;
                                            boolean contains3 = tt9Var3.d.n.contains(Long.valueOf(j3));
                                            kt9 kt9Var4 = tt9Var3.d;
                                            if (contains3) {
                                                kt9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = kt9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = kt9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            kt9Var4.r();
                                            w66Var22.v();
                                            break;
                                    }
                                }
                            }, null, ut9Var.K0, (byte) 3);
                            x94Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            hrd.s(imageView3, fqd.z8, ut9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, hyg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            n04 n04Var3 = new n04(context4, ut9Var.K0);
                            n04Var3.setTextSize(1, 16.0f);
                            n04Var3.setInputType(573441);
                            n04Var3.setRawInputType(573441);
                            hrd.D(n04Var3, fqd.u6, ut9Var.K0);
                            hrd.l(n04Var3, 30, fqd.A6, ut9Var.K0);
                            n04Var3.setCursorSize(an.M(19.0f));
                            n04Var3.setCursorWidth(1.5f);
                            n04Var3.setHint(oo6.M0(2131749875, null));
                            hrd.X(n04Var3, fqd.y8, ut9Var.K0);
                            n04Var3.setBackground(null);
                            frameLayout3.addView(n04Var3, hyg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            n04Var3.addTextChangedListener(new f10(strArr3, x94Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                w66Var3.r(frameLayout3, hyg.o(-1, 44));
                                w66Var3.k();
                            }
                            if (!kt9Var3.n.isEmpty()) {
                                w66Var3.b(R.drawable.msg_select, oo6.M0(2131745226, null), new ot9(tt9Var2, (byte) 2), false);
                            }
                            w66Var3.q(x94Var3);
                            w66Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        getContext();
        ph5 ph5Var = new ph5(3);
        ph5Var.O = new rt0(this, (byte) 15);
        this.m1.setLayoutManager(ph5Var);
        this.m1.setOnItemClickListener(new hk8((Object) this, (Object) tt9Var, (byte) 25));
        this.m1.setPadding(an.M(8.0f) + this.v0, 0, an.M(8.0f) + this.v0, 0);
        this.m1.setOnScrollListener(new nj7(this, (byte) 16));
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.m1.setItemAnimator(kh3Var);
        this.m1.setItemSelectorColorProvider(new le8((byte) 29));
        pbb pbbVar = new pbb(context);
        this.Y1 = pbbVar;
        int M = an.M(20.0f);
        int M2 = an.M(9.0f);
        pbbVar.h = M;
        pbbVar.n = M2;
        pbbVar.setRoundRadius(an.M(22.0f));
        pbbVar.setFullRect(true);
        an.o2(new sw9(pbbVar, (byte) 12), 12.0f, 12, new ArrayList());
        pbbVar.setPivotY(0.0f);
        this.c.addView(pbbVar, hyg.e(-1, -2, 55));
        this.g2.O(false);
        tt9Var.h = new pt9(this, (byte) 1);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        zb zbVar = new zb(this, pn9Var, getContext(), this.a, new hy8(this, (byte) 11), this.K0, (byte) 3);
        this.g2 = zbVar;
        return zbVar;
    }

    @Override // e11
    public final CharSequence F0() {
        String str = this.R1;
        return str != null ? str : oo6.M0(2131749634, null);
    }

    @Override // e11
    public final void K0(float f) {
        float y = this.b.getY() + f;
        pbb pbbVar = this.Y1;
        float measuredHeight = y - pbbVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + an.M(8.0f)) / pbbVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / an.O(128.0f))));
        }
        pbbVar.setScaleX(l);
        pbbVar.setScaleY(l);
        pbbVar.setAlpha(an.B1(l, 0.5f, 1.0f));
        pbbVar.setTranslationY(measuredHeight);
    }

    public final void U0() {
        int U;
        zae G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            pn9 pn9Var = this.m1;
            if (i >= pn9Var.getChildCount()) {
                break;
            }
            View childAt = pn9Var.getChildAt(i);
            if ((childAt instanceof ht4) && (U = RecyclerView.U(childAt) - 1) >= 0 && (G = this.g2.G(U)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        tt9 tt9Var = this.S1;
        if (z) {
            tt9Var.c.a();
        }
        if (z2) {
            tt9Var.d.q(false);
        }
    }
}
