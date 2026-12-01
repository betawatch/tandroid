// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tsc implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zsc b;

    public /* synthetic */ tsc(zsc zscVar, byte b) {
        this.a = b;
        this.b = zscVar;
    }

    @Override // shc
    public final void a(Object obj) {
        ctc ctcVar;
        int J0;
        byte b = this.a;
        byte b2 = 0;
        zsc zscVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (zscVar.c == 3 && (ctcVar = zscVar.h) != null) {
                    ctcVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        zscVar.n = str;
                        zscVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!zscVar.n.trim().isEmpty()) {
                    c cVar = zscVar.b;
                    String trim = zscVar.n.trim();
                    if (!trim.isEmpty() && zscVar.h != null) {
                        gl.r(zscVar.m0);
                        gl.r(zscVar.l0);
                        Drawable drawable = null;
                        if (m8f.a == zscVar) {
                            m8f.a = null;
                        }
                        jp3 jp3Var = zscVar.f;
                        if (jp3Var != null) {
                            jp3Var.c();
                            zscVar.f = null;
                        }
                        yn3 yn3Var = zscVar.d;
                        if (yn3Var != null) {
                            yn3Var.d();
                            zscVar.d = null;
                        }
                        zscVar.e = null;
                        zscVar.c = (byte) 3;
                        Log.d("VoiceLive", "review: voice paused, restyling " + trim.length() + " chars");
                        zscVar.h.setListening(false);
                        cVar.e();
                        if (zscVar.H == null) {
                            zscVar.H = trim;
                        }
                        boolean z = obj instanceof hn3;
                        zscVar.h.setStyleLabel(z ? ((hn3) obj).a() : null);
                        ctc ctcVar2 = zscVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            hn3 hn3Var = (hn3) obj;
                            long j = hn3Var.b;
                            if (j != 0) {
                                drawable = vl.m(chatActivityEnterView.R, j, null, 2);
                            } else if (hn3Var.d) {
                                drawable = new gc(chatActivityEnterView.getContext());
                                if (ctb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = ctb.G6;
                                    int i2 = ChatActivityEnterView.X7;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        ctcVar2.setStyleIcon(drawable);
                        zscVar.h.setReview(true);
                        zscVar.h.setBusy(true);
                        cVar.f(obj, zscVar.H, new tsc(zscVar, b2));
                        gl.e3(zscVar.I, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
