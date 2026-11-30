// default package

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class puc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ puc(Object obj, int i, byte b) {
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
                uuc uucVar = (uuc) obj;
                if (uucVar.r && !uucVar.y && i == uucVar.l0) {
                    uucVar.postDelayed(uucVar.m0, 500L);
                    break;
                }
                break;
            case 1:
                wvc wvcVar = (wvc) obj;
                ArrayList arrayList = wvcVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) wvcVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((uxc) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        wvcVar.b0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 2:
                hxc hxcVar = (hxc) obj;
                if (!hxcVar.r && i == hxcVar.K) {
                    hxcVar.M = false;
                    hxcVar.a.g3.O(true);
                    break;
                }
                break;
            case 3:
                e1d e1dVar = (e1d) obj;
                bic bicVar = e1dVar.a;
                if (i == -1) {
                    if (bicVar.c0()) {
                        bicVar.f0();
                        e1dVar.n();
                    }
                    e1dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (e1dVar.L) {
                        e1dVar.L = false;
                        bicVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && bicVar.c0()) {
                    e1dVar.L = true;
                    bicVar.f0();
                    e1dVar.n();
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
