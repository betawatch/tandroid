// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ro5 extends iq {
    public final /* synthetic */ byte e;
    public final /* synthetic */ lp5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro5(lp5 lp5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = lp5Var;
    }

    @Override // iq
    public final void e(Object obj, Object obj2, String str) {
        byte b = this.e;
        lp5 lp5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = lp5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) lp5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            hl.y2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = lp5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) lp5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            hl.y2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) lp5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof lm;
                if (z) {
                    lp5Var.f.remove((lm) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((lm) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof p59) {
                        ((p59) bitmapDrawable3).x(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // iq
    public final Object l(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof lm) {
                    this.f.f.add((lm) bitmapDrawable);
                }
                return (BitmapDrawable) super.l(str, bitmapDrawable);
            default:
                return super.l(str, obj);
        }
    }

    @Override // iq
    public final int q(Object obj) {
        switch (this.e) {
        }
        return lp5.Z((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ro5(lp5 lp5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = lp5Var;
    }
}
