// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qtc implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wtc b;

    public /* synthetic */ qtc(wtc wtcVar, byte b) {
        this.a = b;
        this.b = wtcVar;
    }

    @Override // qic
    public final void a(Object obj) {
        ztc ztcVar;
        int J0;
        byte b = this.a;
        byte b2 = 0;
        wtc wtcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (wtcVar.c == 3 && (ztcVar = wtcVar.h) != null) {
                    ztcVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        wtcVar.n = str;
                        wtcVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!wtcVar.n.trim().isEmpty()) {
                    c cVar = wtcVar.b;
                    String trim = wtcVar.n.trim();
                    if (!trim.isEmpty() && wtcVar.h != null) {
                        ol.r(wtcVar.m0);
                        ol.r(wtcVar.l0);
                        Drawable drawable = null;
                        if (n9f.a == wtcVar) {
                            n9f.a = null;
                        }
                        dq3 dq3Var = wtcVar.f;
                        if (dq3Var != null) {
                            dq3Var.c();
                            wtcVar.f = null;
                        }
                        so3 so3Var = wtcVar.d;
                        if (so3Var != null) {
                            so3Var.d();
                            wtcVar.d = null;
                        }
                        wtcVar.e = null;
                        wtcVar.c = (byte) 3;
                        ve4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        wtcVar.h.setListening(false);
                        cVar.e();
                        if (wtcVar.H == null) {
                            wtcVar.H = trim;
                        }
                        boolean z = obj instanceof zn3;
                        wtcVar.h.setStyleLabel(z ? ((zn3) obj).a() : null);
                        ztc ztcVar2 = wtcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            zn3 zn3Var = (zn3) obj;
                            long j = zn3Var.b;
                            if (j != 0) {
                                drawable = dm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (zn3Var.d) {
                                drawable = new oc(chatActivityEnterView.getContext());
                                if (xtb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = xtb.G6;
                                    int i2 = ChatActivityEnterView.Y7;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        ztcVar2.setStyleIcon(drawable);
                        wtcVar.h.setReview(true);
                        wtcVar.h.setBusy(true);
                        cVar.f(obj, wtcVar.H, new qtc(wtcVar, b2));
                        ol.e3(wtcVar.I, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
