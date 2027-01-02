// default package

import android.app.Activity;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dd0 extends d1a {
    public final /* synthetic */ byte i2 = 2;
    public boolean j2;
    public final /* synthetic */ e k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd0(m82 m82Var, m82 m82Var2, Activity activity, ave aveVar, int i) {
        super(m82Var2, activity, false, null, 6, false, aveVar, 16, i);
        this.k2 = m82Var;
        this.j2 = true;
        setDrawBackground(false);
    }

    @Override // d1a
    public final void n(View view, Long l, dsb dsbVar, kxc kxcVar, Integer num) {
        int i;
        vtb vtbVar;
        int i2;
        int i3;
        int i4;
        byte b = this.i2;
        e eVar = this.k2;
        boolean z = false;
        switch (b) {
            case 0:
                kd0 kd0Var = (kd0) eVar;
                if (this.V) {
                    i2 = ((e) kd0Var).currentAccount;
                    vtbVar = ut6.e0(i2).P1;
                } else {
                    i = ((e) kd0Var).currentAccount;
                    vtbVar = ut6.e0(i).Q1;
                }
                if (vtbVar != null) {
                    z = vtbVar.document_id.contains(Long.valueOf(dsbVar != null ? dsbVar.id : l != null ? l.longValue() : 0L));
                }
                kd0Var.w0(z, l != null ? l.longValue() : 0L, dsbVar);
                break;
            case 1:
                m82 m82Var = (m82) eVar;
                int i5 = m82Var.R;
                ArrayList arrayList = m82Var.M;
                LinkedHashMap linkedHashMap = m82Var.L;
                if (linkedHashMap.containsKey(l)) {
                    arrayList.remove(l);
                    pn pnVar = (pn) linkedHashMap.remove(l);
                    pnVar.setRemoved(new nx1(this, pnVar, (byte) 24));
                    m82Var.i0(pnVar);
                    m82Var.b.w(l, true);
                    m82Var.k0(false);
                    break;
                } else if (linkedHashMap.size() - (linkedHashMap.containsKey(-1L) ? 1 : 0) >= i5) {
                    d41.b0(m82Var).t(md6.G(i5, "ReactionMaxCountError", new Object[0]), null).j();
                    break;
                } else {
                    try {
                        int editTextSelectionEnd = m82Var.h.getEditTextSelectionEnd();
                        SpannableString spannableString = new SpannableString("b");
                        pn e = w7i.e(dsbVar, l, m82Var.h.getFontMetricsInt());
                        e.cacheType = en.f();
                        e.setAdded();
                        arrayList.add(s3i.b(editTextSelectionEnd, 0, arrayList.size()), l);
                        linkedHashMap.put(l, e);
                        spannableString.setSpan(e, 0, spannableString.length(), 33);
                        m82Var.h.getText().insert(editTextSelectionEnd, spannableString);
                        m82Var.h.setSelection(editTextSelectionEnd + spannableString.length());
                        m82Var.b.w(l, true);
                        m82Var.k0(true);
                        m82Var.i0(e);
                        break;
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                        return;
                    }
                }
            default:
                a5f a5fVar = (a5f) eVar;
                i3 = ((e) a5fVar).currentAccount;
                if (!TextUtils.isEmpty(yhf.h(i3).i0)) {
                    ut6 mediaDataController = a5fVar.getMediaDataController();
                    i4 = ((e) a5fVar).currentAccount;
                    jpd p0 = mediaDataController.p0(yhf.h(i4).i0);
                    z = (p0 != null ? p0.set.id : 0L) == ut6.s0(dsbVar);
                }
                a5fVar.m0(l, z);
                break;
        }
    }

    @Override // d1a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.i2;
        e eVar = this.k2;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                if (this.j2) {
                    this.j2 = false;
                    ((kd0) eVar).b.q(null);
                    break;
                }
                break;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                if (this.j2) {
                    this.j2 = false;
                    ((m82) eVar).b.q(null);
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                if (this.j2) {
                    this.j2 = false;
                    ((a5f) eVar).f.q(null);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd0(a5f a5fVar, a5f a5fVar2, Activity activity) {
        super(a5fVar2, activity, false, null, 3, null);
        this.k2 = a5fVar;
        this.j2 = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd0(kd0 kd0Var, kd0 kd0Var2, Activity activity, int i) {
        super(kd0Var2, activity, false, null, 4, true, null, 16, i);
        this.k2 = kd0Var;
        this.j2 = true;
    }
}
