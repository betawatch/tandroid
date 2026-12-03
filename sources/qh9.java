// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh9 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi9 b;
    public final /* synthetic */ String[] c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ qh9(xi9 xi9Var, String[] strArr, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xi9Var;
        this.c = strArr;
        this.d = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v18, types: [int] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v24 */
    @Override // iic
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
        xi9 xi9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = (ArrayList) obj;
                xi9Var.getClass();
                String lowerCase = strArr[0].toLowerCase();
                String J3 = ol.J3(lowerCase);
                oi9 oi9Var = xi9Var.e;
                boolean isEmpty = oi9Var.l.isEmpty();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj3;
                    boolean contains = oi9Var.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                    boolean z3 = !contains;
                    if (TextUtils.isEmpty(lowerCase) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase) || stargiftattributebackdrop.name.toLowerCase().startsWith(J3) || cn9.t(" ", lowerCase, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(J3))) {
                        Integer num = (Integer) oi9Var.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                        int intValue = num == null ? 0 : num.intValue();
                        int i2 = yh9.b;
                        bec L = bec.L(yh9.class);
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
                    arrayList2.add(ei9.i(of6.M0(2131749955, null)));
                    break;
                }
                break;
            case 1:
                ArrayList arrayList3 = (ArrayList) obj;
                xi9Var.getClass();
                String lowerCase2 = strArr[0].toLowerCase();
                String J32 = ol.J3(lowerCase2);
                oi9 oi9Var2 = xi9Var.e;
                boolean isEmpty2 = oi9Var2.k.isEmpty();
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj4 = arrayList.get(i3);
                    i3++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj4;
                    boolean contains2 = oi9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                    boolean z4 = !contains2;
                    if (TextUtils.isEmpty(lowerCase2) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase2) || stargiftattributemodel.name.toLowerCase().startsWith(J32) || cn9.t(" ", lowerCase2, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J32))) {
                        Integer num2 = (Integer) oi9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                        int intValue2 = num2 == null ? 0 : num2.intValue();
                        int i4 = ii9.b;
                        bec L2 = bec.L(ii9.class);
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
                    arrayList3.add(ei9.i(of6.M0(2131749949, null)));
                    break;
                }
                break;
            case 2:
                ArrayList arrayList4 = (ArrayList) obj;
                xi9Var.getClass();
                String lowerCase3 = strArr[0].toLowerCase();
                String J33 = ol.J3(lowerCase3);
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
                        str = (cn9.t(str2, lowerCase3, lowerCase4) || lowerCase4.contains(str2.concat(J33))) ? " " : str2;
                    }
                    int i6 = ci9.b;
                    bec L3 = bec.L(ci9.class);
                    L3.H = starGift;
                    L3.m = lowerCase3;
                    L3.M(xi9Var.e.b.contains(Long.valueOf(starGift.id)));
                    arrayList4.add(L3);
                }
                if (arrayList4.isEmpty()) {
                    arrayList4.add(ei9.i(of6.M0(2131749953, null)));
                    break;
                }
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                xi9Var.getClass();
                String lowerCase5 = strArr[0].toLowerCase();
                String J34 = ol.J3(lowerCase5);
                oi9 oi9Var3 = xi9Var.e;
                boolean isEmpty3 = oi9Var3.m.isEmpty();
                int size4 = arrayList.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList.get(i7);
                    i7++;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj6;
                    boolean contains3 = oi9Var3.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                    boolean z5 = !contains3;
                    if (TextUtils.isEmpty(lowerCase5) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase5) || stargiftattributepattern.name.toLowerCase().startsWith(J34) || cn9.t(str4, lowerCase5, stargiftattributepattern.name.toLowerCase())) {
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
                    Integer num3 = (Integer) oi9Var3.p.get(Long.valueOf(stargiftattributepattern.document.id));
                    ?? intValue3 = num3 == null ? z : num3.intValue();
                    int i8 = li9.b;
                    bec L4 = bec.L(li9.class);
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
                    arrayList5.add(ei9.i(of6.M0(2131749947, null)));
                    break;
                }
                break;
        }
    }
}
