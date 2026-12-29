// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        vy1 vy1Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                ule uleVar = (ule) obj2;
                Context context = (Context) obj;
                if (!a1Var.g2) {
                    if (a1Var.i2 != null) {
                        if (a1Var.b1() == null) {
                        }
                    } else if (a1Var.h2 == null || a1Var.c1() == null) {
                    }
                    boolean z = a1Var.f2 == t9f.h(a1Var.a).e();
                    h16 I = h16.I(a1Var.c, uleVar, a1Var.B2);
                    I.l(R.drawable.input_notify_off, fj6.M0(2131745106, null), new a(a1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, fj6.M0(z ? 2131745037 : 2131745388, null), new qz6(a1Var, context, uleVar, (byte) 7), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                dc7 dc7Var = (dc7) obj2;
                xb7 xb7Var = (xb7) obj;
                float f = ChatActivityEnterView.s9;
                ule uleVar2 = chatActivityEnterView.N4;
                if (!dc7Var.T3() && (vy1Var = chatActivityEnterView.I0) != null && !TextUtils.isEmpty(vy1Var.getTextToUse())) {
                    if (xb7Var == null || (xb7Var.c && !xb7Var.i)) {
                        int i = dc7Var.D;
                        if (i == 1 || i == 3 || i == 8) {
                            be7 be7Var = new be7(chatActivityEnterView.getContext(), uleVar2);
                            be7Var.k0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (xb7Var != null) {
                                ArrayList arrayList2 = xb7Var.d;
                                int i2 = 0;
                                while (i2 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.D0((dc7) arrayList2.get(i2), i2 == 0));
                                    i2++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.D0(dc7Var, true));
                            }
                            be7Var.r(arrayList);
                            h16 I2 = h16.I(chatActivityEnterView.e2, uleVar2, chatActivityEnterView.x2);
                            bd7 bd7Var = new bd7(chatActivityEnterView.getContext(), R.raw.position_below, fj6.M0(2131752503, null), R.raw.position_above, fj6.M0(2131752502, null), chatActivityEnterView.N4);
                            bd7Var.a(!chatActivityEnterView.F8, false);
                            bd7Var.setOnClickListener(new th((Object) chatActivityEnterView, (Object) arrayList, (Object) bd7Var, (Object) be7Var, (byte) 8));
                            I2.q(bd7Var);
                            I2.b0();
                            be7Var.q(I2);
                            be7Var.s(chatActivityEnterView.x2, false, new th((Object) chatActivityEnterView, (Object) xb7Var, (Object) dc7Var, (Object) be7Var, (byte) 9));
                            be7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
