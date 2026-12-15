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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f92 implements jmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ o61 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ rxb e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ f92(String str, String[] strArr, ImageView imageView, rxb rxbVar, boolean z, int[] iArr, o61 o61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = rxbVar;
        this.d = z;
        this.i = iArr;
        this.c = o61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rxb rxbVar = this.e;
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
                        xyb.s(imageView, vxb.k7, rxbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            bm.D3(i, imageView, null);
                        }
                    } else {
                        xyb.s(imageView, vxb.A6, rxbVar, PorterDuff.Mode.SRC_IN);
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
                ya5 ya5Var = (ya5) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                dr7 dr7Var = (dr7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !ya5Var.m && !ya5Var.n) {
                    boolean z2 = ya5Var.p;
                    zArr2[0] = z2;
                    o61Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = fi6.M0(2131742457, null);
                            cb5.m("preview", str);
                        }
                        m41.d0(str, dr7Var.E, rxbVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar.q(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(q) ? fi6.V(null, null, 2131742672, r) : fi6.V(null, null, 2131742671, r, q));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ f92(boolean[] zArr, ya5 ya5Var, boolean[] zArr2, o61 o61Var, boolean z, c cVar, TextView textView, dr7 dr7Var, rxb rxbVar) {
        this.b = zArr;
        this.f = ya5Var;
        this.g = zArr2;
        this.c = o61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = dr7Var;
        this.e = rxbVar;
    }
}
