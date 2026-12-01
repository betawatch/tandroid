// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        iy1 iy1Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                ysb ysbVar = (ysb) obj2;
                Context context = (Context) obj;
                if (!b1Var.d2) {
                    if (b1Var.f2 != null) {
                        if (b1Var.a1() == null) {
                        }
                    } else if (b1Var.e2 == null || b1Var.b1() == null) {
                    }
                    boolean z = b1Var.c2 == bgc.h(b1Var.a).e();
                    ix5 I = ix5.I(b1Var.c, ysbVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, ve6.M0(2131745303, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, ve6.M0(z ? 2131745234 : 2131745579, null), new hv6(b1Var, context, ysbVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                a87 a87Var = (a87) obj2;
                v77 v77Var = (v77) obj;
                int i = ChatActivityEnterView.X7;
                ysb ysbVar2 = chatActivityEnterView.K4;
                if (!a87Var.F3() && (iy1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(iy1Var.getTextToUse())) {
                    if (v77Var == null || (v77Var.c && !v77Var.i)) {
                        int i2 = a87Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            aa7 aa7Var = new aa7(chatActivityEnterView.getContext(), ysbVar2);
                            aa7Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (v77Var != null) {
                                ArrayList arrayList2 = v77Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.B0((a87) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.B0(a87Var, true));
                            }
                            aa7Var.r(arrayList);
                            ix5 I2 = ix5.I(chatActivityEnterView.b2, ysbVar2, chatActivityEnterView.u2);
                            b97 b97Var = new b97(chatActivityEnterView.getContext(), R.raw.position_below, ve6.M0(2131752533, null), R.raw.position_above, ve6.M0(2131752532, null), chatActivityEnterView.K4);
                            b97Var.a(!chatActivityEnterView.n7, false);
                            b97Var.setOnClickListener(new bg((Object) chatActivityEnterView, (Object) arrayList, (Object) b97Var, (Object) aa7Var, (byte) 8));
                            I2.q(b97Var);
                            I2.b0();
                            aa7Var.q(I2);
                            aa7Var.s(chatActivityEnterView.u2, false, new bg((Object) chatActivityEnterView, (Object) v77Var, (Object) a87Var, (Object) aa7Var, (byte) 9));
                            aa7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
