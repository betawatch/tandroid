// default package

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jae implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jae(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mae maeVar = (mae) obj;
                if (i != 5 && i != 6) {
                    return false;
                }
                maeVar.K0();
                return true;
            case 1:
                kfe kfeVar = (kfe) obj;
                if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                    an.x1(kfeVar.O);
                }
                return false;
            case 2:
                wye wyeVar = (wye) obj;
                if (i != 3) {
                    return false;
                }
                an.x1(wyeVar.b);
                return true;
            case 3:
                nze nzeVar = (nze) obj;
                if (i == 6) {
                    y71 y71Var = nzeVar.h0;
                    if (y71Var.h0) {
                        y71Var.performClick();
                        return true;
                    }
                }
                return false;
            case 4:
                c0f c0fVar = (c0f) obj;
                if (i != 6) {
                    return false;
                }
                c0fVar.w0();
                return true;
            default:
                p0f p0fVar = (p0f) obj;
                EditText editText = p0fVar.a;
                boolean z = keyEvent != null && (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160);
                if (i != 5 && !z) {
                    return false;
                }
                if (keyEvent != null && (keyEvent.getAction() != 1 || keyEvent.isCanceled())) {
                    return true;
                }
                String lowerCase = editText.getText().toString().trim().toLowerCase();
                if (!lowerCase.isEmpty() && p0fVar.b()) {
                    p0fVar.setError(false);
                    p0fVar.a();
                    Runnable runnable = p0fVar.r;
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
                    p0fVar.setError(true);
                    return true;
                }
                editText.setText(str);
                editText.setSelection(str.length());
                p0fVar.setError(false);
                p0fVar.a();
                Runnable runnable2 = p0fVar.r;
                if (runnable2 == null) {
                    return true;
                }
                editText.post(runnable2);
                return true;
        }
    }
}
