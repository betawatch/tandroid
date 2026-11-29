// default package

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rwc implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rwc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                twc twcVar = (twc) obj;
                if (i != 3) {
                    return false;
                }
                hm.t1(twcVar.b);
                return true;
            case 1:
                jxc jxcVar = (jxc) obj;
                if (i == 6) {
                    c61 c61Var = jxcVar.e0;
                    if (c61Var.e0) {
                        c61Var.performClick();
                        return true;
                    }
                }
                return false;
            default:
                eyc eycVar = (eyc) obj;
                EditText editText = eycVar.a;
                boolean z = keyEvent != null && (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160);
                if (i != 5 && !z) {
                    return false;
                }
                if (keyEvent != null && (keyEvent.getAction() != 1 || keyEvent.isCanceled())) {
                    return true;
                }
                String lowerCase = editText.getText().toString().trim().toLowerCase();
                if (!lowerCase.isEmpty() && eycVar.b()) {
                    eycVar.setError(false);
                    eycVar.a();
                    Runnable runnable = eycVar.r;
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
                    eycVar.setError(true);
                    return true;
                }
                editText.setText(str);
                editText.setSelection(str.length());
                eycVar.setError(false);
                eycVar.a();
                Runnable runnable2 = eycVar.r;
                if (runnable2 == null) {
                    return true;
                }
                editText.post(runnable2);
                return true;
        }
    }
}
