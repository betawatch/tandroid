// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ngd implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tgd b;

    public /* synthetic */ ngd(tgd tgdVar, byte b) {
        this.a = b;
        this.b = tgdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tgd tgdVar = this.b;
        switch (b) {
            case 0:
                if (tgdVar.y != null) {
                    cn.x1(tgdVar.R);
                    tgdVar.t0(tgdVar.y, null);
                    break;
                }
                break;
            case 1:
                if (tgdVar.y != null) {
                    cn.x1(tgdVar.R);
                    tgdVar.t0(tgdVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) tgdVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(tgdVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            tgdVar.R.setText(coerceToText.toString().trim());
                            n7 n7Var = tgdVar.R;
                            n7Var.setSelection(n7Var.length());
                            break;
                        } else {
                            tgdVar.W = false;
                            tgdVar.x0(true);
                            break;
                        }
                    } else {
                        tgdVar.W = false;
                        tgdVar.x0(true);
                        break;
                    }
                } else {
                    tgdVar.W = false;
                    tgdVar.x0(true);
                    break;
                }
                break;
            default:
                tgdVar.p0();
                break;
        }
    }
}
