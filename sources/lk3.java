// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;

    public /* synthetic */ lk3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = zm3Var.N2;
                if (zm3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != zm3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (fj3.B(longValue)) {
                            z2 = false;
                        }
                        tub O0 = zm3Var.getMessagesController().O0(Long.valueOf(-longValue));
                        if (O0 != null && !pe2.B(O0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = zm3Var.G3() && zm3Var.N2();
                    if (z3) {
                        ArrayList arrayList2 = zm3Var.I2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((uu6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = zm3Var.I2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    g16 K = g16.K(zm3Var, view);
                    K.l(R.drawable.msg_sendfile, ki6.M0(z4 ? 2131745191 : 2131745192, null), new bk3(zm3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, ki6.M0(2131745139, null), new bk3(zm3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, ki6.M0(z ? 2131745070 : 2131745421, null), new a6f(zm3Var, z, (byte) 15), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                zm3 zm3Var2 = this.b;
                zm3Var2.S4(zm3Var2.N2, yv7.o1, true, true, null);
                break;
            case 2:
                zm3Var.M4(view);
                break;
            default:
                zm3Var.getContactsController().B();
                zm3Var.n5();
                break;
        }
        return true;
    }
}
