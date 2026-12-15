// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ru9 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new ru9());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        tu9 tu9Var = (tu9) view;
        wl0 wl0Var = (wl0) iicVar.H;
        sq9 sq9Var = (sq9) iicVar.I;
        vu9 vu9Var = tu9Var.w;
        boolean z2 = true;
        boolean z3 = tu9Var.a != wl0Var;
        tu9Var.a = wl0Var;
        tu9Var.F = sq9Var;
        tu9Var.E = ii6.a0;
        tu9Var.c(wl0Var);
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockTable) {
            gtb gtbVar = new gtb((TL_iv.pageBlockTable) pageBlock);
            tu9Var.G = gtbVar;
            vu9Var.setModel(gtbVar);
            LinkedHashSet linkedHashSet = tu9Var.I;
            Objects.requireNonNull(linkedHashSet);
            vu9Var.setSelectionProvider(new un9(linkedHashSet, (byte) 9));
            tu9Var.A();
            zo9 zo9Var = tu9Var.r;
            wl0 wl0Var2 = tu9Var.a;
            if (wl0Var2 != null) {
                TL_iv.PageBlock pageBlock2 = wl0Var2.b;
                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                    TL_iv.RichText richText = pageblocktable.title;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                        pageblocktable.title = richText;
                    }
                    String l = iv9.l(richText);
                    SpannableStringBuilder r = iv9.r(pageblocktable.title, null, true);
                    wl0 wl0Var3 = tu9Var.a;
                    if (!wl0Var3.s) {
                        wl0Var3.s = true;
                        if (r.length() != 0 && (iv9.q(0, r.length(), r) & 1) == 0) {
                            z2 = false;
                        }
                        wl0Var3.r = z2;
                    }
                    zo9Var.setAutoBold(tu9Var.a.r);
                    if (z3 || !String.valueOf(zo9Var.getText()).equals(l)) {
                        zo9Var.setTextSilently(ry3.m(r, zo9Var.getPaint().getFontMetricsInt(), false, null, 0));
                        zo9Var.f();
                    }
                }
            }
            tu9Var.updateColors();
            tu9Var.x.requestLayout();
        }
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        tu9 tu9Var = new tu9(context, aybVar);
        tu9Var.setBackground(new rp9(eyb.u0(eyb.X5, aybVar)));
        return tu9Var;
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
