// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
        yz1 yz1Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                f6c f6cVar = (f6c) obj2;
                Context context = (Context) obj;
                if (!a1Var.g2) {
                    if (a1Var.i2 != null) {
                        if (a1Var.a1() == null) {
                        }
                    } else if (a1Var.h2 == null || a1Var.b1() == null) {
                    }
                    boolean z = a1Var.f2 == ztc.h(a1Var.a).e();
                    y56 I = y56.I(a1Var.c, f6cVar, a1Var.B2);
                    I.l(R.drawable.input_notify_off, on6.M0(2131745181, null), new a(a1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, on6.M0(z ? 2131745112 : 2131745463, null), new e47(a1Var, context, f6cVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                ug7 ug7Var = (ug7) obj2;
                pg7 pg7Var = (pg7) obj;
                float f = ChatActivityEnterView.j9;
                f6c f6cVar2 = chatActivityEnterView.N4;
                if (!ug7Var.K3() && (yz1Var = chatActivityEnterView.I0) != null && !TextUtils.isEmpty(yz1Var.getTextToUse())) {
                    if (pg7Var == null || (pg7Var.c && !pg7Var.i)) {
                        int i = ug7Var.D;
                        if (i == 1 || i == 3 || i == 8) {
                            ui7 ui7Var = new ui7(chatActivityEnterView.getContext(), f6cVar2);
                            ui7Var.k0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (pg7Var != null) {
                                ArrayList arrayList2 = pg7Var.d;
                                int i2 = 0;
                                while (i2 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.C0((ug7) arrayList2.get(i2), i2 == 0));
                                    i2++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.C0(ug7Var, true));
                            }
                            ui7Var.r(arrayList);
                            y56 I2 = y56.I(chatActivityEnterView.e2, f6cVar2, chatActivityEnterView.x2);
                            uh7 uh7Var = new uh7(chatActivityEnterView.getContext(), R.raw.position_below, on6.M0(2131752535, null), R.raw.position_above, on6.M0(2131752534, null), chatActivityEnterView.N4);
                            uh7Var.a(!chatActivityEnterView.x8, false);
                            uh7Var.setOnClickListener(new xg((Object) chatActivityEnterView, (Object) arrayList, (Object) uh7Var, (Object) ui7Var, (byte) 8));
                            I2.q(uh7Var);
                            I2.b0();
                            ui7Var.q(I2);
                            ui7Var.s(chatActivityEnterView.x2, false, new xg((Object) chatActivityEnterView, (Object) pg7Var, (Object) ug7Var, (Object) ui7Var, (byte) 9));
                            ui7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
