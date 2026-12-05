// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fvc implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lvc b;

    public /* synthetic */ fvc(lvc lvcVar, byte b) {
        this.a = b;
        this.b = lvcVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        ovc ovcVar;
        int I0;
        byte b = this.a;
        byte b2 = 0;
        lvc lvcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (lvcVar.c == 3 && (ovcVar = lvcVar.h) != null) {
                    ovcVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        lvcVar.n = str;
                        lvcVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!lvcVar.n.trim().isEmpty()) {
                    c cVar = lvcVar.b;
                    String trim = lvcVar.n.trim();
                    if (!trim.isEmpty() && lvcVar.h != null) {
                        pl.r(lvcVar.m0);
                        pl.r(lvcVar.l0);
                        Drawable drawable = null;
                        if (ebf.a == lvcVar) {
                            ebf.a = null;
                        }
                        eq3 eq3Var = lvcVar.f;
                        if (eq3Var != null) {
                            eq3Var.c();
                            lvcVar.f = null;
                        }
                        to3 to3Var = lvcVar.d;
                        if (to3Var != null) {
                            to3Var.d();
                            lvcVar.d = null;
                        }
                        lvcVar.e = null;
                        lvcVar.c = (byte) 3;
                        ef4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        lvcVar.h.setListening(false);
                        cVar.e();
                        if (lvcVar.H == null) {
                            lvcVar.H = trim;
                        }
                        boolean z = obj instanceof zn3;
                        lvcVar.h.setStyleLabel(z ? ((zn3) obj).a() : null);
                        ovc ovcVar2 = lvcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            zn3 zn3Var = (zn3) obj;
                            long j = zn3Var.b;
                            if (j != 0) {
                                drawable = em.m(chatActivityEnterView.R, j, null, 2);
                            } else if (zn3Var.d) {
                                drawable = new pc(chatActivityEnterView.getContext());
                                if (lvb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = lvb.G6;
                                    int i2 = ChatActivityEnterView.Y7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        ovcVar2.setStyleIcon(drawable);
                        lvcVar.h.setReview(true);
                        lvcVar.h.setBusy(true);
                        cVar.f(obj, lvcVar.H, new fvc(lvcVar, b2));
                        pl.f3(lvcVar.I, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
