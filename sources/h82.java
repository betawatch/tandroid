// default package

import android.text.SpannableStringBuilder;
import android.view.KeyEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h82 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m82 b;

    public /* synthetic */ h82(m82 m82Var, byte b) {
        this.a = b;
        this.b = m82Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        ase aseVar;
        byte b = this.a;
        m82 m82Var = this.b;
        switch (b) {
            case 0:
                m82Var.a0 = (usd) obj;
                if (!m82Var.L.keySet().equals(m82Var.N.keySet())) {
                    m82Var.k0(false);
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                g82 g82Var = m82Var.e0;
                if (!m82Var.m0()) {
                    int editTextSelectionEnd = m82Var.h.getEditTextSelectionEnd();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m82Var.h.getText());
                    for (pn pnVar : (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class)) {
                        if (spannableStringBuilder.getSpanEnd(pnVar) == editTextSelectionEnd) {
                            m82Var.L.remove(Long.valueOf(pnVar.documentId));
                            m82Var.M.remove(Long.valueOf(pnVar.documentId));
                            m82Var.b.z(Long.valueOf(pnVar.documentId));
                            if (pnVar.documentId == -1 && (aseVar = m82Var.r) != null) {
                                aseVar.setChecked(false);
                                m82Var.h.setMaxLength(m82Var.R);
                            }
                            if (bool.booleanValue()) {
                                m82Var.h.dispatchKeyEvent(new KeyEvent(0, 67));
                                pm.r(g82Var);
                                pm.i3(g82Var, 350L);
                                break;
                            } else {
                                pnVar.setRemoved(new ce7((Object) m82Var, (Object) pnVar, editTextSelectionEnd, (byte) 17));
                                m82Var.i0(pnVar);
                                m82Var.k0(false);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                bvb bvbVar = (bvb) obj;
                if (!m82Var.isFinishing()) {
                    m82Var.s.setLoading(false);
                    if (bvbVar.text.equals("CHAT_NOT_MODIFIED")) {
                        m82Var.finishFragment();
                        break;
                    } else {
                        pm.i3(new nx1(m82Var, bvbVar, (byte) 23), m82Var.a0 == null ? 200L : 0L);
                        break;
                    }
                }
                break;
            default:
                m82Var.Y = ((Integer) obj).intValue();
                break;
        }
    }
}
