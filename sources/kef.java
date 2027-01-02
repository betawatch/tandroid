// default package

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kef implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kef(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mef mefVar = (mef) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                mefVar.K0();
                return true;
            case 1:
                djf djfVar = (djf) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    pm.x1(djfVar.O);
                }
                return false;
            case 2:
                l2g l2gVar = (l2g) obj;
                if (i != 3) {
                    return false;
                }
                pm.x1(l2gVar.b);
                return true;
            case 3:
                b3g b3gVar = (b3g) obj;
                if (i == 6) {
                    e61 e61Var = b3gVar.h0;
                    if (e61Var.h0) {
                        e61Var.performClick();
                        return true;
                    }
                }
                return false;
            case 4:
                q3g q3gVar = (q3g) obj;
                if (i != 6) {
                    return false;
                }
                q3gVar.w0();
                return true;
            default:
                a4g a4gVar = (a4g) obj;
                EditText editText = a4gVar.a;
                boolean z = keyEvent != null && (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160);
                if (i != 5 && !z) {
                    return false;
                }
                if (keyEvent != null && (keyEvent.getAction() != 1 || keyEvent.isCanceled())) {
                    return true;
                }
                String lowerCase = editText.getText().toString().trim().toLowerCase();
                if (!lowerCase.isEmpty() && a4gVar.b()) {
                    a4gVar.setError(false);
                    a4gVar.a();
                    Runnable runnable = a4gVar.r;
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
                    a4gVar.setError(true);
                    return true;
                }
                editText.setText(str);
                editText.setSelection(str.length());
                a4gVar.setError(false);
                a4gVar.a();
                Runnable runnable2 = a4gVar.r;
                if (runnable2 == null) {
                    return true;
                }
                editText.post(runnable2);
                return true;
        }
    }
}
