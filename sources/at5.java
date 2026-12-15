// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class at5 extends ir {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ut5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at5(ut5 ut5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = ut5Var;
    }

    @Override // ir
    public final void h(Object obj, Object obj2, String str) {
        byte b = this.e;
        ut5 ut5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = ut5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) ut5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            bm.A2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = ut5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) ut5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            bm.A2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) ut5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof fn;
                if (z) {
                    ut5Var.f.remove((fn) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((fn) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof gb9) {
                        ((gb9) bitmapDrawable3).y(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // ir
    public final Object o(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof fn) {
                    this.f.f.add((fn) bitmapDrawable);
                }
                return (BitmapDrawable) super.o(str, bitmapDrawable);
            default:
                return super.o(str, obj);
        }
    }

    @Override // ir
    public final int t(Object obj) {
        switch (this.e) {
        }
        return ut5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ at5(ut5 ut5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = ut5Var;
    }
}
