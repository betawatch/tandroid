package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        ku1 ku1Var = chatActivityEnterView.H3;
        cr1 cr1Var = ku1Var != null ? ku1Var.E0 : null;
        if (cr1Var == null || cr1Var.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(cr1Var.getX(), cr1Var.getY());
        cr1Var.draw(canvas);
        canvas.restore();
    }

    public final void b() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        hw1 hw1Var = chatActivityEnterView.U0;
        if (hw1Var != null) {
            hw1Var.invalidate();
        }
        chatActivityEnterView.H2(chatActivityEnterView.t7);
        on3 on3Var = chatActivityEnterView.m1;
        boolean z = on3Var != null && on3Var.q();
        hx1 hx1Var = chatActivityEnterView.I0;
        Editable text = hx1Var == null ? null : hx1Var.getText();
        hx1 hx1Var2 = chatActivityEnterView.I0;
        chatActivityEnterView.r2((hx1Var2 == null || hx1Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        chatActivityEnterView.y6 = z;
        ku1 ku1Var = chatActivityEnterView.H3;
        if (ku1Var != null) {
            ku1Var.yd();
            tcb tcbVar = ku1Var.w1;
            if (tcbVar != null) {
                tcbVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        hw1 hw1Var = chatActivityEnterView.U0;
        SparseArray sparseArray = chatActivityEnterView.F1;
        int i2 = eve.Fl;
        float f2 = ChatActivityEnterView.s9;
        int M0 = chatActivityEnterView.M0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.E1 != 0) {
                chatActivityEnterView.E1 = 0;
                hw1Var.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f3 = im2.f(Math.min(1.0f, f), M0, i | (-16777216)) & (-117901064);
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
        hw1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            hx1 hx1Var = chatActivityEnterView.I0;
            if (hx1Var != null) {
                hx1Var.r(null);
            }
            chatActivityEnterView.d2(null, true);
            return;
        }
        chatActivityEnterView.d2("", true);
        hx1 hx1Var2 = chatActivityEnterView.I0;
        if (hx1Var2 != null) {
            hx1Var2.r(str);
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
        rve rveVar = chatActivityEnterView.h2;
        if (rveVar != null) {
            rveVar.invalidate();
        }
        jw1 jw1Var = chatActivityEnterView.j2;
        if (jw1Var != null) {
            jw1Var.invalidate();
        }
        chatActivityEnterView.s2.setAlpha((1.0f - f) * chatActivityEnterView.C1);
    }
}
