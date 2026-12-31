// default package

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uw1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uw1(Object obj, Object obj2, Object obj3, byte b) {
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
                wu1 wu1Var = (wu1) obj2;
                if (wu1Var != null) {
                    chatActivityEnterView.Y2 = !chatActivityEnterView.Y2;
                    l43 l43Var = chatActivityEnterView.i0;
                    if (l43Var == null) {
                        l43Var = new l43((Activity) obj, R.drawable.input_notify_on);
                        chatActivityEnterView.i0 = l43Var;
                    }
                    l43Var.a(chatActivityEnterView.Y2, true);
                    imageView.setImageDrawable(chatActivityEnterView.i0);
                    gg7.w1(chatActivityEnterView.U).c4.edit().putBoolean("silent_" + chatActivityEnterView.I3, chatActivityEnterView.Y2).commit();
                    vu7.o(chatActivityEnterView.U).g0(chatActivityEnterView.I3, wu1Var.b(), true);
                    wu1Var.o6();
                    UndoView undoView = wu1Var.R3;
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
                    imageView.setContentDescription(rf6.M0(i, str));
                    chatActivityEnterView.G2(true);
                    break;
                }
                break;
            default:
                z24 z24Var = (z24) ((i6) obj3).b;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    bf[] bfVarArr = {new bf(3, null, z24Var.J.getContext())};
                    fae faeVar = new fae();
                    w34 w34Var = z24Var.J;
                    String str2 = z24Var.x;
                    if (str2 == null) {
                        str2 = w34Var.a1[0];
                    }
                    faeVar.lang_code = str2;
                    pm.i3(new rg7((Object) this, (Object) bfVarArr, ConnectionsManager.getInstance(w34Var.g1).sendRequest(faeVar, new wo0((Object) this, (Object) bfVarArr, obj, (byte) 23)), (byte) 24), 1000L);
                    break;
                }
                break;
        }
    }
}
