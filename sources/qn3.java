// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq3 b;

    public /* synthetic */ qn3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = gq3Var.N2;
                if (gq3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != gq3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (km3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat N0 = gq3Var.getMessagesController().N0(Long.valueOf(-longValue));
                        if (N0 != null && !hh2.B(N0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = gq3Var.G3() && gq3Var.N2();
                    if (z3) {
                        ArrayList arrayList2 = gq3Var.I2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((a27) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = gq3Var.I2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    g76 K = g76.K(gq3Var, view);
                    K.l(R.drawable.msg_sendfile, xo6.M0(z4 ? 2131745188 : 2131745189, null), new gn3(gq3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, xo6.M0(2131745136, null), new gn3(gq3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, xo6.M0(z ? 2131745067 : 2131745418, null), new gwc((byte) 15, gq3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                gq3 gq3Var2 = this.b;
                gq3Var2.S4(gq3Var2.N2, j38.o1, true, true, null);
                break;
            case 2:
                gq3Var.M4(view);
                break;
            default:
                gq3Var.getContactsController().B();
                gq3Var.n5();
                break;
        }
        return true;
    }
}
