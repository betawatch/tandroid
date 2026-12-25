// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        u02 u02Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                z6c z6cVar = (z6c) obj2;
                Context context = (Context) obj;
                if (!a1Var.g2) {
                    if (a1Var.i2 != null) {
                        if (a1Var.b1() == null) {
                        }
                    } else if (a1Var.h2 == null || a1Var.c1() == null) {
                    }
                    boolean z = a1Var.f2 == yuc.h(a1Var.a).e();
                    d76 I = d76.I(a1Var.c, z6cVar, a1Var.B2);
                    I.l(R.drawable.input_notify_off, uo6.M0(2131745139, null), new a(a1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, uo6.M0(z ? 2131745070 : 2131745421, null), new z47(a1Var, context, z6cVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                qh7 qh7Var = (qh7) obj2;
                lh7 lh7Var = (lh7) obj;
                float f = ChatActivityEnterView.s9;
                z6c z6cVar2 = chatActivityEnterView.N4;
                if (!qh7Var.R3() && (u02Var = chatActivityEnterView.I0) != null && !TextUtils.isEmpty(u02Var.getTextToUse())) {
                    if (lh7Var == null || (lh7Var.c && !lh7Var.i)) {
                        int i = qh7Var.D;
                        if (i == 1 || i == 3 || i == 8) {
                            qj7 qj7Var = new qj7(chatActivityEnterView.getContext(), z6cVar2);
                            qj7Var.k0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (lh7Var != null) {
                                ArrayList arrayList2 = lh7Var.d;
                                int i2 = 0;
                                while (i2 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.D0((qh7) arrayList2.get(i2), i2 == 0));
                                    i2++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.D0(qh7Var, true));
                            }
                            qj7Var.r(arrayList);
                            d76 I2 = d76.I(chatActivityEnterView.e2, z6cVar2, chatActivityEnterView.x2);
                            ri7 ri7Var = new ri7(chatActivityEnterView.getContext(), R.raw.position_below, uo6.M0(2131752503, null), R.raw.position_above, uo6.M0(2131752502, null), chatActivityEnterView.N4);
                            ri7Var.a(!chatActivityEnterView.F8, false);
                            ri7Var.setOnClickListener(new xh((Object) chatActivityEnterView, (Object) arrayList, (Object) ri7Var, (Object) qj7Var, (byte) 8));
                            I2.q(ri7Var);
                            I2.b0();
                            qj7Var.q(I2);
                            qj7Var.s(chatActivityEnterView.x2, false, new xh((Object) chatActivityEnterView, (Object) lh7Var, (Object) qh7Var, (Object) qj7Var, (byte) 9));
                            qj7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
