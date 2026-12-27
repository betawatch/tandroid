// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r82 extends jpg {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public r82(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 0;
        this.b = objArr;
        this.c = objArr2;
    }

    @Override // jpg
    public final boolean a(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj)[i];
                Object obj4 = ((Object[]) obj2)[i2];
                return obj3 == obj4 || ((obj3 instanceof Integer) && obj3.equals(obj4));
            case 1:
                return ((hq3) ((jq3) obj2).R.get(i)).a == ((hq3) ((ArrayList) obj).get(i2)).a;
            case 2:
            case 3:
                return true;
            case 4:
                return b(i, i2);
            case 5:
                return true;
            default:
                return false;
        }
    }

    @Override // jpg
    public final boolean b(int i, int i2) {
        TLRPC.TL_contact tL_contact;
        String str;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj2)[i];
                Object obj4 = ((Object[]) obj)[i2];
                if ((obj3 instanceof n25) && (obj4 instanceof n25)) {
                    return ((n25) obj3).d((n25) obj4);
                }
                if (obj3 != obj4) {
                    return (obj3 instanceof Integer) && obj3.equals(obj4);
                }
                return true;
            case 1:
                hq3 hq3Var = (hq3) ((jq3) obj).R.get(i);
                hq3 hq3Var2 = (hq3) ((ArrayList) obj2).get(i2);
                TLRPC.Dialog dialog = hq3Var.c;
                int i3 = hq3Var.a;
                int i4 = hq3Var2.a;
                TLRPC.Dialog dialog2 = hq3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && hq3Var.h == hq3Var2.h && hq3Var.f == hq3Var2.f && hq3Var.g == hq3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && dialog.isFolder == dialog2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        TLRPC.RecentMeUrl recentMeUrl = hq3Var.d;
                        if (recentMeUrl != null && hq3Var2.d != null && (str = recentMeUrl.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        TLRPC.TL_contact tL_contact2 = hq3Var.e;
                        if (tL_contact2 != null && (tL_contact = hq3Var2.e) != null && tL_contact2.user_id == tL_contact.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (hq3Var.j == hq3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((Integer) ((ArrayList) obj2).get(i)).equals(((t74) obj).n.get(i2));
            case 3:
                un5 un5Var = (un5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= un5Var.e.size()) {
                    return false;
                }
                return ((wg2) arrayList.get(i)).equals(un5Var.e.get(i2));
            case 4:
                return Objects.equals(((ArrayList) obj2).get(i), ((kn9) obj).n.get(i2));
            case 5:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((pia) obj).z0.get(i2));
            default:
                return ((w2e) ((ArrayList) obj2).get(i)).a() == ((w2e) ((v2e) obj).c.get(i2)).a();
        }
    }

    @Override // jpg
    public final int c() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((Object[]) obj).length;
            case 1:
                return ((ArrayList) this.b).size();
            case 2:
                return ((t74) obj).n.size();
            case 3:
                return ((un5) obj).e.size();
            case 4:
                return ((kn9) obj).n.size();
            case 5:
                return ((pia) obj).z0.size();
            default:
                return ((v2e) obj).c.size();
        }
    }

    @Override // jpg
    public final int d() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
        }
        return ((ArrayList) obj).size();
    }

    public /* synthetic */ r82(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
