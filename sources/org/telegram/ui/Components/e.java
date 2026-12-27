package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        qx1 qx1Var = chatActivityEnterView.H3;
        ot1 ot1Var = qx1Var != null ? qx1Var.E0 : null;
        if (ot1Var == null || ot1Var.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(ot1Var.getX(), ot1Var.getY());
        ot1Var.draw(canvas);
        canvas.restore();
    }

    public final void b() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        nz1 nz1Var = chatActivityEnterView.U0;
        if (nz1Var != null) {
            nz1Var.invalidate();
        }
        chatActivityEnterView.G2(chatActivityEnterView.t7);
        mt3 mt3Var = chatActivityEnterView.m1;
        boolean z = mt3Var != null && mt3Var.q();
        o02 o02Var = chatActivityEnterView.I0;
        Editable text = o02Var == null ? null : o02Var.getText();
        o02 o02Var2 = chatActivityEnterView.I0;
        chatActivityEnterView.q2((o02Var2 == null || o02Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        chatActivityEnterView.y6 = z;
        qx1 qx1Var = chatActivityEnterView.H3;
        if (qx1Var != null) {
            qx1Var.wd();
            vxb vxbVar = qx1Var.w1;
            if (vxbVar != null) {
                vxbVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        nz1 nz1Var = chatActivityEnterView.U0;
        SparseArray sparseArray = chatActivityEnterView.F1;
        int i2 = fqd.Fl;
        float f2 = ChatActivityEnterView.s9;
        int M0 = chatActivityEnterView.M0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.E1 != 0) {
                chatActivityEnterView.E1 = 0;
                nz1Var.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f3 = fr2.f(Math.min(1.0f, f), M0, i | (-16777216)) & (-117901064);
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
        nz1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            o02 o02Var = chatActivityEnterView.I0;
            if (o02Var != null) {
                o02Var.r(null);
            }
            chatActivityEnterView.c2(null, true);
            return;
        }
        chatActivityEnterView.c2("", true);
        o02 o02Var2 = chatActivityEnterView.I0;
        if (o02Var2 != null) {
            o02Var2.r(str);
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
        tqd tqdVar = chatActivityEnterView.h2;
        if (tqdVar != null) {
            tqdVar.invalidate();
        }
        pz1 pz1Var = chatActivityEnterView.j2;
        if (pz1Var != null) {
            pz1Var.invalidate();
        }
        chatActivityEnterView.s2.setAlpha((1.0f - f) * chatActivityEnterView.C1);
    }
}
