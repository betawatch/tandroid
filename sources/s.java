// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
        iy1 iy1Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                atb atbVar = (atb) obj2;
                Context context = (Context) obj;
                if (!b1Var.d2) {
                    if (b1Var.f2 != null) {
                        if (b1Var.a1() == null) {
                        }
                    } else if (b1Var.e2 == null || b1Var.b1() == null) {
                    }
                    boolean z = b1Var.c2 == dgc.h(b1Var.a).e();
                    hx5 I = hx5.I(b1Var.c, atbVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, ue6.M0(2131745301, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, ue6.M0(z ? 2131745232 : 2131745577, null), new gv6(b1Var, context, atbVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                z77 z77Var = (z77) obj2;
                u77 u77Var = (u77) obj;
                int i = ChatActivityEnterView.X7;
                atb atbVar2 = chatActivityEnterView.K4;
                if (!z77Var.F3() && (iy1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(iy1Var.getTextToUse())) {
                    if (u77Var == null || (u77Var.c && !u77Var.i)) {
                        int i2 = z77Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            z97 z97Var = new z97(chatActivityEnterView.getContext(), atbVar2);
                            z97Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (u77Var != null) {
                                ArrayList arrayList2 = u77Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.B0((z77) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.B0(z77Var, true));
                            }
                            z97Var.r(arrayList);
                            hx5 I2 = hx5.I(chatActivityEnterView.b2, atbVar2, chatActivityEnterView.u2);
                            a97 a97Var = new a97(chatActivityEnterView.getContext(), R.raw.position_below, ue6.M0(2131752533, null), R.raw.position_above, ue6.M0(2131752532, null), chatActivityEnterView.K4);
                            a97Var.a(!chatActivityEnterView.n7, false);
                            a97Var.setOnClickListener(new bg((Object) chatActivityEnterView, (Object) arrayList, (Object) a97Var, (Object) z97Var, (byte) 8));
                            I2.q(a97Var);
                            I2.b0();
                            z97Var.q(I2);
                            z97Var.s(chatActivityEnterView.u2, false, new bg((Object) chatActivityEnterView, (Object) u77Var, (Object) z77Var, (Object) z97Var, (byte) 9));
                            z97Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
