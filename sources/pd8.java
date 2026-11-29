// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pd8 extends d6 {
    public final /* synthetic */ wqb a;
    public final /* synthetic */ PhotoViewer b;

    public pd8(PhotoViewer photoViewer, wqb wqbVar) {
        this.b = photoViewer;
        this.a = wqbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006d A[RETURN] */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        PhotoViewer photoViewer = this.b;
        if (photoViewer.S4 == null && photoViewer.a5 == null) {
            if (photoViewer.Z4 != null) {
                ad4.G(photoViewer.U);
                ep5 ep5Var = photoViewer.Z4;
                File J = ad4.J(ep5Var == null ? null : ep5Var.f, PhotoViewer.o0(ep5Var), photoViewer.y5 != 0 || photoViewer.A5, true);
                File file = new File(ad4.z(4), J.getName());
                ad4.G(photoViewer.U);
                ep5 ep5Var2 = photoViewer.Z4;
                File J2 = ad4.J(ep5Var2 != null ? ep5Var2.f : null, PhotoViewer.o0(ep5Var2), false, true);
                if (!J.exists() && !file.exists() && !J2.exists()) {
                    return false;
                }
            } else if (photoViewer.j7 == null) {
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x03da, code lost:
    
        if (bq1.t(r0) != false) goto L197;
     */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:342:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0224  */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference failed for: r9v55 */
    /* JADX WARN: Type inference failed for: r9v56, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v57 */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        s67 s67Var;
        TLObject tLObject;
        ep5 ep5Var;
        TLRPC.Photo photo;
        ns1 ns1Var;
        View findViewWithTag;
        boolean z;
        CharSequence c0;
        ep5 ep5Var2;
        s67 s67Var2;
        s67 s67Var3;
        String str;
        int i2;
        TextView textView;
        long A0;
        TLRPC.Chat N0;
        TLRPC.User user;
        ViewGroup viewGroup;
        int i3;
        of8 of8Var;
        boolean z2;
        ArrayList arrayList;
        zv1 zv1Var;
        String str2;
        boolean z3;
        s67 s67Var4;
        TLRPC.Message message;
        String str3;
        String str4;
        n67 n67Var;
        File file;
        ?? r9;
        boolean a;
        boolean z4;
        boolean z5 = true;
        z5 = true;
        z5 = true;
        if (i == -1) {
            re8 re8Var = this.b.M1;
            if (re8Var == null || !re8Var.p0()) {
                boolean K0 = this.b.K0();
                PhotoViewer photoViewer = this.b;
                if (K0) {
                    photoViewer.x(false);
                    return;
                } else {
                    photoViewer.z(true, false);
                    return;
                }
            }
            return;
        }
        final byte b = 0;
        String str5 = null;
        r13 = null;
        File file2 = null;
        n67 n67Var2 = null;
        if (i == 2) {
            PhotoViewer photoViewer2 = this.b;
            if (photoViewer2.j7 != null && !photoViewer2.l2) {
                return;
            }
            if ((Build.VERSION.SDK_INT <= 28 || f21.b) && photoViewer2.E.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.b.E.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            final ArrayList arrayList2 = new ArrayList(1);
            PhotoViewer photoViewer3 = this.b;
            zv1 zv1Var2 = photoViewer3.k4;
            if (zv1Var2 != null) {
                str4 = "AllNMedia";
                n67Var = zv1Var2.T6(photoViewer3.S4.c1());
            } else {
                str4 = "AllNMedia";
                n67Var = null;
            }
            if (n67Var != null) {
                arrayList2.addAll(n67Var.d);
            } else {
                arrayList2.add(this.b.S4);
            }
            if (arrayList2.size() > 1) {
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    s67 s67Var5 = (s67) arrayList2.get(i4);
                    if (s67Var5.D3()) {
                        z8 = true;
                    } else if (s67Var5.G4()) {
                        z6 = true;
                    } else {
                        z7 = true;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.E, this.a);
                alertDialog$Builder.k(nd6.M0(2131745637, "SaveGroupMedia"));
                alertDialog$Builder.f(nd6.M0(2131745636, "SaveGroupMediaMessage"));
                alertDialog$Builder.a.J = brb.gh;
                s67 s67Var6 = this.b.S4;
                String M0 = (s67Var6 == null || !s67Var6.G4() || this.b.S4.D3()) ? nd6.M0(2131743762, "ThisPhoto") : nd6.M0(2131743763, "ThisMedia");
                final byte b2 = true ? (byte) 1 : (byte) 0;
                alertDialog$Builder.g(M0, new fe(this) { // from class: hd8
                    public final /* synthetic */ pd8 b;

                    {
                        this.b = this;
                    }

                    @Override // fe
                    public final void v(ie ieVar, int i5) {
                        File M;
                        byte b3 = b2;
                        pd8 pd8Var = this.b;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList3 = new ArrayList(1);
                                PhotoViewer photoViewer4 = pd8Var.b;
                                arrayList3.add(photoViewer4.S4);
                                photoViewer4.j2(arrayList3);
                                break;
                            default:
                                PhotoViewer photoViewer5 = pd8Var.b;
                                s67 s67Var7 = photoViewer5.S4;
                                if (s67Var7 != null) {
                                    File file3 = null;
                                    if ((s67.n1(s67Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && s67.n1(photoViewer5.S4.k).webpage != null && s67.n1(photoViewer5.S4.k).webpage.document == null) {
                                        TLObject n0 = photoViewer5.n0(photoViewer5.O4, null);
                                        ad4.G(photoViewer5.U);
                                        M = ad4.J(n0, null, true, true);
                                    } else {
                                        ad4.G(photoViewer5.U);
                                        M = ad4.M(photoViewer5.S4.k, false, true);
                                    }
                                    boolean K4 = s67.K4(photoViewer5.S4.k);
                                    boolean D3 = photoViewer5.S4.D3();
                                    if (D3) {
                                        TLRPC.Document document = s67.n1(photoViewer5.S4.k) != null ? s67.n1(photoViewer5.S4.k).document : null;
                                        if (document != null) {
                                            ad4.G(photoViewer5.U);
                                            File J = ad4.J(document, null, false, true);
                                            if (J == null || !J.exists()) {
                                                ad4.G(photoViewer5.U);
                                                file3 = ad4.J(document, null, true, true);
                                            } else {
                                                file3 = J;
                                            }
                                        }
                                    }
                                    if (!D3) {
                                        if (M != null && M.exists()) {
                                            MediaController.g0(M.toString(), photoViewer5.E, K4 ? 1 : 0, null, null, new kd8(pd8Var, K4, (byte) 0));
                                            break;
                                        } else {
                                            photoViewer5.d2();
                                            break;
                                        }
                                    } else if (M != null && M.exists() && file3 != null && file3.exists()) {
                                        MediaController.f0(M.toString(), file3.toString(), photoViewer5.E, new gd8(pd8Var, (byte) 1));
                                        break;
                                    } else {
                                        photoViewer5.d2();
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                String G = (z6 || z8) ? nd6.G(arrayList2.size(), str4, new Object[0]) : nd6.G(arrayList2.size(), "AllNPhotos", new Object[0]);
                final boolean z9 = z6;
                final boolean z10 = z7;
                final boolean z11 = z8;
                alertDialog$Builder.j(G, new fe() { // from class: md8
                    /* JADX WARN: Type inference failed for: r1v0, types: [id8] */
                    @Override // fe
                    public final void v(ie ieVar, int i5) {
                        File M;
                        final pd8 pd8Var = pd8.this;
                        PhotoViewer photoViewer4 = pd8Var.b;
                        final byte b3 = 1;
                        final int[] iArr = new int[1];
                        final int[] iArr2 = new int[1];
                        final boolean z12 = z9;
                        final boolean z13 = z10;
                        final boolean z14 = z11;
                        final ?? r1 = new Runnable() { // from class: id8
                            @Override // java.lang.Runnable
                            public final void run() {
                                int[] iArr3 = iArr2;
                                int i6 = iArr3[0] + 1;
                                iArr3[0] = i6;
                                int i7 = iArr[0];
                                if (i6 == i7) {
                                    kf8 kf8Var = pd8.this.b.f0;
                                    boolean z15 = z12;
                                    int i8 = (z13 ? 1 : 0) + (z15 ? 1 : 0);
                                    boolean z16 = z14;
                                    new d41(kf8Var, null).m(i8 + (z16 ? 1 : 0) > 1 ? c41.w : z16 ? i7 > 1 ? c41.s : c41.r : z15 ? i7 > 1 ? c41.n : c41.h : i7 > 1 ? c41.f : c41.e, i7, -115203550, -1, null).j();
                                }
                            }
                        };
                        final byte b4 = 0;
                        int i6 = 0;
                        while (true) {
                            ArrayList arrayList3 = arrayList2;
                            if (i6 >= arrayList3.size()) {
                                return;
                            }
                            s67 s67Var7 = (s67) arrayList3.get(i6);
                            if (s67Var7 != null) {
                                File file3 = null;
                                if ((s67.n1(s67Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && s67.n1(s67Var7.k).webpage != null && s67.n1(s67Var7.k).webpage.document == null) {
                                    ad4.G(photoViewer4.U);
                                    M = ad4.J(photoViewer4.n0(photoViewer4.O4, null), null, true, true);
                                } else {
                                    ad4.G(photoViewer4.U);
                                    M = ad4.M(s67Var7.k, false, true);
                                }
                                boolean K4 = s67.K4(s67Var7.k);
                                boolean D3 = s67Var7.D3();
                                if (D3) {
                                    TLRPC.Document document = s67.n1(s67Var7.k) != null ? s67.n1(s67Var7.k).document : null;
                                    if (document != null) {
                                        ad4.G(photoViewer4.U);
                                        File J = ad4.J(document, null, false, true);
                                        if (J == null || !J.exists()) {
                                            ad4.G(photoViewer4.U);
                                            file3 = ad4.J(document, null, true, true);
                                        } else {
                                            file3 = J;
                                        }
                                    }
                                }
                                if (D3 && M != null && M.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    if (file3 == null || !file3.exists()) {
                                        MediaController.g0(M.toString(), photoViewer4.E, 0, null, null, new rfc() { // from class: jd8
                                            @Override // rfc
                                            public final void a(Object obj) {
                                                byte b5 = b3;
                                                id8 id8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        hm.c3(id8Var);
                                                        break;
                                                    case 1:
                                                        hm.c3(id8Var);
                                                        break;
                                                    default:
                                                        hm.c3(id8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        MediaController.f0(M.toString(), file3.toString(), photoViewer4.E, new rfc() { // from class: jd8
                                            @Override // rfc
                                            public final void a(Object obj) {
                                                byte b5 = b4;
                                                id8 id8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        hm.c3(id8Var);
                                                        break;
                                                    case 1:
                                                        hm.c3(id8Var);
                                                        break;
                                                    default:
                                                        hm.c3(id8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                } else if (!D3 && M != null && M.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    final byte b5 = 2;
                                    MediaController.g0(M.toString(), photoViewer4.E, K4 ? 1 : 0, null, null, new rfc() { // from class: jd8
                                        @Override // rfc
                                        public final void a(Object obj) {
                                            byte b52 = b5;
                                            id8 id8Var = r1;
                                            switch (b52) {
                                                case 0:
                                                    hm.c3(id8Var);
                                                    break;
                                                case 1:
                                                    hm.c3(id8Var);
                                                    break;
                                                default:
                                                    hm.c3(id8Var);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            i6++;
                        }
                    }
                });
                alertDialog$Builder.h(nd6.M0(2131752538, "Cancel"), new pw7((byte) 26));
                ie ieVar = alertDialog$Builder.a;
                ieVar.j(this.b.y0(brb.lh));
                ieVar.show();
                View c = ieVar.c(-3);
                if (c instanceof TextView) {
                    int i5 = brb.q7;
                    asb.X((TextView) c, i5, this.b.w2);
                    c.setBackground(brb.H0(hm.L(3.0f), this.b.y0(i5)));
                    ViewGroup viewGroup2 = ieVar.u0;
                    if ((viewGroup2 instanceof LinearLayout) && ((LinearLayout) viewGroup2).getOrientation() == 1) {
                        c.bringToFront();
                    }
                }
                ieVar.o(this.b.y0(brb.Yg));
                return;
            }
            PhotoViewer photoViewer4 = this.b;
            s67 s67Var7 = photoViewer4.S4;
            if (s67Var7 == null) {
                ep5 ep5Var3 = photoViewer4.Z4;
                if (ep5Var3 != null) {
                    String o0 = PhotoViewer.o0(ep5Var3);
                    ad4.G(this.b.U);
                    PhotoViewer photoViewer5 = this.b;
                    ep5 ep5Var4 = photoViewer5.Z4;
                    File J = ad4.J(ep5Var4 == null ? null : ep5Var4.f, o0, photoViewer5.y5 != 0 || photoViewer5.A5, true);
                    if (J != null && !J.exists()) {
                        ad4.G(this.b.U);
                        ep5 ep5Var5 = this.b.Z4;
                        J = ad4.J(ep5Var5 == null ? null : ep5Var5.f, o0, false, true);
                    }
                    if (o0 != null) {
                        o0 = o0.toLowerCase();
                    }
                    r9 = o0 != null && (o0.equals("webm") || o0.equals("mp4") || o0.equals("gif"));
                    file = J;
                } else {
                    lf8 lf8Var = photoViewer4.j7;
                    if (lf8Var != null) {
                        file = lf8Var.b(photoViewer4.O4);
                        PhotoViewer photoViewer6 = this.b;
                        a = photoViewer6.j7.a(photoViewer6.O4);
                    } else {
                        file = null;
                        r9 = 0;
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(ad4.z(4), file.getName());
                }
                s67 s67Var8 = this.b.S4;
                z4 = s67Var8 == null && s67Var8.D3();
                if (z4) {
                    TLRPC.Document document = s67.n1(this.b.S4.k) != null ? s67.n1(this.b.S4.k).document : null;
                    if (document != null) {
                        ad4.G(this.b.U);
                        file2 = ad4.K(document, false);
                        if (file2 == null || !file2.exists()) {
                            ad4.G(this.b.U);
                            file2 = ad4.K(document, true);
                        }
                    }
                }
                if (z4) {
                    if (file == null || !file.exists()) {
                        this.b.d2();
                        return;
                    } else {
                        MediaController.g0(file.toString(), this.b.E, r9, null, null, new kd8(this, r9, true ? (byte) 1 : (byte) 0));
                        return;
                    }
                }
                if (file == null || !file.exists() || file2 == null || !file2.exists()) {
                    this.b.d2();
                    return;
                } else {
                    MediaController.f0(file.toString(), file2.toString(), this.b.E, new gd8(this, b));
                    return;
                }
            }
            if ((s67.n1(s67Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && s67.n1(this.b.S4.k).webpage != null && s67.n1(this.b.S4.k).webpage.document == null) {
                PhotoViewer photoViewer7 = this.b;
                TLObject n0 = photoViewer7.n0(photoViewer7.O4, null);
                ad4.G(this.b.U);
                file = ad4.K(n0, true);
                if (!file.exists()) {
                    file = new File(ad4.z(4), file.getName());
                }
            } else {
                ad4.G(this.b.U);
                file = ad4.L(this.b.S4.k);
            }
            a = this.b.S4.G4();
            r9 = a;
            if (file != null) {
                file = new File(ad4.z(4), file.getName());
            }
            s67 s67Var82 = this.b.S4;
            if (s67Var82 == null) {
            }
            if (z4) {
            }
            if (z4) {
            }
        } else {
            if (i == 24) {
                si2 C = si2.C();
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                C.R(photoViewer8.k0());
                this.b.H0.performClick();
                return;
            }
            if (i == 3) {
                PhotoViewer photoViewer9 = this.b;
                if (photoViewer9.D5 != 0) {
                    photoViewer9.r4 = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", this.b.D5);
                    co6 co6Var = new co6(bundle, null);
                    PhotoViewer photoViewer10 = this.b;
                    zv1 zv1Var3 = photoViewer10.k4;
                    if (zv1Var3 != null) {
                        co6Var.c = zv1Var3.r8;
                    }
                    photoViewer10.z(false, false);
                    Activity activity = this.b.E;
                    if (activity instanceof LaunchActivity) {
                        ((LaunchActivity) activity).u0(co6Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 5 || i == 21) {
                if (this.b.S4 != null) {
                    Bundle bundle2 = new Bundle();
                    PhotoViewer photoViewer11 = this.b;
                    long j = photoViewer11.D5;
                    s67 s67Var9 = photoViewer11.S4;
                    if (s67Var9 != null) {
                        j = s67Var9.A0();
                    }
                    if (fh3.B(j)) {
                        bundle2.putInt("enc_id", fh3.h(j));
                    } else if (fh3.D(j)) {
                        bundle2.putLong("user_id", j);
                    } else {
                        TLRPC.Chat N02 = ye7.t1(this.b.U).N0(Long.valueOf(-j));
                        if (N02 != null && N02.migrated_to != null) {
                            bundle2.putLong("migrated_to", j);
                            j = -N02.migrated_to.channel_id;
                        }
                        bundle2.putLong("chat_id", -j);
                    }
                    bundle2.putInt("message_id", this.b.S4.e1());
                    if (i == 21) {
                        bundle2.putInt("reply_to", this.b.S4.e1());
                    }
                    op7.f(this.b.U).k(op7.s, new Object[0]);
                    Activity activity2 = this.b.E;
                    if (activity2 instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) activity2;
                        boolean z12 = launchActivity.R() > 1 || hm.O1();
                        zv1 zv1Var4 = new zv1(bundle2);
                        of8 of8Var2 = this.b.d;
                        if (of8Var2 != null) {
                            of8Var2.Y(zv1Var4);
                        }
                        launchActivity.u0(zv1Var4, z12, true);
                    }
                    this.b.z(false, false);
                    PhotoViewer photoViewer12 = this.b;
                    photoViewer12.S4 = null;
                    VideoAds videoAds = photoViewer12.T4;
                    if (videoAds != null) {
                        videoAds.stop();
                        this.b.T4 = null;
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 25) {
                PhotoViewer photoViewer13 = this.b;
                if (photoViewer13.l4 == null || photoViewer13.d == null || (s67Var4 = photoViewer13.S4) == null || (message = s67Var4.k) == null) {
                    return;
                }
                if (!TextUtils.isEmpty(message.attachPath)) {
                    str3 = this.b.S4.k.attachPath;
                    if (!TextUtils.isEmpty(str3)) {
                    }
                }
                str3 = null;
                if (TextUtils.isEmpty(str3)) {
                    ad4.G(this.b.U);
                    File N = ad4.N(this.b.S4.k);
                    if (N != null && N.exists()) {
                        str3 = N.getAbsolutePath();
                    }
                }
                String str6 = str3;
                if (TextUtils.isEmpty(str6)) {
                    return;
                }
                zv1 zv1Var5 = this.b.k4;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new lq6(0, str6, 0, false, 0, 0));
                this.b.o1(arrayList3, 0, 11, false, new nd8(), zv1Var5);
                this.b.U(null, null, false, null);
                this.b.u1();
                xx2.e().T = null;
                return;
            }
            if (i == 4) {
                PhotoViewer photoViewer14 = this.b;
                s67 s67Var10 = photoViewer14.S4;
                if (s67Var10 == null || !(photoViewer14.E instanceof LaunchActivity)) {
                    return;
                }
                if (!s67Var10.r1) {
                    long A02 = s67Var10.A0();
                    if (fh3.y(A02)) {
                        z2 = de2.V(ye7.t1(this.b.U).N0(Long.valueOf(-A02)));
                        PhotoViewer photoViewer15 = this.b;
                        ((LaunchActivity) photoViewer15.E).N0(photoViewer15.S4.K1);
                        arrayList = new ArrayList(1);
                        PhotoViewer photoViewer16 = this.b;
                        zv1Var = photoViewer16.k4;
                        if (zv1Var == null) {
                            str2 = "AllNPhotos";
                            n67Var2 = zv1Var.T6(photoViewer16.S4.c1());
                        } else {
                            str2 = "AllNPhotos";
                        }
                        if (n67Var2 == null) {
                            arrayList.addAll(n67Var2.d);
                        } else {
                            arrayList.add(this.b.S4);
                        }
                        if (!z2 && arrayList.size() <= 1) {
                            this.b.j2(arrayList);
                            return;
                        }
                        if (arrayList.size() > 1) {
                            Bundle bundle3 = new Bundle();
                            bundle3.putBoolean("onlySelect", true);
                            bundle3.putBoolean("canSelectTopics", true);
                            bundle3.putInt("dialogsType", 3);
                            bl3 bl3Var = new bl3(bundle3);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(this.b.S4);
                            PhotoViewer photoViewer17 = this.b;
                            bl3Var.E2 = new w68(this, arrayList4, photoViewer17.k4, (byte) 2);
                            ((LaunchActivity) photoViewer17.E).u0(bl3Var, false, true);
                            this.b.z(false, false);
                            return;
                        }
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            if (!((s67) arrayList.get(i6)).Q3() || ((s67) arrayList.get(i6)).G4()) {
                                z3 = false;
                                break;
                            }
                        }
                        z3 = true;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this.b.E, this.a);
                        alertDialog$Builder2.k(nd6.M0(2131750513, "ForwardGroupMedia"));
                        alertDialog$Builder2.f(nd6.M0(2131750512, "ForwardGroupMediaMessage"));
                        alertDialog$Builder2.a.J = brb.gh;
                        alertDialog$Builder2.g(z3 ? nd6.M0(2131743762, "ThisPhoto") : nd6.M0(2131743763, "ThisMedia"), new fe(this) { // from class: hd8
                            public final /* synthetic */ pd8 b;

                            {
                                this.b = this;
                            }

                            @Override // fe
                            public final void v(ie ieVar2, int i52) {
                                File M;
                                byte b3 = b;
                                pd8 pd8Var = this.b;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList32 = new ArrayList(1);
                                        PhotoViewer photoViewer42 = pd8Var.b;
                                        arrayList32.add(photoViewer42.S4);
                                        photoViewer42.j2(arrayList32);
                                        break;
                                    default:
                                        PhotoViewer photoViewer52 = pd8Var.b;
                                        s67 s67Var72 = photoViewer52.S4;
                                        if (s67Var72 != null) {
                                            File file3 = null;
                                            if ((s67.n1(s67Var72.k) instanceof TLRPC.TL_messageMediaWebPage) && s67.n1(photoViewer52.S4.k).webpage != null && s67.n1(photoViewer52.S4.k).webpage.document == null) {
                                                TLObject n02 = photoViewer52.n0(photoViewer52.O4, null);
                                                ad4.G(photoViewer52.U);
                                                M = ad4.J(n02, null, true, true);
                                            } else {
                                                ad4.G(photoViewer52.U);
                                                M = ad4.M(photoViewer52.S4.k, false, true);
                                            }
                                            boolean K4 = s67.K4(photoViewer52.S4.k);
                                            boolean D3 = photoViewer52.S4.D3();
                                            if (D3) {
                                                TLRPC.Document document2 = s67.n1(photoViewer52.S4.k) != null ? s67.n1(photoViewer52.S4.k).document : null;
                                                if (document2 != null) {
                                                    ad4.G(photoViewer52.U);
                                                    File J2 = ad4.J(document2, null, false, true);
                                                    if (J2 == null || !J2.exists()) {
                                                        ad4.G(photoViewer52.U);
                                                        file3 = ad4.J(document2, null, true, true);
                                                    } else {
                                                        file3 = J2;
                                                    }
                                                }
                                            }
                                            if (!D3) {
                                                if (M != null && M.exists()) {
                                                    MediaController.g0(M.toString(), photoViewer52.E, K4 ? 1 : 0, null, null, new kd8(pd8Var, K4, (byte) 0));
                                                    break;
                                                } else {
                                                    photoViewer52.d2();
                                                    break;
                                                }
                                            } else if (M != null && M.exists() && file3 != null && file3.exists()) {
                                                MediaController.f0(M.toString(), file3.toString(), photoViewer52.E, new gd8(pd8Var, (byte) 1));
                                                break;
                                            } else {
                                                photoViewer52.d2();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder2.j(z3 ? nd6.G(arrayList.size(), str2, new Object[0]) : nd6.G(arrayList.size(), "AllNMedia", new Object[0]), new va8(this, arrayList, (byte) 4));
                        alertDialog$Builder2.h(nd6.M0(2131752538, "Cancel"), new pw7((byte) 27));
                        ie ieVar2 = alertDialog$Builder2.a;
                        ieVar2.j(this.b.y0(brb.lh));
                        ieVar2.show();
                        View c2 = ieVar2.c(-3);
                        if (c2 instanceof TextView) {
                            int i7 = brb.q7;
                            asb.X((TextView) c2, i7, this.b.w2);
                            c2.setBackground(brb.H0(hm.L(3.0f), this.b.y0(i7)));
                            ViewGroup viewGroup3 = ieVar2.u0;
                            if ((viewGroup3 instanceof LinearLayout) && ((LinearLayout) viewGroup3).getOrientation() == 1) {
                                c2.bringToFront();
                            }
                        }
                        ieVar2.o(this.b.y0(brb.Yg));
                        return;
                    }
                }
                z2 = false;
                PhotoViewer photoViewer152 = this.b;
                ((LaunchActivity) photoViewer152.E).N0(photoViewer152.S4.K1);
                arrayList = new ArrayList(1);
                PhotoViewer photoViewer162 = this.b;
                zv1Var = photoViewer162.k4;
                if (zv1Var == null) {
                }
                if (n67Var2 == null) {
                }
                if (!z2) {
                }
                if (arrayList.size() > 1) {
                }
            } else {
                if (i == 18) {
                    PhotoViewer photoViewer18 = this.b;
                    Drawable[] drawableArr2 = PhotoViewer.e9;
                    photoViewer18.i1();
                    return;
                }
                if (i == 26) {
                    PhotoViewer photoViewer19 = this.b;
                    if (photoViewer19.E == null || (of8Var = photoViewer19.d) == null) {
                        return;
                    }
                    of8Var.I();
                    this.b.z(true, false);
                    return;
                }
                if (i != 7) {
                    if (i == 9 || i == 16) {
                        PhotoViewer photoViewer20 = this.b;
                        Drawable[] drawableArr3 = PhotoViewer.e9;
                        photoViewer20.e1();
                        return;
                    }
                    if (i == 10) {
                        try {
                            PhotoViewer photoViewer21 = this.b;
                            if (photoViewer21.s4) {
                                m11.u(photoViewer21.E, s67.n1(photoViewer21.S4.k).webpage.url);
                                this.b.z(false, false);
                                return;
                            }
                            s67 s67Var11 = photoViewer21.S4;
                            if (s67Var11 == null) {
                                lf8 lf8Var2 = photoViewer21.j7;
                                if (lf8Var2 != null) {
                                    boolean t2 = hm.t2(lf8Var2.d(photoViewer21.O4), this.b.E);
                                    PhotoViewer photoViewer22 = this.b;
                                    if (t2) {
                                        photoViewer22.z(false, false);
                                        return;
                                    } else {
                                        photoViewer22.d2();
                                        return;
                                    }
                                }
                                return;
                            }
                            Activity activity3 = photoViewer21.E;
                            wqb wqbVar = this.a;
                            if (!s67Var11.G4() && !this.b.S4.Q3() && !this.b.S4.s4()) {
                                z5 = false;
                            }
                            boolean r2 = hm.r2(s67Var11, activity3, wqbVar, z5);
                            PhotoViewer photoViewer23 = this.b;
                            if (r2) {
                                photoViewer23.z(false, false);
                                return;
                            } else {
                                photoViewer23.d2();
                                return;
                            }
                        } catch (Exception e) {
                            fd4.f(e);
                            return;
                        }
                    }
                    if (i == 11 || i == 13) {
                        PhotoViewer photoViewer24 = this.b;
                        if (photoViewer24.E == null || (s67Var = photoViewer24.S4) == null) {
                            return;
                        }
                        boolean z13 = s67.n1(s67Var.k) instanceof TLRPC.TL_messageMediaPhoto;
                        s67 s67Var12 = this.b.S4;
                        if (z13) {
                            tLObject = s67.n1(s67Var12.k).photo;
                        } else if (!(s67.n1(s67Var12.k) instanceof TLRPC.TL_messageMediaDocument)) {
                            return;
                        } else {
                            tLObject = s67.n1(this.b.S4.k).document;
                        }
                        TLObject tLObject2 = tLObject;
                        PhotoViewer photoViewer25 = this.b;
                        PhotoViewer photoViewer26 = this.b;
                        photoViewer25.U3 = new od8(this, photoViewer26.E, photoViewer26.S4, tLObject2, this.a);
                        this.b.U3.show();
                        return;
                    }
                    byte b3 = 6;
                    if (i == 6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b.p0.b;
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(6)) == null || findViewWithTag.getVisibility() != 0) {
                            return;
                        }
                        PhotoViewer photoViewer27 = this.b;
                        if (!photoViewer27.s4) {
                            photoViewer27.r2();
                            return;
                        }
                        if (photoViewer27.g0.d()) {
                            if (PhotoViewer.l9 != null) {
                                PhotoViewer.l9.L();
                            }
                            this.b.J3 = true;
                            PhotoViewer.l9 = PhotoViewer.k9;
                            PhotoViewer.k9 = null;
                            PhotoViewer photoViewer28 = this.b;
                            photoViewer28.e = false;
                            photoViewer28.f = false;
                            pf8 pf8Var = photoViewer28.c5;
                            if (pf8Var != null) {
                                ImageReceiver imageReceiver = pf8Var.a;
                                if (!imageReceiver.R0) {
                                    imageReceiver.v0(true, true);
                                }
                            }
                            PhotoViewer photoViewer29 = this.b;
                            photoViewer29.l6 = 1.0f;
                            photoViewer29.f0.invalidate();
                            this.b.O();
                            return;
                        }
                        return;
                    }
                    if (i == 8) {
                        PhotoViewer photoViewer30 = this.b;
                        if (photoViewer30.S4 != null) {
                            ad4.G(photoViewer30.U).d(this.b.S4.F0());
                            this.b.w1(false);
                            this.b.j0.setTag(r2);
                            this.b.j0.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (i == 12) {
                        PhotoViewer photoViewer31 = this.b;
                        s67 s67Var13 = photoViewer31.S4;
                        if (s67Var13 != null) {
                            TLRPC.Document F0 = s67Var13.F0();
                            PhotoViewer photoViewer32 = this.b;
                            zv1 zv1Var6 = photoViewer32.k4;
                            if (zv1Var6 == null || (ns1Var = zv1Var6.a0) == null) {
                                iu6.d0(photoViewer32.U).c(F0, (int) (System.currentTimeMillis() / 1000), true);
                            } else {
                                ns1Var.i(F0);
                            }
                            ye7.t1(this.b.U).F4(this.b.S4, F0);
                        } else {
                            lf8 lf8Var3 = photoViewer31.j7;
                            if (lf8Var3 == null) {
                                return;
                            }
                            TLObject d = lf8Var3.d(photoViewer31.O4);
                            if (d instanceof TLRPC.Document) {
                                TLRPC.Document document2 = (TLRPC.Document) d;
                                iu6.d0(this.b.U).c(document2, (int) (System.currentTimeMillis() / 1000), true);
                                ye7.t1(this.b.U).F4(this.b.j7.g(), document2);
                            }
                        }
                        kf8 kf8Var = this.b.f0;
                        if (kf8Var != null) {
                            d41.a0(kf8Var, this.a).o(c41.E, this.a).j();
                            return;
                        }
                        return;
                    }
                    if (i != 14) {
                        if (i == 15) {
                            ad4.G(this.b.U);
                            ep5 ep5Var6 = this.b.Z4;
                            File J2 = ad4.J(ep5Var6 == null ? null : ep5Var6.f, PhotoViewer.o0(ep5Var6), true, true);
                            PhotoViewer photoViewer33 = this.b;
                            boolean z14 = photoViewer33.Z4.p == 2;
                            if (z14) {
                                ad4.G(photoViewer33.U);
                                ep5 ep5Var7 = this.b.Y4;
                                str5 = ad4.J(ep5Var7 != null ? ep5Var7.f : null, PhotoViewer.o0(ep5Var7), true, true).getAbsolutePath();
                            }
                            this.b.d.g(J2.getAbsolutePath(), str5, z14);
                            return;
                        }
                        if (i == 19) {
                            PhotoViewer photoViewer34 = this.b;
                            int i8 = photoViewer34.P4;
                            if (i8 < 0 || i8 >= photoViewer34.X6.size()) {
                                return;
                            }
                            PhotoViewer photoViewer35 = this.b;
                            s67 s67Var14 = (s67) photoViewer35.X6.get(photoViewer35.P4);
                            this.b.m5 = true;
                            final byte b4 = true ? (byte) 1 : (byte) 0;
                            hm.d3(new Runnable(this) { // from class: ld8
                                public final /* synthetic */ pd8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    pd8 pd8Var = this.b;
                                    switch (b5) {
                                        case 0:
                                            r7 r7Var = pd8Var.b.p0;
                                            if (r7Var != null) {
                                                r7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = pd8Var.b;
                                            photoViewer36.p0.u(19);
                                            photoViewer36.p0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = pd8Var.b;
                                            photoViewer37.p0.S(19);
                                            photoViewer37.p0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.F2();
                            ye7.t1(this.b.U).j4.L(s67Var14, new wc8(this.b, b3));
                            return;
                        }
                        if (i == 20) {
                            this.b.m5 = false;
                            final byte b5 = 2;
                            hm.d3(new Runnable(this) { // from class: ld8
                                public final /* synthetic */ pd8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    pd8 pd8Var = this.b;
                                    switch (b52) {
                                        case 0:
                                            r7 r7Var = pd8Var.b.p0;
                                            if (r7Var != null) {
                                                r7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = pd8Var.b;
                                            photoViewer36.p0.u(19);
                                            photoViewer36.p0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = pd8Var.b;
                                            photoViewer37.p0.S(19);
                                            photoViewer37.p0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.F2();
                            return;
                        }
                        if (i == 126) {
                            nic nicVar = this.b.l7;
                            if (nicVar != null) {
                                nicVar.d();
                                return;
                            }
                            return;
                        }
                        if (i != 22) {
                            if (i == 23) {
                                PhotoViewer photoViewer36 = this.b;
                                ep5 ep5Var8 = photoViewer36.Y4;
                                TLRPC.Photo photo2 = ((ep5Var8 == null || (photo = ep5Var8.l) == null) && ((ep5Var = photoViewer36.Z4) == null || (photo = ep5Var.l) == null)) ? null : photo;
                                if (photo2 != null) {
                                    jk.G(photoViewer36.U, photoViewer36.y5, new f73(), photoViewer36.E, photo2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        PhotoViewer photoViewer37 = this.b;
                        boolean z15 = !photoViewer37.Z2;
                        photoViewer37.Z2 = z15;
                        mic.m0(photoViewer37.S4, z15);
                        PhotoViewer photoViewer38 = this.b;
                        mic micVar = photoViewer38.G2;
                        if (micVar != null) {
                            micVar.r0(photoViewer38.Z2);
                        }
                        PhotoViewer photoViewer39 = this.b;
                        photoViewer39.t0.f(photoViewer39.Z2);
                        PhotoViewer photoViewer40 = this.b;
                        photoViewer40.t0.setSelectorColor(photoViewer40.Z2 ? 259241196 : 268435455);
                        return;
                    }
                    PhotoViewer photoViewer41 = this.b;
                    TLRPC.Photo photo3 = (TLRPC.Photo) photoViewer41.e7.get(photoViewer41.O4);
                    if (photo3 == null || photo3.sizes.isEmpty()) {
                        return;
                    }
                    TLRPC.PhotoSize u = ad4.u(800, photo3.sizes);
                    TLRPC.PhotoSize u2 = ad4.u(90, photo3.sizes);
                    aec h = aec.h(this.b.U);
                    PhotoViewer photoViewer42 = this.b;
                    if (photoViewer42.y5 == h.n) {
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = photo3.id;
                        tL_inputPhoto.access_hash = photo3.access_hash;
                        tL_inputPhoto.file_reference = photo3.file_reference;
                        ConnectionsManager.getInstance(this.b.U).sendRequest(tL_photos_updateProfilePhoto, new e85(this, h, photo3, (byte) 28));
                        TLRPC.User Y1 = ye7.t1(this.b.U).Y1(Long.valueOf(h.n));
                        if (Y1 != null) {
                            TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                            userProfilePhoto.photo_id = photo3.id;
                            userProfilePhoto.dc_id = photo3.dc_id;
                            userProfilePhoto.photo_small = u2.location;
                            userProfilePhoto.photo_big = u.location;
                            h.v(Y1);
                            h.u(true);
                            op7.f(this.b.U).k(op7.j0, new Object[0]);
                        }
                    } else {
                        TLRPC.Chat N03 = ye7.t1(photoViewer42.U).N0(Long.valueOf(-this.b.y5));
                        if (N03 == null) {
                            return;
                        }
                        TLRPC.TL_inputChatPhoto tL_inputChatPhoto = new TLRPC.TL_inputChatPhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto2 = new TLRPC.TL_inputPhoto();
                        tL_inputChatPhoto.id = tL_inputPhoto2;
                        tL_inputPhoto2.id = photo3.id;
                        tL_inputPhoto2.access_hash = photo3.access_hash;
                        tL_inputPhoto2.file_reference = photo3.file_reference;
                        ye7.t1(this.b.U).z(-this.b.y5, tL_inputChatPhoto, null, null, null, 0.0d, null, null, null, null);
                        TLRPC.ChatPhoto chatPhoto = N03.photo;
                        chatPhoto.dc_id = photo3.dc_id;
                        chatPhoto.photo_small = u2.location;
                        chatPhoto.photo_big = u.location;
                        op7.f(this.b.U).k(2, 2);
                    }
                    this.b.h7 = ep5.i(u, photo3);
                    PhotoViewer photoViewer43 = this.b;
                    photoViewer43.e7.remove(photoViewer43.O4);
                    this.b.e7.add(0, photo3);
                    PhotoViewer photoViewer44 = this.b;
                    ep5 ep5Var9 = (ep5) photoViewer44.Z6.get(photoViewer44.O4);
                    PhotoViewer photoViewer45 = this.b;
                    photoViewer45.Z6.remove(photoViewer45.O4);
                    this.b.Z6.add(0, ep5Var9);
                    PhotoViewer photoViewer46 = this.b;
                    ep5 ep5Var10 = (ep5) photoViewer46.a7.get(photoViewer46.O4);
                    PhotoViewer photoViewer47 = this.b;
                    photoViewer47.a7.remove(photoViewer47.O4);
                    this.b.a7.add(0, ep5Var10);
                    PhotoViewer photoViewer48 = this.b;
                    Long l = (Long) photoViewer48.b7.get(photoViewer48.O4);
                    PhotoViewer photoViewer49 = this.b;
                    photoViewer49.b7.remove(photoViewer49.O4);
                    this.b.b7.add(0, l);
                    PhotoViewer photoViewer50 = this.b;
                    TLRPC.Message message2 = (TLRPC.Message) photoViewer50.c7.get(photoViewer50.O4);
                    PhotoViewer photoViewer51 = this.b;
                    photoViewer51.c7.remove(photoViewer51.O4);
                    this.b.c7.add(0, message2);
                    he7 V0 = ye7.t1(this.b.U).V0(this.b.y5);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= V0.b.size()) {
                            break;
                        }
                        TLRPC.Photo photo4 = (TLRPC.Photo) V0.b.get(i9);
                        if (photo4 != null && photo4.id == photo3.id) {
                            V0.c(i9);
                            break;
                        }
                        i9++;
                    }
                    PhotoViewer photoViewer52 = this.b;
                    photoViewer52.O4 = -1;
                    photoViewer52.K1(0);
                    pf5 pf5Var = this.b.m1;
                    pf5Var.d.clear();
                    pf5Var.e.clear();
                    pf5Var.c.clear();
                    this.b.m1.b();
                    PhotoViewer photoViewer53 = this.b;
                    photoViewer53.o1.m(photoViewer53.y5, photoViewer53.Z4 == photoViewer53.Y4 ? null : 1, 22);
                    hm.d3(new Runnable(this) { // from class: ld8
                        public final /* synthetic */ pd8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b;
                            pd8 pd8Var = this.b;
                            switch (b52) {
                                case 0:
                                    r7 r7Var = pd8Var.b.p0;
                                    if (r7Var != null) {
                                        r7Var.u(14);
                                        break;
                                    }
                                    break;
                                case 1:
                                    PhotoViewer photoViewer362 = pd8Var.b;
                                    photoViewer362.p0.u(19);
                                    photoViewer362.p0.S(20);
                                    break;
                                default:
                                    PhotoViewer photoViewer372 = pd8Var.b;
                                    photoViewer372.p0.S(19);
                                    photoViewer372.p0.u(20);
                                    break;
                            }
                        }
                    }, 300L);
                    return;
                }
                PhotoViewer photoViewer54 = this.b;
                if (photoViewer54.E == null || photoViewer54.d == null) {
                    return;
                }
                s67 s67Var15 = photoViewer54.S4;
                if (s67Var15 != null && !s67Var15.r1) {
                    long A03 = s67Var15.A0();
                    if (fh3.y(A03)) {
                        z = de2.T(ye7.t1(this.b.U).N0(Long.valueOf(-A03)));
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(this.b.E);
                        c0 = this.b.d.c0();
                        if (c0 == null) {
                            alertDialog$Builder3.k(nd6.M0(2131754055, "AreYouSureDeletePhotoTitle"));
                            alertDialog$Builder3.f(c0);
                        } else {
                            PhotoViewer photoViewer55 = this.b;
                            if (photoViewer55.s4 || (!((ep5Var2 = photoViewer55.Z4) == null || ep5Var2 == photoViewer55.Y4) || ((s67Var2 = photoViewer55.S4) != null && s67Var2.G4()))) {
                                alertDialog$Builder3.k(nd6.M0(2131754044, "AreYouSureDeleteVideoTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(nd6.Y(2131754045, "AreYouSureDeleteVideoEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(nd6.Y(2131754046, "AreYouSureDeleteVideo", new Object[0]));
                                }
                            } else {
                                s67 s67Var16 = this.b.S4;
                                if (s67Var16 == null || !s67Var16.q3()) {
                                    alertDialog$Builder3.k(nd6.M0(2131754055, "AreYouSureDeletePhotoTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(nd6.Y(2131754056, "AreYouSureDeletePhotoEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(nd6.Y(2131754057, "AreYouSureDeletePhoto", new Object[0]));
                                    }
                                } else {
                                    alertDialog$Builder3.k(nd6.M0(2131754058, "AreYouSureDeleteGIFTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(nd6.Y(2131754059, "AreYouSureDeleteGIFEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(nd6.Y(2131754060, "AreYouSureDeleteGIF", new Object[0]));
                                    }
                                }
                            }
                        }
                        boolean[] zArr = new boolean[1];
                        s67Var3 = this.b.S4;
                        if (s67Var3 != null && !s67Var3.r1) {
                            A0 = s67Var3.A0();
                            if (!fh3.B(A0)) {
                                boolean D = fh3.D(A0);
                                int i10 = this.b.U;
                                if (D) {
                                    user = ye7.t1(i10).Y1(Long.valueOf(A0));
                                    N0 = null;
                                } else {
                                    N0 = ye7.t1(i10).N0(Long.valueOf(-A0));
                                    user = null;
                                }
                                if (user != null || !de2.T(N0)) {
                                    int currentTime = ConnectionsManager.getInstance(this.b.U).getCurrentTime();
                                    int i11 = this.b.U;
                                    int i12 = user != null ? ye7.t1(i11).U2 : ye7.t1(i11).T2;
                                    TLRPC.Chat chat = N0;
                                    if ((user != null && user.id != aec.h(this.b.U).e()) || chat != null) {
                                        boolean z16 = user != null && ye7.t1(this.b.U).V2;
                                        s67 s67Var17 = this.b.S4;
                                        TLRPC.MessageAction messageAction = s67Var17.k.action;
                                        if ((messageAction == null || (messageAction instanceof TLRPC.TL_messageActionEmpty)) && ((s67Var17.N3() || z16 || de2.N(chat)) && currentTime - this.b.S4.k.date <= i12)) {
                                            FrameLayout frameLayout = new FrameLayout(this.b.E);
                                            ai2 ai2Var = new ai2(1, this.a, this.b.E);
                                            ai2Var.setBackgroundDrawable(brb.L0(false));
                                            if (chat != null) {
                                                viewGroup = frameLayout;
                                                i3 = 0;
                                                ai2Var.e(nd6.M0(2131751473, "DeleteForAll"), "", false, false, false);
                                                str = "Cancel";
                                                i2 = 2131752538;
                                            } else {
                                                String Y = nd6.Y(2131751472, "DeleteForUser", nec.j(user));
                                                viewGroup = frameLayout;
                                                str = "Cancel";
                                                i2 = 2131752538;
                                                i3 = 0;
                                                ai2Var.e(Y, "", false, false, false);
                                            }
                                            ai2Var.setPadding(nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), i3, nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), i3);
                                            viewGroup.addView(ai2Var, dve.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                            ai2Var.setOnClickListener(new df(zArr, (byte) 12));
                                            alertDialog$Builder3.n(viewGroup);
                                            alertDialog$Builder3.a.H = (byte) 9;
                                            alertDialog$Builder3.j(nd6.M0(2131751531, "Delete"), new va8(this, zArr, (byte) 5));
                                            alertDialog$Builder3.g(nd6.M0(i2, str), null);
                                            ie ieVar3 = alertDialog$Builder3.a;
                                            this.b.b2(alertDialog$Builder3);
                                            textView = (TextView) ieVar3.c(-1);
                                            if (textView == null) {
                                                asb.X(textView, brb.q7, this.b.w2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    str = "Cancel";
                                    i2 = 2131752538;
                                    alertDialog$Builder3.j(nd6.M0(2131751531, "Delete"), new va8(this, zArr, (byte) 5));
                                    alertDialog$Builder3.g(nd6.M0(i2, str), null);
                                    ie ieVar32 = alertDialog$Builder3.a;
                                    this.b.b2(alertDialog$Builder3);
                                    textView = (TextView) ieVar32.c(-1);
                                    if (textView == null) {
                                    }
                                }
                            }
                        }
                        str = "Cancel";
                        i2 = 2131752538;
                        alertDialog$Builder3.j(nd6.M0(2131751531, "Delete"), new va8(this, zArr, (byte) 5));
                        alertDialog$Builder3.g(nd6.M0(i2, str), null);
                        ie ieVar322 = alertDialog$Builder3.a;
                        this.b.b2(alertDialog$Builder3);
                        textView = (TextView) ieVar322.c(-1);
                        if (textView == null) {
                        }
                    }
                }
                z = false;
                AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(this.b.E);
                c0 = this.b.d.c0();
                if (c0 == null) {
                }
                boolean[] zArr2 = new boolean[1];
                s67Var3 = this.b.S4;
                if (s67Var3 != null) {
                    A0 = s67Var3.A0();
                    if (!fh3.B(A0)) {
                    }
                }
                str = "Cancel";
                i2 = 2131752538;
                alertDialog$Builder32.j(nd6.M0(2131751531, "Delete"), new va8(this, zArr2, (byte) 5));
                alertDialog$Builder32.g(nd6.M0(i2, str), null);
                ie ieVar3222 = alertDialog$Builder32.a;
                this.b.b2(alertDialog$Builder32);
                textView = (TextView) ieVar3222.c(-1);
                if (textView == null) {
                }
            }
        }
    }
}
