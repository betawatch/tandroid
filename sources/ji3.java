// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl3 b;

    public /* synthetic */ ji3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = bl3Var.K2;
                if (bl3Var.getParentActivity() == null) {
                    break;
                } else {
                    boolean z = !arrayList.isEmpty();
                    boolean z2 = true;
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (z && longValue != bl3Var.getUserConfig().e()) {
                            z = false;
                        }
                        if (fh3.B(longValue)) {
                            z2 = false;
                        }
                        TLRPC.Chat N0 = bl3Var.getMessagesController().N0(Long.valueOf(-longValue));
                        if (N0 != null && !de2.B(N0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = bl3Var.z3() && bl3Var.G2();
                    if (z3) {
                        ArrayList arrayList2 = bl3Var.F2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((lq6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = bl3Var.F2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    bw5 I = bw5.I(bl3Var, view);
                    I.k(R.drawable.msg_sendfile, nd6.M0(z4 ? 2131745331 : 2131745332, null), new ai3(bl3Var, (byte) 22), z3);
                    I.b(R.drawable.input_notify_off, nd6.M0(2131745279, null), new ai3(bl3Var, (byte) 23), false);
                    I.k(R.drawable.msg_calendar2, nd6.M0(z ? 2131745210 : 2131745555, null), new zdc((byte) 15, bl3Var, z), z2);
                    I.a0();
                    break;
                }
                break;
            case 1:
                bl3 bl3Var2 = this.b;
                bl3Var2.K4(bl3Var2.K2, op7.o1, true, true, null);
                break;
            case 2:
                bl3Var.E4(view);
                break;
            default:
                bl3Var.getContactsController().B();
                bl3Var.f5();
                break;
        }
        return true;
    }
}
