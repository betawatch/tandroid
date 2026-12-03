// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class jq5 extends vq {
    public final /* synthetic */ byte e;
    public final /* synthetic */ dr5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq5(dr5 dr5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = dr5Var;
    }

    @Override // vq
    public final void h(Object obj, Object obj2, String str) {
        byte b = this.e;
        dr5 dr5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = dr5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) dr5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            pl.z2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = dr5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) dr5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            pl.z2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) dr5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof tm;
                if (z) {
                    dr5Var.f.remove((tm) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((tm) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof l79) {
                        ((l79) bitmapDrawable3).y(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // vq
    public final Object o(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof tm) {
                    this.f.f.add((tm) bitmapDrawable);
                }
                return (BitmapDrawable) super.o(str, bitmapDrawable);
            default:
                return super.o(str, obj);
        }
    }

    @Override // vq
    public final int t(Object obj) {
        switch (this.e) {
        }
        return dr5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jq5(dr5 dr5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = dr5Var;
    }
}
