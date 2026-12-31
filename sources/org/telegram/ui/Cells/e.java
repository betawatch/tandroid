package org.telegram.ui.Cells;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e extends qb9 {
    public final Context c;
    public final /* synthetic */ f d;

    public e(f fVar, Context context) {
        this.d = fVar;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    @Override // vb9
    public final int b() {
        f fVar = this.d;
        int size = fVar.o3.size() + fVar.p3.size();
        fVar.r3 = size;
        return size;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2;
        zue zueVar;
        c1d c1dVar;
        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) rc9Var.a;
        f fVar = this.d;
        ArrayList arrayList = fVar.p3;
        if (i < arrayList.size()) {
            i2 = i;
        } else {
            ArrayList arrayList2 = fVar.o3;
            int size = i - arrayList.size();
            arrayList = arrayList2;
            i2 = size;
        }
        zue zueVar2 = (zue) arrayList.get(i2);
        boolean z = i == b() - 1;
        boolean z2 = i == 0;
        HashMap hashMap = themesHorizontalListCell$InnerThemeView.e0.k3;
        themesHorizontalListCell$InnerThemeView.b = zueVar2;
        themesHorizontalListCell$InnerThemeView.s = z2;
        themesHorizontalListCell$InnerThemeView.r = z;
        themesHorizontalListCell$InnerThemeView.J = zueVar2.c0;
        RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) radioButton.getLayoutParams();
        layoutParams.leftMargin = pm.M(themesHorizontalListCell$InnerThemeView.s ? 49.0f : 27.0f);
        radioButton.setLayoutParams(layoutParams);
        themesHorizontalListCell$InnerThemeView.w = 0.0f;
        zue zueVar3 = themesHorizontalListCell$InnerThemeView.b;
        if (zueVar3.b != null && !zueVar3.X) {
            zueVar3.U = ave.D0(ave.la);
            themesHorizontalListCell$InnerThemeView.b.V = ave.D0(ave.lb);
            boolean exists = new File(themesHorizontalListCell$InnerThemeView.b.b).exists();
            if ((!exists || !themesHorizontalListCell$InnerThemeView.c() || !exists) && (c1dVar = (zueVar = themesHorizontalListCell$InnerThemeView.b).J) != null) {
                if (c1dVar.document != null) {
                    zueVar.Y = false;
                    themesHorizontalListCell$InnerThemeView.w = 1.0f;
                    Drawable mutate = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(R.drawable.msg_theme).mutate();
                    themesHorizontalListCell$InnerThemeView.a0 = mutate;
                    int v0 = ave.v0(null, ave.y6, false);
                    themesHorizontalListCell$InnerThemeView.b0 = v0;
                    ave.B1(v0, mutate);
                    if (!exists) {
                        String t = le4.t(null, themesHorizontalListCell$InnerThemeView.b.J.document);
                        if (!hashMap.containsKey(t)) {
                            hashMap.put(t, themesHorizontalListCell$InnerThemeView.b);
                            le4 I = le4.I(themesHorizontalListCell$InnerThemeView.b.I);
                            c1d c1dVar2 = themesHorizontalListCell$InnerThemeView.b.J;
                            I.a0(c1dVar2.document, c1dVar2, 1, 1);
                        }
                    }
                } else {
                    Drawable mutate2 = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(R.drawable.preview_custom).mutate();
                    themesHorizontalListCell$InnerThemeView.a0 = mutate2;
                    int v02 = ave.v0(null, ave.y6, false);
                    themesHorizontalListCell$InnerThemeView.b0 = v02;
                    ave.B1(v02, mutate2);
                }
            }
        }
        themesHorizontalListCell$InnerThemeView.a();
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        return new bb9(new ThemesHorizontalListCell$InnerThemeView(this.d, this.c));
    }
}
