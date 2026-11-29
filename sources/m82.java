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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m82 implements kfc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ c61 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ wqb e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ m82(String str, String[] strArr, ImageView imageView, wqb wqbVar, boolean z, int[] iArr, c61 c61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = wqbVar;
        this.d = z;
        this.i = iArr;
        this.c = c61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        wqb wqbVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        c61 c61Var = this.c;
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
                        asb.s(imageView, brb.q7, wqbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            hm.A3(i, imageView, null);
                        }
                    } else {
                        asb.s(imageView, brb.G6, wqbVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    c61Var.setEnabled(!bool.booleanValue());
                    horizontalScrollView.setVisibility(bitmap != null ? 0 : 8);
                    zArr[0] = bool.booleanValue();
                    break;
                }
                break;
            default:
                o65 o65Var = (o65) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                ym7 ym7Var = (ym7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !o65Var.m && !o65Var.n) {
                    boolean z2 = o65Var.p;
                    zArr2[0] = z2;
                    c61Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = nd6.M0(2131742585, null);
                            s65.m("preview", str);
                        }
                        d41.d0(str, ym7Var.F, wqbVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar.q(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(q) ? nd6.V(null, null, 2131742738, r) : nd6.V(null, null, 2131742737, r, q));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ m82(boolean[] zArr, o65 o65Var, boolean[] zArr2, c61 c61Var, boolean z, c cVar, TextView textView, ym7 ym7Var, wqb wqbVar) {
        this.b = zArr;
        this.f = o65Var;
        this.g = zArr2;
        this.c = c61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = ym7Var;
        this.e = wqbVar;
    }
}
