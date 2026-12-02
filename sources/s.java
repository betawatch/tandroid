// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        vy1 vy1Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                stb stbVar = (stb) obj2;
                Context context = (Context) obj;
                if (!b1Var.d2) {
                    if (b1Var.f2 != null) {
                        if (b1Var.a1() == null) {
                        }
                    } else if (b1Var.e2 == null || b1Var.b1() == null) {
                    }
                    boolean z = b1Var.c2 == ygc.h(b1Var.a).e();
                    cy5 I = cy5.I(b1Var.c, stbVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, pf6.M0(2131745298, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, pf6.M0(z ? 2131745229 : 2131745574, null), new aw6(b1Var, context, stbVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                t87 t87Var = (t87) obj2;
                o87 o87Var = (o87) obj;
                int i = ChatActivityEnterView.Y7;
                stb stbVar2 = chatActivityEnterView.K4;
                if (!t87Var.F3() && (vy1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(vy1Var.getTextToUse())) {
                    if (o87Var == null || (o87Var.c && !o87Var.i)) {
                        int i2 = t87Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            ta7 ta7Var = new ta7(chatActivityEnterView.getContext(), stbVar2);
                            ta7Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (o87Var != null) {
                                ArrayList arrayList2 = o87Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.B0((t87) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.B0(t87Var, true));
                            }
                            ta7Var.r(arrayList);
                            cy5 I2 = cy5.I(chatActivityEnterView.b2, stbVar2, chatActivityEnterView.u2);
                            u97 u97Var = new u97(chatActivityEnterView.getContext(), R.raw.position_below, pf6.M0(2131752533, null), R.raw.position_above, pf6.M0(2131752532, null), chatActivityEnterView.K4);
                            u97Var.a(!chatActivityEnterView.o7, false);
                            u97Var.setOnClickListener(new jg((Object) chatActivityEnterView, (Object) arrayList, (Object) u97Var, (Object) ta7Var, (byte) 8));
                            I2.q(u97Var);
                            I2.b0();
                            ta7Var.q(I2);
                            ta7Var.s(chatActivityEnterView.u2, false, new jg((Object) chatActivityEnterView, (Object) o87Var, (Object) t87Var, (Object) ta7Var, (byte) 9));
                            ta7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
