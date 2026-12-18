// default package

import org.telegram.messenger.support.SparseLongArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h41 extends d41 implements r18 {
    public final e41 d;
    public SparseLongArray e;
    public final e f;
    public final int h;
    public w41 n;

    public h41(int i, e eVar) {
        super(eVar.getContext(), eVar.getResourceProvider());
        this.f = eVar;
        this.h = i;
        this.b.setLayoutParams(zdf.i(-2.0f, -2.0f, 8388659, 56.0f, 6.0f, 8.0f, 0.0f));
        this.a.setLayoutParams(zdf.h(56.0f, 48.0f, 8388659));
        e41 e41Var = new e41(this, eVar, getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider());
        this.d = e41Var;
        e41Var.setPadding(cm.M(4.0f), cm.M(24.0f), cm.M(4.0f), cm.M(0.0f));
        this.d.setDelegate(new g41(this));
        this.d.setTop(true);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        this.d.setVisibility(0);
        this.d.setBubbleOffset(-cm.M(80.0f));
        this.d.setHint(on6.M0(2131745479, null));
        addView(this.d, zdf.d(-2, 92.5f, 1, 0.0f, 36.0f, 0.0f, 0.0f));
        this.d.m(null, null, true);
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n3) {
            this.e = (SparseLongArray) objArr[0];
        }
    }

    @Override // a41
    public int getMeasuredBackgroundHeight() {
        return cm.M(30.0f) + this.b.getMeasuredHeight();
    }

    public final void j() {
        if (this.d.getReactionsWindow() != null) {
            this.d.b();
            if (this.d.getReactionsWindow().a != null) {
                this.d.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(ztc.w0).b(this, v18.n3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(ztc.w0).n(this, v18.n3);
    }

    public void setBulletin(w41 w41Var) {
        this.n = w41Var;
    }
}
