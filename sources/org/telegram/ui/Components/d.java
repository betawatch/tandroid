package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
        ov1 ov1Var = chatActivityEnterView.E3;
        jr1 jr1Var = ov1Var != null ? ov1Var.A0 : null;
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
        ix1 ix1Var = chatActivityEnterView.R0;
        if (ix1Var != null) {
            ix1Var.invalidate();
        }
        chatActivityEnterView.A2(chatActivityEnterView.l7);
        ho3 ho3Var = chatActivityEnterView.j1;
        boolean z = ho3Var != null && ho3Var.q();
        iy1 iy1Var = chatActivityEnterView.F0;
        Editable text = iy1Var == null ? null : iy1Var.getText();
        iy1 iy1Var2 = chatActivityEnterView.F0;
        chatActivityEnterView.l2((iy1Var2 == null || iy1Var2.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        chatActivityEnterView.w6 = z;
        ov1 ov1Var = chatActivityEnterView.E3;
        if (ov1Var != null) {
            ov1Var.cd();
            dkb dkbVar = ov1Var.s1;
            if (dkbVar != null) {
                dkbVar.e();
            }
        }
    }

    public final void c(float f, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ix1 ix1Var = chatActivityEnterView.R0;
        SparseArray sparseArray = chatActivityEnterView.C1;
        int i2 = etb.Nl;
        int i3 = ChatActivityEnterView.X7;
        int J0 = chatActivityEnterView.J0(i2);
        if (f <= 0.004f) {
            if (chatActivityEnterView.B1 != 0) {
                chatActivityEnterView.B1 = 0;
                ix1Var.setColorFilter(new PorterDuffColorFilter(J0, PorterDuff.Mode.SRC_IN));
                return;
            }
            return;
        }
        int f2 = yn2.f(Math.min(1.0f, f), J0, i | (-16777216)) & (-117901064);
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
        ix1Var.setColorFilter(colorFilter);
    }

    public final void d(String str) {
        px pxVar;
        ChatActivityEnterView chatActivityEnterView = this.a;
        iy1 iy1Var = chatActivityEnterView.F0;
        if (iy1Var != null && (pxVar = iy1Var.n1) != null) {
            pxVar.i(null, true);
        }
        chatActivityEnterView.W1(str, true);
    }

    public final void e(float f) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.y1 = f;
        if (f >= 1.0f || f <= 0.0f) {
            Editable text = chatActivityEnterView.F0.getText();
            chatActivityEnterView.e2((chatActivityEnterView.F0.getLineCount() <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        }
        chatActivityEnterView.y2();
        stb stbVar = chatActivityEnterView.e2;
        if (stbVar != null) {
            stbVar.invalidate();
        }
        kx1 kx1Var = chatActivityEnterView.g2;
        if (kx1Var != null) {
            kx1Var.invalidate();
        }
        chatActivityEnterView.p2.setAlpha((1.0f - f) * chatActivityEnterView.z1);
    }
}
