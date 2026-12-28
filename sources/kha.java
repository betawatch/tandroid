// default package

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kha implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ kha(KeyEvent.Callback callback, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                ((Switch) ((f02) obj2).f).c(!r10.h, true);
                ((aqb) obj).encrypted_requests_disabled = !r10.h;
                ((lha) callback).A0();
                break;
            case 1:
                ((Switch) ((f02) obj2).f).c(!r10.h, true);
                ((aqb) obj).call_requests_disabled = !r10.h;
                ((lha) callback).A0();
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) callback;
                ImageView imageView = chatActivityEnterView.A2;
                yv1 yv1Var = (yv1) obj2;
                if (yv1Var != null) {
                    chatActivityEnterView.Y2 = !chatActivityEnterView.Y2;
                    z53 z53Var = chatActivityEnterView.i0;
                    if (z53Var == null) {
                        z53Var = new z53((Activity) obj, R.drawable.input_notify_on);
                        chatActivityEnterView.i0 = z53Var;
                    }
                    z53Var.a(chatActivityEnterView.Y2, true);
                    imageView.setImageDrawable(chatActivityEnterView.i0);
                    gj7.w1(chatActivityEnterView.U).c4.edit().putBoolean("silent_" + chatActivityEnterView.I3, chatActivityEnterView.Y2).commit();
                    xx7.n(chatActivityEnterView.U).c0(chatActivityEnterView.I3, yv1Var.b(), true);
                    yv1Var.o6();
                    UndoView undoView = yv1Var.R3;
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
                    imageView.setContentDescription(ki6.M0(i, str));
                    chatActivityEnterView.F2(true);
                    break;
                }
                break;
        }
    }
}
