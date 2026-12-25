// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class on3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq3 b;

    public /* synthetic */ on3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = eq3Var.N2;
                if (eq3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != eq3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (im3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat O0 = eq3Var.getMessagesController().O0(Long.valueOf(-longValue));
                        if (O0 != null && !fh2.B(O0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = eq3Var.G3() && eq3Var.N2();
                    if (z3) {
                        ArrayList arrayList2 = eq3Var.I2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((l17) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = eq3Var.I2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    d76 K = d76.K(eq3Var, view);
                    K.l(R.drawable.msg_sendfile, uo6.M0(z4 ? 2131745191 : 2131745192, null), new en3(eq3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, uo6.M0(2131745139, null), new en3(eq3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, uo6.M0(z ? 2131745070 : 2131745421, null), new xuc((byte) 15, eq3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                eq3 eq3Var2 = this.b;
                eq3Var2.S4(eq3Var2.N2, v28.o1, true, true, null);
                break;
            case 2:
                eq3Var.M4(view);
                break;
            default:
                eq3Var.getContactsController().B();
                eq3Var.n5();
                break;
        }
        return true;
    }
}
