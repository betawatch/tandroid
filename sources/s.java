// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ s(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        az1 az1Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                rxb rxbVar = (rxb) obj2;
                Context context = (Context) obj;
                if (!b1Var.d2) {
                    if (b1Var.f2 != null) {
                        if (b1Var.a1() == null) {
                        }
                    } else if (b1Var.e2 == null || b1Var.b1() == null) {
                    }
                    boolean z = b1Var.c2 == wkc.h(b1Var.a).e();
                    q06 I = q06.I(b1Var.c, rxbVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, fi6.M0(2131745217, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, fi6.M0(z ? 2131745148 : 2131745499, null), new fy6(b1Var, context, rxbVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                xa7 xa7Var = (xa7) obj2;
                sa7 sa7Var = (sa7) obj;
                int i = ChatActivityEnterView.U7;
                rxb rxbVar2 = chatActivityEnterView.K4;
                if (!xa7Var.H3() && (az1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(az1Var.getTextToUse())) {
                    if (sa7Var == null || (sa7Var.c && !sa7Var.i)) {
                        int i2 = xa7Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            yc7 yc7Var = new yc7(chatActivityEnterView.getContext(), rxbVar2);
                            yc7Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (sa7Var != null) {
                                ArrayList arrayList2 = sa7Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.A0((xa7) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.A0(xa7Var, true));
                            }
                            yc7Var.r(arrayList);
                            q06 I2 = q06.I(chatActivityEnterView.b2, rxbVar2, chatActivityEnterView.u2);
                            xb7 xb7Var = new xb7(chatActivityEnterView.getContext(), R.raw.position_below, fi6.M0(2131752535, null), R.raw.position_above, fi6.M0(2131752534, null), chatActivityEnterView.K4);
                            xb7Var.a(!chatActivityEnterView.k7, false);
                            xb7Var.setOnClickListener(new wg((Object) chatActivityEnterView, (Object) arrayList, (Object) xb7Var, (Object) yc7Var, (byte) 8));
                            I2.q(xb7Var);
                            I2.b0();
                            yc7Var.q(I2);
                            yc7Var.s(chatActivityEnterView.u2, false, new wg((Object) chatActivityEnterView, (Object) sa7Var, (Object) xa7Var, (Object) yc7Var, (byte) 9));
                            yc7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
