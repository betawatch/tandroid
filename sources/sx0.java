// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.webkit.PermissionRequest;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx0 implements fy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sx0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // fy2
    public final void accept(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                zx0 zx0Var = (zx0) obj4;
                PermissionRequest permissionRequest = (PermissionRequest) obj3;
                String[] strArr = (String[]) obj2;
                Boolean bool = (Boolean) obj;
                if (zx0Var.a != null) {
                    zx0Var.a = null;
                    if (!bool.booleanValue()) {
                        permissionRequest.deny();
                        break;
                    } else {
                        sx0 sx0Var = new sx0(zx0Var, permissionRequest, strArr, b2);
                        boolean z = hy0.U0;
                        zx0Var.e.U.R(new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, sx0Var);
                        break;
                    }
                }
                break;
            case 1:
                zx0 zx0Var2 = (zx0) obj4;
                PermissionRequest permissionRequest2 = (PermissionRequest) obj3;
                String[] strArr2 = (String[]) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    permissionRequest2.deny();
                    break;
                } else {
                    permissionRequest2.grant(new String[]{strArr2[0], strArr2[1]});
                    zx0Var2.e.U.a0 = true;
                    break;
                }
            default:
                Path path = (Path) obj3;
                float[] fArr = (float[]) obj2;
                Canvas canvas = (Canvas) obj;
                o19 o19Var = ((r19) obj4).e;
                View pressedChildView = o19Var.getPressedChildView();
                int b3 = pressedChildView == null ? -1 : o19Var.W(pressedChildView).b();
                path.rewind();
                Rect selectorRect = o19Var.getSelectorRect();
                RectF rectF = an.P;
                rectF.set(selectorRect.left, selectorRect.top, selectorRect.right, selectorRect.bottom);
                Arrays.fill(fArr, 0.0f);
                if (b3 == 0) {
                    Arrays.fill(fArr, 0, 4, an.M(12.0f));
                }
                if (b3 == o19Var.getAdapter().b() - 1) {
                    Arrays.fill(fArr, 4, 8, an.M(12.0f));
                }
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.clipPath(path);
                break;
        }
    }
}
