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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mg8 extends e6 {
    public final /* synthetic */ wue a;
    public final /* synthetic */ PhotoViewer b;

    public mg8(PhotoViewer photoViewer, wue wueVar) {
        this.b = photoViewer;
        this.a = wueVar;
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
                le4.I(photoViewer.X);
                tq5 tq5Var = photoViewer.c5;
                File M = le4.M(tq5Var == null ? null : tq5Var.f, PhotoViewer.n0(tq5Var), photoViewer.B5 != 0 || photoViewer.D5, true);
                File file = new File(le4.B(4), M.getName());
                le4.I(photoViewer.X);
                tq5 tq5Var2 = photoViewer.c5;
                File M2 = le4.M(tq5Var2 != null ? tq5Var2.f : null, PhotoViewer.n0(tq5Var2), false, true);
                if (!M.exists() && !file.exists() && !M2.exists()) {
                    return false;
                }
            } else if (photoViewer.m7 == null) {
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x03da, code lost:
    
        if (vp1.u(r0) != false) goto L197;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:233:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0877  */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0664  */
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
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r14v4, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r2v177 */
    /* JADX WARN: Type inference failed for: r2v178 */
    /* JADX WARN: Type inference failed for: r2v184 */
    /* JADX WARN: Type inference failed for: r2v67, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v115, types: [org.telegram.ui.PhotoViewer] */
    @Override // e6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        z77 z77Var;
        TLObject tLObject;
        tq5 tq5Var;
        TLRPC.Photo photo;
        String str;
        xr1 xr1Var;
        boolean z;
        String c0;
        tq5 tq5Var2;
        z77 z77Var2;
        z77 z77Var3;
        te teVar;
        TextView textView;
        long D0;
        iqb O0;
        s8d s8dVar;
        ki8 ki8Var;
        boolean z2;
        ArrayList arrayList;
        u77 d7;
        ?? r0;
        z77 z77Var4;
        fac facVar;
        String str2;
        String str3;
        u77 u77Var;
        File file;
        ?? r13;
        boolean a;
        ?? r2;
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (i == -1) {
            oh8 oh8Var = this.b.P1;
            if (oh8Var == null || !oh8Var.j0()) {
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
        byte b = 0;
        r8 = null;
        File file2 = null;
        if (i == 2) {
            PhotoViewer photoViewer2 = this.b;
            if (photoViewer2.m7 != null && !photoViewer2.o2) {
                return;
            }
            if ((Build.VERSION.SDK_INT <= 28 || n21.b) && photoViewer2.H.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.b.H.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            final ArrayList arrayList2 = new ArrayList(1);
            PhotoViewer photoViewer3 = this.b;
            wu1 wu1Var = photoViewer3.n4;
            if (wu1Var != null) {
                str3 = "ThisPhoto";
                u77Var = wu1Var.d7(photoViewer3.V4.h1());
            } else {
                str3 = "ThisPhoto";
                u77Var = null;
            }
            if (u77Var != null) {
                arrayList2.addAll(u77Var.d);
            } else {
                arrayList2.add(this.b.V4);
            }
            if (arrayList2.size() > 1) {
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    z77 z77Var5 = (z77) arrayList2.get(i2);
                    if (z77Var5.R3()) {
                        z6 = true;
                    } else if (z77Var5.V4()) {
                        z4 = true;
                    } else {
                        z5 = true;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.H, this.a);
                alertDialog$Builder.k(rf6.M0(2131745470, "SaveGroupMedia"));
                alertDialog$Builder.f(rf6.M0(2131745469, "SaveGroupMediaMessage"));
                alertDialog$Builder.a.M = ave.Yg;
                z77 z77Var6 = this.b.V4;
                String M0 = (z77Var6 == null || !z77Var6.V4() || this.b.V4.R3()) ? rf6.M0(2131743554, str3) : rf6.M0(2131743555, "ThisMedia");
                final byte b2 = true ? (byte) 1 : (byte) 0;
                alertDialog$Builder.g(M0, new te(this) { // from class: eg8
                    public final /* synthetic */ mg8 b;

                    {
                        this.b = this;
                    }

                    @Override // te
                    public final void q(bf bfVar, int i3) {
                        File P;
                        byte b3 = b2;
                        mg8 mg8Var = this.b;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList3 = new ArrayList(1);
                                PhotoViewer photoViewer4 = mg8Var.b;
                                arrayList3.add(photoViewer4.V4);
                                photoViewer4.k2(arrayList3);
                                break;
                            default:
                                PhotoViewer photoViewer5 = mg8Var.b;
                                z77 z77Var7 = photoViewer5.V4;
                                if (z77Var7 != null) {
                                    File file3 = null;
                                    if ((z77.s1(z77Var7.k) instanceof ogc) && z77.s1(photoViewer5.V4.k).webpage != null && z77.s1(photoViewer5.V4.k).webpage.document == null) {
                                        TLObject m0 = photoViewer5.m0(photoViewer5.R4, null);
                                        le4.I(photoViewer5.X);
                                        P = le4.M(m0, null, true, true);
                                    } else {
                                        le4.I(photoViewer5.X);
                                        P = le4.P(photoViewer5.V4.k, false, true);
                                    }
                                    boolean Z4 = z77.Z4(photoViewer5.V4.k);
                                    boolean R3 = photoViewer5.V4.R3();
                                    if (R3) {
                                        TLRPC.Document document = z77.s1(photoViewer5.V4.k) != null ? z77.s1(photoViewer5.V4.k).document : null;
                                        if (document != null) {
                                            le4.I(photoViewer5.X);
                                            File M = le4.M(document, null, false, true);
                                            if (M == null || !M.exists()) {
                                                le4.I(photoViewer5.X);
                                                file3 = le4.M(document, null, true, true);
                                            } else {
                                                file3 = M;
                                            }
                                        }
                                    }
                                    if (!R3) {
                                        if (P != null && P.exists()) {
                                            MediaController.b0(P.toString(), photoViewer5.H, Z4 ? 1 : 0, null, null, new hg8(mg8Var, Z4, (byte) 0));
                                            break;
                                        } else {
                                            photoViewer5.e2();
                                            break;
                                        }
                                    } else if (P != null && P.exists() && file3 != null && file3.exists()) {
                                        MediaController.a0(P.toString(), file3.toString(), photoViewer5.H, new dg8(mg8Var, (byte) 1));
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
                String G = (z4 || z6) ? rf6.G(arrayList2.size(), "AllNMedia", new Object[0]) : rf6.G(arrayList2.size(), "AllNPhotos", new Object[0]);
                final boolean z7 = z4;
                final boolean z8 = z5;
                final boolean z9 = z6;
                alertDialog$Builder.j(G, new te() { // from class: jg8
                    /* JADX WARN: Type inference failed for: r1v0, types: [fg8] */
                    @Override // te
                    public final void q(bf bfVar, int i3) {
                        File P;
                        final mg8 mg8Var = mg8.this;
                        PhotoViewer photoViewer4 = mg8Var.b;
                        final byte b3 = 1;
                        final int[] iArr = new int[1];
                        final int[] iArr2 = new int[1];
                        final boolean z10 = z7;
                        final boolean z11 = z8;
                        final boolean z12 = z9;
                        final ?? r1 = new Runnable() { // from class: fg8
                            @Override // java.lang.Runnable
                            public final void run() {
                                int[] iArr3 = iArr2;
                                int i4 = iArr3[0] + 1;
                                iArr3[0] = i4;
                                int i5 = iArr[0];
                                if (i4 == i5) {
                                    gi8 gi8Var = mg8.this.b.i0;
                                    boolean z13 = z10;
                                    int i6 = (z11 ? 1 : 0) + (z13 ? 1 : 0);
                                    boolean z14 = z12;
                                    new j41(gi8Var, null).m(i6 + (z14 ? 1 : 0) > 1 ? i41.w : z14 ? i5 > 1 ? i41.s : i41.r : z13 ? i5 > 1 ? i41.n : i41.h : i5 > 1 ? i41.f : i41.e, i5, -115203550, -1, null).j();
                                }
                            }
                        };
                        final byte b4 = 0;
                        int i4 = 0;
                        while (true) {
                            ArrayList arrayList3 = arrayList2;
                            if (i4 >= arrayList3.size()) {
                                return;
                            }
                            z77 z77Var7 = (z77) arrayList3.get(i4);
                            if (z77Var7 != null) {
                                File file3 = null;
                                if ((z77.s1(z77Var7.k) instanceof ogc) && z77.s1(z77Var7.k).webpage != null && z77.s1(z77Var7.k).webpage.document == null) {
                                    le4.I(photoViewer4.X);
                                    P = le4.M(photoViewer4.m0(photoViewer4.R4, null), null, true, true);
                                } else {
                                    le4.I(photoViewer4.X);
                                    P = le4.P(z77Var7.k, false, true);
                                }
                                boolean Z4 = z77.Z4(z77Var7.k);
                                boolean R3 = z77Var7.R3();
                                if (R3) {
                                    TLRPC.Document document = z77.s1(z77Var7.k) != null ? z77.s1(z77Var7.k).document : null;
                                    if (document != null) {
                                        le4.I(photoViewer4.X);
                                        File M = le4.M(document, null, false, true);
                                        if (M == null || !M.exists()) {
                                            le4.I(photoViewer4.X);
                                            file3 = le4.M(document, null, true, true);
                                        } else {
                                            file3 = M;
                                        }
                                    }
                                }
                                if (R3 && P != null && P.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    if (file3 == null || !file3.exists()) {
                                        MediaController.b0(P.toString(), photoViewer4.H, 0, null, null, new yjf() { // from class: gg8
                                            @Override // yjf
                                            public final void a(Object obj) {
                                                byte b5 = b3;
                                                fg8 fg8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        pm.h3(fg8Var);
                                                        break;
                                                    case 1:
                                                        pm.h3(fg8Var);
                                                        break;
                                                    default:
                                                        pm.h3(fg8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        MediaController.a0(P.toString(), file3.toString(), photoViewer4.H, new yjf() { // from class: gg8
                                            @Override // yjf
                                            public final void a(Object obj) {
                                                byte b5 = b4;
                                                fg8 fg8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        pm.h3(fg8Var);
                                                        break;
                                                    case 1:
                                                        pm.h3(fg8Var);
                                                        break;
                                                    default:
                                                        pm.h3(fg8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                } else if (!R3 && P != null && P.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    final byte b5 = 2;
                                    MediaController.b0(P.toString(), photoViewer4.H, Z4 ? 1 : 0, null, null, new yjf() { // from class: gg8
                                        @Override // yjf
                                        public final void a(Object obj) {
                                            byte b52 = b5;
                                            fg8 fg8Var = r1;
                                            switch (b52) {
                                                case 0:
                                                    pm.h3(fg8Var);
                                                    break;
                                                case 1:
                                                    pm.h3(fg8Var);
                                                    break;
                                                default:
                                                    pm.h3(fg8Var);
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            i4++;
                        }
                    }
                });
                alertDialog$Builder.h(rf6.M0(2131752532, "Cancel"), new h58((byte) 10));
                bf bfVar = alertDialog$Builder.a;
                bfVar.k(this.b.x0(ave.dh));
                bfVar.show();
                View d = bfVar.d(-3);
                if (d instanceof TextView) {
                    int i3 = ave.k7;
                    bwe.X((TextView) d, i3, this.b.z2);
                    d.setBackground(ave.H0(pm.M(3.0f), this.b.x0(i3)));
                    ViewGroup viewGroup = bfVar.x0;
                    if ((viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getOrientation() == 1) {
                        d.bringToFront();
                    }
                }
                bfVar.p(this.b.x0(ave.Qg));
                return;
            }
            PhotoViewer photoViewer4 = this.b;
            z77 z77Var7 = photoViewer4.V4;
            if (z77Var7 == null) {
                tq5 tq5Var3 = photoViewer4.c5;
                if (tq5Var3 != null) {
                    String n0 = PhotoViewer.n0(tq5Var3);
                    le4.I(this.b.X);
                    PhotoViewer photoViewer5 = this.b;
                    tq5 tq5Var4 = photoViewer5.c5;
                    File M = le4.M(tq5Var4 == null ? null : tq5Var4.f, n0, photoViewer5.B5 != 0 || photoViewer5.D5, true);
                    if (M != null && !M.exists()) {
                        le4.I(this.b.X);
                        tq5 tq5Var5 = this.b.c5;
                        M = le4.M(tq5Var5 == null ? null : tq5Var5.f, n0, false, true);
                    }
                    if (n0 != null) {
                        n0 = n0.toLowerCase();
                    }
                    r13 = n0 != null && (n0.equals("webm") || n0.equals("mp4") || n0.equals("gif"));
                    file = M;
                } else {
                    hi8 hi8Var = photoViewer4.m7;
                    if (hi8Var != null) {
                        file = hi8Var.b(photoViewer4.R4);
                        PhotoViewer photoViewer6 = this.b;
                        a = photoViewer6.m7.a(photoViewer6.R4);
                    } else {
                        file = null;
                        r13 = 0;
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(le4.B(4), file.getName());
                }
                z77 z77Var8 = this.b.V4;
                r2 = z77Var8 == null && z77Var8.R3();
                if (r2 != false) {
                    TLRPC.Document document = z77.s1(this.b.V4.k) != null ? z77.s1(this.b.V4.k).document : null;
                    if (document != null) {
                        le4.I(this.b.X);
                        file2 = le4.N(document, false);
                        if (file2 == null || !file2.exists()) {
                            le4.I(this.b.X);
                            file2 = le4.N(document, true);
                        }
                    }
                }
                if (r2 == true) {
                    if (file == null || !file.exists()) {
                        this.b.e2();
                        return;
                    } else {
                        MediaController.b0(file.toString(), this.b.H, r13, null, null, new hg8(this, r13, true ? (byte) 1 : (byte) 0));
                        return;
                    }
                }
                if (file == null || !file.exists() || file2 == null || !file2.exists()) {
                    this.b.e2();
                    return;
                } else {
                    MediaController.a0(file.toString(), file2.toString(), this.b.H, new dg8(this, b));
                    return;
                }
            }
            if ((z77.s1(z77Var7.k) instanceof ogc) && z77.s1(this.b.V4.k).webpage != null && z77.s1(this.b.V4.k).webpage.document == null) {
                PhotoViewer photoViewer7 = this.b;
                TLObject m0 = photoViewer7.m0(photoViewer7.R4, null);
                le4.I(this.b.X);
                file = le4.N(m0, true);
                if (!file.exists()) {
                    file = new File(le4.B(4), file.getName());
                }
            } else {
                le4.I(this.b.X);
                file = le4.O(this.b.V4.k);
            }
            a = this.b.V4.V4();
            r13 = a;
            if (file != null) {
                file = new File(le4.B(4), file.getName());
            }
            z77 z77Var82 = this.b.V4;
            if (z77Var82 == null) {
            }
            if (r2 != false) {
            }
            if (r2 == true) {
            }
        } else {
            if (i == 24) {
                uh2 a0 = uh2.a0();
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                a0.m0(photoViewer8.j0());
                this.b.K0.performClick();
                return;
            }
            if (i == 3) {
                PhotoViewer photoViewer9 = this.b;
                if (photoViewer9.G5 != 0) {
                    photoViewer9.u4 = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", this.b.G5);
                    jq6 jq6Var = new jq6(bundle, null);
                    PhotoViewer photoViewer10 = this.b;
                    wu1 wu1Var2 = photoViewer10.n4;
                    if (wu1Var2 != null) {
                        jq6Var.c = wu1Var2.y8;
                    }
                    photoViewer10.A(false, false);
                    Activity activity = this.b.H;
                    if (activity instanceof LaunchActivity) {
                        ((LaunchActivity) activity).v0(jq6Var, false, true);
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
                    z77 z77Var9 = photoViewer11.V4;
                    if (z77Var9 != null) {
                        j = z77Var9.D0();
                    }
                    if (nth.B(j)) {
                        bundle2.putInt("enc_id", nth.h(j));
                    } else if (nth.D(j)) {
                        bundle2.putLong("user_id", j);
                    } else {
                        iqb O02 = gg7.w1(this.b.X).O0(Long.valueOf(-j));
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
                    ws7.f(this.b.X).k(ws7.s, new Object[0]);
                    Activity activity2 = this.b.H;
                    if (activity2 instanceof LaunchActivity) {
                        ?? r02 = (LaunchActivity) activity2;
                        boolean z10 = r02.S() > 1 || pm.S1();
                        wu1 wu1Var3 = new wu1(bundle2);
                        ki8 ki8Var2 = this.b.d;
                        if (ki8Var2 != null) {
                            ki8Var2.Y(wu1Var3);
                        }
                        r02.v0(wu1Var3, z10, true);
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
                if (photoViewer13.o4 == null || photoViewer13.d == null || (z77Var4 = photoViewer13.V4) == null || (facVar = z77Var4.k) == null) {
                    return;
                }
                if (!TextUtils.isEmpty(facVar.attachPath)) {
                    str2 = this.b.V4.k.attachPath;
                    if (!TextUtils.isEmpty(str2)) {
                    }
                }
                str2 = null;
                if (TextUtils.isEmpty(str2)) {
                    le4.I(this.b.X);
                    File Q = le4.Q(this.b.V4.k);
                    if (Q != null && Q.exists()) {
                        str2 = Q.getAbsolutePath();
                    }
                }
                String str4 = str2;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                wu1 wu1Var4 = this.b.n4;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new ds6(0, str4, 0, false, 0, 0));
                this.b.p1(arrayList3, 0, 11, false, new kg8(), wu1Var4);
                this.b.U(null, null, false, null);
                this.b.v1();
                zw2.e().T = null;
                return;
            }
            if (i == 4) {
                PhotoViewer photoViewer14 = this.b;
                z77 z77Var10 = photoViewer14.V4;
                if (z77Var10 == null || !(photoViewer14.H instanceof LaunchActivity)) {
                    return;
                }
                if (!z77Var10.r1) {
                    long D02 = z77Var10.D0();
                    if (nth.y(D02)) {
                        z2 = gd2.V(gg7.w1(this.b.X).O0(Long.valueOf(-D02)));
                        PhotoViewer photoViewer15 = this.b;
                        ((LaunchActivity) photoViewer15.H).P0(photoViewer15.V4.K1);
                        arrayList = new ArrayList(1);
                        PhotoViewer photoViewer16 = this.b;
                        wu1 wu1Var5 = photoViewer16.n4;
                        d7 = wu1Var5 != null ? wu1Var5.d7(photoViewer16.V4.h1()) : null;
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
                            jl3 jl3Var = new jl3(bundle3);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(this.b.V4);
                            PhotoViewer photoViewer17 = this.b;
                            jl3Var.H2 = new da8(this, arrayList4, photoViewer17.n4, (byte) 2);
                            ((LaunchActivity) photoViewer17.H).v0(jl3Var, false, true);
                            this.b.A(false, false);
                            return;
                        }
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            if (!((z77) arrayList.get(i4)).e4() || ((z77) arrayList.get(i4)).V4()) {
                                r0 = false;
                                break;
                            }
                        }
                        r0 = true;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this.b.H, this.a);
                        alertDialog$Builder2.k(rf6.M0(2131750503, "ForwardGroupMedia"));
                        alertDialog$Builder2.f(rf6.M0(2131750502, "ForwardGroupMediaMessage"));
                        alertDialog$Builder2.a.M = ave.Yg;
                        final byte b3 = 0;
                        alertDialog$Builder2.g(r0 != false ? rf6.M0(2131743554, "ThisPhoto") : rf6.M0(2131743555, "ThisMedia"), new te(this) { // from class: eg8
                            public final /* synthetic */ mg8 b;

                            {
                                this.b = this;
                            }

                            @Override // te
                            public final void q(bf bfVar2, int i32) {
                                File P;
                                byte b32 = b3;
                                mg8 mg8Var = this.b;
                                switch (b32) {
                                    case 0:
                                        ArrayList arrayList32 = new ArrayList(1);
                                        PhotoViewer photoViewer42 = mg8Var.b;
                                        arrayList32.add(photoViewer42.V4);
                                        photoViewer42.k2(arrayList32);
                                        break;
                                    default:
                                        PhotoViewer photoViewer52 = mg8Var.b;
                                        z77 z77Var72 = photoViewer52.V4;
                                        if (z77Var72 != null) {
                                            File file3 = null;
                                            if ((z77.s1(z77Var72.k) instanceof ogc) && z77.s1(photoViewer52.V4.k).webpage != null && z77.s1(photoViewer52.V4.k).webpage.document == null) {
                                                TLObject m02 = photoViewer52.m0(photoViewer52.R4, null);
                                                le4.I(photoViewer52.X);
                                                P = le4.M(m02, null, true, true);
                                            } else {
                                                le4.I(photoViewer52.X);
                                                P = le4.P(photoViewer52.V4.k, false, true);
                                            }
                                            boolean Z4 = z77.Z4(photoViewer52.V4.k);
                                            boolean R3 = photoViewer52.V4.R3();
                                            if (R3) {
                                                TLRPC.Document document2 = z77.s1(photoViewer52.V4.k) != null ? z77.s1(photoViewer52.V4.k).document : null;
                                                if (document2 != null) {
                                                    le4.I(photoViewer52.X);
                                                    File M2 = le4.M(document2, null, false, true);
                                                    if (M2 == null || !M2.exists()) {
                                                        le4.I(photoViewer52.X);
                                                        file3 = le4.M(document2, null, true, true);
                                                    } else {
                                                        file3 = M2;
                                                    }
                                                }
                                            }
                                            if (!R3) {
                                                if (P != null && P.exists()) {
                                                    MediaController.b0(P.toString(), photoViewer52.H, Z4 ? 1 : 0, null, null, new hg8(mg8Var, Z4, (byte) 0));
                                                    break;
                                                } else {
                                                    photoViewer52.e2();
                                                    break;
                                                }
                                            } else if (P != null && P.exists() && file3 != null && file3.exists()) {
                                                MediaController.a0(P.toString(), file3.toString(), photoViewer52.H, new dg8(mg8Var, (byte) 1));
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
                        alertDialog$Builder2.j(r0 != false ? rf6.G(arrayList.size(), "AllNPhotos", new Object[0]) : rf6.G(arrayList.size(), "AllNMedia", new Object[0]), new ga8(this, arrayList, (byte) 9));
                        alertDialog$Builder2.h(rf6.M0(2131752532, "Cancel"), new h58((byte) 11));
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.k(this.b.x0(ave.dh));
                        bfVar2.show();
                        View d2 = bfVar2.d(-3);
                        if (d2 instanceof TextView) {
                            int i5 = ave.k7;
                            bwe.X((TextView) d2, i5, this.b.z2);
                            d2.setBackground(ave.H0(pm.M(3.0f), this.b.x0(i5)));
                            ViewGroup viewGroup2 = bfVar2.x0;
                            if ((viewGroup2 instanceof LinearLayout) && ((LinearLayout) viewGroup2).getOrientation() == 1) {
                                d2.bringToFront();
                            }
                        }
                        bfVar2.p(this.b.x0(ave.Qg));
                        return;
                    }
                }
                z2 = false;
                PhotoViewer photoViewer152 = this.b;
                ((LaunchActivity) photoViewer152.H).P0(photoViewer152.V4.K1);
                arrayList = new ArrayList(1);
                PhotoViewer photoViewer162 = this.b;
                wu1 wu1Var52 = photoViewer162.n4;
                if (wu1Var52 != null) {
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
                    if (photoViewer19.H == null || (ki8Var = photoViewer19.d) == null) {
                        return;
                    }
                    ki8Var.I();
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
                                j4h.u(photoViewer21.H, z77.s1(photoViewer21.V4.k).webpage.url);
                                this.b.A(false, false);
                                return;
                            }
                            z77 z77Var11 = photoViewer21.V4;
                            if (z77Var11 == null) {
                                hi8 hi8Var2 = photoViewer21.m7;
                                if (hi8Var2 != null) {
                                    boolean x2 = pm.x2(hi8Var2.d(photoViewer21.R4), this.b.H);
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
                            wue wueVar = this.a;
                            if (!z77Var11.V4() && !this.b.V4.e4() && !this.b.V4.G4()) {
                                z3 = false;
                            }
                            boolean v2 = pm.v2(z77Var11, activity3, wueVar, z3);
                            PhotoViewer photoViewer23 = this.b;
                            if (v2) {
                                photoViewer23.A(false, false);
                                return;
                            } else {
                                photoViewer23.e2();
                                return;
                            }
                        } catch (Exception e) {
                            qe4.f(e);
                            return;
                        }
                    }
                    if (i == 11 || i == 13) {
                        PhotoViewer photoViewer24 = this.b;
                        if (photoViewer24.H == null || (z77Var = photoViewer24.V4) == null) {
                            return;
                        }
                        boolean z11 = z77.s1(z77Var.k) instanceof fgc;
                        z77 z77Var12 = this.b.V4;
                        if (z11) {
                            tLObject = z77.s1(z77Var12.k).photo;
                        } else if (!(z77.s1(z77Var12.k) instanceof rfc)) {
                            return;
                        } else {
                            tLObject = z77.s1(this.b.V4.k).document;
                        }
                        TLObject tLObject2 = tLObject;
                        PhotoViewer photoViewer25 = this.b;
                        PhotoViewer photoViewer26 = this.b;
                        photoViewer25.X3 = new lg8(this, photoViewer26.H, photoViewer26.V4, tLObject2, this.a);
                        this.b.X3.show();
                        return;
                    }
                    byte b4 = 6;
                    if (i == 6) {
                        if (this.b.s0.y(6)) {
                            PhotoViewer photoViewer27 = this.b;
                            if (!photoViewer27.v4) {
                                photoViewer27.s2();
                                return;
                            }
                            if (photoViewer27.j0.c()) {
                                if (PhotoViewer.t9 != null) {
                                    PhotoViewer.t9.K();
                                }
                                this.b.M3 = true;
                                PhotoViewer.t9 = PhotoViewer.s9;
                                PhotoViewer.s9 = null;
                                PhotoViewer photoViewer28 = this.b;
                                photoViewer28.e = false;
                                photoViewer28.f = false;
                                li8 li8Var = photoViewer28.f5;
                                if (li8Var != null) {
                                    ImageReceiver imageReceiver = li8Var.a;
                                    if (!imageReceiver.U0) {
                                        imageReceiver.t0(true, true);
                                    }
                                }
                                PhotoViewer photoViewer29 = this.b;
                                photoViewer29.o6 = 1.0f;
                                photoViewer29.i0.invalidate();
                                this.b.N();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i == 8) {
                        PhotoViewer photoViewer30 = this.b;
                        if (photoViewer30.V4 != null) {
                            le4.I(photoViewer30.X).d(this.b.V4.I0());
                            this.b.x1(false);
                            this.b.m0.setTag(r2);
                            this.b.m0.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (i == 12) {
                        PhotoViewer photoViewer31 = this.b;
                        z77 z77Var13 = photoViewer31.V4;
                        if (z77Var13 != null) {
                            TLRPC.Document I0 = z77Var13.I0();
                            PhotoViewer photoViewer32 = this.b;
                            wu1 wu1Var6 = photoViewer32.n4;
                            if (wu1Var6 == null || (xr1Var = wu1Var6.e0) == null) {
                                cw6.e0(photoViewer32.X).c(I0, (int) (System.currentTimeMillis() / 1000), true);
                            } else {
                                xr1Var.j(I0);
                            }
                            gg7.w1(this.b.X).J4(this.b.V4, I0);
                        } else {
                            hi8 hi8Var3 = photoViewer31.m7;
                            if (hi8Var3 == null) {
                                return;
                            }
                            TLObject d3 = hi8Var3.d(photoViewer31.R4);
                            if (d3 instanceof TLRPC.Document) {
                                TLRPC.Document document2 = (TLRPC.Document) d3;
                                cw6.e0(this.b.X).c(document2, (int) (System.currentTimeMillis() / 1000), true);
                                gg7.w1(this.b.X).J4(this.b.m7.g(), document2);
                            }
                        }
                        gi8 gi8Var = this.b.i0;
                        if (gi8Var != null) {
                            j41.a0(gi8Var, this.a).o(i41.H, this.a).j();
                            return;
                        }
                        return;
                    }
                    if (i != 14) {
                        if (i == 15) {
                            le4.I(this.b.X);
                            tq5 tq5Var6 = this.b.c5;
                            File M2 = le4.M(tq5Var6 == null ? null : tq5Var6.f, PhotoViewer.n0(tq5Var6), true, true);
                            PhotoViewer photoViewer33 = this.b;
                            boolean z12 = photoViewer33.c5.p == 2;
                            if (z12) {
                                le4.I(photoViewer33.X);
                                tq5 tq5Var7 = this.b.b5;
                                str = le4.M(tq5Var7 == null ? null : tq5Var7.f, PhotoViewer.n0(tq5Var7), true, true).getAbsolutePath();
                            } else {
                                str = null;
                            }
                            this.b.d.g(M2.getAbsolutePath(), str, z12);
                            return;
                        }
                        if (i == 19) {
                            PhotoViewer photoViewer34 = this.b;
                            int i6 = photoViewer34.S4;
                            if (i6 < 0 || i6 >= photoViewer34.a7.size()) {
                                return;
                            }
                            PhotoViewer photoViewer35 = this.b;
                            z77 z77Var14 = (z77) photoViewer35.a7.get(photoViewer35.S4);
                            this.b.p5 = true;
                            final byte b5 = true ? (byte) 1 : (byte) 0;
                            pm.i3(new Runnable(this) { // from class: ig8
                                public final /* synthetic */ mg8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    mg8 mg8Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            t7 t7Var = mg8Var.b.s0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = mg8Var.b;
                                            photoViewer36.s0.u(19);
                                            photoViewer36.s0.T(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = mg8Var.b;
                                            photoViewer37.s0.T(19);
                                            photoViewer37.s0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.G2();
                            gg7.w1(this.b.X).o4.W(z77Var14, new uf8(this.b, b4));
                            return;
                        }
                        if (i == 20) {
                            this.b.p5 = false;
                            final byte b6 = 2;
                            pm.i3(new Runnable(this) { // from class: ig8
                                public final /* synthetic */ mg8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b6;
                                    mg8 mg8Var = this.b;
                                    switch (b62) {
                                        case 0:
                                            t7 t7Var = mg8Var.b.s0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = mg8Var.b;
                                            photoViewer36.s0.u(19);
                                            photoViewer36.s0.T(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = mg8Var.b;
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
                            dof dofVar = this.b.o7;
                            if (dofVar != null) {
                                dofVar.n();
                                return;
                            }
                            return;
                        }
                        if (i != 22) {
                            if (i == 23) {
                                PhotoViewer photoViewer36 = this.b;
                                tq5 tq5Var8 = photoViewer36.b5;
                                TLRPC.Photo photo2 = ((tq5Var8 == null || (photo = tq5Var8.l) == null) && ((tq5Var = photoViewer36.c5) == null || (photo = tq5Var.l) == null)) ? null : photo;
                                if (photo2 != null) {
                                    sk.G(photoViewer36.X, photoViewer36.B5, new j63(), photoViewer36.H, photo2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        PhotoViewer photoViewer37 = this.b;
                        boolean z13 = !photoViewer37.c3;
                        photoViewer37.c3 = z13;
                        bof.m0(photoViewer37.V4, z13);
                        PhotoViewer photoViewer38 = this.b;
                        bof bofVar = photoViewer38.J2;
                        if (bofVar != null) {
                            bofVar.r0(photoViewer38.c3);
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
                    TLRPC.PhotoSize w = le4.w(800, photo3.sizes);
                    TLRPC.PhotoSize w2 = le4.w(90, photo3.sizes);
                    zhf h = zhf.h(this.b.X);
                    PhotoViewer photoViewer42 = this.b;
                    if (photoViewer42.B5 == h.n) {
                        ale aleVar = new ale();
                        x4c x4cVar = new x4c((byte) 0);
                        aleVar.id = x4cVar;
                        x4cVar.id = photo3.id;
                        x4cVar.access_hash = photo3.access_hash;
                        x4cVar.file_reference = photo3.file_reference;
                        ConnectionsManager.getInstance(this.b.X).sendRequest(aleVar, new z78(this, h, photo3, (byte) 2));
                        s8d b22 = gg7.w1(this.b.X).b2(Long.valueOf(h.n));
                        if (b22 != null) {
                            q9d q9dVar = b22.photo;
                            q9dVar.photo_id = photo3.id;
                            q9dVar.dc_id = photo3.dc_id;
                            q9dVar.photo_small = w2.location;
                            q9dVar.photo_big = w.location;
                            h.v(b22);
                            h.u(true);
                            ws7.f(this.b.X).k(ws7.l0, new Object[0]);
                        }
                    } else {
                        iqb O03 = gg7.w1(photoViewer42.X).O0(Long.valueOf(-this.b.B5));
                        if (O03 == null) {
                            return;
                        }
                        j0c j0cVar = new j0c();
                        x4c x4cVar2 = new x4c((byte) 0);
                        j0cVar.id = x4cVar2;
                        x4cVar2.id = photo3.id;
                        x4cVar2.access_hash = photo3.access_hash;
                        x4cVar2.file_reference = photo3.file_reference;
                        gg7.w1(this.b.X).z(-this.b.B5, j0cVar, null, null, null, 0.0d, null, null, null, null);
                        wsb wsbVar = O03.photo;
                        wsbVar.dc_id = photo3.dc_id;
                        wsbVar.photo_small = w2.location;
                        wsbVar.photo_big = w.location;
                        ws7.f(this.b.X).k(2, 2);
                    }
                    this.b.k7 = tq5.j(w, photo3);
                    PhotoViewer photoViewer43 = this.b;
                    photoViewer43.h7.remove(photoViewer43.R4);
                    this.b.h7.add(0, photo3);
                    PhotoViewer photoViewer44 = this.b;
                    tq5 tq5Var9 = (tq5) photoViewer44.c7.get(photoViewer44.R4);
                    PhotoViewer photoViewer45 = this.b;
                    photoViewer45.c7.remove(photoViewer45.R4);
                    this.b.c7.add(0, tq5Var9);
                    PhotoViewer photoViewer46 = this.b;
                    tq5 tq5Var10 = (tq5) photoViewer46.d7.get(photoViewer46.R4);
                    PhotoViewer photoViewer47 = this.b;
                    photoViewer47.d7.remove(photoViewer47.R4);
                    this.b.d7.add(0, tq5Var10);
                    PhotoViewer photoViewer48 = this.b;
                    Long l = (Long) photoViewer48.e7.get(photoViewer48.R4);
                    PhotoViewer photoViewer49 = this.b;
                    photoViewer49.e7.remove(photoViewer49.R4);
                    this.b.e7.add(0, l);
                    PhotoViewer photoViewer50 = this.b;
                    fac facVar2 = (fac) photoViewer50.f7.get(photoViewer50.R4);
                    PhotoViewer photoViewer51 = this.b;
                    photoViewer51.f7.remove(photoViewer51.R4);
                    this.b.f7.add(0, facVar2);
                    pf7 W0 = gg7.w1(this.b.X).W0(this.b.B5);
                    int i7 = 0;
                    while (true) {
                        if (i7 >= W0.b.size()) {
                            break;
                        }
                        TLRPC.Photo photo4 = (TLRPC.Photo) W0.b.get(i7);
                        if (photo4 != null && photo4.id == photo3.id) {
                            W0.c(i7);
                            break;
                        }
                        i7++;
                    }
                    PhotoViewer photoViewer52 = this.b;
                    photoViewer52.R4 = -1;
                    photoViewer52.L1(0);
                    kh5 kh5Var = this.b.p1;
                    kh5Var.d.clear();
                    kh5Var.e.clear();
                    kh5Var.c.clear();
                    this.b.p1.b();
                    PhotoViewer photoViewer53 = this.b;
                    photoViewer53.r1.m(photoViewer53.B5, photoViewer53.c5 == photoViewer53.b5 ? null : 1, 22);
                    final byte b7 = 0;
                    pm.i3(new Runnable(this) { // from class: ig8
                        public final /* synthetic */ mg8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b7;
                            mg8 mg8Var = this.b;
                            switch (b62) {
                                case 0:
                                    t7 t7Var = mg8Var.b.s0;
                                    if (t7Var != null) {
                                        t7Var.u(14);
                                        break;
                                    }
                                    break;
                                case 1:
                                    PhotoViewer photoViewer362 = mg8Var.b;
                                    photoViewer362.s0.u(19);
                                    photoViewer362.s0.T(20);
                                    break;
                                default:
                                    PhotoViewer photoViewer372 = mg8Var.b;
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
                z77 z77Var15 = photoViewer54.V4;
                if (z77Var15 != null && !z77Var15.r1) {
                    long D03 = z77Var15.D0();
                    if (nth.y(D03)) {
                        z = gd2.T(gg7.w1(this.b.X).O0(Long.valueOf(-D03)));
                        ?? alertDialog$Builder3 = new AlertDialog$Builder(this.b.H);
                        c0 = this.b.d.c0();
                        if (c0 == null) {
                            alertDialog$Builder3.k(rf6.M0(2131754047, "AreYouSureDeletePhotoTitle"));
                            alertDialog$Builder3.f(c0);
                        } else {
                            PhotoViewer photoViewer55 = this.b;
                            if (photoViewer55.v4 || (!((tq5Var2 = photoViewer55.c5) == null || tq5Var2 == photoViewer55.b5) || ((z77Var2 = photoViewer55.V4) != null && z77Var2.V4()))) {
                                alertDialog$Builder3.k(rf6.M0(2131754036, "AreYouSureDeleteVideoTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(rf6.Y(2131754037, "AreYouSureDeleteVideoEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(rf6.Y(2131754038, "AreYouSureDeleteVideo", new Object[0]));
                                }
                            } else {
                                z77 z77Var16 = this.b.V4;
                                if (z77Var16 == null || !z77Var16.E3()) {
                                    alertDialog$Builder3.k(rf6.M0(2131754047, "AreYouSureDeletePhotoTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(rf6.Y(2131754048, "AreYouSureDeletePhotoEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(rf6.Y(2131754049, "AreYouSureDeletePhoto", new Object[0]));
                                    }
                                } else {
                                    alertDialog$Builder3.k(rf6.M0(2131754050, "AreYouSureDeleteGIFTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(rf6.Y(2131754051, "AreYouSureDeleteGIFEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(rf6.Y(2131754052, "AreYouSureDeleteGIF", new Object[0]));
                                    }
                                }
                            }
                        }
                        boolean[] zArr = new boolean[1];
                        z77Var3 = this.b.V4;
                        if (z77Var3 != null && !z77Var3.r1) {
                            D0 = z77Var3.D0();
                            if (!nth.B(D0)) {
                                boolean D = nth.D(D0);
                                int i8 = this.b.X;
                                if (D) {
                                    s8dVar = gg7.w1(i8).b2(Long.valueOf(D0));
                                    O0 = null;
                                } else {
                                    O0 = gg7.w1(i8).O0(Long.valueOf(-D0));
                                    s8dVar = null;
                                }
                                if (s8dVar != null || !gd2.T(O0)) {
                                    int currentTime = ConnectionsManager.getInstance(this.b.X).getCurrentTime();
                                    int i9 = this.b.X;
                                    int i10 = s8dVar != null ? gg7.w1(i9).Z2 : gg7.w1(i9).Y2;
                                    if ((s8dVar != null && s8dVar.id != zhf.h(this.b.X).e()) || O0 != null) {
                                        ?? r12 = s8dVar != null && gg7.w1(this.b.X).a3;
                                        z77 z77Var17 = this.b.V4;
                                        gac gacVar = z77Var17.k.action;
                                        if ((gacVar == null || (gacVar instanceof jbc)) && ((z77Var17.b4() || r12 != false || gd2.N(O0)) && currentTime - this.b.V4.k.date <= i10)) {
                                            ?? frameLayout = new FrameLayout(this.b.H);
                                            iqb iqbVar = O0;
                                            bh2 bh2Var = new bh2(1, this.a, this.b.H);
                                            bh2Var.setBackgroundDrawable(ave.L0(false));
                                            if (iqbVar != null) {
                                                teVar = null;
                                                bh2Var.e(rf6.M0(2131751463, "DeleteForAll"), "", false, false, false);
                                            } else {
                                                teVar = null;
                                                bh2Var.e(rf6.Y(2131751462, "DeleteForUser", iif.j(s8dVar)), "", false, false, false);
                                            }
                                            bh2Var.setPadding(rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                                            frameLayout.addView(bh2Var, g2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                            bh2Var.setOnClickListener(new nf(zArr, (byte) 12));
                                            alertDialog$Builder3.n(frameLayout);
                                            alertDialog$Builder3.a.K = (byte) 9;
                                            alertDialog$Builder3.j(rf6.M0(2131751521, "Delete"), new ga8(this, zArr, (byte) 10));
                                            alertDialog$Builder3.g(rf6.M0(2131752532, "Cancel"), teVar);
                                            bf bfVar3 = alertDialog$Builder3.a;
                                            this.b.c2(alertDialog$Builder3);
                                            textView = (TextView) bfVar3.d(-1);
                                            if (textView != null) {
                                                bwe.X(textView, ave.k7, this.b.z2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        teVar = null;
                        alertDialog$Builder3.j(rf6.M0(2131751521, "Delete"), new ga8(this, zArr, (byte) 10));
                        alertDialog$Builder3.g(rf6.M0(2131752532, "Cancel"), teVar);
                        bf bfVar32 = alertDialog$Builder3.a;
                        this.b.c2(alertDialog$Builder3);
                        textView = (TextView) bfVar32.d(-1);
                        if (textView != null) {
                        }
                    }
                }
                z = false;
                ?? alertDialog$Builder32 = new AlertDialog$Builder(this.b.H);
                c0 = this.b.d.c0();
                if (c0 == null) {
                }
                boolean[] zArr2 = new boolean[1];
                z77Var3 = this.b.V4;
                if (z77Var3 != null) {
                    D0 = z77Var3.D0();
                    if (!nth.B(D0)) {
                    }
                }
                teVar = null;
                alertDialog$Builder32.j(rf6.M0(2131751521, "Delete"), new ga8(this, zArr2, (byte) 10));
                alertDialog$Builder32.g(rf6.M0(2131752532, "Cancel"), teVar);
                bf bfVar322 = alertDialog$Builder32.a;
                this.b.c2(alertDialog$Builder32);
                textView = (TextView) bfVar322.d(-1);
                if (textView != null) {
                }
            }
        }
    }
}
