// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rrf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wrf b;

    public /* synthetic */ rrf(wrf wrfVar, byte b) {
        this.a = b;
        this.b = wrfVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wrf wrfVar = this.b;
        switch (b) {
            case 0:
                if (wrfVar.y != null) {
                    nm.x1(wrfVar.R);
                    wrfVar.u0(null, wrfVar.y);
                    break;
                }
                break;
            case 1:
                if (wrfVar.y != null) {
                    nm.x1(wrfVar.R);
                    wrfVar.u0(null, wrfVar.y);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) wrfVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(wrfVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            wrfVar.R.setText(coerceToText.toString().trim());
                            l7 l7Var = wrfVar.R;
                            l7Var.setSelection(l7Var.length());
                            break;
                        } else {
                            wrfVar.W = false;
                            wrfVar.x0(true);
                            break;
                        }
                    } else {
                        wrfVar.W = false;
                        wrfVar.x0(true);
                        break;
                    }
                } else {
                    wrfVar.W = false;
                    wrfVar.x0(true);
                    break;
                }
                break;
            default:
                wrfVar.q0();
                break;
        }
    }
}
