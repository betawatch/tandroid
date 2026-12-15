// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                ayb aybVar = (ayb) obj2;
                Context context = (Context) obj;
                if (!b1Var.d2) {
                    if (b1Var.f2 != null) {
                        if (b1Var.a1() == null) {
                        }
                    } else if (b1Var.e2 == null || b1Var.b1() == null) {
                    }
                    boolean z = b1Var.c2 == glc.h(b1Var.a).e();
                    t06 I = t06.I(b1Var.c, aybVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, ii6.M0(2131745217, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, ii6.M0(z ? 2131745148 : 2131745499, null), new jy6(b1Var, context, aybVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                bb7 bb7Var = (bb7) obj2;
                wa7 wa7Var = (wa7) obj;
                int i = ChatActivityEnterView.U7;
                ayb aybVar2 = chatActivityEnterView.K4;
                if (!bb7Var.H3() && (az1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(az1Var.getTextToUse())) {
                    if (wa7Var == null || (wa7Var.c && !wa7Var.i)) {
                        int i2 = bb7Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            cd7 cd7Var = new cd7(chatActivityEnterView.getContext(), aybVar2);
                            cd7Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (wa7Var != null) {
                                ArrayList arrayList2 = wa7Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.A0((bb7) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.A0(bb7Var, true));
                            }
                            cd7Var.r(arrayList);
                            t06 I2 = t06.I(chatActivityEnterView.b2, aybVar2, chatActivityEnterView.u2);
                            cc7 cc7Var = new cc7(chatActivityEnterView.getContext(), R.raw.position_below, ii6.M0(2131752535, null), R.raw.position_above, ii6.M0(2131752534, null), chatActivityEnterView.K4);
                            cc7Var.a(!chatActivityEnterView.k7, false);
                            cc7Var.setOnClickListener(new wg((Object) chatActivityEnterView, (Object) arrayList, (Object) cc7Var, (Object) cd7Var, (byte) 8));
                            I2.q(cc7Var);
                            I2.b0();
                            cd7Var.q(I2);
                            cd7Var.s(chatActivityEnterView.u2, false, new wg((Object) chatActivityEnterView, (Object) wa7Var, (Object) bb7Var, (Object) cd7Var, (byte) 9));
                            cd7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
