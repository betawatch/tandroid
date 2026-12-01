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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l82 implements lhc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ o51 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ysb e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ l82(String str, String[] strArr, ImageView imageView, ysb ysbVar, boolean z, int[] iArr, o51 o51Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = ysbVar;
        this.d = z;
        this.i = iArr;
        this.c = o51Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ysb ysbVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        o51 o51Var = this.c;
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
                        aub.s(imageView, ctb.q7, ysbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            gl.B3(i, imageView, null);
                        }
                    } else {
                        aub.s(imageView, ctb.G6, ysbVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    o51Var.setEnabled(!bool.booleanValue());
                    horizontalScrollView.setVisibility(bitmap != null ? 0 : 8);
                    zArr[0] = bool.booleanValue();
                    break;
                }
                break;
            default:
                u75 u75Var = (u75) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                fo7 fo7Var = (fo7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !u75Var.m && !u75Var.n) {
                    boolean z2 = u75Var.p;
                    zArr2[0] = z2;
                    o51Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = ve6.M0(2131742550, null);
                            y75.m("preview", str);
                        }
                        p31.d0(str, fo7Var.E, ysbVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar.q(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(q) ? ve6.V(null, null, 2131742762, r) : ve6.V(null, null, 2131742761, r, q));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ l82(boolean[] zArr, u75 u75Var, boolean[] zArr2, o51 o51Var, boolean z, c cVar, TextView textView, fo7 fo7Var, ysb ysbVar) {
        this.b = zArr;
        this.f = u75Var;
        this.g = zArr2;
        this.c = o51Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = fo7Var;
        this.e = ysbVar;
    }
}
