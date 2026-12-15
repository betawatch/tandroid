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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f92 implements smc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ o61 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ayb e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ f92(String str, String[] strArr, ImageView imageView, ayb aybVar, boolean z, int[] iArr, o61 o61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = aybVar;
        this.d = z;
        this.i = iArr;
        this.c = o61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ayb aybVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        o61 o61Var = this.c;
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
                        gzb.s(imageView, eyb.k7, aybVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            bm.D3(i, imageView, null);
                        }
                    } else {
                        gzb.s(imageView, eyb.A6, aybVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    o61Var.setEnabled(!bool.booleanValue());
                    horizontalScrollView.setVisibility(bitmap != null ? 0 : 8);
                    zArr[0] = bool.booleanValue();
                    break;
                }
                break;
            default:
                bb5 bb5Var = (bb5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                hr7 hr7Var = (hr7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !bb5Var.m && !bb5Var.n) {
                    boolean z2 = bb5Var.p;
                    zArr2[0] = z2;
                    o61Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = ii6.M0(2131742457, null);
                            fb5.m("preview", str);
                        }
                        m41.d0(str, hr7Var.E, aybVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar.q(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(q) ? ii6.V(null, null, 2131742672, r) : ii6.V(null, null, 2131742671, r, q));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ f92(boolean[] zArr, bb5 bb5Var, boolean[] zArr2, o61 o61Var, boolean z, c cVar, TextView textView, hr7 hr7Var, ayb aybVar) {
        this.b = zArr;
        this.f = bb5Var;
        this.g = zArr2;
        this.c = o61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = hr7Var;
        this.e = aybVar;
    }
}
