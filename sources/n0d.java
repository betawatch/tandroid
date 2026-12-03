// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class n0d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s0d b;

    public /* synthetic */ n0d(s0d s0dVar, byte b) {
        this.a = b;
        this.b = s0dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        s0d s0dVar = this.b;
        switch (b) {
            case 0:
                if (s0dVar.y != null) {
                    ol.u1(s0dVar.O);
                    s0dVar.m0(s0dVar.y, null);
                    break;
                }
                break;
            case 1:
                if (s0dVar.y != null) {
                    ol.u1(s0dVar.O);
                    s0dVar.m0(s0dVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) s0dVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(s0dVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            s0dVar.O.setText(coerceToText.toString().trim());
                            l7 l7Var = s0dVar.O;
                            l7Var.setSelection(l7Var.length());
                            break;
                        } else {
                            s0dVar.T = false;
                            s0dVar.p0(true);
                            break;
                        }
                    } else {
                        s0dVar.T = false;
                        s0dVar.p0(true);
                        break;
                    }
                } else {
                    s0dVar.T = false;
                    s0dVar.p0(true);
                    break;
                }
                break;
            default:
                s0dVar.i0();
                break;
        }
    }
}
