// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class np5 extends hq {
    public final /* synthetic */ byte e;
    public final /* synthetic */ hq5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np5(hq5 hq5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = hq5Var;
    }

    @Override // hq
    public final void h(Object obj, Object obj2, String str) {
        byte b = this.e;
        hq5 hq5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = hq5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) hq5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            gl.y2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = hq5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) hq5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            gl.y2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) hq5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof km;
                if (z) {
                    hq5Var.f.remove((km) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((km) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof t69) {
                        ((t69) bitmapDrawable3).x(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // hq
    public final Object o(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof km) {
                    this.f.f.add((km) bitmapDrawable);
                }
                return (BitmapDrawable) super.o(str, bitmapDrawable);
            default:
                return super.o(str, obj);
        }
    }

    @Override // hq
    public final int t(Object obj) {
        switch (this.e) {
        }
        return hq5.Z((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ np5(hq5 hq5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = hq5Var;
    }
}
