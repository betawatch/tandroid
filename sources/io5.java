// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class io5 extends ir {
    public final /* synthetic */ byte e;
    public final /* synthetic */ dp5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io5(dp5 dp5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = dp5Var;
    }

    @Override // ir
    public final void e(Object obj, Object obj2, String str) {
        byte b = this.e;
        dp5 dp5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = dp5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) dp5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            hm.x2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = dp5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) dp5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            hm.x2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) dp5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof ln;
                if (z) {
                    dp5Var.f.remove((ln) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((ln) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof q49) {
                        ((q49) bitmapDrawable3).x(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // ir
    public final Object l(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof ln) {
                    this.f.f.add((ln) bitmapDrawable);
                }
                return (BitmapDrawable) super.l(str, bitmapDrawable);
            default:
                return super.l(str, obj);
        }
    }

    @Override // ir
    public final int q(Object obj) {
        switch (this.e) {
        }
        return dp5.Z((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ io5(dp5 dp5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = dp5Var;
    }
}
