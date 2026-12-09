// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm3 b;

    public /* synthetic */ kj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = bm3Var.K2;
                if (bm3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != bm3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (gi3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat M0 = bm3Var.getMessagesController().M0(Long.valueOf(-longValue));
                        if (M0 != null && !we2.B(M0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = bm3Var.y3() && bm3Var.F2();
                    if (z3) {
                        ArrayList arrayList2 = bm3Var.F2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((hu6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = bm3Var.F2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    wz5 K = wz5.K(bm3Var, view);
                    K.l(R.drawable.msg_sendfile, kh6.M0(z4 ? 2131745299 : 2131745300, null), new bj3(bm3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, kh6.M0(2131745247, null), new bj3(bm3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, kh6.M0(z ? 2131745178 : 2131745523, null), new mjc((byte) 15, bm3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                bm3 bm3Var2 = this.b;
                bm3Var2.K4(bm3Var2.K2, dv7.o1, true, true, null);
                break;
            case 2:
                bm3Var.E4(view);
                break;
            default:
                bm3Var.getContactsController().B();
                bm3Var.f5();
                break;
        }
        return true;
    }
}
