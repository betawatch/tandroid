// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp3 b;

    public /* synthetic */ km3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = bp3Var.N2;
                if (bp3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != bp3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (gl3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat M0 = bp3Var.getMessagesController().M0(Long.valueOf(-longValue));
                        if (M0 != null && !dg2.B(M0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = bp3Var.G3() && bp3Var.N2();
                    if (z3) {
                        ArrayList arrayList2 = bp3Var.I2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((p07) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = bp3Var.I2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    y56 K = y56.K(bp3Var, view);
                    K.l(R.drawable.msg_sendfile, on6.M0(z4 ? 2131745233 : 2131745234, null), new bm3(bp3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, on6.M0(2131745181, null), new bm3(bp3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, on6.M0(z ? 2131745112 : 2131745463, null), new ytc((byte) 15, bp3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                bp3 bp3Var2 = this.b;
                bp3Var2.S4(bp3Var2.N2, v18.o1, true, true, null);
                break;
            case 2:
                bp3Var.M4(view);
                break;
            default:
                bp3Var.getContactsController().B();
                bp3Var.n5();
                break;
        }
        return true;
    }
}
