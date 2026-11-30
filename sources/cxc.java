// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cxc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hxc b;

    public /* synthetic */ cxc(hxc hxcVar, byte b) {
        this.a = b;
        this.b = hxcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hxc hxcVar = this.b;
        switch (b) {
            case 0:
                if (hxcVar.y != null) {
                    gl.u1(hxcVar.O);
                    hxcVar.k0(hxcVar.y, null);
                    break;
                }
                break;
            case 1:
                if (hxcVar.y != null) {
                    gl.u1(hxcVar.O);
                    hxcVar.k0(hxcVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) hxcVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(hxcVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            hxcVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = hxcVar.O;
                            l7Var.setSelection(l7Var.length());
                            break;
                        } else {
                            hxcVar.T = false;
                            hxcVar.n0(true);
                            break;
                        }
                    } else {
                        hxcVar.T = false;
                        hxcVar.n0(true);
                        break;
                    }
                } else {
                    hxcVar.T = false;
                    hxcVar.n0(true);
                    break;
                }
                break;
            default:
                hxcVar.g0();
                break;
        }
    }
}
