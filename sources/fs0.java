// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class fs0 extends c99 {
    public final Context c;
    public m8b e;
    public fs0 f;
    public je4 h;
    public boolean r;
    public final /* synthetic */ gs0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public fs0(gs0 gs0Var, Context context) {
        this.s = gs0Var;
        this.c = context;
        M();
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override // c99
    public final String F(int i) {
        s67 s67Var;
        TL_stories.StoryItem storyItem;
        m8b m8bVar = this.e;
        if (m8bVar == null || i < 0 || i >= m8bVar.i.size() || (s67Var = (s67) this.e.i.get(i)) == null || (storyItem = s67Var.l) == null) {
            return null;
        }
        return nd6.e0(storyItem.date, true);
    }

    @Override // c99
    public final void G(u99 u99Var, float f, int[] iArr) {
        int measuredHeight = u99Var.getChildAt(0).getMeasuredHeight();
        fs0 fs0Var = this.f;
        gs0 gs0Var = this.s;
        int i = this == fs0Var ? gs0Var.e : gs0Var.d;
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = u99Var.getMeasuredHeight() - u99Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    public final boolean L(int i) {
        TLRPC.User Y1;
        wia wiaVar = this.s.a0;
        return this.e != null && (Y1 = ye7.t1(wiaVar.b).Y1(Long.valueOf(wiaVar.d))) != null && Y1.bot && Y1.bot_has_main_app && Y1.bot_can_edit;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            gs0 gs0Var = this.s;
            if ((!gs0Var.J || (gs0Var.I && b() > 1)) && b() > 0) {
                if (b() < 5) {
                    max = Math.max(1, b());
                    gs0Var.d = max;
                    gs0Var.I = max == 1;
                } else if (gs0Var.I || (max = gs0Var.d) == 1) {
                    gs0Var.I = false;
                    max = Math.max(2, rha.q1);
                    gs0Var.d = max;
                }
                gs0Var.h.x1(max);
                gs0Var.J = true;
            }
        }
    }

    @Override // aa9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // aa9
    public final int d(int i) {
        return 19;
    }

    @Override // aa9
    public final int e() {
        return b();
    }

    @Override // aa9
    public void f() {
        m8b m8bVar = this.e;
        boolean A = um8.A(m8bVar);
        gs0 gs0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = ye7.t1(this.e.c).P1().E(gs0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    y8b y8bVar = (y8b) E.get(i);
                    zab zabVar = y8bVar.c;
                    if (zabVar != null && !zabVar.g && TextUtils.equals(zabVar.K0, m8bVar.E)) {
                        arrayList.add(y8bVar);
                    }
                }
            }
        }
        super.f();
        fs0 fs0Var = this.f;
        if (fs0Var != null) {
            fs0Var.f();
        }
        if (this != gs0Var.x) {
            M();
            gs0Var.c();
        }
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        if (this.e != null) {
            View view = xa9Var.a;
            if (view instanceof dma) {
                dma dmaVar = (dma) view;
                dmaVar.e0 = true;
                gs0 gs0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        dmaVar.g0 = false;
                        dmaVar.k(this == this.f ? gs0Var.e : gs0Var.d, null, false);
                        dmaVar.e0 = true;
                        return;
                    }
                    s67 s67Var = (s67) this.e.i.get(size);
                    dmaVar.g0 = s67Var != null && this.e.m(s67Var.e1());
                    dmaVar.setReorder(true);
                    dmaVar.k(this == this.f ? gs0Var.e : gs0Var.d, s67Var, false);
                    wia wiaVar = gs0Var.a0;
                    if (!wiaVar.H.F1 || s67Var == null) {
                        dmaVar.i(false, false);
                        return;
                    } else {
                        dmaVar.i(wiaVar.c(s67Var), true);
                        return;
                    }
                }
                y8b y8bVar = (y8b) arrayList.get(i);
                dmaVar.g0 = false;
                s67 s67Var2 = y8bVar.L;
                if (s67Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = y8bVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = y8bVar.f;
                    es0 es0Var = new es0(this.e.c, tL_storyItem);
                    y8bVar.L = es0Var;
                    es0Var.m = y8bVar;
                    s67Var2 = es0Var;
                }
                dmaVar.k(this == this.f ? gs0Var.e : gs0Var.d, s67Var2, false);
                dmaVar.e0 = true;
                dmaVar.setReorder(false);
                dmaVar.i(false, false);
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        wia wiaVar = this.s.a0;
        if (this.h == null) {
            this.h = new je4(viewGroup.getContext(), wiaVar.c);
        }
        dma dmaVar = new dma(this.c, this.h, wiaVar.b);
        dmaVar.x0 = true;
        dmaVar.setGradientView(null);
        dmaVar.e0 = true;
        return new e99(dmaVar);
    }

    @Override // c99
    public final void I() {
    }
}
