// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ho9 extends rh9 implements tqb, bpb {
    public final wqb n;
    public final vi9 r;
    public fo9 s;
    public final ArrayList w;
    public boolean x;

    public ho9(Context context, wqb wqbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = wqbVar;
        f(hm.L(16.0f), hm.L(1.0f), hm.L(16.0f), hm.L(8.0f));
        vi9 vi9Var = new vi9(context, wqbVar);
        this.r = vi9Var;
        vi9Var.setPadding(hm.L(2.0f), hm.L(1.0f), hm.L(2.0f), hm.L(1.0f));
        vi9Var.setAllowNewlines(false);
        vi9Var.setInputType(147457);
        vi9Var.setGravity(8388659);
        vi9Var.setTextSize(1, Math.max(8, rha.S0 - 2));
        vi9Var.setTypeface(hm.n1("fonts/rmedium.ttf"));
        vi9Var.setTextColorKey(brb.Fi);
        vi9Var.setAccentHint(true);
        vi9Var.setHint(nd6.M0(2131753981, null));
        vi9Var.setListener(new dr8(this, (byte) 10));
        vi9Var.setDelegate(new y89((Object) this, (byte) 10));
        addView(vi9Var, dve.e(-1, -2, 51));
        updateColors();
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Fi));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fo9 fo9Var = this.s;
        cpb textSelectionHelper = fo9Var != null ? ((ok9) fo9Var).a.getTextSelectionHelper() : null;
        if (textSelectionHelper != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            k(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                mpb mpbVar = (mpb) arrayList.get(i);
                canvas.save();
                canvas.translate(mpbVar.getX(), mpbVar.getY());
                textSelectionHelper.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        ml0 ml0Var;
        fo9 fo9Var = this.s;
        if (fo9Var == null || (ml0Var = this.a) == null) {
            return;
        }
        long j = ml0Var.t;
        TL_iv.RichText f = ep9.f(this.r.getText());
        HashMap hashMap = ((ok9) fo9Var).a.u3;
        if (f == null || (f instanceof TL_iv.textEmpty)) {
            hashMap.remove(Long.valueOf(j));
        } else {
            hashMap.put(Long.valueOf(j), f);
        }
    }

    public ml0 getRow() {
        return this.a;
    }

    @Override // bpb
    public final void k(ArrayList arrayList) {
        vi9 vi9Var = this.r;
        Layout layout = vi9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new eo9(layout, vi9Var.getPaddingLeft() + vi9Var.getLeft(), vi9Var.getPaddingTop() + vi9Var.getTop(), (byte) 0));
    }

    @Override // tqb
    public final void updateColors() {
        vi9 vi9Var = this.r;
        vi9Var.updateColors();
        int i = brb.Fi;
        wqb wqbVar = this.n;
        vi9Var.setTextColor(brb.v0(i, wqbVar));
        vi9Var.setHintTextColor(brb.p1(0.5f, brb.v0(i, wqbVar)));
    }
}
