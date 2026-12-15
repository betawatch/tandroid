// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ayc implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hyc b;

    public /* synthetic */ ayc(hyc hycVar, byte b) {
        this.a = b;
        this.b = hycVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        kyc kycVar;
        int I0;
        byte b = this.a;
        byte b2 = 0;
        hyc hycVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (hycVar.c == 3 && (kycVar = hycVar.h) != null) {
                    kycVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        hycVar.n = str;
                        hycVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!hycVar.n.trim().isEmpty()) {
                    c cVar = hycVar.b;
                    String trim = hycVar.n.trim();
                    if (!trim.isEmpty() && hycVar.h != null) {
                        bm.r(hycVar.p0);
                        bm.r(hycVar.o0);
                        Drawable drawable = null;
                        if (def.a == hycVar) {
                            def.a = null;
                        }
                        cr3 cr3Var = hycVar.f;
                        if (cr3Var != null) {
                            cr3Var.c();
                            hycVar.f = null;
                        }
                        qp3 qp3Var = hycVar.d;
                        if (qp3Var != null) {
                            qp3Var.d();
                            hycVar.d = null;
                        }
                        hycVar.e = null;
                        hycVar.c = (byte) 3;
                        cg4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        hycVar.h.setListening(false);
                        cVar.e();
                        if (hycVar.K == null) {
                            hycVar.K = trim;
                        }
                        boolean z = obj instanceof uo3;
                        hycVar.h.setStyleLabel(z ? ((uo3) obj).a() : null);
                        kyc kycVar2 = hycVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            uo3 uo3Var = (uo3) obj;
                            long j = uo3Var.b;
                            if (j != 0) {
                                drawable = qm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (uo3Var.d) {
                                drawable = new sc(chatActivityEnterView.getContext());
                                if (eyb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = eyb.A6;
                                    int i2 = ChatActivityEnterView.U7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        kycVar2.setStyleIcon(drawable);
                        hycVar.h.setReview(true);
                        hycVar.h.setBusy(true);
                        cVar.f(obj, hycVar.K, new ayc(hycVar, b2));
                        bm.g3(hycVar.L, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
