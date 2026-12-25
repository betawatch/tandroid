// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class m9d implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u9d b;

    public /* synthetic */ m9d(u9d u9dVar, byte b) {
        this.a = b;
        this.b = u9dVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        x9d x9dVar;
        int M0;
        byte b = this.a;
        byte b2 = 0;
        u9d u9dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (u9dVar.c == 3 && (x9dVar = u9dVar.h) != null) {
                    x9dVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        u9dVar.n = str;
                        u9dVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!u9dVar.n.trim().isEmpty()) {
                    c cVar = u9dVar.b;
                    String trim = u9dVar.n.trim();
                    if (!trim.isEmpty() && u9dVar.h != null) {
                        cn.r(u9dVar.s0);
                        cn.r(u9dVar.r0);
                        Drawable drawable = null;
                        if (gqf.a == u9dVar) {
                            gqf.a = null;
                        }
                        vu3 vu3Var = u9dVar.f;
                        if (vu3Var != null) {
                            vu3Var.c();
                            u9dVar.f = null;
                        }
                        jt3 jt3Var = u9dVar.d;
                        if (jt3Var != null) {
                            jt3Var.d();
                            u9dVar.d = null;
                        }
                        u9dVar.e = null;
                        u9dVar.c = (byte) 3;
                        rk4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        u9dVar.h.setListening(false);
                        cVar.e();
                        if (u9dVar.N == null) {
                            u9dVar.N = trim;
                        }
                        boolean z = obj instanceof ls3;
                        u9dVar.h.setStyleLabel(z ? ((ls3) obj).a() : null);
                        x9d x9dVar2 = u9dVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            ls3 ls3Var = (ls3) obj;
                            long j = ls3Var.b;
                            if (j != 0) {
                                drawable = rn.m(chatActivityEnterView.U, j, null, 2);
                            } else if (ls3Var.d) {
                                drawable = new ud(chatActivityEnterView.getContext());
                                if (d7c.I.o()) {
                                    M0 = -1;
                                } else {
                                    int i = d7c.A6;
                                    float f = ChatActivityEnterView.s9;
                                    M0 = chatActivityEnterView.M0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        x9dVar2.setStyleIcon(drawable);
                        u9dVar.h.setReview(true);
                        u9dVar.h.setBusy(true);
                        cVar.f(obj, u9dVar.N, new m9d(u9dVar, b2));
                        cn.h3(u9dVar.O, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
