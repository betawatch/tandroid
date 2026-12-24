// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        ty1 ty1Var;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                k0c k0cVar = (k0c) obj2;
                Context context = (Context) obj;
                if (!b1Var.d2) {
                    if (b1Var.f2 != null) {
                        if (b1Var.b1() == null) {
                        }
                    } else if (b1Var.e2 == null || b1Var.c1() == null) {
                    }
                    boolean z = b1Var.c2 == znc.h(b1Var.a).e();
                    g16 I = g16.I(b1Var.c, k0cVar, b1Var.y2);
                    I.l(R.drawable.input_notify_off, wi6.M0(2131745167, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, wi6.M0(z ? 2131745098 : 2131745449, null), new lz6(b1Var, context, k0cVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                fc7 fc7Var = (fc7) obj2;
                ac7 ac7Var = (ac7) obj;
                int i = ChatActivityEnterView.V7;
                k0c k0cVar2 = chatActivityEnterView.K4;
                if (!fc7Var.P3() && (ty1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(ty1Var.getTextToUse())) {
                    if (ac7Var == null || (ac7Var.c && !ac7Var.i)) {
                        int i2 = fc7Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            fe7 fe7Var = new fe7(chatActivityEnterView.getContext(), k0cVar2);
                            fe7Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (ac7Var != null) {
                                ArrayList arrayList2 = ac7Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.B0((fc7) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.B0(fc7Var, true));
                            }
                            fe7Var.r(arrayList);
                            g16 I2 = g16.I(chatActivityEnterView.b2, k0cVar2, chatActivityEnterView.u2);
                            gd7 gd7Var = new gd7(chatActivityEnterView.getContext(), R.raw.position_below, wi6.M0(2131752535, null), R.raw.position_above, wi6.M0(2131752534, null), chatActivityEnterView.K4);
                            gd7Var.a(!chatActivityEnterView.k7, false);
                            gd7Var.setOnClickListener(new wg((Object) chatActivityEnterView, (Object) arrayList, (Object) gd7Var, (Object) fe7Var, (byte) 8));
                            I2.q(gd7Var);
                            I2.b0();
                            fe7Var.q(I2);
                            fe7Var.s(chatActivityEnterView.u2, false, new wg((Object) chatActivityEnterView, (Object) ac7Var, (Object) fc7Var, (Object) fe7Var, (byte) 9));
                            fe7Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
