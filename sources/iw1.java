// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class iw1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ iw1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                ImageView imageView = chatActivityEnterView.A2;
                ku1 ku1Var = (ku1) obj2;
                if (ku1Var != null) {
                    chatActivityEnterView.Y2 = !chatActivityEnterView.Y2;
                    i33 i33Var = chatActivityEnterView.i0;
                    if (i33Var == null) {
                        i33Var = new i33((Activity) obj, R.drawable.input_notify_on);
                        chatActivityEnterView.i0 = i33Var;
                    }
                    i33Var.a(chatActivityEnterView.Y2, true);
                    imageView.setImageDrawable(chatActivityEnterView.i0);
                    rd7.w1(chatActivityEnterView.U).c4.edit().putBoolean("silent_" + chatActivityEnterView.I3, chatActivityEnterView.Y2).commit();
                    is7.o(chatActivityEnterView.U).i0(chatActivityEnterView.I3, ku1Var.b(), true);
                    ku1Var.o6();
                    UndoView undoView = ku1Var.R3;
                    if (undoView != null) {
                        undoView.j(!chatActivityEnterView.Y2 ? 54 : 55, 0L, null);
                    }
                    if (chatActivityEnterView.Y2) {
                        str = "AccDescrChanSilentOn";
                        i = 2131754902;
                    } else {
                        str = "AccDescrChanSilentOff";
                        i = 2131754903;
                    }
                    imageView.setContentDescription(md6.M0(i, str));
                    chatActivityEnterView.G2(true);
                    break;
                }
                break;
            default:
                h14 h14Var = (h14) ((i6) obj3).b;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    bf[] bfVarArr = {new bf(3, null, h14Var.J.getContext())};
                    kae kaeVar = new kae();
                    d24 d24Var = h14Var.J;
                    String str2 = h14Var.x;
                    if (str2 == null) {
                        str2 = d24Var.a1[0];
                    }
                    kaeVar.lang_code = str2;
                    pm.i3(new ce7((Object) this, (Object) bfVarArr, ConnectionsManager.getInstance(d24Var.g1).sendRequest(kaeVar, new to0((Object) this, (Object) bfVarArr, obj, (byte) 23)), (byte) 24), 1000L);
                    break;
                }
                break;
        }
    }
}
