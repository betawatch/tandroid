// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rj8 extends pj8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public rj8(String str) {
        long j;
        this.b = str;
        this.c = null;
        File file = new File(str);
        try {
            j = file.length();
        } catch (Throwable unused) {
            j = 0;
        }
        this.e = j;
        String name = file.getName();
        this.d = name;
        String[] split = name.split("\\.");
        String str2 = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str2;
        int p1 = pm.p1(name, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (TextUtils.isEmpty(str2)) {
            this.n = null;
            return;
        }
        TextPaint textPaint = new TextPaint(1);
        s98.n(textPaint, pm.M(13.0f));
        textPaint.setColor(eve.v0(null, eve.kj, false));
        this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, pm.M(34.0f), TextUtils.TruncateAt.END), textPaint, pm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public static qj8 d(View view, String str, String str2, dsb dsbVar, n57 n57Var) {
        qj8 qj8Var = new qj8();
        qj8Var.a.setColor(eve.v0(null, eve.A6, false));
        qj8Var.b.setColor(eve.v0(null, eve.s6, false));
        qj8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        qj8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(21.0f));
        qj8Var.c.f(eve.Te, eve.Ue, eve.fd, eve.gd);
        if (n57.X3(dsbVar)) {
            if (n57.k3(dsbVar)) {
                qnc y = sc4.y(dsbVar.thumbs, pm.M(22.0f), true, null, false);
                qj8Var.c.h(sc4.y(dsbVar.thumbs, pm.M(44.0f), true, y, true), y, dsbVar, n57Var);
            } else {
                String u0 = n57.u0(dsbVar, true);
                boolean isEmpty = TextUtils.isEmpty(u0);
                RadialProgress2 radialProgress22 = qj8Var.c;
                if (isEmpty) {
                    radialProgress22.g(null, null, null);
                } else {
                    radialProgress22.i(u0);
                }
            }
            qj8Var.c.setIcon(0, false, false);
        } else {
            qj8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        qj8Var.e = str;
        qj8Var.f = str2;
        qj8Var.m = -1;
        qj8Var.g = null;
        qj8Var.h = null;
        qj8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new ie(qj8Var, (byte) 14));
        return qj8Var;
    }

    @Override // pj8
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - pm.M(34.0f)) / 2.0f, pm.M(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public rj8(Uri uri) {
        this.b = null;
        this.c = uri;
        String w = MediaController.w(uri);
        this.d = w;
        String[] split = w.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int p1 = pm.p1(w, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            s98.n(textPaint, pm.M(13.0f));
            textPaint.setColor(eve.v0(null, eve.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, pm.M(34.0f), TextUtils.TruncateAt.END), textPaint, pm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
