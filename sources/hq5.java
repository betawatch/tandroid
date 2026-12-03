// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hq5 extends uq {
    public final /* synthetic */ byte e;
    public final /* synthetic */ br5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq5(br5 br5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = br5Var;
    }

    @Override // uq
    public final void h(Object obj, Object obj2, String str) {
        byte b = this.e;
        br5 br5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = br5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) br5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            ol.y2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = br5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) br5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            ol.y2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) br5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof sm;
                if (z) {
                    br5Var.f.remove((sm) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((sm) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof k79) {
                        ((k79) bitmapDrawable3).y(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // uq
    public final Object o(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof sm) {
                    this.f.f.add((sm) bitmapDrawable);
                }
                return (BitmapDrawable) super.o(str, bitmapDrawable);
            default:
                return super.o(str, obj);
        }
    }

    @Override // uq
    public final int t(Object obj) {
        switch (this.e) {
        }
        return br5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hq5(br5 br5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = br5Var;
    }
}
