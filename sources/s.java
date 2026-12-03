// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                rtb rtbVar = (rtb) obj2;
                Context context = (Context) obj;
                if (!b1Var.d2) {
                    if (b1Var.f2 != null) {
                        if (b1Var.a1() == null) {
                        }
                    } else if (b1Var.e2 == null || b1Var.b1() == null) {
                    }
                    boolean z = b1Var.c2 == xgc.h(b1Var.a).e();
                    by5 I = by5.I(b1Var.c, rtbVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, of6.M0(2131745298, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, of6.M0(z ? 2131745229 : 2131745574, null), new zv6(b1Var, context, rtbVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                s87 s87Var = (s87) obj2;
                n87 n87Var = (n87) obj;
                int i = ChatActivityEnterView.Y7;
                rtb rtbVar2 = chatActivityEnterView.K4;
                if (!s87Var.F3() && (vy1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(vy1Var.getTextToUse())) {
                    if (n87Var == null || (n87Var.c && !n87Var.i)) {
                        int i2 = s87Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            sa7 sa7Var = new sa7(chatActivityEnterView.getContext(), rtbVar2);
                            sa7Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (n87Var != null) {
                                ArrayList arrayList2 = n87Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.B0((s87) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.B0(s87Var, true));
                            }
                            sa7Var.r(arrayList);
                            by5 I2 = by5.I(chatActivityEnterView.b2, rtbVar2, chatActivityEnterView.u2);
                            t97 t97Var = new t97(chatActivityEnterView.getContext(), R.raw.position_below, of6.M0(2131752533, null), R.raw.position_above, of6.M0(2131752532, null), chatActivityEnterView.K4);
                            t97Var.a(!chatActivityEnterView.o7, false);
                            t97Var.setOnClickListener(new jg((Object) chatActivityEnterView, (Object) arrayList, (Object) t97Var, (Object) sa7Var, (byte) 8));
                            I2.q(t97Var);
                            I2.b0();
                            sa7Var.q(I2);
                            sa7Var.s(chatActivityEnterView.u2, false, new jg((Object) chatActivityEnterView, (Object) n87Var, (Object) s87Var, (Object) sa7Var, (byte) 9));
                            sa7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
