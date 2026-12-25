package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        wx1 wx1Var = chatActivityEnterView.H3;
        tt1 tt1Var = wx1Var != null ? wx1Var.E0 : null;
        if (tt1Var == null || tt1Var.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(tt1Var.getX(), tt1Var.getY());
        tt1Var.draw(canvas);
        canvas.restore();
    }

    public final void b() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        tz1 tz1Var = chatActivityEnterView.U0;
        if (tz1Var != null) {
            tz1Var.invalidate();
        }
        chatActivityEnterView.G2(chatActivityEnterView.t7);
        st3 st3Var = chatActivityEnterView.m1;
        boolean z = st3Var != null && st3Var.q();
        u02 u02Var = chatActivityEnterView.I0;
        Editable text = u02Var == null ? null : u02Var.getText();
        u02 u02Var2 = chatActivityEnterView.I0;
        chatActivityEnterView.q2((u02Var2 == null || u02Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        chatActivityEnterView.y6 = z;
        wx1 wx1Var = chatActivityEnterView.H3;
        if (wx1Var != null) {
            wx1Var.sd();
            cyb cybVar = wx1Var.w1;
            if (cybVar != null) {
                cybVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        tz1 tz1Var = chatActivityEnterView.U0;
        SparseArray sparseArray = chatActivityEnterView.F1;
        int i2 = d7c.Fl;
        float f2 = ChatActivityEnterView.s9;
        int M0 = chatActivityEnterView.M0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.E1 != 0) {
                chatActivityEnterView.E1 = 0;
                tz1Var.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f3 = mr2.f(Math.min(1.0f, f), M0, i | (-16777216)) & (-117901064);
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
        tz1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            u02 u02Var = chatActivityEnterView.I0;
            if (u02Var != null) {
                u02Var.r(null);
            }
            chatActivityEnterView.c2(null, true);
            return;
        }
        chatActivityEnterView.c2("", true);
        u02 u02Var2 = chatActivityEnterView.I0;
        if (u02Var2 != null) {
            u02Var2.r(str);
        }
    }

    public final void e(float f) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.B1 = f;
        if (f >= 1.0f || f <= 0.0f) {
            Editable text = chatActivityEnterView.I0.getText();
            chatActivityEnterView.j2((chatActivityEnterView.I0.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        }
        chatActivityEnterView.E2();
        r7c r7cVar = chatActivityEnterView.h2;
        if (r7cVar != null) {
            r7cVar.invalidate();
        }
        vz1 vz1Var = chatActivityEnterView.j2;
        if (vz1Var != null) {
            vz1Var.invalidate();
        }
        chatActivityEnterView.s2.setAlpha((1.0f - f) * chatActivityEnterView.C1);
    }
}
