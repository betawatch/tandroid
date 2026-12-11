// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                ewb ewbVar = (ewb) obj2;
                Context context = (Context) obj;
                if (!b1Var.d2) {
                    if (b1Var.f2 != null) {
                        if (b1Var.a1() == null) {
                        }
                    } else if (b1Var.e2 == null || b1Var.b1() == null) {
                    }
                    boolean z = b1Var.c2 == djc.h(b1Var.a).e();
                    uz5 I = uz5.I(b1Var.c, ewbVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, jh6.M0(2131745233, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, jh6.M0(z ? 2131745164 : 2131745515, null), new kx6(b1Var, context, ewbVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                ca7 ca7Var = (ca7) obj2;
                x97 x97Var = (x97) obj;
                int i = ChatActivityEnterView.W7;
                ewb ewbVar2 = chatActivityEnterView.K4;
                if (!ca7Var.G3() && (az1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(az1Var.getTextToUse())) {
                    if (x97Var == null || (x97Var.c && !x97Var.i)) {
                        int i2 = ca7Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            dc7 dc7Var = new dc7(chatActivityEnterView.getContext(), ewbVar2);
                            dc7Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (x97Var != null) {
                                ArrayList arrayList2 = x97Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.A0((ca7) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.A0(ca7Var, true));
                            }
                            dc7Var.r(arrayList);
                            uz5 I2 = uz5.I(chatActivityEnterView.b2, ewbVar2, chatActivityEnterView.u2);
                            db7 db7Var = new db7(chatActivityEnterView.getContext(), R.raw.position_below, jh6.M0(2131752535, null), R.raw.position_above, jh6.M0(2131752534, null), chatActivityEnterView.K4);
                            db7Var.a(!chatActivityEnterView.m7, false);
                            db7Var.setOnClickListener(new vg((Object) chatActivityEnterView, (Object) arrayList, (Object) db7Var, (Object) dc7Var, (byte) 8));
                            I2.q(db7Var);
                            I2.b0();
                            dc7Var.q(I2);
                            dc7Var.s(chatActivityEnterView.u2, false, new vg((Object) chatActivityEnterView, (Object) x97Var, (Object) ca7Var, (Object) dc7Var, (byte) 9));
                            dc7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
