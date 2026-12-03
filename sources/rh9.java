// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh9 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi9 b;
    public final /* synthetic */ String[] c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ rh9(yi9 yi9Var, String[] strArr, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yi9Var;
        this.c = strArr;
        this.d = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v18, types: [int] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v24 */
    @Override // jic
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
        yi9 yi9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = (ArrayList) obj;
                yi9Var.getClass();
                String lowerCase = strArr[0].toLowerCase();
                String J3 = ol.J3(lowerCase);
                pi9 pi9Var = yi9Var.e;
                boolean isEmpty = pi9Var.l.isEmpty();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj3;
                    boolean contains = pi9Var.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                    boolean z3 = !contains;
                    if (TextUtils.isEmpty(lowerCase) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase) || stargiftattributebackdrop.name.toLowerCase().startsWith(J3) || dn9.t(" ", lowerCase, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(J3))) {
                        Integer num = (Integer) pi9Var.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                        int intValue = num == null ? 0 : num.intValue();
                        int i2 = zh9.b;
                        cec L = cec.L(zh9.class);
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
                    arrayList2.add(fi9.i(pf6.M0(2131749955, null)));
                    break;
                }
                break;
            case 1:
                ArrayList arrayList3 = (ArrayList) obj;
                yi9Var.getClass();
                String lowerCase2 = strArr[0].toLowerCase();
                String J32 = ol.J3(lowerCase2);
                pi9 pi9Var2 = yi9Var.e;
                boolean isEmpty2 = pi9Var2.k.isEmpty();
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj4 = arrayList.get(i3);
                    i3++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj4;
                    boolean contains2 = pi9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                    boolean z4 = !contains2;
                    if (TextUtils.isEmpty(lowerCase2) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase2) || stargiftattributemodel.name.toLowerCase().startsWith(J32) || dn9.t(" ", lowerCase2, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J32))) {
                        Integer num2 = (Integer) pi9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                        int intValue2 = num2 == null ? 0 : num2.intValue();
                        int i4 = ji9.b;
                        cec L2 = cec.L(ji9.class);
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
                    arrayList3.add(fi9.i(pf6.M0(2131749949, null)));
                    break;
                }
                break;
            case 2:
                ArrayList arrayList4 = (ArrayList) obj;
                yi9Var.getClass();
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
                        str = (dn9.t(str2, lowerCase3, lowerCase4) || lowerCase4.contains(str2.concat(J33))) ? " " : str2;
                    }
                    int i6 = di9.b;
                    cec L3 = cec.L(di9.class);
                    L3.H = starGift;
                    L3.m = lowerCase3;
                    L3.M(yi9Var.e.b.contains(Long.valueOf(starGift.id)));
                    arrayList4.add(L3);
                }
                if (arrayList4.isEmpty()) {
                    arrayList4.add(fi9.i(pf6.M0(2131749953, null)));
                    break;
                }
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                yi9Var.getClass();
                String lowerCase5 = strArr[0].toLowerCase();
                String J34 = ol.J3(lowerCase5);
                pi9 pi9Var3 = yi9Var.e;
                boolean isEmpty3 = pi9Var3.m.isEmpty();
                int size4 = arrayList.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList.get(i7);
                    i7++;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj6;
                    boolean contains3 = pi9Var3.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                    boolean z5 = !contains3;
                    if (TextUtils.isEmpty(lowerCase5) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase5) || stargiftattributepattern.name.toLowerCase().startsWith(J34) || dn9.t(str4, lowerCase5, stargiftattributepattern.name.toLowerCase())) {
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
                    Integer num3 = (Integer) pi9Var3.p.get(Long.valueOf(stargiftattributepattern.document.id));
                    ?? intValue3 = num3 == null ? z : num3.intValue();
                    int i8 = mi9.b;
                    cec L4 = cec.L(mi9.class);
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
                    arrayList5.add(fi9.i(pf6.M0(2131749947, null)));
                    break;
                }
                break;
        }
    }
}
