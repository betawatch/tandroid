// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mj extends ViewOutlineProvider {
    public final /* synthetic */ byte a;

    public /* synthetic */ mj(byte b) {
        this.a = b;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.a) {
            case 0:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), ul.M(6.0f) + view.getMeasuredHeight(), ul.M(6.0f));
                break;
            case 1:
                outline.setRoundRect(0, 0, view.getWidth(), ul.M(29.0f) + view.getHeight(), ul.M(29.0f));
                break;
            case 2:
                int i = ul.u;
                outline.setOval(0, 0, i, i);
                break;
            case 3:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ul.M(18.0f));
                break;
            case 4:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ul.M(4.0f));
                break;
            case 5:
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
                break;
            case 6:
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
                break;
            case 7:
                outline.setRoundRect(ul.M(1.0f), ul.M(1.0f), view.getMeasuredWidth() - ul.M(1.0f), view.getMeasuredHeight() - ul.M(1.0f), ul.M(6.0f));
                break;
            case 8:
                outline.setOval(0, 0, ul.M(56.0f), ul.M(56.0f));
                break;
            case 9:
                outline.setOval(0, 0, ul.M(56.0f), ul.M(56.0f));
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
                    int i4 = ul.u;
                    outline.setOval(0, 0, i4, i4);
                    break;
                }
            case 11:
                float M = ul.M(12.0f);
                outline.setRoundRect(0, 0, view.getWidth(), (int) (view.getHeight() + M), M);
                break;
            case 12:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), ul.M(12.0f));
                break;
            case 13:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ul.M(22.0f));
                break;
            case 14:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ul.M(22.0f));
                break;
            case 15:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ul.M(22.0f));
                break;
            case 16:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ul.M(22.0f));
                break;
            case 17:
                outline.setRoundRect(0, ul.M(50.0f), view.getWidth(), ul.M(24.0f) + view.getHeight(), ul.M(24.0f));
                break;
            case 18:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), ul.M(6.0f));
                break;
            case 19:
                outline.setRoundRect(0, 0, ul.M(24.0f) + view.getWidth(), view.getHeight(), ul.M(24.0f));
                break;
            case 20:
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
                break;
            case 21:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), Math.min(view.getWidth(), view.getHeight()) / 2.0f);
                break;
            default:
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), (1.0f / view.getScaleX()) * ul.M(4.0f));
                break;
        }
    }
}
