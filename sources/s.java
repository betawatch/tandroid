// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                nvb nvbVar = (nvb) obj2;
                Context context = (Context) obj;
                if (!b1Var.d2) {
                    if (b1Var.f2 != null) {
                        if (b1Var.a1() == null) {
                        }
                    } else if (b1Var.e2 == null || b1Var.b1() == null) {
                    }
                    boolean z = b1Var.c2 == uic.h(b1Var.a).e();
                    sy5 I = sy5.I(b1Var.c, nvbVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, fg6.M0(2131745256, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, fg6.M0(z ? 2131745187 : 2131745532, null), new rw6(b1Var, context, nvbVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                k97 k97Var = (k97) obj2;
                f97 f97Var = (f97) obj;
                int i = ChatActivityEnterView.W7;
                nvb nvbVar2 = chatActivityEnterView.K4;
                if (!k97Var.G3() && (az1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(az1Var.getTextToUse())) {
                    if (f97Var == null || (f97Var.c && !f97Var.i)) {
                        int i2 = k97Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            kb7 kb7Var = new kb7(chatActivityEnterView.getContext(), nvbVar2);
                            kb7Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (f97Var != null) {
                                ArrayList arrayList2 = f97Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.A0((k97) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.A0(k97Var, true));
                            }
                            kb7Var.r(arrayList);
                            sy5 I2 = sy5.I(chatActivityEnterView.b2, nvbVar2, chatActivityEnterView.u2);
                            la7 la7Var = new la7(chatActivityEnterView.getContext(), R.raw.position_below, fg6.M0(2131752534, null), R.raw.position_above, fg6.M0(2131752533, null), chatActivityEnterView.K4);
                            la7Var.a(!chatActivityEnterView.m7, false);
                            la7Var.setOnClickListener(new qg((Object) chatActivityEnterView, (Object) arrayList, (Object) la7Var, (Object) kb7Var, (byte) 8));
                            I2.q(la7Var);
                            I2.b0();
                            kb7Var.q(I2);
                            kb7Var.s(chatActivityEnterView.u2, false, new qg((Object) chatActivityEnterView, (Object) f97Var, (Object) k97Var, (Object) kb7Var, (byte) 9));
                            kb7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
