// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk3 b;

    public /* synthetic */ nh3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = gk3Var.K2;
                if (gk3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != gk3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (ig3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat M0 = gk3Var.getMessagesController().M0(Long.valueOf(-longValue));
                        if (M0 != null && !gd2.B(M0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = gk3Var.y3() && gk3Var.F2();
                    if (z3) {
                        ArrayList arrayList2 = gk3Var.F2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((uq6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = gk3Var.F2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    jw5 K = jw5.K(gk3Var, view);
                    K.l(R.drawable.msg_sendfile, xd6.M0(z4 ? 2131745355 : 2131745356, null), new dh3(gk3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, xd6.M0(2131745303, null), new dh3(gk3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, xd6.M0(z ? 2131745234 : 2131745579, null), new vec((byte) 15, gk3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                gk3 gk3Var2 = this.b;
                gk3Var2.J4(gk3Var2.K2, lq7.o1, true, true, null);
                break;
            case 2:
                gk3Var.D4(view);
                break;
            default:
                gk3Var.getContactsController().B();
                gk3Var.e5();
                break;
        }
        return true;
    }
}
