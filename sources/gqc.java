// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gqc implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqc b;

    public /* synthetic */ gqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        pqc pqcVar;
        int J0;
        byte b = this.a;
        byte b2 = 0;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (mqcVar.c == 3 && (pqcVar = mqcVar.h) != null) {
                    pqcVar.setBusy(false);
                    if (str != null && !str.trim().isEmpty()) {
                        mqcVar.n = str;
                        mqcVar.h.r(str);
                        break;
                    }
                }
                break;
            default:
                if (!mqcVar.n.trim().isEmpty()) {
                    c cVar = mqcVar.b;
                    String trim = mqcVar.n.trim();
                    if (!trim.isEmpty() && mqcVar.h != null) {
                        gl.r(mqcVar.m0);
                        gl.r(mqcVar.l0);
                        Drawable drawable = null;
                        if (p5f.a == mqcVar) {
                            p5f.a = null;
                        }
                        mo3 mo3Var = mqcVar.f;
                        if (mo3Var != null) {
                            mo3Var.c();
                            mqcVar.f = null;
                        }
                        cn3 cn3Var = mqcVar.d;
                        if (cn3Var != null) {
                            cn3Var.d();
                            mqcVar.d = null;
                        }
                        mqcVar.e = null;
                        mqcVar.c = (byte) 3;
                        Log.d("VoiceLive", "review: voice paused, restyling " + trim.length() + " chars");
                        mqcVar.h.setListening(false);
                        cVar.e();
                        if (mqcVar.H == null) {
                            mqcVar.H = trim;
                        }
                        boolean z = obj instanceof mm3;
                        mqcVar.h.setStyleLabel(z ? ((mm3) obj).a() : null);
                        pqc pqcVar2 = mqcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            mm3 mm3Var = (mm3) obj;
                            long j = mm3Var.b;
                            if (j != 0) {
                                drawable = vl.m(chatActivityEnterView.R, j, null, 2);
                            } else if (mm3Var.d) {
                                drawable = new gc(chatActivityEnterView.getContext());
                                if (pqb.I.o()) {
                                    J0 = -1;
                                } else {
                                    int i = pqb.G6;
                                    int i2 = ChatActivityEnterView.X7;
                                    J0 = chatActivityEnterView.J0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        pqcVar2.setStyleIcon(drawable);
                        mqcVar.h.setReview(true);
                        mqcVar.h.setBusy(true);
                        cVar.f(obj, mqcVar.H, new gqc(mqcVar, b2));
                        gl.e3(mqcVar.I, 400L);
                        break;
                    }
                }
                break;
        }
    }
}
