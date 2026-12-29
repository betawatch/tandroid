// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class kof implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sof b;

    public /* synthetic */ kof(sof sofVar, byte b) {
        this.a = b;
        this.b = sofVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        vof vofVar;
        int M0;
        byte b = this.a;
        byte b2 = 0;
        sof sofVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (sofVar.c == 3 && (vofVar = sofVar.h) != null) {
                    vofVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        sofVar.n = str;
                        sofVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!sofVar.n.trim().isEmpty()) {
                    c cVar = sofVar.b;
                    String trim = sofVar.n.trim();
                    if (!trim.isEmpty() && sofVar.h != null) {
                        nm.r(sofVar.s0);
                        nm.r(sofVar.r0);
                        Drawable drawable = null;
                        if (p5i.a == sofVar) {
                            p5i.a = null;
                        }
                        rr3 rr3Var = sofVar.f;
                        if (rr3Var != null) {
                            rr3Var.c();
                            sofVar.f = null;
                        }
                        eq3 eq3Var = sofVar.d;
                        if (eq3Var != null) {
                            eq3Var.d();
                            sofVar.d = null;
                        }
                        sofVar.e = null;
                        sofVar.c = (byte) 3;
                        ug4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        sofVar.h.setListening(false);
                        cVar.e();
                        if (sofVar.N == null) {
                            sofVar.N = trim;
                        }
                        boolean z = obj instanceof hp3;
                        sofVar.h.setStyleLabel(z ? ((hp3) obj).a() : null);
                        vof vofVar2 = sofVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            hp3 hp3Var = (hp3) obj;
                            long j = hp3Var.b;
                            if (j != 0) {
                                drawable = cn.m(chatActivityEnterView.U, j, null, 2);
                            } else if (hp3Var.d) {
                                drawable = new qd(chatActivityEnterView.getContext());
                                if (yle.I.o()) {
                                    M0 = -1;
                                } else {
                                    int i = yle.A6;
                                    float f = ChatActivityEnterView.s9;
                                    M0 = chatActivityEnterView.M0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        vofVar2.setStyleIcon(drawable);
                        sofVar.h.setReview(true);
                        sofVar.h.setBusy(true);
                        cVar.f(obj, sofVar.N, new kof(sofVar, b2));
                        nm.i3(sofVar.O, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
