// default package

import android.graphics.Point;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class llf implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ mlf c;

    public llf(mlf mlfVar, View view) {
        this.c = mlfVar;
        eoa eoaVar = new eoa((Object) view, (hl4) eoa.p, 0.0f);
        mlfVar.c = eoaVar;
        eoaVar.m.a(1.0f);
        ((eoa) mlfVar.c).m.b(350.0f);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Point point = pm.q;
        boolean z = point.x > point.y;
        Boolean bool = this.a;
        if (bool == null || bool.booleanValue() != z) {
            this.a = Boolean.valueOf(z);
            this.b = true;
        }
        if (i6 == 0 || i6 == i2 || this.b) {
            this.b = false;
            return;
        }
        mlf mlfVar = this.c;
        ((eoa) mlfVar.c).d();
        if (view.getVisibility() != 0) {
            view.setTranslationY(0.0f);
            return;
        }
        ((eoa) mlfVar.c).m.i = 0.0d;
        view.setTranslationY((i6 - i2) + 0.0f);
        ((eoa) mlfVar.c).h();
    }
}
