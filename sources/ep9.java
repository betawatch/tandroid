// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ep9 extends qi9 implements qrb, xpb {
    public final trb n;
    public final tj9 r;
    public cp9 s;
    public final ArrayList w;
    public boolean x;

    public ep9(Context context, trb trbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = trbVar;
        f(hl.M(16.0f), hl.M(1.0f), hl.M(16.0f), hl.M(8.0f));
        tj9 tj9Var = new tj9(context, trbVar);
        this.r = tj9Var;
        tj9Var.setPadding(hl.M(2.0f), hl.M(1.0f), hl.M(2.0f), hl.M(1.0f));
        tj9Var.setAllowNewlines(false);
        tj9Var.setInputType(147457);
        tj9Var.setGravity(8388659);
        tj9Var.setTextSize(1, Math.max(8, qia.S0 - 2));
        tj9Var.setTypeface(hl.o1("fonts/rmedium.ttf"));
        tj9Var.setTextColorKey(xrb.Fi);
        tj9Var.setAccentHint(true);
        tj9Var.setHint(xd6.M0(2131754005, null));
        tj9Var.setListener(new es8(this, (byte) 10));
        tj9Var.setDelegate(new pi9(this, (byte) 7));
        addView(tj9Var, rwe.e(-1, -2, 51));
        updateColors();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Fi));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        cp9 cp9Var = this.s;
        ypb textSelectionHelper = cp9Var != null ? ((ll9) cp9Var).a.getTextSelectionHelper() : null;
        if (textSelectionHelper != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            k(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                iqb iqbVar = (iqb) arrayList.get(i);
                canvas.save();
                canvas.translate(iqbVar.getX(), iqbVar.getY());
                textSelectionHelper.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        mk0 mk0Var;
        cp9 cp9Var = this.s;
        if (cp9Var == null || (mk0Var = this.a) == null) {
            return;
        }
        long j = mk0Var.t;
        TL_iv.RichText f = cq9.f(this.r.getText());
        HashMap hashMap = ((ll9) cp9Var).a.u3;
        if (f == null || (f instanceof TL_iv.textEmpty)) {
            hashMap.remove(Long.valueOf(j));
        } else {
            hashMap.put(Long.valueOf(j), f);
        }
    }

    public mk0 getRow() {
        return this.a;
    }

    @Override // xpb
    public final void k(ArrayList arrayList) {
        tj9 tj9Var = this.r;
        Layout layout = tj9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new bp9(layout, tj9Var.getPaddingLeft() + tj9Var.getLeft(), tj9Var.getPaddingTop() + tj9Var.getTop(), (byte) 0));
    }

    @Override // qrb
    public final void updateColors() {
        tj9 tj9Var = this.r;
        tj9Var.updateColors();
        int i = xrb.Fi;
        trb trbVar = this.n;
        tj9Var.setTextColor(xrb.v0(i, trbVar));
        tj9Var.setHintTextColor(xrb.p1(0.5f, xrb.v0(i, trbVar)));
    }
}
