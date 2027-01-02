// default package

import java.util.ArrayList;
import java.util.Comparator;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hu4 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ hu4(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
    
        if (r8.a != 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006e, code lost:
    
        if (r8.a != 0) goto L31;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                mp6 mp6Var = (mp6) obj;
                mp6 mp6Var2 = (mp6) obj2;
                if (mp6Var.a != 0) {
                    break;
                } else {
                    break;
                }
                int indexOf = arrayList.indexOf(mp6Var);
                int indexOf2 = arrayList.indexOf(mp6Var2);
                if (indexOf <= indexOf2) {
                    if (indexOf >= indexOf2) {
                        return 0;
                    }
                    return -1;
                }
                return 1;
            case 1:
                int indexOf3 = arrayList.indexOf(Long.valueOf(((jpd) obj).set.id));
                int indexOf4 = arrayList.indexOf(Long.valueOf(((jpd) obj2).set.id));
                if (indexOf3 > indexOf4) {
                    return 1;
                }
                return indexOf3 < indexOf4 ? -1 : 0;
            default:
                qt6 qt6Var = (qt6) obj;
                qt6 qt6Var2 = (qt6) obj2;
                int indexOf5 = arrayList.indexOf(qt6Var.a);
                int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (indexOf5 < 0) {
                    indexOf5 = Integer.MAX_VALUE;
                }
                int indexOf6 = arrayList.indexOf(qt6Var2.a);
                if (indexOf6 >= 0) {
                    i = indexOf6;
                }
                if (indexOf5 >= i) {
                    if (indexOf5 <= i) {
                        int length = qt6Var.b.length();
                        int length2 = qt6Var2.b.length();
                        if (length >= length2) {
                            if (length <= length2) {
                                return 0;
                            }
                        }
                    }
                    return 1;
                }
                return -1;
        }
    }
}
