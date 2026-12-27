// default package

import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fm0 {
    public final String a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    public fm0(String str) {
        this.a = str;
    }

    public static fm0 b(vhc vhcVar) {
        fm0 fm0Var;
        int i;
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(5);
        int i3 = calendar.get(2) + 1;
        int i4 = calendar.get(1);
        calendar.add(5, -1);
        int i5 = calendar.get(5);
        int i6 = calendar.get(2) + 1;
        calendar.get(1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(5, 1);
        int i7 = calendar2.get(5);
        int i8 = calendar2.get(2) + 1;
        calendar2.get(1);
        fm0 fm0Var2 = new fm0(i2 + "_" + i3 + "_" + i4);
        ArrayList<d1c> arrayList = vhcVar.contacts;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            d1c d1cVar = arrayList.get(i9);
            i9++;
            d1c d1cVar2 = d1cVar;
            TL_account.TL_birthday tL_birthday = d1cVar2.birthday;
            int i10 = tL_birthday.day;
            TLRPC.User user = null;
            ArrayList arrayList2 = (i10 == i2 && tL_birthday.month == i3) ? fm0Var2.c : (i10 == i5 && tL_birthday.month == i6) ? fm0Var2.b : (i10 == i7 && tL_birthday.month == i8) ? fm0Var2.d : null;
            if (arrayList2 != null) {
                int i11 = 0;
                while (true) {
                    if (i11 >= vhcVar.users.size()) {
                        fm0Var = fm0Var2;
                        i = i7;
                        break;
                    }
                    fm0Var = fm0Var2;
                    i = i7;
                    if (vhcVar.users.get(i11).id == d1cVar2.contact_id) {
                        user = vhcVar.users.get(i11);
                        break;
                    }
                    i11++;
                    i7 = i;
                    fm0Var2 = fm0Var;
                }
                if (user != null && !nee.D(user)) {
                    arrayList2.add(user);
                }
            } else {
                fm0Var = fm0Var2;
                i = i7;
            }
            i7 = i;
            fm0Var2 = fm0Var;
        }
        return fm0Var2;
    }

    public final boolean a(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((TLRPC.User) obj).id == j) {
                return true;
            }
        }
        ArrayList arrayList2 = this.c;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            if (((TLRPC.User) obj2).id == j) {
                return true;
            }
        }
        ArrayList arrayList3 = this.d;
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            if (((TLRPC.User) obj3).id == j) {
                return true;
            }
        }
        return false;
    }
}
