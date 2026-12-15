// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                yxb yxbVar = (yxb) obj2;
                Context context = (Context) obj;
                if (!b1Var.d2) {
                    if (b1Var.f2 != null) {
                        if (b1Var.a1() == null) {
                        }
                    } else if (b1Var.e2 == null || b1Var.b1() == null) {
                    }
                    boolean z = b1Var.c2 == dlc.h(b1Var.a).e();
                    s06 I = s06.I(b1Var.c, yxbVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, hi6.M0(2131745217, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, hi6.M0(z ? 2131745148 : 2131745499, null), new iy6(b1Var, context, yxbVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                ab7 ab7Var = (ab7) obj2;
                va7 va7Var = (va7) obj;
                int i = ChatActivityEnterView.U7;
                yxb yxbVar2 = chatActivityEnterView.K4;
                if (!ab7Var.H3() && (az1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(az1Var.getTextToUse())) {
                    if (va7Var == null || (va7Var.c && !va7Var.i)) {
                        int i2 = ab7Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            bd7 bd7Var = new bd7(chatActivityEnterView.getContext(), yxbVar2);
                            bd7Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (va7Var != null) {
                                ArrayList arrayList2 = va7Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.A0((ab7) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.A0(ab7Var, true));
                            }
                            bd7Var.r(arrayList);
                            s06 I2 = s06.I(chatActivityEnterView.b2, yxbVar2, chatActivityEnterView.u2);
                            bc7 bc7Var = new bc7(chatActivityEnterView.getContext(), R.raw.position_below, hi6.M0(2131752535, null), R.raw.position_above, hi6.M0(2131752534, null), chatActivityEnterView.K4);
                            bc7Var.a(!chatActivityEnterView.k7, false);
                            bc7Var.setOnClickListener(new wg((Object) chatActivityEnterView, (Object) arrayList, (Object) bc7Var, (Object) bd7Var, (byte) 8));
                            I2.q(bc7Var);
                            I2.b0();
                            bd7Var.q(I2);
                            bd7Var.s(chatActivityEnterView.u2, false, new wg((Object) chatActivityEnterView, (Object) va7Var, (Object) ab7Var, (Object) bd7Var, (byte) 9));
                            bd7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
