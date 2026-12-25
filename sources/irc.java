// default package

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class irc implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ irc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lrc lrcVar = (lrc) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                lrcVar.K0();
                return true;
            case 1:
                iwc iwcVar = (iwc) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cn.x1(iwcVar.O);
                }
                return false;
            case 2:
                ufd ufdVar = (ufd) obj;
                if (i != 3) {
                    return false;
                }
                cn.x1(ufdVar.b);
                return true;
            case 3:
                kgd kgdVar = (kgd) obj;
                if (i == 6) {
                    d81 d81Var = kgdVar.h0;
                    if (d81Var.h0) {
                        d81Var.performClick();
                        return true;
                    }
                }
                return false;
            case 4:
                ahd ahdVar = (ahd) obj;
                if (i != 6) {
                    return false;
                }
                ahdVar.w0();
                return true;
            default:
                nhd nhdVar = (nhd) obj;
                EditText editText = nhdVar.a;
                boolean z = keyEvent != null && (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160);
                if (i != 5 && !z) {
                    return false;
                }
                if (keyEvent != null && (keyEvent.getAction() != 1 || keyEvent.isCanceled())) {
                    return true;
                }
                String lowerCase = editText.getText().toString().trim().toLowerCase();
                if (!lowerCase.isEmpty() && nhdVar.b()) {
                    nhdVar.setError(false);
                    nhdVar.a();
                    Runnable runnable = nhdVar.r;
                    if (runnable == null) {
                        return true;
                    }
                    editText.post(runnable);
                    return true;
                }
                String str = null;
                if (!lowerCase.isEmpty()) {
                    String[] mnemonicWordlist = WalletEngine2.getMnemonicWordlist();
                    int length = mnemonicWordlist.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            String str2 = mnemonicWordlist[i2];
                            if (str2.startsWith(lowerCase)) {
                                str = str2;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                if (str == null) {
                    nhdVar.setError(true);
                    return true;
                }
                editText.setText(str);
                editText.setSelection(str.length());
                nhdVar.setError(false);
                nhdVar.a();
                Runnable runnable2 = nhdVar.r;
                if (runnable2 == null) {
                    return true;
                }
                editText.post(runnable2);
                return true;
        }
    }
}
