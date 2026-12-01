// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class du6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ du6(ov6 ov6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ov6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ov6 ov6Var = this.b;
        switch (b) {
            case 0:
                ov6Var.getNotificationCenter().k(57, Long.valueOf(a87.B0(((a87) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    gl6 gl6Var = new gl6();
                    gl6 gl6Var2 = new gl6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            vi7.c((TLRPC.Message) arrayList.get(i), gl6Var, gl6Var2);
                        } catch (Exception e) {
                            ov6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    ov6Var.getMessagesStorage().K0(gl6Var, gl6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
        }
    }
}
