// default package

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rsc implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rsc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                usc uscVar = (usc) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                uscVar.K0();
                return true;
            case 1:
                qxc qxcVar = (qxc) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    cn.x1(qxcVar.O);
                }
                return false;
            case 2:
                chd chdVar = (chd) obj;
                if (i != 3) {
                    return false;
                }
                cn.x1(chdVar.b);
                return true;
            case 3:
                thd thdVar = (thd) obj;
                if (i == 6) {
                    f81 f81Var = thdVar.h0;
                    if (f81Var.h0) {
                        f81Var.performClick();
                        return true;
                    }
                }
                return false;
            case 4:
                jid jidVar = (jid) obj;
                if (i != 6) {
                    return false;
                }
                jidVar.w0();
                return true;
            default:
                wid widVar = (wid) obj;
                EditText editText = widVar.a;
                boolean z = keyEvent != null && (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160);
                if (i != 5 && !z) {
                    return false;
                }
                if (keyEvent != null && (keyEvent.getAction() != 1 || keyEvent.isCanceled())) {
                    return true;
                }
                String lowerCase = editText.getText().toString().trim().toLowerCase();
                if (!lowerCase.isEmpty() && widVar.b()) {
                    widVar.setError(false);
                    widVar.a();
                    Runnable runnable = widVar.r;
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
                    widVar.setError(true);
                    return true;
                }
                editText.setText(str);
                editText.setSelection(str.length());
                widVar.setError(false);
                widVar.a();
                Runnable runnable2 = widVar.r;
                if (runnable2 == null) {
                    return true;
                }
                editText.post(runnable2);
                return true;
        }
    }
}
