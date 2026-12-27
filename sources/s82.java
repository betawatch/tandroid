// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s82 extends uqg {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public s82(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 0;
        this.b = objArr;
        this.c = objArr2;
    }

    @Override // uqg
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
                return ((iq3) ((kq3) obj2).R.get(i)).a == ((iq3) ((ArrayList) obj).get(i2)).a;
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

    @Override // uqg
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
                if ((obj3 instanceof o25) && (obj4 instanceof o25)) {
                    return ((o25) obj3).d((o25) obj4);
                }
                if (obj3 != obj4) {
                    return (obj3 instanceof Integer) && obj3.equals(obj4);
                }
                return true;
            case 1:
                iq3 iq3Var = (iq3) ((kq3) obj).R.get(i);
                iq3 iq3Var2 = (iq3) ((ArrayList) obj2).get(i2);
                TLRPC.Dialog dialog = iq3Var.c;
                int i3 = iq3Var.a;
                int i4 = iq3Var2.a;
                TLRPC.Dialog dialog2 = iq3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && iq3Var.h == iq3Var2.h && iq3Var.f == iq3Var2.f && iq3Var.g == iq3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && dialog.isFolder == dialog2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        TLRPC.RecentMeUrl recentMeUrl = iq3Var.d;
                        if (recentMeUrl != null && iq3Var2.d != null && (str = recentMeUrl.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        TLRPC.TL_contact tL_contact2 = iq3Var.e;
                        if (tL_contact2 != null && (tL_contact = iq3Var2.e) != null && tL_contact2.user_id == tL_contact.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (iq3Var.j == iq3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((Integer) ((ArrayList) obj2).get(i)).equals(((u74) obj).n.get(i2));
            case 3:
                wn5 wn5Var = (wn5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= wn5Var.e.size()) {
                    return false;
                }
                return ((xg2) arrayList.get(i)).equals(wn5Var.e.get(i2));
            case 4:
                return Objects.equals(((ArrayList) obj2).get(i), ((jo9) obj).n.get(i2));
            case 5:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((pja) obj).z0.get(i2));
            default:
                return ((j4e) ((ArrayList) obj2).get(i)).a() == ((j4e) ((i4e) obj).c.get(i2)).a();
        }
    }

    @Override // uqg
    public final int c() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((Object[]) obj).length;
            case 1:
                return ((ArrayList) this.b).size();
            case 2:
                return ((u74) obj).n.size();
            case 3:
                return ((wn5) obj).e.size();
            case 4:
                return ((jo9) obj).n.size();
            case 5:
                return ((pja) obj).z0.size();
            default:
                return ((i4e) obj).c.size();
        }
    }

    @Override // uqg
    public final int d() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
        }
        return ((ArrayList) obj).size();
    }

    public /* synthetic */ s82(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
