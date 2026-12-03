// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fj extends ViewOutlineProvider {
    public final /* synthetic */ byte a;

    public /* synthetic */ fj(byte b) {
        this.a = b;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.a) {
            case 0:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), ol.M(6.0f) + view.getMeasuredHeight(), ol.M(6.0f));
                break;
            case 1:
                outline.setRoundRect(0, 0, view.getWidth(), ol.M(29.0f) + view.getHeight(), ol.M(29.0f));
                break;
            case 2:
                int i = ol.u;
                outline.setOval(0, 0, i, i);
                break;
            case 3:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ol.M(18.0f));
                break;
            case 4:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ol.M(4.0f));
                break;
            case 5:
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
                break;
            case 6:
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
                break;
            case 7:
                outline.setRoundRect(ol.M(1.0f), ol.M(1.0f), view.getMeasuredWidth() - ol.M(1.0f), view.getMeasuredHeight() - ol.M(1.0f), ol.M(6.0f));
                break;
            case 8:
                outline.setOval(0, 0, ol.M(56.0f), ol.M(56.0f));
                break;
            case 9:
                outline.setOval(0, 0, ol.M(56.0f), ol.M(56.0f));
                break;
            case 10:
                ImageReceiver imageReceiver = (ImageReceiver) view.getTag(R.id.parent_tag);
                if (imageReceiver != null) {
                    int[] z = imageReceiver.z();
                    int i2 = 0;
                    for (int i3 = 0; i3 < 4; i3++) {
                        i2 = Math.max(i2, z[i3]);
                    }
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), i2);
                    break;
                } else {
                    int i4 = ol.u;
                    outline.setOval(0, 0, i4, i4);
                    break;
                }
            case 11:
                float M = ol.M(12.0f);
                outline.setRoundRect(0, 0, view.getWidth(), (int) (view.getHeight() + M), M);
                break;
            case 12:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), ol.M(12.0f));
                break;
            case 13:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ol.M(22.0f));
                break;
            case 14:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ol.M(22.0f));
                break;
            case 15:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ol.M(22.0f));
                break;
            case 16:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ol.M(22.0f));
                break;
            case 17:
                outline.setRoundRect(0, ol.M(50.0f), view.getWidth(), ol.M(24.0f) + view.getHeight(), ol.M(24.0f));
                break;
            case 18:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), ol.M(6.0f));
                break;
            case 19:
                outline.setRoundRect(0, 0, ol.M(24.0f) + view.getWidth(), view.getHeight(), ol.M(24.0f));
                break;
            case 20:
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
                break;
            case 21:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), Math.min(view.getWidth(), view.getHeight()) / 2.0f);
                break;
            default:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), (1.0f / view.getScaleX()) * ol.M(4.0f));
                break;
        }
    }
}
