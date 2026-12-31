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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class th9 extends sz0 {
    public static final /* synthetic */ int i2 = 0;
    public final String R1;
    public final sh9 S1;
    public final HorizontalScrollView T1;
    public final ah9 U1;
    public final ah9 V1;
    public final ah9 W1;
    public final ah9 X1;
    public final lwa Y1;
    public boolean Z1;
    public yua a2;
    public rua b2;
    public v62 c2;
    public bp1 d2;
    public final HashSet e2;
    public boolean f2;
    public zb g2;
    public boolean h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th9(final Context context, String str, final sh9 sh9Var) {
        super(2, (wue) null, context, false);
        final byte b = 2;
        final byte b2 = 0;
        this.e2 = new HashSet();
        this.D1 = pm.M(12.0f);
        D();
        this.R1 = str;
        this.S1 = sh9Var;
        this.n1.setTitle(E0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(pm.M(11.0f), pm.M(6.0f), pm.M(11.0f), pm.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.T1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        ah9 ah9Var = new ah9(context, this.K0);
        this.U1 = ah9Var;
        ah9Var.setSorting(sh9Var.d.s);
        linearLayout.addView(ah9Var, g2i.t(-2, -2, 16, 0, 0, 6, 0));
        ah9Var.setOnClickListener(new su8(this, sh9Var, (byte) 6));
        ah9 ah9Var2 = new ah9(context, this.K0);
        this.V1 = ah9Var2;
        ah9Var2.setValue(rf6.M0(2131750267, null));
        linearLayout.addView(ah9Var2, g2i.t(-2, -2, 16, 0, 0, 6, 0));
        ah9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: rh9
            public final /* synthetic */ th9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                final sh9 sh9Var2 = sh9Var;
                th9 th9Var = this.b;
                switch (b3) {
                    case 0:
                        kh9 kh9Var = sh9Var2.d;
                        if (!kh9Var.h.isEmpty()) {
                            final wx5 wx5Var = new wx5(th9Var.c, th9Var.K0, th9Var.V1, false, true, false);
                            wx5Var.t = false;
                            wx5Var.q0 = true;
                            wx5Var.d0(0.0f, pm.M(-8.0f));
                            wx5Var.i0 = true;
                            wx5Var.p = new po1(wx5Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(kh9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: lh9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b5) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i = th9Var.a;
                            Context context2 = context;
                            l44 l44Var = new l44(context2, i, 0, false, new rjf() { // from class: mh9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // rjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b5 = b4;
                                    boolean z3 = false;
                                    ArrayList arrayList2 = arrayList;
                                    sh9 sh9Var3 = sh9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            kh9 kh9Var2 = sh9Var3.d;
                                            boolean isEmpty = kh9Var2.m.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                vwc vwcVar = (vwc) obj3;
                                                boolean z4 = isEmpty || kh9Var2.m.contains(Long.valueOf(vwcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || vwcVar.name.toLowerCase().startsWith(lowerCase) || vwcVar.name.toLowerCase().startsWith(N3) || dd8.t(" ", lowerCase, vwcVar.name.toLowerCase()) || vwcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kh9Var2.p.get(Long.valueOf(vwcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dh9.b;
                                                    aff M = aff.M(dh9.class);
                                                    M.H = vwcVar;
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
                                                String M0 = rf6.M0(2131749876, null);
                                                int i5 = yg9.b;
                                                aff M2 = aff.M(yg9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            kh9 kh9Var3 = sh9Var3.d;
                                            boolean isEmpty2 = kh9Var3.n.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList2.get(i6);
                                                i6++;
                                                twc twcVar = (twc) obj4;
                                                boolean z5 = isEmpty2 || kh9Var3.n.contains(Integer.valueOf(twcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || twcVar.name.toLowerCase().startsWith(lowerCase2) || twcVar.name.toLowerCase().startsWith(N32) || dd8.t(" ", lowerCase2, twcVar.name.toLowerCase()) || twcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kh9Var3.q.get(Integer.valueOf(twcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vg9.b;
                                                    aff M3 = aff.M(vg9.class);
                                                    M3.H = twcVar;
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
                                                String M02 = rf6.M0(2131749882, null);
                                                int i8 = yg9.b;
                                                aff M4 = aff.M(yg9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            boolean isEmpty3 = kh9Var4.o.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList2.get(i9);
                                                i9++;
                                                zwc zwcVar = (zwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!kh9Var4.o.contains(Long.valueOf(zwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || zwcVar.name.toLowerCase().startsWith(lowerCase3) || zwcVar.name.toLowerCase().startsWith(N33) || dd8.t(" ", lowerCase3, zwcVar.name.toLowerCase()) || zwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num3 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                            ?? intValue3 = num3 != null ? z : num3.intValue();
                                                            int i10 = gh9.b;
                                                            aff M5 = aff.M(gh9.class);
                                                            M5.H = zwcVar;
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
                                                Integer num32 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                if (num32 != null) {
                                                }
                                                int i102 = gh9.b;
                                                aff M52 = aff.M(gh9.class);
                                                M52.H = zwcVar;
                                                M52.m = lowerCase3;
                                                M52.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M52.N(z2);
                                                arrayList5.add(M52);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = rf6.M0(2131749874, null);
                                                int i11 = yg9.b;
                                                aff M6 = aff.M(yg9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new wjf() { // from class: nh9
                                @Override // wjf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b5 = b4;
                                    wx5 wx5Var2 = wx5Var;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    switch (b5) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var2 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var2.h.size());
                                            kh9Var2.s();
                                            wx5Var2.v();
                                            break;
                                        case 1:
                                            int i3 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i3);
                                            kh9 kh9Var3 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var3.i.size());
                                            kh9Var3.s();
                                            wx5Var2.v();
                                            break;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var2.v();
                                            break;
                                    }
                                }
                            }, null, th9Var.K0, (byte) 2);
                            l44Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            bwe.s(imageView, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var = new xv3(context2, th9Var.K0);
                            xv3Var.setTextSize(1, 16.0f);
                            xv3Var.setInputType(573441);
                            xv3Var.setRawInputType(573441);
                            bwe.D(xv3Var, ave.u6, th9Var.K0);
                            bwe.l(xv3Var, 30, ave.A6, th9Var.K0);
                            xv3Var.setCursorSize(pm.M(19.0f));
                            xv3Var.setCursorWidth(1.5f);
                            xv3Var.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var, ave.y8, th9Var.K0);
                            xv3Var.setBackground(null);
                            frameLayout.addView(xv3Var, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var.addTextChangedListener(new m00(strArr, l44Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                wx5Var.r(frameLayout, g2i.o(-1, 44));
                                wx5Var.k();
                            }
                            if (!kh9Var.m.isEmpty()) {
                                wx5Var.b(R.drawable.msg_select, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 0), false);
                            }
                            wx5Var.q(l44Var);
                            wx5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        kh9 kh9Var2 = sh9Var2.d;
                        if (!kh9Var2.i.isEmpty()) {
                            final wx5 wx5Var2 = new wx5(th9Var.c, th9Var.K0, th9Var.W1, false, true, false);
                            wx5Var2.t = false;
                            wx5Var2.q0 = true;
                            wx5Var2.d0(0.0f, pm.M(-8.0f));
                            wx5Var2.i0 = true;
                            wx5Var2.p = new po1(wx5Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(kh9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: lh9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i3 = th9Var.a;
                            Context context3 = context;
                            l44 l44Var2 = new l44(context3, i3, 0, false, new rjf() { // from class: mh9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // rjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b5;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList2;
                                    sh9 sh9Var3 = sh9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            boolean isEmpty = kh9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                vwc vwcVar = (vwc) obj3;
                                                boolean z4 = isEmpty || kh9Var22.m.contains(Long.valueOf(vwcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || vwcVar.name.toLowerCase().startsWith(lowerCase) || vwcVar.name.toLowerCase().startsWith(N3) || dd8.t(" ", lowerCase, vwcVar.name.toLowerCase()) || vwcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kh9Var22.p.get(Long.valueOf(vwcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dh9.b;
                                                    aff M = aff.M(dh9.class);
                                                    M.H = vwcVar;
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
                                                String M0 = rf6.M0(2131749876, null);
                                                int i5 = yg9.b;
                                                aff M2 = aff.M(yg9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            kh9 kh9Var3 = sh9Var3.d;
                                            boolean isEmpty2 = kh9Var3.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                twc twcVar = (twc) obj4;
                                                boolean z5 = isEmpty2 || kh9Var3.n.contains(Integer.valueOf(twcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || twcVar.name.toLowerCase().startsWith(lowerCase2) || twcVar.name.toLowerCase().startsWith(N32) || dd8.t(" ", lowerCase2, twcVar.name.toLowerCase()) || twcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kh9Var3.q.get(Integer.valueOf(twcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vg9.b;
                                                    aff M3 = aff.M(vg9.class);
                                                    M3.H = twcVar;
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
                                                String M02 = rf6.M0(2131749882, null);
                                                int i8 = yg9.b;
                                                aff M4 = aff.M(yg9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            boolean isEmpty3 = kh9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                zwc zwcVar = (zwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!kh9Var4.o.contains(Long.valueOf(zwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || zwcVar.name.toLowerCase().startsWith(lowerCase3) || zwcVar.name.toLowerCase().startsWith(N33) || dd8.t(" ", lowerCase3, zwcVar.name.toLowerCase()) || zwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num32 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                            ?? intValue3 = num32 != null ? z : num32.intValue();
                                                            int i102 = gh9.b;
                                                            aff M52 = aff.M(gh9.class);
                                                            M52.H = zwcVar;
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
                                                Integer num322 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                if (num322 != null) {
                                                }
                                                int i1022 = gh9.b;
                                                aff M522 = aff.M(gh9.class);
                                                M522.H = zwcVar;
                                                M522.m = lowerCase3;
                                                M522.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M522.N(z2);
                                                arrayList5.add(M522);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = rf6.M0(2131749874, null);
                                                int i11 = yg9.b;
                                                aff M6 = aff.M(yg9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new wjf() { // from class: nh9
                                @Override // wjf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    wx5 wx5Var22 = wx5Var2;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var3 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var3.i.size());
                                            kh9Var3.s();
                                            wx5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            break;
                                    }
                                }
                            }, null, th9Var.K0, (byte) 3);
                            l44Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            bwe.s(imageView2, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var2 = new xv3(context3, th9Var.K0);
                            xv3Var2.setTextSize(1, 16.0f);
                            xv3Var2.setInputType(573441);
                            xv3Var2.setRawInputType(573441);
                            bwe.D(xv3Var2, ave.u6, th9Var.K0);
                            bwe.l(xv3Var2, 30, ave.A6, th9Var.K0);
                            xv3Var2.setCursorSize(pm.M(19.0f));
                            xv3Var2.setCursorWidth(1.5f);
                            xv3Var2.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var2, ave.y8, th9Var.K0);
                            xv3Var2.setBackground(null);
                            frameLayout2.addView(xv3Var2, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var2.addTextChangedListener(new m00(strArr2, l44Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                wx5Var2.r(frameLayout2, g2i.o(-1, 44));
                                wx5Var2.k();
                            }
                            if (!kh9Var2.n.isEmpty()) {
                                wx5Var2.b(R.drawable.msg_select, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 1), false);
                            }
                            wx5Var2.q(l44Var2);
                            wx5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        kh9 kh9Var3 = sh9Var2.d;
                        if (!kh9Var3.j.isEmpty()) {
                            final wx5 wx5Var3 = new wx5(th9Var.c, th9Var.K0, th9Var.X1, false, true, false);
                            wx5Var3.t = false;
                            wx5Var3.q0 = true;
                            wx5Var3.d0(0.0f, pm.M(-8.0f));
                            wx5Var3.i0 = true;
                            wx5Var3.p = new po1(wx5Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(kh9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: lh9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            l44 l44Var3 = new l44(context4, th9Var.a, 0, false, new rjf() { // from class: mh9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // rjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b6;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList3;
                                    sh9 sh9Var3 = sh9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            boolean isEmpty = kh9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                vwc vwcVar = (vwc) obj3;
                                                boolean z4 = isEmpty || kh9Var22.m.contains(Long.valueOf(vwcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || vwcVar.name.toLowerCase().startsWith(lowerCase) || vwcVar.name.toLowerCase().startsWith(N3) || dd8.t(" ", lowerCase, vwcVar.name.toLowerCase()) || vwcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kh9Var22.p.get(Long.valueOf(vwcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dh9.b;
                                                    aff M = aff.M(dh9.class);
                                                    M.H = vwcVar;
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
                                                String M0 = rf6.M0(2131749876, null);
                                                int i5 = yg9.b;
                                                aff M2 = aff.M(yg9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            boolean isEmpty2 = kh9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                twc twcVar = (twc) obj4;
                                                boolean z5 = isEmpty2 || kh9Var32.n.contains(Integer.valueOf(twcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || twcVar.name.toLowerCase().startsWith(lowerCase2) || twcVar.name.toLowerCase().startsWith(N32) || dd8.t(" ", lowerCase2, twcVar.name.toLowerCase()) || twcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kh9Var32.q.get(Integer.valueOf(twcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vg9.b;
                                                    aff M3 = aff.M(vg9.class);
                                                    M3.H = twcVar;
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
                                                String M02 = rf6.M0(2131749882, null);
                                                int i8 = yg9.b;
                                                aff M4 = aff.M(yg9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            boolean isEmpty3 = kh9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                zwc zwcVar = (zwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!kh9Var4.o.contains(Long.valueOf(zwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || zwcVar.name.toLowerCase().startsWith(lowerCase3) || zwcVar.name.toLowerCase().startsWith(N33) || dd8.t(" ", lowerCase3, zwcVar.name.toLowerCase()) || zwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num322 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                            ?? intValue3 = num322 != null ? z : num322.intValue();
                                                            int i1022 = gh9.b;
                                                            aff M522 = aff.M(gh9.class);
                                                            M522.H = zwcVar;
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
                                                Integer num3222 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                if (num3222 != null) {
                                                }
                                                int i10222 = gh9.b;
                                                aff M5222 = aff.M(gh9.class);
                                                M5222.H = zwcVar;
                                                M5222.m = lowerCase3;
                                                M5222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M5222.N(z2);
                                                arrayList5.add(M5222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = rf6.M0(2131749874, null);
                                                int i11 = yg9.b;
                                                aff M6 = aff.M(yg9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new wjf() { // from class: nh9
                                @Override // wjf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    wx5 wx5Var22 = wx5Var3;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            break;
                                    }
                                }
                            }, null, th9Var.K0, (byte) 4);
                            l44Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            bwe.s(imageView3, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var3 = new xv3(context4, th9Var.K0);
                            xv3Var3.setTextSize(1, 16.0f);
                            xv3Var3.setInputType(573441);
                            xv3Var3.setRawInputType(573441);
                            bwe.D(xv3Var3, ave.u6, th9Var.K0);
                            bwe.l(xv3Var3, 30, ave.A6, th9Var.K0);
                            xv3Var3.setCursorSize(pm.M(19.0f));
                            xv3Var3.setCursorWidth(1.5f);
                            xv3Var3.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var3, ave.y8, th9Var.K0);
                            xv3Var3.setBackground(null);
                            frameLayout3.addView(xv3Var3, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var3.addTextChangedListener(new m00(strArr3, l44Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                wx5Var3.r(frameLayout3, g2i.o(-1, 44));
                                wx5Var3.k();
                            }
                            if (!kh9Var3.o.isEmpty()) {
                                wx5Var3.b(R.drawable.msg_select, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 2), false);
                            }
                            wx5Var3.q(l44Var3);
                            wx5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        ah9 ah9Var3 = new ah9(context, this.K0);
        this.W1 = ah9Var3;
        ah9Var3.setValue(rf6.M0(2131750268, null));
        linearLayout.addView(ah9Var3, g2i.t(-2, -2, 16, 0, 0, 6, 0));
        final byte b3 = 1;
        ah9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: rh9
            public final /* synthetic */ th9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                final sh9 sh9Var2 = sh9Var;
                th9 th9Var = this.b;
                switch (b32) {
                    case 0:
                        kh9 kh9Var = sh9Var2.d;
                        if (!kh9Var.h.isEmpty()) {
                            final wx5 wx5Var = new wx5(th9Var.c, th9Var.K0, th9Var.V1, false, true, false);
                            wx5Var.t = false;
                            wx5Var.q0 = true;
                            wx5Var.d0(0.0f, pm.M(-8.0f));
                            wx5Var.i0 = true;
                            wx5Var.p = new po1(wx5Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(kh9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: lh9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i = th9Var.a;
                            Context context2 = context;
                            l44 l44Var = new l44(context2, i, 0, false, new rjf() { // from class: mh9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // rjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b4;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList;
                                    sh9 sh9Var3 = sh9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            boolean isEmpty = kh9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                vwc vwcVar = (vwc) obj3;
                                                boolean z4 = isEmpty || kh9Var22.m.contains(Long.valueOf(vwcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || vwcVar.name.toLowerCase().startsWith(lowerCase) || vwcVar.name.toLowerCase().startsWith(N3) || dd8.t(" ", lowerCase, vwcVar.name.toLowerCase()) || vwcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kh9Var22.p.get(Long.valueOf(vwcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dh9.b;
                                                    aff M = aff.M(dh9.class);
                                                    M.H = vwcVar;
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
                                                String M0 = rf6.M0(2131749876, null);
                                                int i5 = yg9.b;
                                                aff M2 = aff.M(yg9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            boolean isEmpty2 = kh9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                twc twcVar = (twc) obj4;
                                                boolean z5 = isEmpty2 || kh9Var32.n.contains(Integer.valueOf(twcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || twcVar.name.toLowerCase().startsWith(lowerCase2) || twcVar.name.toLowerCase().startsWith(N32) || dd8.t(" ", lowerCase2, twcVar.name.toLowerCase()) || twcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kh9Var32.q.get(Integer.valueOf(twcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vg9.b;
                                                    aff M3 = aff.M(vg9.class);
                                                    M3.H = twcVar;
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
                                                String M02 = rf6.M0(2131749882, null);
                                                int i8 = yg9.b;
                                                aff M4 = aff.M(yg9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            boolean isEmpty3 = kh9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                zwc zwcVar = (zwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!kh9Var4.o.contains(Long.valueOf(zwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || zwcVar.name.toLowerCase().startsWith(lowerCase3) || zwcVar.name.toLowerCase().startsWith(N33) || dd8.t(" ", lowerCase3, zwcVar.name.toLowerCase()) || zwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num3222 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                            ?? intValue3 = num3222 != null ? z : num3222.intValue();
                                                            int i10222 = gh9.b;
                                                            aff M5222 = aff.M(gh9.class);
                                                            M5222.H = zwcVar;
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
                                                Integer num32222 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                if (num32222 != null) {
                                                }
                                                int i102222 = gh9.b;
                                                aff M52222 = aff.M(gh9.class);
                                                M52222.H = zwcVar;
                                                M52222.m = lowerCase3;
                                                M52222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M52222.N(z2);
                                                arrayList5.add(M52222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = rf6.M0(2131749874, null);
                                                int i11 = yg9.b;
                                                aff M6 = aff.M(yg9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new wjf() { // from class: nh9
                                @Override // wjf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    wx5 wx5Var22 = wx5Var;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            break;
                                    }
                                }
                            }, null, th9Var.K0, (byte) 2);
                            l44Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            bwe.s(imageView, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var = new xv3(context2, th9Var.K0);
                            xv3Var.setTextSize(1, 16.0f);
                            xv3Var.setInputType(573441);
                            xv3Var.setRawInputType(573441);
                            bwe.D(xv3Var, ave.u6, th9Var.K0);
                            bwe.l(xv3Var, 30, ave.A6, th9Var.K0);
                            xv3Var.setCursorSize(pm.M(19.0f));
                            xv3Var.setCursorWidth(1.5f);
                            xv3Var.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var, ave.y8, th9Var.K0);
                            xv3Var.setBackground(null);
                            frameLayout.addView(xv3Var, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var.addTextChangedListener(new m00(strArr, l44Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                wx5Var.r(frameLayout, g2i.o(-1, 44));
                                wx5Var.k();
                            }
                            if (!kh9Var.m.isEmpty()) {
                                wx5Var.b(R.drawable.msg_select, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 0), false);
                            }
                            wx5Var.q(l44Var);
                            wx5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        kh9 kh9Var2 = sh9Var2.d;
                        if (!kh9Var2.i.isEmpty()) {
                            final wx5 wx5Var2 = new wx5(th9Var.c, th9Var.K0, th9Var.W1, false, true, false);
                            wx5Var2.t = false;
                            wx5Var2.q0 = true;
                            wx5Var2.d0(0.0f, pm.M(-8.0f));
                            wx5Var2.i0 = true;
                            wx5Var2.p = new po1(wx5Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(kh9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: lh9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i3 = th9Var.a;
                            Context context3 = context;
                            l44 l44Var2 = new l44(context3, i3, 0, false, new rjf() { // from class: mh9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // rjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b5;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList2;
                                    sh9 sh9Var3 = sh9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            boolean isEmpty = kh9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                vwc vwcVar = (vwc) obj3;
                                                boolean z4 = isEmpty || kh9Var22.m.contains(Long.valueOf(vwcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || vwcVar.name.toLowerCase().startsWith(lowerCase) || vwcVar.name.toLowerCase().startsWith(N3) || dd8.t(" ", lowerCase, vwcVar.name.toLowerCase()) || vwcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kh9Var22.p.get(Long.valueOf(vwcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dh9.b;
                                                    aff M = aff.M(dh9.class);
                                                    M.H = vwcVar;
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
                                                String M0 = rf6.M0(2131749876, null);
                                                int i5 = yg9.b;
                                                aff M2 = aff.M(yg9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            boolean isEmpty2 = kh9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                twc twcVar = (twc) obj4;
                                                boolean z5 = isEmpty2 || kh9Var32.n.contains(Integer.valueOf(twcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || twcVar.name.toLowerCase().startsWith(lowerCase2) || twcVar.name.toLowerCase().startsWith(N32) || dd8.t(" ", lowerCase2, twcVar.name.toLowerCase()) || twcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kh9Var32.q.get(Integer.valueOf(twcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vg9.b;
                                                    aff M3 = aff.M(vg9.class);
                                                    M3.H = twcVar;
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
                                                String M02 = rf6.M0(2131749882, null);
                                                int i8 = yg9.b;
                                                aff M4 = aff.M(yg9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            boolean isEmpty3 = kh9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                zwc zwcVar = (zwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!kh9Var4.o.contains(Long.valueOf(zwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || zwcVar.name.toLowerCase().startsWith(lowerCase3) || zwcVar.name.toLowerCase().startsWith(N33) || dd8.t(" ", lowerCase3, zwcVar.name.toLowerCase()) || zwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num32222 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                            ?? intValue3 = num32222 != null ? z : num32222.intValue();
                                                            int i102222 = gh9.b;
                                                            aff M52222 = aff.M(gh9.class);
                                                            M52222.H = zwcVar;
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
                                                Integer num322222 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                if (num322222 != null) {
                                                }
                                                int i1022222 = gh9.b;
                                                aff M522222 = aff.M(gh9.class);
                                                M522222.H = zwcVar;
                                                M522222.m = lowerCase3;
                                                M522222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M522222.N(z2);
                                                arrayList5.add(M522222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = rf6.M0(2131749874, null);
                                                int i11 = yg9.b;
                                                aff M6 = aff.M(yg9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new wjf() { // from class: nh9
                                @Override // wjf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    wx5 wx5Var22 = wx5Var2;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            break;
                                    }
                                }
                            }, null, th9Var.K0, (byte) 3);
                            l44Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            bwe.s(imageView2, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var2 = new xv3(context3, th9Var.K0);
                            xv3Var2.setTextSize(1, 16.0f);
                            xv3Var2.setInputType(573441);
                            xv3Var2.setRawInputType(573441);
                            bwe.D(xv3Var2, ave.u6, th9Var.K0);
                            bwe.l(xv3Var2, 30, ave.A6, th9Var.K0);
                            xv3Var2.setCursorSize(pm.M(19.0f));
                            xv3Var2.setCursorWidth(1.5f);
                            xv3Var2.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var2, ave.y8, th9Var.K0);
                            xv3Var2.setBackground(null);
                            frameLayout2.addView(xv3Var2, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var2.addTextChangedListener(new m00(strArr2, l44Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                wx5Var2.r(frameLayout2, g2i.o(-1, 44));
                                wx5Var2.k();
                            }
                            if (!kh9Var2.n.isEmpty()) {
                                wx5Var2.b(R.drawable.msg_select, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 1), false);
                            }
                            wx5Var2.q(l44Var2);
                            wx5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        kh9 kh9Var3 = sh9Var2.d;
                        if (!kh9Var3.j.isEmpty()) {
                            final wx5 wx5Var3 = new wx5(th9Var.c, th9Var.K0, th9Var.X1, false, true, false);
                            wx5Var3.t = false;
                            wx5Var3.q0 = true;
                            wx5Var3.d0(0.0f, pm.M(-8.0f));
                            wx5Var3.i0 = true;
                            wx5Var3.p = new po1(wx5Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(kh9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: lh9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            l44 l44Var3 = new l44(context4, th9Var.a, 0, false, new rjf() { // from class: mh9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // rjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b6;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList3;
                                    sh9 sh9Var3 = sh9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            boolean isEmpty = kh9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                vwc vwcVar = (vwc) obj3;
                                                boolean z4 = isEmpty || kh9Var22.m.contains(Long.valueOf(vwcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || vwcVar.name.toLowerCase().startsWith(lowerCase) || vwcVar.name.toLowerCase().startsWith(N3) || dd8.t(" ", lowerCase, vwcVar.name.toLowerCase()) || vwcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kh9Var22.p.get(Long.valueOf(vwcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dh9.b;
                                                    aff M = aff.M(dh9.class);
                                                    M.H = vwcVar;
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
                                                String M0 = rf6.M0(2131749876, null);
                                                int i5 = yg9.b;
                                                aff M2 = aff.M(yg9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            boolean isEmpty2 = kh9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                twc twcVar = (twc) obj4;
                                                boolean z5 = isEmpty2 || kh9Var32.n.contains(Integer.valueOf(twcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || twcVar.name.toLowerCase().startsWith(lowerCase2) || twcVar.name.toLowerCase().startsWith(N32) || dd8.t(" ", lowerCase2, twcVar.name.toLowerCase()) || twcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kh9Var32.q.get(Integer.valueOf(twcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vg9.b;
                                                    aff M3 = aff.M(vg9.class);
                                                    M3.H = twcVar;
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
                                                String M02 = rf6.M0(2131749882, null);
                                                int i8 = yg9.b;
                                                aff M4 = aff.M(yg9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            boolean isEmpty3 = kh9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                zwc zwcVar = (zwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!kh9Var4.o.contains(Long.valueOf(zwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || zwcVar.name.toLowerCase().startsWith(lowerCase3) || zwcVar.name.toLowerCase().startsWith(N33) || dd8.t(" ", lowerCase3, zwcVar.name.toLowerCase()) || zwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num322222 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                            ?? intValue3 = num322222 != null ? z : num322222.intValue();
                                                            int i1022222 = gh9.b;
                                                            aff M522222 = aff.M(gh9.class);
                                                            M522222.H = zwcVar;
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
                                                Integer num3222222 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                if (num3222222 != null) {
                                                }
                                                int i10222222 = gh9.b;
                                                aff M5222222 = aff.M(gh9.class);
                                                M5222222.H = zwcVar;
                                                M5222222.m = lowerCase3;
                                                M5222222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M5222222.N(z2);
                                                arrayList5.add(M5222222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = rf6.M0(2131749874, null);
                                                int i11 = yg9.b;
                                                aff M6 = aff.M(yg9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new wjf() { // from class: nh9
                                @Override // wjf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    wx5 wx5Var22 = wx5Var3;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            break;
                                    }
                                }
                            }, null, th9Var.K0, (byte) 4);
                            l44Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            bwe.s(imageView3, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var3 = new xv3(context4, th9Var.K0);
                            xv3Var3.setTextSize(1, 16.0f);
                            xv3Var3.setInputType(573441);
                            xv3Var3.setRawInputType(573441);
                            bwe.D(xv3Var3, ave.u6, th9Var.K0);
                            bwe.l(xv3Var3, 30, ave.A6, th9Var.K0);
                            xv3Var3.setCursorSize(pm.M(19.0f));
                            xv3Var3.setCursorWidth(1.5f);
                            xv3Var3.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var3, ave.y8, th9Var.K0);
                            xv3Var3.setBackground(null);
                            frameLayout3.addView(xv3Var3, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var3.addTextChangedListener(new m00(strArr3, l44Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                wx5Var3.r(frameLayout3, g2i.o(-1, 44));
                                wx5Var3.k();
                            }
                            if (!kh9Var3.o.isEmpty()) {
                                wx5Var3.b(R.drawable.msg_select, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 2), false);
                            }
                            wx5Var3.q(l44Var3);
                            wx5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        ah9 ah9Var4 = new ah9(context, this.K0);
        this.X1 = ah9Var4;
        ah9Var4.setValue(rf6.M0(2131750260, null));
        linearLayout.addView(ah9Var4, g2i.t(-2, -2, 16, 0, 0, 0, 0));
        ah9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: rh9
            public final /* synthetic */ th9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                final sh9 sh9Var2 = sh9Var;
                th9 th9Var = this.b;
                switch (b32) {
                    case 0:
                        kh9 kh9Var = sh9Var2.d;
                        if (!kh9Var.h.isEmpty()) {
                            final wx5 wx5Var = new wx5(th9Var.c, th9Var.K0, th9Var.V1, false, true, false);
                            wx5Var.t = false;
                            wx5Var.q0 = true;
                            wx5Var.d0(0.0f, pm.M(-8.0f));
                            wx5Var.i0 = true;
                            wx5Var.p = new po1(wx5Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(kh9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: lh9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i = th9Var.a;
                            Context context2 = context;
                            l44 l44Var = new l44(context2, i, 0, false, new rjf() { // from class: mh9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // rjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b4;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList;
                                    sh9 sh9Var3 = sh9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            boolean isEmpty = kh9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                vwc vwcVar = (vwc) obj3;
                                                boolean z4 = isEmpty || kh9Var22.m.contains(Long.valueOf(vwcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || vwcVar.name.toLowerCase().startsWith(lowerCase) || vwcVar.name.toLowerCase().startsWith(N3) || dd8.t(" ", lowerCase, vwcVar.name.toLowerCase()) || vwcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kh9Var22.p.get(Long.valueOf(vwcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dh9.b;
                                                    aff M = aff.M(dh9.class);
                                                    M.H = vwcVar;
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
                                                String M0 = rf6.M0(2131749876, null);
                                                int i5 = yg9.b;
                                                aff M2 = aff.M(yg9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            boolean isEmpty2 = kh9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                twc twcVar = (twc) obj4;
                                                boolean z5 = isEmpty2 || kh9Var32.n.contains(Integer.valueOf(twcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || twcVar.name.toLowerCase().startsWith(lowerCase2) || twcVar.name.toLowerCase().startsWith(N32) || dd8.t(" ", lowerCase2, twcVar.name.toLowerCase()) || twcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kh9Var32.q.get(Integer.valueOf(twcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vg9.b;
                                                    aff M3 = aff.M(vg9.class);
                                                    M3.H = twcVar;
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
                                                String M02 = rf6.M0(2131749882, null);
                                                int i8 = yg9.b;
                                                aff M4 = aff.M(yg9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            boolean isEmpty3 = kh9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                zwc zwcVar = (zwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!kh9Var4.o.contains(Long.valueOf(zwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || zwcVar.name.toLowerCase().startsWith(lowerCase3) || zwcVar.name.toLowerCase().startsWith(N33) || dd8.t(" ", lowerCase3, zwcVar.name.toLowerCase()) || zwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num3222222 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                            ?? intValue3 = num3222222 != null ? z : num3222222.intValue();
                                                            int i10222222 = gh9.b;
                                                            aff M5222222 = aff.M(gh9.class);
                                                            M5222222.H = zwcVar;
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
                                                Integer num32222222 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                if (num32222222 != null) {
                                                }
                                                int i102222222 = gh9.b;
                                                aff M52222222 = aff.M(gh9.class);
                                                M52222222.H = zwcVar;
                                                M52222222.m = lowerCase3;
                                                M52222222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M52222222.N(z2);
                                                arrayList5.add(M52222222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = rf6.M0(2131749874, null);
                                                int i11 = yg9.b;
                                                aff M6 = aff.M(yg9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new wjf() { // from class: nh9
                                @Override // wjf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    wx5 wx5Var22 = wx5Var;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            break;
                                    }
                                }
                            }, null, th9Var.K0, (byte) 2);
                            l44Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            bwe.s(imageView, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var = new xv3(context2, th9Var.K0);
                            xv3Var.setTextSize(1, 16.0f);
                            xv3Var.setInputType(573441);
                            xv3Var.setRawInputType(573441);
                            bwe.D(xv3Var, ave.u6, th9Var.K0);
                            bwe.l(xv3Var, 30, ave.A6, th9Var.K0);
                            xv3Var.setCursorSize(pm.M(19.0f));
                            xv3Var.setCursorWidth(1.5f);
                            xv3Var.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var, ave.y8, th9Var.K0);
                            xv3Var.setBackground(null);
                            frameLayout.addView(xv3Var, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var.addTextChangedListener(new m00(strArr, l44Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                wx5Var.r(frameLayout, g2i.o(-1, 44));
                                wx5Var.k();
                            }
                            if (!kh9Var.m.isEmpty()) {
                                wx5Var.b(R.drawable.msg_select, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 0), false);
                            }
                            wx5Var.q(l44Var);
                            wx5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        kh9 kh9Var2 = sh9Var2.d;
                        if (!kh9Var2.i.isEmpty()) {
                            final wx5 wx5Var2 = new wx5(th9Var.c, th9Var.K0, th9Var.W1, false, true, false);
                            wx5Var2.t = false;
                            wx5Var2.q0 = true;
                            wx5Var2.d0(0.0f, pm.M(-8.0f));
                            wx5Var2.i0 = true;
                            wx5Var2.p = new po1(wx5Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(kh9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: lh9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i3 = th9Var.a;
                            Context context3 = context;
                            l44 l44Var2 = new l44(context3, i3, 0, false, new rjf() { // from class: mh9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // rjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b5;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList2;
                                    sh9 sh9Var3 = sh9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            boolean isEmpty = kh9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                vwc vwcVar = (vwc) obj3;
                                                boolean z4 = isEmpty || kh9Var22.m.contains(Long.valueOf(vwcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || vwcVar.name.toLowerCase().startsWith(lowerCase) || vwcVar.name.toLowerCase().startsWith(N3) || dd8.t(" ", lowerCase, vwcVar.name.toLowerCase()) || vwcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kh9Var22.p.get(Long.valueOf(vwcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dh9.b;
                                                    aff M = aff.M(dh9.class);
                                                    M.H = vwcVar;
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
                                                String M0 = rf6.M0(2131749876, null);
                                                int i5 = yg9.b;
                                                aff M2 = aff.M(yg9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            boolean isEmpty2 = kh9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                twc twcVar = (twc) obj4;
                                                boolean z5 = isEmpty2 || kh9Var32.n.contains(Integer.valueOf(twcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || twcVar.name.toLowerCase().startsWith(lowerCase2) || twcVar.name.toLowerCase().startsWith(N32) || dd8.t(" ", lowerCase2, twcVar.name.toLowerCase()) || twcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kh9Var32.q.get(Integer.valueOf(twcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vg9.b;
                                                    aff M3 = aff.M(vg9.class);
                                                    M3.H = twcVar;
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
                                                String M02 = rf6.M0(2131749882, null);
                                                int i8 = yg9.b;
                                                aff M4 = aff.M(yg9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            boolean isEmpty3 = kh9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                zwc zwcVar = (zwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!kh9Var4.o.contains(Long.valueOf(zwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || zwcVar.name.toLowerCase().startsWith(lowerCase3) || zwcVar.name.toLowerCase().startsWith(N33) || dd8.t(" ", lowerCase3, zwcVar.name.toLowerCase()) || zwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num32222222 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                            ?? intValue3 = num32222222 != null ? z : num32222222.intValue();
                                                            int i102222222 = gh9.b;
                                                            aff M52222222 = aff.M(gh9.class);
                                                            M52222222.H = zwcVar;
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
                                                Integer num322222222 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                if (num322222222 != null) {
                                                }
                                                int i1022222222 = gh9.b;
                                                aff M522222222 = aff.M(gh9.class);
                                                M522222222.H = zwcVar;
                                                M522222222.m = lowerCase3;
                                                M522222222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M522222222.N(z2);
                                                arrayList5.add(M522222222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = rf6.M0(2131749874, null);
                                                int i11 = yg9.b;
                                                aff M6 = aff.M(yg9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new wjf() { // from class: nh9
                                @Override // wjf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    wx5 wx5Var22 = wx5Var2;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            break;
                                    }
                                }
                            }, null, th9Var.K0, (byte) 3);
                            l44Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            bwe.s(imageView2, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var2 = new xv3(context3, th9Var.K0);
                            xv3Var2.setTextSize(1, 16.0f);
                            xv3Var2.setInputType(573441);
                            xv3Var2.setRawInputType(573441);
                            bwe.D(xv3Var2, ave.u6, th9Var.K0);
                            bwe.l(xv3Var2, 30, ave.A6, th9Var.K0);
                            xv3Var2.setCursorSize(pm.M(19.0f));
                            xv3Var2.setCursorWidth(1.5f);
                            xv3Var2.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var2, ave.y8, th9Var.K0);
                            xv3Var2.setBackground(null);
                            frameLayout2.addView(xv3Var2, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var2.addTextChangedListener(new m00(strArr2, l44Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                wx5Var2.r(frameLayout2, g2i.o(-1, 44));
                                wx5Var2.k();
                            }
                            if (!kh9Var2.n.isEmpty()) {
                                wx5Var2.b(R.drawable.msg_select, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 1), false);
                            }
                            wx5Var2.q(l44Var2);
                            wx5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        kh9 kh9Var3 = sh9Var2.d;
                        if (!kh9Var3.j.isEmpty()) {
                            final wx5 wx5Var3 = new wx5(th9Var.c, th9Var.K0, th9Var.X1, false, true, false);
                            wx5Var3.t = false;
                            wx5Var3.q0 = true;
                            wx5Var3.d0(0.0f, pm.M(-8.0f));
                            wx5Var3.i0 = true;
                            wx5Var3.p = new po1(wx5Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(kh9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: lh9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            l44 l44Var3 = new l44(context4, th9Var.a, 0, false, new rjf() { // from class: mh9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // rjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b6;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList3;
                                    sh9 sh9Var3 = sh9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            boolean isEmpty = kh9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                vwc vwcVar = (vwc) obj3;
                                                boolean z4 = isEmpty || kh9Var22.m.contains(Long.valueOf(vwcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || vwcVar.name.toLowerCase().startsWith(lowerCase) || vwcVar.name.toLowerCase().startsWith(N3) || dd8.t(" ", lowerCase, vwcVar.name.toLowerCase()) || vwcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) kh9Var22.p.get(Long.valueOf(vwcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = dh9.b;
                                                    aff M = aff.M(dh9.class);
                                                    M.H = vwcVar;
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
                                                String M0 = rf6.M0(2131749876, null);
                                                int i5 = yg9.b;
                                                aff M2 = aff.M(yg9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            boolean isEmpty2 = kh9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                twc twcVar = (twc) obj4;
                                                boolean z5 = isEmpty2 || kh9Var32.n.contains(Integer.valueOf(twcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || twcVar.name.toLowerCase().startsWith(lowerCase2) || twcVar.name.toLowerCase().startsWith(N32) || dd8.t(" ", lowerCase2, twcVar.name.toLowerCase()) || twcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) kh9Var32.q.get(Integer.valueOf(twcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = vg9.b;
                                                    aff M3 = aff.M(vg9.class);
                                                    M3.H = twcVar;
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
                                                String M02 = rf6.M0(2131749882, null);
                                                int i8 = yg9.b;
                                                aff M4 = aff.M(yg9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            boolean isEmpty3 = kh9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                zwc zwcVar = (zwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!kh9Var4.o.contains(Long.valueOf(zwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || zwcVar.name.toLowerCase().startsWith(lowerCase3) || zwcVar.name.toLowerCase().startsWith(N33) || dd8.t(" ", lowerCase3, zwcVar.name.toLowerCase()) || zwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num322222222 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                            ?? intValue3 = num322222222 != null ? z : num322222222.intValue();
                                                            int i1022222222 = gh9.b;
                                                            aff M522222222 = aff.M(gh9.class);
                                                            M522222222.H = zwcVar;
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
                                                Integer num3222222222 = (Integer) kh9Var4.r.get(Long.valueOf(zwcVar.document.id));
                                                if (num3222222222 != null) {
                                                }
                                                int i10222222222 = gh9.b;
                                                aff M5222222222 = aff.M(gh9.class);
                                                M5222222222.H = zwcVar;
                                                M5222222222.m = lowerCase3;
                                                M5222222222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M5222222222.N(z2);
                                                arrayList5.add(M5222222222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = rf6.M0(2131749874, null);
                                                int i11 = yg9.b;
                                                aff M6 = aff.M(yg9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new wjf() { // from class: nh9
                                @Override // wjf
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    wx5 wx5Var22 = wx5Var3;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            break;
                                    }
                                }
                            }, null, th9Var.K0, (byte) 4);
                            l44Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            bwe.s(imageView3, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var3 = new xv3(context4, th9Var.K0);
                            xv3Var3.setTextSize(1, 16.0f);
                            xv3Var3.setInputType(573441);
                            xv3Var3.setRawInputType(573441);
                            bwe.D(xv3Var3, ave.u6, th9Var.K0);
                            bwe.l(xv3Var3, 30, ave.A6, th9Var.K0);
                            xv3Var3.setCursorSize(pm.M(19.0f));
                            xv3Var3.setCursorWidth(1.5f);
                            xv3Var3.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var3, ave.y8, th9Var.K0);
                            xv3Var3.setBackground(null);
                            frameLayout3.addView(xv3Var3, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var3.addTextChangedListener(new m00(strArr3, l44Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                wx5Var3.r(frameLayout3, g2i.o(-1, 44));
                                wx5Var3.k();
                            }
                            if (!kh9Var3.o.isEmpty()) {
                                wx5Var3.b(R.drawable.msg_select, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 2), false);
                            }
                            wx5Var3.q(l44Var3);
                            wx5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        getContext();
        va5 va5Var = new va5(3);
        byte b4 = 18;
        va5Var.O = new rv(this, b4);
        this.m1.setLayoutManager(va5Var);
        this.m1.setOnItemClickListener(new ga8((Object) this, (Object) sh9Var, (byte) 25));
        this.m1.setPadding(pm.M(8.0f) + this.v0, 0, pm.M(8.0f) + this.v0, 0);
        this.m1.setOnScrollListener(new q87(this, b4));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        this.m1.setItemSelectorColorProvider(new h58((byte) 28));
        lwa lwaVar = new lwa(context);
        this.Y1 = lwaVar;
        int M = pm.M(20.0f);
        int M2 = pm.M(9.0f);
        lwaVar.h = M;
        lwaVar.n = M2;
        lwaVar.setRoundRadius(pm.M(22.0f));
        lwaVar.setFullRect(true);
        pm.o2(new pk9(lwaVar, (byte) 12), 12.0f, 12, new ArrayList());
        lwaVar.setPivotY(0.0f);
        this.c.addView(lwaVar, g2i.e(-1, -2, 55));
        this.g2.O(false);
        sh9Var.h = new ph9(this, (byte) 1);
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        zb zbVar = new zb(this, rb9Var, getContext(), this.a, new un8(this, (byte) 11), this.K0, (byte) 3);
        this.g2 = zbVar;
        return zbVar;
    }

    @Override // sz0
    public final CharSequence E0() {
        String str = this.R1;
        return str != null ? str : rf6.M0(2131749634, null);
    }

    @Override // sz0
    public final void K0(float f) {
        float y = this.b.getY() + f;
        lwa lwaVar = this.Y1;
        float measuredHeight = y - lwaVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + pm.M(8.0f)) / lwaVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / pm.O(128.0f))));
        }
        lwaVar.setScaleX(l);
        lwaVar.setScaleY(l);
        lwaVar.setAlpha(pm.B1(l, 0.5f, 1.0f));
        lwaVar.setTranslationY(measuredHeight);
    }

    public final void U0() {
        int U;
        aff G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            rb9 rb9Var = this.m1;
            if (i >= rb9Var.getChildCount()) {
                break;
            }
            View childAt = rb9Var.getChildAt(i);
            if ((childAt instanceof zm4) && (U = RecyclerView.U(childAt) - 1) >= 0 && (G = this.g2.G(U)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        sh9 sh9Var = this.S1;
        if (z) {
            sh9Var.c.a();
        }
        if (z2) {
            sh9Var.d.r(false);
        }
    }
}
