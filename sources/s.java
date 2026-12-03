// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
        wy1 wy1Var;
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
                    dy5 I = dy5.I(b1Var.c, stbVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, qf6.M0(2131745296, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, qf6.M0(z ? 2131745227 : 2131745572, null), new bw6(b1Var, context, stbVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                u87 u87Var = (u87) obj2;
                p87 p87Var = (p87) obj;
                int i = ChatActivityEnterView.Y7;
                stb stbVar2 = chatActivityEnterView.K4;
                if (!u87Var.G3() && (wy1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(wy1Var.getTextToUse())) {
                    if (p87Var == null || (p87Var.c && !p87Var.i)) {
                        int i2 = u87Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            ua7 ua7Var = new ua7(chatActivityEnterView.getContext(), stbVar2);
                            ua7Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (p87Var != null) {
                                ArrayList arrayList2 = p87Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.A0((u87) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.A0(u87Var, true));
                            }
                            ua7Var.r(arrayList);
                            dy5 I2 = dy5.I(chatActivityEnterView.b2, stbVar2, chatActivityEnterView.u2);
                            v97 v97Var = new v97(chatActivityEnterView.getContext(), R.raw.position_below, qf6.M0(2131752533, null), R.raw.position_above, qf6.M0(2131752532, null), chatActivityEnterView.K4);
                            v97Var.a(!chatActivityEnterView.o7, false);
                            v97Var.setOnClickListener(new kg((Object) chatActivityEnterView, (Object) arrayList, (Object) v97Var, (Object) ua7Var, (byte) 8));
                            I2.q(v97Var);
                            I2.b0();
                            ua7Var.q(I2);
                            ua7Var.s(chatActivityEnterView.u2, false, new kg((Object) chatActivityEnterView, (Object) p87Var, (Object) u87Var, (Object) ua7Var, (byte) 9));
                            ua7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
