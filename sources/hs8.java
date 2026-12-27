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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hs8 extends kt8 {
    public final Rect Q;
    public final /* synthetic */ PhotoViewer R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs8(PhotoViewer photoViewer, PhotoViewer photoViewer2, Context context, c8 c8Var) {
        super(context);
        this.R = photoViewer;
        this.a = aee.w0;
        this.w = new ArrayList();
        this.P = new vo8(this, (byte) 14);
        this.b = photoViewer2;
        this.r = c8Var;
        c24 c24Var = new c24(this, context, context, (byte) 1);
        this.f = c24Var;
        c24Var.getSettings().setJavaScriptEnabled(true);
        c24Var.getSettings().setDomStorageEnabled(true);
        c24Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        c24Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(c24Var, true);
        c24Var.setWebViewClient(new pw(this, (byte) 2));
        addView(c24Var, hyg.e(-1, -1, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        addView(linearLayout, hyg.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        hrd.X(textView, fqd.s6, null);
        textView.setGravity(17);
        linearLayout.addView(textView, hyg.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        int i = fqd.h6;
        hrd.X(textView2, i, null);
        textView2.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        int i2 = xpd.a;
        textView2.setBackground(xpd.d(0, xpd.b(fqd.v0(null, i, false)), 12.0f));
        textView2.setVisibility(8);
        linearLayout.addView(textView2, hyg.t(-2, -2, 1, 0, 8, 0, 0));
        wb wbVar = new wb((byte) 28, context, this);
        this.h = wbVar;
        wbVar.setBackgroundColor(-16777216);
        wbVar.setVisibility(4);
        addView(wbVar, hyg.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.n = radialProgressView;
        radialProgressView.setVisibility(4);
        addView(radialProgressView, hyg.e(-2, -2, 17));
        this.Q = new Rect();
    }

    public final void j(Canvas canvas, int i, int i2) {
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
