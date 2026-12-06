// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class mvc implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svc b;

    public /* synthetic */ mvc(svc svcVar, byte b) {
        this.a = b;
        this.b = svcVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        vvc vvcVar;
        int I0;
        byte b = this.a;
        byte b2 = 0;
        svc svcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (svcVar.c == 3 && (vvcVar = svcVar.h) != null) {
                    vvcVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        svcVar.n = str;
                        svcVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!svcVar.n.trim().isEmpty()) {
                    c cVar = svcVar.b;
                    String trim = svcVar.n.trim();
                    if (!trim.isEmpty() && svcVar.h != null) {
                        ul.r(svcVar.m0);
                        ul.r(svcVar.l0);
                        Drawable drawable = null;
                        if (kbf.a == svcVar) {
                            kbf.a = null;
                        }
                        jq3 jq3Var = svcVar.f;
                        if (jq3Var != null) {
                            jq3Var.c();
                            svcVar.f = null;
                        }
                        zo3 zo3Var = svcVar.d;
                        if (zo3Var != null) {
                            zo3Var.d();
                            svcVar.d = null;
                        }
                        svcVar.e = null;
                        svcVar.c = (byte) 3;
                        if4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        svcVar.h.setListening(false);
                        cVar.e();
                        if (svcVar.H == null) {
                            svcVar.H = trim;
                        }
                        boolean z = obj instanceof fo3;
                        svcVar.h.setStyleLabel(z ? ((fo3) obj).a() : null);
                        vvc vvcVar2 = svcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            fo3 fo3Var = (fo3) obj;
                            long j = fo3Var.b;
                            if (j != 0) {
                                drawable = jm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (fo3Var.d) {
                                drawable = new rc(chatActivityEnterView.getContext());
                                if (svb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = svb.G6;
                                    int i2 = ChatActivityEnterView.W7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        vvcVar2.setStyleIcon(drawable);
                        svcVar.h.setReview(true);
                        svcVar.h.setBusy(true);
                        cVar.f(obj, svcVar.H, new mvc(svcVar, b2));
                        ul.f3(svcVar.I, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
