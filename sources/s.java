// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                cyb cybVar = (cyb) obj2;
                Context context = (Context) obj;
                if (!b1Var.d2) {
                    if (b1Var.f2 != null) {
                        if (b1Var.a1() == null) {
                        }
                    } else if (b1Var.e2 == null || b1Var.b1() == null) {
                    }
                    boolean z = b1Var.c2 == ilc.h(b1Var.a).e();
                    v06 I = v06.I(b1Var.c, cybVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, ki6.M0(2131745217, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, ki6.M0(z ? 2131745148 : 2131745499, null), new ly6(b1Var, context, cybVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                db7 db7Var = (db7) obj2;
                ya7 ya7Var = (ya7) obj;
                int i = ChatActivityEnterView.U7;
                cyb cybVar2 = chatActivityEnterView.K4;
                if (!db7Var.H3() && (az1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(az1Var.getTextToUse())) {
                    if (ya7Var == null || (ya7Var.c && !ya7Var.i)) {
                        int i2 = db7Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            ed7 ed7Var = new ed7(chatActivityEnterView.getContext(), cybVar2);
                            ed7Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (ya7Var != null) {
                                ArrayList arrayList2 = ya7Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.A0((db7) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.A0(db7Var, true));
                            }
                            ed7Var.r(arrayList);
                            v06 I2 = v06.I(chatActivityEnterView.b2, cybVar2, chatActivityEnterView.u2);
                            ec7 ec7Var = new ec7(chatActivityEnterView.getContext(), R.raw.position_below, ki6.M0(2131752535, null), R.raw.position_above, ki6.M0(2131752534, null), chatActivityEnterView.K4);
                            ec7Var.a(!chatActivityEnterView.k7, false);
                            ec7Var.setOnClickListener(new wg((Object) chatActivityEnterView, (Object) arrayList, (Object) ec7Var, (Object) ed7Var, (byte) 8));
                            I2.q(ec7Var);
                            I2.b0();
                            ed7Var.q(I2);
                            ed7Var.s(chatActivityEnterView.u2, false, new wg((Object) chatActivityEnterView, (Object) ya7Var, (Object) db7Var, (Object) ed7Var, (byte) 9));
                            ed7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
