// default package

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sab extends xe9 {
    public int c;
    public final /* synthetic */ abb d;

    public sab(abb abbVar) {
        this.d = abbVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 1;
    }

    @Override // df9
    public final int b() {
        abb abbVar = this.d;
        xab[] xabVarArr = abbVar.h3;
        int length = (xabVarArr == null ? 0 : xabVarArr.length) + 1;
        if (length != this.c) {
            ly8 ly8Var = abbVar.u3;
            if (ly8Var != null) {
                ly8Var.requestLayout();
            }
            this.c = length;
        }
        return length;
    }

    @Override // df9
    public final int d(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        abb abbVar;
        xab[] xabVarArr;
        if (zf9Var.f != 1 || (xabVarArr = (abbVar = this.d).h3) == null) {
            return;
        }
        int i2 = i - 1;
        xab xabVar = xabVarArr[i2];
        final wab wabVar = (wab) zf9Var.a;
        boolean z = abbVar.v3 == i2;
        wabVar.getClass();
        if (!TextUtils.isEmpty(xabVar.d)) {
            wabVar.setContentDescription(xabVar.d);
        } else if (TextUtils.isEmpty(xabVar.a)) {
            wabVar.setContentDescription(null);
        } else {
            wabVar.setContentDescription(xabVar.a);
        }
        ValueAnimator valueAnimator = wabVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            wabVar.H = null;
        }
        wabVar.setImageResource(0);
        wabVar.a();
        final boolean I1 = wabVar.I.I1();
        wabVar.x = false;
        wabVar.E = 1.0f;
        pm.g(djc.t0).b(xabVar.c, new mm() { // from class: uab
            @Override // mm
            public final void a(TLRPC.Document document) {
                boolean z2 = !I1;
                wab wabVar2 = wab.this;
                wabVar2.setOnlyLastFrame(z2);
                wabVar2.g(24, 24, document);
                wabVar2.d();
            }
        });
        am.g3(new lab((Object) wabVar, (byte) 2), 60L);
        wabVar.l(z, false);
        wabVar.setAlpha(abbVar.x3);
        wabVar.setScaleX(abbVar.x3);
        wabVar.setScaleY(abbVar.x3);
        wabVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        wab wabVar;
        abb abbVar = this.d;
        if (i == 0) {
            ly8 ly8Var = new ly8((byte) 11, abbVar.getContext(), this);
            abbVar.u3 = ly8Var;
            wabVar = ly8Var;
        } else {
            wabVar = new wab(abbVar, abbVar.getContext());
        }
        return new ie9(wabVar);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        if (zf9Var.f == 1) {
            wab wabVar = (wab) zf9Var.a;
            wabVar.l(this.d.v3 == zf9Var.b() - 1, false);
            wabVar.j();
        }
    }
}
