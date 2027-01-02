// default package

import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw7 implements fq7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ sw7 d;

    public /* synthetic */ uw7(String str, int i, long j, sw7 sw7Var) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = sw7Var;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        a9c a9cVar;
        if (i != 1 || objArr.length < 2) {
            return;
        }
        Object obj = objArr[1];
        if (obj instanceof ArrayList) {
            ArrayList arrayList = (ArrayList) obj;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                if ((obj2 instanceof n57) && (a9cVar = ((n57) obj2).k) != null) {
                    b9c b9cVar = a9cVar.action;
                    if (b9cVar instanceof gcc) {
                        cwc cwcVar = ((gcc) b9cVar).gift;
                        if (cwcVar instanceof kxc) {
                            String str = ((kxc) cwcVar).slug;
                            String str2 = this.a;
                            if (TextUtils.equals(str2, str)) {
                                nva v = nva.v(this.b, false);
                                v.O(str2);
                                v.M(this.c);
                                this.d.run();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }
}
