// default package

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lyc(Object obj, int i, byte b) {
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
                myc mycVar = (myc) obj;
                ArrayList arrayList = mycVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) mycVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((q0d) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        mycVar.d0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                xzc xzcVar = (xzc) obj;
                if (!xzcVar.r && i == xzcVar.K) {
                    xzcVar.M = false;
                    xzcVar.a.g3.O(true);
                    break;
                }
                break;
            case 2:
                a4d a4dVar = (a4d) obj;
                rkc rkcVar = a4dVar.a;
                if (i == -1) {
                    if (rkcVar.c0()) {
                        rkcVar.f0();
                        a4dVar.n();
                    }
                    a4dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (a4dVar.L) {
                        a4dVar.L = false;
                        rkcVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && rkcVar.c0()) {
                    a4dVar.L = true;
                    rkcVar.f0();
                    a4dVar.n();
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
