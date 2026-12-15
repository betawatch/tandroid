// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cyc implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jyc b;

    public /* synthetic */ cyc(jyc jycVar, byte b) {
        this.a = b;
        this.b = jycVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        myc mycVar;
        int I0;
        byte b = this.a;
        byte b2 = 0;
        jyc jycVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (jycVar.c == 3 && (mycVar = jycVar.h) != null) {
                    mycVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        jycVar.n = str;
                        jycVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!jycVar.n.trim().isEmpty()) {
                    c cVar = jycVar.b;
                    String trim = jycVar.n.trim();
                    if (!trim.isEmpty() && jycVar.h != null) {
                        bm.r(jycVar.p0);
                        bm.r(jycVar.o0);
                        Drawable drawable = null;
                        if (fef.a == jycVar) {
                            fef.a = null;
                        }
                        cr3 cr3Var = jycVar.f;
                        if (cr3Var != null) {
                            cr3Var.c();
                            jycVar.f = null;
                        }
                        qp3 qp3Var = jycVar.d;
                        if (qp3Var != null) {
                            qp3Var.d();
                            jycVar.d = null;
                        }
                        jycVar.e = null;
                        jycVar.c = (byte) 3;
                        cg4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        jycVar.h.setListening(false);
                        cVar.e();
                        if (jycVar.K == null) {
                            jycVar.K = trim;
                        }
                        boolean z = obj instanceof uo3;
                        jycVar.h.setStyleLabel(z ? ((uo3) obj).a() : null);
                        myc mycVar2 = jycVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            uo3 uo3Var = (uo3) obj;
                            long j = uo3Var.b;
                            if (j != 0) {
                                drawable = qm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (uo3Var.d) {
                                drawable = new sc(chatActivityEnterView.getContext());
                                if (gyb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = gyb.A6;
                                    int i2 = ChatActivityEnterView.U7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        mycVar2.setStyleIcon(drawable);
                        jycVar.h.setReview(true);
                        jycVar.h.setBusy(true);
                        cVar.f(obj, jycVar.K, new cyc(jycVar, b2));
                        bm.g3(jycVar.L, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
