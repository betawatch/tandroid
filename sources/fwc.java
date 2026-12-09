// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fwc implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwc b;

    public /* synthetic */ fwc(mwc mwcVar, byte b) {
        this.a = b;
        this.b = mwcVar;
    }

    @Override // glc
    public final void a(Object obj) {
        pwc pwcVar;
        int I0;
        byte b = this.a;
        byte b2 = 0;
        mwc mwcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (mwcVar.c == 3 && (pwcVar = mwcVar.h) != null) {
                    pwcVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        mwcVar.n = str;
                        mwcVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!mwcVar.n.trim().isEmpty()) {
                    c cVar = mwcVar.b;
                    String trim = mwcVar.n.trim();
                    if (!trim.isEmpty() && mwcVar.h != null) {
                        bm.r(mwcVar.m0);
                        bm.r(mwcVar.l0);
                        Drawable drawable = null;
                        if (gcf.a == mwcVar) {
                            gcf.a = null;
                        }
                        mq3 mq3Var = mwcVar.f;
                        if (mq3Var != null) {
                            mq3Var.c();
                            mwcVar.f = null;
                        }
                        cp3 cp3Var = mwcVar.d;
                        if (cp3Var != null) {
                            cp3Var.d();
                            mwcVar.d = null;
                        }
                        mwcVar.e = null;
                        mwcVar.c = (byte) 3;
                        mf4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        mwcVar.h.setListening(false);
                        cVar.e();
                        if (mwcVar.H == null) {
                            mwcVar.H = trim;
                        }
                        boolean z = obj instanceof io3;
                        mwcVar.h.setStyleLabel(z ? ((io3) obj).a() : null);
                        pwc pwcVar2 = mwcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            io3 io3Var = (io3) obj;
                            long j = io3Var.b;
                            if (j != 0) {
                                drawable = qm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (io3Var.d) {
                                drawable = new sc(chatActivityEnterView.getContext());
                                if (nwb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = nwb.G6;
                                    int i2 = ChatActivityEnterView.W7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        pwcVar2.setStyleIcon(drawable);
                        mwcVar.h.setReview(true);
                        mwcVar.h.setBusy(true);
                        cVar.f(obj, mwcVar.H, new fwc(mwcVar, b2));
                        bm.g3(mwcVar.I, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
