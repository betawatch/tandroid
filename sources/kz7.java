// default package

import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz7 implements ss7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ iz7 d;

    public /* synthetic */ kz7(String str, int i, long j, iz7 iz7Var) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = iz7Var;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        fac facVar;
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
                if ((obj2 instanceof z77) && (facVar = ((z77) obj2).k) != null) {
                    gac gacVar = facVar.action;
                    if (gacVar instanceof ldc) {
                        fwc fwcVar = ((ldc) gacVar).gift;
                        if (fwcVar instanceof nxc) {
                            String str = ((nxc) fwcVar).slug;
                            String str2 = this.a;
                            if (TextUtils.equals(str2, str)) {
                                l0b v = l0b.v(this.b, false);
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
