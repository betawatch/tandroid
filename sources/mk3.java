// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an3 b;

    public /* synthetic */ mk3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = an3Var.N2;
                if (an3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != an3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (gj3.B(longValue)) {
                            z2 = false;
                        }
                        bxb O0 = an3Var.getMessagesController().O0(Long.valueOf(-longValue));
                        if (O0 != null && !qe2.B(O0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = an3Var.G3() && an3Var.N2();
                    if (z3) {
                        ArrayList arrayList2 = an3Var.I2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((bw6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = an3Var.I2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    h16 K = h16.K(an3Var, view);
                    K.l(R.drawable.msg_sendfile, fj6.M0(z4 ? 2131745158 : 2131745159, null), new ck3(an3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, fj6.M0(2131745106, null), new ck3(an3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, fj6.M0(z ? 2131745037 : 2131745388, null), new s9f(an3Var, z, (byte) 15), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                an3 an3Var2 = this.b;
                an3Var2.S4(an3Var2.N2, ex7.o1, true, true, null);
                break;
            case 2:
                an3Var.M4(view);
                break;
            default:
                an3Var.getContactsController().B();
                an3Var.n5();
                break;
        }
        return true;
    }
}
