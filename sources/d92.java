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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class d92 implements fkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ g61 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ nvb e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ d92(String str, String[] strArr, ImageView imageView, nvb nvbVar, boolean z, int[] iArr, g61 g61Var, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = nvbVar;
        this.d = z;
        this.i = iArr;
        this.c = g61Var;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nvb nvbVar = this.e;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        boolean z = this.d;
        g61 g61Var = this.c;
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
                        qwb.s(imageView, svb.q7, nvbVar, PorterDuff.Mode.SRC_IN);
                        if (!z) {
                            int i = -iArr[0];
                            iArr[0] = i;
                            ul.C3(i, imageView, null);
                        }
                    } else {
                        qwb.s(imageView, svb.G6, nvbVar, PorterDuff.Mode.SRC_IN);
                    }
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    g61Var.setEnabled(!bool.booleanValue());
                    horizontalScrollView.setVisibility(bitmap != null ? 0 : 8);
                    zArr[0] = bool.booleanValue();
                    break;
                }
                break;
            default:
                d95 d95Var = (d95) obj6;
                boolean[] zArr2 = (boolean[]) obj5;
                c cVar = (c) obj4;
                TextView textView = (TextView) obj3;
                mp7 mp7Var = (mp7) callback;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!zArr[0] && !d95Var.m && !d95Var.n) {
                    boolean z2 = d95Var.p;
                    zArr2[0] = z2;
                    g61Var.setEnabled(z2);
                    if (!zArr2[0]) {
                        if (str == null) {
                            str = fg6.M0(2131742500, null);
                            h95.m("preview", str);
                        }
                        h41.d0(str, mp7Var.E, nvbVar);
                        break;
                    } else if (!z) {
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar.q(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(q) ? fg6.V(null, null, 2131742712, r) : fg6.V(null, null, 2131742711, r, q));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ d92(boolean[] zArr, d95 d95Var, boolean[] zArr2, g61 g61Var, boolean z, c cVar, TextView textView, mp7 mp7Var, nvb nvbVar) {
        this.b = zArr;
        this.f = d95Var;
        this.g = zArr2;
        this.c = g61Var;
        this.d = z;
        this.h = cVar;
        this.i = textView;
        this.j = mp7Var;
        this.e = nvbVar;
    }
}
