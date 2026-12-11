// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class as5 extends hr {
    public final /* synthetic */ byte e;
    public final /* synthetic */ us5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as5(us5 us5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = us5Var;
    }

    @Override // hr
    public final void h(Object obj, Object obj2, String str) {
        byte b = this.e;
        us5 us5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = us5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) us5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            am.A2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = us5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) us5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            am.A2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) us5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof en;
                if (z) {
                    us5Var.f.remove((en) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((en) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof z99) {
                        ((z99) bitmapDrawable3).y(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // hr
    public final Object o(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof en) {
                    this.f.f.add((en) bitmapDrawable);
                }
                return (BitmapDrawable) super.o(str, bitmapDrawable);
            default:
                return super.o(str, obj);
        }
    }

    @Override // hr
    public final int t(Object obj) {
        switch (this.e) {
        }
        return us5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ as5(us5 us5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = us5Var;
    }
}
