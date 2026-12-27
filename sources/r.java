// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        o02 o02Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                bqd bqdVar = (bqd) obj2;
                Context context = (Context) obj;
                if (!a1Var.g2) {
                    if (a1Var.i2 != null) {
                        if (a1Var.b1() == null) {
                        }
                    } else if (a1Var.h2 == null || a1Var.c1() == null) {
                    }
                    boolean z = a1Var.f2 == aee.h(a1Var.a).e();
                    w66 I = w66.I(a1Var.c, bqdVar, a1Var.B2);
                    I.l(R.drawable.input_notify_off, oo6.M0(2131745139, null), new a(a1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, oo6.M0(z ? 2131745070 : 2131745421, null), new t47(a1Var, context, bqdVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                hh7 hh7Var = (hh7) obj2;
                ch7 ch7Var = (ch7) obj;
                float f = ChatActivityEnterView.s9;
                bqd bqdVar2 = chatActivityEnterView.N4;
                if (!hh7Var.R3() && (o02Var = chatActivityEnterView.I0) != null && !TextUtils.isEmpty(o02Var.getTextToUse())) {
                    if (ch7Var == null || (ch7Var.c && !ch7Var.i)) {
                        int i = hh7Var.D;
                        if (i == 1 || i == 3 || i == 8) {
                            hj7 hj7Var = new hj7(chatActivityEnterView.getContext(), bqdVar2);
                            hj7Var.k0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (ch7Var != null) {
                                ArrayList arrayList2 = ch7Var.d;
                                int i2 = 0;
                                while (i2 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.D0((hh7) arrayList2.get(i2), i2 == 0));
                                    i2++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.D0(hh7Var, true));
                            }
                            hj7Var.r(arrayList);
                            w66 I2 = w66.I(chatActivityEnterView.e2, bqdVar2, chatActivityEnterView.x2);
                            ii7 ii7Var = new ii7(chatActivityEnterView.getContext(), R.raw.position_below, oo6.M0(2131752503, null), R.raw.position_above, oo6.M0(2131752502, null), chatActivityEnterView.N4);
                            ii7Var.a(!chatActivityEnterView.F8, false);
                            ii7Var.setOnClickListener(new wh((Object) chatActivityEnterView, (Object) arrayList, (Object) ii7Var, (Object) hj7Var, (byte) 8));
                            I2.q(ii7Var);
                            I2.b0();
                            hj7Var.q(I2);
                            hj7Var.s(chatActivityEnterView.x2, false, new wh((Object) chatActivityEnterView, (Object) ch7Var, (Object) hh7Var, (Object) hj7Var, (byte) 9));
                            hj7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
