// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
        int I0;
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
                        pl.r(wtcVar.m0);
                        pl.r(wtcVar.l0);
                        Drawable drawable = null;
                        if (m9f.a == wtcVar) {
                            m9f.a = null;
                        }
                        eq3 eq3Var = wtcVar.f;
                        if (eq3Var != null) {
                            eq3Var.c();
                            wtcVar.f = null;
                        }
                        to3 to3Var = wtcVar.d;
                        if (to3Var != null) {
                            to3Var.d();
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
                        boolean z = obj instanceof ao3;
                        wtcVar.h.setStyleLabel(z ? ((ao3) obj).a() : null);
                        ztc ztcVar2 = wtcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            ao3 ao3Var = (ao3) obj;
                            long j = ao3Var.b;
                            if (j != 0) {
                                drawable = em.m(chatActivityEnterView.R, j, null, 2);
                            } else if (ao3Var.d) {
                                drawable = new pc(chatActivityEnterView.getContext());
                                if (wtb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = wtb.G6;
                                    int i2 = ChatActivityEnterView.Y7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        ztcVar2.setStyleIcon(drawable);
                        wtcVar.h.setReview(true);
                        wtcVar.h.setBusy(true);
                        cVar.f(obj, wtcVar.H, new qtc(wtcVar, b2));
                        pl.f3(wtcVar.I, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
