// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        vy1 vy1Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                hvb hvbVar = (hvb) obj2;
                Context context = (Context) obj;
                if (!b1Var.d2) {
                    if (b1Var.f2 != null) {
                        if (b1Var.a1() == null) {
                        }
                    } else if (b1Var.e2 == null || b1Var.b1() == null) {
                    }
                    boolean z = b1Var.c2 == nic.h(b1Var.a).e();
                    ny5 I = ny5.I(b1Var.c, hvbVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, ag6.M0(2131745255, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, ag6.M0(z ? 2131745186 : 2131745531, null), new lw6(b1Var, context, hvbVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                e97 e97Var = (e97) obj2;
                z87 z87Var = (z87) obj;
                int i = ChatActivityEnterView.Y7;
                hvb hvbVar2 = chatActivityEnterView.K4;
                if (!e97Var.G3() && (vy1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(vy1Var.getTextToUse())) {
                    if (z87Var == null || (z87Var.c && !z87Var.i)) {
                        int i2 = e97Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            eb7 eb7Var = new eb7(chatActivityEnterView.getContext(), hvbVar2);
                            eb7Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (z87Var != null) {
                                ArrayList arrayList2 = z87Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.A0((e97) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.A0(e97Var, true));
                            }
                            eb7Var.r(arrayList);
                            ny5 I2 = ny5.I(chatActivityEnterView.b2, hvbVar2, chatActivityEnterView.u2);
                            fa7 fa7Var = new fa7(chatActivityEnterView.getContext(), R.raw.position_below, ag6.M0(2131752533, null), R.raw.position_above, ag6.M0(2131752532, null), chatActivityEnterView.K4);
                            fa7Var.a(!chatActivityEnterView.o7, false);
                            fa7Var.setOnClickListener(new kg((Object) chatActivityEnterView, (Object) arrayList, (Object) fa7Var, (Object) eb7Var, (byte) 8));
                            I2.q(fa7Var);
                            I2.b0();
                            eb7Var.q(I2);
                            eb7Var.s(chatActivityEnterView.u2, false, new kg((Object) chatActivityEnterView, (Object) z87Var, (Object) e97Var, (Object) eb7Var, (byte) 9));
                            eb7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
