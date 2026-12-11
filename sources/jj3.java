// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am3 b;

    public /* synthetic */ jj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = am3Var.K2;
                if (am3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != am3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (fi3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat M0 = am3Var.getMessagesController().M0(Long.valueOf(-longValue));
                        if (M0 != null && !ve2.B(M0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = am3Var.z3() && am3Var.G2();
                    if (z3) {
                        ArrayList arrayList2 = am3Var.F2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((vt6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = am3Var.F2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    uz5 K = uz5.K(am3Var, view);
                    K.l(R.drawable.msg_sendfile, jh6.M0(z4 ? 2131745285 : 2131745286, null), new aj3(am3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, jh6.M0(2131745233, null), new aj3(am3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, jh6.M0(z ? 2131745164 : 2131745515, null), new cjc((byte) 15, am3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                am3 am3Var2 = this.b;
                am3Var2.L4(am3Var2.K2, ru7.o1, true, true, null);
                break;
            case 2:
                am3Var.F4(view);
                break;
            default:
                am3Var.getContactsController().B();
                am3Var.g5();
                break;
        }
        return true;
    }
}
