// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                trb trbVar = (trb) obj2;
                Context context = (Context) obj;
                if (!b1Var.h2) {
                    if (b1Var.j2 != null) {
                        if (b1Var.g1() == null) {
                        }
                    } else if (b1Var.i2 == null || b1Var.h1() == null) {
                    }
                    boolean z = b1Var.g2 == wec.h(b1Var.a).e();
                    jw5 I = jw5.I(b1Var.c, trbVar, b1Var.C2);
                    I.l(R.drawable.input_notify_off, xd6.M0(2131745303, null), new a(b1Var, (byte) 4), !z);
                    I.b(R.drawable.msg_calendar2, xd6.M0(z ? 2131745234 : 2131745579, null), new ju6(b1Var, context, trbVar, (byte) 6), false);
                    I.c0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                a77 a77Var = (a77) obj2;
                v67 v67Var = (v67) obj;
                int i = ChatActivityEnterView.X7;
                trb trbVar2 = chatActivityEnterView.K4;
                if (!a77Var.F3() && (wx1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(wx1Var.getTextToUse())) {
                    if (v67Var == null || (v67Var.c && !v67Var.i)) {
                        int i2 = a77Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            z87 z87Var = new z87(chatActivityEnterView.getContext(), trbVar2);
                            z87Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (v67Var != null) {
                                ArrayList arrayList2 = v67Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.B0((a77) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.B0(a77Var, true));
                            }
                            z87Var.r(arrayList);
                            jw5 I2 = jw5.I(chatActivityEnterView.b2, trbVar2, chatActivityEnterView.u2);
                            a87 a87Var = new a87(chatActivityEnterView.getContext(), R.raw.position_below, xd6.M0(2131752533, null), R.raw.position_above, xd6.M0(2131752532, null), chatActivityEnterView.K4);
                            a87Var.a(!chatActivityEnterView.n7, false);
                            a87Var.setOnClickListener(new cg((Object) chatActivityEnterView, (Object) arrayList, (Object) a87Var, (Object) z87Var, (byte) 8));
                            I2.q(a87Var);
                            I2.b0();
                            z87Var.q(I2);
                            z87Var.s(chatActivityEnterView.u2, false, new cg((Object) chatActivityEnterView, (Object) v67Var, (Object) a77Var, (Object) z87Var, (byte) 9));
                            z87Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
