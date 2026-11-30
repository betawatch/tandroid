// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        wx1 wx1Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                kqb kqbVar = (kqb) obj2;
                Context context = (Context) obj;
                if (!b1Var.h2) {
                    if (b1Var.j2 != null) {
                        if (b1Var.g1() == null) {
                        }
                    } else if (b1Var.i2 == null || b1Var.h1() == null) {
                    }
                    boolean z = b1Var.g2 == pdc.h(b1Var.a).e();
                    gv5 I = gv5.I(b1Var.c, kqbVar, b1Var.C2);
                    I.l(R.drawable.input_notify_off, sc6.M0(2131745303, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, sc6.M0(z ? 2131745234 : 2131745579, null), new ht6(b1Var, context, kqbVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                y57 y57Var = (y57) obj2;
                t57 t57Var = (t57) obj;
                int i = ChatActivityEnterView.X7;
                kqb kqbVar2 = chatActivityEnterView.K4;
                if (!y57Var.F3() && (wx1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(wx1Var.getTextToUse())) {
                    if (t57Var == null || (t57Var.c && !t57Var.i)) {
                        int i2 = y57Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            x77 x77Var = new x77(chatActivityEnterView.getContext(), kqbVar2);
                            x77Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (t57Var != null) {
                                ArrayList arrayList2 = t57Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.B0((y57) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.B0(y57Var, true));
                            }
                            x77Var.r(arrayList);
                            gv5 I2 = gv5.I(chatActivityEnterView.b2, kqbVar2, chatActivityEnterView.u2);
                            y67 y67Var = new y67(chatActivityEnterView.getContext(), R.raw.position_below, sc6.M0(2131752533, null), R.raw.position_above, sc6.M0(2131752532, null), chatActivityEnterView.K4);
                            y67Var.a(!chatActivityEnterView.n7, false);
                            y67Var.setOnClickListener(new bg((Object) chatActivityEnterView, (Object) arrayList, (Object) y67Var, (Object) x77Var, (byte) 8));
                            I2.q(y67Var);
                            I2.b0();
                            x77Var.q(I2);
                            x77Var.s(chatActivityEnterView.u2, false, new bg((Object) chatActivityEnterView, (Object) t57Var, (Object) y57Var, (Object) x77Var, (byte) 9));
                            x77Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
