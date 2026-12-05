// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qq5 extends vq {
    public final /* synthetic */ byte e;
    public final /* synthetic */ kr5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq5(kr5 kr5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = kr5Var;
    }

    @Override // vq
    public final void h(Object obj, Object obj2, String str) {
        byte b = this.e;
        kr5 kr5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = kr5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) kr5Var.a.get(str);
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
                String str3 = kr5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) kr5Var.a.get(str);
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
                Integer num3 = (Integer) kr5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof tm;
                if (z) {
                    kr5Var.f.remove((tm) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((tm) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof u89) {
                        ((u89) bitmapDrawable3).y(false);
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
        return kr5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qq5(kr5 kr5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = kr5Var;
    }
}
