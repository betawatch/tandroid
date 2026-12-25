// default package

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v02 implements View.OnKeyListener {
    public final /* synthetic */ ChatActivityEnterView a;

    public v02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d3, code lost:
    
        if (r7.getAction() != 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d7, code lost:
    
        if (r4.R2 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d9, code lost:
    
        r4.K1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00dc, code lost:
    
        return true;
     */
    @Override // android.view.View.OnKeyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (keyEvent != null) {
            chatActivityEnterView.H0 = keyEvent.isShiftPressed();
            chatActivityEnterView.G0 = keyEvent.isCtrlPressed();
        }
        if (i == 4 && !chatActivityEnterView.r3 && chatActivityEnterView.Z0() && keyEvent.getAction() == 1) {
            if (n13.g0 != null && n13.e().E) {
                n13.e().c();
                return true;
            }
            if (chatActivityEnterView.X2 != 1 || chatActivityEnterView.e3 == null) {
                if (keyEvent.getAction() == 1) {
                    if (chatActivityEnterView.X2 == 1 && chatActivityEnterView.e3 != null) {
                        cq7.w1(chatActivityEnterView.U).d4.edit().putInt("hidekeyboard_" + chatActivityEnterView.I3, chatActivityEnterView.e3.i1()).commit();
                    }
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.f2(0, true);
                        o12 o12Var = chatActivityEnterView.Y0;
                        if (o12Var != null) {
                            o12Var.r(true);
                        }
                        chatActivityEnterView.I0.requestFocus();
                        return true;
                    }
                    if (chatActivityEnterView.r4) {
                        chatActivityEnterView.g2(false, true, false, true);
                        return true;
                    }
                    if (chatActivityEnterView.t4 == null) {
                        if (chatActivityEnterView.e3 != null && chatActivityEnterView.X2 != 1 && TextUtils.isEmpty(chatActivityEnterView.I0.getTextToUse())) {
                            chatActivityEnterView.o2(1, 1, true, true);
                            return true;
                        }
                        chatActivityEnterView.o2(0, 0, true, false);
                    }
                }
                return true;
            }
        } else if (i == 66 && !keyEvent.isShiftPressed()) {
            if (chatActivityEnterView.t3) {
            }
        }
        return false;
    }
}
