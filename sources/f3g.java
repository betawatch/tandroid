// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class f3g implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j3g b;

    public /* synthetic */ f3g(j3g j3gVar, byte b) {
        this.a = b;
        this.b = j3gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        j3g j3gVar = this.b;
        switch (b) {
            case 0:
                if (j3gVar.y != null) {
                    pm.x1(j3gVar.R);
                    j3gVar.u0(null, j3gVar.y);
                    break;
                }
                break;
            case 1:
                if (j3gVar.y != null) {
                    pm.x1(j3gVar.R);
                    j3gVar.u0(null, j3gVar.y);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) j3gVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(j3gVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            j3gVar.R.setText(coerceToText.toString().trim());
                            n7 n7Var = j3gVar.R;
                            n7Var.setSelection(n7Var.length());
                            break;
                        } else {
                            j3gVar.W = false;
                            j3gVar.x0(true);
                            break;
                        }
                    } else {
                        j3gVar.W = false;
                        j3gVar.x0(true);
                        break;
                    }
                } else {
                    j3gVar.W = false;
                    j3gVar.x0(true);
                    break;
                }
                break;
            default:
                j3gVar.p0();
                break;
        }
    }
}
