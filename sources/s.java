// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        ez1 ez1Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                iwb iwbVar = (iwb) obj2;
                Context context = (Context) obj;
                if (!b1Var.d2) {
                    if (b1Var.f2 != null) {
                        if (b1Var.a1() == null) {
                        }
                    } else if (b1Var.e2 == null || b1Var.b1() == null) {
                    }
                    boolean z = b1Var.c2 == njc.h(b1Var.a).e();
                    wz5 I = wz5.I(b1Var.c, iwbVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, kh6.M0(2131745247, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, kh6.M0(z ? 2131745178 : 2131745523, null), new wx6(b1Var, context, iwbVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                pa7 pa7Var = (pa7) obj2;
                ka7 ka7Var = (ka7) obj;
                int i = ChatActivityEnterView.W7;
                iwb iwbVar2 = chatActivityEnterView.K4;
                if (!pa7Var.G3() && (ez1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(ez1Var.getTextToUse())) {
                    if (ka7Var == null || (ka7Var.c && !ka7Var.i)) {
                        int i2 = pa7Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            pc7 pc7Var = new pc7(chatActivityEnterView.getContext(), iwbVar2);
                            pc7Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (ka7Var != null) {
                                ArrayList arrayList2 = ka7Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.A0((pa7) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.A0(pa7Var, true));
                            }
                            pc7Var.r(arrayList);
                            wz5 I2 = wz5.I(chatActivityEnterView.b2, iwbVar2, chatActivityEnterView.u2);
                            qb7 qb7Var = new qb7(chatActivityEnterView.getContext(), R.raw.position_below, kh6.M0(2131752534, null), R.raw.position_above, kh6.M0(2131752533, null), chatActivityEnterView.K4);
                            qb7Var.a(!chatActivityEnterView.m7, false);
                            qb7Var.setOnClickListener(new wg((Object) chatActivityEnterView, (Object) arrayList, (Object) qb7Var, (Object) pc7Var, (byte) 8));
                            I2.q(qb7Var);
                            I2.b0();
                            pc7Var.q(I2);
                            pc7Var.s(chatActivityEnterView.u2, false, new wg((Object) chatActivityEnterView, (Object) ka7Var, (Object) pa7Var, (Object) pc7Var, (byte) 9));
                            pc7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
