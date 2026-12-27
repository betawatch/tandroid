// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ jn3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = zp3Var.N2;
                if (zp3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != zp3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (dm3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat O0 = zp3Var.getMessagesController().O0(Long.valueOf(-longValue));
                        if (O0 != null && !yg2.B(O0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = zp3Var.G3() && zp3Var.N2();
                    if (z3) {
                        ArrayList arrayList2 = zp3Var.I2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((t17) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = zp3Var.I2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    y66 K = y66.K(zp3Var, view);
                    K.l(R.drawable.msg_sendfile, qo6.M0(z4 ? 2131745191 : 2131745192, null), new zm3(zp3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, qo6.M0(2131745139, null), new zm3(zp3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, qo6.M0(z ? 2131745070 : 2131745421, null), new lfe((byte) 15, zp3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                zp3 zp3Var2 = this.b;
                zp3Var2.S4(zp3Var2.N2, e38.o1, true, true, null);
                break;
            case 2:
                zp3Var.M4(view);
                break;
            default:
                zp3Var.getContactsController().B();
                zp3Var.n5();
                break;
        }
        return true;
    }
}
