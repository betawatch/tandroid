// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class nwf implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vwf b;

    public /* synthetic */ nwf(vwf vwfVar, byte b) {
        this.a = b;
        this.b = vwfVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        ywf ywfVar;
        int M0;
        byte b = this.a;
        byte b2 = 0;
        vwf vwfVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (vwfVar.c == 3 && (ywfVar = vwfVar.h) != null) {
                    ywfVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        vwfVar.n = str;
                        vwfVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!vwfVar.n.trim().isEmpty()) {
                    c cVar = vwfVar.b;
                    String trim = vwfVar.n.trim();
                    if (!trim.isEmpty() && vwfVar.h != null) {
                        pm.r(vwfVar.s0);
                        pm.r(vwfVar.r0);
                        Drawable drawable = null;
                        if (rei.a == vwfVar) {
                            rei.a = null;
                        }
                        bq3 bq3Var = vwfVar.f;
                        if (bq3Var != null) {
                            bq3Var.c();
                            vwfVar.f = null;
                        }
                        oo3 oo3Var = vwfVar.d;
                        if (oo3Var != null) {
                            oo3Var.d();
                            vwfVar.d = null;
                        }
                        vwfVar.e = null;
                        vwfVar.c = (byte) 3;
                        qe4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        vwfVar.h.setListening(false);
                        cVar.e();
                        if (vwfVar.N == null) {
                            vwfVar.N = trim;
                        }
                        boolean z = obj instanceof rn3;
                        vwfVar.h.setStyleLabel(z ? ((rn3) obj).a() : null);
                        ywf ywfVar2 = vwfVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            rn3 rn3Var = (rn3) obj;
                            long j = rn3Var.b;
                            if (j != 0) {
                                drawable = en.m(chatActivityEnterView.U, j, null, 2);
                            } else if (rn3Var.d) {
                                drawable = new sd(chatActivityEnterView.getContext());
                                if (ave.I.o()) {
                                    M0 = -1;
                                } else {
                                    int i = ave.A6;
                                    float f = ChatActivityEnterView.s9;
                                    M0 = chatActivityEnterView.M0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        ywfVar2.setStyleIcon(drawable);
                        vwfVar.h.setReview(true);
                        vwfVar.h.setBusy(true);
                        cVar.f(obj, vwfVar.N, new nwf(vwfVar, b2));
                        pm.i3(vwfVar.O, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
