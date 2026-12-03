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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lyc(jic jicVar, String str, String str2) {
        this.a = (byte) 1;
        this.b = jicVar;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i = 0;
        switch (this.a) {
            case 0:
                ((jic) this.b).a((Long) this.d, (String) this.c);
                return;
            case 1:
                ((jic) this.b).a((String) this.c, (String) this.d);
                return;
            case 2:
                ((WalletEngine2) this.d).lambda$previewTonConnect$2((s85) this.c, (jic) this.b);
                return;
            case 3:
                dzc dzcVar = (dzc) this.b;
                int[] iArr = (int[]) this.d;
                Bitmap bitmap = (Bitmap) this.c;
                dzcVar.C = false;
                ezc ezcVar = dzcVar.d0;
                boolean z = ezcVar.b1;
                lxc lxcVar = ezcVar.c;
                if (z) {
                    return;
                }
                if (dzcVar.u == null) {
                    dzcVar.u = Bitmap.createBitmap(es7.K4, es7.K4, Bitmap.Config.ARGB_8888);
                    if (lxcVar.isShown() && lxcVar.getAlpha() > 0.0f) {
                        czc czcVar = dzcVar.r;
                        czcVar.a(0.0f);
                        czcVar.b = 1.0f;
                    }
                }
                dzcVar.u.setPixels(iArr, 0, es7.K4, 0, 0, es7.K4, es7.K4);
                if (bitmap != null && dzcVar.w == null) {
                    dzcVar.w = bitmap;
                }
                if (dzcVar.D) {
                    dzcVar.c();
                }
                ezcVar.h0();
                return;
            case 4:
                nzc nzcVar = (nzc) this.b;
                c cVar = (c) this.d;
                k65 k65Var = (k65) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nzcVar.getResourceProvider(), nzcVar.getParentActivity());
                alertDialog$Builder.a.S = qf6.M0(2131742765, null);
                alertDialog$Builder.a.U = qf6.M0(2131742768, null);
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.j(qf6.M0(2131742770, null), new o98((Object) nzcVar, (Object) cVar, (Object) k65Var, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 5:
                y1d y1dVar = (y1d) this.b;
                x1d x1dVar = (x1d) this.d;
                pl.e3(new w1d(y1dVar, x1dVar, a2d.e(x1dVar.a, new tdb((File) this.c, (byte) 5))));
                return;
            case 6:
                String str = (String) this.c;
                String str2 = (String) this.b;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        ve4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    ve4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = b3d.a;
                    ve4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    b3d.d = null;
                    ly0 ly0Var = b3d.c;
                    if (ly0Var != null) {
                        ly0Var.dismiss();
                        b3d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = op8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                ve4.b(p.toString());
                BigInteger bigInteger2 = b3d.a;
                if (bArr.length != 272) {
                    ve4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                sn2 sn2Var = b3d.d;
                if (sn2Var != null && Arrays.equals((byte[]) sn2Var.b, copyOfRange)) {
                    ve4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                ve4.b("wear-auth: new session " + b3d.c(copyOfRange) + " from " + str2);
                b3d.d = new sn2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.H1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S = LaunchActivity.S();
                    stb resourceProvider = S != null ? S.getResourceProvider() : null;
                    ly0 ly0Var2 = b3d.c;
                    if (ly0Var2 != null) {
                        ly0Var2.dismiss();
                        b3d.c = null;
                    }
                    ly0 g = ep9.g(1, resourceProvider, context, false);
                    a3d a3dVar = new a3d(context);
                    g.N = a3dVar;
                    int i3 = ygc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (ygc.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new ysa((byte) 15));
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    FrameLayout frameLayout = new FrameLayout(context);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    int M = pl.M(14.0f);
                    int i5 = wtb.i5;
                    Drawable b0 = wtb.b0(M, wtb.v0(i5, resourceProvider));
                    qub M2 = uub.M(i5);
                    frameLayout2.setBackground(b0);
                    uub.j(frameLayout2, b0, M2, null, resourceProvider);
                    bf0 bf0Var = new bf0(context);
                    bf0Var.setRoundRadius(pl.M(14.0f));
                    bf0Var.getImageReceiver().B0 = true;
                    pc0 pc0Var = new pc0((stb) null);
                    int[] iArr2 = {ygc.t0};
                    TLRPC.User f = ygc.h(iArr2[0]).f();
                    pc0Var.q(f);
                    bf0Var.g(f, pc0Var);
                    frameLayout2.addView(bf0Var, sye.e(28, 28, es7.z1));
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    uub.s(imageView, wtb.r5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    imageView.setImageResource(R.drawable.arrows_select);
                    frameLayout2.addView(imageView, sye.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                    frameLayout.addView(frameLayout2, sye.e(52, 28, 17));
                    frameLayout.setPadding(pl.M(8.0f), pl.M(4.0f), pl.M(8.0f), 0);
                    a3dVar.addView(frameLayout, sye.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                    d5f.a(frameLayout);
                    if (arrayList.size() <= 1) {
                        frameLayout.setVisibility(8);
                    }
                    LinearLayout i6 = ep9.i(context, 1);
                    a3dVar.addView(i6, sye.e(-1, -1, es7.D1));
                    bf0 bf0Var2 = new bf0(context);
                    i6.addView(bf0Var2, sye.s(es7.N1, es7.N1, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                    iw6.d0(i3).f2(bf0Var2, "Utya3D", "😎", "130_130");
                    int i7 = wtb.j5;
                    TextView b = t6f.b(context, 20.0f, i7, true, resourceProvider);
                    ep9.p(b, 17, null, 2131742485);
                    i6.addView(b, sye.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                    TextView b2 = t6f.b(context, 14.0f, i7, false, null);
                    ep9.p(b2, 17, null, 2131742486);
                    i6.addView(b2, sye.t(-1, -2, 49, 32, 0, 32, 24));
                    b61 i8 = zzb.i(24, resourceProvider, context, true);
                    i8.setText(qf6.M0(2131747968, null));
                    i6.addView(i8, sye.t(-1, 48, 7, 12, 12, 12, 8));
                    int i9 = wtb.a7;
                    g.p0(i9);
                    g.I(i9);
                    frameLayout.setOnClickListener(new fg(g, frameLayout2, arrayList, iArr2, pc0Var, bf0Var, (byte) 5));
                    i8.setOnClickListener(new aob(i8, iArr2, (byte) 25));
                    b3d.c = g;
                    g.show();
                    return;
                }
                return;
            case 7:
                j4d j4dVar = (j4d) this.b;
                i4d i4dVar = (i4d) this.d;
                Bitmap bitmap2 = (Bitmap) this.c;
                j4dVar.getClass();
                if (j4d.f != null) {
                    boolean z2 = (i4dVar.d <= 0 || i4dVar.e <= 0) && bitmap2 != null;
                    if (bitmap2 != null) {
                        j4dVar.d.put(i4dVar.b, bitmap2);
                        if (z2) {
                            int i10 = i4dVar.d;
                            int i11 = i4dVar.e;
                            if (i10 == 0) {
                                if (i11 == 0) {
                                    i4dVar.d = bitmap2.getWidth();
                                    i4dVar.e = bitmap2.getHeight();
                                } else {
                                    i4dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * i4dVar.e);
                                }
                            } else if (i11 == 0) {
                                i4dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * i4dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) j4d.f.remove(i4dVar.b);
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
                h5d h5dVar = (h5d) this.b;
                WebView webView = (WebView) this.d;
                az5 az5Var = (az5) this.c;
                synchronized (h5dVar.a) {
                    if (h5dVar.u || h5dVar.o != webView || h5dVar.p != az5Var || h5dVar.r) {
                        return;
                    }
                    if (h5dVar.s) {
                        ve4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                        h5dVar.q();
                        return;
                    } else {
                        h5dVar.s = true;
                        ve4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        h5dVar.h();
                        return;
                    }
                }
            default:
                ((x) this.b).q((f7d) this.d, (String) this.c);
                return;
        }
    }

    public /* synthetic */ lyc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    public /* synthetic */ lyc(WalletEngine2 walletEngine2, s85 s85Var, jic jicVar) {
        this.a = (byte) 2;
        this.d = walletEngine2;
        this.c = s85Var;
        this.b = jicVar;
    }

    public /* synthetic */ lyc(byte[] bArr, String str, String str2) {
        this.a = (byte) 6;
        this.c = str;
        this.b = str2;
        this.d = bArr;
    }
}
