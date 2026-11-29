// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qqc implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wqc b;

    public /* synthetic */ qqc(wqc wqcVar, byte b) {
        this.a = b;
        this.b = wqcVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        zqc zqcVar;
        int J0;
        byte b = this.a;
        byte b2 = 0;
        wqc wqcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (wqcVar.c == 3 && (zqcVar = wqcVar.h) != null) {
                    zqcVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        wqcVar.n = str;
                        wqcVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!wqcVar.n.trim().isEmpty()) {
                    c cVar = wqcVar.b;
                    String trim = wqcVar.n.trim();
                    if (!trim.isEmpty() && wqcVar.h != null) {
                        hm.r(wqcVar.m0);
                        hm.r(wqcVar.l0);
                        Drawable drawable = null;
                        if (b6f.a == wqcVar) {
                            b6f.a = null;
                        }
                        jp3 jp3Var = wqcVar.f;
                        if (jp3Var != null) {
                            jp3Var.c();
                            wqcVar.f = null;
                        }
                        zn3 zn3Var = wqcVar.d;
                        if (zn3Var != null) {
                            zn3Var.d();
                            wqcVar.d = null;
                        }
                        wqcVar.e = null;
                        wqcVar.c = (byte) 3;
                        Log.d("VoiceLive", "review: voice paused, restyling " + trim.length() + " chars");
                        wqcVar.h.setListening(false);
                        cVar.e();
                        if (wqcVar.H == null) {
                            wqcVar.H = trim;
                        }
                        boolean z = obj instanceof jn3;
                        wqcVar.h.setStyleLabel(z ? ((jn3) obj).a() : null);
                        zqc zqcVar2 = wqcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            jn3 jn3Var = (jn3) obj;
                            long j = jn3Var.b;
                            if (j != 0) {
                                drawable = wm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (jn3Var.d) {
                                drawable = new id(chatActivityEnterView.getContext());
                                if (brb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = brb.G6;
                                    int i2 = ChatActivityEnterView.f8;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        zqcVar2.setStyleIcon(drawable);
                        wqcVar.h.setReview(true);
                        wqcVar.h.setBusy(true);
                        cVar.f(obj, wqcVar.H, new qqc(wqcVar, b2));
                        hm.d3(wqcVar.I, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
