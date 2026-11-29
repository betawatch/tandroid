// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mxc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rxc b;

    public /* synthetic */ mxc(rxc rxcVar, byte b) {
        this.a = b;
        this.b = rxcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rxc rxcVar = this.b;
        switch (b) {
            case 0:
                if (rxcVar.y != null) {
                    hm.t1(rxcVar.O);
                    rxcVar.m0(rxcVar.y, null);
                    break;
                }
                break;
            case 1:
                if (rxcVar.y != null) {
                    hm.t1(rxcVar.O);
                    rxcVar.m0(rxcVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) rxcVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(rxcVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            rxcVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = rxcVar.O;
                            l7Var.setSelection(l7Var.length());
                            break;
                        } else {
                            rxcVar.T = false;
                            rxcVar.p0(true);
                            break;
                        }
                    } else {
                        rxcVar.T = false;
                        rxcVar.p0(true);
                        break;
                    }
                } else {
                    rxcVar.T = false;
                    rxcVar.p0(true);
                    break;
                }
                break;
            default:
                rxcVar.i0();
                break;
        }
    }
}
