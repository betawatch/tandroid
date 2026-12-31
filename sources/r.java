// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
        ux1 ux1Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                wue wueVar = (wue) obj2;
                Context context = (Context) obj;
                if (!a1Var.g2) {
                    if (a1Var.i2 != null) {
                        if (a1Var.b1() == null) {
                        }
                    } else if (a1Var.h2 == null || a1Var.c1() == null) {
                    }
                    boolean z = a1Var.f2 == zhf.h(a1Var.a).e();
                    wx5 I = wx5.I(a1Var.c, wueVar, a1Var.B2);
                    I.l(R.drawable.input_notify_off, rf6.M0(2131745106, null), new a(a1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, rf6.M0(z ? 2131745037 : 2131745388, null), new ft6(a1Var, context, wueVar, (byte) 7), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                z77 z77Var = (z77) obj2;
                u77 u77Var = (u77) obj;
                float f = ChatActivityEnterView.s9;
                wue wueVar2 = chatActivityEnterView.N4;
                if (!z77Var.T3() && (ux1Var = chatActivityEnterView.I0) != null && !TextUtils.isEmpty(ux1Var.getTextToUse())) {
                    if (u77Var == null || (u77Var.c && !u77Var.i)) {
                        int i = z77Var.D;
                        if (i == 1 || i == 3 || i == 8) {
                            w97 w97Var = new w97(chatActivityEnterView.getContext(), wueVar2);
                            w97Var.k0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (u77Var != null) {
                                ArrayList arrayList2 = u77Var.d;
                                int i2 = 0;
                                while (i2 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.C0((z77) arrayList2.get(i2), i2 == 0));
                                    i2++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.C0(z77Var, true));
                            }
                            w97Var.r(arrayList);
                            wx5 I2 = wx5.I(chatActivityEnterView.e2, wueVar2, chatActivityEnterView.x2);
                            x87 x87Var = new x87(chatActivityEnterView.getContext(), R.raw.position_below, rf6.M0(2131752503, null), R.raw.position_above, rf6.M0(2131752502, null), chatActivityEnterView.N4);
                            x87Var.a(!chatActivityEnterView.F8, false);
                            x87Var.setOnClickListener(new vh((Object) chatActivityEnterView, (Object) arrayList, (Object) x87Var, (Object) w97Var, (byte) 8));
                            I2.q(x87Var);
                            I2.b0();
                            w97Var.q(I2);
                            w97Var.s(chatActivityEnterView.x2, false, new vh((Object) chatActivityEnterView, (Object) u77Var, (Object) z77Var, (Object) w97Var, (byte) 9));
                            w97Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
