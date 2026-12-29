// default package

import java.text.Collator;
import java.util.Comparator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class jp0 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Collator b;

    public /* synthetic */ jp0(Collator collator, byte b) {
        this.a = b;
        this.b = collator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str;
        byte b = this.a;
        Collator collator = this.b;
        switch (b) {
            case 0:
                return collator.compare((String) obj, (String) obj2);
            case 1:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                char charAt = str2.charAt(0);
                char charAt2 = str3.charAt(0);
                if (charAt == '#') {
                    return 1;
                }
                if (charAt2 != '#') {
                    return collator.compare(str2, str3);
                }
                return -1;
            case 2:
                gx2 gx2Var = (gx2) obj;
                gx2 gx2Var2 = (gx2) obj2;
                String str4 = gx2Var.i;
                if (str4.length() == 0) {
                    str4 = gx2Var.j;
                }
                String str5 = gx2Var2.i;
                if (str5.length() == 0) {
                    str5 = gx2Var2.j;
                }
                return collator.compare(str4, str5);
            case 3:
                String str6 = "";
                if (obj instanceof k2d) {
                    k2d k2dVar = (k2d) obj;
                    str = jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                } else if (obj instanceof gx2) {
                    gx2 gx2Var3 = (gx2) obj;
                    k2d k2dVar2 = gx2Var3.m;
                    str = k2dVar2 != null ? jx2.m(0, k2dVar2.first_name, k2dVar2.last_name) : jx2.m(0, gx2Var3.i, gx2Var3.j);
                } else {
                    str = "";
                }
                if (obj2 instanceof k2d) {
                    k2d k2dVar3 = (k2d) obj2;
                    str6 = jx2.m(0, k2dVar3.first_name, k2dVar3.last_name);
                } else if (obj2 instanceof gx2) {
                    gx2 gx2Var4 = (gx2) obj2;
                    k2d k2dVar4 = gx2Var4.m;
                    str6 = k2dVar4 != null ? jx2.m(0, k2dVar4.first_name, k2dVar4.last_name) : jx2.m(0, gx2Var4.i, gx2Var4.j);
                }
                return collator.compare(str, str6);
            case 4:
                String str7 = (String) obj;
                String str8 = (String) obj2;
                char charAt3 = str7.charAt(0);
                char charAt4 = str8.charAt(0);
                if (charAt3 == '#') {
                    return 1;
                }
                if (charAt4 != '#') {
                    return collator.compare(str7, str8);
                }
                return -1;
            case 5:
                String str9 = (String) obj;
                String str10 = (String) obj2;
                char charAt5 = str9.charAt(0);
                char charAt6 = str10.charAt(0);
                if (charAt5 == '#') {
                    return 1;
                }
                if (charAt6 != '#') {
                    return collator.compare(str9, str10);
                }
                return -1;
            default:
                String str11 = (String) obj;
                String str12 = (String) obj2;
                char charAt7 = str11.charAt(0);
                char charAt8 = str12.charAt(0);
                if (charAt7 == '#') {
                    return 1;
                }
                if (charAt8 != '#') {
                    return collator.compare(str11, str12);
                }
                return -1;
        }
    }
}
