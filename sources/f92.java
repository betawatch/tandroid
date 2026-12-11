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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class f92 implements qkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ l61 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ewb e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ f92(String str, String[] strArr, ImageView imageView, ewb ewbVar, boolean z, int[] iArr, l61 l61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = ewbVar;
        this.d = z;
        this.i = iArr;
        this.c = l61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ewb ewbVar = this.e;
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
                        hxb.s(imageView, jwb.q7, ewbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            am.D3(i, imageView, null);
                        }
                    } else {
                        hxb.s(imageView, jwb.G6, ewbVar, PorterDuff.Mode.SRC_IN);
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
                ha5 ha5Var = (ha5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                hq7 hq7Var = (hq7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !ha5Var.m && !ha5Var.n) {
                    boolean z2 = ha5Var.p;
                    zArr2[0] = z2;
                    l61Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = jh6.M0(2131742477, null);
                            la5.m("preview", str);
                        }
                        m41.d0(str, hq7Var.E, ewbVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar.q(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(q) ? jh6.V(null, null, 2131742689, r) : jh6.V(null, null, 2131742688, r, q));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ f92(boolean[] zArr, ha5 ha5Var, boolean[] zArr2, l61 l61Var, boolean z, c cVar, TextView textView, hq7 hq7Var, ewb ewbVar) {
        this.b = zArr;
        this.f = ha5Var;
        this.g = zArr2;
        this.c = l61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = hq7Var;
        this.e = ewbVar;
    }
}
