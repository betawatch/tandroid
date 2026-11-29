// default package

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uy1 implements View.OnKeyListener {
    public final /* synthetic */ ChatActivityEnterView a;

    public uy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d3, code lost:
    
        if (r7.getAction() != 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d7, code lost:
    
        if (r4.O2 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d9, code lost:
    
        r4.G1();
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
            chatActivityEnterView.E0 = keyEvent.isShiftPressed();
            chatActivityEnterView.D0 = keyEvent.isCtrlPressed();
        }
        if (i == 4 && !chatActivityEnterView.o3 && chatActivityEnterView.V0() && keyEvent.getAction() == 1) {
            if (xx2.g0 != null && xx2.e().E) {
                xx2.e().c();
                return true;
            }
            if (chatActivityEnterView.U2 != 1 || chatActivityEnterView.b3 == null) {
                if (keyEvent.getAction() == 1) {
                    if (chatActivityEnterView.U2 == 1 && chatActivityEnterView.b3 != null) {
                        ye7.t1(chatActivityEnterView.R).Y3.edit().putInt("hidekeyboard_" + chatActivityEnterView.F3, chatActivityEnterView.b3.e1()).commit();
                    }
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.b2(0, true);
                        mz1 mz1Var = chatActivityEnterView.V0;
                        if (mz1Var != null) {
                            mz1Var.r(true);
                        }
                        chatActivityEnterView.F0.requestFocus();
                        return true;
                    }
                    if (chatActivityEnterView.o4) {
                        chatActivityEnterView.c2(false, true, false, true);
                        return true;
                    }
                    if (chatActivityEnterView.q4 == null) {
                        if (chatActivityEnterView.b3 != null && chatActivityEnterView.U2 != 1 && TextUtils.isEmpty(chatActivityEnterView.F0.getTextToUse())) {
                            chatActivityEnterView.k2(1, 1, true, true);
                            return true;
                        }
                        chatActivityEnterView.k2(0, 0, true, false);
                    }
                }
                return true;
            }
        } else if (i == 66 && !keyEvent.isShiftPressed()) {
            if (chatActivityEnterView.q3) {
            }
        }
        return false;
    }
}
