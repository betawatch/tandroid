// default package

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kyc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CharSequence text;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                lyc lycVar = (lyc) obj;
                ArrayList arrayList = lycVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) lycVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((p0d) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        lycVar.c0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                vzc vzcVar = (vzc) obj;
                if (!vzcVar.r && i == vzcVar.K) {
                    vzcVar.M = false;
                    vzcVar.a.g3.O(true);
                    break;
                }
                break;
            case 2:
                z3d z3dVar = (z3d) obj;
                okc okcVar = z3dVar.a;
                if (i == -1) {
                    if (okcVar.c0()) {
                        okcVar.f0();
                        z3dVar.n();
                    }
                    z3dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (z3dVar.L) {
                        z3dVar.L = false;
                        okcVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && okcVar.c0()) {
                    z3dVar.L = true;
                    okcVar.f0();
                    z3dVar.n();
                    break;
                }
                break;
            default:
                try {
                    ((z) obj).h(i);
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
