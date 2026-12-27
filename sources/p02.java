// default package

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p02 implements View.OnKeyListener {
    public final /* synthetic */ ChatActivityEnterView a;

    public p02(ChatActivityEnterView chatActivityEnterView) {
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
            if (g13.g0 != null && g13.e().E) {
                g13.e().c();
                return true;
            }
            if (chatActivityEnterView.X2 != 1 || chatActivityEnterView.e3 == null) {
                if (keyEvent.getAction() == 1) {
                    if (chatActivityEnterView.X2 == 1 && chatActivityEnterView.e3 != null) {
                        wp7.w1(chatActivityEnterView.U).d4.edit().putInt("hidekeyboard_" + chatActivityEnterView.I3, chatActivityEnterView.e3.i1()).commit();
                    }
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.f2(0, true);
                        i12 i12Var = chatActivityEnterView.Y0;
                        if (i12Var != null) {
                            i12Var.r(true);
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
