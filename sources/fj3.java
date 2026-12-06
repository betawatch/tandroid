// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl3 b;

    public /* synthetic */ fj3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = xl3Var.K2;
                if (xl3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != xl3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (ai3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat M0 = xl3Var.getMessagesController().M0(Long.valueOf(-longValue));
                        if (M0 != null && !se2.B(M0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = xl3Var.y3() && xl3Var.F2();
                    if (z3) {
                        ArrayList arrayList2 = xl3Var.F2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((ct6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = xl3Var.F2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    sy5 K = sy5.K(xl3Var, view);
                    K.l(R.drawable.msg_sendfile, fg6.M0(z4 ? 2131745308 : 2131745309, null), new vi3(xl3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, fg6.M0(2131745256, null), new vi3(xl3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, fg6.M0(z ? 2131745187 : 2131745532, null), new tic((byte) 15, xl3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                xl3 xl3Var2 = this.b;
                xl3Var2.K4(xl3Var2.K2, yt7.o1, true, true, null);
                break;
            case 2:
                xl3Var.E4(view);
                break;
            default:
                xl3Var.getContactsController().B();
                xl3Var.f5();
                break;
        }
        return true;
    }
}
