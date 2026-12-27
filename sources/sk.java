// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sk extends ViewOutlineProvider {
    public final /* synthetic */ byte a;

    public /* synthetic */ sk(byte b) {
        this.a = b;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.a) {
            case 0:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), an.M(6.0f) + view.getMeasuredHeight(), an.M(6.0f));
                break;
            case 1:
                outline.setRoundRect(0, 0, view.getWidth(), an.M(29.0f) + view.getHeight(), an.M(29.0f));
                break;
            case 2:
                int i = an.u;
                outline.setOval(0, 0, i, i);
                break;
            case 3:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), an.M(18.0f));
                break;
            case 4:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), an.M(4.0f));
                break;
            case 5:
                outline.setRoundRect(an.M(1.0f), an.M(1.0f), view.getMeasuredWidth() - an.M(1.0f), view.getMeasuredHeight() - an.M(1.0f), an.M(6.0f));
                break;
            case 6:
                outline.setOval(0, 0, an.M(56.0f), an.M(56.0f));
                break;
            case 7:
                outline.setOval(0, 0, an.M(56.0f), an.M(56.0f));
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
                    int i4 = an.u;
                    outline.setOval(0, 0, i4, i4);
                    break;
                }
            case 9:
                float M = an.M(12.0f);
                outline.setRoundRect(0, 0, view.getWidth(), (int) (view.getHeight() + M), M);
                break;
            case 10:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), an.M(12.0f));
                break;
            case 11:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), an.M(22.0f));
                break;
            case 12:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), an.M(22.0f));
                break;
            case 13:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), an.M(22.0f));
                break;
            case 14:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), an.M(22.0f));
                break;
            case 15:
                outline.setRoundRect(0, an.M(50.0f), view.getWidth(), an.M(24.0f) + view.getHeight(), an.M(24.0f));
                break;
            case 16:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), an.M(6.0f));
                break;
            case 17:
                outline.setRoundRect(0, 0, an.M(24.0f) + view.getWidth(), view.getHeight(), an.M(24.0f));
                break;
            case 18:
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
                break;
            case 19:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), Math.min(view.getWidth(), view.getHeight()) / 2.0f);
                break;
            default:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), (1.0f / view.getScaleX()) * an.M(4.0f));
                break;
        }
    }
}
