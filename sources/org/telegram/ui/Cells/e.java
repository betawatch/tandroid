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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e extends z79 {
    public final Context c;
    public final /* synthetic */ f d;

    public e(f fVar, Context context) {
        this.d = fVar;
        this.c = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    @Override // d89
    public final int b() {
        f fVar = this.d;
        int size = fVar.o3.size() + fVar.p3.size();
        fVar.r3 = size;
        return size;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        int i2;
        dve dveVar;
        i1d i1dVar;
        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) z89Var.a;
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
        dve dveVar2 = (dve) arrayList.get(i2);
        boolean z = i == b() - 1;
        boolean z2 = i == 0;
        HashMap hashMap = themesHorizontalListCell$InnerThemeView.e0.k3;
        themesHorizontalListCell$InnerThemeView.b = dveVar2;
        themesHorizontalListCell$InnerThemeView.s = z2;
        themesHorizontalListCell$InnerThemeView.r = z;
        themesHorizontalListCell$InnerThemeView.J = dveVar2.c0;
        RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) radioButton.getLayoutParams();
        layoutParams.leftMargin = pm.M(themesHorizontalListCell$InnerThemeView.s ? 49.0f : 27.0f);
        radioButton.setLayoutParams(layoutParams);
        themesHorizontalListCell$InnerThemeView.w = 0.0f;
        dve dveVar3 = themesHorizontalListCell$InnerThemeView.b;
        if (dveVar3.b != null && !dveVar3.X) {
            dveVar3.U = eve.D0(eve.la);
            themesHorizontalListCell$InnerThemeView.b.V = eve.D0(eve.lb);
            boolean exists = new File(themesHorizontalListCell$InnerThemeView.b.b).exists();
            if ((!exists || !themesHorizontalListCell$InnerThemeView.c() || !exists) && (i1dVar = (dveVar = themesHorizontalListCell$InnerThemeView.b).J) != null) {
                if (i1dVar.document != null) {
                    dveVar.Y = false;
                    themesHorizontalListCell$InnerThemeView.w = 1.0f;
                    Drawable mutate = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(R.drawable.msg_theme).mutate();
                    themesHorizontalListCell$InnerThemeView.a0 = mutate;
                    int v0 = eve.v0(null, eve.y6, false);
                    themesHorizontalListCell$InnerThemeView.b0 = v0;
                    eve.B1(v0, mutate);
                    if (!exists) {
                        String t = sc4.t(null, themesHorizontalListCell$InnerThemeView.b.J.document);
                        if (!hashMap.containsKey(t)) {
                            hashMap.put(t, themesHorizontalListCell$InnerThemeView.b);
                            sc4 I = sc4.I(themesHorizontalListCell$InnerThemeView.b.I);
                            i1d i1dVar2 = themesHorizontalListCell$InnerThemeView.b.J;
                            I.a0(i1dVar2.document, i1dVar2, 1, 1);
                        }
                    }
                } else {
                    Drawable mutate2 = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(R.drawable.preview_custom).mutate();
                    themesHorizontalListCell$InnerThemeView.a0 = mutate2;
                    int v02 = eve.v0(null, eve.y6, false);
                    themesHorizontalListCell$InnerThemeView.b0 = v02;
                    eve.B1(v02, mutate2);
                }
            }
        }
        themesHorizontalListCell$InnerThemeView.a();
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        return new k79(new ThemesHorizontalListCell$InnerThemeView(this.d, this.c));
    }
}
