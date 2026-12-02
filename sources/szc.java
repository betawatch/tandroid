// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class szc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xzc b;

    public /* synthetic */ szc(xzc xzcVar, byte b) {
        this.a = b;
        this.b = xzcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xzc xzcVar = this.b;
        switch (b) {
            case 0:
                if (xzcVar.y != null) {
                    gl.u1(xzcVar.O);
                    xzcVar.m0(xzcVar.y, null);
                    break;
                }
                break;
            case 1:
                if (xzcVar.y != null) {
                    gl.u1(xzcVar.O);
                    xzcVar.m0(xzcVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) xzcVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(xzcVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            xzcVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = xzcVar.O;
                            l7Var.setSelection(l7Var.length());
                            break;
                        } else {
                            xzcVar.T = false;
                            xzcVar.p0(true);
                            break;
                        }
                    } else {
                        xzcVar.T = false;
                        xzcVar.p0(true);
                        break;
                    }
                } else {
                    xzcVar.T = false;
                    xzcVar.p0(true);
                    break;
                }
                break;
            default:
                xzcVar.i0();
                break;
        }
    }
}
