// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ose implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xse b;

    public /* synthetic */ ose(xse xseVar, byte b) {
        this.a = b;
        this.b = xseVar;
    }

    @Override // ege
    public final void a(Object obj) {
        ate ateVar;
        int M0;
        byte b = this.a;
        byte b2 = 0;
        xse xseVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (xseVar.c == 3 && (ateVar = xseVar.h) != null) {
                    ateVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        xseVar.n = str;
                        xseVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!xseVar.n.trim().isEmpty()) {
                    c cVar = xseVar.b;
                    String trim = xseVar.n.trim();
                    if (!trim.isEmpty() && xseVar.h != null) {
                        an.r(xseVar.s0);
                        an.r(xseVar.r0);
                        Drawable drawable = null;
                        if (o9h.a == xseVar) {
                            o9h.a = null;
                        }
                        qu3 qu3Var = xseVar.f;
                        if (qu3Var != null) {
                            qu3Var.c();
                            xseVar.f = null;
                        }
                        dt3 dt3Var = xseVar.d;
                        if (dt3Var != null) {
                            dt3Var.d();
                            xseVar.d = null;
                        }
                        xseVar.e = null;
                        xseVar.c = (byte) 3;
                        lk4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        xseVar.h.setListening(false);
                        cVar.e();
                        if (xseVar.N == null) {
                            xseVar.N = trim;
                        }
                        boolean z = obj instanceof gs3;
                        xseVar.h.setStyleLabel(z ? ((gs3) obj).a() : null);
                        ate ateVar2 = xseVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            gs3 gs3Var = (gs3) obj;
                            long j = gs3Var.b;
                            if (j != 0) {
                                drawable = pn.m(chatActivityEnterView.U, j, null, 2);
                            } else if (gs3Var.d) {
                                drawable = new ud(chatActivityEnterView.getContext());
                                if (fqd.I.o()) {
                                    M0 = -1;
                                } else {
                                    int i = fqd.A6;
                                    float f = ChatActivityEnterView.s9;
                                    M0 = chatActivityEnterView.M0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        ateVar2.setStyleIcon(drawable);
                        xseVar.h.setReview(true);
                        xseVar.h.setBusy(true);
                        cVar.f(obj, xseVar.N, new ose(xseVar, b2));
                        an.i3(xseVar.O, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
