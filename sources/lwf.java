// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class lwf implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ twf b;

    public /* synthetic */ lwf(twf twfVar, byte b) {
        this.a = b;
        this.b = twfVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        wwf wwfVar;
        int M0;
        byte b = this.a;
        byte b2 = 0;
        twf twfVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (twfVar.c == 3 && (wwfVar = twfVar.h) != null) {
                    wwfVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        twfVar.n = str;
                        twfVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!twfVar.n.trim().isEmpty()) {
                    c cVar = twfVar.b;
                    String trim = twfVar.n.trim();
                    if (!trim.isEmpty() && twfVar.h != null) {
                        pm.r(twfVar.s0);
                        pm.r(twfVar.r0);
                        Drawable drawable = null;
                        if (hfi.a == twfVar) {
                            hfi.a = null;
                        }
                        so3 so3Var = twfVar.f;
                        if (so3Var != null) {
                            so3Var.c();
                            twfVar.f = null;
                        }
                        en3 en3Var = twfVar.d;
                        if (en3Var != null) {
                            en3Var.d();
                            twfVar.d = null;
                        }
                        twfVar.e = null;
                        twfVar.c = (byte) 3;
                        xc4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        twfVar.h.setListening(false);
                        cVar.e();
                        if (twfVar.N == null) {
                            twfVar.N = trim;
                        }
                        boolean z = obj instanceof jm3;
                        twfVar.h.setStyleLabel(z ? ((jm3) obj).a() : null);
                        wwf wwfVar2 = twfVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            jm3 jm3Var = (jm3) obj;
                            long j = jm3Var.b;
                            if (j != 0) {
                                drawable = en.m(chatActivityEnterView.U, j, null, 2);
                            } else if (jm3Var.d) {
                                drawable = new sd(chatActivityEnterView.getContext());
                                if (eve.I.o()) {
                                    M0 = -1;
                                } else {
                                    int i = eve.A6;
                                    float f = ChatActivityEnterView.s9;
                                    M0 = chatActivityEnterView.M0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        wwfVar2.setStyleIcon(drawable);
                        twfVar.h.setReview(true);
                        twfVar.h.setBusy(true);
                        cVar.f(obj, twfVar.N, new lwf(twfVar, b2));
                        pm.i3(twfVar.O, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
