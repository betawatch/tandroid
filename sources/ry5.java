// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ry5 extends hs {
    public final /* synthetic */ byte e;
    public final /* synthetic */ lz5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry5(lz5 lz5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = lz5Var;
    }

    @Override // hs
    public final void i(Object obj, Object obj2, String str) {
        byte b = this.e;
        lz5 lz5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = lz5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) lz5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            an.B2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = lz5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) lz5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            an.B2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) lz5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof fo;
                if (z) {
                    lz5Var.f.remove((fo) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((fo) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof qi9) {
                        ((qi9) bitmapDrawable3).y(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // hs
    public final Object p(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof fo) {
                    this.f.f.add((fo) bitmapDrawable);
                }
                return (BitmapDrawable) super.p(str, bitmapDrawable);
            default:
                return super.p(str, obj);
        }
    }

    @Override // hs
    public final int v(Object obj) {
        switch (this.e) {
        }
        return lz5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ry5(lz5 lz5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = lz5Var;
    }
}
