package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d {
    public final /* synthetic */ ChatActivityEnterView a;

    public d(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final void a(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        Drawable backgroundImage = chatActivityEnterView.b2.getBackgroundImage();
        if (backgroundImage != null) {
            backgroundImage.draw(canvas);
        }
        gw1 gw1Var = chatActivityEnterView.E3;
        cs1 cs1Var = gw1Var != null ? gw1Var.A0 : null;
        if (cs1Var == null || cs1Var.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(cs1Var.getX(), cs1Var.getY());
        cs1Var.draw(canvas);
        canvas.restore();
    }

    public final void b() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ay1 ay1Var = chatActivityEnterView.R0;
        if (ay1Var != null) {
            ay1Var.invalidate();
        }
        chatActivityEnterView.x2(chatActivityEnterView.k7);
        ip3 ip3Var = chatActivityEnterView.j1;
        boolean z = ip3Var != null && ip3Var.q();
        az1 az1Var = chatActivityEnterView.F0;
        Editable text = az1Var == null ? null : az1Var.getText();
        az1 az1Var2 = chatActivityEnterView.F0;
        chatActivityEnterView.j2((az1Var2 == null || az1Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        chatActivityEnterView.v6 = z;
        gw1 gw1Var = chatActivityEnterView.E3;
        if (gw1Var != null) {
            gw1Var.fd();
            rmb rmbVar = gw1Var.s1;
            if (rmbVar != null) {
                rmbVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ay1 ay1Var = chatActivityEnterView.R0;
        SparseArray sparseArray = chatActivityEnterView.C1;
        int i2 = svb.Ll;
        int i3 = ChatActivityEnterView.W7;
        int I0 = chatActivityEnterView.I0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.B1 != 0) {
                chatActivityEnterView.B1 = 0;
                ay1Var.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f2 = qo2.f(Math.min(1.0f, f), I0, i | (-16777216)) & (-117901064);
        if (f2 == chatActivityEnterView.B1) {
            return;
        }
        chatActivityEnterView.B1 = f2;
        ColorFilter colorFilter = (ColorFilter) sparseArray.get(f2);
        if (colorFilter == null) {
            colorFilter = new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN);
            if (sparseArray.size() > 512) {
                sparseArray.clear();
            }
            sparseArray.put(f2, colorFilter);
        }
        ay1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (str == null) {
            az1 az1Var = chatActivityEnterView.F0;
            if (az1Var != null) {
                az1Var.r(null);
            }
            chatActivityEnterView.V1(null, true);
            return;
        }
        chatActivityEnterView.V1("", true);
        az1 az1Var2 = chatActivityEnterView.F0;
        if (az1Var2 != null) {
            az1Var2.r(str);
        }
    }

    public final void e(float f) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.y1 = f;
        if (f >= 1.0f || f <= 0.0f) {
            Editable text = chatActivityEnterView.F0.getText();
            chatActivityEnterView.c2((chatActivityEnterView.F0.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        }
        chatActivityEnterView.v2();
        gwb gwbVar = chatActivityEnterView.e2;
        if (gwbVar != null) {
            gwbVar.invalidate();
        }
        cy1 cy1Var = chatActivityEnterView.g2;
        if (cy1Var != null) {
            cy1Var.invalidate();
        }
        chatActivityEnterView.p2.setAlpha((1.0f - f) * chatActivityEnterView.z1);
    }
}
