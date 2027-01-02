// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class th3 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ th3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = dk3Var.N2;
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
                        if (pth.B(longValue)) {
                            z2 = false;
                        }
                        jlb O0 = dk3Var.getMessagesController().O0(Long.valueOf(-longValue));
                        if (O0 != null && !lc2.B(O0)) {
                            z2 = false;
                        }
                    }
                    boolean z3 = dk3Var.G3() && dk3Var.N2();
                    if (z3) {
                        ArrayList arrayList2 = dk3Var.I2;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                if (((vp6) obj).b()) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    ArrayList arrayList3 = dk3Var.I2;
                    boolean z4 = arrayList3 != null && arrayList3.size() > 1;
                    uv5 K = uv5.K(dk3Var, view);
                    K.l(R.drawable.msg_sendfile, md6.M0(z4 ? 2131745158 : 2131745159, null), new ih3(dk3Var, (byte) 22), z3);
                    K.b(R.drawable.input_notify_off, md6.M0(2131745106, null), new ih3(dk3Var, (byte) 23), false);
                    K.l(R.drawable.msg_calendar2, md6.M0(z ? 2131745037 : 2131745388, null), new xhf(dk3Var, z, (byte) 15), z2);
                    K.c0();
                    break;
                }
                break;
            case 1:
                dk3 dk3Var2 = this.b;
                dk3Var2.S4(dk3Var2.N2, jq7.o1, true, true, null);
                break;
            case 2:
                dk3Var.M4(view);
                break;
            default:
                dk3Var.getContactsController().B();
                dk3Var.o5();
                break;
        }
        return true;
    }
}
