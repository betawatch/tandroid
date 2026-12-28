// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class et5 extends ur {
    public final /* synthetic */ byte e;
    public final /* synthetic */ xt5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public et5(xt5 xt5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = xt5Var;
    }

    @Override // ur
    public final void i(Object obj, Object obj2, String str) {
        byte b = this.e;
        xt5 xt5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = xt5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) xt5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            nm.B2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = xt5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) xt5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            nm.B2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) xt5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof rn;
                if (z) {
                    xt5Var.f.remove((rn) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((rn) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof pa9) {
                        ((pa9) bitmapDrawable3).y(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // ur
    public final Object p(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof rn) {
                    this.f.f.add((rn) bitmapDrawable);
                }
                return (BitmapDrawable) super.p(str, bitmapDrawable);
            default:
                return super.p(str, obj);
        }
    }

    @Override // ur
    public final int v(Object obj) {
        switch (this.e) {
        }
        return xt5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ et5(xt5 xt5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = xt5Var;
    }
}
