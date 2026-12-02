// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class iq5 extends uq {
    public final /* synthetic */ byte e;
    public final /* synthetic */ cr5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq5(cr5 cr5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = cr5Var;
    }

    @Override // uq
    public final void h(Object obj, Object obj2, String str) {
        byte b = this.e;
        cr5 cr5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = cr5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) cr5Var.a.get(str);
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
                String str3 = cr5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) cr5Var.a.get(str);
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
                Integer num3 = (Integer) cr5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof sm;
                if (z) {
                    cr5Var.f.remove((sm) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((sm) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof l79) {
                        ((l79) bitmapDrawable3).x(false);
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
        return cr5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iq5(cr5 cr5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = cr5Var;
    }
}
