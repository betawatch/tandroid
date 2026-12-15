// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pxc implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wxc b;

    public /* synthetic */ pxc(wxc wxcVar, byte b) {
        this.a = b;
        this.b = wxcVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        zxc zxcVar;
        int I0;
        byte b = this.a;
        byte b2 = 0;
        wxc wxcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (wxcVar.c == 3 && (zxcVar = wxcVar.h) != null) {
                    zxcVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        wxcVar.n = str;
                        wxcVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!wxcVar.n.trim().isEmpty()) {
                    c cVar = wxcVar.b;
                    String trim = wxcVar.n.trim();
                    if (!trim.isEmpty() && wxcVar.h != null) {
                        bm.r(wxcVar.m0);
                        bm.r(wxcVar.l0);
                        Drawable drawable = null;
                        if (rdf.a == wxcVar) {
                            rdf.a = null;
                        }
                        zq3 zq3Var = wxcVar.f;
                        if (zq3Var != null) {
                            zq3Var.c();
                            wxcVar.f = null;
                        }
                        op3 op3Var = wxcVar.d;
                        if (op3Var != null) {
                            op3Var.d();
                            wxcVar.d = null;
                        }
                        wxcVar.e = null;
                        wxcVar.c = (byte) 3;
                        zf4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        wxcVar.h.setListening(false);
                        cVar.e();
                        if (wxcVar.H == null) {
                            wxcVar.H = trim;
                        }
                        boolean z = obj instanceof uo3;
                        wxcVar.h.setStyleLabel(z ? ((uo3) obj).a() : null);
                        zxc zxcVar2 = wxcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            uo3 uo3Var = (uo3) obj;
                            long j = uo3Var.b;
                            if (j != 0) {
                                drawable = qm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (uo3Var.d) {
                                drawable = new sc(chatActivityEnterView.getContext());
                                if (vxb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = vxb.A6;
                                    int i2 = ChatActivityEnterView.U7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        zxcVar2.setStyleIcon(drawable);
                        wxcVar.h.setReview(true);
                        wxcVar.h.setBusy(true);
                        cVar.f(obj, wxcVar.H, new pxc(wxcVar, b2));
                        bm.g3(wxcVar.I, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
