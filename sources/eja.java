// default package

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eja implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ eja(KeyEvent.Callback callback, Object obj, Object obj2, byte b) {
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
                ((Switch) ((g02) obj2).f).c(!r10.h, true);
                ((isb) obj).encrypted_requests_disabled = !r10.h;
                ((fja) callback).A0();
                break;
            case 1:
                ((Switch) ((g02) obj2).f).c(!r10.h, true);
                ((isb) obj).call_requests_disabled = !r10.h;
                ((fja) callback).A0();
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) callback;
                ImageView imageView = chatActivityEnterView.A2;
                yv1 yv1Var = (yv1) obj2;
                if (yv1Var != null) {
                    chatActivityEnterView.Y2 = !chatActivityEnterView.Y2;
                    a63 a63Var = chatActivityEnterView.i0;
                    if (a63Var == null) {
                        a63Var = new a63((Activity) obj, R.drawable.input_notify_on);
                        chatActivityEnterView.i0 = a63Var;
                    }
                    a63Var.a(chatActivityEnterView.Y2, true);
                    imageView.setImageDrawable(chatActivityEnterView.i0);
                    mk7.w1(chatActivityEnterView.U).c4.edit().putBoolean("silent_" + chatActivityEnterView.I3, chatActivityEnterView.Y2).commit();
                    dz7.n(chatActivityEnterView.U).c0(chatActivityEnterView.I3, yv1Var.b(), true);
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
                    imageView.setContentDescription(fj6.M0(i, str));
                    chatActivityEnterView.F2(true);
                    break;
                }
                break;
        }
    }
}
