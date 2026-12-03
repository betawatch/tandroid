// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ptc implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vtc b;

    public /* synthetic */ ptc(vtc vtcVar, byte b) {
        this.a = b;
        this.b = vtcVar;
    }

    @Override // pic
    public final void a(Object obj) {
        ytc ytcVar;
        int J0;
        byte b = this.a;
        byte b2 = 0;
        vtc vtcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (vtcVar.c == 3 && (ytcVar = vtcVar.h) != null) {
                    ytcVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        vtcVar.n = str;
                        vtcVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!vtcVar.n.trim().isEmpty()) {
                    c cVar = vtcVar.b;
                    String trim = vtcVar.n.trim();
                    if (!trim.isEmpty() && vtcVar.h != null) {
                        ol.r(vtcVar.m0);
                        ol.r(vtcVar.l0);
                        Drawable drawable = null;
                        if (m9f.a == vtcVar) {
                            m9f.a = null;
                        }
                        dq3 dq3Var = vtcVar.f;
                        if (dq3Var != null) {
                            dq3Var.c();
                            vtcVar.f = null;
                        }
                        so3 so3Var = vtcVar.d;
                        if (so3Var != null) {
                            so3Var.d();
                            vtcVar.d = null;
                        }
                        vtcVar.e = null;
                        vtcVar.c = (byte) 3;
                        ue4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        vtcVar.h.setListening(false);
                        cVar.e();
                        if (vtcVar.H == null) {
                            vtcVar.H = trim;
                        }
                        boolean z = obj instanceof zn3;
                        vtcVar.h.setStyleLabel(z ? ((zn3) obj).a() : null);
                        ytc ytcVar2 = vtcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            zn3 zn3Var = (zn3) obj;
                            long j = zn3Var.b;
                            if (j != 0) {
                                drawable = dm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (zn3Var.d) {
                                drawable = new oc(chatActivityEnterView.getContext());
                                if (wtb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = wtb.G6;
                                    int i2 = ChatActivityEnterView.Y7;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        ytcVar2.setStyleIcon(drawable);
                        vtcVar.h.setReview(true);
                        vtcVar.h.setBusy(true);
                        cVar.f(obj, vtcVar.H, new ptc(vtcVar, b2));
                        ol.e3(vtcVar.I, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
