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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gn9 extends d01 {
    public static final /* synthetic */ int i2 = 0;
    public final String R1;
    public final fn9 S1;
    public final HorizontalScrollView T1;
    public final mm9 U1;
    public final mm9 V1;
    public final mm9 W1;
    public final mm9 X1;
    public final f3b Y1;
    public boolean Z1;
    public m1b a2;
    public f1b b2;
    public a82 c2;
    public tp1 d2;
    public final HashSet e2;
    public boolean f2;
    public xb g2;
    public boolean h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn9(final Context context, String str, final fn9 fn9Var) {
        super(2, (ule) null, context, false);
        final byte b = 2;
        final byte b2 = 0;
        this.e2 = new HashSet();
        this.D1 = nm.M(12.0f);
        D();
        this.R1 = str;
        this.S1 = fn9Var;
        this.n1.setTitle(F0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(nm.M(11.0f), nm.M(6.0f), nm.M(11.0f), nm.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.T1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        mm9 mm9Var = new mm9(context, this.K0);
        this.U1 = mm9Var;
        mm9Var.setSorting(fn9Var.d.s);
        linearLayout.addView(mm9Var, euh.t(-2, -2, 16, 0, 0, 6, 0));
        mm9Var.setOnClickListener(new rz8(this, fn9Var, (byte) 7));
        mm9 mm9Var2 = new mm9(context, this.K0);
        this.V1 = mm9Var2;
        mm9Var2.setValue(fj6.M0(2131750267, null));
        linearLayout.addView(mm9Var2, euh.t(-2, -2, 16, 0, 0, 6, 0));
        mm9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: en9
            public final /* synthetic */ gn9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                final fn9 fn9Var2 = fn9Var;
                gn9 gn9Var = this.b;
                switch (b3) {
                    case 0:
                        xm9 xm9Var = fn9Var2.d;
                        if (!xm9Var.h.isEmpty()) {
                            final h16 h16Var = new h16(gn9Var.c, gn9Var.K0, gn9Var.V1, false, true, false);
                            h16Var.t = false;
                            h16Var.q0 = true;
                            h16Var.d0(0.0f, nm.M(-8.0f));
                            h16Var.i0 = true;
                            h16Var.p = new hp1(h16Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(xm9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: ym9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b5) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i = gn9Var.a;
                            Context context2 = context;
                            j64 j64Var = new j64(context2, i, 0, false, new nbf() { // from class: zm9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // nbf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b5 = b4;
                                    boolean z3 = false;
                                    ArrayList arrayList2 = arrayList;
                                    fn9 fn9Var3 = fn9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            xm9 xm9Var2 = fn9Var3.d;
                                            boolean isEmpty = xm9Var2.m.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                lsc lscVar = (lsc) obj3;
                                                boolean z4 = isEmpty || xm9Var2.m.contains(Long.valueOf(lscVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || lscVar.name.toLowerCase().startsWith(lowerCase) || lscVar.name.toLowerCase().startsWith(N3) || y69.s(" ", lowerCase, lscVar.name.toLowerCase()) || lscVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) xm9Var2.p.get(Long.valueOf(lscVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = pm9.b;
                                                    v6f M = v6f.M(pm9.class);
                                                    M.H = lscVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList3.add(M);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = fj6.M0(2131749876, null);
                                                int i5 = km9.b;
                                                v6f M2 = v6f.M(km9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            xm9 xm9Var3 = fn9Var3.d;
                                            boolean isEmpty2 = xm9Var3.n.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList2.get(i6);
                                                i6++;
                                                jsc jscVar = (jsc) obj4;
                                                boolean z5 = isEmpty2 || xm9Var3.n.contains(Integer.valueOf(jscVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || jscVar.name.toLowerCase().startsWith(lowerCase2) || jscVar.name.toLowerCase().startsWith(N32) || y69.s(" ", lowerCase2, jscVar.name.toLowerCase()) || jscVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) xm9Var3.q.get(Integer.valueOf(jscVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = hm9.b;
                                                    v6f M3 = v6f.M(hm9.class);
                                                    M3.H = jscVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = fj6.M0(2131749882, null);
                                                int i8 = km9.b;
                                                v6f M4 = v6f.M(km9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            boolean isEmpty3 = xm9Var4.o.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList2.get(i9);
                                                i9++;
                                                psc pscVar = (psc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!xm9Var4.o.contains(Long.valueOf(pscVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || pscVar.name.toLowerCase().startsWith(lowerCase3) || pscVar.name.toLowerCase().startsWith(N33) || y69.s(" ", lowerCase3, pscVar.name.toLowerCase()) || pscVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num3 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                            ?? intValue3 = num3 != null ? z : num3.intValue();
                                                            int i10 = sm9.b;
                                                            v6f M5 = v6f.M(sm9.class);
                                                            M5.H = pscVar;
                                                            M5.m = lowerCase3;
                                                            M5.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M5.N(z2);
                                                            arrayList5.add(M5);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num32 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                if (num32 != null) {
                                                }
                                                int i102 = sm9.b;
                                                v6f M52 = v6f.M(sm9.class);
                                                M52.H = pscVar;
                                                M52.m = lowerCase3;
                                                M52.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M52.N(z2);
                                                arrayList5.add(M52);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = fj6.M0(2131749874, null);
                                                int i11 = km9.b;
                                                v6f M6 = v6f.M(km9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new sbf() { // from class: an9
                                @Override // sbf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b5 = b4;
                                    h16 h16Var2 = h16Var;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    switch (b5) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var2 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var2.h.size());
                                            xm9Var2.s();
                                            h16Var2.v();
                                            break;
                                        case 1:
                                            int i3 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i3);
                                            xm9 xm9Var3 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var3.i.size());
                                            xm9Var3.s();
                                            h16Var2.v();
                                            break;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var2.v();
                                            break;
                                    }
                                }
                            }, null, gn9Var.K0, (byte) 2);
                            j64Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            ane.s(imageView, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var = new ox3(context2, gn9Var.K0);
                            ox3Var.setTextSize(1, 16.0f);
                            ox3Var.setInputType(573441);
                            ox3Var.setRawInputType(573441);
                            ane.D(ox3Var, yle.u6, gn9Var.K0);
                            ane.l(ox3Var, 30, yle.A6, gn9Var.K0);
                            ox3Var.setCursorSize(nm.M(19.0f));
                            ox3Var.setCursorWidth(1.5f);
                            ox3Var.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var, yle.y8, gn9Var.K0);
                            ox3Var.setBackground(null);
                            frameLayout.addView(ox3Var, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var.addTextChangedListener(new q00(strArr, j64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                h16Var.r(frameLayout, euh.o(-1, 44));
                                h16Var.k();
                            }
                            if (!xm9Var.m.isEmpty()) {
                                h16Var.b(R.drawable.msg_select, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 0), false);
                            }
                            h16Var.q(j64Var);
                            h16Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        xm9 xm9Var2 = fn9Var2.d;
                        if (!xm9Var2.i.isEmpty()) {
                            final h16 h16Var2 = new h16(gn9Var.c, gn9Var.K0, gn9Var.W1, false, true, false);
                            h16Var2.t = false;
                            h16Var2.q0 = true;
                            h16Var2.d0(0.0f, nm.M(-8.0f));
                            h16Var2.i0 = true;
                            h16Var2.p = new hp1(h16Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(xm9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: ym9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i3 = gn9Var.a;
                            Context context3 = context;
                            j64 j64Var2 = new j64(context3, i3, 0, false, new nbf() { // from class: zm9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // nbf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b5;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList2;
                                    fn9 fn9Var3 = fn9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            boolean isEmpty = xm9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                lsc lscVar = (lsc) obj3;
                                                boolean z4 = isEmpty || xm9Var22.m.contains(Long.valueOf(lscVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || lscVar.name.toLowerCase().startsWith(lowerCase) || lscVar.name.toLowerCase().startsWith(N3) || y69.s(" ", lowerCase, lscVar.name.toLowerCase()) || lscVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) xm9Var22.p.get(Long.valueOf(lscVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = pm9.b;
                                                    v6f M = v6f.M(pm9.class);
                                                    M.H = lscVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList3.add(M);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = fj6.M0(2131749876, null);
                                                int i5 = km9.b;
                                                v6f M2 = v6f.M(km9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            xm9 xm9Var3 = fn9Var3.d;
                                            boolean isEmpty2 = xm9Var3.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                jsc jscVar = (jsc) obj4;
                                                boolean z5 = isEmpty2 || xm9Var3.n.contains(Integer.valueOf(jscVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || jscVar.name.toLowerCase().startsWith(lowerCase2) || jscVar.name.toLowerCase().startsWith(N32) || y69.s(" ", lowerCase2, jscVar.name.toLowerCase()) || jscVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) xm9Var3.q.get(Integer.valueOf(jscVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = hm9.b;
                                                    v6f M3 = v6f.M(hm9.class);
                                                    M3.H = jscVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = fj6.M0(2131749882, null);
                                                int i8 = km9.b;
                                                v6f M4 = v6f.M(km9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            boolean isEmpty3 = xm9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                psc pscVar = (psc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!xm9Var4.o.contains(Long.valueOf(pscVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || pscVar.name.toLowerCase().startsWith(lowerCase3) || pscVar.name.toLowerCase().startsWith(N33) || y69.s(" ", lowerCase3, pscVar.name.toLowerCase()) || pscVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num32 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                            ?? intValue3 = num32 != null ? z : num32.intValue();
                                                            int i102 = sm9.b;
                                                            v6f M52 = v6f.M(sm9.class);
                                                            M52.H = pscVar;
                                                            M52.m = lowerCase3;
                                                            M52.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M52.N(z2);
                                                            arrayList5.add(M52);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num322 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                if (num322 != null) {
                                                }
                                                int i1022 = sm9.b;
                                                v6f M522 = v6f.M(sm9.class);
                                                M522.H = pscVar;
                                                M522.m = lowerCase3;
                                                M522.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M522.N(z2);
                                                arrayList5.add(M522);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = fj6.M0(2131749874, null);
                                                int i11 = km9.b;
                                                v6f M6 = v6f.M(km9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new sbf() { // from class: an9
                                @Override // sbf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    h16 h16Var22 = h16Var2;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var3 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var3.i.size());
                                            xm9Var3.s();
                                            h16Var22.v();
                                            break;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            break;
                                    }
                                }
                            }, null, gn9Var.K0, (byte) 3);
                            j64Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            ane.s(imageView2, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var2 = new ox3(context3, gn9Var.K0);
                            ox3Var2.setTextSize(1, 16.0f);
                            ox3Var2.setInputType(573441);
                            ox3Var2.setRawInputType(573441);
                            ane.D(ox3Var2, yle.u6, gn9Var.K0);
                            ane.l(ox3Var2, 30, yle.A6, gn9Var.K0);
                            ox3Var2.setCursorSize(nm.M(19.0f));
                            ox3Var2.setCursorWidth(1.5f);
                            ox3Var2.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var2, yle.y8, gn9Var.K0);
                            ox3Var2.setBackground(null);
                            frameLayout2.addView(ox3Var2, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var2.addTextChangedListener(new q00(strArr2, j64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                h16Var2.r(frameLayout2, euh.o(-1, 44));
                                h16Var2.k();
                            }
                            if (!xm9Var2.n.isEmpty()) {
                                h16Var2.b(R.drawable.msg_select, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 1), false);
                            }
                            h16Var2.q(j64Var2);
                            h16Var2.c0();
                            break;
                        }
                        break;
                    default:
                        xm9 xm9Var3 = fn9Var2.d;
                        if (!xm9Var3.j.isEmpty()) {
                            final h16 h16Var3 = new h16(gn9Var.c, gn9Var.K0, gn9Var.X1, false, true, false);
                            h16Var3.t = false;
                            h16Var3.q0 = true;
                            h16Var3.d0(0.0f, nm.M(-8.0f));
                            h16Var3.i0 = true;
                            h16Var3.p = new hp1(h16Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(xm9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: ym9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            j64 j64Var3 = new j64(context4, gn9Var.a, 0, false, new nbf() { // from class: zm9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // nbf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b6;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList3;
                                    fn9 fn9Var3 = fn9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            boolean isEmpty = xm9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                lsc lscVar = (lsc) obj3;
                                                boolean z4 = isEmpty || xm9Var22.m.contains(Long.valueOf(lscVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || lscVar.name.toLowerCase().startsWith(lowerCase) || lscVar.name.toLowerCase().startsWith(N3) || y69.s(" ", lowerCase, lscVar.name.toLowerCase()) || lscVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) xm9Var22.p.get(Long.valueOf(lscVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = pm9.b;
                                                    v6f M = v6f.M(pm9.class);
                                                    M.H = lscVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = fj6.M0(2131749876, null);
                                                int i5 = km9.b;
                                                v6f M2 = v6f.M(km9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            boolean isEmpty2 = xm9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                jsc jscVar = (jsc) obj4;
                                                boolean z5 = isEmpty2 || xm9Var32.n.contains(Integer.valueOf(jscVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || jscVar.name.toLowerCase().startsWith(lowerCase2) || jscVar.name.toLowerCase().startsWith(N32) || y69.s(" ", lowerCase2, jscVar.name.toLowerCase()) || jscVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) xm9Var32.q.get(Integer.valueOf(jscVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = hm9.b;
                                                    v6f M3 = v6f.M(hm9.class);
                                                    M3.H = jscVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = fj6.M0(2131749882, null);
                                                int i8 = km9.b;
                                                v6f M4 = v6f.M(km9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            boolean isEmpty3 = xm9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                psc pscVar = (psc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!xm9Var4.o.contains(Long.valueOf(pscVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || pscVar.name.toLowerCase().startsWith(lowerCase3) || pscVar.name.toLowerCase().startsWith(N33) || y69.s(" ", lowerCase3, pscVar.name.toLowerCase()) || pscVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num322 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                            ?? intValue3 = num322 != null ? z : num322.intValue();
                                                            int i1022 = sm9.b;
                                                            v6f M522 = v6f.M(sm9.class);
                                                            M522.H = pscVar;
                                                            M522.m = lowerCase3;
                                                            M522.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M522.N(z2);
                                                            arrayList5.add(M522);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num3222 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                if (num3222 != null) {
                                                }
                                                int i10222 = sm9.b;
                                                v6f M5222 = v6f.M(sm9.class);
                                                M5222.H = pscVar;
                                                M5222.m = lowerCase3;
                                                M5222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M5222.N(z2);
                                                arrayList5.add(M5222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = fj6.M0(2131749874, null);
                                                int i11 = km9.b;
                                                v6f M6 = v6f.M(km9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new sbf() { // from class: an9
                                @Override // sbf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    h16 h16Var22 = h16Var3;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            break;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            break;
                                    }
                                }
                            }, null, gn9Var.K0, (byte) 4);
                            j64Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            ane.s(imageView3, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var3 = new ox3(context4, gn9Var.K0);
                            ox3Var3.setTextSize(1, 16.0f);
                            ox3Var3.setInputType(573441);
                            ox3Var3.setRawInputType(573441);
                            ane.D(ox3Var3, yle.u6, gn9Var.K0);
                            ane.l(ox3Var3, 30, yle.A6, gn9Var.K0);
                            ox3Var3.setCursorSize(nm.M(19.0f));
                            ox3Var3.setCursorWidth(1.5f);
                            ox3Var3.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var3, yle.y8, gn9Var.K0);
                            ox3Var3.setBackground(null);
                            frameLayout3.addView(ox3Var3, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var3.addTextChangedListener(new q00(strArr3, j64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                h16Var3.r(frameLayout3, euh.o(-1, 44));
                                h16Var3.k();
                            }
                            if (!xm9Var3.o.isEmpty()) {
                                h16Var3.b(R.drawable.msg_select, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 2), false);
                            }
                            h16Var3.q(j64Var3);
                            h16Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        mm9 mm9Var3 = new mm9(context, this.K0);
        this.W1 = mm9Var3;
        mm9Var3.setValue(fj6.M0(2131750268, null));
        linearLayout.addView(mm9Var3, euh.t(-2, -2, 16, 0, 0, 6, 0));
        final byte b3 = 1;
        mm9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: en9
            public final /* synthetic */ gn9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                final fn9 fn9Var2 = fn9Var;
                gn9 gn9Var = this.b;
                switch (b32) {
                    case 0:
                        xm9 xm9Var = fn9Var2.d;
                        if (!xm9Var.h.isEmpty()) {
                            final h16 h16Var = new h16(gn9Var.c, gn9Var.K0, gn9Var.V1, false, true, false);
                            h16Var.t = false;
                            h16Var.q0 = true;
                            h16Var.d0(0.0f, nm.M(-8.0f));
                            h16Var.i0 = true;
                            h16Var.p = new hp1(h16Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(xm9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: ym9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i = gn9Var.a;
                            Context context2 = context;
                            j64 j64Var = new j64(context2, i, 0, false, new nbf() { // from class: zm9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // nbf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b4;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList;
                                    fn9 fn9Var3 = fn9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            boolean isEmpty = xm9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                lsc lscVar = (lsc) obj3;
                                                boolean z4 = isEmpty || xm9Var22.m.contains(Long.valueOf(lscVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || lscVar.name.toLowerCase().startsWith(lowerCase) || lscVar.name.toLowerCase().startsWith(N3) || y69.s(" ", lowerCase, lscVar.name.toLowerCase()) || lscVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) xm9Var22.p.get(Long.valueOf(lscVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = pm9.b;
                                                    v6f M = v6f.M(pm9.class);
                                                    M.H = lscVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = fj6.M0(2131749876, null);
                                                int i5 = km9.b;
                                                v6f M2 = v6f.M(km9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            boolean isEmpty2 = xm9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                jsc jscVar = (jsc) obj4;
                                                boolean z5 = isEmpty2 || xm9Var32.n.contains(Integer.valueOf(jscVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || jscVar.name.toLowerCase().startsWith(lowerCase2) || jscVar.name.toLowerCase().startsWith(N32) || y69.s(" ", lowerCase2, jscVar.name.toLowerCase()) || jscVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) xm9Var32.q.get(Integer.valueOf(jscVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = hm9.b;
                                                    v6f M3 = v6f.M(hm9.class);
                                                    M3.H = jscVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = fj6.M0(2131749882, null);
                                                int i8 = km9.b;
                                                v6f M4 = v6f.M(km9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            boolean isEmpty3 = xm9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                psc pscVar = (psc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!xm9Var4.o.contains(Long.valueOf(pscVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || pscVar.name.toLowerCase().startsWith(lowerCase3) || pscVar.name.toLowerCase().startsWith(N33) || y69.s(" ", lowerCase3, pscVar.name.toLowerCase()) || pscVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num3222 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                            ?? intValue3 = num3222 != null ? z : num3222.intValue();
                                                            int i10222 = sm9.b;
                                                            v6f M5222 = v6f.M(sm9.class);
                                                            M5222.H = pscVar;
                                                            M5222.m = lowerCase3;
                                                            M5222.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M5222.N(z2);
                                                            arrayList5.add(M5222);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num32222 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                if (num32222 != null) {
                                                }
                                                int i102222 = sm9.b;
                                                v6f M52222 = v6f.M(sm9.class);
                                                M52222.H = pscVar;
                                                M52222.m = lowerCase3;
                                                M52222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M52222.N(z2);
                                                arrayList5.add(M52222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = fj6.M0(2131749874, null);
                                                int i11 = km9.b;
                                                v6f M6 = v6f.M(km9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new sbf() { // from class: an9
                                @Override // sbf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    h16 h16Var22 = h16Var;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            break;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            break;
                                    }
                                }
                            }, null, gn9Var.K0, (byte) 2);
                            j64Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            ane.s(imageView, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var = new ox3(context2, gn9Var.K0);
                            ox3Var.setTextSize(1, 16.0f);
                            ox3Var.setInputType(573441);
                            ox3Var.setRawInputType(573441);
                            ane.D(ox3Var, yle.u6, gn9Var.K0);
                            ane.l(ox3Var, 30, yle.A6, gn9Var.K0);
                            ox3Var.setCursorSize(nm.M(19.0f));
                            ox3Var.setCursorWidth(1.5f);
                            ox3Var.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var, yle.y8, gn9Var.K0);
                            ox3Var.setBackground(null);
                            frameLayout.addView(ox3Var, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var.addTextChangedListener(new q00(strArr, j64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                h16Var.r(frameLayout, euh.o(-1, 44));
                                h16Var.k();
                            }
                            if (!xm9Var.m.isEmpty()) {
                                h16Var.b(R.drawable.msg_select, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 0), false);
                            }
                            h16Var.q(j64Var);
                            h16Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        xm9 xm9Var2 = fn9Var2.d;
                        if (!xm9Var2.i.isEmpty()) {
                            final h16 h16Var2 = new h16(gn9Var.c, gn9Var.K0, gn9Var.W1, false, true, false);
                            h16Var2.t = false;
                            h16Var2.q0 = true;
                            h16Var2.d0(0.0f, nm.M(-8.0f));
                            h16Var2.i0 = true;
                            h16Var2.p = new hp1(h16Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(xm9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: ym9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i3 = gn9Var.a;
                            Context context3 = context;
                            j64 j64Var2 = new j64(context3, i3, 0, false, new nbf() { // from class: zm9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // nbf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b5;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList2;
                                    fn9 fn9Var3 = fn9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            boolean isEmpty = xm9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                lsc lscVar = (lsc) obj3;
                                                boolean z4 = isEmpty || xm9Var22.m.contains(Long.valueOf(lscVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || lscVar.name.toLowerCase().startsWith(lowerCase) || lscVar.name.toLowerCase().startsWith(N3) || y69.s(" ", lowerCase, lscVar.name.toLowerCase()) || lscVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) xm9Var22.p.get(Long.valueOf(lscVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = pm9.b;
                                                    v6f M = v6f.M(pm9.class);
                                                    M.H = lscVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = fj6.M0(2131749876, null);
                                                int i5 = km9.b;
                                                v6f M2 = v6f.M(km9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            boolean isEmpty2 = xm9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                jsc jscVar = (jsc) obj4;
                                                boolean z5 = isEmpty2 || xm9Var32.n.contains(Integer.valueOf(jscVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || jscVar.name.toLowerCase().startsWith(lowerCase2) || jscVar.name.toLowerCase().startsWith(N32) || y69.s(" ", lowerCase2, jscVar.name.toLowerCase()) || jscVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) xm9Var32.q.get(Integer.valueOf(jscVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = hm9.b;
                                                    v6f M3 = v6f.M(hm9.class);
                                                    M3.H = jscVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = fj6.M0(2131749882, null);
                                                int i8 = km9.b;
                                                v6f M4 = v6f.M(km9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            boolean isEmpty3 = xm9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                psc pscVar = (psc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!xm9Var4.o.contains(Long.valueOf(pscVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || pscVar.name.toLowerCase().startsWith(lowerCase3) || pscVar.name.toLowerCase().startsWith(N33) || y69.s(" ", lowerCase3, pscVar.name.toLowerCase()) || pscVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num32222 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                            ?? intValue3 = num32222 != null ? z : num32222.intValue();
                                                            int i102222 = sm9.b;
                                                            v6f M52222 = v6f.M(sm9.class);
                                                            M52222.H = pscVar;
                                                            M52222.m = lowerCase3;
                                                            M52222.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M52222.N(z2);
                                                            arrayList5.add(M52222);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num322222 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                if (num322222 != null) {
                                                }
                                                int i1022222 = sm9.b;
                                                v6f M522222 = v6f.M(sm9.class);
                                                M522222.H = pscVar;
                                                M522222.m = lowerCase3;
                                                M522222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M522222.N(z2);
                                                arrayList5.add(M522222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = fj6.M0(2131749874, null);
                                                int i11 = km9.b;
                                                v6f M6 = v6f.M(km9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new sbf() { // from class: an9
                                @Override // sbf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    h16 h16Var22 = h16Var2;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            break;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            break;
                                    }
                                }
                            }, null, gn9Var.K0, (byte) 3);
                            j64Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            ane.s(imageView2, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var2 = new ox3(context3, gn9Var.K0);
                            ox3Var2.setTextSize(1, 16.0f);
                            ox3Var2.setInputType(573441);
                            ox3Var2.setRawInputType(573441);
                            ane.D(ox3Var2, yle.u6, gn9Var.K0);
                            ane.l(ox3Var2, 30, yle.A6, gn9Var.K0);
                            ox3Var2.setCursorSize(nm.M(19.0f));
                            ox3Var2.setCursorWidth(1.5f);
                            ox3Var2.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var2, yle.y8, gn9Var.K0);
                            ox3Var2.setBackground(null);
                            frameLayout2.addView(ox3Var2, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var2.addTextChangedListener(new q00(strArr2, j64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                h16Var2.r(frameLayout2, euh.o(-1, 44));
                                h16Var2.k();
                            }
                            if (!xm9Var2.n.isEmpty()) {
                                h16Var2.b(R.drawable.msg_select, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 1), false);
                            }
                            h16Var2.q(j64Var2);
                            h16Var2.c0();
                            break;
                        }
                        break;
                    default:
                        xm9 xm9Var3 = fn9Var2.d;
                        if (!xm9Var3.j.isEmpty()) {
                            final h16 h16Var3 = new h16(gn9Var.c, gn9Var.K0, gn9Var.X1, false, true, false);
                            h16Var3.t = false;
                            h16Var3.q0 = true;
                            h16Var3.d0(0.0f, nm.M(-8.0f));
                            h16Var3.i0 = true;
                            h16Var3.p = new hp1(h16Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(xm9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: ym9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            j64 j64Var3 = new j64(context4, gn9Var.a, 0, false, new nbf() { // from class: zm9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // nbf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b6;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList3;
                                    fn9 fn9Var3 = fn9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            boolean isEmpty = xm9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                lsc lscVar = (lsc) obj3;
                                                boolean z4 = isEmpty || xm9Var22.m.contains(Long.valueOf(lscVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || lscVar.name.toLowerCase().startsWith(lowerCase) || lscVar.name.toLowerCase().startsWith(N3) || y69.s(" ", lowerCase, lscVar.name.toLowerCase()) || lscVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) xm9Var22.p.get(Long.valueOf(lscVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = pm9.b;
                                                    v6f M = v6f.M(pm9.class);
                                                    M.H = lscVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = fj6.M0(2131749876, null);
                                                int i5 = km9.b;
                                                v6f M2 = v6f.M(km9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            boolean isEmpty2 = xm9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                jsc jscVar = (jsc) obj4;
                                                boolean z5 = isEmpty2 || xm9Var32.n.contains(Integer.valueOf(jscVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || jscVar.name.toLowerCase().startsWith(lowerCase2) || jscVar.name.toLowerCase().startsWith(N32) || y69.s(" ", lowerCase2, jscVar.name.toLowerCase()) || jscVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) xm9Var32.q.get(Integer.valueOf(jscVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = hm9.b;
                                                    v6f M3 = v6f.M(hm9.class);
                                                    M3.H = jscVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = fj6.M0(2131749882, null);
                                                int i8 = km9.b;
                                                v6f M4 = v6f.M(km9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            boolean isEmpty3 = xm9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                psc pscVar = (psc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!xm9Var4.o.contains(Long.valueOf(pscVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || pscVar.name.toLowerCase().startsWith(lowerCase3) || pscVar.name.toLowerCase().startsWith(N33) || y69.s(" ", lowerCase3, pscVar.name.toLowerCase()) || pscVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num322222 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                            ?? intValue3 = num322222 != null ? z : num322222.intValue();
                                                            int i1022222 = sm9.b;
                                                            v6f M522222 = v6f.M(sm9.class);
                                                            M522222.H = pscVar;
                                                            M522222.m = lowerCase3;
                                                            M522222.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M522222.N(z2);
                                                            arrayList5.add(M522222);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num3222222 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                if (num3222222 != null) {
                                                }
                                                int i10222222 = sm9.b;
                                                v6f M5222222 = v6f.M(sm9.class);
                                                M5222222.H = pscVar;
                                                M5222222.m = lowerCase3;
                                                M5222222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M5222222.N(z2);
                                                arrayList5.add(M5222222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = fj6.M0(2131749874, null);
                                                int i11 = km9.b;
                                                v6f M6 = v6f.M(km9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new sbf() { // from class: an9
                                @Override // sbf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    h16 h16Var22 = h16Var3;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            break;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            break;
                                    }
                                }
                            }, null, gn9Var.K0, (byte) 4);
                            j64Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            ane.s(imageView3, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var3 = new ox3(context4, gn9Var.K0);
                            ox3Var3.setTextSize(1, 16.0f);
                            ox3Var3.setInputType(573441);
                            ox3Var3.setRawInputType(573441);
                            ane.D(ox3Var3, yle.u6, gn9Var.K0);
                            ane.l(ox3Var3, 30, yle.A6, gn9Var.K0);
                            ox3Var3.setCursorSize(nm.M(19.0f));
                            ox3Var3.setCursorWidth(1.5f);
                            ox3Var3.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var3, yle.y8, gn9Var.K0);
                            ox3Var3.setBackground(null);
                            frameLayout3.addView(ox3Var3, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var3.addTextChangedListener(new q00(strArr3, j64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                h16Var3.r(frameLayout3, euh.o(-1, 44));
                                h16Var3.k();
                            }
                            if (!xm9Var3.o.isEmpty()) {
                                h16Var3.b(R.drawable.msg_select, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 2), false);
                            }
                            h16Var3.q(j64Var3);
                            h16Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        mm9 mm9Var4 = new mm9(context, this.K0);
        this.X1 = mm9Var4;
        mm9Var4.setValue(fj6.M0(2131750260, null));
        linearLayout.addView(mm9Var4, euh.t(-2, -2, 16, 0, 0, 0, 0));
        mm9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: en9
            public final /* synthetic */ gn9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                final fn9 fn9Var2 = fn9Var;
                gn9 gn9Var = this.b;
                switch (b32) {
                    case 0:
                        xm9 xm9Var = fn9Var2.d;
                        if (!xm9Var.h.isEmpty()) {
                            final h16 h16Var = new h16(gn9Var.c, gn9Var.K0, gn9Var.V1, false, true, false);
                            h16Var.t = false;
                            h16Var.q0 = true;
                            h16Var.d0(0.0f, nm.M(-8.0f));
                            h16Var.i0 = true;
                            h16Var.p = new hp1(h16Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(xm9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: ym9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i = gn9Var.a;
                            Context context2 = context;
                            j64 j64Var = new j64(context2, i, 0, false, new nbf() { // from class: zm9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // nbf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b4;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList;
                                    fn9 fn9Var3 = fn9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            boolean isEmpty = xm9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                lsc lscVar = (lsc) obj3;
                                                boolean z4 = isEmpty || xm9Var22.m.contains(Long.valueOf(lscVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || lscVar.name.toLowerCase().startsWith(lowerCase) || lscVar.name.toLowerCase().startsWith(N3) || y69.s(" ", lowerCase, lscVar.name.toLowerCase()) || lscVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) xm9Var22.p.get(Long.valueOf(lscVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = pm9.b;
                                                    v6f M = v6f.M(pm9.class);
                                                    M.H = lscVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = fj6.M0(2131749876, null);
                                                int i5 = km9.b;
                                                v6f M2 = v6f.M(km9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            boolean isEmpty2 = xm9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                jsc jscVar = (jsc) obj4;
                                                boolean z5 = isEmpty2 || xm9Var32.n.contains(Integer.valueOf(jscVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || jscVar.name.toLowerCase().startsWith(lowerCase2) || jscVar.name.toLowerCase().startsWith(N32) || y69.s(" ", lowerCase2, jscVar.name.toLowerCase()) || jscVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) xm9Var32.q.get(Integer.valueOf(jscVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = hm9.b;
                                                    v6f M3 = v6f.M(hm9.class);
                                                    M3.H = jscVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = fj6.M0(2131749882, null);
                                                int i8 = km9.b;
                                                v6f M4 = v6f.M(km9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            boolean isEmpty3 = xm9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                psc pscVar = (psc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!xm9Var4.o.contains(Long.valueOf(pscVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || pscVar.name.toLowerCase().startsWith(lowerCase3) || pscVar.name.toLowerCase().startsWith(N33) || y69.s(" ", lowerCase3, pscVar.name.toLowerCase()) || pscVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num3222222 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                            ?? intValue3 = num3222222 != null ? z : num3222222.intValue();
                                                            int i10222222 = sm9.b;
                                                            v6f M5222222 = v6f.M(sm9.class);
                                                            M5222222.H = pscVar;
                                                            M5222222.m = lowerCase3;
                                                            M5222222.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M5222222.N(z2);
                                                            arrayList5.add(M5222222);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num32222222 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                if (num32222222 != null) {
                                                }
                                                int i102222222 = sm9.b;
                                                v6f M52222222 = v6f.M(sm9.class);
                                                M52222222.H = pscVar;
                                                M52222222.m = lowerCase3;
                                                M52222222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M52222222.N(z2);
                                                arrayList5.add(M52222222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = fj6.M0(2131749874, null);
                                                int i11 = km9.b;
                                                v6f M6 = v6f.M(km9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new sbf() { // from class: an9
                                @Override // sbf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    h16 h16Var22 = h16Var;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            break;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            break;
                                    }
                                }
                            }, null, gn9Var.K0, (byte) 2);
                            j64Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            ane.s(imageView, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var = new ox3(context2, gn9Var.K0);
                            ox3Var.setTextSize(1, 16.0f);
                            ox3Var.setInputType(573441);
                            ox3Var.setRawInputType(573441);
                            ane.D(ox3Var, yle.u6, gn9Var.K0);
                            ane.l(ox3Var, 30, yle.A6, gn9Var.K0);
                            ox3Var.setCursorSize(nm.M(19.0f));
                            ox3Var.setCursorWidth(1.5f);
                            ox3Var.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var, yle.y8, gn9Var.K0);
                            ox3Var.setBackground(null);
                            frameLayout.addView(ox3Var, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var.addTextChangedListener(new q00(strArr, j64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                h16Var.r(frameLayout, euh.o(-1, 44));
                                h16Var.k();
                            }
                            if (!xm9Var.m.isEmpty()) {
                                h16Var.b(R.drawable.msg_select, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 0), false);
                            }
                            h16Var.q(j64Var);
                            h16Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        xm9 xm9Var2 = fn9Var2.d;
                        if (!xm9Var2.i.isEmpty()) {
                            final h16 h16Var2 = new h16(gn9Var.c, gn9Var.K0, gn9Var.W1, false, true, false);
                            h16Var2.t = false;
                            h16Var2.q0 = true;
                            h16Var2.d0(0.0f, nm.M(-8.0f));
                            h16Var2.i0 = true;
                            h16Var2.p = new hp1(h16Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(xm9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: ym9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i3 = gn9Var.a;
                            Context context3 = context;
                            j64 j64Var2 = new j64(context3, i3, 0, false, new nbf() { // from class: zm9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // nbf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b5;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList2;
                                    fn9 fn9Var3 = fn9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            boolean isEmpty = xm9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                lsc lscVar = (lsc) obj3;
                                                boolean z4 = isEmpty || xm9Var22.m.contains(Long.valueOf(lscVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || lscVar.name.toLowerCase().startsWith(lowerCase) || lscVar.name.toLowerCase().startsWith(N3) || y69.s(" ", lowerCase, lscVar.name.toLowerCase()) || lscVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) xm9Var22.p.get(Long.valueOf(lscVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = pm9.b;
                                                    v6f M = v6f.M(pm9.class);
                                                    M.H = lscVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = fj6.M0(2131749876, null);
                                                int i5 = km9.b;
                                                v6f M2 = v6f.M(km9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            boolean isEmpty2 = xm9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                jsc jscVar = (jsc) obj4;
                                                boolean z5 = isEmpty2 || xm9Var32.n.contains(Integer.valueOf(jscVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || jscVar.name.toLowerCase().startsWith(lowerCase2) || jscVar.name.toLowerCase().startsWith(N32) || y69.s(" ", lowerCase2, jscVar.name.toLowerCase()) || jscVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) xm9Var32.q.get(Integer.valueOf(jscVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = hm9.b;
                                                    v6f M3 = v6f.M(hm9.class);
                                                    M3.H = jscVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = fj6.M0(2131749882, null);
                                                int i8 = km9.b;
                                                v6f M4 = v6f.M(km9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            boolean isEmpty3 = xm9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                psc pscVar = (psc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!xm9Var4.o.contains(Long.valueOf(pscVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || pscVar.name.toLowerCase().startsWith(lowerCase3) || pscVar.name.toLowerCase().startsWith(N33) || y69.s(" ", lowerCase3, pscVar.name.toLowerCase()) || pscVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num32222222 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                            ?? intValue3 = num32222222 != null ? z : num32222222.intValue();
                                                            int i102222222 = sm9.b;
                                                            v6f M52222222 = v6f.M(sm9.class);
                                                            M52222222.H = pscVar;
                                                            M52222222.m = lowerCase3;
                                                            M52222222.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M52222222.N(z2);
                                                            arrayList5.add(M52222222);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num322222222 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                if (num322222222 != null) {
                                                }
                                                int i1022222222 = sm9.b;
                                                v6f M522222222 = v6f.M(sm9.class);
                                                M522222222.H = pscVar;
                                                M522222222.m = lowerCase3;
                                                M522222222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M522222222.N(z2);
                                                arrayList5.add(M522222222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = fj6.M0(2131749874, null);
                                                int i11 = km9.b;
                                                v6f M6 = v6f.M(km9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new sbf() { // from class: an9
                                @Override // sbf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    h16 h16Var22 = h16Var2;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            break;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            break;
                                    }
                                }
                            }, null, gn9Var.K0, (byte) 3);
                            j64Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            ane.s(imageView2, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var2 = new ox3(context3, gn9Var.K0);
                            ox3Var2.setTextSize(1, 16.0f);
                            ox3Var2.setInputType(573441);
                            ox3Var2.setRawInputType(573441);
                            ane.D(ox3Var2, yle.u6, gn9Var.K0);
                            ane.l(ox3Var2, 30, yle.A6, gn9Var.K0);
                            ox3Var2.setCursorSize(nm.M(19.0f));
                            ox3Var2.setCursorWidth(1.5f);
                            ox3Var2.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var2, yle.y8, gn9Var.K0);
                            ox3Var2.setBackground(null);
                            frameLayout2.addView(ox3Var2, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var2.addTextChangedListener(new q00(strArr2, j64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                h16Var2.r(frameLayout2, euh.o(-1, 44));
                                h16Var2.k();
                            }
                            if (!xm9Var2.n.isEmpty()) {
                                h16Var2.b(R.drawable.msg_select, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 1), false);
                            }
                            h16Var2.q(j64Var2);
                            h16Var2.c0();
                            break;
                        }
                        break;
                    default:
                        xm9 xm9Var3 = fn9Var2.d;
                        if (!xm9Var3.j.isEmpty()) {
                            final h16 h16Var3 = new h16(gn9Var.c, gn9Var.K0, gn9Var.X1, false, true, false);
                            h16Var3.t = false;
                            h16Var3.q0 = true;
                            h16Var3.d0(0.0f, nm.M(-8.0f));
                            h16Var3.i0 = true;
                            h16Var3.p = new hp1(h16Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(xm9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: ym9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            j64 j64Var3 = new j64(context4, gn9Var.a, 0, false, new nbf() { // from class: zm9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // nbf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b6;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList3;
                                    fn9 fn9Var3 = fn9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            boolean isEmpty = xm9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                lsc lscVar = (lsc) obj3;
                                                boolean z4 = isEmpty || xm9Var22.m.contains(Long.valueOf(lscVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || lscVar.name.toLowerCase().startsWith(lowerCase) || lscVar.name.toLowerCase().startsWith(N3) || y69.s(" ", lowerCase, lscVar.name.toLowerCase()) || lscVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) xm9Var22.p.get(Long.valueOf(lscVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = pm9.b;
                                                    v6f M = v6f.M(pm9.class);
                                                    M.H = lscVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = fj6.M0(2131749876, null);
                                                int i5 = km9.b;
                                                v6f M2 = v6f.M(km9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            boolean isEmpty2 = xm9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                jsc jscVar = (jsc) obj4;
                                                boolean z5 = isEmpty2 || xm9Var32.n.contains(Integer.valueOf(jscVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || jscVar.name.toLowerCase().startsWith(lowerCase2) || jscVar.name.toLowerCase().startsWith(N32) || y69.s(" ", lowerCase2, jscVar.name.toLowerCase()) || jscVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) xm9Var32.q.get(Integer.valueOf(jscVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = hm9.b;
                                                    v6f M3 = v6f.M(hm9.class);
                                                    M3.H = jscVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = fj6.M0(2131749882, null);
                                                int i8 = km9.b;
                                                v6f M4 = v6f.M(km9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            boolean isEmpty3 = xm9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                psc pscVar = (psc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!xm9Var4.o.contains(Long.valueOf(pscVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || pscVar.name.toLowerCase().startsWith(lowerCase3) || pscVar.name.toLowerCase().startsWith(N33) || y69.s(" ", lowerCase3, pscVar.name.toLowerCase()) || pscVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num322222222 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                            ?? intValue3 = num322222222 != null ? z : num322222222.intValue();
                                                            int i1022222222 = sm9.b;
                                                            v6f M522222222 = v6f.M(sm9.class);
                                                            M522222222.H = pscVar;
                                                            M522222222.m = lowerCase3;
                                                            M522222222.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M522222222.N(z2);
                                                            arrayList5.add(M522222222);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num3222222222 = (Integer) xm9Var4.r.get(Long.valueOf(pscVar.document.id));
                                                if (num3222222222 != null) {
                                                }
                                                int i10222222222 = sm9.b;
                                                v6f M5222222222 = v6f.M(sm9.class);
                                                M5222222222.H = pscVar;
                                                M5222222222.m = lowerCase3;
                                                M5222222222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M5222222222.N(z2);
                                                arrayList5.add(M5222222222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = fj6.M0(2131749874, null);
                                                int i11 = km9.b;
                                                v6f M6 = v6f.M(km9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new sbf() { // from class: an9
                                @Override // sbf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    h16 h16Var22 = h16Var3;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            break;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            break;
                                    }
                                }
                            }, null, gn9Var.K0, (byte) 4);
                            j64Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            ane.s(imageView3, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var3 = new ox3(context4, gn9Var.K0);
                            ox3Var3.setTextSize(1, 16.0f);
                            ox3Var3.setInputType(573441);
                            ox3Var3.setRawInputType(573441);
                            ane.D(ox3Var3, yle.u6, gn9Var.K0);
                            ane.l(ox3Var3, 30, yle.A6, gn9Var.K0);
                            ox3Var3.setCursorSize(nm.M(19.0f));
                            ox3Var3.setCursorWidth(1.5f);
                            ox3Var3.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var3, yle.y8, gn9Var.K0);
                            ox3Var3.setBackground(null);
                            frameLayout3.addView(ox3Var3, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var3.addTextChangedListener(new q00(strArr3, j64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                h16Var3.r(frameLayout3, euh.o(-1, 44));
                                h16Var3.k();
                            }
                            if (!xm9Var3.o.isEmpty()) {
                                h16Var3.b(R.drawable.msg_select, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 2), false);
                            }
                            h16Var3.q(j64Var3);
                            h16Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        getContext();
        pd5 pd5Var = new pd5(3);
        pd5Var.O = new ts0(this, (byte) 16);
        this.m1.setLayoutManager(pd5Var);
        this.m1.setOnItemClickListener(new ve8((Object) this, (Object) fn9Var, (byte) 26));
        this.m1.setPadding(nm.M(8.0f) + this.v0, 0, nm.M(8.0f) + this.v0, 0);
        this.m1.setOnScrollListener(new xd7(this, (byte) 17));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        this.m1.setItemSelectorColorProvider(new s98((byte) 28));
        f3b f3bVar = new f3b(context);
        this.Y1 = f3bVar;
        int M = nm.M(20.0f);
        int M2 = nm.M(9.0f);
        f3bVar.h = M;
        f3bVar.n = M2;
        f3bVar.setRoundRadius(nm.M(22.0f));
        f3bVar.setFullRect(true);
        nm.o2(new fq9(f3bVar, (byte) 12), 12.0f, 12, new ArrayList());
        f3bVar.setPivotY(0.0f);
        this.c.addView(f3bVar, euh.e(-1, -2, 55));
        this.g2.O(false);
        fn9Var.h = new cn9(this, (byte) 1);
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        xb xbVar = new xb(this, ch9Var, getContext(), this.a, new ps8(this, (byte) 11), this.K0, (byte) 3);
        this.g2 = xbVar;
        return xbVar;
    }

    @Override // d01
    public final CharSequence F0() {
        String str = this.R1;
        return str != null ? str : fj6.M0(2131749634, null);
    }

    @Override // d01
    public final void K0(float f) {
        float y = this.b.getY() + f;
        f3b f3bVar = this.Y1;
        float measuredHeight = y - f3bVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + nm.M(8.0f)) / f3bVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / nm.O(128.0f))));
        }
        f3bVar.setScaleX(l);
        f3bVar.setScaleY(l);
        f3bVar.setAlpha(nm.B1(l, 0.5f, 1.0f));
        f3bVar.setTranslationY(measuredHeight);
    }

    public final void U0() {
        int U;
        v6f G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            ch9 ch9Var = this.m1;
            if (i >= ch9Var.getChildCount()) {
                break;
            }
            View childAt = ch9Var.getChildAt(i);
            if ((childAt instanceof lp4) && (U = RecyclerView.U(childAt) - 1) >= 0 && (G = this.g2.G(U)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        fn9 fn9Var = this.S1;
        if (z) {
            fn9Var.c.a();
        }
        if (z2) {
            fn9Var.d.r(false);
        }
    }
}
