// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp3 b;

    public /* synthetic */ in3(yp3 yp3Var, byte b) {
        this.a = b;
        this.b = yp3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        yp3 yp3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = yp3Var.N2;
                if (yp3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != yp3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (cm3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat O0 = yp3Var.getMessagesController().O0(Long.valueOf(-longValue));
                        if (O0 != null && !xg2.B(O0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = yp3Var.G3() && yp3Var.N2();
                    if (z3) {
                        ArrayList arrayList2 = yp3Var.I2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((f17) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = yp3Var.I2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    w66 K = w66.K(yp3Var, view);
                    K.l(R.drawable.msg_sendfile, oo6.M0(z4 ? 2131745191 : 2131745192, null), new ym3(yp3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, oo6.M0(2131745139, null), new ym3(yp3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, oo6.M0(z ? 2131745070 : 2131745421, null), new zde((byte) 15, yp3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                yp3 yp3Var2 = this.b;
                yp3Var2.S4(yp3Var2.N2, q28.o1, true, true, null);
                break;
            case 2:
                yp3Var.M4(view);
                break;
            default:
                yp3Var.getContactsController().B();
                yp3Var.n5();
                break;
        }
        return true;
    }
}
