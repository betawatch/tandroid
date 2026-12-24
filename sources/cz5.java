// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cz5 extends js {
    public final /* synthetic */ byte e;
    public final /* synthetic */ wz5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz5(wz5 wz5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = wz5Var;
    }

    @Override // js
    public final void i(Object obj, Object obj2, String str) {
        byte b = this.e;
        wz5 wz5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = wz5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) wz5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            cn.B2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = wz5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) wz5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            cn.B2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) wz5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof ho;
                if (z) {
                    wz5Var.f.remove((ho) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((ho) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof vj9) {
                        ((vj9) bitmapDrawable3).y(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // js
    public final Object p(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof ho) {
                    this.f.f.add((ho) bitmapDrawable);
                }
                return (BitmapDrawable) super.p(str, bitmapDrawable);
            default:
                return super.p(str, obj);
        }
    }

    @Override // js
    public final int v(Object obj) {
        switch (this.e) {
        }
        return wz5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cz5(wz5 wz5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = wz5Var;
    }
}
