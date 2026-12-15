// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in3 implements ViewSwitcher.ViewFactory {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ in3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public final View makeView() {
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                TextView textView = new TextView((Context) obj);
                izb.X(textView, gyb.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                return textView;
            case 1:
                TextView textView2 = new TextView((Context) obj);
                textView2.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
                textView2.setTextSize(1, 16.0f);
                izb.X(textView2, gyb.A6, null);
                izb.D(textView2, gyb.B6, null);
                textView2.setMaxLines(1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity((ki6.a0 ? 5 : 3) | 1);
                return textView2;
            case 2:
                TextView textView3 = new TextView((Context) obj);
                izb.X(textView3, gyb.x6, null);
                textView3.setGravity(1);
                textView3.setLineSpacing(bm.M(2.0f), 1.0f);
                textView3.setTextSize(1, 15.0f);
                return textView3;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                return new rl8(photoViewer.F, photoViewer.U1, photoViewer.R, new zi8(photoViewer, (byte) 0), new go6(photoViewer, b2));
        }
    }
}
