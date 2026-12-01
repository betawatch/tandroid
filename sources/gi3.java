// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;

    public /* synthetic */ gi3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = yk3Var.K2;
                if (yk3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != yk3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (bh3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat M0 = yk3Var.getMessagesController().M0(Long.valueOf(-longValue));
                        if (M0 != null && !ae2.B(M0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = yk3Var.y3() && yk3Var.F2();
                    if (z3) {
                        ArrayList arrayList2 = yk3Var.F2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((sr6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = yk3Var.F2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    ix5 K = ix5.K(yk3Var, view);
                    K.l(R.drawable.msg_sendfile, ve6.M0(z4 ? 2131745355 : 2131745356, null), new wh3(yk3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, ve6.M0(2131745303, null), new wh3(yk3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, ve6.M0(z ? 2131745234 : 2131745579, null), new agc((byte) 15, yk3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                yk3 yk3Var2 = this.b;
                yk3Var2.J4(yk3Var2.K2, nr7.o1, true, true, null);
                break;
            case 2:
                yk3Var.D4(view);
                break;
            default:
                yk3Var.getContactsController().B();
                yk3Var.e5();
                break;
        }
        return true;
    }
}
