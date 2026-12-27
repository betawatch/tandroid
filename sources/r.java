// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
        p02 p02Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                krd krdVar = (krd) obj2;
                Context context = (Context) obj;
                if (!a1Var.g2) {
                    if (a1Var.i2 != null) {
                        if (a1Var.b1() == null) {
                        }
                    } else if (a1Var.h2 == null || a1Var.c1() == null) {
                    }
                    boolean z = a1Var.f2 == mfe.h(a1Var.a).e();
                    y66 I = y66.I(a1Var.c, krdVar, a1Var.B2);
                    I.l(R.drawable.input_notify_off, qo6.M0(2131745139, null), new a(a1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, qo6.M0(z ? 2131745070 : 2131745421, null), new h57(a1Var, context, krdVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                vh7 vh7Var = (vh7) obj2;
                qh7 qh7Var = (qh7) obj;
                float f = ChatActivityEnterView.s9;
                krd krdVar2 = chatActivityEnterView.N4;
                if (!vh7Var.R3() && (p02Var = chatActivityEnterView.I0) != null && !TextUtils.isEmpty(p02Var.getTextToUse())) {
                    if (qh7Var == null || (qh7Var.c && !qh7Var.i)) {
                        int i = vh7Var.D;
                        if (i == 1 || i == 3 || i == 8) {
                            vj7 vj7Var = new vj7(chatActivityEnterView.getContext(), krdVar2);
                            vj7Var.k0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (qh7Var != null) {
                                ArrayList arrayList2 = qh7Var.d;
                                int i2 = 0;
                                while (i2 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.D0((vh7) arrayList2.get(i2), i2 == 0));
                                    i2++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.D0(vh7Var, true));
                            }
                            vj7Var.r(arrayList);
                            y66 I2 = y66.I(chatActivityEnterView.e2, krdVar2, chatActivityEnterView.x2);
                            wi7 wi7Var = new wi7(chatActivityEnterView.getContext(), R.raw.position_below, qo6.M0(2131752503, null), R.raw.position_above, qo6.M0(2131752502, null), chatActivityEnterView.N4);
                            wi7Var.a(!chatActivityEnterView.F8, false);
                            wi7Var.setOnClickListener(new wh((Object) chatActivityEnterView, (Object) arrayList, (Object) wi7Var, (Object) vj7Var, (byte) 8));
                            I2.q(wi7Var);
                            I2.b0();
                            vj7Var.q(I2);
                            vj7Var.s(chatActivityEnterView.x2, false, new wh((Object) chatActivityEnterView, (Object) qh7Var, (Object) vh7Var, (Object) vj7Var, (byte) 9));
                            vj7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
