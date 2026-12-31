// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jk extends ViewOutlineProvider {
    public final /* synthetic */ byte a;

    public /* synthetic */ jk(byte b) {
        this.a = b;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.a) {
            case 0:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), pm.M(6.0f) + view.getMeasuredHeight(), pm.M(6.0f));
                break;
            case 1:
                outline.setRoundRect(0, 0, view.getWidth(), pm.M(29.0f) + view.getHeight(), pm.M(29.0f));
                break;
            case 2:
                int i = pm.u;
                outline.setOval(0, 0, i, i);
                break;
            case 3:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), pm.M(18.0f));
                break;
            case 4:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), pm.M(4.0f));
                break;
            case 5:
                float M = pm.M(12.0f);
                outline.setRoundRect(0, 0, view.getWidth(), (int) (view.getHeight() + M), M);
                break;
            case 6:
                outline.setRoundRect(pm.M(1.0f), pm.M(1.0f), view.getMeasuredWidth() - pm.M(1.0f), view.getMeasuredHeight() - pm.M(1.0f), pm.M(6.0f));
                break;
            case 7:
                outline.setOval(0, 0, pm.M(56.0f), pm.M(56.0f));
                break;
            case 8:
                outline.setOval(0, 0, pm.M(56.0f), pm.M(56.0f));
                break;
            case 9:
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
                    int i4 = pm.u;
                    outline.setOval(0, 0, i4, i4);
                    break;
                }
            case 10:
                float M2 = pm.M(12.0f);
                outline.setRoundRect(0, 0, view.getWidth(), (int) (view.getHeight() + M2), M2);
                break;
            case 11:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), pm.M(12.0f));
                break;
            case 12:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), pm.M(22.0f));
                break;
            case 13:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), pm.M(22.0f));
                break;
            case 14:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), pm.M(22.0f));
                break;
            case 15:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), pm.M(22.0f));
                break;
            case 16:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), pm.M(16.0f));
                break;
            case 17:
                outline.setRoundRect(0, pm.M(50.0f), view.getWidth(), pm.M(24.0f) + view.getHeight(), pm.M(24.0f));
                break;
            case 18:
                outline.setRoundRect(0, 0, view.getWidth(), pm.M(24.0f) + view.getHeight(), pm.M(24.0f));
                break;
            case 19:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), pm.M(6.0f));
                break;
            case 20:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), pm.M(16.0f));
                break;
            case 21:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), pm.M(16.0f));
                break;
            case 22:
                outline.setRoundRect(0, 0, pm.M(24.0f) + view.getWidth(), view.getHeight(), pm.M(24.0f));
                break;
            case 23:
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
                break;
            case 24:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), Math.min(view.getWidth(), view.getHeight()) / 2.0f);
                break;
            default:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), (1.0f / view.getScaleX()) * pm.M(4.0f));
                break;
        }
    }
}
