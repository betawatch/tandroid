// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj3 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ oj3(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // d8f
    public final void a(Object obj) {
        ArrayList<azb> arrayList;
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                yj3 yj3Var = (yj3) ((View) obj);
                yj3Var.invalidate();
                yj3Var.H.setTextColor(i);
                break;
            default:
                obd obdVar = (obd) obj;
                if (obdVar != null && (arrayList = obdVar.groups) != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        azb azbVar = arrayList.get(i2);
                        i2++;
                        cn.g(i).b(azbVar.icon_emoji_id, null);
                    }
                    break;
                }
                break;
        }
    }
}
