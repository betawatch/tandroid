// default package

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                dz2 dz2Var = (dz2) obj;
                dz2 dz2Var2 = (dz2) obj2;
                String str4 = dz2Var.i;
                if (str4.length() == 0) {
                    str4 = dz2Var.j;
                }
                String str5 = dz2Var2.i;
                if (str5.length() == 0) {
                    str5 = dz2Var2.j;
                }
                return collator.compare(str4, str5);
            case 3:
                String str6 = "";
                if (obj instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) obj;
                    str = gz2.m(0, user.first_name, user.last_name);
                } else if (obj instanceof dz2) {
                    dz2 dz2Var3 = (dz2) obj;
                    TLRPC.User user2 = dz2Var3.m;
                    str = user2 != null ? gz2.m(0, user2.first_name, user2.last_name) : gz2.m(0, dz2Var3.i, dz2Var3.j);
                } else {
                    str = "";
                }
                if (obj2 instanceof TLRPC.User) {
                    TLRPC.User user3 = (TLRPC.User) obj2;
                    str6 = gz2.m(0, user3.first_name, user3.last_name);
                } else if (obj2 instanceof dz2) {
                    dz2 dz2Var4 = (dz2) obj2;
                    TLRPC.User user4 = dz2Var4.m;
                    str6 = user4 != null ? gz2.m(0, user4.first_name, user4.last_name) : gz2.m(0, dz2Var4.i, dz2Var4.j);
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
