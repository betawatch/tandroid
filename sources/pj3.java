// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj3 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ pj3(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // ubf
    public final void a(Object obj) {
        ArrayList<r1c> arrayList;
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                zj3 zj3Var = (zj3) ((View) obj);
                zj3Var.invalidate();
                zj3Var.H.setTextColor(i);
                break;
            default:
                ied iedVar = (ied) obj;
                if (iedVar != null && (arrayList = iedVar.groups) != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        r1c r1cVar = arrayList.get(i2);
                        i2++;
                        cn.g(i).b(r1cVar.icon_emoji_id, null);
                    }
                    break;
                }
                break;
        }
    }
}
