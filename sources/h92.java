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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h92 implements zkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ l61 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ iwb e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ h92(String str, String[] strArr, ImageView imageView, iwb iwbVar, boolean z, int[] iArr, l61 l61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = iwbVar;
        this.d = z;
        this.i = iArr;
        this.c = l61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        iwb iwbVar = this.e;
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
                        lxb.s(imageView, nwb.q7, iwbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            bm.D3(i, imageView, null);
                        }
                    } else {
                        lxb.s(imageView, nwb.G6, iwbVar, PorterDuff.Mode.SRC_IN);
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
                ia5 ia5Var = (ia5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                uq7 uq7Var = (uq7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !ia5Var.m && !ia5Var.n) {
                    boolean z2 = ia5Var.p;
                    zArr2[0] = z2;
                    l61Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = kh6.M0(2131742491, null);
                            ma5.m("preview", str);
                        }
                        m41.d0(str, uq7Var.E, iwbVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar.q(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(q) ? kh6.V(null, null, 2131742703, r) : kh6.V(null, null, 2131742702, r, q));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ h92(boolean[] zArr, ia5 ia5Var, boolean[] zArr2, l61 l61Var, boolean z, c cVar, TextView textView, uq7 uq7Var, iwb iwbVar) {
        this.b = zArr;
        this.f = ia5Var;
        this.g = zArr2;
        this.c = l61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = uq7Var;
        this.e = iwbVar;
    }
}
