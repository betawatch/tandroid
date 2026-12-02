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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class e extends lc9 {
    public final Context c;
    public final /* synthetic */ f d;

    public e(f fVar, Context context) {
        this.d = fVar;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // sc9
    public final int b() {
        f fVar = this.d;
        int size = fVar.l3.size() + fVar.m3.size();
        fVar.o3 = size;
        return size;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2;
        wtb wtbVar;
        TLRPC.TL_theme tL_theme;
        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) pd9Var.a;
        f fVar = this.d;
        ArrayList arrayList = fVar.m3;
        if (i < arrayList.size()) {
            i2 = i;
        } else {
            ArrayList arrayList2 = fVar.l3;
            int size = i - arrayList.size();
            arrayList = arrayList2;
            i2 = size;
        }
        wtb wtbVar2 = (wtb) arrayList.get(i2);
        boolean z = i == b() - 1;
        boolean z2 = i == 0;
        HashMap hashMap = themesHorizontalListCell$InnerThemeView.b0.h3;
        themesHorizontalListCell$InnerThemeView.b = wtbVar2;
        themesHorizontalListCell$InnerThemeView.s = z2;
        themesHorizontalListCell$InnerThemeView.r = z;
        themesHorizontalListCell$InnerThemeView.G = wtbVar2.Z;
        RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) radioButton.getLayoutParams();
        layoutParams.leftMargin = ol.M(themesHorizontalListCell$InnerThemeView.s ? 49.0f : 27.0f);
        radioButton.setLayoutParams(layoutParams);
        themesHorizontalListCell$InnerThemeView.w = 0.0f;
        wtb wtbVar3 = themesHorizontalListCell$InnerThemeView.b;
        if (wtbVar3.b != null && !wtbVar3.U) {
            wtbVar3.R = xtb.D0(xtb.ra);
            themesHorizontalListCell$InnerThemeView.b.S = xtb.D0(xtb.rb);
            boolean exists = new File(themesHorizontalListCell$InnerThemeView.b.b).exists();
            if ((!exists || !themesHorizontalListCell$InnerThemeView.c() || !exists) && (tL_theme = (wtbVar = themesHorizontalListCell$InnerThemeView.b).G) != null) {
                if (tL_theme.document != null) {
                    wtbVar.V = false;
                    themesHorizontalListCell$InnerThemeView.w = 1.0f;
                    Drawable mutate = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(R.drawable.msg_theme).mutate();
                    themesHorizontalListCell$InnerThemeView.U = mutate;
                    int w0 = xtb.w0(null, xtb.E6, false);
                    themesHorizontalListCell$InnerThemeView.V = w0;
                    xtb.A1(w0, mutate);
                    if (!exists) {
                        String s = qe4.s(null, themesHorizontalListCell$InnerThemeView.b.G.document);
                        if (!hashMap.containsKey(s)) {
                            hashMap.put(s, themesHorizontalListCell$InnerThemeView.b);
                            qe4 H = qe4.H(themesHorizontalListCell$InnerThemeView.b.F);
                            TLRPC.TL_theme tL_theme2 = themesHorizontalListCell$InnerThemeView.b.G;
                            H.Z(tL_theme2.document, tL_theme2, 1, 1);
                        }
                    }
                } else {
                    Drawable mutate2 = themesHorizontalListCell$InnerThemeView.getResources().getDrawable(R.drawable.preview_custom).mutate();
                    themesHorizontalListCell$InnerThemeView.U = mutate2;
                    int w02 = xtb.w0(null, xtb.E6, false);
                    themesHorizontalListCell$InnerThemeView.V = w02;
                    xtb.A1(w02, mutate2);
                }
            }
        }
        themesHorizontalListCell$InnerThemeView.a();
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new wb9(new ThemesHorizontalListCell$InnerThemeView(this.d, this.c));
    }
}
