// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kyc(iic iicVar, String str, String str2) {
        this.a = (byte) 1;
        this.b = iicVar;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i = 0;
        switch (this.a) {
            case 0:
                ((iic) this.b).a((Long) this.d, (String) this.c);
                return;
            case 1:
                ((iic) this.b).a((String) this.c, (String) this.d);
                return;
            case 2:
                ((WalletEngine2) this.d).lambda$previewTonConnect$2((q85) this.c, (iic) this.b);
                return;
            case 3:
                czc czcVar = (czc) this.b;
                int[] iArr = (int[]) this.d;
                Bitmap bitmap = (Bitmap) this.c;
                czcVar.C = false;
                dzc dzcVar = czcVar.d0;
                boolean z = dzcVar.b1;
                kxc kxcVar = dzcVar.c;
                if (z) {
                    return;
                }
                if (czcVar.u == null) {
                    czcVar.u = Bitmap.createBitmap(ds7.K4, ds7.K4, Bitmap.Config.ARGB_8888);
                    if (kxcVar.isShown() && kxcVar.getAlpha() > 0.0f) {
                        bzc bzcVar = czcVar.r;
                        bzcVar.a(0.0f);
                        bzcVar.b = 1.0f;
                    }
                }
                czcVar.u.setPixels(iArr, 0, ds7.K4, 0, 0, ds7.K4, ds7.K4);
                if (bitmap != null && czcVar.w == null) {
                    czcVar.w = bitmap;
                }
                if (czcVar.D) {
                    czcVar.c();
                }
                dzcVar.h0();
                return;
            case 4:
                mzc mzcVar = (mzc) this.b;
                c cVar = (c) this.d;
                i65 i65Var = (i65) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mzcVar.getResourceProvider(), mzcVar.getParentActivity());
                alertDialog$Builder.a.S = of6.M0(2131742768, null);
                alertDialog$Builder.a.U = of6.M0(2131742771, null);
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.j(of6.M0(2131742773, null), new n98((Object) mzcVar, (Object) cVar, (Object) i65Var, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 5:
                x1d x1dVar = (x1d) this.b;
                w1d w1dVar = (w1d) this.d;
                ol.d3(new v1d(x1dVar, w1dVar, z1d.e(w1dVar.a, new sdb((File) this.c, (byte) 5))));
                return;
            case 6:
                String str = (String) this.c;
                String str2 = (String) this.b;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        ue4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    ue4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = a3d.a;
                    ue4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    a3d.d = null;
                    ky0 ky0Var = a3d.c;
                    if (ky0Var != null) {
                        ky0Var.dismiss();
                        a3d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = np8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                ue4.b(p.toString());
                BigInteger bigInteger2 = a3d.a;
                if (bArr.length != 272) {
                    ue4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                rn2 rn2Var = a3d.d;
                if (rn2Var != null && Arrays.equals((byte[]) rn2Var.b, copyOfRange)) {
                    ue4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                ue4.b("wear-auth: new session " + a3d.c(copyOfRange) + " from " + str2);
                a3d.d = new rn2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.H1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S = LaunchActivity.S();
                    rtb resourceProvider = S != null ? S.getResourceProvider() : null;
                    ky0 ky0Var2 = a3d.c;
                    if (ky0Var2 != null) {
                        ky0Var2.dismiss();
                        a3d.c = null;
                    }
                    ky0 h = cn9.h(1, resourceProvider, context, false);
                    z2d z2dVar = new z2d(context);
                    h.N = z2dVar;
                    int i3 = xgc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (xgc.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new xsa((byte) 15));
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    FrameLayout frameLayout = new FrameLayout(context);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    int M = ol.M(14.0f);
                    int i5 = wtb.i5;
                    Drawable b0 = wtb.b0(M, wtb.v0(i5, resourceProvider));
                    qub M2 = uub.M(i5);
                    frameLayout2.setBackground(b0);
                    uub.j(frameLayout2, b0, M2, null, resourceProvider);
                    af0 af0Var = new af0(context);
                    af0Var.setRoundRadius(ol.M(14.0f));
                    af0Var.getImageReceiver().B0 = true;
                    oc0 oc0Var = new oc0((rtb) null);
                    int[] iArr2 = {xgc.t0};
                    TLRPC.User f = xgc.h(iArr2[0]).f();
                    oc0Var.q(f);
                    af0Var.g(f, oc0Var);
                    frameLayout2.addView(af0Var, sye.e(28, 28, ds7.z1));
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    uub.s(imageView, wtb.r5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    imageView.setImageResource(R.drawable.arrows_select);
                    frameLayout2.addView(imageView, sye.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                    frameLayout.addView(frameLayout2, sye.e(52, 28, 17));
                    frameLayout.setPadding(ol.M(8.0f), ol.M(4.0f), ol.M(8.0f), 0);
                    z2dVar.addView(frameLayout, sye.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                    d5f.a(frameLayout);
                    if (arrayList.size() <= 1) {
                        frameLayout.setVisibility(8);
                    }
                    LinearLayout j = cn9.j(context, 1);
                    z2dVar.addView(j, sye.e(-1, -1, ds7.D1));
                    af0 af0Var2 = new af0(context);
                    j.addView(af0Var2, sye.s(ds7.N1, ds7.N1, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                    gw6.d0(i3).f2(af0Var2, "Utya3D", "😎", "130_130");
                    int i6 = wtb.j5;
                    TextView b = t6f.b(context, 20.0f, i6, true, resourceProvider);
                    cn9.q(b, 17, null, 2131742488);
                    j.addView(b, sye.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                    TextView b2 = t6f.b(context, 14.0f, i6, false, null);
                    cn9.q(b2, 17, null, 2131742489);
                    j.addView(b2, sye.t(-1, -2, 49, 32, 0, 32, 24));
                    a61 i7 = ttb.i(24, resourceProvider, context, true);
                    i7.setText(of6.M0(2131747968, null));
                    j.addView(i7, sye.t(-1, 48, 7, 12, 12, 12, 8));
                    int i8 = wtb.a7;
                    h.p0(i8);
                    h.I(i8);
                    frameLayout.setOnClickListener(new eg(h, frameLayout2, arrayList, iArr2, oc0Var, af0Var, (byte) 5));
                    i7.setOnClickListener(new znb(i7, iArr2, (byte) 25));
                    a3d.c = h;
                    h.show();
                    return;
                }
                return;
            case 7:
                i4d i4dVar = (i4d) this.b;
                h4d h4dVar = (h4d) this.d;
                Bitmap bitmap2 = (Bitmap) this.c;
                i4dVar.getClass();
                if (i4d.f != null) {
                    boolean z2 = (h4dVar.d <= 0 || h4dVar.e <= 0) && bitmap2 != null;
                    if (bitmap2 != null) {
                        i4dVar.d.put(h4dVar.b, bitmap2);
                        if (z2) {
                            int i9 = h4dVar.d;
                            int i10 = h4dVar.e;
                            if (i9 == 0) {
                                if (i10 == 0) {
                                    h4dVar.d = bitmap2.getWidth();
                                    h4dVar.e = bitmap2.getHeight();
                                } else {
                                    h4dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * h4dVar.e);
                                }
                            } else if (i10 == 0) {
                                h4dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * h4dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) i4d.f.remove(h4dVar.b);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj2 = arrayList2.get(i);
                            i++;
                            Pair pair = (Pair) obj2;
                            ((ImageReceiver) pair.first).f0(bitmap2);
                            if (z2 && (obj = pair.second) != null) {
                                ((Runnable) obj).run();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                g5d g5dVar = (g5d) this.b;
                WebView webView = (WebView) this.d;
                yy5 yy5Var = (yy5) this.c;
                synchronized (g5dVar.a) {
                    if (g5dVar.u || g5dVar.o != webView || g5dVar.p != yy5Var || g5dVar.r) {
                        return;
                    }
                    if (g5dVar.s) {
                        ue4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                        g5dVar.q();
                        return;
                    } else {
                        g5dVar.s = true;
                        ue4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        g5dVar.h();
                        return;
                    }
                }
            default:
                ((x) this.b).p((e7d) this.d, (String) this.c);
                return;
        }
    }

    public /* synthetic */ kyc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    public /* synthetic */ kyc(WalletEngine2 walletEngine2, q85 q85Var, iic iicVar) {
        this.a = (byte) 2;
        this.d = walletEngine2;
        this.c = q85Var;
        this.b = iicVar;
    }

    public /* synthetic */ kyc(byte[] bArr, String str, String str2) {
        this.a = (byte) 6;
        this.c = str;
        this.b = str2;
        this.d = bArr;
    }
}
