// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class v1a extends gv9 implements ypd, god {
    public final bqd n;
    public final jw9 r;
    public t1a s;
    public final ArrayList w;
    public boolean x;

    public v1a(Context context, bqd bqdVar) {
        super(context);
        this.w = new ArrayList();
        this.n = bqdVar;
        f(an.M(16.0f), an.M(1.0f), an.M(16.0f), an.M(8.0f));
        jw9 jw9Var = new jw9(context, bqdVar);
        this.r = jw9Var;
        jw9Var.setPadding(an.M(2.0f), an.M(1.0f), an.M(2.0f), an.M(1.0f));
        jw9Var.setAllowNewlines(false);
        jw9Var.setInputType(147457);
        jw9Var.setGravity(8388659);
        jw9Var.setTextSize(1, Math.max(8, pwa.S0 - 2));
        jw9Var.setTypeface(an.r1("fonts/rmedium.ttf"));
        jw9Var.setTextColorKey(fqd.xi);
        jw9Var.setAccentHint(true);
        jw9Var.setHint(oo6.M0(2131753973, null));
        jw9Var.setListener(new d79(this, (byte) 9));
        jw9Var.setDelegate(new uj9((Object) this, (byte) 11));
        addView(jw9Var, hyg.e(-1, -2, 51));
        updateColors();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.xi));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        t1a t1aVar = this.s;
        hod textSelectionHelper = t1aVar != null ? ((by9) t1aVar).a.getTextSelectionHelper() : null;
        if (textSelectionHelper != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            g(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                rod rodVar = (rod) arrayList.get(i);
                canvas.save();
                canvas.translate(rodVar.getX(), rodVar.getY());
                textSelectionHelper.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        jw9 jw9Var = this.r;
        Layout layout = jw9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new s1a(layout, jw9Var.getPaddingLeft() + jw9Var.getLeft(), jw9Var.getPaddingTop() + jw9Var.getTop(), (byte) 0));
    }

    public jn0 getRow() {
        return this.a;
    }

    public final void h() {
        jn0 jn0Var;
        t1a t1aVar = this.s;
        if (t1aVar == null || (jn0Var = this.a) == null) {
            return;
        }
        long j = jn0Var.t;
        TL_iv.RichText f = s2a.f(this.r.getText());
        HashMap hashMap = ((by9) t1aVar).a.x3;
        if (f == null || (f instanceof TL_iv.textEmpty)) {
            hashMap.remove(Long.valueOf(j));
        } else {
            hashMap.put(Long.valueOf(j), f);
        }
    }

    @Override // ypd
    public final void updateColors() {
        jw9 jw9Var = this.r;
        jw9Var.updateColors();
        int i = fqd.xi;
        bqd bqdVar = this.n;
        jw9Var.setTextColor(fqd.u0(i, bqdVar));
        jw9Var.setHintTextColor(fqd.q1(0.5f, fqd.u0(i, bqdVar)));
    }
}
