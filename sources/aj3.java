// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl3 b;

    public /* synthetic */ aj3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = sl3Var.K2;
                if (sl3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != sl3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (vh3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat M0 = sl3Var.getMessagesController().M0(Long.valueOf(-longValue));
                        if (M0 != null && !oe2.B(M0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = sl3Var.z3() && sl3Var.G2();
                    if (z3) {
                        ArrayList arrayList2 = sl3Var.F2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((ms6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = sl3Var.F2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    dy5 K = dy5.K(sl3Var, view);
                    K.l(R.drawable.msg_sendfile, qf6.M0(z4 ? 2131745348 : 2131745349, null), new qi3(sl3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, qf6.M0(2131745296, null), new qi3(sl3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, qf6.M0(z ? 2131745227 : 2131745572, null), new xgc((byte) 15, sl3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                sl3 sl3Var2 = this.b;
                sl3Var2.K4(sl3Var2.K2, es7.o1, true, true, null);
                break;
            case 2:
                sl3Var.E4(view);
                break;
            default:
                sl3Var.getContactsController().B();
                sl3Var.f5();
                break;
        }
        return true;
    }
}
