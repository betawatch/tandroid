// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class ds0 extends bd9 {
    public final Context c;
    public zcb e;
    public ds0 f;
    public os2 h;
    public boolean r;
    public final /* synthetic */ es0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public ds0(es0 es0Var, Context context) {
        this.s = es0Var;
        this.c = context;
        M();
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override // bd9
    public final String F(int i) {
        e97 e97Var;
        TL_stories.StoryItem storyItem;
        zcb zcbVar = this.e;
        if (zcbVar == null || i < 0 || i >= zcbVar.i.size() || (e97Var = (e97) this.e.i.get(i)) == null || (storyItem = e97Var.l) == null) {
            return null;
        }
        return ag6.e0(storyItem.date, true);
    }

    @Override // bd9
    public final void G(td9 td9Var, float f, int[] iArr) {
        int measuredHeight = td9Var.getChildAt(0).getMeasuredHeight();
        ds0 ds0Var = this.f;
        es0 es0Var = this.s;
        int i = this == ds0Var ? es0Var.e : es0Var.d;
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = td9Var.getMeasuredHeight() - td9Var.getPaddingTop();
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
        TLRPC.User X1;
        zma zmaVar = this.s.a0;
        return this.e != null && (X1 = kh7.s1(zmaVar.b).X1(Long.valueOf(zmaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            es0 es0Var = this.s;
            if ((!es0Var.J || (es0Var.I && b() > 1)) && b() > 0) {
                if (b() < 5) {
                    max = Math.max(1, b());
                    es0Var.d = max;
                    es0Var.I = max == 1;
                } else if (es0Var.I || (max = es0Var.d) == 1) {
                    es0Var.I = false;
                    max = Math.max(2, tla.p1);
                    es0Var.d = max;
                }
                es0Var.h.x1(max);
                es0Var.J = true;
            }
        }
    }

    @Override // yd9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // yd9
    public final int d(int i) {
        return 19;
    }

    @Override // yd9
    public final int e() {
        return b();
    }

    @Override // yd9
    public void f() {
        zcb zcbVar = this.e;
        boolean A = xq8.A(zcbVar);
        es0 es0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = kh7.s1(this.e.c).O1().E(es0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    ldb ldbVar = (ldb) E.get(i);
                    lfb lfbVar = ldbVar.c;
                    if (lfbVar != null && !lfbVar.g && TextUtils.equals(lfbVar.K0, zcbVar.E)) {
                        arrayList.add(ldbVar);
                    }
                }
            }
        }
        super.f();
        ds0 ds0Var = this.f;
        if (ds0Var != null) {
            ds0Var.f();
        }
        if (this != es0Var.x) {
            M();
            es0Var.c();
        }
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        if (this.e != null) {
            View view = ue9Var.a;
            if (view instanceof fqa) {
                fqa fqaVar = (fqa) view;
                fqaVar.e0 = true;
                es0 es0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        fqaVar.g0 = false;
                        fqaVar.k(this == this.f ? es0Var.e : es0Var.d, null, false);
                        fqaVar.e0 = true;
                        return;
                    }
                    e97 e97Var = (e97) this.e.i.get(size);
                    fqaVar.g0 = e97Var != null && this.e.m(e97Var.f1());
                    fqaVar.setReorder(true);
                    fqaVar.k(this == this.f ? es0Var.e : es0Var.d, e97Var, false);
                    zma zmaVar = es0Var.a0;
                    if (!zmaVar.H.F1 || e97Var == null) {
                        fqaVar.i(false, false);
                        return;
                    } else {
                        fqaVar.i(zmaVar.c(e97Var), true);
                        return;
                    }
                }
                ldb ldbVar = (ldb) arrayList.get(i);
                fqaVar.g0 = false;
                e97 e97Var2 = ldbVar.L;
                if (e97Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = ldbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = ldbVar.f;
                    cs0 cs0Var = new cs0(this.e.c, tL_storyItem);
                    ldbVar.L = cs0Var;
                    cs0Var.m = ldbVar;
                    e97Var2 = cs0Var;
                }
                fqaVar.k(this == this.f ? es0Var.e : es0Var.d, e97Var2, false);
                fqaVar.e0 = true;
                fqaVar.setReorder(false);
                fqaVar.i(false, false);
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        zma zmaVar = this.s.a0;
        if (this.h == null) {
            this.h = new os2(viewGroup.getContext(), zmaVar.c);
        }
        fqa fqaVar = new fqa(this.c, this.h, zmaVar.b);
        fqaVar.x0 = true;
        fqaVar.setGradientView(null);
        fqaVar.e0 = true;
        return new dd9(fqaVar);
    }

    @Override // bd9
    public final void I() {
    }
}
