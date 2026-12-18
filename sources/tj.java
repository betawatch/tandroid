// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tj extends ViewOutlineProvider {
    public final /* synthetic */ byte a;

    public /* synthetic */ tj(byte b) {
        this.a = b;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.a) {
            case 0:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), cm.M(6.0f) + view.getMeasuredHeight(), cm.M(6.0f));
                break;
            case 1:
                outline.setRoundRect(0, 0, view.getWidth(), cm.M(29.0f) + view.getHeight(), cm.M(29.0f));
                break;
            case 2:
                int i = cm.u;
                outline.setOval(0, 0, i, i);
                break;
            case 3:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), cm.M(18.0f));
                break;
            case 4:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), cm.M(4.0f));
                break;
            case 5:
                outline.setRoundRect(cm.M(1.0f), cm.M(1.0f), view.getMeasuredWidth() - cm.M(1.0f), view.getMeasuredHeight() - cm.M(1.0f), cm.M(6.0f));
                break;
            case 6:
                outline.setOval(0, 0, cm.M(56.0f), cm.M(56.0f));
                break;
            case 7:
                outline.setOval(0, 0, cm.M(56.0f), cm.M(56.0f));
                break;
            case 8:
                ImageReceiver imageReceiver = (ImageReceiver) view.getTag(R.id.parent_tag);
                if (imageReceiver != null) {
                    int[] y = imageReceiver.y();
                    int i2 = 0;
                    for (int i3 = 0; i3 < 4; i3++) {
                        i2 = Math.max(i2, y[i3]);
                    }
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), i2);
                    break;
                } else {
                    int i4 = cm.u;
                    outline.setOval(0, 0, i4, i4);
                    break;
                }
            case 9:
                float M = cm.M(12.0f);
                outline.setRoundRect(0, 0, view.getWidth(), (int) (view.getHeight() + M), M);
                break;
            case 10:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), cm.M(12.0f));
                break;
            case 11:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), cm.M(22.0f));
                break;
            case 12:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), cm.M(22.0f));
                break;
            case 13:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), cm.M(22.0f));
                break;
            case 14:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), cm.M(22.0f));
                break;
            case 15:
                outline.setRoundRect(0, cm.M(50.0f), view.getWidth(), cm.M(24.0f) + view.getHeight(), cm.M(24.0f));
                break;
            case 16:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), cm.M(6.0f));
                break;
            case 17:
                outline.setRoundRect(0, 0, cm.M(24.0f) + view.getWidth(), view.getHeight(), cm.M(24.0f));
                break;
            case 18:
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
                break;
            case 19:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), Math.min(view.getWidth(), view.getHeight()) / 2.0f);
                break;
            default:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), (1.0f / view.getScaleX()) * cm.M(4.0f));
                break;
        }
    }
}
