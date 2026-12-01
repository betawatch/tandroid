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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pxc(x xVar, g6d g6dVar, String str) {
        this.a = (byte) 8;
        this.b = xVar;
        this.d = g6dVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i = 0;
        switch (this.a) {
            case 0:
                ((lhc) this.b).a((String) this.c, (String) this.d);
                return;
            case 1:
                ((WalletEngine2) this.c).lambda$previewTonConnect$2((x75) this.d, (lhc) this.b);
                return;
            case 2:
                gyc gycVar = (gyc) this.b;
                int[] iArr = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                gycVar.C = false;
                hyc hycVar = gycVar.d0;
                boolean z = hycVar.b1;
                owc owcVar = hycVar.c;
                if (z) {
                    return;
                }
                if (gycVar.u == null) {
                    gycVar.u = Bitmap.createBitmap(nr7.K4, nr7.K4, Bitmap.Config.ARGB_8888);
                    if (owcVar.isShown() && owcVar.getAlpha() > 0.0f) {
                        fyc fycVar = gycVar.r;
                        fycVar.a(0.0f);
                        fycVar.b = 1.0f;
                    }
                }
                gycVar.u.setPixels(iArr, 0, nr7.K4, 0, 0, nr7.K4, nr7.K4);
                if (bitmap != null && gycVar.w == null) {
                    gycVar.w = bitmap;
                }
                if (gycVar.D) {
                    gycVar.c();
                }
                hycVar.h0();
                return;
            case 3:
                ryc rycVar = (ryc) this.b;
                c cVar = (c) this.c;
                p55 p55Var = (p55) this.d;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rycVar.getResourceProvider(), rycVar.getParentActivity());
                alertDialog$Builder.a.S = ve6.M0(2131742774, null);
                alertDialog$Builder.a.U = ve6.M0(2131742777, null);
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                alertDialog$Builder.j(ve6.M0(2131742779, null), new x88((Object) rycVar, (Object) cVar, (Object) p55Var, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                b1d b1dVar = (b1d) this.b;
                a1d a1dVar = (a1d) this.c;
                gl.d3(new z0d(b1dVar, a1dVar, d1d.e(a1dVar.a, new zcb((File) this.d, (byte) 5))));
                return;
            case 5:
                String str = (String) this.c;
                String str2 = (String) this.d;
                byte[] bArr = (byte[]) this.b;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        ae4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    ae4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = b2d.a;
                    ae4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    b2d.d = null;
                    yx0 yx0Var = b2d.c;
                    if (yx0Var != null) {
                        yx0Var.dismiss();
                        b2d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = yo8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                ae4.b(p.toString());
                BigInteger bigInteger2 = b2d.a;
                if (bArr.length != 272) {
                    ae4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                dn2 dn2Var = b2d.d;
                if (dn2Var != null && Arrays.equals((byte[]) dn2Var.b, copyOfRange)) {
                    ae4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                ae4.b("wear-auth: new session " + b2d.c(copyOfRange) + " from " + str2);
                b2d.d = new dn2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.H1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S = LaunchActivity.S();
                    ysb resourceProvider = S != null ? S.getResourceProvider() : null;
                    yx0 yx0Var2 = b2d.c;
                    if (yx0Var2 != null) {
                        yx0Var2.dismiss();
                        b2d.c = null;
                    }
                    yx0 h = mm9.h(1, resourceProvider, context, false);
                    a2d a2dVar = new a2d(context);
                    h.N = a2dVar;
                    int i3 = bgc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (bgc.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new esa((byte) 15));
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    FrameLayout frameLayout = new FrameLayout(context);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    int M = gl.M(14.0f);
                    int i5 = ctb.i5;
                    Drawable b0 = ctb.b0(M, ctb.v0(i5, resourceProvider));
                    wtb M2 = aub.M(i5);
                    frameLayout2.setBackground(b0);
                    aub.j(frameLayout2, b0, M2, null, resourceProvider);
                    ne0 ne0Var = new ne0(context);
                    ne0Var.setRoundRadius(gl.M(14.0f));
                    ne0Var.getImageReceiver().B0 = true;
                    bc0 bc0Var = new bc0((ysb) null);
                    int[] iArr2 = {bgc.t0};
                    TLRPC.User f = bgc.h(iArr2[0]).f();
                    bc0Var.q(f);
                    ne0Var.g(f, bc0Var);
                    frameLayout2.addView(ne0Var, uxe.e(28, 28, nr7.z1));
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    aub.s(imageView, ctb.r5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    imageView.setImageResource(R.drawable.arrows_select);
                    frameLayout2.addView(imageView, uxe.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                    frameLayout.addView(frameLayout2, uxe.e(52, 28, 17));
                    frameLayout.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
                    a2dVar.addView(frameLayout, uxe.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                    f4f.a(frameLayout);
                    if (arrayList.size() <= 1) {
                        frameLayout.setVisibility(8);
                    }
                    LinearLayout i6 = mm9.i(context, 1);
                    a2dVar.addView(i6, uxe.e(-1, -1, nr7.D1));
                    ne0 ne0Var2 = new ne0(context);
                    i6.addView(ne0Var2, uxe.s(nr7.N1, nr7.N1, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                    ov6.d0(i3).f2(ne0Var2, "Utya3D", "😎", "130_130");
                    int i7 = ctb.j5;
                    TextView b = u5f.b(context, 20.0f, i7, true, resourceProvider);
                    mm9.p(b, 17, null, 2131742494);
                    i6.addView(b, uxe.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                    TextView b2 = u5f.b(context, 14.0f, i7, false, null);
                    mm9.p(b2, 17, null, 2131742495);
                    i6.addView(b2, uxe.t(-1, -2, 49, 32, 0, 32, 24));
                    o51 i8 = nsb.i(24, resourceProvider, context, true);
                    i8.setText(ve6.M0(2131747973, null));
                    i6.addView(i8, uxe.t(-1, 48, 7, 12, 12, 12, 8));
                    int i9 = ctb.a7;
                    h.p0(i9);
                    h.I(i9);
                    frameLayout.setOnClickListener(new wf(h, frameLayout2, arrayList, iArr2, bc0Var, ne0Var, (byte) 5));
                    i8.setOnClickListener(new gnb(i8, iArr2, (byte) 25));
                    b2d.c = h;
                    h.show();
                    return;
                }
                return;
            case 6:
                j3d j3dVar = (j3d) this.b;
                i3d i3dVar = (i3d) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                j3dVar.getClass();
                if (j3d.f != null) {
                    boolean z2 = (i3dVar.d <= 0 || i3dVar.e <= 0) && bitmap2 != null;
                    if (bitmap2 != null) {
                        j3dVar.d.put(i3dVar.b, bitmap2);
                        if (z2) {
                            int i10 = i3dVar.d;
                            int i11 = i3dVar.e;
                            if (i10 == 0) {
                                if (i11 == 0) {
                                    i3dVar.d = bitmap2.getWidth();
                                    i3dVar.e = bitmap2.getHeight();
                                } else {
                                    i3dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * i3dVar.e);
                                }
                            } else if (i11 == 0) {
                                i3dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * i3dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) j3d.f.remove(i3dVar.b);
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
            case 7:
                h4d h4dVar = (h4d) this.b;
                WebView webView = (WebView) this.c;
                fy5 fy5Var = (fy5) this.d;
                synchronized (h4dVar.a) {
                    if (h4dVar.u || h4dVar.o != webView || h4dVar.p != fy5Var || h4dVar.r) {
                        return;
                    }
                    if (h4dVar.s) {
                        ae4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                        h4dVar.q();
                        return;
                    } else {
                        h4dVar.s = true;
                        ae4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        h4dVar.h();
                        return;
                    }
                }
            default:
                ((x) this.b).p((g6d) this.d, (String) this.c);
                return;
        }
    }

    public /* synthetic */ pxc(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ pxc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
