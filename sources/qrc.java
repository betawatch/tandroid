// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qrc implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wrc b;

    public /* synthetic */ qrc(wrc wrcVar, byte b) {
        this.a = b;
        this.b = wrcVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        zrc zrcVar;
        int J0;
        byte b = this.a;
        byte b2 = 0;
        wrc wrcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (wrcVar.c == 3 && (zrcVar = wrcVar.h) != null) {
                    zrcVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        wrcVar.n = str;
                        wrcVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!wrcVar.n.trim().isEmpty()) {
                    c cVar = wrcVar.b;
                    String trim = wrcVar.n.trim();
                    if (!trim.isEmpty() && wrcVar.h != null) {
                        hl.r(wrcVar.m0);
                        hl.r(wrcVar.l0);
                        Drawable drawable = null;
                        if (j7f.a == wrcVar) {
                            j7f.a = null;
                        }
                        po3 po3Var = wrcVar.f;
                        if (po3Var != null) {
                            po3Var.c();
                            wrcVar.f = null;
                        }
                        fn3 fn3Var = wrcVar.d;
                        if (fn3Var != null) {
                            fn3Var.d();
                            wrcVar.d = null;
                        }
                        wrcVar.e = null;
                        wrcVar.c = (byte) 3;
                        Log.d("VoiceLive", "review: voice paused, restyling " + trim.length() + " chars");
                        wrcVar.h.setListening(false);
                        cVar.e();
                        if (wrcVar.H == null) {
                            wrcVar.H = trim;
                        }
                        boolean z = obj instanceof om3;
                        wrcVar.h.setStyleLabel(z ? ((om3) obj).a() : null);
                        zrc zrcVar2 = wrcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            om3 om3Var = (om3) obj;
                            long j = om3Var.b;
                            if (j != 0) {
                                drawable = wl.m(chatActivityEnterView.R, j, null, 2);
                            } else if (om3Var.d) {
                                drawable = new hc(chatActivityEnterView.getContext());
                                if (xrb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = xrb.G6;
                                    int i2 = ChatActivityEnterView.X7;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        zrcVar2.setStyleIcon(drawable);
                        wrcVar.h.setReview(true);
                        wrcVar.h.setBusy(true);
                        cVar.f(obj, wrcVar.H, new qrc(wrcVar, b2));
                        hl.e3(wrcVar.I, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
