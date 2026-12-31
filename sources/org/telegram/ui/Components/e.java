package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e {
    public final /* synthetic */ ChatActivityEnterView a;

    public e(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        Drawable backgroundImage = chatActivityEnterView.e2.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.draw(canvas);
        }
        wu1 wu1Var = chatActivityEnterView.H3;
        jr1 jr1Var = wu1Var != null ? wu1Var.E0 : null;
        if (jr1Var == null || jr1Var.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(jr1Var.getX(), jr1Var.getY());
        jr1Var.draw(canvas);
        canvas.restore();
    }

    public final void b() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        tw1 tw1Var = chatActivityEnterView.U0;
        if (tw1Var != null) {
            tw1Var.invalidate();
        }
        chatActivityEnterView.H2(chatActivityEnterView.t7);
        xo3 xo3Var = chatActivityEnterView.m1;
        boolean z = xo3Var != null && xo3Var.q();
        ux1 ux1Var = chatActivityEnterView.I0;
        Editable text = ux1Var == null ? null : ux1Var.getText();
        ux1 ux1Var2 = chatActivityEnterView.I0;
        chatActivityEnterView.r2((ux1Var2 == null || ux1Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        chatActivityEnterView.y6 = z;
        wu1 wu1Var = chatActivityEnterView.H3;
        if (wu1Var != null) {
            wu1Var.yd();
            bib bibVar = wu1Var.w1;
            if (bibVar != null) {
                bibVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        tw1 tw1Var = chatActivityEnterView.U0;
        SparseArray sparseArray = chatActivityEnterView.F1;
        int i2 = ave.Fl;
        float f2 = ChatActivityEnterView.s9;
        int M0 = chatActivityEnterView.M0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.E1 != 0) {
                chatActivityEnterView.E1 = 0;
                tw1Var.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f3 = en2.f(Math.min(1.0f, f), M0, i | (-16777216)) & (-117901064);
        if (f3 == chatActivityEnterView.E1) {
            return;
        }
        chatActivityEnterView.E1 = f3;
        ColorFilter colorFilter = (ColorFilter) sparseArray.get(f3);
        if (colorFilter == null) {
            colorFilter = new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN);
            if (sparseArray.size() > 512) {
                sparseArray.clear();
            }
            sparseArray.put(f3, colorFilter);
        }
        tw1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            ux1 ux1Var = chatActivityEnterView.I0;
            if (ux1Var != null) {
                ux1Var.r(null);
            }
            chatActivityEnterView.d2(null, true);
            return;
        }
        chatActivityEnterView.d2("", true);
        ux1 ux1Var2 = chatActivityEnterView.I0;
        if (ux1Var2 != null) {
            ux1Var2.r(str);
        }
    }

    public final void e(float f) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.B1 = f;
        if (f >= 1.0f || f <= 0.0f) {
            Editable text = chatActivityEnterView.I0.getText();
            chatActivityEnterView.k2((chatActivityEnterView.I0.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        }
        chatActivityEnterView.F2();
        nve nveVar = chatActivityEnterView.h2;
        if (nveVar != null) {
            nveVar.invalidate();
        }
        vw1 vw1Var = chatActivityEnterView.j2;
        if (vw1Var != null) {
            vw1Var.invalidate();
        }
        chatActivityEnterView.s2.setAlpha((1.0f - f) * chatActivityEnterView.C1);
    }
}
