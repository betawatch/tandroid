// default package

import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nq8 implements z96 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ nq8(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // z96
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                sq8 sq8Var = (sq8) callback;
                ArrayList arrayList = new ArrayList();
                arrayList.add(sq8Var.w2);
                wv0 wv0Var = new wv0(sq8Var, (byte) 10);
                e eVar = sq8Var.n2;
                if (eVar != null) {
                    wv0Var.setParentFragment(eVar);
                }
                new fq1(sq8Var, wv0Var, sq8Var.getContext(), sq8Var.K0, arrayList, (byte) 2).show();
                break;
            case 1:
                lre lreVar = (lre) callback;
                if (!(clickableSpan instanceof URLSpan)) {
                    clickableSpan.onClick(lreVar.a);
                    break;
                } else {
                    j4h.o(lreVar.getContext(), ((URLSpan) clickableSpan).getURL(), false, null);
                    break;
                }
            case 2:
                paf pafVar = (paf) callback;
                if ((clickableSpan instanceof naf) && !pafVar.L) {
                    try {
                        pafVar.y1.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    naf nafVar = (naf) clickableSpan;
                    int i = naf.c;
                    paf pafVar2 = nafVar.b;
                    CharacterStyle characterStyle = nafVar.a;
                    if (!(characterStyle instanceof dff)) {
                        URLSpan uRLSpan = (URLSpan) characterStyle;
                        String url = uRLSpan.getURL();
                        if (!(characterStyle instanceof bff) && (!(characterStyle instanceof eff) || url == null || !url.startsWith("/"))) {
                            e eVar2 = pafVar2.L1;
                            if (eVar2 != null) {
                                faf fafVar = pafVar2.V1;
                                if (fafVar == null) {
                                    fafVar = new faf(pafVar2, eVar2, eVar2.getResourceProvider(), new i9b((Object) pafVar2, (byte) 16));
                                    pafVar2.V1 = fafVar;
                                }
                                fafVar.z(pafVar2.y1, pafVar2.X1, pafVar2.Y1, characterStyle);
                                break;
                            }
                        } else if (pafVar2.Z1 != null) {
                            pafVar2.dismiss();
                            pafVar2.Z1.a(uRLSpan);
                            break;
                        }
                    } else {
                        pafVar2.B0((dff) characterStyle);
                        break;
                    }
                }
                break;
            default:
                zaf zafVar = (zaf) callback;
                if (clickableSpan != null) {
                    clickableSpan.onClick(zafVar.b);
                    break;
                }
                break;
        }
    }
}
