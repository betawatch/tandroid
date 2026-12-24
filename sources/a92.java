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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a92 implements vpc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ l61 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ k0c e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ a92(String str, String[] strArr, ImageView imageView, k0c k0cVar, boolean z, int[] iArr, l61 l61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = k0cVar;
        this.d = z;
        this.i = iArr;
        this.c = l61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        k0c k0cVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        l61 l61Var = this.c;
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
                        r1c.s(imageView, p0c.k7, k0cVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            bm.E3(i, imageView, null);
                        }
                    } else {
                        r1c.s(imageView, p0c.A6, k0cVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    l61Var.setEnabled(!bool.booleanValue());
                    horizontalScrollView.setVisibility(bitmap != null ? 0 : 8);
                    zArr[0] = bool.booleanValue();
                    break;
                }
                break;
            default:
                lb5 lb5Var = (lb5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                ls7 ls7Var = (ls7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !lb5Var.m && !lb5Var.n) {
                    boolean z2 = lb5Var.p;
                    zArr2[0] = z2;
                    l61Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = wi6.M0(2131742374, null);
                            pb5.m("preview", str);
                        }
                        j41.d0(str, ls7Var.E, k0cVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                        CharSequence s = cVar.s(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(s) ? wi6.V(null, null, 2131742590, t) : wi6.V(null, null, 2131742589, t, s));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ a92(boolean[] zArr, lb5 lb5Var, boolean[] zArr2, l61 l61Var, boolean z, c cVar, TextView textView, ls7 ls7Var, k0c k0cVar) {
        this.b = zArr;
        this.f = lb5Var;
        this.g = zArr2;
        this.c = l61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = ls7Var;
        this.e = k0cVar;
    }
}
