// default package

import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn8 implements w76 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ nn8(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // w76
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                sn8 sn8Var = (sn8) callback;
                ArrayList arrayList = new ArrayList();
                arrayList.add(sn8Var.w2);
                sv0 sv0Var = new sv0(sn8Var, (byte) 10);
                e eVar = sn8Var.n2;
                if (eVar != null) {
                    sv0Var.setParentFragment(eVar);
                }
                new yp1(sn8Var, sv0Var, sn8Var.getContext(), sn8Var.K0, arrayList, (byte) 2).show();
                break;
            case 1:
                qre qreVar = (qre) callback;
                if (!(clickableSpan instanceof URLSpan)) {
                    clickableSpan.onClick(qreVar.a);
                    break;
                } else {
                    i4h.o(qreVar.getContext(), ((URLSpan) clickableSpan).getURL(), false, null);
                    break;
                }
            case 2:
                qaf qafVar = (qaf) callback;
                if ((clickableSpan instanceof oaf) && !qafVar.L) {
                    try {
                        qafVar.y1.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    oaf oafVar = (oaf) clickableSpan;
                    int i = oaf.c;
                    qaf qafVar2 = oafVar.b;
                    CharacterStyle characterStyle = oafVar.a;
                    if (!(characterStyle instanceof cff)) {
                        URLSpan uRLSpan = (URLSpan) characterStyle;
                        String url = uRLSpan.getURL();
                        if (!(characterStyle instanceof aff) && (!(characterStyle instanceof dff) || url == null || !url.startsWith("/"))) {
                            e eVar2 = qafVar2.L1;
                            if (eVar2 != null) {
                                gaf gafVar = qafVar2.V1;
                                if (gafVar == null) {
                                    gafVar = new gaf(qafVar2, eVar2, eVar2.getResourceProvider(), new d4b((Object) qafVar2, (byte) 16));
                                    qafVar2.V1 = gafVar;
                                }
                                gafVar.O(qafVar2.y1, qafVar2.X1, qafVar2.Y1, characterStyle);
                                break;
                            }
                        } else if (qafVar2.Z1 != null) {
                            qafVar2.dismiss();
                            qafVar2.Z1.a(uRLSpan);
                            break;
                        }
                    } else {
                        qafVar2.C0((cff) characterStyle);
                        break;
                    }
                }
                break;
            default:
                abf abfVar = (abf) callback;
                if (clickableSpan != null) {
                    clickableSpan.onClick(abfVar.b);
                    break;
                }
                break;
        }
    }
}
