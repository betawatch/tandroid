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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rl8 extends ol8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public rl8(String str) {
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
        int m1 = gl.m1(name, false);
        if (m1 != 0) {
            this.h = a.b.getResources().getDrawable(m1);
        } else {
            this.h = null;
        }
        if (TextUtils.isEmpty(str2)) {
            this.n = null;
            return;
        }
        TextPaint textPaint = new TextPaint(1);
        mm9.o(textPaint, gl.M(13.0f));
        textPaint.setColor(ctb.w0(null, ctb.sj, false));
        this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, gl.M(34.0f), TextUtils.TruncateAt.END), textPaint, gl.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public static ql8 d(View view, String str, String str2, TLRPC.Document document, a87 a87Var) {
        ql8 ql8Var = new ql8();
        ql8Var.a.setColor(ctb.w0(null, ctb.G6, false));
        ql8Var.b.setColor(ctb.w0(null, ctb.y6, false));
        ql8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        ql8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(21.0f));
        ql8Var.c.g(ctb.Ze, ctb.af, ctb.ld, ctb.md);
        if (a87.J3(document)) {
            if (a87.W2(document)) {
                TLRPC.PhotoSize x = vd4.x(document.thumbs, gl.M(22.0f), true, null, false);
                ql8Var.c.j(vd4.x(document.thumbs, gl.M(44.0f), true, x, true), x, document, a87Var);
            } else {
                String t0 = a87.t0(document, true);
                boolean isEmpty = TextUtils.isEmpty(t0);
                RadialProgress2 radialProgress22 = ql8Var.c;
                if (isEmpty) {
                    radialProgress22.i(null, null, null);
                } else {
                    radialProgress22.h(t0);
                }
            }
            ql8Var.c.setIcon(0, false, false);
        } else {
            ql8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        ql8Var.e = str;
        ql8Var.f = str2;
        ql8Var.m = -1;
        ql8Var.g = null;
        ql8Var.h = null;
        ql8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new pl8(ql8Var));
        return ql8Var;
    }

    @Override // ol8
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - gl.M(34.0f)) / 2.0f, gl.M(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public rl8(Uri uri) {
        this.b = null;
        this.c = uri;
        String y = MediaController.y(uri);
        this.d = y;
        String[] split = y.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int m1 = gl.m1(y, false);
        if (m1 != 0) {
            this.h = a.b.getResources().getDrawable(m1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            mm9.o(textPaint, gl.M(13.0f));
            textPaint.setColor(ctb.w0(null, ctb.sj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, gl.M(34.0f), TextUtils.TruncateAt.END), textPaint, gl.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
