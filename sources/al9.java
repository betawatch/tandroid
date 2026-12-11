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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class al9 extends wz0 {
    public static final /* synthetic */ int b2 = 0;
    public final String O1;
    public final zk9 P1;
    public final HorizontalScrollView Q1;
    public final kk9 R1;
    public final kk9 S1;
    public final kk9 T1;
    public final kk9 U1;
    public final n1b V1;
    public g82 W1;
    public final HashSet X1;
    public boolean Y1;
    public yb Z1;
    public boolean a2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al9(final Context context, String str, final zk9 zk9Var) {
        super(2, (ewb) null, context, false);
        final byte b = 2;
        final byte b3 = 0;
        this.X1 = new HashSet();
        this.A1 = am.M(12.0f);
        F();
        this.O1 = str;
        this.P1 = zk9Var;
        this.k1.setTitle(E0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(am.M(11.0f), am.M(6.0f), am.M(11.0f), am.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.Q1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        kk9 kk9Var = new kk9(context, this.H0);
        this.R1 = kk9Var;
        kk9Var.setSorting(zk9Var.c.q);
        linearLayout.addView(kk9Var, b1f.t(-2, -2, 16, 0, 0, 6, 0));
        kk9Var.setOnClickListener(new gx8(this, zk9Var, (byte) 7));
        kk9 kk9Var2 = new kk9(context, this.H0);
        this.S1 = kk9Var2;
        kk9Var2.setValue(jh6.M0(2131750342, null));
        linearLayout.addView(kk9Var2, b1f.t(-2, -2, 16, 0, 0, 6, 0));
        kk9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: yk9
            public final /* synthetic */ al9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                final zk9 zk9Var2 = zk9Var;
                al9 al9Var = this.b;
                switch (b4) {
                    case 0:
                        sk9 sk9Var = zk9Var2.c;
                        if (!sk9Var.g.isEmpty()) {
                            final uz5 uz5Var = new uz5(al9Var.c, al9Var.H0, al9Var.S1, false, true, false);
                            uz5Var.t = false;
                            uz5Var.q0 = true;
                            uz5Var.d0(0.0f, am.M(-8.0f));
                            uz5Var.i0 = true;
                            uz5Var.p = new vo1(uz5Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(sk9Var.g);
                            final byte b5 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: tk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b6 = b5;
                                    zk9 zk9Var3 = zk9Var2;
                                    switch (b6) {
                                        case 0:
                                            Integer num = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = al9Var.a;
                            qkc qkcVar = new qkc() { // from class: uk9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b6 = b5;
                                    boolean z = false;
                                    ArrayList arrayList2 = arrayList;
                                    zk9 zk9Var3 = zk9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b6) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String L3 = am.L3(lowerCase);
                                            sk9 sk9Var2 = zk9Var3.c;
                                            boolean isEmpty = sk9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i2 = 0;
                                            while (i2 < size) {
                                                Object obj3 = arrayList2.get(i2);
                                                i2++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = sk9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || gp9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) sk9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = mk9.b;
                                                    ggc L = ggc.L(mk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z2);
                                                    arrayList3.add(L);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = jh6.M0(2131749951, null);
                                                int i4 = ik9.b;
                                                ggc L2 = ggc.L(ik9.class);
                                                L2.m = M0;
                                                arrayList3.add(L2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String L32 = am.L3(lowerCase2);
                                            sk9 sk9Var3 = zk9Var3.c;
                                            boolean isEmpty2 = sk9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList2.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = sk9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || gp9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) sk9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = fk9.b;
                                                    ggc L4 = ggc.L(fk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = jh6.M0(2131749957, null);
                                                int i7 = ik9.b;
                                                ggc L5 = ggc.L(ik9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String L33 = am.L3(lowerCase3);
                                            sk9 sk9Var4 = zk9Var3.c;
                                            boolean isEmpty3 = sk9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList2.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = sk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || gp9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) sk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = pk9.b;
                                                    ggc L6 = ggc.L(pk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = jh6.M0(2131749949, null);
                                                int i10 = ik9.b;
                                                ggc L7 = ggc.L(ik9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            vkc vkcVar = new vkc() { // from class: vk9
                                @Override // vkc
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b6 = b5;
                                    int i2 = 0;
                                    uz5 uz5Var2 = uz5Var;
                                    zk9 zk9Var3 = zk9Var2;
                                    ggc ggcVar = (ggc) obj;
                                    switch (b6) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ggcVar.H).document.id;
                                            boolean contains = zk9Var3.c.k.contains(Long.valueOf(j));
                                            sk9 sk9Var2 = zk9Var3.c;
                                            if (contains) {
                                                sk9Var2.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = sk9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = sk9Var2.g;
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
                                            sk9Var2.q();
                                            uz5Var2.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) ggcVar.H).backdrop_id;
                                            boolean contains2 = zk9Var3.c.l.contains(Integer.valueOf(i3));
                                            sk9 sk9Var3 = zk9Var3.c;
                                            if (contains2) {
                                                sk9Var3.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = sk9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = sk9Var3.h;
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
                                            sk9Var3.q();
                                            uz5Var2.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ggcVar.H).document.id;
                                            boolean contains3 = zk9Var3.c.m.contains(Long.valueOf(j3));
                                            sk9 sk9Var4 = zk9Var3.c;
                                            if (contains3) {
                                                sk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = sk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = sk9Var4.i;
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
                                            sk9Var4.q();
                                            uz5Var2.v();
                                            break;
                                    }
                                }
                            };
                            ewb ewbVar = al9Var.H0;
                            Context context2 = context;
                            n54 n54Var = new n54(context2, i, 0, false, qkcVar, vkcVar, null, ewbVar, (byte) 1);
                            n54Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            hxb.s(imageView, jwb.F8, al9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, b1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hw3 hw3Var = new hw3(context2, al9Var.H0);
                            hw3Var.setTextSize(1, 16.0f);
                            hw3Var.setInputType(573441);
                            hw3Var.setRawInputType(573441);
                            hxb.D(hw3Var, jwb.A6, al9Var.H0);
                            hxb.l(hw3Var, 30, jwb.G6, al9Var.H0);
                            hw3Var.setCursorSize(am.M(19.0f));
                            hw3Var.setCursorWidth(1.5f);
                            hw3Var.setHint(jh6.M0(2131749950, null));
                            hxb.X(hw3Var, jwb.E8, al9Var.H0);
                            hw3Var.setBackground(null);
                            frameLayout.addView(hw3Var, b1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hw3Var.addTextChangedListener(new a00(strArr, n54Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                uz5Var.r(frameLayout, b1f.o(-1, 44));
                                uz5Var.k();
                            }
                            if (!sk9Var.k.isEmpty()) {
                                uz5Var.b(R.drawable.msg_select, jh6.M0(2131745320, null), new wk9(zk9Var2, (byte) 0), false);
                            }
                            uz5Var.q(n54Var);
                            uz5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        sk9 sk9Var2 = zk9Var2.c;
                        if (!sk9Var2.h.isEmpty()) {
                            final uz5 uz5Var2 = new uz5(al9Var.c, al9Var.H0, al9Var.T1, false, true, false);
                            uz5Var2.t = false;
                            uz5Var2.q0 = true;
                            uz5Var2.d0(0.0f, am.M(-8.0f));
                            uz5Var2.i0 = true;
                            uz5Var2.p = new vo1(uz5Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(sk9Var2.h);
                            final byte b6 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: tk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b6;
                                    zk9 zk9Var3 = zk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = al9Var.a;
                            qkc qkcVar2 = new qkc() { // from class: uk9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b62 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    zk9 zk9Var3 = zk9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = am.L3(lowerCase);
                                            sk9 sk9Var22 = zk9Var3.c;
                                            boolean isEmpty = sk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = sk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || gp9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) sk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i3 = mk9.b;
                                                    ggc L = ggc.L(mk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z2);
                                                    arrayList3.add(L);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = jh6.M0(2131749951, null);
                                                int i4 = ik9.b;
                                                ggc L2 = ggc.L(ik9.class);
                                                L2.m = M0;
                                                arrayList3.add(L2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = am.L3(lowerCase2);
                                            sk9 sk9Var3 = zk9Var3.c;
                                            boolean isEmpty2 = sk9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = sk9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || gp9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) sk9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = fk9.b;
                                                    ggc L4 = ggc.L(fk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = jh6.M0(2131749957, null);
                                                int i7 = ik9.b;
                                                ggc L5 = ggc.L(ik9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = am.L3(lowerCase3);
                                            sk9 sk9Var4 = zk9Var3.c;
                                            boolean isEmpty3 = sk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = sk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || gp9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) sk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = pk9.b;
                                                    ggc L6 = ggc.L(pk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = jh6.M0(2131749949, null);
                                                int i10 = ik9.b;
                                                ggc L7 = ggc.L(ik9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            vkc vkcVar2 = new vkc() { // from class: vk9
                                @Override // vkc
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b6;
                                    int i22 = 0;
                                    uz5 uz5Var22 = uz5Var2;
                                    zk9 zk9Var3 = zk9Var2;
                                    ggc ggcVar = (ggc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ggcVar.H).document.id;
                                            boolean contains = zk9Var3.c.k.contains(Long.valueOf(j));
                                            sk9 sk9Var22 = zk9Var3.c;
                                            if (contains) {
                                                sk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = sk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = sk9Var22.g;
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
                                            sk9Var22.q();
                                            uz5Var22.v();
                                            break;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) ggcVar.H).backdrop_id;
                                            boolean contains2 = zk9Var3.c.l.contains(Integer.valueOf(i3));
                                            sk9 sk9Var3 = zk9Var3.c;
                                            if (contains2) {
                                                sk9Var3.l.remove(Integer.valueOf(i3));
                                            } else {
                                                HashSet hashSet2 = sk9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = sk9Var3.h;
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
                                            sk9Var3.q();
                                            uz5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ggcVar.H).document.id;
                                            boolean contains3 = zk9Var3.c.m.contains(Long.valueOf(j3));
                                            sk9 sk9Var4 = zk9Var3.c;
                                            if (contains3) {
                                                sk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = sk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = sk9Var4.i;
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
                                            sk9Var4.q();
                                            uz5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ewb ewbVar2 = al9Var.H0;
                            Context context3 = context;
                            n54 n54Var2 = new n54(context3, i2, 0, false, qkcVar2, vkcVar2, null, ewbVar2, (byte) 2);
                            n54Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            hxb.s(imageView2, jwb.F8, al9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, b1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hw3 hw3Var2 = new hw3(context3, al9Var.H0);
                            hw3Var2.setTextSize(1, 16.0f);
                            hw3Var2.setInputType(573441);
                            hw3Var2.setRawInputType(573441);
                            hxb.D(hw3Var2, jwb.A6, al9Var.H0);
                            hxb.l(hw3Var2, 30, jwb.G6, al9Var.H0);
                            hw3Var2.setCursorSize(am.M(19.0f));
                            hw3Var2.setCursorWidth(1.5f);
                            hw3Var2.setHint(jh6.M0(2131749950, null));
                            hxb.X(hw3Var2, jwb.E8, al9Var.H0);
                            hw3Var2.setBackground(null);
                            frameLayout2.addView(hw3Var2, b1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hw3Var2.addTextChangedListener(new a00(strArr2, n54Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                uz5Var2.r(frameLayout2, b1f.o(-1, 44));
                                uz5Var2.k();
                            }
                            if (!sk9Var2.l.isEmpty()) {
                                uz5Var2.b(R.drawable.msg_select, jh6.M0(2131745320, null), new wk9(zk9Var2, (byte) 1), false);
                            }
                            uz5Var2.q(n54Var2);
                            uz5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        sk9 sk9Var3 = zk9Var2.c;
                        if (!sk9Var3.i.isEmpty()) {
                            final uz5 uz5Var3 = new uz5(al9Var.c, al9Var.H0, al9Var.U1, false, true, false);
                            uz5Var3.t = false;
                            uz5Var3.q0 = true;
                            uz5Var3.d0(0.0f, am.M(-8.0f));
                            uz5Var3.i0 = true;
                            uz5Var3.p = new vo1(uz5Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(sk9Var3.i);
                            final byte b7 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: tk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b7;
                                    zk9 zk9Var3 = zk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = al9Var.a;
                            qkc qkcVar3 = new qkc() { // from class: uk9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b62 = b7;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    zk9 zk9Var3 = zk9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = am.L3(lowerCase);
                                            sk9 sk9Var22 = zk9Var3.c;
                                            boolean isEmpty = sk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = sk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || gp9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) sk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = mk9.b;
                                                    ggc L = ggc.L(mk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = jh6.M0(2131749951, null);
                                                int i4 = ik9.b;
                                                ggc L2 = ggc.L(ik9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = am.L3(lowerCase2);
                                            sk9 sk9Var32 = zk9Var3.c;
                                            boolean isEmpty2 = sk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = sk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || gp9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) sk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = fk9.b;
                                                    ggc L4 = ggc.L(fk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = jh6.M0(2131749957, null);
                                                int i7 = ik9.b;
                                                ggc L5 = ggc.L(ik9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = am.L3(lowerCase3);
                                            sk9 sk9Var4 = zk9Var3.c;
                                            boolean isEmpty3 = sk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = sk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || gp9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) sk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = pk9.b;
                                                    ggc L6 = ggc.L(pk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = jh6.M0(2131749949, null);
                                                int i10 = ik9.b;
                                                ggc L7 = ggc.L(ik9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            vkc vkcVar3 = new vkc() { // from class: vk9
                                @Override // vkc
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b7;
                                    int i22 = 0;
                                    uz5 uz5Var22 = uz5Var3;
                                    zk9 zk9Var3 = zk9Var2;
                                    ggc ggcVar = (ggc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ggcVar.H).document.id;
                                            boolean contains = zk9Var3.c.k.contains(Long.valueOf(j));
                                            sk9 sk9Var22 = zk9Var3.c;
                                            if (contains) {
                                                sk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = sk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = sk9Var22.g;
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
                                            sk9Var22.q();
                                            uz5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ggcVar.H).backdrop_id;
                                            boolean contains2 = zk9Var3.c.l.contains(Integer.valueOf(i32));
                                            sk9 sk9Var32 = zk9Var3.c;
                                            if (contains2) {
                                                sk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = sk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = sk9Var32.h;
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
                                            sk9Var32.q();
                                            uz5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ggcVar.H).document.id;
                                            boolean contains3 = zk9Var3.c.m.contains(Long.valueOf(j3));
                                            sk9 sk9Var4 = zk9Var3.c;
                                            if (contains3) {
                                                sk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = sk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = sk9Var4.i;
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
                                            sk9Var4.q();
                                            uz5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ewb ewbVar3 = al9Var.H0;
                            Context context4 = context;
                            n54 n54Var3 = new n54(context4, i3, 0, false, qkcVar3, vkcVar3, null, ewbVar3, (byte) 3);
                            n54Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            hxb.s(imageView3, jwb.F8, al9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, b1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hw3 hw3Var3 = new hw3(context4, al9Var.H0);
                            hw3Var3.setTextSize(1, 16.0f);
                            hw3Var3.setInputType(573441);
                            hw3Var3.setRawInputType(573441);
                            hxb.D(hw3Var3, jwb.A6, al9Var.H0);
                            hxb.l(hw3Var3, 30, jwb.G6, al9Var.H0);
                            hw3Var3.setCursorSize(am.M(19.0f));
                            hw3Var3.setCursorWidth(1.5f);
                            hw3Var3.setHint(jh6.M0(2131749950, null));
                            hxb.X(hw3Var3, jwb.E8, al9Var.H0);
                            hw3Var3.setBackground(null);
                            frameLayout3.addView(hw3Var3, b1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hw3Var3.addTextChangedListener(new a00(strArr3, n54Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                uz5Var3.r(frameLayout3, b1f.o(-1, 44));
                                uz5Var3.k();
                            }
                            if (!sk9Var3.m.isEmpty()) {
                                uz5Var3.b(R.drawable.msg_select, jh6.M0(2131745320, null), new wk9(zk9Var2, (byte) 2), false);
                            }
                            uz5Var3.q(n54Var3);
                            uz5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        kk9 kk9Var3 = new kk9(context, this.H0);
        this.T1 = kk9Var3;
        kk9Var3.setValue(jh6.M0(2131750343, null));
        linearLayout.addView(kk9Var3, b1f.t(-2, -2, 16, 0, 0, 6, 0));
        final byte b4 = 1;
        kk9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: yk9
            public final /* synthetic */ al9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                final zk9 zk9Var2 = zk9Var;
                al9 al9Var = this.b;
                switch (b42) {
                    case 0:
                        sk9 sk9Var = zk9Var2.c;
                        if (!sk9Var.g.isEmpty()) {
                            final uz5 uz5Var = new uz5(al9Var.c, al9Var.H0, al9Var.S1, false, true, false);
                            uz5Var.t = false;
                            uz5Var.q0 = true;
                            uz5Var.d0(0.0f, am.M(-8.0f));
                            uz5Var.i0 = true;
                            uz5Var.p = new vo1(uz5Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(sk9Var.g);
                            final byte b5 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: tk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b5;
                                    zk9 zk9Var3 = zk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = al9Var.a;
                            qkc qkcVar = new qkc() { // from class: uk9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b62 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    zk9 zk9Var3 = zk9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = am.L3(lowerCase);
                                            sk9 sk9Var22 = zk9Var3.c;
                                            boolean isEmpty = sk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = sk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || gp9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) sk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = mk9.b;
                                                    ggc L = ggc.L(mk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = jh6.M0(2131749951, null);
                                                int i4 = ik9.b;
                                                ggc L2 = ggc.L(ik9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = am.L3(lowerCase2);
                                            sk9 sk9Var32 = zk9Var3.c;
                                            boolean isEmpty2 = sk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = sk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || gp9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) sk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = fk9.b;
                                                    ggc L4 = ggc.L(fk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = jh6.M0(2131749957, null);
                                                int i7 = ik9.b;
                                                ggc L5 = ggc.L(ik9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = am.L3(lowerCase3);
                                            sk9 sk9Var4 = zk9Var3.c;
                                            boolean isEmpty3 = sk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = sk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || gp9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) sk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = pk9.b;
                                                    ggc L6 = ggc.L(pk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = jh6.M0(2131749949, null);
                                                int i10 = ik9.b;
                                                ggc L7 = ggc.L(ik9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            vkc vkcVar = new vkc() { // from class: vk9
                                @Override // vkc
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b5;
                                    int i22 = 0;
                                    uz5 uz5Var22 = uz5Var;
                                    zk9 zk9Var3 = zk9Var2;
                                    ggc ggcVar = (ggc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ggcVar.H).document.id;
                                            boolean contains = zk9Var3.c.k.contains(Long.valueOf(j));
                                            sk9 sk9Var22 = zk9Var3.c;
                                            if (contains) {
                                                sk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = sk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = sk9Var22.g;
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
                                            sk9Var22.q();
                                            uz5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ggcVar.H).backdrop_id;
                                            boolean contains2 = zk9Var3.c.l.contains(Integer.valueOf(i32));
                                            sk9 sk9Var32 = zk9Var3.c;
                                            if (contains2) {
                                                sk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = sk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = sk9Var32.h;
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
                                            sk9Var32.q();
                                            uz5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ggcVar.H).document.id;
                                            boolean contains3 = zk9Var3.c.m.contains(Long.valueOf(j3));
                                            sk9 sk9Var4 = zk9Var3.c;
                                            if (contains3) {
                                                sk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = sk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = sk9Var4.i;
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
                                            sk9Var4.q();
                                            uz5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ewb ewbVar = al9Var.H0;
                            Context context2 = context;
                            n54 n54Var = new n54(context2, i, 0, false, qkcVar, vkcVar, null, ewbVar, (byte) 1);
                            n54Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            hxb.s(imageView, jwb.F8, al9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, b1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hw3 hw3Var = new hw3(context2, al9Var.H0);
                            hw3Var.setTextSize(1, 16.0f);
                            hw3Var.setInputType(573441);
                            hw3Var.setRawInputType(573441);
                            hxb.D(hw3Var, jwb.A6, al9Var.H0);
                            hxb.l(hw3Var, 30, jwb.G6, al9Var.H0);
                            hw3Var.setCursorSize(am.M(19.0f));
                            hw3Var.setCursorWidth(1.5f);
                            hw3Var.setHint(jh6.M0(2131749950, null));
                            hxb.X(hw3Var, jwb.E8, al9Var.H0);
                            hw3Var.setBackground(null);
                            frameLayout.addView(hw3Var, b1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hw3Var.addTextChangedListener(new a00(strArr, n54Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                uz5Var.r(frameLayout, b1f.o(-1, 44));
                                uz5Var.k();
                            }
                            if (!sk9Var.k.isEmpty()) {
                                uz5Var.b(R.drawable.msg_select, jh6.M0(2131745320, null), new wk9(zk9Var2, (byte) 0), false);
                            }
                            uz5Var.q(n54Var);
                            uz5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        sk9 sk9Var2 = zk9Var2.c;
                        if (!sk9Var2.h.isEmpty()) {
                            final uz5 uz5Var2 = new uz5(al9Var.c, al9Var.H0, al9Var.T1, false, true, false);
                            uz5Var2.t = false;
                            uz5Var2.q0 = true;
                            uz5Var2.d0(0.0f, am.M(-8.0f));
                            uz5Var2.i0 = true;
                            uz5Var2.p = new vo1(uz5Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(sk9Var2.h);
                            final byte b6 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: tk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b6;
                                    zk9 zk9Var3 = zk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = al9Var.a;
                            qkc qkcVar2 = new qkc() { // from class: uk9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b62 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    zk9 zk9Var3 = zk9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = am.L3(lowerCase);
                                            sk9 sk9Var22 = zk9Var3.c;
                                            boolean isEmpty = sk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = sk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || gp9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) sk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = mk9.b;
                                                    ggc L = ggc.L(mk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = jh6.M0(2131749951, null);
                                                int i4 = ik9.b;
                                                ggc L2 = ggc.L(ik9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = am.L3(lowerCase2);
                                            sk9 sk9Var32 = zk9Var3.c;
                                            boolean isEmpty2 = sk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = sk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || gp9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) sk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = fk9.b;
                                                    ggc L4 = ggc.L(fk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = jh6.M0(2131749957, null);
                                                int i7 = ik9.b;
                                                ggc L5 = ggc.L(ik9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = am.L3(lowerCase3);
                                            sk9 sk9Var4 = zk9Var3.c;
                                            boolean isEmpty3 = sk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = sk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || gp9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) sk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = pk9.b;
                                                    ggc L6 = ggc.L(pk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = jh6.M0(2131749949, null);
                                                int i10 = ik9.b;
                                                ggc L7 = ggc.L(ik9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            vkc vkcVar2 = new vkc() { // from class: vk9
                                @Override // vkc
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b6;
                                    int i22 = 0;
                                    uz5 uz5Var22 = uz5Var2;
                                    zk9 zk9Var3 = zk9Var2;
                                    ggc ggcVar = (ggc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ggcVar.H).document.id;
                                            boolean contains = zk9Var3.c.k.contains(Long.valueOf(j));
                                            sk9 sk9Var22 = zk9Var3.c;
                                            if (contains) {
                                                sk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = sk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = sk9Var22.g;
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
                                            sk9Var22.q();
                                            uz5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ggcVar.H).backdrop_id;
                                            boolean contains2 = zk9Var3.c.l.contains(Integer.valueOf(i32));
                                            sk9 sk9Var32 = zk9Var3.c;
                                            if (contains2) {
                                                sk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = sk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = sk9Var32.h;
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
                                            sk9Var32.q();
                                            uz5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ggcVar.H).document.id;
                                            boolean contains3 = zk9Var3.c.m.contains(Long.valueOf(j3));
                                            sk9 sk9Var4 = zk9Var3.c;
                                            if (contains3) {
                                                sk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = sk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = sk9Var4.i;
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
                                            sk9Var4.q();
                                            uz5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ewb ewbVar2 = al9Var.H0;
                            Context context3 = context;
                            n54 n54Var2 = new n54(context3, i2, 0, false, qkcVar2, vkcVar2, null, ewbVar2, (byte) 2);
                            n54Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            hxb.s(imageView2, jwb.F8, al9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, b1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hw3 hw3Var2 = new hw3(context3, al9Var.H0);
                            hw3Var2.setTextSize(1, 16.0f);
                            hw3Var2.setInputType(573441);
                            hw3Var2.setRawInputType(573441);
                            hxb.D(hw3Var2, jwb.A6, al9Var.H0);
                            hxb.l(hw3Var2, 30, jwb.G6, al9Var.H0);
                            hw3Var2.setCursorSize(am.M(19.0f));
                            hw3Var2.setCursorWidth(1.5f);
                            hw3Var2.setHint(jh6.M0(2131749950, null));
                            hxb.X(hw3Var2, jwb.E8, al9Var.H0);
                            hw3Var2.setBackground(null);
                            frameLayout2.addView(hw3Var2, b1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hw3Var2.addTextChangedListener(new a00(strArr2, n54Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                uz5Var2.r(frameLayout2, b1f.o(-1, 44));
                                uz5Var2.k();
                            }
                            if (!sk9Var2.l.isEmpty()) {
                                uz5Var2.b(R.drawable.msg_select, jh6.M0(2131745320, null), new wk9(zk9Var2, (byte) 1), false);
                            }
                            uz5Var2.q(n54Var2);
                            uz5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        sk9 sk9Var3 = zk9Var2.c;
                        if (!sk9Var3.i.isEmpty()) {
                            final uz5 uz5Var3 = new uz5(al9Var.c, al9Var.H0, al9Var.U1, false, true, false);
                            uz5Var3.t = false;
                            uz5Var3.q0 = true;
                            uz5Var3.d0(0.0f, am.M(-8.0f));
                            uz5Var3.i0 = true;
                            uz5Var3.p = new vo1(uz5Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(sk9Var3.i);
                            final byte b7 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: tk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b7;
                                    zk9 zk9Var3 = zk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = al9Var.a;
                            qkc qkcVar3 = new qkc() { // from class: uk9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b62 = b7;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    zk9 zk9Var3 = zk9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = am.L3(lowerCase);
                                            sk9 sk9Var22 = zk9Var3.c;
                                            boolean isEmpty = sk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = sk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || gp9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) sk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = mk9.b;
                                                    ggc L = ggc.L(mk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = jh6.M0(2131749951, null);
                                                int i4 = ik9.b;
                                                ggc L2 = ggc.L(ik9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = am.L3(lowerCase2);
                                            sk9 sk9Var32 = zk9Var3.c;
                                            boolean isEmpty2 = sk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = sk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || gp9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) sk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = fk9.b;
                                                    ggc L4 = ggc.L(fk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = jh6.M0(2131749957, null);
                                                int i7 = ik9.b;
                                                ggc L5 = ggc.L(ik9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = am.L3(lowerCase3);
                                            sk9 sk9Var4 = zk9Var3.c;
                                            boolean isEmpty3 = sk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = sk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || gp9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) sk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = pk9.b;
                                                    ggc L6 = ggc.L(pk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = jh6.M0(2131749949, null);
                                                int i10 = ik9.b;
                                                ggc L7 = ggc.L(ik9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            vkc vkcVar3 = new vkc() { // from class: vk9
                                @Override // vkc
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b7;
                                    int i22 = 0;
                                    uz5 uz5Var22 = uz5Var3;
                                    zk9 zk9Var3 = zk9Var2;
                                    ggc ggcVar = (ggc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ggcVar.H).document.id;
                                            boolean contains = zk9Var3.c.k.contains(Long.valueOf(j));
                                            sk9 sk9Var22 = zk9Var3.c;
                                            if (contains) {
                                                sk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = sk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = sk9Var22.g;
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
                                            sk9Var22.q();
                                            uz5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ggcVar.H).backdrop_id;
                                            boolean contains2 = zk9Var3.c.l.contains(Integer.valueOf(i32));
                                            sk9 sk9Var32 = zk9Var3.c;
                                            if (contains2) {
                                                sk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = sk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = sk9Var32.h;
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
                                            sk9Var32.q();
                                            uz5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ggcVar.H).document.id;
                                            boolean contains3 = zk9Var3.c.m.contains(Long.valueOf(j3));
                                            sk9 sk9Var4 = zk9Var3.c;
                                            if (contains3) {
                                                sk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = sk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = sk9Var4.i;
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
                                            sk9Var4.q();
                                            uz5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ewb ewbVar3 = al9Var.H0;
                            Context context4 = context;
                            n54 n54Var3 = new n54(context4, i3, 0, false, qkcVar3, vkcVar3, null, ewbVar3, (byte) 3);
                            n54Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            hxb.s(imageView3, jwb.F8, al9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, b1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hw3 hw3Var3 = new hw3(context4, al9Var.H0);
                            hw3Var3.setTextSize(1, 16.0f);
                            hw3Var3.setInputType(573441);
                            hw3Var3.setRawInputType(573441);
                            hxb.D(hw3Var3, jwb.A6, al9Var.H0);
                            hxb.l(hw3Var3, 30, jwb.G6, al9Var.H0);
                            hw3Var3.setCursorSize(am.M(19.0f));
                            hw3Var3.setCursorWidth(1.5f);
                            hw3Var3.setHint(jh6.M0(2131749950, null));
                            hxb.X(hw3Var3, jwb.E8, al9Var.H0);
                            hw3Var3.setBackground(null);
                            frameLayout3.addView(hw3Var3, b1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hw3Var3.addTextChangedListener(new a00(strArr3, n54Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                uz5Var3.r(frameLayout3, b1f.o(-1, 44));
                                uz5Var3.k();
                            }
                            if (!sk9Var3.m.isEmpty()) {
                                uz5Var3.b(R.drawable.msg_select, jh6.M0(2131745320, null), new wk9(zk9Var2, (byte) 2), false);
                            }
                            uz5Var3.q(n54Var3);
                            uz5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        kk9 kk9Var4 = new kk9(context, this.H0);
        this.U1 = kk9Var4;
        kk9Var4.setValue(jh6.M0(2131750335, null));
        linearLayout.addView(kk9Var4, b1f.t(-2, -2, 16, 0, 0, 0, 0));
        kk9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: yk9
            public final /* synthetic */ al9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b;
                final zk9 zk9Var2 = zk9Var;
                al9 al9Var = this.b;
                switch (b42) {
                    case 0:
                        sk9 sk9Var = zk9Var2.c;
                        if (!sk9Var.g.isEmpty()) {
                            final uz5 uz5Var = new uz5(al9Var.c, al9Var.H0, al9Var.S1, false, true, false);
                            uz5Var.t = false;
                            uz5Var.q0 = true;
                            uz5Var.d0(0.0f, am.M(-8.0f));
                            uz5Var.i0 = true;
                            uz5Var.p = new vo1(uz5Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(sk9Var.g);
                            final byte b5 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: tk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b5;
                                    zk9 zk9Var3 = zk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = al9Var.a;
                            qkc qkcVar = new qkc() { // from class: uk9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b62 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    zk9 zk9Var3 = zk9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = am.L3(lowerCase);
                                            sk9 sk9Var22 = zk9Var3.c;
                                            boolean isEmpty = sk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = sk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || gp9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) sk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = mk9.b;
                                                    ggc L = ggc.L(mk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = jh6.M0(2131749951, null);
                                                int i4 = ik9.b;
                                                ggc L2 = ggc.L(ik9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = am.L3(lowerCase2);
                                            sk9 sk9Var32 = zk9Var3.c;
                                            boolean isEmpty2 = sk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = sk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || gp9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) sk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = fk9.b;
                                                    ggc L4 = ggc.L(fk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = jh6.M0(2131749957, null);
                                                int i7 = ik9.b;
                                                ggc L5 = ggc.L(ik9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = am.L3(lowerCase3);
                                            sk9 sk9Var4 = zk9Var3.c;
                                            boolean isEmpty3 = sk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = sk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || gp9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) sk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = pk9.b;
                                                    ggc L6 = ggc.L(pk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = jh6.M0(2131749949, null);
                                                int i10 = ik9.b;
                                                ggc L7 = ggc.L(ik9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            vkc vkcVar = new vkc() { // from class: vk9
                                @Override // vkc
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b5;
                                    int i22 = 0;
                                    uz5 uz5Var22 = uz5Var;
                                    zk9 zk9Var3 = zk9Var2;
                                    ggc ggcVar = (ggc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ggcVar.H).document.id;
                                            boolean contains = zk9Var3.c.k.contains(Long.valueOf(j));
                                            sk9 sk9Var22 = zk9Var3.c;
                                            if (contains) {
                                                sk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = sk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = sk9Var22.g;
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
                                            sk9Var22.q();
                                            uz5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ggcVar.H).backdrop_id;
                                            boolean contains2 = zk9Var3.c.l.contains(Integer.valueOf(i32));
                                            sk9 sk9Var32 = zk9Var3.c;
                                            if (contains2) {
                                                sk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = sk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = sk9Var32.h;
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
                                            sk9Var32.q();
                                            uz5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ggcVar.H).document.id;
                                            boolean contains3 = zk9Var3.c.m.contains(Long.valueOf(j3));
                                            sk9 sk9Var4 = zk9Var3.c;
                                            if (contains3) {
                                                sk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = sk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = sk9Var4.i;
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
                                            sk9Var4.q();
                                            uz5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ewb ewbVar = al9Var.H0;
                            Context context2 = context;
                            n54 n54Var = new n54(context2, i, 0, false, qkcVar, vkcVar, null, ewbVar, (byte) 1);
                            n54Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            hxb.s(imageView, jwb.F8, al9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, b1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hw3 hw3Var = new hw3(context2, al9Var.H0);
                            hw3Var.setTextSize(1, 16.0f);
                            hw3Var.setInputType(573441);
                            hw3Var.setRawInputType(573441);
                            hxb.D(hw3Var, jwb.A6, al9Var.H0);
                            hxb.l(hw3Var, 30, jwb.G6, al9Var.H0);
                            hw3Var.setCursorSize(am.M(19.0f));
                            hw3Var.setCursorWidth(1.5f);
                            hw3Var.setHint(jh6.M0(2131749950, null));
                            hxb.X(hw3Var, jwb.E8, al9Var.H0);
                            hw3Var.setBackground(null);
                            frameLayout.addView(hw3Var, b1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hw3Var.addTextChangedListener(new a00(strArr, n54Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                uz5Var.r(frameLayout, b1f.o(-1, 44));
                                uz5Var.k();
                            }
                            if (!sk9Var.k.isEmpty()) {
                                uz5Var.b(R.drawable.msg_select, jh6.M0(2131745320, null), new wk9(zk9Var2, (byte) 0), false);
                            }
                            uz5Var.q(n54Var);
                            uz5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        sk9 sk9Var2 = zk9Var2.c;
                        if (!sk9Var2.h.isEmpty()) {
                            final uz5 uz5Var2 = new uz5(al9Var.c, al9Var.H0, al9Var.T1, false, true, false);
                            uz5Var2.t = false;
                            uz5Var2.q0 = true;
                            uz5Var2.d0(0.0f, am.M(-8.0f));
                            uz5Var2.i0 = true;
                            uz5Var2.p = new vo1(uz5Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(sk9Var2.h);
                            final byte b6 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: tk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b6;
                                    zk9 zk9Var3 = zk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = al9Var.a;
                            qkc qkcVar2 = new qkc() { // from class: uk9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b62 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    zk9 zk9Var3 = zk9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = am.L3(lowerCase);
                                            sk9 sk9Var22 = zk9Var3.c;
                                            boolean isEmpty = sk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = sk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || gp9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) sk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = mk9.b;
                                                    ggc L = ggc.L(mk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = jh6.M0(2131749951, null);
                                                int i4 = ik9.b;
                                                ggc L2 = ggc.L(ik9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = am.L3(lowerCase2);
                                            sk9 sk9Var32 = zk9Var3.c;
                                            boolean isEmpty2 = sk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = sk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || gp9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) sk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = fk9.b;
                                                    ggc L4 = ggc.L(fk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = jh6.M0(2131749957, null);
                                                int i7 = ik9.b;
                                                ggc L5 = ggc.L(ik9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = am.L3(lowerCase3);
                                            sk9 sk9Var4 = zk9Var3.c;
                                            boolean isEmpty3 = sk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = sk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || gp9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) sk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = pk9.b;
                                                    ggc L6 = ggc.L(pk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = jh6.M0(2131749949, null);
                                                int i10 = ik9.b;
                                                ggc L7 = ggc.L(ik9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            vkc vkcVar2 = new vkc() { // from class: vk9
                                @Override // vkc
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b6;
                                    int i22 = 0;
                                    uz5 uz5Var22 = uz5Var2;
                                    zk9 zk9Var3 = zk9Var2;
                                    ggc ggcVar = (ggc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ggcVar.H).document.id;
                                            boolean contains = zk9Var3.c.k.contains(Long.valueOf(j));
                                            sk9 sk9Var22 = zk9Var3.c;
                                            if (contains) {
                                                sk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = sk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = sk9Var22.g;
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
                                            sk9Var22.q();
                                            uz5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ggcVar.H).backdrop_id;
                                            boolean contains2 = zk9Var3.c.l.contains(Integer.valueOf(i32));
                                            sk9 sk9Var32 = zk9Var3.c;
                                            if (contains2) {
                                                sk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = sk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = sk9Var32.h;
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
                                            sk9Var32.q();
                                            uz5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ggcVar.H).document.id;
                                            boolean contains3 = zk9Var3.c.m.contains(Long.valueOf(j3));
                                            sk9 sk9Var4 = zk9Var3.c;
                                            if (contains3) {
                                                sk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = sk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = sk9Var4.i;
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
                                            sk9Var4.q();
                                            uz5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ewb ewbVar2 = al9Var.H0;
                            Context context3 = context;
                            n54 n54Var2 = new n54(context3, i2, 0, false, qkcVar2, vkcVar2, null, ewbVar2, (byte) 2);
                            n54Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            hxb.s(imageView2, jwb.F8, al9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, b1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hw3 hw3Var2 = new hw3(context3, al9Var.H0);
                            hw3Var2.setTextSize(1, 16.0f);
                            hw3Var2.setInputType(573441);
                            hw3Var2.setRawInputType(573441);
                            hxb.D(hw3Var2, jwb.A6, al9Var.H0);
                            hxb.l(hw3Var2, 30, jwb.G6, al9Var.H0);
                            hw3Var2.setCursorSize(am.M(19.0f));
                            hw3Var2.setCursorWidth(1.5f);
                            hw3Var2.setHint(jh6.M0(2131749950, null));
                            hxb.X(hw3Var2, jwb.E8, al9Var.H0);
                            hw3Var2.setBackground(null);
                            frameLayout2.addView(hw3Var2, b1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hw3Var2.addTextChangedListener(new a00(strArr2, n54Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                uz5Var2.r(frameLayout2, b1f.o(-1, 44));
                                uz5Var2.k();
                            }
                            if (!sk9Var2.l.isEmpty()) {
                                uz5Var2.b(R.drawable.msg_select, jh6.M0(2131745320, null), new wk9(zk9Var2, (byte) 1), false);
                            }
                            uz5Var2.q(n54Var2);
                            uz5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        sk9 sk9Var3 = zk9Var2.c;
                        if (!sk9Var3.i.isEmpty()) {
                            final uz5 uz5Var3 = new uz5(al9Var.c, al9Var.H0, al9Var.U1, false, true, false);
                            uz5Var3.t = false;
                            uz5Var3.q0 = true;
                            uz5Var3.d0(0.0f, am.M(-8.0f));
                            uz5Var3.i0 = true;
                            uz5Var3.p = new vo1(uz5Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(sk9Var3.i);
                            final byte b7 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: tk9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b62 = b7;
                                    zk9 zk9Var3 = zk9Var2;
                                    switch (b62) {
                                        case 0:
                                            Integer num = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) zk9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) zk9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) zk9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = al9Var.a;
                            qkc qkcVar3 = new qkc() { // from class: uk9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // qkc
                                public final void a(Object obj, Object obj2) {
                                    byte b62 = b7;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    zk9 zk9Var3 = zk9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = am.L3(lowerCase);
                                            sk9 sk9Var22 = zk9Var3.c;
                                            boolean isEmpty = sk9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i22 = 0;
                                            while (i22 < size) {
                                                Object obj3 = arrayList22.get(i22);
                                                i22++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = sk9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || gp9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) sk9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i32 = mk9.b;
                                                    ggc L = ggc.L(mk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = jh6.M0(2131749951, null);
                                                int i4 = ik9.b;
                                                ggc L2 = ggc.L(ik9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = am.L3(lowerCase2);
                                            sk9 sk9Var32 = zk9Var3.c;
                                            boolean isEmpty2 = sk9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = sk9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || gp9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) sk9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i6 = fk9.b;
                                                    ggc L4 = ggc.L(fk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = jh6.M0(2131749957, null);
                                                int i7 = ik9.b;
                                                ggc L5 = ggc.L(ik9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = am.L3(lowerCase3);
                                            sk9 sk9Var4 = zk9Var3.c;
                                            boolean isEmpty3 = sk9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i8 = 0;
                                            while (i8 < size3) {
                                                Object obj5 = arrayList22.get(i8);
                                                i8++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = sk9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || gp9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) sk9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i9 = pk9.b;
                                                    ggc L6 = ggc.L(pk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = jh6.M0(2131749949, null);
                                                int i10 = ik9.b;
                                                ggc L7 = ggc.L(ik9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            vkc vkcVar3 = new vkc() { // from class: vk9
                                @Override // vkc
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b62 = b7;
                                    int i22 = 0;
                                    uz5 uz5Var22 = uz5Var3;
                                    zk9 zk9Var3 = zk9Var2;
                                    ggc ggcVar = (ggc) obj;
                                    switch (b62) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) ggcVar.H).document.id;
                                            boolean contains = zk9Var3.c.k.contains(Long.valueOf(j));
                                            sk9 sk9Var22 = zk9Var3.c;
                                            if (contains) {
                                                sk9Var22.k.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = sk9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = sk9Var22.g;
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
                                            sk9Var22.q();
                                            uz5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) ggcVar.H).backdrop_id;
                                            boolean contains2 = zk9Var3.c.l.contains(Integer.valueOf(i32));
                                            sk9 sk9Var32 = zk9Var3.c;
                                            if (contains2) {
                                                sk9Var32.l.remove(Integer.valueOf(i32));
                                            } else {
                                                HashSet hashSet2 = sk9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = sk9Var32.h;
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
                                            sk9Var32.q();
                                            uz5Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) ggcVar.H).document.id;
                                            boolean contains3 = zk9Var3.c.m.contains(Long.valueOf(j3));
                                            sk9 sk9Var4 = zk9Var3.c;
                                            if (contains3) {
                                                sk9Var4.m.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = sk9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = sk9Var4.i;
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
                                            sk9Var4.q();
                                            uz5Var22.v();
                                            break;
                                    }
                                }
                            };
                            ewb ewbVar3 = al9Var.H0;
                            Context context4 = context;
                            n54 n54Var3 = new n54(context4, i3, 0, false, qkcVar3, vkcVar3, null, ewbVar3, (byte) 3);
                            n54Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            hxb.s(imageView3, jwb.F8, al9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, b1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hw3 hw3Var3 = new hw3(context4, al9Var.H0);
                            hw3Var3.setTextSize(1, 16.0f);
                            hw3Var3.setInputType(573441);
                            hw3Var3.setRawInputType(573441);
                            hxb.D(hw3Var3, jwb.A6, al9Var.H0);
                            hxb.l(hw3Var3, 30, jwb.G6, al9Var.H0);
                            hw3Var3.setCursorSize(am.M(19.0f));
                            hw3Var3.setCursorWidth(1.5f);
                            hw3Var3.setHint(jh6.M0(2131749950, null));
                            hxb.X(hw3Var3, jwb.E8, al9Var.H0);
                            hw3Var3.setBackground(null);
                            frameLayout3.addView(hw3Var3, b1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hw3Var3.addTextChangedListener(new a00(strArr3, n54Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                uz5Var3.r(frameLayout3, b1f.o(-1, 44));
                                uz5Var3.k();
                            }
                            if (!sk9Var3.m.isEmpty()) {
                                uz5Var3.b(R.drawable.msg_select, jh6.M0(2131745320, null), new wk9(zk9Var2, (byte) 2), false);
                            }
                            uz5Var3.q(n54Var3);
                            uz5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        getContext();
        gb5 gb5Var = new gb5(3);
        gb5Var.O = new js1(this, (byte) 14);
        this.j1.setLayoutManager(gb5Var);
        this.j1.setOnItemClickListener(new ld8((Object) this, (Object) zk9Var, (byte) 21));
        this.j1.setPadding(am.M(8.0f) + this.s0, 0, am.M(8.0f) + this.s0, 0);
        this.j1.setOnScrollListener(new ao7(this, (byte) 15));
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        this.j1.setItemAnimator(he3Var);
        this.j1.setItemSelectorColorProvider(new dc8((byte) 23));
        n1b n1bVar = new n1b(context);
        this.V1 = n1bVar;
        int M = am.M(20.0f);
        int M2 = am.M(9.0f);
        n1bVar.h = M;
        n1bVar.n = M2;
        n1bVar.setRoundRadius(am.M(22.0f));
        n1bVar.setFullRect(true);
        am.n2(new ox9(n1bVar, (byte) 8), 12.0f, 12, new ArrayList());
        n1bVar.setPivotY(0.0f);
        this.c.addView(n1bVar, b1f.e(-1, -2, 55));
        this.Z1.O(false);
        zk9Var.d = new xk9(this, b4);
    }

    @Override // wz0
    public final xe9 B0(ye9 ye9Var) {
        yb ybVar = new yb(this, ye9Var, getContext(), this.a, new cq8(this, (byte) 11), this.H0, (byte) 3);
        this.Z1 = ybVar;
        return ybVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        String str = this.O1;
        return str != null ? str : jh6.M0(2131749712, null);
    }

    @Override // wz0
    public final void J0(float f) {
        float y = this.b.getY() + f;
        n1b n1bVar = this.V1;
        float measuredHeight = y - n1bVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + am.M(8.0f)) / n1bVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / am.O(128.0f))));
        }
        n1bVar.setScaleX(l);
        n1bVar.setScaleY(l);
        n1bVar.setAlpha(am.A1(l, 0.5f, 1.0f));
        n1bVar.setTranslationY(measuredHeight);
    }

    public final void T0() {
        int S;
        ggc G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            ye9 ye9Var = this.j1;
            if (i >= ye9Var.getChildCount()) {
                break;
            }
            View childAt = ye9Var.getChildAt(i);
            if ((childAt instanceof ao4) && (S = RecyclerView.S(childAt) - 1) >= 0 && (G = this.Z1.G(S)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        zk9 zk9Var = this.P1;
        if (z) {
            zk9Var.b.a();
        }
        if (z2) {
            zk9Var.c.p(false);
        }
    }
}
