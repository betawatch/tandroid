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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class sf8 extends d6 {
    public final /* synthetic */ atb a;
    public final /* synthetic */ PhotoViewer b;

    public sf8(PhotoViewer photoViewer, atb atbVar) {
        this.b = photoViewer;
        this.a = atbVar;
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
                ud4.H(photoViewer.U);
                iq5 iq5Var = photoViewer.Z4;
                File L = ud4.L(iq5Var == null ? null : iq5Var.f, PhotoViewer.o0(iq5Var), photoViewer.y5 != 0 || photoViewer.A5, true);
                File file = new File(ud4.A(4), L.getName());
                ud4.H(photoViewer.U);
                iq5 iq5Var2 = photoViewer.Z4;
                File L2 = ud4.L(iq5Var2 != null ? iq5Var2.f : null, PhotoViewer.o0(iq5Var2), false, true);
                if (!L.exists() && !file.exists() && !L2.exists()) {
                    return false;
                }
            } else if (photoViewer.j7 == null) {
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:201:0x03e1, code lost:
    
        if (pp1.t(r0) != false) goto L195;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0890  */
    /* JADX WARN: Removed duplicated region for block: B:340:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0671  */
    /* JADX WARN: Type inference failed for: r0v10, types: [org.telegram.ui.LaunchActivity] */
    /* JADX WARN: Type inference failed for: r0v174 */
    /* JADX WARN: Type inference failed for: r0v175 */
    /* JADX WARN: Type inference failed for: r0v184 */
    /* JADX WARN: Type inference failed for: r13v6, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r2v71, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v181 */
    /* JADX WARN: Type inference failed for: r3v182 */
    /* JADX WARN: Type inference failed for: r3v188 */
    /* JADX WARN: Type inference failed for: r3v99, types: [org.telegram.ui.PhotoViewer] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v39 */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        z77 z77Var;
        TLObject tLObject;
        iq5 iq5Var;
        TLRPC.Photo photo;
        as1 as1Var;
        View findViewWithTag;
        boolean z;
        String c0;
        iq5 iq5Var2;
        z77 z77Var2;
        z77 z77Var3;
        String str;
        byte b;
        TextView textView;
        long A0;
        TLRPC.Chat M0;
        TLRPC.User user;
        rh8 rh8Var;
        boolean z2;
        ArrayList arrayList;
        ov1 ov1Var;
        String str2;
        ?? r0;
        z77 z77Var4;
        TLRPC.Message message;
        String str3;
        int i2;
        String str4;
        u77 u77Var;
        boolean z3;
        File file;
        boolean z4 = true;
        z4 = true;
        z4 = true;
        if (i == -1) {
            ug8 ug8Var = this.b.M1;
            if (ug8Var == null || !ug8Var.p0()) {
                boolean K0 = this.b.K0();
                PhotoViewer photoViewer = this.b;
                if (K0) {
                    photoViewer.y(false);
                    return;
                } else {
                    photoViewer.A(true, false);
                    return;
                }
            }
            return;
        }
        byte b2 = 0;
        String str5 = null;
        r15 = null;
        File file2 = null;
        u77 u77Var2 = null;
        if (i == 2) {
            PhotoViewer photoViewer2 = this.b;
            if (photoViewer2.j7 == null || photoViewer2.l2) {
                if ((Build.VERSION.SDK_INT <= 28 || r11.b) && photoViewer2.E.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    this.b.E.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                    return;
                }
                final ArrayList arrayList2 = new ArrayList(1);
                PhotoViewer photoViewer3 = this.b;
                ov1 ov1Var2 = photoViewer3.k4;
                if (ov1Var2 != null) {
                    i2 = 4;
                    str4 = "Cancel";
                    u77Var = ov1Var2.T6(photoViewer3.S4.c1());
                } else {
                    i2 = 4;
                    str4 = "Cancel";
                    u77Var = null;
                }
                if (u77Var != null) {
                    arrayList2.addAll(u77Var.d);
                } else {
                    arrayList2.add(this.b.S4);
                }
                if (arrayList2.size() > 1) {
                    boolean z5 = false;
                    boolean z6 = false;
                    boolean z7 = false;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        z77 z77Var5 = (z77) arrayList2.get(i3);
                        if (z77Var5.D3()) {
                            z7 = true;
                        } else if (z77Var5.G4()) {
                            z5 = true;
                        } else {
                            z6 = true;
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.E, this.a);
                    alertDialog$Builder.k(ue6.M0(2131745656, "SaveGroupMedia"));
                    alertDialog$Builder.f(ue6.M0(2131745655, "SaveGroupMediaMessage"));
                    alertDialog$Builder.a.J = etb.gh;
                    z77 z77Var6 = this.b.S4;
                    String M02 = (z77Var6 == null || !z77Var6.G4() || this.b.S4.D3()) ? ue6.M0(2131743781, "ThisPhoto") : ue6.M0(2131743782, "ThisMedia");
                    final byte b3 = true ? (byte) 1 : (byte) 0;
                    alertDialog$Builder.g(M02, new ed(this) { // from class: kf8
                        public final /* synthetic */ sf8 b;

                        {
                            this.b = this;
                        }

                        @Override // ed
                        public final void r(hd hdVar, int i4) {
                            File O;
                            byte b4 = b3;
                            sf8 sf8Var = this.b;
                            switch (b4) {
                                case 0:
                                    ArrayList arrayList3 = new ArrayList(1);
                                    PhotoViewer photoViewer4 = sf8Var.b;
                                    arrayList3.add(photoViewer4.S4);
                                    photoViewer4.j2(arrayList3);
                                    break;
                                default:
                                    PhotoViewer photoViewer5 = sf8Var.b;
                                    z77 z77Var7 = photoViewer5.S4;
                                    if (z77Var7 != null) {
                                        File file3 = null;
                                        if ((z77.n1(z77Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && z77.n1(photoViewer5.S4.k).webpage != null && z77.n1(photoViewer5.S4.k).webpage.document == null) {
                                            TLObject n0 = photoViewer5.n0(photoViewer5.O4, null);
                                            ud4.H(photoViewer5.U);
                                            O = ud4.L(n0, null, true, true);
                                        } else {
                                            ud4.H(photoViewer5.U);
                                            O = ud4.O(photoViewer5.S4.k, false, true);
                                        }
                                        boolean K4 = z77.K4(photoViewer5.S4.k);
                                        boolean D3 = photoViewer5.S4.D3();
                                        if (D3) {
                                            TLRPC.Document document = z77.n1(photoViewer5.S4.k) != null ? z77.n1(photoViewer5.S4.k).document : null;
                                            if (document != null) {
                                                ud4.H(photoViewer5.U);
                                                File L = ud4.L(document, null, false, true);
                                                if (L == null || !L.exists()) {
                                                    ud4.H(photoViewer5.U);
                                                    file3 = ud4.L(document, null, true, true);
                                                } else {
                                                    file3 = L;
                                                }
                                            }
                                        }
                                        if (!D3) {
                                            if (O != null && O.exists()) {
                                                MediaController.g0(O.toString(), photoViewer5.E, K4 ? 1 : 0, null, null, new nf8(sf8Var, K4, (byte) 0));
                                                break;
                                            } else {
                                                photoViewer5.d2();
                                                break;
                                            }
                                        } else if (O != null && O.exists() && file3 != null && file3.exists()) {
                                            MediaController.f0(O.toString(), file3.toString(), photoViewer5.E, new jf8(sf8Var, (byte) 1));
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
                    String G = (z5 || z7) ? ue6.G(arrayList2.size(), "AllNMedia", new Object[0]) : ue6.G(arrayList2.size(), "AllNPhotos", new Object[0]);
                    final boolean z8 = z5;
                    final boolean z9 = z6;
                    final boolean z10 = z7;
                    alertDialog$Builder.j(G, new ed() { // from class: pf8
                        /* JADX WARN: Type inference failed for: r1v0, types: [lf8] */
                        @Override // ed
                        public final void r(hd hdVar, int i4) {
                            File O;
                            final sf8 sf8Var = sf8.this;
                            PhotoViewer photoViewer4 = sf8Var.b;
                            final byte b4 = 1;
                            final int[] iArr = new int[1];
                            final int[] iArr2 = new int[1];
                            final boolean z11 = z8;
                            final boolean z12 = z9;
                            final boolean z13 = z10;
                            final ?? r1 = new Runnable() { // from class: lf8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int[] iArr3 = iArr2;
                                    int i5 = iArr3[0] + 1;
                                    iArr3[0] = i5;
                                    int i6 = iArr[0];
                                    if (i5 == i6) {
                                        nh8 nh8Var = sf8.this.b.f0;
                                        boolean z14 = z11;
                                        int i7 = (z12 ? 1 : 0) + (z14 ? 1 : 0);
                                        boolean z15 = z13;
                                        new p31(nh8Var, null).m(i7 + (z15 ? 1 : 0) > 1 ? o31.w : z15 ? i6 > 1 ? o31.s : o31.r : z14 ? i6 > 1 ? o31.n : o31.h : i6 > 1 ? o31.f : o31.e, i6, -115203550, -1, null).j();
                                    }
                                }
                            };
                            final byte b5 = 0;
                            int i5 = 0;
                            while (true) {
                                ArrayList arrayList3 = arrayList2;
                                if (i5 >= arrayList3.size()) {
                                    return;
                                }
                                z77 z77Var7 = (z77) arrayList3.get(i5);
                                if (z77Var7 != null) {
                                    File file3 = null;
                                    if ((z77.n1(z77Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && z77.n1(z77Var7.k).webpage != null && z77.n1(z77Var7.k).webpage.document == null) {
                                        ud4.H(photoViewer4.U);
                                        O = ud4.L(photoViewer4.n0(photoViewer4.O4, null), null, true, true);
                                    } else {
                                        ud4.H(photoViewer4.U);
                                        O = ud4.O(z77Var7.k, false, true);
                                    }
                                    boolean K4 = z77.K4(z77Var7.k);
                                    boolean D3 = z77Var7.D3();
                                    if (D3) {
                                        TLRPC.Document document = z77.n1(z77Var7.k) != null ? z77.n1(z77Var7.k).document : null;
                                        if (document != null) {
                                            ud4.H(photoViewer4.U);
                                            File L = ud4.L(document, null, false, true);
                                            if (L == null || !L.exists()) {
                                                ud4.H(photoViewer4.U);
                                                file3 = ud4.L(document, null, true, true);
                                            } else {
                                                file3 = L;
                                            }
                                        }
                                    }
                                    if (D3 && O != null && O.exists()) {
                                        iArr[0] = iArr[0] + 1;
                                        if (file3 == null || !file3.exists()) {
                                            MediaController.g0(O.toString(), photoViewer4.E, 0, null, null, new vhc() { // from class: mf8
                                                @Override // vhc
                                                public final void a(Object obj) {
                                                    byte b6 = b4;
                                                    lf8 lf8Var = r1;
                                                    switch (b6) {
                                                        case 0:
                                                            gl.d3(lf8Var);
                                                            break;
                                                        case 1:
                                                            gl.d3(lf8Var);
                                                            break;
                                                        default:
                                                            gl.d3(lf8Var);
                                                            break;
                                                    }
                                                }
                                            });
                                        } else {
                                            MediaController.f0(O.toString(), file3.toString(), photoViewer4.E, new vhc() { // from class: mf8
                                                @Override // vhc
                                                public final void a(Object obj) {
                                                    byte b6 = b5;
                                                    lf8 lf8Var = r1;
                                                    switch (b6) {
                                                        case 0:
                                                            gl.d3(lf8Var);
                                                            break;
                                                        case 1:
                                                            gl.d3(lf8Var);
                                                            break;
                                                        default:
                                                            gl.d3(lf8Var);
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    } else if (!D3 && O != null && O.exists()) {
                                        iArr[0] = iArr[0] + 1;
                                        final byte b6 = 2;
                                        MediaController.g0(O.toString(), photoViewer4.E, K4 ? 1 : 0, null, null, new vhc() { // from class: mf8
                                            @Override // vhc
                                            public final void a(Object obj) {
                                                byte b62 = b6;
                                                lf8 lf8Var = r1;
                                                switch (b62) {
                                                    case 0:
                                                        gl.d3(lf8Var);
                                                        break;
                                                    case 1:
                                                        gl.d3(lf8Var);
                                                        break;
                                                    default:
                                                        gl.d3(lf8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                }
                                i5++;
                            }
                        }
                    });
                    alertDialog$Builder.h(ue6.M0(2131752562, str4), new af8((byte) 1));
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.j(this.b.y0(etb.lh));
                    hdVar.show();
                    View c = hdVar.c(-3);
                    if (c instanceof TextView) {
                        int i4 = etb.q7;
                        cub.X((TextView) c, i4, this.b.w2);
                        c.setBackground(etb.H0(gl.M(3.0f), this.b.y0(i4)));
                        ViewGroup viewGroup = hdVar.u0;
                        if ((viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getOrientation() == 1) {
                            c.bringToFront();
                        }
                    }
                    hdVar.o(this.b.y0(etb.Yg));
                    return;
                }
                PhotoViewer photoViewer4 = this.b;
                z77 z77Var7 = photoViewer4.S4;
                if (z77Var7 != null) {
                    if ((z77.n1(z77Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && z77.n1(this.b.S4.k).webpage != null && z77.n1(this.b.S4.k).webpage.document == null) {
                        PhotoViewer photoViewer5 = this.b;
                        TLObject n0 = photoViewer5.n0(photoViewer5.O4, null);
                        ud4.H(this.b.U);
                        file = ud4.M(n0, true);
                        if (!file.exists()) {
                            file = new File(ud4.A(i2), file.getName());
                        }
                    } else {
                        ud4.H(this.b.U);
                        file = ud4.N(this.b.S4.k);
                    }
                    z3 = this.b.S4.G4();
                } else {
                    iq5 iq5Var3 = photoViewer4.Z4;
                    if (iq5Var3 != null) {
                        String o0 = PhotoViewer.o0(iq5Var3);
                        ud4.H(this.b.U);
                        PhotoViewer photoViewer6 = this.b;
                        iq5 iq5Var4 = photoViewer6.Z4;
                        File L = ud4.L(iq5Var4 == null ? null : iq5Var4.f, o0, photoViewer6.y5 != 0 || photoViewer6.A5, true);
                        if (L != null && !L.exists()) {
                            ud4.H(this.b.U);
                            iq5 iq5Var5 = this.b.Z4;
                            L = ud4.L(iq5Var5 == null ? null : iq5Var5.f, o0, false, true);
                        }
                        if (o0 != null) {
                            o0 = o0.toLowerCase();
                        }
                        File file3 = L;
                        z3 = o0 != null && (o0.equals("webm") || o0.equals("mp4") || o0.equals("gif"));
                        file = file3;
                    } else {
                        oh8 oh8Var = photoViewer4.j7;
                        if (oh8Var != null) {
                            file = oh8Var.b(photoViewer4.O4);
                            PhotoViewer photoViewer7 = this.b;
                            z3 = photoViewer7.j7.a(photoViewer7.O4);
                        } else {
                            z3 = false;
                            file = null;
                        }
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(ud4.A(i2), file.getName());
                }
                z77 z77Var8 = this.b.S4;
                ?? r3 = z77Var8 != null && z77Var8.D3();
                if (r3 != false) {
                    TLRPC.Document document = z77.n1(this.b.S4.k) != null ? z77.n1(this.b.S4.k).document : null;
                    if (document != null) {
                        ud4.H(this.b.U);
                        file2 = ud4.M(document, false);
                        if (file2 == null || !file2.exists()) {
                            ud4.H(this.b.U);
                            file2 = ud4.M(document, true);
                        }
                    }
                }
                if (r3 != true) {
                    if (file == null || !file.exists()) {
                        this.b.d2();
                        return;
                    } else {
                        MediaController.g0(file.toString(), this.b.E, z3 ? 1 : 0, null, null, new nf8(this, z3, true ? (byte) 1 : (byte) 0));
                        return;
                    }
                }
                if (file == null || !file.exists() || file2 == null || !file2.exists()) {
                    this.b.d2();
                    return;
                } else {
                    MediaController.f0(file.toString(), file2.toString(), this.b.E, new jf8(this, b2));
                    return;
                }
            }
            return;
        }
        if (i == 24) {
            ni2 u = ni2.u();
            PhotoViewer photoViewer8 = this.b;
            Drawable[] drawableArr = PhotoViewer.e9;
            u.N(photoViewer8.k0());
            this.b.H0.performClick();
            return;
        }
        if (i == 3) {
            PhotoViewer photoViewer9 = this.b;
            if (photoViewer9.D5 != 0) {
                photoViewer9.r4 = true;
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", this.b.D5);
                jp6 jp6Var = new jp6(bundle, null);
                PhotoViewer photoViewer10 = this.b;
                ov1 ov1Var3 = photoViewer10.k4;
                if (ov1Var3 != null) {
                    jp6Var.c = ov1Var3.s8;
                }
                photoViewer10.A(false, false);
                Activity activity = this.b.E;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).u0(jp6Var, false, true);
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
                z77 z77Var9 = photoViewer11.S4;
                if (z77Var9 != null) {
                    j = z77Var9.A0();
                }
                if (bh3.B(j)) {
                    bundle2.putInt("enc_id", bh3.h(j));
                } else if (bh3.D(j)) {
                    bundle2.putLong("user_id", j);
                } else {
                    TLRPC.Chat M03 = fg7.s1(this.b.U).M0(Long.valueOf(-j));
                    if (M03 != null && M03.migrated_to != null) {
                        bundle2.putLong("migrated_to", j);
                        j = -M03.migrated_to.channel_id;
                    }
                    bundle2.putLong("chat_id", -j);
                }
                bundle2.putInt("message_id", this.b.S4.e1());
                if (i == 21) {
                    bundle2.putInt("reply_to", this.b.S4.e1());
                }
                or7.f(this.b.U).k(or7.s, new Object[0]);
                Activity activity2 = this.b.E;
                if (activity2 instanceof LaunchActivity) {
                    ?? r02 = (LaunchActivity) activity2;
                    boolean z11 = r02.R() > 1 || gl.P1();
                    ov1 ov1Var4 = new ov1(bundle2);
                    rh8 rh8Var2 = this.b.d;
                    if (rh8Var2 != null) {
                        rh8Var2.Y(ov1Var4);
                    }
                    r02.u0(ov1Var4, z11, true);
                }
                this.b.A(false, false);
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
            if (photoViewer13.l4 == null || photoViewer13.d == null || (z77Var4 = photoViewer13.S4) == null || (message = z77Var4.k) == null) {
                return;
            }
            if (!TextUtils.isEmpty(message.attachPath)) {
                str3 = this.b.S4.k.attachPath;
                if (!TextUtils.isEmpty(str3)) {
                }
            }
            str3 = null;
            if (TextUtils.isEmpty(str3)) {
                ud4.H(this.b.U);
                File P = ud4.P(this.b.S4.k);
                if (P != null && P.exists()) {
                    str3 = P.getAbsolutePath();
                }
            }
            String str6 = str3;
            if (TextUtils.isEmpty(str6)) {
                return;
            }
            ov1 ov1Var5 = this.b.k4;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new rr6(0, str6, 0, false, 0, 0));
            this.b.o1(arrayList3, 0, 11, false, new qf8(), ov1Var5);
            this.b.V(null, null, false, null);
            this.b.u1();
            vx2.e().T = null;
            return;
        }
        if (i == 4) {
            PhotoViewer photoViewer14 = this.b;
            z77 z77Var10 = photoViewer14.S4;
            if (z77Var10 == null || !(photoViewer14.E instanceof LaunchActivity)) {
                return;
            }
            if (!z77Var10.r1) {
                long A02 = z77Var10.A0();
                if (bh3.y(A02)) {
                    z2 = ae2.V(fg7.s1(this.b.U).M0(Long.valueOf(-A02)));
                    PhotoViewer photoViewer15 = this.b;
                    ((LaunchActivity) photoViewer15.E).N0(photoViewer15.S4.K1);
                    arrayList = new ArrayList(1);
                    PhotoViewer photoViewer16 = this.b;
                    ov1Var = photoViewer16.k4;
                    if (ov1Var == null) {
                        str2 = "AllNMedia";
                        u77Var2 = ov1Var.T6(photoViewer16.S4.c1());
                    } else {
                        str2 = "AllNMedia";
                    }
                    if (u77Var2 == null) {
                        arrayList.addAll(u77Var2.d);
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
                        yk3 yk3Var = new yk3(bundle3);
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(this.b.S4);
                        PhotoViewer photoViewer17 = this.b;
                        yk3Var.E2 = new y88(this, arrayList4, photoViewer17.k4, (byte) 2);
                        ((LaunchActivity) photoViewer17.E).u0(yk3Var, false, true);
                        this.b.A(false, false);
                        return;
                    }
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        if (!((z77) arrayList.get(i5)).Q3() || ((z77) arrayList.get(i5)).G4()) {
                            r0 = false;
                            break;
                        }
                    }
                    r0 = true;
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this.b.E, this.a);
                    alertDialog$Builder2.k(ue6.M0(2131750537, "ForwardGroupMedia"));
                    alertDialog$Builder2.f(ue6.M0(2131750536, "ForwardGroupMediaMessage"));
                    alertDialog$Builder2.a.J = etb.gh;
                    final byte b4 = 0;
                    alertDialog$Builder2.g(r0 != false ? ue6.M0(2131743781, "ThisPhoto") : ue6.M0(2131743782, "ThisMedia"), new ed(this) { // from class: kf8
                        public final /* synthetic */ sf8 b;

                        {
                            this.b = this;
                        }

                        @Override // ed
                        public final void r(hd hdVar2, int i42) {
                            File O;
                            byte b42 = b4;
                            sf8 sf8Var = this.b;
                            switch (b42) {
                                case 0:
                                    ArrayList arrayList32 = new ArrayList(1);
                                    PhotoViewer photoViewer42 = sf8Var.b;
                                    arrayList32.add(photoViewer42.S4);
                                    photoViewer42.j2(arrayList32);
                                    break;
                                default:
                                    PhotoViewer photoViewer52 = sf8Var.b;
                                    z77 z77Var72 = photoViewer52.S4;
                                    if (z77Var72 != null) {
                                        File file32 = null;
                                        if ((z77.n1(z77Var72.k) instanceof TLRPC.TL_messageMediaWebPage) && z77.n1(photoViewer52.S4.k).webpage != null && z77.n1(photoViewer52.S4.k).webpage.document == null) {
                                            TLObject n02 = photoViewer52.n0(photoViewer52.O4, null);
                                            ud4.H(photoViewer52.U);
                                            O = ud4.L(n02, null, true, true);
                                        } else {
                                            ud4.H(photoViewer52.U);
                                            O = ud4.O(photoViewer52.S4.k, false, true);
                                        }
                                        boolean K4 = z77.K4(photoViewer52.S4.k);
                                        boolean D3 = photoViewer52.S4.D3();
                                        if (D3) {
                                            TLRPC.Document document2 = z77.n1(photoViewer52.S4.k) != null ? z77.n1(photoViewer52.S4.k).document : null;
                                            if (document2 != null) {
                                                ud4.H(photoViewer52.U);
                                                File L2 = ud4.L(document2, null, false, true);
                                                if (L2 == null || !L2.exists()) {
                                                    ud4.H(photoViewer52.U);
                                                    file32 = ud4.L(document2, null, true, true);
                                                } else {
                                                    file32 = L2;
                                                }
                                            }
                                        }
                                        if (!D3) {
                                            if (O != null && O.exists()) {
                                                MediaController.g0(O.toString(), photoViewer52.E, K4 ? 1 : 0, null, null, new nf8(sf8Var, K4, (byte) 0));
                                                break;
                                            } else {
                                                photoViewer52.d2();
                                                break;
                                            }
                                        } else if (O != null && O.exists() && file32 != null && file32.exists()) {
                                            MediaController.f0(O.toString(), file32.toString(), photoViewer52.E, new jf8(sf8Var, (byte) 1));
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
                    alertDialog$Builder2.j(r0 != false ? ue6.G(arrayList.size(), "AllNPhotos", new Object[0]) : ue6.G(arrayList.size(), str2, new Object[0]), new wc8(this, arrayList, (byte) 4));
                    alertDialog$Builder2.h(ue6.M0(2131752562, "Cancel"), new af8((byte) 2));
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.j(this.b.y0(etb.lh));
                    hdVar2.show();
                    View c2 = hdVar2.c(-3);
                    if (c2 instanceof TextView) {
                        int i6 = etb.q7;
                        cub.X((TextView) c2, i6, this.b.w2);
                        c2.setBackground(etb.H0(gl.M(3.0f), this.b.y0(i6)));
                        ViewGroup viewGroup2 = hdVar2.u0;
                        if ((viewGroup2 instanceof LinearLayout) && ((LinearLayout) viewGroup2).getOrientation() == 1) {
                            c2.bringToFront();
                        }
                    }
                    hdVar2.o(this.b.y0(etb.Yg));
                    return;
                }
            }
            z2 = false;
            PhotoViewer photoViewer152 = this.b;
            ((LaunchActivity) photoViewer152.E).N0(photoViewer152.S4.K1);
            arrayList = new ArrayList(1);
            PhotoViewer photoViewer162 = this.b;
            ov1Var = photoViewer162.k4;
            if (ov1Var == null) {
            }
            if (u77Var2 == null) {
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
                if (photoViewer19.E == null || (rh8Var = photoViewer19.d) == null) {
                    return;
                }
                rh8Var.I();
                this.b.A(true, false);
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
                            y01.u(photoViewer21.E, z77.n1(photoViewer21.S4.k).webpage.url);
                            this.b.A(false, false);
                            return;
                        }
                        z77 z77Var11 = photoViewer21.S4;
                        if (z77Var11 == null) {
                            oh8 oh8Var2 = photoViewer21.j7;
                            if (oh8Var2 != null) {
                                boolean u2 = gl.u2(oh8Var2.d(photoViewer21.O4), this.b.E);
                                PhotoViewer photoViewer22 = this.b;
                                if (u2) {
                                    photoViewer22.A(false, false);
                                    return;
                                } else {
                                    photoViewer22.d2();
                                    return;
                                }
                            }
                            return;
                        }
                        Activity activity3 = photoViewer21.E;
                        atb atbVar = this.a;
                        if (!z77Var11.G4() && !this.b.S4.Q3() && !this.b.S4.s4()) {
                            z4 = false;
                        }
                        boolean s2 = gl.s2(z77Var11, activity3, atbVar, z4);
                        PhotoViewer photoViewer23 = this.b;
                        if (s2) {
                            photoViewer23.A(false, false);
                            return;
                        } else {
                            photoViewer23.d2();
                            return;
                        }
                    } catch (Exception e) {
                        zd4.f(e);
                        return;
                    }
                }
                if (i == 11 || i == 13) {
                    PhotoViewer photoViewer24 = this.b;
                    if (photoViewer24.E == null || (z77Var = photoViewer24.S4) == null) {
                        return;
                    }
                    boolean z12 = z77.n1(z77Var.k) instanceof TLRPC.TL_messageMediaPhoto;
                    z77 z77Var12 = this.b.S4;
                    if (z12) {
                        tLObject = z77.n1(z77Var12.k).photo;
                    } else if (!(z77.n1(z77Var12.k) instanceof TLRPC.TL_messageMediaDocument)) {
                        return;
                    } else {
                        tLObject = z77.n1(this.b.S4.k).document;
                    }
                    TLObject tLObject2 = tLObject;
                    PhotoViewer photoViewer25 = this.b;
                    PhotoViewer photoViewer26 = this.b;
                    photoViewer25.U3 = new rf8(this, photoViewer26.E, photoViewer26.S4, tLObject2, this.a);
                    this.b.U3.show();
                    return;
                }
                byte b5 = 6;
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
                            PhotoViewer.l9.M();
                        }
                        this.b.J3 = true;
                        PhotoViewer.l9 = PhotoViewer.k9;
                        PhotoViewer.k9 = null;
                        PhotoViewer photoViewer28 = this.b;
                        photoViewer28.e = false;
                        photoViewer28.f = false;
                        sh8 sh8Var = photoViewer28.c5;
                        if (sh8Var != null) {
                            ImageReceiver imageReceiver = sh8Var.a;
                            if (!imageReceiver.R0) {
                                imageReceiver.v0(true, true);
                            }
                        }
                        PhotoViewer photoViewer29 = this.b;
                        photoViewer29.l6 = 1.0f;
                        photoViewer29.f0.invalidate();
                        this.b.P();
                        return;
                    }
                    return;
                }
                if (i == 8) {
                    PhotoViewer photoViewer30 = this.b;
                    if (photoViewer30.S4 != null) {
                        ud4.H(photoViewer30.U).d(this.b.S4.F0());
                        this.b.w1(false);
                        this.b.j0.setTag(r2);
                        this.b.j0.setVisibility(0);
                        return;
                    }
                    return;
                }
                if (i == 12) {
                    PhotoViewer photoViewer31 = this.b;
                    z77 z77Var13 = photoViewer31.S4;
                    if (z77Var13 != null) {
                        TLRPC.Document F0 = z77Var13.F0();
                        PhotoViewer photoViewer32 = this.b;
                        ov1 ov1Var6 = photoViewer32.k4;
                        if (ov1Var6 == null || (as1Var = ov1Var6.a0) == null) {
                            nv6.d0(photoViewer32.U).c(F0, (int) (System.currentTimeMillis() / 1000), true);
                        } else {
                            as1Var.i(F0);
                        }
                        fg7.s1(this.b.U).E4(this.b.S4, F0);
                    } else {
                        oh8 oh8Var3 = photoViewer31.j7;
                        if (oh8Var3 == null) {
                            return;
                        }
                        TLObject d = oh8Var3.d(photoViewer31.O4);
                        if (d instanceof TLRPC.Document) {
                            TLRPC.Document document2 = (TLRPC.Document) d;
                            nv6.d0(this.b.U).c(document2, (int) (System.currentTimeMillis() / 1000), true);
                            fg7.s1(this.b.U).E4(this.b.j7.g(), document2);
                        }
                    }
                    nh8 nh8Var = this.b.f0;
                    if (nh8Var != null) {
                        p31.a0(nh8Var, this.a).o(o31.E, this.a).j();
                        return;
                    }
                    return;
                }
                if (i != 14) {
                    if (i == 15) {
                        ud4.H(this.b.U);
                        iq5 iq5Var6 = this.b.Z4;
                        File L2 = ud4.L(iq5Var6 == null ? null : iq5Var6.f, PhotoViewer.o0(iq5Var6), true, true);
                        PhotoViewer photoViewer33 = this.b;
                        boolean z13 = photoViewer33.Z4.p == 2;
                        if (z13) {
                            ud4.H(photoViewer33.U);
                            iq5 iq5Var7 = this.b.Y4;
                            str5 = ud4.L(iq5Var7 != null ? iq5Var7.f : null, PhotoViewer.o0(iq5Var7), true, true).getAbsolutePath();
                        }
                        this.b.d.g(L2.getAbsolutePath(), str5, z13);
                        return;
                    }
                    if (i == 19) {
                        PhotoViewer photoViewer34 = this.b;
                        int i7 = photoViewer34.P4;
                        if (i7 < 0 || i7 >= photoViewer34.X6.size()) {
                            return;
                        }
                        PhotoViewer photoViewer35 = this.b;
                        z77 z77Var14 = (z77) photoViewer35.X6.get(photoViewer35.P4);
                        this.b.m5 = true;
                        final byte b6 = true ? (byte) 1 : (byte) 0;
                        gl.e3(new Runnable(this) { // from class: of8
                            public final /* synthetic */ sf8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b7 = b6;
                                sf8 sf8Var = this.b;
                                switch (b7) {
                                    case 0:
                                        r7 r7Var = sf8Var.b.p0;
                                        if (r7Var != null) {
                                            r7Var.u(14);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        PhotoViewer photoViewer36 = sf8Var.b;
                                        photoViewer36.p0.u(19);
                                        photoViewer36.p0.S(20);
                                        break;
                                    default:
                                        PhotoViewer photoViewer37 = sf8Var.b;
                                        photoViewer37.p0.S(19);
                                        photoViewer37.p0.u(20);
                                        break;
                                }
                            }
                        }, 32L);
                        this.b.F2();
                        fg7.s1(this.b.U).j4.L(z77Var14, new ze8(this.b, b5));
                        return;
                    }
                    if (i == 20) {
                        this.b.m5 = false;
                        final byte b7 = 2;
                        gl.e3(new Runnable(this) { // from class: of8
                            public final /* synthetic */ sf8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b72 = b7;
                                sf8 sf8Var = this.b;
                                switch (b72) {
                                    case 0:
                                        r7 r7Var = sf8Var.b.p0;
                                        if (r7Var != null) {
                                            r7Var.u(14);
                                            break;
                                        }
                                        break;
                                    case 1:
                                        PhotoViewer photoViewer36 = sf8Var.b;
                                        photoViewer36.p0.u(19);
                                        photoViewer36.p0.S(20);
                                        break;
                                    default:
                                        PhotoViewer photoViewer37 = sf8Var.b;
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
                        skc skcVar = this.b.l7;
                        if (skcVar != null) {
                            skcVar.d();
                            return;
                        }
                        return;
                    }
                    if (i != 22) {
                        if (i == 23) {
                            PhotoViewer photoViewer36 = this.b;
                            iq5 iq5Var8 = photoViewer36.Y4;
                            TLRPC.Photo photo2 = ((iq5Var8 == null || (photo = iq5Var8.l) == null) && ((iq5Var = photoViewer36.Z4) == null || (photo = iq5Var.l) == null)) ? null : photo;
                            if (photo2 != null) {
                                ij.G(photoViewer36.U, photoViewer36.y5, new d73(), photoViewer36.E, photo2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    PhotoViewer photoViewer37 = this.b;
                    boolean z14 = !photoViewer37.Z2;
                    photoViewer37.Z2 = z14;
                    rkc.m0(photoViewer37.S4, z14);
                    PhotoViewer photoViewer38 = this.b;
                    rkc rkcVar = photoViewer38.G2;
                    if (rkcVar != null) {
                        rkcVar.r0(photoViewer38.Z2);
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
                TLRPC.PhotoSize v = ud4.v(800, photo3.sizes);
                TLRPC.PhotoSize v2 = ud4.v(90, photo3.sizes);
                dgc h = dgc.h(this.b.U);
                PhotoViewer photoViewer42 = this.b;
                if (photoViewer42.y5 == h.n) {
                    TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                    tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                    tL_inputPhoto.id = photo3.id;
                    tL_inputPhoto.access_hash = photo3.access_hash;
                    tL_inputPhoto.file_reference = photo3.file_reference;
                    ConnectionsManager.getInstance(this.b.U).sendRequest(tL_photos_updateProfilePhoto, new k95(this, h, photo3, (byte) 29));
                    TLRPC.User X1 = fg7.s1(this.b.U).X1(Long.valueOf(h.n));
                    if (X1 != null) {
                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                        userProfilePhoto.photo_id = photo3.id;
                        userProfilePhoto.dc_id = photo3.dc_id;
                        userProfilePhoto.photo_small = v2.location;
                        userProfilePhoto.photo_big = v.location;
                        h.v(X1);
                        h.u(true);
                        or7.f(this.b.U).k(or7.j0, new Object[0]);
                    }
                } else {
                    TLRPC.Chat M04 = fg7.s1(photoViewer42.U).M0(Long.valueOf(-this.b.y5));
                    if (M04 == null) {
                        return;
                    }
                    TLRPC.TL_inputChatPhoto tL_inputChatPhoto = new TLRPC.TL_inputChatPhoto();
                    TLRPC.TL_inputPhoto tL_inputPhoto2 = new TLRPC.TL_inputPhoto();
                    tL_inputChatPhoto.id = tL_inputPhoto2;
                    tL_inputPhoto2.id = photo3.id;
                    tL_inputPhoto2.access_hash = photo3.access_hash;
                    tL_inputPhoto2.file_reference = photo3.file_reference;
                    fg7.s1(this.b.U).z(-this.b.y5, tL_inputChatPhoto, null, null, null, 0.0d, null, null, null, null);
                    TLRPC.ChatPhoto chatPhoto = M04.photo;
                    chatPhoto.dc_id = photo3.dc_id;
                    chatPhoto.photo_small = v2.location;
                    chatPhoto.photo_big = v.location;
                    or7.f(this.b.U).k(2, 2);
                }
                this.b.h7 = iq5.i(v, photo3);
                PhotoViewer photoViewer43 = this.b;
                photoViewer43.e7.remove(photoViewer43.O4);
                this.b.e7.add(0, photo3);
                PhotoViewer photoViewer44 = this.b;
                iq5 iq5Var9 = (iq5) photoViewer44.Z6.get(photoViewer44.O4);
                PhotoViewer photoViewer45 = this.b;
                photoViewer45.Z6.remove(photoViewer45.O4);
                this.b.Z6.add(0, iq5Var9);
                PhotoViewer photoViewer46 = this.b;
                iq5 iq5Var10 = (iq5) photoViewer46.a7.get(photoViewer46.O4);
                PhotoViewer photoViewer47 = this.b;
                photoViewer47.a7.remove(photoViewer47.O4);
                this.b.a7.add(0, iq5Var10);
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
                of7 U0 = fg7.s1(this.b.U).U0(this.b.y5);
                int i8 = 0;
                while (true) {
                    if (i8 >= U0.b.size()) {
                        break;
                    }
                    TLRPC.Photo photo4 = (TLRPC.Photo) U0.b.get(i8);
                    if (photo4 != null && photo4.id == photo3.id) {
                        U0.c(i8);
                        break;
                    }
                    i8++;
                }
                PhotoViewer photoViewer52 = this.b;
                photoViewer52.O4 = -1;
                photoViewer52.K1(0);
                vg5 vg5Var = this.b.m1;
                vg5Var.d.clear();
                vg5Var.e.clear();
                vg5Var.c.clear();
                this.b.m1.b();
                PhotoViewer photoViewer53 = this.b;
                photoViewer53.o1.m(photoViewer53.y5, photoViewer53.Z4 == photoViewer53.Y4 ? null : 1, 22);
                final byte b8 = 0;
                gl.e3(new Runnable(this) { // from class: of8
                    public final /* synthetic */ sf8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b72 = b8;
                        sf8 sf8Var = this.b;
                        switch (b72) {
                            case 0:
                                r7 r7Var = sf8Var.b.p0;
                                if (r7Var != null) {
                                    r7Var.u(14);
                                    break;
                                }
                                break;
                            case 1:
                                PhotoViewer photoViewer362 = sf8Var.b;
                                photoViewer362.p0.u(19);
                                photoViewer362.p0.S(20);
                                break;
                            default:
                                PhotoViewer photoViewer372 = sf8Var.b;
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
            z77 z77Var15 = photoViewer54.S4;
            if (z77Var15 != null && !z77Var15.r1) {
                long A03 = z77Var15.A0();
                if (bh3.y(A03)) {
                    z = ae2.T(fg7.s1(this.b.U).M0(Long.valueOf(-A03)));
                    ?? alertDialog$Builder3 = new AlertDialog$Builder(this.b.E);
                    c0 = this.b.d.c0();
                    if (c0 == null) {
                        alertDialog$Builder3.k(ue6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                        alertDialog$Builder3.f(c0);
                    } else {
                        PhotoViewer photoViewer55 = this.b;
                        if (photoViewer55.s4 || (!((iq5Var2 = photoViewer55.Z4) == null || iq5Var2 == photoViewer55.Y4) || ((z77Var2 = photoViewer55.S4) != null && z77Var2.G4()))) {
                            alertDialog$Builder3.k(ue6.M0(2131754068, "AreYouSureDeleteVideoTitle"));
                            if (z) {
                                alertDialog$Builder3.f(ue6.Y(2131754069, "AreYouSureDeleteVideoEveryone", new Object[0]));
                            } else {
                                alertDialog$Builder3.f(ue6.Y(2131754070, "AreYouSureDeleteVideo", new Object[0]));
                            }
                        } else {
                            z77 z77Var16 = this.b.S4;
                            if (z77Var16 == null || !z77Var16.q3()) {
                                alertDialog$Builder3.k(ue6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(ue6.Y(2131754080, "AreYouSureDeletePhotoEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(ue6.Y(2131754081, "AreYouSureDeletePhoto", new Object[0]));
                                }
                            } else {
                                alertDialog$Builder3.k(ue6.M0(2131754082, "AreYouSureDeleteGIFTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(ue6.Y(2131754083, "AreYouSureDeleteGIFEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(ue6.Y(2131754084, "AreYouSureDeleteGIF", new Object[0]));
                                }
                            }
                        }
                    }
                    boolean[] zArr = new boolean[1];
                    z77Var3 = this.b.S4;
                    if (z77Var3 != null && !z77Var3.r1) {
                        A0 = z77Var3.A0();
                        if (!bh3.B(A0)) {
                            boolean D = bh3.D(A0);
                            int i9 = this.b.U;
                            if (D) {
                                user = fg7.s1(i9).X1(Long.valueOf(A0));
                                M0 = null;
                            } else {
                                M0 = fg7.s1(i9).M0(Long.valueOf(-A0));
                                user = null;
                            }
                            if (user != null || !ae2.T(M0)) {
                                int currentTime = ConnectionsManager.getInstance(this.b.U).getCurrentTime();
                                int i10 = this.b.U;
                                int i11 = user != null ? fg7.s1(i10).U2 : fg7.s1(i10).T2;
                                if ((user != null && user.id != dgc.h(this.b.U).e()) || M0 != null) {
                                    ?? r8 = user != null && fg7.s1(this.b.U).V2;
                                    z77 z77Var17 = this.b.S4;
                                    TLRPC.MessageAction messageAction = z77Var17.k.action;
                                    if ((messageAction == null || (messageAction instanceof TLRPC.TL_messageActionEmpty)) && ((z77Var17.N3() || r8 != false || ae2.N(M0)) && currentTime - this.b.S4.k.date <= i11)) {
                                        ?? frameLayout = new FrameLayout(this.b.E);
                                        vh2 vh2Var = new vh2(1, this.a, this.b.E);
                                        vh2Var.setBackgroundDrawable(etb.L0(false));
                                        if (M0 != null) {
                                            b = 5;
                                            vh2Var.e(ue6.M0(2131751497, "DeleteForAll"), "", false, false, false);
                                            str = "Cancel";
                                        } else {
                                            b = 5;
                                            Object[] objArr = {rgc.j(user)};
                                            str = "Cancel";
                                            vh2Var.e(ue6.Y(2131751496, "DeleteForUser", objArr), "", false, false, false);
                                        }
                                        vh2Var.setPadding(ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                        frameLayout.addView(vh2Var, vxe.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                        vh2Var.setOnClickListener(new ce(zArr, (byte) 12));
                                        alertDialog$Builder3.n(frameLayout);
                                        alertDialog$Builder3.a.H = (byte) 9;
                                        alertDialog$Builder3.j(ue6.M0(2131751555, "Delete"), new wc8(this, zArr, b));
                                        alertDialog$Builder3.g(ue6.M0(2131752562, str), null);
                                        hd hdVar3 = alertDialog$Builder3.a;
                                        this.b.b2(alertDialog$Builder3);
                                        textView = (TextView) hdVar3.c(-1);
                                        if (textView == null) {
                                            cub.X(textView, etb.q7, this.b.w2);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                str = "Cancel";
                                b = 5;
                                alertDialog$Builder3.j(ue6.M0(2131751555, "Delete"), new wc8(this, zArr, b));
                                alertDialog$Builder3.g(ue6.M0(2131752562, str), null);
                                hd hdVar32 = alertDialog$Builder3.a;
                                this.b.b2(alertDialog$Builder3);
                                textView = (TextView) hdVar32.c(-1);
                                if (textView == null) {
                                }
                            }
                        }
                    }
                    str = "Cancel";
                    b = 5;
                    alertDialog$Builder3.j(ue6.M0(2131751555, "Delete"), new wc8(this, zArr, b));
                    alertDialog$Builder3.g(ue6.M0(2131752562, str), null);
                    hd hdVar322 = alertDialog$Builder3.a;
                    this.b.b2(alertDialog$Builder3);
                    textView = (TextView) hdVar322.c(-1);
                    if (textView == null) {
                    }
                }
            }
            z = false;
            ?? alertDialog$Builder32 = new AlertDialog$Builder(this.b.E);
            c0 = this.b.d.c0();
            if (c0 == null) {
            }
            boolean[] zArr2 = new boolean[1];
            z77Var3 = this.b.S4;
            if (z77Var3 != null) {
                A0 = z77Var3.A0();
                if (!bh3.B(A0)) {
                }
            }
            str = "Cancel";
            b = 5;
            alertDialog$Builder32.j(ue6.M0(2131751555, "Delete"), new wc8(this, zArr2, b));
            alertDialog$Builder32.g(ue6.M0(2131752562, str), null);
            hd hdVar3222 = alertDialog$Builder32.a;
            this.b.b2(alertDialog$Builder32);
            textView = (TextView) hdVar3222.c(-1);
            if (textView == null) {
            }
        }
    }
}
