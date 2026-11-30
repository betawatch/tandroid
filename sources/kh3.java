// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ kh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = dk3Var.K2;
                if (dk3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != dk3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (fg3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat M0 = dk3Var.getMessagesController().M0(Long.valueOf(-longValue));
                        if (M0 != null && !fd2.B(M0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = dk3Var.y3() && dk3Var.F2();
                    if (z3) {
                        ArrayList arrayList2 = dk3Var.F2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((rp6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = dk3Var.F2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    gv5 K = gv5.K(dk3Var, view);
                    K.l(R.drawable.msg_sendfile, sc6.M0(z4 ? 2131745355 : 2131745356, null), new ah3(dk3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, sc6.M0(2131745303, null), new ah3(dk3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, sc6.M0(z ? 2131745234 : 2131745579, null), new odc((byte) 15, dk3Var, z), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                dk3 dk3Var2 = this.b;
                dk3Var2.J4(dk3Var2.K2, ep7.o1, true, true, null);
                break;
            case 2:
                dk3Var.D4(view);
                break;
            default:
                dk3Var.getContactsController().B();
                dk3Var.e5();
                break;
        }
        return true;
    }
}
