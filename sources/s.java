// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                wqb wqbVar = (wqb) obj2;
                Context context = (Context) obj;
                if (!b1Var.h2) {
                    if (b1Var.j2 != null) {
                        if (b1Var.g1() == null) {
                        }
                    } else if (b1Var.i2 == null || b1Var.h1() == null) {
                    }
                    boolean z = b1Var.g2 == aec.h(b1Var.a).e();
                    bw5 G = bw5.G(b1Var.c, wqbVar, b1Var.C2);
                    G.k(R.drawable.input_notify_off, nd6.M0(2131745279, null), new a(b1Var, (byte) 4), !z);
                    G.b(R.drawable.msg_calendar2, nd6.M0(z ? 2131745210 : 2131745555, null), new bu6(b1Var, context, wqbVar, (byte) 6), false);
                    G.a0();
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                s67 s67Var = (s67) obj2;
                n67 n67Var = (n67) obj;
                int i = ChatActivityEnterView.f8;
                wqb wqbVar2 = chatActivityEnterView.K4;
                if (!s67Var.F3() && (ty1Var = chatActivityEnterView.F0) != null && !TextUtils.isEmpty(ty1Var.getTextToUse())) {
                    if (n67Var == null || (n67Var.c && !n67Var.i)) {
                        int i2 = s67Var.D;
                        if (i2 == 1 || i2 == 3 || i2 == 8) {
                            r87 r87Var = new r87(chatActivityEnterView.getContext(), wqbVar2);
                            r87Var.h0 = true;
                            ArrayList arrayList = new ArrayList();
                            if (n67Var != null) {
                                ArrayList arrayList2 = n67Var.d;
                                int i3 = 0;
                                while (i3 < arrayList2.size()) {
                                    arrayList.add(chatActivityEnterView.B0((s67) arrayList2.get(i3), i3 == 0));
                                    i3++;
                                }
                            } else {
                                arrayList.add(chatActivityEnterView.B0(s67Var, true));
                            }
                            r87Var.r(arrayList);
                            bw5 G2 = bw5.G(chatActivityEnterView.b2, wqbVar2, chatActivityEnterView.u2);
                            s77 s77Var = new s77(chatActivityEnterView.getContext(), R.raw.position_below, nd6.M0(2131752509, null), R.raw.position_above, nd6.M0(2131752508, null), chatActivityEnterView.K4);
                            s77Var.a(!chatActivityEnterView.v7, false);
                            s77Var.setOnClickListener(new ch((Object) chatActivityEnterView, (Object) arrayList, (Object) s77Var, (Object) r87Var, (byte) 8));
                            G2.p(s77Var);
                            G2.Z();
                            r87Var.q(G2);
                            r87Var.s(chatActivityEnterView.u2, false, new ch((Object) chatActivityEnterView, (Object) n67Var, (Object) s67Var, (Object) r87Var, (byte) 9));
                            r87Var.show();
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }
}
