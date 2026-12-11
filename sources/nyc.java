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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class nyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nyc(WalletEngine2 walletEngine2, ka5 ka5Var, qkc qkcVar) {
        this.a = (byte) 5;
        this.c = walletEngine2;
        this.d = ka5Var;
        this.b = qkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i = 0;
        switch (this.a) {
            case 0:
                ((qkc) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 1:
                nzc nzcVar = (nzc) this.b;
                jzc jzcVar = (jzc) this.c;
                kzc kzcVar = (kzc) this.d;
                nzcVar.b = jzcVar;
                jzcVar.m(nzcVar.c);
                nzcVar.h0 = Float.NaN;
                nzcVar.b(nzcVar.d0, nzcVar.g0);
                nzcVar.e.setVisibility(0);
                kzcVar.run();
                o39 o39Var = nzcVar.d;
                if (o39Var != null) {
                    nzcVar.d = null;
                    o39Var.run();
                    return;
                }
                return;
            case 2:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((ka5) this.c, (xkc) this.d);
                return;
            case 3:
                ((qkc) this.b).a((Long) this.c, (String) this.d);
                return;
            case 4:
                ((qkc) this.b).a((String) this.c, (String) this.d);
                return;
            case 5:
                ((WalletEngine2) this.c).lambda$previewTonConnect$2((ka5) this.d, (qkc) this.b);
                return;
            case 6:
                j1d j1dVar = (j1d) this.b;
                int[] iArr = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                j1dVar.C = false;
                k1d k1dVar = j1dVar.d0;
                boolean z = k1dVar.b1;
                tzc tzcVar = k1dVar.c;
                if (z) {
                    return;
                }
                if (j1dVar.u == null) {
                    j1dVar.u = Bitmap.createBitmap(ru7.K4, ru7.K4, Bitmap.Config.ARGB_8888);
                    if (tzcVar.isShown() && tzcVar.getAlpha() > 0.0f) {
                        i1d i1dVar = j1dVar.r;
                        i1dVar.a(0.0f);
                        i1dVar.b = 1.0f;
                    }
                }
                j1dVar.u.setPixels(iArr, 0, ru7.K4, 0, 0, ru7.K4, ru7.K4);
                if (bitmap != null && j1dVar.w == null) {
                    j1dVar.w = bitmap;
                }
                if (j1dVar.D) {
                    j1dVar.c();
                }
                k1dVar.h0();
                return;
            case 7:
                t1d t1dVar = (t1d) this.b;
                c cVar = (c) this.c;
                d85 d85Var = (d85) this.d;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t1dVar.getResourceProvider(), t1dVar.getParentActivity());
                alertDialog$Builder.a.S = jh6.M0(2131742701, null);
                alertDialog$Builder.a.U = jh6.M0(2131742704, null);
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.j(jh6.M0(2131742706, null), new zb8((Object) t1dVar, (Object) cVar, (Object) d85Var, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 8:
                g4d g4dVar = (g4d) this.b;
                f4d f4dVar = (f4d) this.c;
                am.f3(new e4d(g4dVar, f4dVar, i4d.e(f4dVar.a, new hgb((File) this.d, (byte) 5))));
                return;
            case 9:
                String str = (String) this.b;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        lf4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    lf4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = i5d.a;
                    lf4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    i5d.d = null;
                    vy0 vy0Var = i5d.c;
                    if (vy0Var != null) {
                        vy0Var.dismiss();
                        i5d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = zr8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                lf4.b(p.toString());
                BigInteger bigInteger2 = i5d.a;
                if (bArr.length != 272) {
                    lf4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                ao2 ao2Var = i5d.d;
                if (ao2Var != null && Arrays.equals((byte[]) ao2Var.b, copyOfRange)) {
                    lf4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                lf4.b("wear-auth: new session " + i5d.c(copyOfRange) + " from " + str2);
                i5d.d = new ao2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.I1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S = LaunchActivity.S();
                    ewb resourceProvider = S != null ? S.getResourceProvider() : null;
                    vy0 vy0Var2 = i5d.c;
                    if (vy0Var2 != null) {
                        vy0Var2.dismiss();
                        i5d.c = null;
                    }
                    vy0 h = gp9.h(1, resourceProvider, context, false);
                    h5d h5dVar = new h5d(context);
                    h.N = h5dVar;
                    int i3 = djc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (djc.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new ama((byte) 18));
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    FrameLayout frameLayout = new FrameLayout(context);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    int M = am.M(14.0f);
                    int i5 = jwb.i5;
                    Drawable b0 = jwb.b0(M, jwb.w0(i5, resourceProvider));
                    dxb M2 = hxb.M(i5);
                    frameLayout2.setBackground(b0);
                    hxb.j(frameLayout2, b0, M2, null, resourceProvider);
                    lf0 lf0Var = new lf0(context);
                    lf0Var.setRoundRadius(am.M(14.0f));
                    lf0Var.getImageReceiver().B0 = true;
                    zc0 zc0Var = new zc0((ewb) null);
                    int[] iArr2 = {djc.t0};
                    TLRPC.User f = djc.h(iArr2[0]).f();
                    zc0Var.q(f);
                    lf0Var.g(f, zc0Var);
                    frameLayout2.addView(lf0Var, b1f.e(28, 28, ru7.z1));
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    hxb.s(imageView, jwb.r5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    imageView.setImageResource(R.drawable.arrows_select);
                    frameLayout2.addView(imageView, b1f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                    frameLayout.addView(frameLayout2, b1f.e(52, 28, 17));
                    frameLayout.setPadding(am.M(8.0f), am.M(4.0f), am.M(8.0f), 0);
                    h5dVar.addView(frameLayout, b1f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                    n7f.a(frameLayout);
                    if (arrayList.size() <= 1) {
                        frameLayout.setVisibility(8);
                    }
                    LinearLayout j = gp9.j(context, 1);
                    h5dVar.addView(j, b1f.e(-1, -1, ru7.D1));
                    lf0 lf0Var2 = new lf0(context);
                    j.addView(lf0Var2, b1f.s(ru7.N1, ru7.N1, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                    rx6.d0(i3).f2(lf0Var2, "Utya3D", "😎", "130_130");
                    int i6 = jwb.j5;
                    TextView b = e9f.b(context, 20.0f, i6, true, resourceProvider);
                    gp9.q(b, 17, null, 2131742421);
                    j.addView(b, b1f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                    TextView b2 = e9f.b(context, 14.0f, i6, false, null);
                    gp9.q(b2, 17, null, 2131742422);
                    j.addView(b2, b1f.t(-1, -2, 49, 32, 0, 32, 24));
                    l61 i7 = gwb.i(24, resourceProvider, context, true);
                    i7.setText(jh6.M0(2131747912, null));
                    j.addView(i7, b1f.t(-1, 48, 7, 12, 12, 12, 8));
                    int i8 = jwb.a7;
                    h.p0(i8);
                    h.H(i8);
                    frameLayout.setOnClickListener(new qg(h, frameLayout2, arrayList, iArr2, zc0Var, lf0Var, (byte) 5));
                    i7.setOnClickListener(new tib(i7, iArr2, (byte) 26));
                    i5d.c = h;
                    h.show();
                    return;
                }
                return;
            case 10:
                p6d p6dVar = (p6d) this.b;
                o6d o6dVar = (o6d) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                p6dVar.getClass();
                if (p6d.f != null) {
                    boolean z2 = (o6dVar.d <= 0 || o6dVar.e <= 0) && bitmap2 != null;
                    if (bitmap2 != null) {
                        p6dVar.d.put(o6dVar.b, bitmap2);
                        if (z2) {
                            int i9 = o6dVar.d;
                            int i10 = o6dVar.e;
                            if (i9 == 0) {
                                if (i10 == 0) {
                                    o6dVar.d = bitmap2.getWidth();
                                    o6dVar.e = bitmap2.getHeight();
                                } else {
                                    o6dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * o6dVar.e);
                                }
                            } else if (i10 == 0) {
                                o6dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * o6dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) p6d.f.remove(o6dVar.b);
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
            case 11:
                o7d o7dVar = (o7d) this.b;
                WebView webView = (WebView) this.c;
                r06 r06Var = (r06) this.d;
                synchronized (o7dVar.a) {
                    if (o7dVar.u || o7dVar.o != webView || o7dVar.p != r06Var || o7dVar.r) {
                        return;
                    }
                    if (o7dVar.s) {
                        lf4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                        o7dVar.q();
                        return;
                    } else {
                        o7dVar.s = true;
                        lf4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        o7dVar.h();
                        return;
                    }
                }
            default:
                ((x) this.b).q((n9d) this.c, (String) this.d);
                return;
        }
    }

    public /* synthetic */ nyc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
