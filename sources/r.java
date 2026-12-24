// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        w02 w02Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                h8c h8cVar = (h8c) obj2;
                Context context = (Context) obj;
                if (!a1Var.g2) {
                    if (a1Var.i2 != null) {
                        if (a1Var.b1() == null) {
                        }
                    } else if (a1Var.h2 == null || a1Var.c1() == null) {
                    }
                    boolean z = a1Var.f2 == hwc.h(a1Var.a).e();
                    g76 I = g76.I(a1Var.c, h8cVar, a1Var.B2);
                    I.l(R.drawable.input_notify_off, xo6.M0(2131745136, null), new a(a1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, xo6.M0(z ? 2131745067 : 2131745418, null), new o57(a1Var, context, h8cVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                fi7 fi7Var = (fi7) obj2;
                ai7 ai7Var = (ai7) obj;
                float f = ChatActivityEnterView.s9;
                h8c h8cVar2 = chatActivityEnterView.N4;
                if (!fi7Var.R3() && (w02Var = chatActivityEnterView.I0) != null && !TextUtils.isEmpty(w02Var.getTextToUse())) {
                    if (ai7Var == null || (ai7Var.c && !ai7Var.i)) {
                        int i = fi7Var.D;
                        if (i == 1 || i == 3 || i == 8) {
                            fk7 fk7Var = new fk7(chatActivityEnterView.getContext(), h8cVar2);
                            fk7Var.k0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (ai7Var != null) {
                                ArrayList arrayList2 = ai7Var.d;
                                int i2 = 0;
                                while (i2 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.D0((fi7) arrayList2.get(i2), i2 == 0));
                                    i2++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.D0(fi7Var, true));
                            }
                            fk7Var.r(arrayList);
                            g76 I2 = g76.I(chatActivityEnterView.e2, h8cVar2, chatActivityEnterView.x2);
                            fj7 fj7Var = new fj7(chatActivityEnterView.getContext(), R.raw.position_below, xo6.M0(2131752503, null), R.raw.position_above, xo6.M0(2131752502, null), chatActivityEnterView.N4);
                            fj7Var.a(!chatActivityEnterView.F8, false);
                            fj7Var.setOnClickListener(new xh((Object) chatActivityEnterView, (Object) arrayList, (Object) fj7Var, (Object) fk7Var, (byte) 8));
                            I2.q(fj7Var);
                            I2.b0();
                            fk7Var.q(I2);
                            fk7Var.s(chatActivityEnterView.x2, false, new xh((Object) chatActivityEnterView, (Object) ai7Var, (Object) fi7Var, (Object) fk7Var, (byte) 9));
                            fk7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
