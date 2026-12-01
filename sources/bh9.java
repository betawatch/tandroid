// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh9 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii9 b;
    public final /* synthetic */ String[] c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ bh9(ii9 ii9Var, String[] strArr, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ii9Var;
        this.c = strArr;
        this.d = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v18, types: [int] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v24 */
    @Override // lhc
    public final void a(Object obj, Object obj2) {
        String str;
        String str2;
        boolean z;
        String str3;
        byte b = this.a;
        boolean z2 = false;
        String str4 = " ";
        ArrayList arrayList = this.d;
        String[] strArr = this.c;
        ii9 ii9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = (ArrayList) obj;
                ii9Var.getClass();
                String lowerCase = strArr[0].toLowerCase();
                String J3 = gl.J3(lowerCase);
                zh9 zh9Var = ii9Var.e;
                boolean isEmpty = zh9Var.l.isEmpty();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj3;
                    boolean contains = zh9Var.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                    boolean z3 = !contains;
                    if (TextUtils.isEmpty(lowerCase) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase) || stargiftattributebackdrop.name.toLowerCase().startsWith(J3) || mm9.s(" ", lowerCase, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(J3))) {
                        Integer num = (Integer) zh9Var.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                        int intValue = num == null ? 0 : num.intValue();
                        int i2 = jh9.b;
                        fdc L = fdc.L(jh9.class);
                        L.H = stargiftattributebackdrop;
                        L.m = lowerCase;
                        L.A = intValue;
                        if (!TextUtils.isEmpty(lowerCase)) {
                            z3 = (isEmpty || contains) ? false : true;
                        }
                        L.M(z3);
                        arrayList2.add(L);
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList2.add(ph9.i(ve6.M0(2131749955, null)));
                    break;
                }
                break;
            case 1:
                ArrayList arrayList3 = (ArrayList) obj;
                ii9Var.getClass();
                String lowerCase2 = strArr[0].toLowerCase();
                String J32 = gl.J3(lowerCase2);
                zh9 zh9Var2 = ii9Var.e;
                boolean isEmpty2 = zh9Var2.k.isEmpty();
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj4 = arrayList.get(i3);
                    i3++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj4;
                    boolean contains2 = zh9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                    boolean z4 = !contains2;
                    if (TextUtils.isEmpty(lowerCase2) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase2) || stargiftattributemodel.name.toLowerCase().startsWith(J32) || mm9.s(" ", lowerCase2, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J32))) {
                        Integer num2 = (Integer) zh9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                        int intValue2 = num2 == null ? 0 : num2.intValue();
                        int i4 = th9.b;
                        fdc L2 = fdc.L(th9.class);
                        L2.H = stargiftattributemodel;
                        L2.m = lowerCase2;
                        L2.A = intValue2;
                        if (!TextUtils.isEmpty(lowerCase2)) {
                            z4 = (isEmpty2 || contains2) ? false : true;
                        }
                        L2.M(z4);
                        arrayList3.add(L2);
                    }
                }
                if (arrayList3.isEmpty()) {
                    arrayList3.add(ph9.i(ve6.M0(2131749949, null)));
                    break;
                }
                break;
            case 2:
                ArrayList arrayList4 = (ArrayList) obj;
                ii9Var.getClass();
                String lowerCase3 = strArr[0].toLowerCase();
                String J33 = gl.J3(lowerCase3);
                int size3 = arrayList.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = arrayList.get(i5);
                    i5++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                    String str5 = starGift.title;
                    String lowerCase4 = str5 == null ? "" : str5.toLowerCase();
                    if (TextUtils.isEmpty(lowerCase3) || lowerCase4.startsWith(lowerCase3) || lowerCase4.startsWith(J33)) {
                        str2 = str;
                    } else {
                        str2 = str;
                        str = (mm9.s(str2, lowerCase3, lowerCase4) || lowerCase4.contains(str2.concat(J33))) ? " " : str2;
                    }
                    int i6 = nh9.b;
                    fdc L3 = fdc.L(nh9.class);
                    L3.H = starGift;
                    L3.m = lowerCase3;
                    L3.M(ii9Var.e.b.contains(Long.valueOf(starGift.id)));
                    arrayList4.add(L3);
                }
                if (arrayList4.isEmpty()) {
                    arrayList4.add(ph9.i(ve6.M0(2131749953, null)));
                    break;
                }
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                ii9Var.getClass();
                String lowerCase5 = strArr[0].toLowerCase();
                String J34 = gl.J3(lowerCase5);
                zh9 zh9Var3 = ii9Var.e;
                boolean isEmpty3 = zh9Var3.m.isEmpty();
                int size4 = arrayList.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList.get(i7);
                    i7++;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj6;
                    boolean contains3 = zh9Var3.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                    boolean z5 = !contains3;
                    if (TextUtils.isEmpty(lowerCase5) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase5) || stargiftattributepattern.name.toLowerCase().startsWith(J34) || mm9.s(str4, lowerCase5, stargiftattributepattern.name.toLowerCase())) {
                        z = z2;
                    } else {
                        z = z2;
                        if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J34))) {
                            str3 = str4;
                            z2 = z;
                            str4 = str3;
                        }
                    }
                    str3 = str4;
                    Integer num3 = (Integer) zh9Var3.p.get(Long.valueOf(stargiftattributepattern.document.id));
                    ?? intValue3 = num3 == null ? z : num3.intValue();
                    int i8 = wh9.b;
                    fdc L4 = fdc.L(wh9.class);
                    L4.H = stargiftattributepattern;
                    L4.m = lowerCase5;
                    L4.A = intValue3;
                    if (!TextUtils.isEmpty(lowerCase5)) {
                        z5 = (isEmpty3 || contains3) ? z : true;
                    }
                    L4.M(z5);
                    arrayList5.add(L4);
                    z2 = z;
                    str4 = str3;
                }
                if (arrayList5.isEmpty()) {
                    arrayList5.add(ph9.i(ve6.M0(2131749947, null)));
                    break;
                }
                break;
        }
    }
}
