// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rj extends ViewOutlineProvider {
    public final /* synthetic */ byte a;

    public /* synthetic */ rj(byte b) {
        this.a = b;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.a) {
            case 0:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), am.M(6.0f) + view.getMeasuredHeight(), am.M(6.0f));
                break;
            case 1:
                outline.setRoundRect(0, 0, view.getWidth(), am.M(29.0f) + view.getHeight(), am.M(29.0f));
                break;
            case 2:
                int i = am.u;
                outline.setOval(0, 0, i, i);
                break;
            case 3:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), am.M(18.0f));
                break;
            case 4:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), am.M(4.0f));
                break;
            case 5:
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
                break;
            case 6:
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
                break;
            case 7:
                outline.setRoundRect(am.M(1.0f), am.M(1.0f), view.getMeasuredWidth() - am.M(1.0f), view.getMeasuredHeight() - am.M(1.0f), am.M(6.0f));
                break;
            case 8:
                outline.setOval(0, 0, am.M(56.0f), am.M(56.0f));
                break;
            case 9:
                outline.setOval(0, 0, am.M(56.0f), am.M(56.0f));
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
                    int i4 = am.u;
                    outline.setOval(0, 0, i4, i4);
                    break;
                }
            case 11:
                float M = am.M(12.0f);
                outline.setRoundRect(0, 0, view.getWidth(), (int) (view.getHeight() + M), M);
                break;
            case 12:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), am.M(12.0f));
                break;
            case 13:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), am.M(22.0f));
                break;
            case 14:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), am.M(22.0f));
                break;
            case 15:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), am.M(22.0f));
                break;
            case 16:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), am.M(22.0f));
                break;
            case 17:
                outline.setRoundRect(0, am.M(50.0f), view.getWidth(), am.M(24.0f) + view.getHeight(), am.M(24.0f));
                break;
            case 18:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), am.M(6.0f));
                break;
            case 19:
                outline.setRoundRect(0, 0, am.M(24.0f) + view.getWidth(), view.getHeight(), am.M(24.0f));
                break;
            case 20:
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
                break;
            case 21:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), Math.min(view.getWidth(), view.getHeight()) / 2.0f);
                break;
            default:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), (1.0f / view.getScaleX()) * am.M(4.0f));
                break;
        }
    }
}
