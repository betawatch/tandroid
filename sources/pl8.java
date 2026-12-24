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
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pl8 extends d6 {
    public final /* synthetic */ k0c a;
    public final /* synthetic */ PhotoViewer b;

    public pl8(PhotoViewer photoViewer, k0c k0cVar) {
        this.b = photoViewer;
        this.a = k0cVar;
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
                uf4.I(photoViewer.U);
                gu5 gu5Var = photoViewer.Z4;
                File M = uf4.M(gu5Var == null ? null : gu5Var.f, PhotoViewer.p0(gu5Var), photoViewer.y5 != 0 || photoViewer.A5, true);
                File file = new File(uf4.B(4), M.getName());
                uf4.I(photoViewer.U);
                gu5 gu5Var2 = photoViewer.Z4;
                File M2 = uf4.M(gu5Var2 != null ? gu5Var2.f : null, PhotoViewer.p0(gu5Var2), false, true);
                if (!M.exists() && !file.exists() && !M2.exists()) {
                    return false;
                }
            } else if (photoViewer.j7 == null) {
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x03d9, code lost:
    
        if (xr1.u(r0) != false) goto L197;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:341:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0221  */
    /* JADX WARN: Type inference failed for: r0v10, types: [org.telegram.ui.LaunchActivity] */
    /* JADX WARN: Type inference failed for: r0v173 */
    /* JADX WARN: Type inference failed for: r0v174 */
    /* JADX WARN: Type inference failed for: r0v182 */
    /* JADX WARN: Type inference failed for: r0v236 */
    /* JADX WARN: Type inference failed for: r0v237 */
    /* JADX WARN: Type inference failed for: r0v239 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r2v176 */
    /* JADX WARN: Type inference failed for: r2v177 */
    /* JADX WARN: Type inference failed for: r2v183 */
    /* JADX WARN: Type inference failed for: r2v68, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v86, types: [org.telegram.ui.PhotoViewer] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v30, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v37 */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        fc7 fc7Var;
        TLObject tLObject;
        gu5 gu5Var;
        TLRPC.Photo photo;
        String str;
        ps1 ps1Var;
        View findViewWithTag;
        boolean z;
        String c0;
        gu5 gu5Var2;
        fc7 fc7Var2;
        fc7 fc7Var3;
        int i2;
        String str2;
        vd vdVar;
        TextView textView;
        long D0;
        TLRPC.Chat M0;
        TLRPC.User user;
        int i3;
        qn8 qn8Var;
        boolean z2;
        ArrayList arrayList;
        ac7 S6;
        ?? r0;
        fc7 fc7Var4;
        TLRPC.Message message;
        String str3;
        String str4;
        ac7 ac7Var;
        File file;
        ?? r13;
        boolean a;
        ?? r2;
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (i == -1) {
            sm8 sm8Var = this.b.M1;
            if (sm8Var == null || !sm8Var.k0()) {
                boolean L0 = this.b.L0();
                PhotoViewer photoViewer = this.b;
                if (L0) {
                    photoViewer.A(false);
                    return;
                } else {
                    photoViewer.C(true, false);
                    return;
                }
            }
            return;
        }
        byte b = 0;
        r9 = null;
        File file2 = null;
        if (i == 2) {
            PhotoViewer photoViewer2 = this.b;
            if (photoViewer2.j7 != null && !photoViewer2.l2) {
                return;
            }
            if ((Build.VERSION.SDK_INT <= 28 || l21.b) && photoViewer2.E.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.b.E.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            final ArrayList arrayList2 = new ArrayList(1);
            PhotoViewer photoViewer3 = this.b;
            zv1 zv1Var = photoViewer3.k4;
            if (zv1Var != null) {
                str4 = "ThisPhoto";
                ac7Var = zv1Var.S6(photoViewer3.S4.g1());
            } else {
                str4 = "ThisPhoto";
                ac7Var = null;
            }
            if (ac7Var != null) {
                arrayList2.addAll(ac7Var.d);
            } else {
                arrayList2.add(this.b.S4);
            }
            if (arrayList2.size() > 1) {
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    fc7 fc7Var5 = (fc7) arrayList2.get(i4);
                    if (fc7Var5.N3()) {
                        z6 = true;
                    } else if (fc7Var5.R4()) {
                        z4 = true;
                    } else {
                        z5 = true;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.E, this.a);
                alertDialog$Builder.k(wi6.M0(2131745531, "SaveGroupMedia"));
                alertDialog$Builder.f(wi6.M0(2131745530, "SaveGroupMediaMessage"));
                alertDialog$Builder.a.J = p0c.Yg;
                fc7 fc7Var6 = this.b.S4;
                String M02 = (fc7Var6 == null || !fc7Var6.R4() || this.b.S4.N3()) ? wi6.M0(2131743618, str4) : wi6.M0(2131743619, "ThisMedia");
                final byte b2 = true ? (byte) 1 : (byte) 0;
                alertDialog$Builder.g(M02, new vd(this) { // from class: hl8
                    public final /* synthetic */ pl8 b;

                    {
                        this.b = this;
                    }

                    @Override // vd
                    public final void u(de deVar, int i5) {
                        File P;
                        byte b3 = b2;
                        pl8 pl8Var = this.b;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList3 = new ArrayList(1);
                                PhotoViewer photoViewer4 = pl8Var.b;
                                arrayList3.add(photoViewer4.S4);
                                photoViewer4.k2(arrayList3);
                                break;
                            default:
                                PhotoViewer photoViewer5 = pl8Var.b;
                                fc7 fc7Var7 = photoViewer5.S4;
                                if (fc7Var7 != null) {
                                    File file3 = null;
                                    if ((fc7.r1(fc7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && fc7.r1(photoViewer5.S4.k).webpage != null && fc7.r1(photoViewer5.S4.k).webpage.document == null) {
                                        TLObject n0 = photoViewer5.n0(photoViewer5.O4, null);
                                        uf4.I(photoViewer5.U);
                                        P = uf4.M(n0, null, true, true);
                                    } else {
                                        uf4.I(photoViewer5.U);
                                        P = uf4.P(photoViewer5.S4.k, false, true);
                                    }
                                    boolean V4 = fc7.V4(photoViewer5.S4.k);
                                    boolean N3 = photoViewer5.S4.N3();
                                    if (N3) {
                                        TLRPC.Document document = fc7.r1(photoViewer5.S4.k) != null ? fc7.r1(photoViewer5.S4.k).document : null;
                                        if (document != null) {
                                            uf4.I(photoViewer5.U);
                                            File M = uf4.M(document, null, false, true);
                                            if (M == null || !M.exists()) {
                                                uf4.I(photoViewer5.U);
                                                file3 = uf4.M(document, null, true, true);
                                            } else {
                                                file3 = M;
                                            }
                                        }
                                    }
                                    if (!N3) {
                                        if (P != null && P.exists()) {
                                            MediaController.b0(P.toString(), photoViewer5.E, V4 ? 1 : 0, null, null, new kl8(pl8Var, V4, (byte) 0));
                                            break;
                                        } else {
                                            photoViewer5.e2();
                                            break;
                                        }
                                    } else if (P != null && P.exists() && file3 != null && file3.exists()) {
                                        MediaController.a0(P.toString(), file3.toString(), photoViewer5.E, new gl8(pl8Var, (byte) 1));
                                        break;
                                    } else {
                                        photoViewer5.e2();
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                String G = (z4 || z6) ? wi6.G(arrayList2.size(), "AllNMedia", new Object[0]) : wi6.G(arrayList2.size(), "AllNPhotos", new Object[0]);
                final boolean z7 = z4;
                final boolean z8 = z5;
                final boolean z9 = z6;
                alertDialog$Builder.j(G, new vd() { // from class: ml8
                    /* JADX WARN: Type inference failed for: r1v0, types: [il8] */
                    @Override // vd
                    public final void u(de deVar, int i5) {
                        File P;
                        final pl8 pl8Var = pl8.this;
                        PhotoViewer photoViewer4 = pl8Var.b;
                        final byte b3 = 1;
                        final int[] iArr = new int[1];
                        final int[] iArr2 = new int[1];
                        final boolean z10 = z7;
                        final boolean z11 = z8;
                        final boolean z12 = z9;
                        final ?? r1 = new Runnable() { // from class: il8
                            @Override // java.lang.Runnable
                            public final void run() {
                                int[] iArr3 = iArr2;
                                int i6 = iArr3[0] + 1;
                                iArr3[0] = i6;
                                int i7 = iArr[0];
                                if (i6 == i7) {
                                    mn8 mn8Var = pl8.this.b.f0;
                                    boolean z13 = z10;
                                    int i8 = (z11 ? 1 : 0) + (z13 ? 1 : 0);
                                    boolean z14 = z12;
                                    new j41(mn8Var, null).m(i8 + (z14 ? 1 : 0) > 1 ? i41.w : z14 ? i7 > 1 ? i41.s : i41.r : z13 ? i7 > 1 ? i41.n : i41.h : i7 > 1 ? i41.f : i41.e, i7, -115203550, -1, null).j();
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
                            fc7 fc7Var7 = (fc7) arrayList3.get(i6);
                            if (fc7Var7 != null) {
                                File file3 = null;
                                if ((fc7.r1(fc7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && fc7.r1(fc7Var7.k).webpage != null && fc7.r1(fc7Var7.k).webpage.document == null) {
                                    uf4.I(photoViewer4.U);
                                    P = uf4.M(photoViewer4.n0(photoViewer4.O4, null), null, true, true);
                                } else {
                                    uf4.I(photoViewer4.U);
                                    P = uf4.P(fc7Var7.k, false, true);
                                }
                                boolean V4 = fc7.V4(fc7Var7.k);
                                boolean N3 = fc7Var7.N3();
                                if (N3) {
                                    TLRPC.Document document = fc7.r1(fc7Var7.k) != null ? fc7.r1(fc7Var7.k).document : null;
                                    if (document != null) {
                                        uf4.I(photoViewer4.U);
                                        File M = uf4.M(document, null, false, true);
                                        if (M == null || !M.exists()) {
                                            uf4.I(photoViewer4.U);
                                            file3 = uf4.M(document, null, true, true);
                                        } else {
                                            file3 = M;
                                        }
                                    }
                                }
                                if (N3 && P != null && P.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    if (file3 == null || !file3.exists()) {
                                        MediaController.b0(P.toString(), photoViewer4.E, 0, null, null, new cqc() { // from class: jl8
                                            @Override // cqc
                                            public final void a(Object obj) {
                                                byte b5 = b3;
                                                il8 il8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        bm.g3(il8Var);
                                                        break;
                                                    case 1:
                                                        bm.g3(il8Var);
                                                        break;
                                                    default:
                                                        bm.g3(il8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        MediaController.a0(P.toString(), file3.toString(), photoViewer4.E, new cqc() { // from class: jl8
                                            @Override // cqc
                                            public final void a(Object obj) {
                                                byte b5 = b4;
                                                il8 il8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        bm.g3(il8Var);
                                                        break;
                                                    case 1:
                                                        bm.g3(il8Var);
                                                        break;
                                                    default:
                                                        bm.g3(il8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                } else if (!N3 && P != null && P.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    final byte b5 = 2;
                                    MediaController.b0(P.toString(), photoViewer4.E, V4 ? 1 : 0, null, null, new cqc() { // from class: jl8
                                        @Override // cqc
                                        public final void a(Object obj) {
                                            byte b52 = b5;
                                            il8 il8Var = r1;
                                            switch (b52) {
                                                case 0:
                                                    bm.g3(il8Var);
                                                    break;
                                                case 1:
                                                    bm.g3(il8Var);
                                                    break;
                                                default:
                                                    bm.g3(il8Var);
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
                alertDialog$Builder.h(wi6.M0(2131752564, "Cancel"), new ze8((byte) 6));
                de deVar = alertDialog$Builder.a;
                deVar.k(this.b.z0(p0c.dh));
                deVar.show();
                View d = deVar.d(-3);
                if (d instanceof TextView) {
                    int i5 = p0c.k7;
                    r1c.X((TextView) d, i5, this.b.w2);
                    d.setBackground(p0c.H0(bm.M(3.0f), this.b.z0(i5)));
                    ViewGroup viewGroup = deVar.u0;
                    if ((viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getOrientation() == 1) {
                        d.bringToFront();
                    }
                }
                deVar.p(this.b.z0(p0c.Qg));
                return;
            }
            PhotoViewer photoViewer4 = this.b;
            fc7 fc7Var7 = photoViewer4.S4;
            if (fc7Var7 == null) {
                gu5 gu5Var3 = photoViewer4.Z4;
                if (gu5Var3 != null) {
                    String p0 = PhotoViewer.p0(gu5Var3);
                    uf4.I(this.b.U);
                    PhotoViewer photoViewer5 = this.b;
                    gu5 gu5Var4 = photoViewer5.Z4;
                    File M = uf4.M(gu5Var4 == null ? null : gu5Var4.f, p0, photoViewer5.y5 != 0 || photoViewer5.A5, true);
                    if (M != null && !M.exists()) {
                        uf4.I(this.b.U);
                        gu5 gu5Var5 = this.b.Z4;
                        M = uf4.M(gu5Var5 == null ? null : gu5Var5.f, p0, false, true);
                    }
                    if (p0 != null) {
                        p0 = p0.toLowerCase();
                    }
                    r13 = p0 != null && (p0.equals("webm") || p0.equals("mp4") || p0.equals("gif"));
                    file = M;
                } else {
                    nn8 nn8Var = photoViewer4.j7;
                    if (nn8Var != null) {
                        file = nn8Var.b(photoViewer4.O4);
                        PhotoViewer photoViewer6 = this.b;
                        a = photoViewer6.j7.a(photoViewer6.O4);
                    } else {
                        file = null;
                        r13 = 0;
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(uf4.B(4), file.getName());
                }
                fc7 fc7Var8 = this.b.S4;
                r2 = fc7Var8 == null && fc7Var8.N3();
                if (r2 != false) {
                    TLRPC.Document document = fc7.r1(this.b.S4.k) != null ? fc7.r1(this.b.S4.k).document : null;
                    if (document != null) {
                        uf4.I(this.b.U);
                        file2 = uf4.N(document, false);
                        if (file2 == null || !file2.exists()) {
                            uf4.I(this.b.U);
                            file2 = uf4.N(document, true);
                        }
                    }
                }
                if (r2 == true) {
                    if (file == null || !file.exists()) {
                        this.b.e2();
                        return;
                    } else {
                        MediaController.b0(file.toString(), this.b.E, r13, null, null, new kl8(this, r13, true ? (byte) 1 : (byte) 0));
                        return;
                    }
                }
                if (file == null || !file.exists() || file2 == null || !file2.exists()) {
                    this.b.e2();
                    return;
                } else {
                    MediaController.a0(file.toString(), file2.toString(), this.b.E, new gl8(this, b));
                    return;
                }
            }
            if ((fc7.r1(fc7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && fc7.r1(this.b.S4.k).webpage != null && fc7.r1(this.b.S4.k).webpage.document == null) {
                PhotoViewer photoViewer7 = this.b;
                TLObject n0 = photoViewer7.n0(photoViewer7.O4, null);
                uf4.I(this.b.U);
                file = uf4.N(n0, true);
                if (!file.exists()) {
                    file = new File(uf4.B(4), file.getName());
                }
            } else {
                uf4.I(this.b.U);
                file = uf4.O(this.b.S4.k);
            }
            a = this.b.S4.R4();
            r13 = a;
            if (file != null) {
                file = new File(uf4.B(4), file.getName());
            }
            fc7 fc7Var82 = this.b.S4;
            if (fc7Var82 == null) {
            }
            if (r2 != false) {
            }
            if (r2 == true) {
            }
        } else {
            if (i == 24) {
                vj2 K = vj2.K();
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                K.a0(photoViewer8.k0());
                this.b.H0.performClick();
                return;
            }
            if (i == 3) {
                PhotoViewer photoViewer9 = this.b;
                if (photoViewer9.D5 != 0) {
                    photoViewer9.r4 = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", this.b.D5);
                    bu6 bu6Var = new bu6(bundle, null);
                    PhotoViewer photoViewer10 = this.b;
                    zv1 zv1Var2 = photoViewer10.k4;
                    if (zv1Var2 != null) {
                        bu6Var.c = zv1Var2.u8;
                    }
                    photoViewer10.C(false, false);
                    Activity activity = this.b.E;
                    if (activity instanceof LaunchActivity) {
                        ((LaunchActivity) activity).v0(bu6Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 5 || i == 21 || i == 127) {
                if (this.b.S4 != null) {
                    Bundle bundle2 = new Bundle();
                    PhotoViewer photoViewer11 = this.b;
                    long j = photoViewer11.D5;
                    fc7 fc7Var9 = photoViewer11.S4;
                    if (fc7Var9 != null) {
                        j = fc7Var9.D0();
                    }
                    if (qi3.B(j)) {
                        bundle2.putInt("enc_id", qi3.h(j));
                    } else if (qi3.D(j)) {
                        bundle2.putLong("user_id", j);
                    } else {
                        TLRPC.Chat M03 = pk7.u1(this.b.U).M0(Long.valueOf(-j));
                        if (M03 != null && M03.migrated_to != null) {
                            bundle2.putLong("migrated_to", j);
                            j = -M03.migrated_to.channel_id;
                        }
                        bundle2.putLong("chat_id", -j);
                    }
                    bundle2.putInt("message_id", this.b.S4.i1());
                    if (i == 21) {
                        bundle2.putInt("reply_to", this.b.S4.i1());
                    }
                    if (i == 127) {
                        bundle2.putInt("edit_message", this.b.S4.i1());
                    }
                    xw7.f(this.b.U).k(xw7.s, new Object[0]);
                    Activity activity2 = this.b.E;
                    if (activity2 instanceof LaunchActivity) {
                        ?? r02 = (LaunchActivity) activity2;
                        boolean z10 = r02.S() > 1 || bm.S1();
                        zv1 zv1Var3 = new zv1(bundle2);
                        qn8 qn8Var2 = this.b.d;
                        if (qn8Var2 != null) {
                            qn8Var2.Y(zv1Var3);
                        }
                        r02.v0(zv1Var3, z10, true);
                    }
                    this.b.C(false, false);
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
                if (photoViewer13.l4 == null || photoViewer13.d == null || (fc7Var4 = photoViewer13.S4) == null || (message = fc7Var4.k) == null) {
                    return;
                }
                if (!TextUtils.isEmpty(message.attachPath)) {
                    str3 = this.b.S4.k.attachPath;
                    if (!TextUtils.isEmpty(str3)) {
                    }
                }
                str3 = null;
                if (TextUtils.isEmpty(str3)) {
                    uf4.I(this.b.U);
                    File Q = uf4.Q(this.b.S4.k);
                    if (Q != null && Q.exists()) {
                        str3 = Q.getAbsolutePath();
                    }
                }
                String str5 = str3;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                zv1 zv1Var4 = this.b.k4;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new xv6(0, str5, 0, false, 0, 0));
                this.b.p1(arrayList3, 0, 11, false, new nl8(), zv1Var4);
                this.b.V(null, null, false, null);
                this.b.v1();
                fz2.e().T = null;
                return;
            }
            if (i == 4) {
                PhotoViewer photoViewer14 = this.b;
                fc7 fc7Var10 = photoViewer14.S4;
                if (fc7Var10 == null || !(photoViewer14.E instanceof LaunchActivity)) {
                    return;
                }
                if (!fc7Var10.r1) {
                    long D02 = fc7Var10.D0();
                    if (qi3.y(D02)) {
                        z2 = bf2.V(pk7.u1(this.b.U).M0(Long.valueOf(-D02)));
                        PhotoViewer photoViewer15 = this.b;
                        ((LaunchActivity) photoViewer15.E).P0(photoViewer15.S4.K1);
                        arrayList = new ArrayList(1);
                        PhotoViewer photoViewer16 = this.b;
                        zv1 zv1Var5 = photoViewer16.k4;
                        S6 = zv1Var5 != null ? zv1Var5.S6(photoViewer16.S4.g1()) : null;
                        if (S6 == null) {
                            arrayList.addAll(S6.d);
                        } else {
                            arrayList.add(this.b.S4);
                        }
                        if (!z2 && arrayList.size() <= 1) {
                            this.b.k2(arrayList);
                            return;
                        }
                        if (arrayList.size() > 1) {
                            Bundle bundle3 = new Bundle();
                            bundle3.putBoolean("onlySelect", true);
                            bundle3.putBoolean("canSelectTopics", true);
                            bundle3.putInt("dialogsType", 3);
                            om3 om3Var = new om3(bundle3);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(this.b.S4);
                            PhotoViewer photoViewer17 = this.b;
                            om3Var.E2 = new ve8(this, arrayList4, photoViewer17.k4, (byte) 2);
                            ((LaunchActivity) photoViewer17.E).v0(om3Var, false, true);
                            this.b.C(false, false);
                            return;
                        }
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            if (!((fc7) arrayList.get(i6)).a4() || ((fc7) arrayList.get(i6)).R4()) {
                                r0 = false;
                                break;
                            }
                        }
                        r0 = true;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this.b.E, this.a);
                        alertDialog$Builder2.k(wi6.M0(2131750536, "ForwardGroupMedia"));
                        alertDialog$Builder2.f(wi6.M0(2131750535, "ForwardGroupMediaMessage"));
                        alertDialog$Builder2.a.J = p0c.Yg;
                        final byte b3 = 0;
                        alertDialog$Builder2.g(r0 != false ? wi6.M0(2131743618, "ThisPhoto") : wi6.M0(2131743619, "ThisMedia"), new vd(this) { // from class: hl8
                            public final /* synthetic */ pl8 b;

                            {
                                this.b = this;
                            }

                            @Override // vd
                            public final void u(de deVar2, int i52) {
                                File P;
                                byte b32 = b3;
                                pl8 pl8Var = this.b;
                                switch (b32) {
                                    case 0:
                                        ArrayList arrayList32 = new ArrayList(1);
                                        PhotoViewer photoViewer42 = pl8Var.b;
                                        arrayList32.add(photoViewer42.S4);
                                        photoViewer42.k2(arrayList32);
                                        break;
                                    default:
                                        PhotoViewer photoViewer52 = pl8Var.b;
                                        fc7 fc7Var72 = photoViewer52.S4;
                                        if (fc7Var72 != null) {
                                            File file3 = null;
                                            if ((fc7.r1(fc7Var72.k) instanceof TLRPC.TL_messageMediaWebPage) && fc7.r1(photoViewer52.S4.k).webpage != null && fc7.r1(photoViewer52.S4.k).webpage.document == null) {
                                                TLObject n02 = photoViewer52.n0(photoViewer52.O4, null);
                                                uf4.I(photoViewer52.U);
                                                P = uf4.M(n02, null, true, true);
                                            } else {
                                                uf4.I(photoViewer52.U);
                                                P = uf4.P(photoViewer52.S4.k, false, true);
                                            }
                                            boolean V4 = fc7.V4(photoViewer52.S4.k);
                                            boolean N3 = photoViewer52.S4.N3();
                                            if (N3) {
                                                TLRPC.Document document2 = fc7.r1(photoViewer52.S4.k) != null ? fc7.r1(photoViewer52.S4.k).document : null;
                                                if (document2 != null) {
                                                    uf4.I(photoViewer52.U);
                                                    File M2 = uf4.M(document2, null, false, true);
                                                    if (M2 == null || !M2.exists()) {
                                                        uf4.I(photoViewer52.U);
                                                        file3 = uf4.M(document2, null, true, true);
                                                    } else {
                                                        file3 = M2;
                                                    }
                                                }
                                            }
                                            if (!N3) {
                                                if (P != null && P.exists()) {
                                                    MediaController.b0(P.toString(), photoViewer52.E, V4 ? 1 : 0, null, null, new kl8(pl8Var, V4, (byte) 0));
                                                    break;
                                                } else {
                                                    photoViewer52.e2();
                                                    break;
                                                }
                                            } else if (P != null && P.exists() && file3 != null && file3.exists()) {
                                                MediaController.a0(P.toString(), file3.toString(), photoViewer52.E, new gl8(pl8Var, (byte) 1));
                                                break;
                                            } else {
                                                photoViewer52.e2();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder2.j(r0 != false ? wi6.G(arrayList.size(), "AllNPhotos", new Object[0]) : wi6.G(arrayList.size(), "AllNMedia", new Object[0]), new if8(this, arrayList, (byte) 7));
                        alertDialog$Builder2.h(wi6.M0(2131752564, "Cancel"), new ze8((byte) 7));
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.k(this.b.z0(p0c.dh));
                        deVar2.show();
                        View d2 = deVar2.d(-3);
                        if (d2 instanceof TextView) {
                            int i7 = p0c.k7;
                            r1c.X((TextView) d2, i7, this.b.w2);
                            d2.setBackground(p0c.H0(bm.M(3.0f), this.b.z0(i7)));
                            ViewGroup viewGroup2 = deVar2.u0;
                            if ((viewGroup2 instanceof LinearLayout) && ((LinearLayout) viewGroup2).getOrientation() == 1) {
                                d2.bringToFront();
                            }
                        }
                        deVar2.p(this.b.z0(p0c.Qg));
                        return;
                    }
                }
                z2 = false;
                PhotoViewer photoViewer152 = this.b;
                ((LaunchActivity) photoViewer152.E).P0(photoViewer152.S4.K1);
                arrayList = new ArrayList(1);
                PhotoViewer photoViewer162 = this.b;
                zv1 zv1Var52 = photoViewer162.k4;
                if (zv1Var52 != null) {
                }
                if (S6 == null) {
                }
                if (!z2) {
                }
                if (arrayList.size() > 1) {
                }
            } else {
                if (i == 18) {
                    PhotoViewer photoViewer18 = this.b;
                    Drawable[] drawableArr2 = PhotoViewer.f9;
                    photoViewer18.j1();
                    return;
                }
                if (i == 26) {
                    PhotoViewer photoViewer19 = this.b;
                    if (photoViewer19.E == null || (qn8Var = photoViewer19.d) == null) {
                        return;
                    }
                    qn8Var.I();
                    this.b.C(true, false);
                    return;
                }
                if (i != 7) {
                    if (i == 9 || i == 16) {
                        PhotoViewer photoViewer20 = this.b;
                        Drawable[] drawableArr3 = PhotoViewer.f9;
                        photoViewer20.f1();
                        return;
                    }
                    if (i == 10) {
                        try {
                            PhotoViewer photoViewer21 = this.b;
                            if (photoViewer21.s4) {
                                s11.u(photoViewer21.E, fc7.r1(photoViewer21.S4.k).webpage.url);
                                this.b.C(false, false);
                                return;
                            }
                            fc7 fc7Var11 = photoViewer21.S4;
                            if (fc7Var11 == null) {
                                nn8 nn8Var2 = photoViewer21.j7;
                                if (nn8Var2 != null) {
                                    boolean x2 = bm.x2(nn8Var2.d(photoViewer21.O4), this.b.E);
                                    PhotoViewer photoViewer22 = this.b;
                                    if (x2) {
                                        photoViewer22.C(false, false);
                                        return;
                                    } else {
                                        photoViewer22.e2();
                                        return;
                                    }
                                }
                                return;
                            }
                            Activity activity3 = photoViewer21.E;
                            k0c k0cVar = this.a;
                            if (!fc7Var11.R4() && !this.b.S4.a4() && !this.b.S4.C4()) {
                                z3 = false;
                            }
                            boolean v2 = bm.v2(fc7Var11, activity3, k0cVar, z3);
                            PhotoViewer photoViewer23 = this.b;
                            if (v2) {
                                photoViewer23.C(false, false);
                                return;
                            } else {
                                photoViewer23.e2();
                                return;
                            }
                        } catch (Exception e) {
                            zf4.f(e);
                            return;
                        }
                    }
                    if (i == 11 || i == 13) {
                        PhotoViewer photoViewer24 = this.b;
                        if (photoViewer24.E == null || (fc7Var = photoViewer24.S4) == null) {
                            return;
                        }
                        boolean z11 = fc7.r1(fc7Var.k) instanceof TLRPC.TL_messageMediaPhoto;
                        fc7 fc7Var12 = this.b.S4;
                        if (z11) {
                            tLObject = fc7.r1(fc7Var12.k).photo;
                        } else if (!(fc7.r1(fc7Var12.k) instanceof TLRPC.TL_messageMediaDocument)) {
                            return;
                        } else {
                            tLObject = fc7.r1(this.b.S4.k).document;
                        }
                        TLObject tLObject2 = tLObject;
                        PhotoViewer photoViewer25 = this.b;
                        PhotoViewer photoViewer26 = this.b;
                        photoViewer25.U3 = new ol8(this, photoViewer26.E, photoViewer26.S4, tLObject2, this.a);
                        this.b.U3.show();
                        return;
                    }
                    if (i == 6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b.p0.b;
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(6)) == null || findViewWithTag.getVisibility() != 0) {
                            return;
                        }
                        PhotoViewer photoViewer27 = this.b;
                        if (!photoViewer27.s4) {
                            photoViewer27.s2();
                            return;
                        }
                        if (photoViewer27.g0.d()) {
                            if (PhotoViewer.m9 != null) {
                                PhotoViewer.m9.M();
                            }
                            this.b.J3 = true;
                            PhotoViewer.m9 = PhotoViewer.l9;
                            PhotoViewer.l9 = null;
                            PhotoViewer photoViewer28 = this.b;
                            photoViewer28.e = false;
                            photoViewer28.f = false;
                            rn8 rn8Var = photoViewer28.c5;
                            if (rn8Var != null) {
                                ImageReceiver imageReceiver = rn8Var.a;
                                if (!imageReceiver.R0) {
                                    imageReceiver.t0(true, true);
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
                            uf4.I(photoViewer30.U).d(this.b.S4.I0());
                            this.b.x1(false);
                            this.b.j0.setTag(r2);
                            this.b.j0.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (i == 12) {
                        PhotoViewer photoViewer31 = this.b;
                        fc7 fc7Var13 = photoViewer31.S4;
                        if (fc7Var13 != null) {
                            TLRPC.Document I0 = fc7Var13.I0();
                            PhotoViewer photoViewer32 = this.b;
                            zv1 zv1Var6 = photoViewer32.k4;
                            if (zv1Var6 == null || (ps1Var = zv1Var6.b0) == null) {
                                uz6.e0(photoViewer32.U).c(I0, (int) (System.currentTimeMillis() / 1000), true);
                            } else {
                                ps1Var.i(I0);
                            }
                            pk7.u1(this.b.U).H4(this.b.S4, I0);
                        } else {
                            nn8 nn8Var3 = photoViewer31.j7;
                            if (nn8Var3 == null) {
                                return;
                            }
                            TLObject d3 = nn8Var3.d(photoViewer31.O4);
                            if (d3 instanceof TLRPC.Document) {
                                TLRPC.Document document2 = (TLRPC.Document) d3;
                                uz6.e0(this.b.U).c(document2, (int) (System.currentTimeMillis() / 1000), true);
                                pk7.u1(this.b.U).H4(this.b.j7.g(), document2);
                            }
                        }
                        mn8 mn8Var = this.b.f0;
                        if (mn8Var != null) {
                            j41.a0(mn8Var, this.a).o(i41.E, this.a).j();
                            return;
                        }
                        return;
                    }
                    if (i != 14) {
                        if (i == 15) {
                            uf4.I(this.b.U);
                            gu5 gu5Var6 = this.b.Z4;
                            File M2 = uf4.M(gu5Var6 == null ? null : gu5Var6.f, PhotoViewer.p0(gu5Var6), true, true);
                            PhotoViewer photoViewer33 = this.b;
                            boolean z12 = photoViewer33.Z4.p == 2;
                            if (z12) {
                                uf4.I(photoViewer33.U);
                                gu5 gu5Var7 = this.b.Y4;
                                str = uf4.M(gu5Var7 == null ? null : gu5Var7.f, PhotoViewer.p0(gu5Var7), true, true).getAbsolutePath();
                            } else {
                                str = null;
                            }
                            this.b.d.g(M2.getAbsolutePath(), str, z12);
                            return;
                        }
                        if (i == 19) {
                            PhotoViewer photoViewer34 = this.b;
                            int i8 = photoViewer34.P4;
                            if (i8 < 0 || i8 >= photoViewer34.X6.size()) {
                                return;
                            }
                            PhotoViewer photoViewer35 = this.b;
                            fc7 fc7Var14 = (fc7) photoViewer35.X6.get(photoViewer35.P4);
                            this.b.m5 = true;
                            final byte b4 = true ? (byte) 1 : (byte) 0;
                            bm.h3(new Runnable(this) { // from class: ll8
                                public final /* synthetic */ pl8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    pl8 pl8Var = this.b;
                                    switch (b5) {
                                        case 0:
                                            t7 t7Var = pl8Var.b.p0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = pl8Var.b;
                                            photoViewer36.p0.u(19);
                                            photoViewer36.p0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = pl8Var.b;
                                            photoViewer37.p0.S(19);
                                            photoViewer37.p0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.G2();
                            pk7.u1(this.b.U).l4.M(fc7Var14, new xk8(this.b, (byte) 6));
                            return;
                        }
                        if (i == 20) {
                            this.b.m5 = false;
                            final byte b5 = 2;
                            bm.h3(new Runnable(this) { // from class: ll8
                                public final /* synthetic */ pl8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    pl8 pl8Var = this.b;
                                    switch (b52) {
                                        case 0:
                                            t7 t7Var = pl8Var.b.p0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = pl8Var.b;
                                            photoViewer36.p0.u(19);
                                            photoViewer36.p0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = pl8Var.b;
                                            photoViewer37.p0.S(19);
                                            photoViewer37.p0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.G2();
                            return;
                        }
                        if (i == 126) {
                            ftc ftcVar = this.b.l7;
                            if (ftcVar != null) {
                                ftcVar.j();
                                return;
                            }
                            return;
                        }
                        if (i != 22) {
                            if (i == 23) {
                                PhotoViewer photoViewer36 = this.b;
                                gu5 gu5Var8 = photoViewer36.Y4;
                                TLRPC.Photo photo2 = ((gu5Var8 == null || (photo = gu5Var8.l) == null) && ((gu5Var = photoViewer36.Z4) == null || (photo = gu5Var.l) == null)) ? null : photo;
                                if (photo2 != null) {
                                    dk.G(photoViewer36.U, photoViewer36.y5, new n83(), photoViewer36.E, photo2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        PhotoViewer photoViewer37 = this.b;
                        boolean z13 = !photoViewer37.Z2;
                        photoViewer37.Z2 = z13;
                        ctc.m0(photoViewer37.S4, z13);
                        PhotoViewer photoViewer38 = this.b;
                        ctc ctcVar = photoViewer38.G2;
                        if (ctcVar != null) {
                            ctcVar.r0(photoViewer38.Z2);
                        }
                        PhotoViewer photoViewer39 = this.b;
                        photoViewer39.t0.g(photoViewer39.Z2);
                        PhotoViewer photoViewer40 = this.b;
                        photoViewer40.t0.setSelectorColor(photoViewer40.Z2 ? 259241196 : 268435455);
                        return;
                    }
                    PhotoViewer photoViewer41 = this.b;
                    TLRPC.Photo photo3 = (TLRPC.Photo) photoViewer41.e7.get(photoViewer41.O4);
                    if (photo3 == null || photo3.sizes.isEmpty()) {
                        return;
                    }
                    TLRPC.PhotoSize w = uf4.w(800, photo3.sizes);
                    TLRPC.PhotoSize w2 = uf4.w(90, photo3.sizes);
                    znc h = znc.h(this.b.U);
                    PhotoViewer photoViewer42 = this.b;
                    if (photoViewer42.y5 == h.n) {
                        TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tLMethod_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = photo3.id;
                        tL_inputPhoto.access_hash = photo3.access_hash;
                        tL_inputPhoto.file_reference = photo3.file_reference;
                        ConnectionsManager.getInstance(this.b.U).sendRequest(tLMethod_photos_updateProfilePhoto, new lc8(this, h, photo3, (byte) 2));
                        TLRPC.User Z1 = pk7.u1(this.b.U).Z1(Long.valueOf(h.n));
                        if (Z1 != null) {
                            TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                            userProfilePhoto.photo_id = photo3.id;
                            userProfilePhoto.dc_id = photo3.dc_id;
                            userProfilePhoto.photo_small = w2.location;
                            userProfilePhoto.photo_big = w.location;
                            h.v(Z1);
                            h.u(true);
                            xw7.f(this.b.U).k(xw7.l0, new Object[0]);
                        }
                    } else {
                        TLRPC.Chat M04 = pk7.u1(photoViewer42.U).M0(Long.valueOf(-this.b.y5));
                        if (M04 == null) {
                            return;
                        }
                        TLRPC.TL_inputChatPhoto tL_inputChatPhoto = new TLRPC.TL_inputChatPhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto2 = new TLRPC.TL_inputPhoto();
                        tL_inputChatPhoto.id = tL_inputPhoto2;
                        tL_inputPhoto2.id = photo3.id;
                        tL_inputPhoto2.access_hash = photo3.access_hash;
                        tL_inputPhoto2.file_reference = photo3.file_reference;
                        pk7.u1(this.b.U).z(-this.b.y5, tL_inputChatPhoto, null, null, null, 0.0d, null, null, null, null);
                        TLRPC.ChatPhoto chatPhoto = M04.photo;
                        chatPhoto.dc_id = photo3.dc_id;
                        chatPhoto.photo_small = w2.location;
                        chatPhoto.photo_big = w.location;
                        xw7.f(this.b.U).k(2, 2);
                    }
                    this.b.h7 = gu5.i(w, photo3);
                    PhotoViewer photoViewer43 = this.b;
                    photoViewer43.e7.remove(photoViewer43.O4);
                    this.b.e7.add(0, photo3);
                    PhotoViewer photoViewer44 = this.b;
                    gu5 gu5Var9 = (gu5) photoViewer44.Z6.get(photoViewer44.O4);
                    PhotoViewer photoViewer45 = this.b;
                    photoViewer45.Z6.remove(photoViewer45.O4);
                    this.b.Z6.add(0, gu5Var9);
                    PhotoViewer photoViewer46 = this.b;
                    gu5 gu5Var10 = (gu5) photoViewer46.a7.get(photoViewer46.O4);
                    PhotoViewer photoViewer47 = this.b;
                    photoViewer47.a7.remove(photoViewer47.O4);
                    this.b.a7.add(0, gu5Var10);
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
                    yj7 U0 = pk7.u1(this.b.U).U0(this.b.y5);
                    int i9 = 0;
                    while (true) {
                        if (i9 >= U0.b.size()) {
                            break;
                        }
                        TLRPC.Photo photo4 = (TLRPC.Photo) U0.b.get(i9);
                        if (photo4 != null && photo4.id == photo3.id) {
                            U0.c(i9);
                            break;
                        }
                        i9++;
                    }
                    PhotoViewer photoViewer52 = this.b;
                    photoViewer52.O4 = -1;
                    photoViewer52.L1(0);
                    tk5 tk5Var = this.b.m1;
                    tk5Var.d.clear();
                    tk5Var.e.clear();
                    tk5Var.c.clear();
                    this.b.m1.b();
                    PhotoViewer photoViewer53 = this.b;
                    photoViewer53.o1.m(photoViewer53.y5, photoViewer53.Z4 == photoViewer53.Y4 ? null : 1, 22);
                    final byte b6 = 0;
                    bm.h3(new Runnable(this) { // from class: ll8
                        public final /* synthetic */ pl8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b6;
                            pl8 pl8Var = this.b;
                            switch (b52) {
                                case 0:
                                    t7 t7Var = pl8Var.b.p0;
                                    if (t7Var != null) {
                                        t7Var.u(14);
                                        break;
                                    }
                                    break;
                                case 1:
                                    PhotoViewer photoViewer362 = pl8Var.b;
                                    photoViewer362.p0.u(19);
                                    photoViewer362.p0.S(20);
                                    break;
                                default:
                                    PhotoViewer photoViewer372 = pl8Var.b;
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
                fc7 fc7Var15 = photoViewer54.S4;
                if (fc7Var15 != null && !fc7Var15.r1) {
                    long D03 = fc7Var15.D0();
                    if (qi3.y(D03)) {
                        z = bf2.T(pk7.u1(this.b.U).M0(Long.valueOf(-D03)));
                        ?? alertDialog$Builder3 = new AlertDialog$Builder(this.b.E);
                        c0 = this.b.d.c0();
                        if (c0 == null) {
                            alertDialog$Builder3.k(wi6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                            alertDialog$Builder3.f(c0);
                        } else {
                            PhotoViewer photoViewer55 = this.b;
                            if (photoViewer55.s4 || (!((gu5Var2 = photoViewer55.Z4) == null || gu5Var2 == photoViewer55.Y4) || ((fc7Var2 = photoViewer55.S4) != null && fc7Var2.R4()))) {
                                alertDialog$Builder3.k(wi6.M0(2131754068, "AreYouSureDeleteVideoTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(wi6.Y(2131754069, "AreYouSureDeleteVideoEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(wi6.Y(2131754070, "AreYouSureDeleteVideo", new Object[0]));
                                }
                            } else {
                                fc7 fc7Var16 = this.b.S4;
                                if (fc7Var16 == null || !fc7Var16.A3()) {
                                    alertDialog$Builder3.k(wi6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(wi6.Y(2131754080, "AreYouSureDeletePhotoEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(wi6.Y(2131754081, "AreYouSureDeletePhoto", new Object[0]));
                                    }
                                } else {
                                    alertDialog$Builder3.k(wi6.M0(2131754082, "AreYouSureDeleteGIFTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(wi6.Y(2131754083, "AreYouSureDeleteGIFEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(wi6.Y(2131754084, "AreYouSureDeleteGIF", new Object[0]));
                                    }
                                }
                            }
                        }
                        boolean[] zArr = new boolean[1];
                        fc7Var3 = this.b.S4;
                        if (fc7Var3 != null && !fc7Var3.r1) {
                            D0 = fc7Var3.D0();
                            if (!qi3.B(D0)) {
                                boolean D = qi3.D(D0);
                                int i10 = this.b.U;
                                if (D) {
                                    user = pk7.u1(i10).Z1(Long.valueOf(D0));
                                    M0 = null;
                                } else {
                                    M0 = pk7.u1(i10).M0(Long.valueOf(-D0));
                                    user = null;
                                }
                                if (user != null || !bf2.T(M0)) {
                                    int currentTime = ConnectionsManager.getInstance(this.b.U).getCurrentTime();
                                    int i11 = this.b.U;
                                    int i12 = user != null ? pk7.u1(i11).W2 : pk7.u1(i11).V2;
                                    if ((user != null && user.id != znc.h(this.b.U).e()) || M0 != null) {
                                        ?? r4 = user != null && pk7.u1(this.b.U).X2;
                                        fc7 fc7Var17 = this.b.S4;
                                        TLRPC.MessageAction messageAction = fc7Var17.k.action;
                                        if ((messageAction == null || (messageAction instanceof TLRPC.TL_messageActionEmpty)) && ((fc7Var17.X3() || r4 != false || bf2.N(M0)) && currentTime - this.b.S4.k.date <= i12)) {
                                            ?? frameLayout = new FrameLayout(this.b.E);
                                            dj2 dj2Var = new dj2(1, this.a, this.b.E);
                                            dj2Var.setBackgroundDrawable(p0c.L0(false));
                                            if (M0 != null) {
                                                str2 = "Cancel";
                                                i3 = 0;
                                                vdVar = null;
                                                i2 = 2131752564;
                                                dj2Var.e(wi6.M0(2131751496, "DeleteForAll"), "", false, false, false);
                                            } else {
                                                i3 = 0;
                                                vdVar = null;
                                                i2 = 2131752564;
                                                str2 = "Cancel";
                                                dj2Var.e(wi6.Y(2131751495, "DeleteForUser", moc.j(user)), "", false, false, false);
                                            }
                                            dj2Var.setPadding(wi6.a0 ? bm.M(16.0f) : bm.M(8.0f), i3, wi6.a0 ? bm.M(8.0f) : bm.M(16.0f), i3);
                                            frameLayout.addView(dj2Var, n6f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                            dj2Var.setOnClickListener(new xe(zArr, (byte) 12));
                                            alertDialog$Builder3.n(frameLayout);
                                            alertDialog$Builder3.a.H = (byte) 9;
                                            alertDialog$Builder3.j(wi6.M0(2131751554, "Delete"), new if8(this, zArr, (byte) 8));
                                            alertDialog$Builder3.g(wi6.M0(i2, str2), vdVar);
                                            de deVar3 = alertDialog$Builder3.a;
                                            this.b.c2(alertDialog$Builder3);
                                            textView = (TextView) deVar3.d(-1);
                                            if (textView == null) {
                                                r1c.X(textView, p0c.k7, this.b.w2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    str2 = "Cancel";
                                    vdVar = null;
                                    i2 = 2131752564;
                                    alertDialog$Builder3.j(wi6.M0(2131751554, "Delete"), new if8(this, zArr, (byte) 8));
                                    alertDialog$Builder3.g(wi6.M0(i2, str2), vdVar);
                                    de deVar32 = alertDialog$Builder3.a;
                                    this.b.c2(alertDialog$Builder3);
                                    textView = (TextView) deVar32.d(-1);
                                    if (textView == null) {
                                    }
                                }
                            }
                        }
                        i2 = 2131752564;
                        str2 = "Cancel";
                        vdVar = null;
                        alertDialog$Builder3.j(wi6.M0(2131751554, "Delete"), new if8(this, zArr, (byte) 8));
                        alertDialog$Builder3.g(wi6.M0(i2, str2), vdVar);
                        de deVar322 = alertDialog$Builder3.a;
                        this.b.c2(alertDialog$Builder3);
                        textView = (TextView) deVar322.d(-1);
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
                fc7Var3 = this.b.S4;
                if (fc7Var3 != null) {
                    D0 = fc7Var3.D0();
                    if (!qi3.B(D0)) {
                    }
                }
                i2 = 2131752564;
                str2 = "Cancel";
                vdVar = null;
                alertDialog$Builder32.j(wi6.M0(2131751554, "Delete"), new if8(this, zArr2, (byte) 8));
                alertDialog$Builder32.g(wi6.M0(i2, str2), vdVar);
                de deVar3222 = alertDialog$Builder32.a;
                this.b.c2(alertDialog$Builder32);
                textView = (TextView) deVar3222.d(-1);
                if (textView == null) {
                }
            }
        }
    }
}
