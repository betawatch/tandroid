// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l8d implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8d b;

    public /* synthetic */ l8d(s8d s8dVar, byte b) {
        this.a = b;
        this.b = s8dVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        v8d v8dVar;
        int L0;
        byte b = this.a;
        byte b2 = 0;
        s8d s8dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (s8dVar.c == 3 && (v8dVar = s8dVar.h) != null) {
                    v8dVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        s8dVar.n = str;
                        s8dVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!s8dVar.n.trim().isEmpty()) {
                    c cVar = s8dVar.b;
                    String trim = s8dVar.n.trim();
                    if (!trim.isEmpty() && s8dVar.h != null) {
                        cm.r(s8dVar.s0);
                        cm.r(s8dVar.r0);
                        Drawable drawable = null;
                        if (bpf.a == s8dVar) {
                            bpf.a = null;
                        }
                        qt3 qt3Var = s8dVar.f;
                        if (qt3Var != null) {
                            qt3Var.c();
                            s8dVar.f = null;
                        }
                        es3 es3Var = s8dVar.d;
                        if (es3Var != null) {
                            es3Var.d();
                            s8dVar.d = null;
                        }
                        s8dVar.e = null;
                        s8dVar.c = (byte) 3;
                        pj4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        s8dVar.h.setListening(false);
                        cVar.e();
                        if (s8dVar.N == null) {
                            s8dVar.N = trim;
                        }
                        boolean z = obj instanceof jr3;
                        s8dVar.h.setStyleLabel(z ? ((jr3) obj).a() : null);
                        v8d v8dVar2 = s8dVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            jr3 jr3Var = (jr3) obj;
                            long j = jr3Var.b;
                            if (j != 0) {
                                drawable = rm.m(chatActivityEnterView.U, j, null, 2);
                            } else if (jr3Var.d) {
                                drawable = new sc(chatActivityEnterView.getContext());
                                if (j6c.I.o()) {
                                    L0 = -1;
                                } else {
                                    int i = j6c.A6;
                                    float f = ChatActivityEnterView.j9;
                                    L0 = chatActivityEnterView.L0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(L0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        v8dVar2.setStyleIcon(drawable);
                        s8dVar.h.setReview(true);
                        s8dVar.h.setBusy(true);
                        cVar.f(obj, s8dVar.N, new l8d(s8dVar, b2));
                        cm.g3(s8dVar.O, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
