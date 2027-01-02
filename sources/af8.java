// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.webkit.CookieManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class af8 extends dg8 {
    public final Rect Q;
    public final /* synthetic */ PhotoViewer R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af8(PhotoViewer photoViewer, PhotoViewer photoViewer2, Context context, c8 c8Var) {
        super(context);
        this.R = photoViewer;
        this.a = yhf.w0;
        this.w = new ArrayList();
        this.P = new rb8(this, (byte) 14);
        this.b = photoViewer2;
        this.r = c8Var;
        aw3 aw3Var = new aw3(this, context, context, (byte) 1);
        this.f = aw3Var;
        aw3Var.getSettings().setJavaScriptEnabled(true);
        aw3Var.getSettings().setDomStorageEnabled(true);
        aw3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        aw3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(aw3Var, true);
        aw3Var.setWebViewClient(new aw(this, (byte) 2));
        addView(aw3Var, f2i.e(-1, -1, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        addView(linearLayout, f2i.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        fwe.X(textView, eve.s6, null);
        textView.setGravity(17);
        linearLayout.addView(textView, f2i.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        int i = eve.h6;
        fwe.X(textView2, i, null);
        textView2.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        int i2 = wue.a;
        textView2.setBackground(wue.d(0, wue.b(eve.v0(null, i, false)), 12.0f));
        textView2.setVisibility(8);
        linearLayout.addView(textView2, f2i.t(-2, -2, 1, 0, 8, 0, 0));
        zf8 zf8Var = new zf8((byte) 0, context, this);
        this.h = zf8Var;
        zf8Var.setBackgroundColor(-16777216);
        zf8Var.setVisibility(4);
        addView(zf8Var, f2i.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.n = radialProgressView;
        radialProgressView.setVisibility(4);
        addView(radialProgressView, f2i.e(-2, -2, 17));
        this.Q = new Rect();
    }

    public final void i(Canvas canvas, int i, int i2) {
        Bitmap m = this.R.E4.m();
        if (m != null) {
            float min = Math.min(i / m.getWidth(), i2 / m.getHeight());
            int width = (int) (m.getWidth() * min);
            int height = (int) (m.getHeight() * min);
            int i3 = (i2 - height) / 2;
            int i4 = (i - width) / 2;
            Rect rect = this.Q;
            rect.set(i4, i3, width + i4, height + i3);
            canvas.drawBitmap(m, (Rect) null, rect, (Paint) null);
        }
    }
}
