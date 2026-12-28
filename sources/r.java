// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        uy1 uy1Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                wie wieVar = (wie) obj2;
                Context context = (Context) obj;
                if (!a1Var.g2) {
                    if (a1Var.i2 != null) {
                        if (a1Var.b1() == null) {
                        }
                    } else if (a1Var.h2 == null || a1Var.c1() == null) {
                    }
                    boolean z = a1Var.f2 == b6f.h(a1Var.a).e();
                    g16 I = g16.I(a1Var.c, wieVar, a1Var.B2);
                    I.l(R.drawable.input_notify_off, ki6.M0(2131745139, null), new a(a1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, ki6.M0(z ? 2131745070 : 2131745421, null), new jy6(a1Var, context, wieVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                xa7 xa7Var = (xa7) obj2;
                ra7 ra7Var = (ra7) obj;
                float f = ChatActivityEnterView.s9;
                wie wieVar2 = chatActivityEnterView.N4;
                if (!xa7Var.S3() && (uy1Var = chatActivityEnterView.I0) != null && !TextUtils.isEmpty(uy1Var.getTextToUse())) {
                    if (ra7Var == null || (ra7Var.c && !ra7Var.i)) {
                        int i = xa7Var.D;
                        if (i == 1 || i == 3 || i == 8) {
                            vc7 vc7Var = new vc7(chatActivityEnterView.getContext(), wieVar2);
                            vc7Var.k0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (ra7Var != null) {
                                ArrayList arrayList2 = ra7Var.d;
                                int i2 = 0;
                                while (i2 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.D0((xa7) arrayList2.get(i2), i2 == 0));
                                    i2++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.D0(xa7Var, true));
                            }
                            vc7Var.r(arrayList);
                            g16 I2 = g16.I(chatActivityEnterView.e2, wieVar2, chatActivityEnterView.x2);
                            vb7 vb7Var = new vb7(chatActivityEnterView.getContext(), R.raw.position_below, ki6.M0(2131752503, null), R.raw.position_above, ki6.M0(2131752502, null), chatActivityEnterView.N4);
                            vb7Var.a(!chatActivityEnterView.F8, false);
                            vb7Var.setOnClickListener(new th((Object) chatActivityEnterView, (Object) arrayList, (Object) vb7Var, (Object) vc7Var, (byte) 8));
                            I2.q(vb7Var);
                            I2.b0();
                            vc7Var.q(I2);
                            vc7Var.s(chatActivityEnterView.x2, false, new th((Object) chatActivityEnterView, (Object) ra7Var, (Object) xa7Var, (Object) vc7Var, (byte) 9));
                            vc7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
