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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class td8 extends e6 {
    public final /* synthetic */ ave a;
    public final /* synthetic */ PhotoViewer b;

    public td8(PhotoViewer photoViewer, ave aveVar) {
        this.b = photoViewer;
        this.a = aveVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006d A[RETURN] */
    @Override // e6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        PhotoViewer photoViewer = this.b;
        if (photoViewer.V4 == null && photoViewer.d5 == null) {
            if (photoViewer.c5 != null) {
                sc4.I(photoViewer.X);
                vo5 vo5Var = photoViewer.c5;
                File M = sc4.M(vo5Var == null ? null : vo5Var.f, PhotoViewer.p0(vo5Var), photoViewer.B5 != 0 || photoViewer.D5, true);
                File file = new File(sc4.B(4), M.getName());
                sc4.I(photoViewer.X);
                vo5 vo5Var2 = photoViewer.c5;
                File M2 = sc4.M(vo5Var2 != null ? vo5Var2.f : null, PhotoViewer.p0(vo5Var2), false, true);
                if (!M.exists() && !file.exists() && !M2.exists()) {
                    return false;
                }
            } else if (photoViewer.m7 == null) {
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x03da, code lost:
    
        if (op1.u(r0) != false) goto L197;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0890  */
    /* JADX WARN: Removed duplicated region for block: B:344:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0221  */
    /* JADX WARN: Type inference failed for: r0v10, types: [org.telegram.ui.LaunchActivity] */
    /* JADX WARN: Type inference failed for: r0v171 */
    /* JADX WARN: Type inference failed for: r0v172 */
    /* JADX WARN: Type inference failed for: r0v180 */
    /* JADX WARN: Type inference failed for: r0v234 */
    /* JADX WARN: Type inference failed for: r0v235 */
    /* JADX WARN: Type inference failed for: r0v237 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r2v176 */
    /* JADX WARN: Type inference failed for: r2v177 */
    /* JADX WARN: Type inference failed for: r2v183 */
    /* JADX WARN: Type inference failed for: r2v67, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v111, types: [org.telegram.ui.PhotoViewer] */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v59, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r5v66 */
    @Override // e6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        n57 n57Var;
        TLObject tLObject;
        vo5 vo5Var;
        TLRPC.Photo photo;
        String str;
        pr1 pr1Var;
        boolean z;
        String c0;
        vo5 vo5Var2;
        n57 n57Var2;
        n57 n57Var3;
        int i2;
        te teVar;
        TextView textView;
        long D0;
        jlb O0;
        w8d w8dVar;
        qf8 qf8Var;
        boolean z2;
        ArrayList arrayList;
        i57 d7;
        ?? r0;
        n57 n57Var4;
        a9c a9cVar;
        String str2;
        String str3;
        i57 i57Var;
        File file;
        ?? r13;
        boolean a;
        ?? r2;
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (i == -1) {
            ue8 ue8Var = this.b.P1;
            if (ue8Var == null || !ue8Var.j0()) {
                boolean L0 = this.b.L0();
                PhotoViewer photoViewer = this.b;
                if (L0) {
                    photoViewer.y(false);
                    return;
                } else {
                    photoViewer.A(true, false);
                    return;
                }
            }
            return;
        }
        final byte b = 0;
        File file2 = null;
        if (i == 2) {
            PhotoViewer photoViewer2 = this.b;
            if (photoViewer2.m7 != null && !photoViewer2.o2) {
                return;
            }
            if ((Build.VERSION.SDK_INT <= 28 || i21.b) && photoViewer2.H.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.b.H.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            final ArrayList arrayList2 = new ArrayList(1);
            PhotoViewer photoViewer3 = this.b;
            ku1 ku1Var = photoViewer3.n4;
            if (ku1Var != null) {
                str3 = "ThisPhoto";
                i57Var = ku1Var.d7(photoViewer3.V4.h1());
            } else {
                str3 = "ThisPhoto";
                i57Var = null;
            }
            if (i57Var != null) {
                arrayList2.addAll(i57Var.d);
            } else {
                arrayList2.add(this.b.V4);
            }
            if (arrayList2.size() > 1) {
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    n57 n57Var5 = (n57) arrayList2.get(i3);
                    if (n57Var5.R3()) {
                        z6 = true;
                    } else if (n57Var5.V4()) {
                        z4 = true;
                    } else {
                        z5 = true;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.H, this.a);
                alertDialog$Builder.k(md6.M0(2131745470, "SaveGroupMedia"));
                alertDialog$Builder.f(md6.M0(2131745469, "SaveGroupMediaMessage"));
                alertDialog$Builder.a.M = eve.Yg;
                n57 n57Var6 = this.b.V4;
                String M0 = (n57Var6 == null || !n57Var6.V4() || this.b.V4.R3()) ? md6.M0(2131743492, str3) : md6.M0(2131743493, "ThisMedia");
                final byte b2 = true ? (byte) 1 : (byte) 0;
                alertDialog$Builder.g(M0, new te(this) { // from class: ld8
                    public final /* synthetic */ td8 b;

                    {
                        this.b = this;
                    }

                    @Override // te
                    public final void r(bf bfVar, int i4) {
                        File P;
                        byte b3 = b2;
                        td8 td8Var = this.b;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList3 = new ArrayList(1);
                                PhotoViewer photoViewer4 = td8Var.b;
                                arrayList3.add(photoViewer4.V4);
                                photoViewer4.k2(arrayList3);
                                break;
                            default:
                                PhotoViewer photoViewer5 = td8Var.b;
                                n57 n57Var7 = photoViewer5.V4;
                                if (n57Var7 != null) {
                                    File file3 = null;
                                    if ((n57.s1(n57Var7.k) instanceof ifc) && n57.s1(photoViewer5.V4.k).webpage != null && n57.s1(photoViewer5.V4.k).webpage.document == null) {
                                        TLObject o0 = photoViewer5.o0(photoViewer5.R4, null);
                                        sc4.I(photoViewer5.X);
                                        P = sc4.M(o0, null, true, true);
                                    } else {
                                        sc4.I(photoViewer5.X);
                                        P = sc4.P(photoViewer5.V4.k, false, true);
                                    }
                                    boolean Z4 = n57.Z4(photoViewer5.V4.k);
                                    boolean R3 = photoViewer5.V4.R3();
                                    if (R3) {
                                        dsb dsbVar = n57.s1(photoViewer5.V4.k) != null ? n57.s1(photoViewer5.V4.k).document : null;
                                        if (dsbVar != null) {
                                            sc4.I(photoViewer5.X);
                                            File M = sc4.M(dsbVar, null, false, true);
                                            if (M == null || !M.exists()) {
                                                sc4.I(photoViewer5.X);
                                                file3 = sc4.M(dsbVar, null, true, true);
                                            } else {
                                                file3 = M;
                                            }
                                        }
                                    }
                                    if (!R3) {
                                        if (P != null && P.exists()) {
                                            MediaController.b0(P.toString(), photoViewer5.H, Z4 ? 1 : 0, null, null, new od8(td8Var, Z4, (byte) 0));
                                            break;
                                        } else {
                                            photoViewer5.e2();
                                            break;
                                        }
                                    } else if (P != null && P.exists() && file3 != null && file3.exists()) {
                                        MediaController.a0(P.toString(), file3.toString(), photoViewer5.H, new kd8(td8Var, (byte) 1));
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
                String G = (z4 || z6) ? md6.G(arrayList2.size(), "AllNMedia", new Object[0]) : md6.G(arrayList2.size(), "AllNPhotos", new Object[0]);
                final boolean z7 = z4;
                final boolean z8 = z5;
                final boolean z9 = z6;
                alertDialog$Builder.j(G, new te() { // from class: qd8
                    /* JADX WARN: Type inference failed for: r1v0, types: [md8] */
                    @Override // te
                    public final void r(bf bfVar, int i4) {
                        File P;
                        final td8 td8Var = td8.this;
                        PhotoViewer photoViewer4 = td8Var.b;
                        final byte b3 = 1;
                        final int[] iArr = new int[1];
                        final int[] iArr2 = new int[1];
                        final boolean z10 = z7;
                        final boolean z11 = z8;
                        final boolean z12 = z9;
                        final ?? r1 = new Runnable() { // from class: md8
                            @Override // java.lang.Runnable
                            public final void run() {
                                int[] iArr3 = iArr2;
                                int i5 = iArr3[0] + 1;
                                iArr3[0] = i5;
                                int i6 = iArr[0];
                                if (i5 == i6) {
                                    mf8 mf8Var = td8.this.b.i0;
                                    boolean z13 = z10;
                                    int i7 = (z11 ? 1 : 0) + (z13 ? 1 : 0);
                                    boolean z14 = z12;
                                    new d41(mf8Var, null).m(i7 + (z14 ? 1 : 0) > 1 ? c41.w : z14 ? i6 > 1 ? c41.s : c41.r : z13 ? i6 > 1 ? c41.n : c41.h : i6 > 1 ? c41.f : c41.e, i6, -115203550, -1, null).j();
                                }
                            }
                        };
                        final byte b4 = 0;
                        int i5 = 0;
                        while (true) {
                            ArrayList arrayList3 = arrayList2;
                            if (i5 >= arrayList3.size()) {
                                return;
                            }
                            n57 n57Var7 = (n57) arrayList3.get(i5);
                            if (n57Var7 != null) {
                                File file3 = null;
                                if ((n57.s1(n57Var7.k) instanceof ifc) && n57.s1(n57Var7.k).webpage != null && n57.s1(n57Var7.k).webpage.document == null) {
                                    sc4.I(photoViewer4.X);
                                    P = sc4.M(photoViewer4.o0(photoViewer4.R4, null), null, true, true);
                                } else {
                                    sc4.I(photoViewer4.X);
                                    P = sc4.P(n57Var7.k, false, true);
                                }
                                boolean Z4 = n57.Z4(n57Var7.k);
                                boolean R3 = n57Var7.R3();
                                if (R3) {
                                    dsb dsbVar = n57.s1(n57Var7.k) != null ? n57.s1(n57Var7.k).document : null;
                                    if (dsbVar != null) {
                                        sc4.I(photoViewer4.X);
                                        File M = sc4.M(dsbVar, null, false, true);
                                        if (M == null || !M.exists()) {
                                            sc4.I(photoViewer4.X);
                                            file3 = sc4.M(dsbVar, null, true, true);
                                        } else {
                                            file3 = M;
                                        }
                                    }
                                }
                                if (R3 && P != null && P.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    if (file3 == null || !file3.exists()) {
                                        MediaController.b0(P.toString(), photoViewer4.H, 0, null, null, new xjf() { // from class: nd8
                                            @Override // xjf
                                            public final void a(Object obj) {
                                                byte b5 = b3;
                                                md8 md8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        pm.h3(md8Var);
                                                        break;
                                                    case 1:
                                                        pm.h3(md8Var);
                                                        break;
                                                    default:
                                                        pm.h3(md8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        MediaController.a0(P.toString(), file3.toString(), photoViewer4.H, new xjf() { // from class: nd8
                                            @Override // xjf
                                            public final void a(Object obj) {
                                                byte b5 = b4;
                                                md8 md8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        pm.h3(md8Var);
                                                        break;
                                                    case 1:
                                                        pm.h3(md8Var);
                                                        break;
                                                    default:
                                                        pm.h3(md8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                } else if (!R3 && P != null && P.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    final byte b5 = 2;
                                    MediaController.b0(P.toString(), photoViewer4.H, Z4 ? 1 : 0, null, null, new xjf() { // from class: nd8
                                        @Override // xjf
                                        public final void a(Object obj) {
                                            byte b52 = b5;
                                            md8 md8Var = r1;
                                            switch (b52) {
                                                case 0:
                                                    pm.h3(md8Var);
                                                    break;
                                                case 1:
                                                    pm.h3(md8Var);
                                                    break;
                                                default:
                                                    pm.h3(md8Var);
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
                alertDialog$Builder.h(md6.M0(2131752532, "Cancel"), new r28((byte) 10));
                bf bfVar = alertDialog$Builder.a;
                bfVar.k(this.b.z0(eve.dh));
                bfVar.show();
                View d = bfVar.d(-3);
                if (d instanceof TextView) {
                    int i4 = eve.k7;
                    fwe.X((TextView) d, i4, this.b.z2);
                    d.setBackground(eve.H0(pm.M(3.0f), this.b.z0(i4)));
                    ViewGroup viewGroup = bfVar.x0;
                    if ((viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getOrientation() == 1) {
                        d.bringToFront();
                    }
                }
                bfVar.p(this.b.z0(eve.Qg));
                return;
            }
            PhotoViewer photoViewer4 = this.b;
            n57 n57Var7 = photoViewer4.V4;
            if (n57Var7 == null) {
                vo5 vo5Var3 = photoViewer4.c5;
                if (vo5Var3 != null) {
                    String p0 = PhotoViewer.p0(vo5Var3);
                    sc4.I(this.b.X);
                    PhotoViewer photoViewer5 = this.b;
                    vo5 vo5Var4 = photoViewer5.c5;
                    File M = sc4.M(vo5Var4 == null ? null : vo5Var4.f, p0, photoViewer5.B5 != 0 || photoViewer5.D5, true);
                    if (M != null && !M.exists()) {
                        sc4.I(this.b.X);
                        vo5 vo5Var5 = this.b.c5;
                        M = sc4.M(vo5Var5 == null ? null : vo5Var5.f, p0, false, true);
                    }
                    if (p0 != null) {
                        p0 = p0.toLowerCase();
                    }
                    r13 = p0 != null && (p0.equals("webm") || p0.equals("mp4") || p0.equals("gif"));
                    file = M;
                } else {
                    nf8 nf8Var = photoViewer4.m7;
                    if (nf8Var != null) {
                        file = nf8Var.b(photoViewer4.R4);
                        PhotoViewer photoViewer6 = this.b;
                        a = photoViewer6.m7.a(photoViewer6.R4);
                    } else {
                        file = null;
                        r13 = 0;
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(sc4.B(4), file.getName());
                }
                n57 n57Var8 = this.b.V4;
                r2 = n57Var8 == null && n57Var8.R3();
                if (r2 != false) {
                    dsb dsbVar = n57.s1(this.b.V4.k) != null ? n57.s1(this.b.V4.k).document : null;
                    if (dsbVar != null) {
                        sc4.I(this.b.X);
                        file2 = sc4.N(dsbVar, false);
                        if (file2 == null || !file2.exists()) {
                            sc4.I(this.b.X);
                            file2 = sc4.N(dsbVar, true);
                        }
                    }
                }
                if (r2 == true) {
                    if (file == null || !file.exists()) {
                        this.b.e2();
                        return;
                    } else {
                        MediaController.b0(file.toString(), this.b.H, r13, null, null, new od8(this, r13, true ? (byte) 1 : (byte) 0));
                        return;
                    }
                }
                if (file == null || !file.exists() || file2 == null || !file2.exists()) {
                    this.b.e2();
                    return;
                } else {
                    MediaController.a0(file.toString(), file2.toString(), this.b.H, new kd8(this, b));
                    return;
                }
            }
            if ((n57.s1(n57Var7.k) instanceof ifc) && n57.s1(this.b.V4.k).webpage != null && n57.s1(this.b.V4.k).webpage.document == null) {
                PhotoViewer photoViewer7 = this.b;
                TLObject o0 = photoViewer7.o0(photoViewer7.R4, null);
                sc4.I(this.b.X);
                file = sc4.N(o0, true);
                if (!file.exists()) {
                    file = new File(sc4.B(4), file.getName());
                }
            } else {
                sc4.I(this.b.X);
                file = sc4.O(this.b.V4.k);
            }
            a = this.b.V4.V4();
            r13 = a;
            if (file != null) {
                file = new File(sc4.B(4), file.getName());
            }
            n57 n57Var82 = this.b.V4;
            if (n57Var82 == null) {
            }
            if (r2 != false) {
            }
            if (r2 == true) {
            }
        } else {
            if (i == 24) {
                yg2 r = yg2.r();
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                r.d0(photoViewer8.l0());
                this.b.K0.performClick();
                return;
            }
            if (i == 3) {
                PhotoViewer photoViewer9 = this.b;
                if (photoViewer9.G5 != 0) {
                    photoViewer9.u4 = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", this.b.G5);
                    do6 do6Var = new do6(bundle, null);
                    PhotoViewer photoViewer10 = this.b;
                    ku1 ku1Var2 = photoViewer10.n4;
                    if (ku1Var2 != null) {
                        do6Var.c = ku1Var2.y8;
                    }
                    photoViewer10.A(false, false);
                    Activity activity = this.b.H;
                    if (activity instanceof LaunchActivity) {
                        ((LaunchActivity) activity).v0(do6Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 5 || i == 21 || i == 130) {
                if (this.b.V4 != null) {
                    Bundle bundle2 = new Bundle();
                    PhotoViewer photoViewer11 = this.b;
                    long j = photoViewer11.G5;
                    n57 n57Var9 = photoViewer11.V4;
                    if (n57Var9 != null) {
                        j = n57Var9.D0();
                    }
                    if (pth.B(j)) {
                        bundle2.putInt("enc_id", pth.h(j));
                    } else if (pth.D(j)) {
                        bundle2.putLong("user_id", j);
                    } else {
                        jlb O02 = rd7.w1(this.b.X).O0(Long.valueOf(-j));
                        if (O02 != null && O02.migrated_to != null) {
                            bundle2.putLong("migrated_to", j);
                            j = -O02.migrated_to.channel_id;
                        }
                        bundle2.putLong("chat_id", -j);
                    }
                    bundle2.putInt("message_id", this.b.V4.j1());
                    if (i == 21) {
                        bundle2.putInt("reply_to", this.b.V4.j1());
                    }
                    if (i == 130) {
                        bundle2.putInt("edit_message", this.b.V4.j1());
                    }
                    jq7.f(this.b.X).k(jq7.s, new Object[0]);
                    Activity activity2 = this.b.H;
                    if (activity2 instanceof LaunchActivity) {
                        ?? r02 = (LaunchActivity) activity2;
                        boolean z10 = r02.S() > 1 || pm.S1();
                        ku1 ku1Var3 = new ku1(bundle2);
                        qf8 qf8Var2 = this.b.d;
                        if (qf8Var2 != null) {
                            qf8Var2.Y(ku1Var3);
                        }
                        r02.v0(ku1Var3, z10, true);
                    }
                    this.b.A(false, false);
                    PhotoViewer photoViewer12 = this.b;
                    photoViewer12.V4 = null;
                    VideoAds videoAds = photoViewer12.W4;
                    if (videoAds != null) {
                        videoAds.stop();
                        this.b.W4 = null;
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 25) {
                PhotoViewer photoViewer13 = this.b;
                if (photoViewer13.o4 == null || photoViewer13.d == null || (n57Var4 = photoViewer13.V4) == null || (a9cVar = n57Var4.k) == null) {
                    return;
                }
                if (!TextUtils.isEmpty(a9cVar.attachPath)) {
                    str2 = this.b.V4.k.attachPath;
                    if (!TextUtils.isEmpty(str2)) {
                    }
                }
                str2 = null;
                if (TextUtils.isEmpty(str2)) {
                    sc4.I(this.b.X);
                    File Q = sc4.Q(this.b.V4.k);
                    if (Q != null && Q.exists()) {
                        str2 = Q.getAbsolutePath();
                    }
                }
                String str4 = str2;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                ku1 ku1Var4 = this.b.n4;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new vp6(0, str4, 0, false, 0, 0));
                this.b.p1(arrayList3, 0, 11, false, new rd8((byte) 0), ku1Var4);
                this.b.V(null, null, false, null);
                this.b.v1();
                aw2.e().T = null;
                return;
            }
            if (i == 4) {
                PhotoViewer photoViewer14 = this.b;
                n57 n57Var10 = photoViewer14.V4;
                if (n57Var10 == null || !(photoViewer14.H instanceof LaunchActivity)) {
                    return;
                }
                if (!n57Var10.r1) {
                    long D02 = n57Var10.D0();
                    if (pth.y(D02)) {
                        z2 = lc2.V(rd7.w1(this.b.X).O0(Long.valueOf(-D02)));
                        PhotoViewer photoViewer15 = this.b;
                        ((LaunchActivity) photoViewer15.H).P0(photoViewer15.V4.K1);
                        arrayList = new ArrayList(1);
                        PhotoViewer photoViewer16 = this.b;
                        ku1 ku1Var5 = photoViewer16.n4;
                        d7 = ku1Var5 == null ? ku1Var5.d7(photoViewer16.V4.h1()) : null;
                        if (d7 == null) {
                            arrayList.addAll(d7.d);
                        } else {
                            arrayList.add(this.b.V4);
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
                            dk3 dk3Var = new dk3(bundle3);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(this.b.V4);
                            PhotoViewer photoViewer17 = this.b;
                            dk3Var.H2 = new k78(this, arrayList4, photoViewer17.n4, (byte) 2);
                            ((LaunchActivity) photoViewer17.H).v0(dk3Var, false, true);
                            this.b.A(false, false);
                            return;
                        }
                        for (int i5 = 0; i5 < arrayList.size(); i5++) {
                            if (!((n57) arrayList.get(i5)).e4() || ((n57) arrayList.get(i5)).V4()) {
                                r0 = false;
                                break;
                            }
                        }
                        r0 = true;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this.b.H, this.a);
                        alertDialog$Builder2.k(md6.M0(2131750503, "ForwardGroupMedia"));
                        alertDialog$Builder2.f(md6.M0(2131750502, "ForwardGroupMediaMessage"));
                        alertDialog$Builder2.a.M = eve.Yg;
                        alertDialog$Builder2.g(r0 != false ? md6.M0(2131743492, "ThisPhoto") : md6.M0(2131743493, "ThisMedia"), new te(this) { // from class: ld8
                            public final /* synthetic */ td8 b;

                            {
                                this.b = this;
                            }

                            @Override // te
                            public final void r(bf bfVar2, int i42) {
                                File P;
                                byte b3 = b;
                                td8 td8Var = this.b;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList32 = new ArrayList(1);
                                        PhotoViewer photoViewer42 = td8Var.b;
                                        arrayList32.add(photoViewer42.V4);
                                        photoViewer42.k2(arrayList32);
                                        break;
                                    default:
                                        PhotoViewer photoViewer52 = td8Var.b;
                                        n57 n57Var72 = photoViewer52.V4;
                                        if (n57Var72 != null) {
                                            File file3 = null;
                                            if ((n57.s1(n57Var72.k) instanceof ifc) && n57.s1(photoViewer52.V4.k).webpage != null && n57.s1(photoViewer52.V4.k).webpage.document == null) {
                                                TLObject o02 = photoViewer52.o0(photoViewer52.R4, null);
                                                sc4.I(photoViewer52.X);
                                                P = sc4.M(o02, null, true, true);
                                            } else {
                                                sc4.I(photoViewer52.X);
                                                P = sc4.P(photoViewer52.V4.k, false, true);
                                            }
                                            boolean Z4 = n57.Z4(photoViewer52.V4.k);
                                            boolean R3 = photoViewer52.V4.R3();
                                            if (R3) {
                                                dsb dsbVar2 = n57.s1(photoViewer52.V4.k) != null ? n57.s1(photoViewer52.V4.k).document : null;
                                                if (dsbVar2 != null) {
                                                    sc4.I(photoViewer52.X);
                                                    File M2 = sc4.M(dsbVar2, null, false, true);
                                                    if (M2 == null || !M2.exists()) {
                                                        sc4.I(photoViewer52.X);
                                                        file3 = sc4.M(dsbVar2, null, true, true);
                                                    } else {
                                                        file3 = M2;
                                                    }
                                                }
                                            }
                                            if (!R3) {
                                                if (P != null && P.exists()) {
                                                    MediaController.b0(P.toString(), photoViewer52.H, Z4 ? 1 : 0, null, null, new od8(td8Var, Z4, (byte) 0));
                                                    break;
                                                } else {
                                                    photoViewer52.e2();
                                                    break;
                                                }
                                            } else if (P != null && P.exists() && file3 != null && file3.exists()) {
                                                MediaController.a0(P.toString(), file3.toString(), photoViewer52.H, new kd8(td8Var, (byte) 1));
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
                        alertDialog$Builder2.j(r0 != false ? md6.G(arrayList.size(), "AllNPhotos", new Object[0]) : md6.G(arrayList.size(), "AllNMedia", new Object[0]), new n78(this, arrayList, (byte) 9));
                        alertDialog$Builder2.h(md6.M0(2131752532, "Cancel"), new r28((byte) 11));
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.k(this.b.z0(eve.dh));
                        bfVar2.show();
                        View d2 = bfVar2.d(-3);
                        if (d2 instanceof TextView) {
                            int i6 = eve.k7;
                            fwe.X((TextView) d2, i6, this.b.z2);
                            d2.setBackground(eve.H0(pm.M(3.0f), this.b.z0(i6)));
                            ViewGroup viewGroup2 = bfVar2.x0;
                            if ((viewGroup2 instanceof LinearLayout) && ((LinearLayout) viewGroup2).getOrientation() == 1) {
                                d2.bringToFront();
                            }
                        }
                        bfVar2.p(this.b.z0(eve.Qg));
                        return;
                    }
                }
                z2 = false;
                PhotoViewer photoViewer152 = this.b;
                ((LaunchActivity) photoViewer152.H).P0(photoViewer152.V4.K1);
                arrayList = new ArrayList(1);
                PhotoViewer photoViewer162 = this.b;
                ku1 ku1Var52 = photoViewer162.n4;
                if (ku1Var52 == null) {
                }
                if (d7 == null) {
                }
                if (!z2) {
                }
                if (arrayList.size() > 1) {
                }
            } else {
                if (i == 18) {
                    PhotoViewer photoViewer18 = this.b;
                    Drawable[] drawableArr2 = PhotoViewer.m9;
                    photoViewer18.j1();
                    return;
                }
                if (i == 26) {
                    PhotoViewer photoViewer19 = this.b;
                    if (photoViewer19.H == null || (qf8Var = photoViewer19.d) == null) {
                        return;
                    }
                    qf8Var.I();
                    this.b.A(true, false);
                    return;
                }
                if (i != 7) {
                    if (i == 9 || i == 16) {
                        PhotoViewer photoViewer20 = this.b;
                        Drawable[] drawableArr3 = PhotoViewer.m9;
                        photoViewer20.f1();
                        return;
                    }
                    if (i == 10) {
                        try {
                            PhotoViewer photoViewer21 = this.b;
                            if (photoViewer21.v4) {
                                i4h.u(photoViewer21.H, n57.s1(photoViewer21.V4.k).webpage.url);
                                this.b.A(false, false);
                                return;
                            }
                            n57 n57Var11 = photoViewer21.V4;
                            if (n57Var11 == null) {
                                nf8 nf8Var2 = photoViewer21.m7;
                                if (nf8Var2 != null) {
                                    boolean x2 = pm.x2(nf8Var2.d(photoViewer21.R4), this.b.H);
                                    PhotoViewer photoViewer22 = this.b;
                                    if (x2) {
                                        photoViewer22.A(false, false);
                                        return;
                                    } else {
                                        photoViewer22.e2();
                                        return;
                                    }
                                }
                                return;
                            }
                            Activity activity3 = photoViewer21.H;
                            ave aveVar = this.a;
                            if (!n57Var11.V4() && !this.b.V4.e4() && !this.b.V4.G4()) {
                                z3 = false;
                            }
                            boolean v2 = pm.v2(n57Var11, activity3, aveVar, z3);
                            PhotoViewer photoViewer23 = this.b;
                            if (v2) {
                                photoViewer23.A(false, false);
                                return;
                            } else {
                                photoViewer23.e2();
                                return;
                            }
                        } catch (Exception e) {
                            xc4.f(e);
                            return;
                        }
                    }
                    if (i == 11 || i == 13) {
                        PhotoViewer photoViewer24 = this.b;
                        if (photoViewer24.H == null || (n57Var = photoViewer24.V4) == null) {
                            return;
                        }
                        boolean z11 = n57.s1(n57Var.k) instanceof zec;
                        n57 n57Var12 = this.b.V4;
                        if (z11) {
                            tLObject = n57.s1(n57Var12.k).photo;
                        } else if (!(n57.s1(n57Var12.k) instanceof kec)) {
                            return;
                        } else {
                            tLObject = n57.s1(this.b.V4.k).document;
                        }
                        TLObject tLObject2 = tLObject;
                        PhotoViewer photoViewer25 = this.b;
                        PhotoViewer photoViewer26 = this.b;
                        photoViewer25.X3 = new sd8(this, photoViewer26.H, photoViewer26.V4, tLObject2, this.a);
                        this.b.X3.show();
                        return;
                    }
                    byte b3 = 6;
                    if (i == 6) {
                        if (this.b.s0.y(6)) {
                            PhotoViewer photoViewer27 = this.b;
                            if (!photoViewer27.v4) {
                                photoViewer27.s2();
                                return;
                            }
                            if (photoViewer27.j0.c()) {
                                if (PhotoViewer.t9 != null) {
                                    PhotoViewer.t9.M();
                                }
                                this.b.M3 = true;
                                PhotoViewer.t9 = PhotoViewer.s9;
                                PhotoViewer.s9 = null;
                                PhotoViewer photoViewer28 = this.b;
                                photoViewer28.e = false;
                                photoViewer28.f = false;
                                rf8 rf8Var = photoViewer28.f5;
                                if (rf8Var != null) {
                                    ImageReceiver imageReceiver = rf8Var.a;
                                    if (!imageReceiver.U0) {
                                        imageReceiver.t0(true, true);
                                    }
                                }
                                PhotoViewer photoViewer29 = this.b;
                                photoViewer29.o6 = 1.0f;
                                photoViewer29.i0.invalidate();
                                this.b.P();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i == 8) {
                        PhotoViewer photoViewer30 = this.b;
                        if (photoViewer30.V4 != null) {
                            sc4.I(photoViewer30.X).d(this.b.V4.I0());
                            this.b.x1(false);
                            this.b.m0.setTag(r2);
                            this.b.m0.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (i == 12) {
                        PhotoViewer photoViewer31 = this.b;
                        n57 n57Var13 = photoViewer31.V4;
                        if (n57Var13 != null) {
                            dsb I0 = n57Var13.I0();
                            PhotoViewer photoViewer32 = this.b;
                            ku1 ku1Var6 = photoViewer32.n4;
                            if (ku1Var6 == null || (pr1Var = ku1Var6.e0) == null) {
                                ut6.e0(photoViewer32.X).c(I0, (int) (System.currentTimeMillis() / 1000), true);
                            } else {
                                pr1Var.i(I0);
                            }
                            rd7.w1(this.b.X).J4(I0, this.b.V4);
                        } else {
                            nf8 nf8Var3 = photoViewer31.m7;
                            if (nf8Var3 == null) {
                                return;
                            }
                            TLObject d3 = nf8Var3.d(photoViewer31.R4);
                            if (d3 instanceof dsb) {
                                dsb dsbVar2 = (dsb) d3;
                                ut6.e0(this.b.X).c(dsbVar2, (int) (System.currentTimeMillis() / 1000), true);
                                rd7.w1(this.b.X).J4(dsbVar2, this.b.m7.g());
                            }
                        }
                        mf8 mf8Var = this.b.i0;
                        if (mf8Var != null) {
                            d41.a0(mf8Var, this.a).o(c41.H, this.a).j();
                            return;
                        }
                        return;
                    }
                    if (i != 14) {
                        if (i == 15) {
                            sc4.I(this.b.X);
                            vo5 vo5Var6 = this.b.c5;
                            File M2 = sc4.M(vo5Var6 == null ? null : vo5Var6.f, PhotoViewer.p0(vo5Var6), true, true);
                            PhotoViewer photoViewer33 = this.b;
                            boolean z12 = photoViewer33.c5.p == 2;
                            if (z12) {
                                sc4.I(photoViewer33.X);
                                vo5 vo5Var7 = this.b.b5;
                                str = sc4.M(vo5Var7 == null ? null : vo5Var7.f, PhotoViewer.p0(vo5Var7), true, true).getAbsolutePath();
                            } else {
                                str = null;
                            }
                            this.b.d.g(M2.getAbsolutePath(), str, z12);
                            return;
                        }
                        if (i == 19) {
                            PhotoViewer photoViewer34 = this.b;
                            int i7 = photoViewer34.S4;
                            if (i7 < 0 || i7 >= photoViewer34.a7.size()) {
                                return;
                            }
                            PhotoViewer photoViewer35 = this.b;
                            n57 n57Var14 = (n57) photoViewer35.a7.get(photoViewer35.S4);
                            this.b.p5 = true;
                            final byte b4 = true ? (byte) 1 : (byte) 0;
                            pm.i3(new Runnable(this) { // from class: pd8
                                public final /* synthetic */ td8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    td8 td8Var = this.b;
                                    switch (b5) {
                                        case 0:
                                            t7 t7Var = td8Var.b.s0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = td8Var.b;
                                            photoViewer36.s0.u(19);
                                            photoViewer36.s0.T(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = td8Var.b;
                                            photoViewer37.s0.T(19);
                                            photoViewer37.s0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.G2();
                            rd7.w1(this.b.X).o4.W(n57Var14, new bd8(this.b, b3));
                            return;
                        }
                        if (i == 20) {
                            this.b.p5 = false;
                            final byte b5 = 2;
                            pm.i3(new Runnable(this) { // from class: pd8
                                public final /* synthetic */ td8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    td8 td8Var = this.b;
                                    switch (b52) {
                                        case 0:
                                            t7 t7Var = td8Var.b.s0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = td8Var.b;
                                            photoViewer36.s0.u(19);
                                            photoViewer36.s0.T(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = td8Var.b;
                                            photoViewer37.s0.T(19);
                                            photoViewer37.s0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.G2();
                            return;
                        }
                        if (i == 126) {
                            cof cofVar = this.b.o7;
                            if (cofVar != null) {
                                cofVar.n();
                                return;
                            }
                            return;
                        }
                        if (i != 22) {
                            if (i == 23) {
                                PhotoViewer photoViewer36 = this.b;
                                vo5 vo5Var8 = photoViewer36.b5;
                                TLRPC.Photo photo2 = ((vo5Var8 == null || (photo = vo5Var8.l) == null) && ((vo5Var = photoViewer36.c5) == null || (photo = vo5Var.l) == null)) ? null : photo;
                                if (photo2 != null) {
                                    sk.G(photoViewer36.X, photoViewer36.B5, new e53(), photoViewer36.H, photo2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        PhotoViewer photoViewer37 = this.b;
                        boolean z13 = !photoViewer37.c3;
                        photoViewer37.c3 = z13;
                        aof.m0(photoViewer37.V4, z13);
                        PhotoViewer photoViewer38 = this.b;
                        aof aofVar = photoViewer38.J2;
                        if (aofVar != null) {
                            aofVar.r0(photoViewer38.c3);
                        }
                        PhotoViewer photoViewer39 = this.b;
                        photoViewer39.w0.g(photoViewer39.c3);
                        PhotoViewer photoViewer40 = this.b;
                        photoViewer40.w0.setSelectorColor(photoViewer40.c3 ? 259241196 : 268435455);
                        return;
                    }
                    PhotoViewer photoViewer41 = this.b;
                    TLRPC.Photo photo3 = (TLRPC.Photo) photoViewer41.h7.get(photoViewer41.R4);
                    if (photo3 == null || photo3.sizes.isEmpty()) {
                        return;
                    }
                    qnc w = sc4.w(800, photo3.sizes);
                    qnc w2 = sc4.w(90, photo3.sizes);
                    yhf h = yhf.h(this.b.X);
                    PhotoViewer photoViewer42 = this.b;
                    if (photoViewer42.B5 == h.n) {
                        ile ileVar = new ile();
                        h3c h3cVar = new h3c((byte) 0);
                        ileVar.id = h3cVar;
                        h3cVar.id = photo3.id;
                        h3cVar.access_hash = photo3.access_hash;
                        h3cVar.file_reference = photo3.file_reference;
                        ConnectionsManager.getInstance(this.b.X).sendRequest(ileVar, new k58(this, h, photo3, (byte) 2));
                        w8d b22 = rd7.w1(this.b.X).b2(Long.valueOf(h.n));
                        if (b22 != null) {
                            u9d u9dVar = b22.photo;
                            u9dVar.photo_id = photo3.id;
                            u9dVar.dc_id = photo3.dc_id;
                            u9dVar.photo_small = w2.location;
                            u9dVar.photo_big = w.location;
                            h.v(b22);
                            h.u(true);
                            jq7.f(this.b.X).k(jq7.l0, new Object[0]);
                        }
                    } else {
                        jlb O03 = rd7.w1(photoViewer42.X).O0(Long.valueOf(-this.b.B5));
                        if (O03 == null) {
                            return;
                        }
                        oyb oybVar = new oyb();
                        h3c h3cVar2 = new h3c((byte) 0);
                        oybVar.id = h3cVar2;
                        h3cVar2.id = photo3.id;
                        h3cVar2.access_hash = photo3.access_hash;
                        h3cVar2.file_reference = photo3.file_reference;
                        rd7.w1(this.b.X).z(-this.b.B5, oybVar, null, null, null, 0.0d, null, null, null, null);
                        cob cobVar = O03.photo;
                        cobVar.dc_id = photo3.dc_id;
                        cobVar.photo_small = w2.location;
                        cobVar.photo_big = w.location;
                        jq7.f(this.b.X).k(2, 2);
                    }
                    this.b.k7 = vo5.h(w, photo3);
                    PhotoViewer photoViewer43 = this.b;
                    photoViewer43.h7.remove(photoViewer43.R4);
                    this.b.h7.add(0, photo3);
                    PhotoViewer photoViewer44 = this.b;
                    vo5 vo5Var9 = (vo5) photoViewer44.c7.get(photoViewer44.R4);
                    PhotoViewer photoViewer45 = this.b;
                    photoViewer45.c7.remove(photoViewer45.R4);
                    this.b.c7.add(0, vo5Var9);
                    PhotoViewer photoViewer46 = this.b;
                    vo5 vo5Var10 = (vo5) photoViewer46.d7.get(photoViewer46.R4);
                    PhotoViewer photoViewer47 = this.b;
                    photoViewer47.d7.remove(photoViewer47.R4);
                    this.b.d7.add(0, vo5Var10);
                    PhotoViewer photoViewer48 = this.b;
                    Long l = (Long) photoViewer48.e7.get(photoViewer48.R4);
                    PhotoViewer photoViewer49 = this.b;
                    photoViewer49.e7.remove(photoViewer49.R4);
                    this.b.e7.add(0, l);
                    PhotoViewer photoViewer50 = this.b;
                    a9c a9cVar2 = (a9c) photoViewer50.f7.get(photoViewer50.R4);
                    PhotoViewer photoViewer51 = this.b;
                    photoViewer51.f7.remove(photoViewer51.R4);
                    this.b.f7.add(0, a9cVar2);
                    ad7 W0 = rd7.w1(this.b.X).W0(this.b.B5);
                    int i8 = 0;
                    while (true) {
                        if (i8 >= W0.b.size()) {
                            break;
                        }
                        TLRPC.Photo photo4 = (TLRPC.Photo) W0.b.get(i8);
                        if (photo4 != null && photo4.id == photo3.id) {
                            W0.c(i8);
                            break;
                        }
                        i8++;
                    }
                    PhotoViewer photoViewer52 = this.b;
                    photoViewer52.R4 = -1;
                    photoViewer52.L1(0);
                    of5 of5Var = this.b.p1;
                    of5Var.d.clear();
                    of5Var.e.clear();
                    of5Var.c.clear();
                    this.b.p1.b();
                    PhotoViewer photoViewer53 = this.b;
                    photoViewer53.r1.m(photoViewer53.B5, photoViewer53.c5 == photoViewer53.b5 ? null : 1, 22);
                    pm.i3(new Runnable(this) { // from class: pd8
                        public final /* synthetic */ td8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b;
                            td8 td8Var = this.b;
                            switch (b52) {
                                case 0:
                                    t7 t7Var = td8Var.b.s0;
                                    if (t7Var != null) {
                                        t7Var.u(14);
                                        break;
                                    }
                                    break;
                                case 1:
                                    PhotoViewer photoViewer362 = td8Var.b;
                                    photoViewer362.s0.u(19);
                                    photoViewer362.s0.T(20);
                                    break;
                                default:
                                    PhotoViewer photoViewer372 = td8Var.b;
                                    photoViewer372.s0.T(19);
                                    photoViewer372.s0.u(20);
                                    break;
                            }
                        }
                    }, 300L);
                    return;
                }
                PhotoViewer photoViewer54 = this.b;
                if (photoViewer54.H == null || photoViewer54.d == null) {
                    return;
                }
                n57 n57Var15 = photoViewer54.V4;
                if (n57Var15 != null && !n57Var15.r1) {
                    long D03 = n57Var15.D0();
                    if (pth.y(D03)) {
                        z = lc2.T(rd7.w1(this.b.X).O0(Long.valueOf(-D03)));
                        ?? alertDialog$Builder3 = new AlertDialog$Builder(this.b.H);
                        c0 = this.b.d.c0();
                        if (c0 == null) {
                            alertDialog$Builder3.k(md6.M0(2131754047, "AreYouSureDeletePhotoTitle"));
                            alertDialog$Builder3.f(c0);
                        } else {
                            PhotoViewer photoViewer55 = this.b;
                            if (photoViewer55.v4 || (!((vo5Var2 = photoViewer55.c5) == null || vo5Var2 == photoViewer55.b5) || ((n57Var2 = photoViewer55.V4) != null && n57Var2.V4()))) {
                                alertDialog$Builder3.k(md6.M0(2131754036, "AreYouSureDeleteVideoTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(md6.Y(2131754037, "AreYouSureDeleteVideoEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(md6.Y(2131754038, "AreYouSureDeleteVideo", new Object[0]));
                                }
                            } else {
                                n57 n57Var16 = this.b.V4;
                                if (n57Var16 == null || !n57Var16.E3()) {
                                    alertDialog$Builder3.k(md6.M0(2131754047, "AreYouSureDeletePhotoTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(md6.Y(2131754048, "AreYouSureDeletePhotoEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(md6.Y(2131754049, "AreYouSureDeletePhoto", new Object[0]));
                                    }
                                } else {
                                    alertDialog$Builder3.k(md6.M0(2131754050, "AreYouSureDeleteGIFTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(md6.Y(2131754051, "AreYouSureDeleteGIFEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(md6.Y(2131754052, "AreYouSureDeleteGIF", new Object[0]));
                                    }
                                }
                            }
                        }
                        boolean[] zArr = new boolean[1];
                        n57Var3 = this.b.V4;
                        if (n57Var3 != null && !n57Var3.r1) {
                            D0 = n57Var3.D0();
                            if (!pth.B(D0)) {
                                boolean D = pth.D(D0);
                                int i9 = this.b.X;
                                if (D) {
                                    w8dVar = rd7.w1(i9).b2(Long.valueOf(D0));
                                    O0 = null;
                                } else {
                                    O0 = rd7.w1(i9).O0(Long.valueOf(-D0));
                                    w8dVar = null;
                                }
                                if (w8dVar != null || !lc2.T(O0)) {
                                    int currentTime = ConnectionsManager.getInstance(this.b.X).getCurrentTime();
                                    int i10 = this.b.X;
                                    int i11 = w8dVar != null ? rd7.w1(i10).Z2 : rd7.w1(i10).Y2;
                                    jlb jlbVar = O0;
                                    if ((w8dVar != null && w8dVar.id != yhf.h(this.b.X).e()) || jlbVar != null) {
                                        ?? r5 = w8dVar != null && rd7.w1(this.b.X).a3;
                                        n57 n57Var17 = this.b.V4;
                                        b9c b9cVar = n57Var17.k.action;
                                        if ((b9cVar == null || (b9cVar instanceof eac)) && ((n57Var17.b4() || r5 != false || lc2.N(jlbVar)) && currentTime - this.b.V4.k.date <= i11)) {
                                            ?? frameLayout = new FrameLayout(this.b.H);
                                            gg2 gg2Var = new gg2(1, this.a, this.b.H);
                                            gg2Var.setBackgroundDrawable(eve.L0(false));
                                            if (jlbVar != null) {
                                                gg2Var.e(md6.M0(2131751463, "DeleteForAll"), "", false, false, false);
                                                teVar = null;
                                                i2 = 2131752532;
                                            } else {
                                                Object[] objArr = {hif.j(w8dVar)};
                                                teVar = null;
                                                i2 = 2131752532;
                                                gg2Var.e(md6.Y(2131751462, "DeleteForUser", objArr), "", false, false, false);
                                            }
                                            gg2Var.setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                            frameLayout.addView(gg2Var, f2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                            gg2Var.setOnClickListener(new kf(zArr, (byte) 12));
                                            alertDialog$Builder3.n(frameLayout);
                                            alertDialog$Builder3.a.K = (byte) 9;
                                            alertDialog$Builder3.j(md6.M0(2131751521, "Delete"), new n78(this, zArr, (byte) 10));
                                            alertDialog$Builder3.g(md6.M0(i2, "Cancel"), teVar);
                                            bf bfVar3 = alertDialog$Builder3.a;
                                            this.b.c2(alertDialog$Builder3);
                                            textView = (TextView) bfVar3.d(-1);
                                            if (textView == null) {
                                                fwe.X(textView, eve.k7, this.b.z2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    i2 = 2131752532;
                                    teVar = null;
                                    alertDialog$Builder3.j(md6.M0(2131751521, "Delete"), new n78(this, zArr, (byte) 10));
                                    alertDialog$Builder3.g(md6.M0(i2, "Cancel"), teVar);
                                    bf bfVar32 = alertDialog$Builder3.a;
                                    this.b.c2(alertDialog$Builder3);
                                    textView = (TextView) bfVar32.d(-1);
                                    if (textView == null) {
                                    }
                                }
                            }
                        }
                        i2 = 2131752532;
                        teVar = null;
                        alertDialog$Builder3.j(md6.M0(2131751521, "Delete"), new n78(this, zArr, (byte) 10));
                        alertDialog$Builder3.g(md6.M0(i2, "Cancel"), teVar);
                        bf bfVar322 = alertDialog$Builder3.a;
                        this.b.c2(alertDialog$Builder3);
                        textView = (TextView) bfVar322.d(-1);
                        if (textView == null) {
                        }
                    }
                }
                z = false;
                ?? alertDialog$Builder32 = new AlertDialog$Builder(this.b.H);
                c0 = this.b.d.c0();
                if (c0 == null) {
                }
                boolean[] zArr2 = new boolean[1];
                n57Var3 = this.b.V4;
                if (n57Var3 != null) {
                    D0 = n57Var3.D0();
                    if (!pth.B(D0)) {
                    }
                }
                i2 = 2131752532;
                teVar = null;
                alertDialog$Builder32.j(md6.M0(2131751521, "Delete"), new n78(this, zArr2, (byte) 10));
                alertDialog$Builder32.g(md6.M0(i2, "Cancel"), teVar);
                bf bfVar3222 = alertDialog$Builder32.a;
                this.b.c2(alertDialog$Builder32);
                textView = (TextView) bfVar3222.d(-1);
                if (textView == null) {
                }
            }
        }
    }
}
