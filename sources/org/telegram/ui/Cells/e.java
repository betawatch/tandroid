package org.telegram.ui.Cells;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class e extends dg9 {
    public final Context c;
    public final /* synthetic */ f d;

    public e(f fVar, Context context) {
        this.d = fVar;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override // jg9
    public final int b() {
        f fVar = this.d;
        int size = fVar.m3.size() + fVar.n3.size();
        fVar.p3 = size;
        return size;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2;
        dyb dybVar;
        TLRPC.TL_theme tL_theme;
        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) fh9Var.a;
        f fVar = this.d;
        ArrayList arrayList = fVar.n3;
        if (i < arrayList.size()) {
            i2 = i;
        } else {
            ArrayList arrayList2 = fVar.m3;
            int size = i - arrayList.size();
            arrayList = arrayList2;
            i2 = size;
        }
        dyb dybVar2 = (dyb) arrayList.get(i2);
        boolean z = i == b() - 1;
        boolean z2 = i == 0;
        HashMap hashMap = themesHorizontalListCell$InnerThemeView.b0.i3;
        themesHorizontalListCell$InnerThemeView.b = dybVar2;
        themesHorizontalListCell$InnerThemeView.s = z2;
        themesHorizontalListCell$InnerThemeView.r = z;
        themesHorizontalListCell$InnerThemeView.G = dybVar2.Z;
        RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) radioButton.getLayoutParams();
        layoutParams.leftMargin = bm.M(themesHorizontalListCell$InnerThemeView.s ? 49.0f : 27.0f);
        radioButton.setLayoutParams(layoutParams);
        themesHorizontalListCell$InnerThemeView.w = 0.0f;
        dyb dybVar3 = themesHorizontalListCell$InnerThemeView.b;
        if (dybVar3.b != null && !dybVar3.U) {
            dybVar3.R = eyb.C0(eyb.la);
            themesHorizontalListCell$InnerThemeView.b.S = eyb.C0(eyb.lb);
            boolean exists = new File(themesHorizontalListCell$InnerThemeView.b.b).exists();
            if ((!exists || !themesHorizontalListCell$InnerThemeView.c() || !exists) && (tL_theme = (dybVar = themesHorizontalListCell$InnerThemeView.b).G) != null) {
                if (tL_theme.document != null) {
                    dybVar.V = false;
                    themesHorizontalListCell$InnerThemeView.w = 1.0f;
                    Drawable mutate = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(R.drawable.msg_theme).mutate();
                    themesHorizontalListCell$InnerThemeView.U = mutate;
                    int v0 = eyb.v0(null, eyb.y6, false);
                    themesHorizontalListCell$InnerThemeView.V = v0;
                    eyb.A1(v0, mutate);
                    if (!exists) {
                        String s = xf4.s(null, themesHorizontalListCell$InnerThemeView.b.G.document);
                        if (!hashMap.containsKey(s)) {
                            hashMap.put(s, themesHorizontalListCell$InnerThemeView.b);
                            xf4 H = xf4.H(themesHorizontalListCell$InnerThemeView.b.F);
                            TLRPC.TL_theme tL_theme2 = themesHorizontalListCell$InnerThemeView.b.G;
                            H.Z(tL_theme2.document, tL_theme2, 1, 1);
                        }
                    }
                } else {
                    Drawable mutate2 = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(R.drawable.preview_custom).mutate();
                    themesHorizontalListCell$InnerThemeView.U = mutate2;
                    int v02 = eyb.v0(null, eyb.y6, false);
                    themesHorizontalListCell$InnerThemeView.V = v02;
                    eyb.A1(v02, mutate2);
                }
            }
        }
        themesHorizontalListCell$InnerThemeView.a();
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        return new of9(new ThemesHorizontalListCell$InnerThemeView(this.d, this.c));
    }
}
