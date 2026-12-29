// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class kvf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pvf b;

    public /* synthetic */ kvf(pvf pvfVar, byte b) {
        this.a = b;
        this.b = pvfVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pvf pvfVar = this.b;
        switch (b) {
            case 0:
                if (pvfVar.y != null) {
                    nm.x1(pvfVar.R);
                    pvfVar.u0(null, pvfVar.y);
                    break;
                }
                break;
            case 1:
                if (pvfVar.y != null) {
                    nm.x1(pvfVar.R);
                    pvfVar.u0(null, pvfVar.y);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) pvfVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(pvfVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            pvfVar.R.setText(coerceToText.toString().trim());
                            l7 l7Var = pvfVar.R;
                            l7Var.setSelection(l7Var.length());
                            break;
                        } else {
                            pvfVar.W = false;
                            pvfVar.x0(true);
                            break;
                        }
                    } else {
                        pvfVar.W = false;
                        pvfVar.x0(true);
                        break;
                    }
                } else {
                    pvfVar.W = false;
                    pvfVar.x0(true);
                    break;
                }
                break;
            default:
                pvfVar.q0();
                break;
        }
    }
}
