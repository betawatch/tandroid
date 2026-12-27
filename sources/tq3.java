// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq3 implements ViewSwitcher.ViewFactory {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tq3(Object obj, byte b) {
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
                hrd.X(textView, fqd.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setLineSpacing(an.M(2.0f), 1.0f);
                return textView;
            case 1:
                TextView textView2 = new TextView((Context) obj);
                textView2.setPadding(an.M(16.0f), an.M(12.0f), an.M(16.0f), an.M(12.0f));
                textView2.setTextSize(1, 16.0f);
                hrd.X(textView2, fqd.A6, null);
                hrd.D(textView2, fqd.B6, null);
                textView2.setMaxLines(1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity((oo6.a0 ? 5 : 3) | 1);
                return textView2;
            case 2:
                TextView textView3 = new TextView((Context) obj);
                hrd.X(textView3, fqd.x6, null);
                textView3.setGravity(1);
                textView3.setLineSpacing(an.M(2.0f), 1.0f);
                textView3.setTextSize(1, 15.0f);
                return textView3;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                return new ps8(photoViewer.I, photoViewer.X1, photoViewer.U, new yp8(photoViewer, (byte) 0), new ou6(photoViewer, b2));
        }
    }
}
