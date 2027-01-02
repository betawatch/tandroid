// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        hx1 hx1Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                ave aveVar = (ave) obj2;
                Context context = (Context) obj;
                if (!a1Var.g2) {
                    if (a1Var.i2 != null) {
                        if (a1Var.b1() == null) {
                        }
                    } else if (a1Var.h2 == null || a1Var.c1() == null) {
                    }
                    boolean z = a1Var.f2 == yhf.h(a1Var.a).e();
                    uv5 I = uv5.I(a1Var.c, aveVar, a1Var.B2);
                    I.l(R.drawable.input_notify_off, md6.M0(2131745106, null), new a(a1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, md6.M0(z ? 2131745037 : 2131745388, null), new ar6(a1Var, context, aveVar, (byte) 7), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                n57 n57Var = (n57) obj2;
                i57 i57Var = (i57) obj;
                float f = ChatActivityEnterView.s9;
                ave aveVar2 = chatActivityEnterView.N4;
                if (!n57Var.T3() && (hx1Var = chatActivityEnterView.I0) != null && !TextUtils.isEmpty(hx1Var.getTextToUse())) {
                    if (i57Var == null || (i57Var.c && !i57Var.i)) {
                        int i = n57Var.D;
                        if (i == 1 || i == 3 || i == 8) {
                            h77 h77Var = new h77(chatActivityEnterView.getContext(), aveVar2);
                            h77Var.k0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (i57Var != null) {
                                ArrayList arrayList2 = i57Var.d;
                                int i2 = 0;
                                while (i2 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.D0((n57) arrayList2.get(i2), i2 == 0));
                                    i2++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.D0(n57Var, true));
                            }
                            h77Var.r(arrayList);
                            uv5 I2 = uv5.I(chatActivityEnterView.e2, aveVar2, chatActivityEnterView.x2);
                            j67 j67Var = new j67(chatActivityEnterView.getContext(), R.raw.position_below, md6.M0(2131752503, null), R.raw.position_above, md6.M0(2131752502, null), chatActivityEnterView.N4);
                            j67Var.a(!chatActivityEnterView.F8, false);
                            j67Var.setOnClickListener(new xh((Object) chatActivityEnterView, (Object) arrayList, (Object) j67Var, (Object) h77Var, (byte) 8));
                            I2.q(j67Var);
                            I2.b0();
                            h77Var.q(I2);
                            h77Var.s(chatActivityEnterView.x2, false, new xh((Object) chatActivityEnterView, (Object) i57Var, (Object) n57Var, (Object) h77Var, (byte) 9));
                            h77Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
