// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bo5 extends wr {
    public final /* synthetic */ byte e;
    public final /* synthetic */ uo5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo5(uo5 uo5Var) {
        super(10485760);
        this.e = (byte) 2;
        this.f = uo5Var;
    }

    @Override // wr
    public final void i(Object obj, Object obj2, String str) {
        byte b = this.e;
        uo5 uo5Var = this.f;
        switch (b) {
            case 0:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                String str2 = uo5Var.F;
                if (str2 == null || !str2.equals(str)) {
                    Integer num = (Integer) uo5Var.a.get(str);
                    if (num == null || num.intValue() == 0) {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (!bitmap.isRecycled()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(bitmap);
                            pm.B2(arrayList);
                            break;
                        }
                    }
                }
                break;
            case 1:
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) obj;
                String str3 = uo5Var.F;
                if (str3 == null || !str3.equals(str)) {
                    Integer num2 = (Integer) uo5Var.a.get(str);
                    if (num2 == null || num2.intValue() == 0) {
                        Bitmap bitmap2 = bitmapDrawable2.getBitmap();
                        if (!bitmap2.isRecycled()) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(bitmap2);
                            pm.B2(arrayList2);
                            break;
                        }
                    }
                }
                break;
            default:
                BitmapDrawable bitmapDrawable3 = (BitmapDrawable) obj;
                Integer num3 = (Integer) uo5Var.a.get(str);
                boolean z = bitmapDrawable3 instanceof tn;
                if (z) {
                    uo5Var.f.remove((tn) bitmapDrawable3);
                }
                if (num3 == null || num3.intValue() == 0) {
                    if (z) {
                        ((tn) bitmapDrawable3).u();
                    }
                    if (bitmapDrawable3 instanceof n39) {
                        ((n39) bitmapDrawable3).y(false);
                        break;
                    }
                }
                break;
        }
    }

    @Override // wr
    public final Object q(String str, Object obj) {
        switch (this.e) {
            case 2:
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj;
                if (bitmapDrawable instanceof tn) {
                    this.f.f.add((tn) bitmapDrawable);
                }
                return (BitmapDrawable) super.q(str, bitmapDrawable);
            default:
                return super.q(str, obj);
        }
    }

    @Override // wr
    public final int w(Object obj) {
        switch (this.e) {
        }
        return uo5.a0((BitmapDrawable) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bo5(uo5 uo5Var, int i, byte b) {
        super(i);
        this.e = b;
        this.f = uo5Var;
    }
}
