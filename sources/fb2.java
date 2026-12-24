// default package

import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fb2 implements dyc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ f81 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ h8c e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ fb2(String str, String[] strArr, ImageView imageView, h8c h8cVar, boolean z, int[] iArr, f81 f81Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = h8cVar;
        this.d = z;
        this.i = iArr;
        this.c = f81Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        h8c h8cVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        f81 f81Var = this.c;
        Object obj5 = this.g;
        Object obj6 = this.f;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                ImageView imageView = (ImageView) obj4;
                int[] iArr = (int[]) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) callback;
                Bitmap bitmap = (Bitmap) obj;
                Boolean bool = (Boolean) obj2;
                if (TextUtils.equals((String) obj6, ((String[]) obj5)[0])) {
                    if (bool.booleanValue()) {
                        n9c.s(imageView, l8c.k7, h8cVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            cn.E3(i, imageView, null);
                        }
                    } else {
                        n9c.s(imageView, l8c.A6, h8cVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    f81Var.setEnabled(!bool.booleanValue());
                    horizontalScrollView.setVisibility(bitmap != null ? 0 : 8);
                    zArr[0] = bool.booleanValue();
                    break;
                }
                break;
            default:
                bh5 bh5Var = (bh5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                xy7 xy7Var = (xy7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !bh5Var.m && !bh5Var.n) {
                    boolean z2 = bh5Var.p;
                    zArr2[0] = z2;
                    f81Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = xo6.M0(2131742343, null);
                            fh5.m("preview", str);
                        }
                        d61.d0(str, xy7Var.H, h8cVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                        CharSequence s = cVar.s(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(s) ? xo6.V(null, null, 2131742559, t) : xo6.V(null, null, 2131742558, t, s));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fb2(boolean[] zArr, bh5 bh5Var, boolean[] zArr2, f81 f81Var, boolean z, c cVar, TextView textView, xy7 xy7Var, h8c h8cVar) {
        this.b = zArr;
        this.f = bh5Var;
        this.g = zArr2;
        this.c = f81Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = xy7Var;
        this.e = h8cVar;
    }
}
