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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tj8 extends d6 {
    public final /* synthetic */ rxb a;
    public final /* synthetic */ PhotoViewer b;

    public tj8(PhotoViewer photoViewer, rxb rxbVar) {
        this.b = photoViewer;
        this.a = rxbVar;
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
                uf4.H(photoViewer.U);
                qt5 qt5Var = photoViewer.Z4;
                File L = uf4.L(qt5Var == null ? null : qt5Var.f, PhotoViewer.o0(qt5Var), photoViewer.y5 != 0 || photoViewer.A5, true);
                File file = new File(uf4.A(4), L.getName());
                uf4.H(photoViewer.U);
                qt5 qt5Var2 = photoViewer.Z4;
                File L2 = uf4.L(qt5Var2 != null ? qt5Var2.f : null, PhotoViewer.o0(qt5Var2), false, true);
                if (!L.exists() && !file.exists() && !L2.exists()) {
                    return false;
                }
            } else if (photoViewer.j7 == null) {
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x03d5, code lost:
    
        if (ds1.u(r0) != false) goto L196;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:342:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0221  */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v9 */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        xa7 xa7Var;
        TLObject tLObject;
        qt5 qt5Var;
        TLRPC.Photo photo;
        String str;
        ws1 ws1Var;
        View findViewWithTag;
        boolean z;
        CharSequence c0;
        qt5 qt5Var2;
        xa7 xa7Var2;
        xa7 xa7Var3;
        int i2;
        String str2;
        vd vdVar;
        TextView textView;
        long A0;
        TLRPC.Chat M0;
        TLRPC.User user;
        int i3;
        ul8 ul8Var;
        boolean z2;
        ArrayList arrayList;
        sa7 S6;
        boolean z3;
        xa7 xa7Var4;
        TLRPC.Message message;
        String str3;
        String str4;
        sa7 sa7Var;
        File file;
        ?? r13;
        boolean a;
        Object[] objArr;
        boolean z4 = true;
        z4 = true;
        z4 = true;
        if (i == -1) {
            vk8 vk8Var = this.b.M1;
            if (vk8Var == null || !vk8Var.j0()) {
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
        final byte b = 0;
        File file2 = null;
        if (i == 2) {
            PhotoViewer photoViewer2 = this.b;
            if (photoViewer2.j7 != null && !photoViewer2.l2) {
                return;
            }
            if ((Build.VERSION.SDK_INT <= 28 || o21.b) && photoViewer2.E.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.b.E.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            final ArrayList arrayList2 = new ArrayList(1);
            PhotoViewer photoViewer3 = this.b;
            gw1 gw1Var = photoViewer3.k4;
            if (gw1Var != null) {
                str4 = "ThisPhoto";
                sa7Var = gw1Var.S6(photoViewer3.S4.d1());
            } else {
                str4 = "ThisPhoto";
                sa7Var = null;
            }
            if (sa7Var != null) {
                arrayList2.addAll(sa7Var.d);
            } else {
                arrayList2.add(this.b.S4);
            }
            if (arrayList2.size() > 1) {
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    xa7 xa7Var5 = (xa7) arrayList2.get(i4);
                    if (xa7Var5.F3()) {
                        z7 = true;
                    } else if (xa7Var5.J4()) {
                        z5 = true;
                    } else {
                        z6 = true;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.E, this.a);
                alertDialog$Builder.k(fi6.M0(2131745581, "SaveGroupMedia"));
                alertDialog$Builder.f(fi6.M0(2131745580, "SaveGroupMediaMessage"));
                alertDialog$Builder.a.J = vxb.Yg;
                xa7 xa7Var6 = this.b.S4;
                String M02 = (xa7Var6 == null || !xa7Var6.J4() || this.b.S4.F3()) ? fi6.M0(2131743697, str4) : fi6.M0(2131743698, "ThisMedia");
                final byte b2 = true ? (byte) 1 : (byte) 0;
                alertDialog$Builder.g(M02, new vd(this) { // from class: lj8
                    public final /* synthetic */ tj8 b;

                    {
                        this.b = this;
                    }

                    @Override // vd
                    public final void o(de deVar, int i5) {
                        File O;
                        byte b3 = b2;
                        tj8 tj8Var = this.b;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList3 = new ArrayList(1);
                                PhotoViewer photoViewer4 = tj8Var.b;
                                arrayList3.add(photoViewer4.S4);
                                photoViewer4.j2(arrayList3);
                                break;
                            default:
                                PhotoViewer photoViewer5 = tj8Var.b;
                                xa7 xa7Var7 = photoViewer5.S4;
                                if (xa7Var7 != null) {
                                    File file3 = null;
                                    if ((xa7.o1(xa7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && xa7.o1(photoViewer5.S4.k).webpage != null && xa7.o1(photoViewer5.S4.k).webpage.document == null) {
                                        TLObject n0 = photoViewer5.n0(photoViewer5.O4, null);
                                        uf4.H(photoViewer5.U);
                                        O = uf4.L(n0, null, true, true);
                                    } else {
                                        uf4.H(photoViewer5.U);
                                        O = uf4.O(photoViewer5.S4.k, false, true);
                                    }
                                    boolean N4 = xa7.N4(photoViewer5.S4.k);
                                    boolean F3 = photoViewer5.S4.F3();
                                    if (F3) {
                                        TLRPC.Document document = xa7.o1(photoViewer5.S4.k) != null ? xa7.o1(photoViewer5.S4.k).document : null;
                                        if (document != null) {
                                            uf4.H(photoViewer5.U);
                                            File L = uf4.L(document, null, false, true);
                                            if (L == null || !L.exists()) {
                                                uf4.H(photoViewer5.U);
                                                file3 = uf4.L(document, null, true, true);
                                            } else {
                                                file3 = L;
                                            }
                                        }
                                    }
                                    if (!F3) {
                                        if (O != null && O.exists()) {
                                            MediaController.b0(O.toString(), photoViewer5.E, N4 ? 1 : 0, null, null, new oj8(tj8Var, N4, (byte) 0));
                                            break;
                                        } else {
                                            photoViewer5.d2();
                                            break;
                                        }
                                    } else if (O != null && O.exists() && file3 != null && file3.exists()) {
                                        MediaController.a0(O.toString(), file3.toString(), photoViewer5.E, new kj8(tj8Var, (byte) 1));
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
                String G = (z5 || z7) ? fi6.G(arrayList2.size(), "AllNMedia", new Object[0]) : fi6.G(arrayList2.size(), "AllNPhotos", new Object[0]);
                final boolean z8 = z5;
                final boolean z9 = z6;
                final boolean z10 = z7;
                alertDialog$Builder.j(G, new vd() { // from class: qj8
                    /* JADX WARN: Type inference failed for: r1v0, types: [mj8] */
                    @Override // vd
                    public final void o(de deVar, int i5) {
                        File O;
                        final tj8 tj8Var = tj8.this;
                        PhotoViewer photoViewer4 = tj8Var.b;
                        final byte b3 = 1;
                        final int[] iArr = new int[1];
                        final int[] iArr2 = new int[1];
                        final boolean z11 = z8;
                        final boolean z12 = z9;
                        final boolean z13 = z10;
                        final ?? r1 = new Runnable() { // from class: mj8
                            @Override // java.lang.Runnable
                            public final void run() {
                                int[] iArr3 = iArr2;
                                int i6 = iArr3[0] + 1;
                                iArr3[0] = i6;
                                int i7 = iArr[0];
                                if (i6 == i7) {
                                    ql8 ql8Var = tj8.this.b.f0;
                                    boolean z14 = z11;
                                    int i8 = (z12 ? 1 : 0) + (z14 ? 1 : 0);
                                    boolean z15 = z13;
                                    new m41(ql8Var, null).m(i8 + (z15 ? 1 : 0) > 1 ? l41.w : z15 ? i7 > 1 ? l41.s : l41.r : z14 ? i7 > 1 ? l41.n : l41.h : i7 > 1 ? l41.f : l41.e, i7, -115203550, -1, null).j();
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
                            xa7 xa7Var7 = (xa7) arrayList3.get(i6);
                            if (xa7Var7 != null) {
                                File file3 = null;
                                if ((xa7.o1(xa7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && xa7.o1(xa7Var7.k).webpage != null && xa7.o1(xa7Var7.k).webpage.document == null) {
                                    uf4.H(photoViewer4.U);
                                    O = uf4.L(photoViewer4.n0(photoViewer4.O4, null), null, true, true);
                                } else {
                                    uf4.H(photoViewer4.U);
                                    O = uf4.O(xa7Var7.k, false, true);
                                }
                                boolean N4 = xa7.N4(xa7Var7.k);
                                boolean F3 = xa7Var7.F3();
                                if (F3) {
                                    TLRPC.Document document = xa7.o1(xa7Var7.k) != null ? xa7.o1(xa7Var7.k).document : null;
                                    if (document != null) {
                                        uf4.H(photoViewer4.U);
                                        File L = uf4.L(document, null, false, true);
                                        if (L == null || !L.exists()) {
                                            uf4.H(photoViewer4.U);
                                            file3 = uf4.L(document, null, true, true);
                                        } else {
                                            file3 = L;
                                        }
                                    }
                                }
                                if (F3 && O != null && O.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    if (file3 == null || !file3.exists()) {
                                        MediaController.b0(O.toString(), photoViewer4.E, 0, null, null, new qmc() { // from class: nj8
                                            @Override // qmc
                                            public final void a(Object obj) {
                                                byte b5 = b3;
                                                mj8 mj8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        bm.f3(mj8Var);
                                                        break;
                                                    case 1:
                                                        bm.f3(mj8Var);
                                                        break;
                                                    default:
                                                        bm.f3(mj8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        MediaController.a0(O.toString(), file3.toString(), photoViewer4.E, new qmc() { // from class: nj8
                                            @Override // qmc
                                            public final void a(Object obj) {
                                                byte b5 = b4;
                                                mj8 mj8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        bm.f3(mj8Var);
                                                        break;
                                                    case 1:
                                                        bm.f3(mj8Var);
                                                        break;
                                                    default:
                                                        bm.f3(mj8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                } else if (!F3 && O != null && O.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    final byte b5 = 2;
                                    MediaController.b0(O.toString(), photoViewer4.E, N4 ? 1 : 0, null, null, new qmc() { // from class: nj8
                                        @Override // qmc
                                        public final void a(Object obj) {
                                            byte b52 = b5;
                                            mj8 mj8Var = r1;
                                            switch (b52) {
                                                case 0:
                                                    bm.f3(mj8Var);
                                                    break;
                                                case 1:
                                                    bm.f3(mj8Var);
                                                    break;
                                                default:
                                                    bm.f3(mj8Var);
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
                alertDialog$Builder.h(fi6.M0(2131752564, "Cancel"), new fd8((byte) 6));
                de deVar = alertDialog$Builder.a;
                deVar.k(this.b.y0(vxb.dh));
                deVar.show();
                View d = deVar.d(-3);
                if (d instanceof TextView) {
                    int i5 = vxb.k7;
                    xyb.X((TextView) d, i5, this.b.w2);
                    d.setBackground(vxb.G0(bm.M(3.0f), this.b.y0(i5)));
                    ViewGroup viewGroup = deVar.u0;
                    if ((viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getOrientation() == 1) {
                        d.bringToFront();
                    }
                }
                deVar.p(this.b.y0(vxb.Qg));
                return;
            }
            PhotoViewer photoViewer4 = this.b;
            xa7 xa7Var7 = photoViewer4.S4;
            if (xa7Var7 == null) {
                qt5 qt5Var3 = photoViewer4.Z4;
                if (qt5Var3 != null) {
                    String o0 = PhotoViewer.o0(qt5Var3);
                    uf4.H(this.b.U);
                    PhotoViewer photoViewer5 = this.b;
                    qt5 qt5Var4 = photoViewer5.Z4;
                    File L = uf4.L(qt5Var4 == null ? null : qt5Var4.f, o0, photoViewer5.y5 != 0 || photoViewer5.A5, true);
                    if (L != null && !L.exists()) {
                        uf4.H(this.b.U);
                        qt5 qt5Var5 = this.b.Z4;
                        L = uf4.L(qt5Var5 == null ? null : qt5Var5.f, o0, false, true);
                    }
                    if (o0 != null) {
                        o0 = o0.toLowerCase();
                    }
                    r13 = o0 != null && (o0.equals("webm") || o0.equals("mp4") || o0.equals("gif"));
                    file = L;
                } else {
                    rl8 rl8Var = photoViewer4.j7;
                    if (rl8Var != null) {
                        file = rl8Var.b(photoViewer4.O4);
                        PhotoViewer photoViewer6 = this.b;
                        a = photoViewer6.j7.a(photoViewer6.O4);
                    } else {
                        file = null;
                        r13 = 0;
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(uf4.A(4), file.getName());
                }
                xa7 xa7Var8 = this.b.S4;
                objArr = xa7Var8 == null && xa7Var8.F3();
                if (objArr != false) {
                    TLRPC.Document document = xa7.o1(this.b.S4.k) != null ? xa7.o1(this.b.S4.k).document : null;
                    if (document != null) {
                        uf4.H(this.b.U);
                        file2 = uf4.M(document, false);
                        if (file2 == null || !file2.exists()) {
                            uf4.H(this.b.U);
                            file2 = uf4.M(document, true);
                        }
                    }
                }
                if (objArr == true) {
                    if (file == null || !file.exists()) {
                        this.b.d2();
                        return;
                    } else {
                        MediaController.b0(file.toString(), this.b.E, r13, null, null, new oj8(this, r13, true ? (byte) 1 : (byte) 0));
                        return;
                    }
                }
                if (file == null || !file.exists() || file2 == null || !file2.exists()) {
                    this.b.d2();
                    return;
                } else {
                    MediaController.a0(file.toString(), file2.toString(), this.b.E, new kj8(this, b));
                    return;
                }
            }
            if ((xa7.o1(xa7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && xa7.o1(this.b.S4.k).webpage != null && xa7.o1(this.b.S4.k).webpage.document == null) {
                PhotoViewer photoViewer7 = this.b;
                TLObject n0 = photoViewer7.n0(photoViewer7.O4, null);
                uf4.H(this.b.U);
                file = uf4.M(n0, true);
                if (!file.exists()) {
                    file = new File(uf4.A(4), file.getName());
                }
            } else {
                uf4.H(this.b.U);
                file = uf4.N(this.b.S4.k);
            }
            a = this.b.S4.J4();
            r13 = a;
            if (file != null) {
                file = new File(uf4.A(4), file.getName());
            }
            xa7 xa7Var82 = this.b.S4;
            if (xa7Var82 == null) {
            }
            if (objArr != false) {
            }
            if (objArr == true) {
            }
        } else {
            if (i == 24) {
                vj2 s = vj2.s();
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                s.M(photoViewer8.k0());
                this.b.H0.performClick();
                return;
            }
            if (i == 3) {
                PhotoViewer photoViewer9 = this.b;
                if (photoViewer9.D5 != 0) {
                    photoViewer9.r4 = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", this.b.D5);
                    us6 us6Var = new us6(bundle, null);
                    PhotoViewer photoViewer10 = this.b;
                    gw1 gw1Var2 = photoViewer10.k4;
                    if (gw1Var2 != null) {
                        us6Var.c = gw1Var2.s8;
                    }
                    photoViewer10.A(false, false);
                    Activity activity = this.b.E;
                    if (activity instanceof LaunchActivity) {
                        ((LaunchActivity) activity).u0(us6Var, false, true);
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
                    xa7 xa7Var9 = photoViewer11.S4;
                    if (xa7Var9 != null) {
                        j = xa7Var9.A0();
                    }
                    if (ri3.B(j)) {
                        bundle2.putInt("enc_id", ri3.h(j));
                    } else if (ri3.D(j)) {
                        bundle2.putLong("user_id", j);
                    } else {
                        TLRPC.Chat M03 = ij7.s1(this.b.U).M0(Long.valueOf(-j));
                        if (M03 != null && M03.migrated_to != null) {
                            bundle2.putLong("migrated_to", j);
                            j = -M03.migrated_to.channel_id;
                        }
                        bundle2.putLong("chat_id", -j);
                    }
                    bundle2.putInt("message_id", this.b.S4.f1());
                    if (i == 21) {
                        bundle2.putInt("reply_to", this.b.S4.f1());
                    }
                    ov7.f(this.b.U).k(ov7.s, new Object[0]);
                    Activity activity2 = this.b.E;
                    if (activity2 instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) activity2;
                        boolean z11 = launchActivity.R() > 1 || bm.R1();
                        gw1 gw1Var3 = new gw1(bundle2);
                        ul8 ul8Var2 = this.b.d;
                        if (ul8Var2 != null) {
                            ul8Var2.Y(gw1Var3);
                        }
                        launchActivity.u0(gw1Var3, z11, true);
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
                if (photoViewer13.l4 == null || photoViewer13.d == null || (xa7Var4 = photoViewer13.S4) == null || (message = xa7Var4.k) == null) {
                    return;
                }
                if (!TextUtils.isEmpty(message.attachPath)) {
                    str3 = this.b.S4.k.attachPath;
                    if (!TextUtils.isEmpty(str3)) {
                    }
                }
                str3 = null;
                if (TextUtils.isEmpty(str3)) {
                    uf4.H(this.b.U);
                    File P = uf4.P(this.b.S4.k);
                    if (P != null && P.exists()) {
                        str3 = P.getAbsolutePath();
                    }
                }
                String str5 = str3;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                gw1 gw1Var4 = this.b.k4;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new qu6(0, str5, 0, false, 0, 0));
                this.b.o1(arrayList3, 0, 11, false, new rj8(), gw1Var4);
                this.b.V(null, null, false, null);
                this.b.u1();
                iz2.e().T = null;
                return;
            }
            if (i == 4) {
                PhotoViewer photoViewer14 = this.b;
                xa7 xa7Var10 = photoViewer14.S4;
                if (xa7Var10 == null || !(photoViewer14.E instanceof LaunchActivity)) {
                    return;
                }
                if (!xa7Var10.r1) {
                    long A02 = xa7Var10.A0();
                    if (ri3.y(A02)) {
                        z2 = bf2.V(ij7.s1(this.b.U).M0(Long.valueOf(-A02)));
                        PhotoViewer photoViewer15 = this.b;
                        ((LaunchActivity) photoViewer15.E).N0(photoViewer15.S4.K1);
                        arrayList = new ArrayList(1);
                        PhotoViewer photoViewer16 = this.b;
                        gw1 gw1Var5 = photoViewer16.k4;
                        S6 = gw1Var5 == null ? gw1Var5.S6(photoViewer16.S4.d1()) : null;
                        if (S6 == null) {
                            arrayList.addAll(S6.d);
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
                            nm3 nm3Var = new nm3(bundle3);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(this.b.S4);
                            PhotoViewer photoViewer17 = this.b;
                            nm3Var.E2 = new bd8(this, arrayList4, photoViewer17.k4, (byte) 2);
                            ((LaunchActivity) photoViewer17.E).u0(nm3Var, false, true);
                            this.b.A(false, false);
                            return;
                        }
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            if (!((xa7) arrayList.get(i6)).S3() || ((xa7) arrayList.get(i6)).J4()) {
                                z3 = false;
                                break;
                            }
                        }
                        z3 = true;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this.b.E, this.a);
                        alertDialog$Builder2.k(fi6.M0(2131750539, "ForwardGroupMedia"));
                        alertDialog$Builder2.f(fi6.M0(2131750538, "ForwardGroupMediaMessage"));
                        alertDialog$Builder2.a.J = vxb.Yg;
                        alertDialog$Builder2.g(z3 ? fi6.M0(2131743697, "ThisPhoto") : fi6.M0(2131743698, "ThisMedia"), new vd(this) { // from class: lj8
                            public final /* synthetic */ tj8 b;

                            {
                                this.b = this;
                            }

                            @Override // vd
                            public final void o(de deVar2, int i52) {
                                File O;
                                byte b3 = b;
                                tj8 tj8Var = this.b;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList32 = new ArrayList(1);
                                        PhotoViewer photoViewer42 = tj8Var.b;
                                        arrayList32.add(photoViewer42.S4);
                                        photoViewer42.j2(arrayList32);
                                        break;
                                    default:
                                        PhotoViewer photoViewer52 = tj8Var.b;
                                        xa7 xa7Var72 = photoViewer52.S4;
                                        if (xa7Var72 != null) {
                                            File file3 = null;
                                            if ((xa7.o1(xa7Var72.k) instanceof TLRPC.TL_messageMediaWebPage) && xa7.o1(photoViewer52.S4.k).webpage != null && xa7.o1(photoViewer52.S4.k).webpage.document == null) {
                                                TLObject n02 = photoViewer52.n0(photoViewer52.O4, null);
                                                uf4.H(photoViewer52.U);
                                                O = uf4.L(n02, null, true, true);
                                            } else {
                                                uf4.H(photoViewer52.U);
                                                O = uf4.O(photoViewer52.S4.k, false, true);
                                            }
                                            boolean N4 = xa7.N4(photoViewer52.S4.k);
                                            boolean F3 = photoViewer52.S4.F3();
                                            if (F3) {
                                                TLRPC.Document document2 = xa7.o1(photoViewer52.S4.k) != null ? xa7.o1(photoViewer52.S4.k).document : null;
                                                if (document2 != null) {
                                                    uf4.H(photoViewer52.U);
                                                    File L2 = uf4.L(document2, null, false, true);
                                                    if (L2 == null || !L2.exists()) {
                                                        uf4.H(photoViewer52.U);
                                                        file3 = uf4.L(document2, null, true, true);
                                                    } else {
                                                        file3 = L2;
                                                    }
                                                }
                                            }
                                            if (!F3) {
                                                if (O != null && O.exists()) {
                                                    MediaController.b0(O.toString(), photoViewer52.E, N4 ? 1 : 0, null, null, new oj8(tj8Var, N4, (byte) 0));
                                                    break;
                                                } else {
                                                    photoViewer52.d2();
                                                    break;
                                                }
                                            } else if (O != null && O.exists() && file3 != null && file3.exists()) {
                                                MediaController.a0(O.toString(), file3.toString(), photoViewer52.E, new kj8(tj8Var, (byte) 1));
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
                        alertDialog$Builder2.j(z3 ? fi6.G(arrayList.size(), "AllNPhotos", new Object[0]) : fi6.G(arrayList.size(), "AllNMedia", new Object[0]), new me8(this, arrayList, (byte) 6));
                        alertDialog$Builder2.h(fi6.M0(2131752564, "Cancel"), new fd8((byte) 7));
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.k(this.b.y0(vxb.dh));
                        deVar2.show();
                        View d2 = deVar2.d(-3);
                        if (d2 instanceof TextView) {
                            int i7 = vxb.k7;
                            xyb.X((TextView) d2, i7, this.b.w2);
                            d2.setBackground(vxb.G0(bm.M(3.0f), this.b.y0(i7)));
                            ViewGroup viewGroup2 = deVar2.u0;
                            if ((viewGroup2 instanceof LinearLayout) && ((LinearLayout) viewGroup2).getOrientation() == 1) {
                                d2.bringToFront();
                            }
                        }
                        deVar2.p(this.b.y0(vxb.Qg));
                        return;
                    }
                }
                z2 = false;
                PhotoViewer photoViewer152 = this.b;
                ((LaunchActivity) photoViewer152.E).N0(photoViewer152.S4.K1);
                arrayList = new ArrayList(1);
                PhotoViewer photoViewer162 = this.b;
                gw1 gw1Var52 = photoViewer162.k4;
                if (gw1Var52 == null) {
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
                    photoViewer18.i1();
                    return;
                }
                if (i == 26) {
                    PhotoViewer photoViewer19 = this.b;
                    if (photoViewer19.E == null || (ul8Var = photoViewer19.d) == null) {
                        return;
                    }
                    ul8Var.I();
                    this.b.A(true, false);
                    return;
                }
                if (i != 7) {
                    if (i == 9 || i == 16) {
                        PhotoViewer photoViewer20 = this.b;
                        Drawable[] drawableArr3 = PhotoViewer.f9;
                        photoViewer20.e1();
                        return;
                    }
                    if (i == 10) {
                        try {
                            PhotoViewer photoViewer21 = this.b;
                            if (photoViewer21.s4) {
                                v11.u(photoViewer21.E, xa7.o1(photoViewer21.S4.k).webpage.url);
                                this.b.A(false, false);
                                return;
                            }
                            xa7 xa7Var11 = photoViewer21.S4;
                            if (xa7Var11 == null) {
                                rl8 rl8Var2 = photoViewer21.j7;
                                if (rl8Var2 != null) {
                                    boolean w2 = bm.w2(rl8Var2.d(photoViewer21.O4), this.b.E);
                                    PhotoViewer photoViewer22 = this.b;
                                    if (w2) {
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
                            rxb rxbVar = this.a;
                            if (!xa7Var11.J4() && !this.b.S4.S3() && !this.b.S4.u4()) {
                                z4 = false;
                            }
                            boolean u2 = bm.u2(xa7Var11, activity3, rxbVar, z4);
                            PhotoViewer photoViewer23 = this.b;
                            if (u2) {
                                photoViewer23.A(false, false);
                                return;
                            } else {
                                photoViewer23.d2();
                                return;
                            }
                        } catch (Exception e) {
                            zf4.f(e);
                            return;
                        }
                    }
                    if (i == 11 || i == 13) {
                        PhotoViewer photoViewer24 = this.b;
                        if (photoViewer24.E == null || (xa7Var = photoViewer24.S4) == null) {
                            return;
                        }
                        boolean z12 = xa7.o1(xa7Var.k) instanceof TLRPC.TL_messageMediaPhoto;
                        xa7 xa7Var12 = this.b.S4;
                        if (z12) {
                            tLObject = xa7.o1(xa7Var12.k).photo;
                        } else if (!(xa7.o1(xa7Var12.k) instanceof TLRPC.TL_messageMediaDocument)) {
                            return;
                        } else {
                            tLObject = xa7.o1(this.b.S4.k).document;
                        }
                        TLObject tLObject2 = tLObject;
                        PhotoViewer photoViewer25 = this.b;
                        PhotoViewer photoViewer26 = this.b;
                        photoViewer25.U3 = new sj8(this, photoViewer26.E, photoViewer26.S4, tLObject2, this.a);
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
                            photoViewer27.r2();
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
                            vl8 vl8Var = photoViewer28.c5;
                            if (vl8Var != null) {
                                ImageReceiver imageReceiver = vl8Var.a;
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
                            uf4.H(photoViewer30.U).d(this.b.S4.F0());
                            this.b.w1(false);
                            this.b.j0.setTag(r2);
                            this.b.j0.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (i == 12) {
                        PhotoViewer photoViewer31 = this.b;
                        xa7 xa7Var13 = photoViewer31.S4;
                        if (xa7Var13 != null) {
                            TLRPC.Document F0 = xa7Var13.F0();
                            PhotoViewer photoViewer32 = this.b;
                            gw1 gw1Var6 = photoViewer32.k4;
                            if (gw1Var6 == null || (ws1Var = gw1Var6.a0) == null) {
                                my6.d0(photoViewer32.U).c(F0, (int) (System.currentTimeMillis() / 1000), true);
                            } else {
                                ws1Var.i(F0);
                            }
                            ij7.s1(this.b.U).F4(this.b.S4, F0);
                        } else {
                            rl8 rl8Var3 = photoViewer31.j7;
                            if (rl8Var3 == null) {
                                return;
                            }
                            TLObject d3 = rl8Var3.d(photoViewer31.O4);
                            if (d3 instanceof TLRPC.Document) {
                                TLRPC.Document document2 = (TLRPC.Document) d3;
                                my6.d0(this.b.U).c(document2, (int) (System.currentTimeMillis() / 1000), true);
                                ij7.s1(this.b.U).F4(this.b.j7.g(), document2);
                            }
                        }
                        ql8 ql8Var = this.b.f0;
                        if (ql8Var != null) {
                            m41.a0(ql8Var, this.a).o(l41.E, this.a).j();
                            return;
                        }
                        return;
                    }
                    if (i != 14) {
                        if (i == 15) {
                            uf4.H(this.b.U);
                            qt5 qt5Var6 = this.b.Z4;
                            File L2 = uf4.L(qt5Var6 == null ? null : qt5Var6.f, PhotoViewer.o0(qt5Var6), true, true);
                            PhotoViewer photoViewer33 = this.b;
                            boolean z13 = photoViewer33.Z4.p == 2;
                            if (z13) {
                                uf4.H(photoViewer33.U);
                                qt5 qt5Var7 = this.b.Y4;
                                str = uf4.L(qt5Var7 == null ? null : qt5Var7.f, PhotoViewer.o0(qt5Var7), true, true).getAbsolutePath();
                            } else {
                                str = null;
                            }
                            this.b.d.g(L2.getAbsolutePath(), str, z13);
                            return;
                        }
                        if (i == 19) {
                            PhotoViewer photoViewer34 = this.b;
                            int i8 = photoViewer34.P4;
                            if (i8 < 0 || i8 >= photoViewer34.X6.size()) {
                                return;
                            }
                            PhotoViewer photoViewer35 = this.b;
                            xa7 xa7Var14 = (xa7) photoViewer35.X6.get(photoViewer35.P4);
                            this.b.m5 = true;
                            final byte b3 = true ? (byte) 1 : (byte) 0;
                            bm.g3(new Runnable(this) { // from class: pj8
                                public final /* synthetic */ tj8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    tj8 tj8Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            t7 t7Var = tj8Var.b.p0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = tj8Var.b;
                                            photoViewer36.p0.u(19);
                                            photoViewer36.p0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = tj8Var.b;
                                            photoViewer37.p0.S(19);
                                            photoViewer37.p0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.F2();
                            ij7.s1(this.b.U).l4.M(xa7Var14, new bj8(this.b, (byte) 6));
                            return;
                        }
                        if (i == 20) {
                            this.b.m5 = false;
                            final byte b4 = 2;
                            bm.g3(new Runnable(this) { // from class: pj8
                                public final /* synthetic */ tj8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b4;
                                    tj8 tj8Var = this.b;
                                    switch (b42) {
                                        case 0:
                                            t7 t7Var = tj8Var.b.p0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = tj8Var.b;
                                            photoViewer36.p0.u(19);
                                            photoViewer36.p0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = tj8Var.b;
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
                            npc npcVar = this.b.l7;
                            if (npcVar != null) {
                                npcVar.d();
                                return;
                            }
                            return;
                        }
                        if (i != 22) {
                            if (i == 23) {
                                PhotoViewer photoViewer36 = this.b;
                                qt5 qt5Var8 = photoViewer36.Y4;
                                TLRPC.Photo photo2 = ((qt5Var8 == null || (photo = qt5Var8.l) == null) && ((qt5Var = photoViewer36.Z4) == null || (photo = qt5Var.l) == null)) ? null : photo;
                                if (photo2 != null) {
                                    dk.G(photoViewer36.U, photoViewer36.y5, new s83(), photoViewer36.E, photo2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        PhotoViewer photoViewer37 = this.b;
                        boolean z14 = !photoViewer37.Z2;
                        photoViewer37.Z2 = z14;
                        mpc.m0(photoViewer37.S4, z14);
                        PhotoViewer photoViewer38 = this.b;
                        mpc mpcVar = photoViewer38.G2;
                        if (mpcVar != null) {
                            mpcVar.r0(photoViewer38.Z2);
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
                    TLRPC.PhotoSize v = uf4.v(800, photo3.sizes);
                    TLRPC.PhotoSize v2 = uf4.v(90, photo3.sizes);
                    wkc h = wkc.h(this.b.U);
                    PhotoViewer photoViewer42 = this.b;
                    if (photoViewer42.y5 == h.n) {
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = photo3.id;
                        tL_inputPhoto.access_hash = photo3.access_hash;
                        tL_inputPhoto.file_reference = photo3.file_reference;
                        ConnectionsManager.getInstance(this.b.U).sendRequest(tL_photos_updateProfilePhoto, new uc5(this, h, photo3, (byte) 29));
                        TLRPC.User X1 = ij7.s1(this.b.U).X1(Long.valueOf(h.n));
                        if (X1 != null) {
                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                            userProfilePhoto.photo_id = photo3.id;
                            userProfilePhoto.dc_id = photo3.dc_id;
                            userProfilePhoto.photo_small = v2.location;
                            userProfilePhoto.photo_big = v.location;
                            h.v(X1);
                            h.u(true);
                            ov7.f(this.b.U).k(ov7.l0, new Object[0]);
                        }
                    } else {
                        TLRPC.Chat M04 = ij7.s1(photoViewer42.U).M0(Long.valueOf(-this.b.y5));
                        if (M04 == null) {
                            return;
                        }
                        TLRPC.TL_inputChatPhoto tL_inputChatPhoto = new TLRPC.TL_inputChatPhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto2 = new TLRPC.TL_inputPhoto();
                        tL_inputChatPhoto.id = tL_inputPhoto2;
                        tL_inputPhoto2.id = photo3.id;
                        tL_inputPhoto2.access_hash = photo3.access_hash;
                        tL_inputPhoto2.file_reference = photo3.file_reference;
                        ij7.s1(this.b.U).z(-this.b.y5, tL_inputChatPhoto, null, null, null, 0.0d, null, null, null, null);
                        TLRPC.ChatPhoto chatPhoto = M04.photo;
                        chatPhoto.dc_id = photo3.dc_id;
                        chatPhoto.photo_small = v2.location;
                        chatPhoto.photo_big = v.location;
                        ov7.f(this.b.U).k(2, 2);
                    }
                    this.b.h7 = qt5.i(v, photo3);
                    PhotoViewer photoViewer43 = this.b;
                    photoViewer43.e7.remove(photoViewer43.O4);
                    this.b.e7.add(0, photo3);
                    PhotoViewer photoViewer44 = this.b;
                    qt5 qt5Var9 = (qt5) photoViewer44.Z6.get(photoViewer44.O4);
                    PhotoViewer photoViewer45 = this.b;
                    photoViewer45.Z6.remove(photoViewer45.O4);
                    this.b.Z6.add(0, qt5Var9);
                    PhotoViewer photoViewer46 = this.b;
                    qt5 qt5Var10 = (qt5) photoViewer46.a7.get(photoViewer46.O4);
                    PhotoViewer photoViewer47 = this.b;
                    photoViewer47.a7.remove(photoViewer47.O4);
                    this.b.a7.add(0, qt5Var10);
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
                    qi7 U0 = ij7.s1(this.b.U).U0(this.b.y5);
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
                    photoViewer52.K1(0);
                    dk5 dk5Var = this.b.m1;
                    dk5Var.d.clear();
                    dk5Var.e.clear();
                    dk5Var.c.clear();
                    this.b.m1.b();
                    PhotoViewer photoViewer53 = this.b;
                    photoViewer53.o1.m(photoViewer53.y5, photoViewer53.Z4 == photoViewer53.Y4 ? null : 1, 22);
                    bm.g3(new Runnable(this) { // from class: pj8
                        public final /* synthetic */ tj8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b42 = b;
                            tj8 tj8Var = this.b;
                            switch (b42) {
                                case 0:
                                    t7 t7Var = tj8Var.b.p0;
                                    if (t7Var != null) {
                                        t7Var.u(14);
                                        break;
                                    }
                                    break;
                                case 1:
                                    PhotoViewer photoViewer362 = tj8Var.b;
                                    photoViewer362.p0.u(19);
                                    photoViewer362.p0.S(20);
                                    break;
                                default:
                                    PhotoViewer photoViewer372 = tj8Var.b;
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
                xa7 xa7Var15 = photoViewer54.S4;
                if (xa7Var15 != null && !xa7Var15.r1) {
                    long A03 = xa7Var15.A0();
                    if (ri3.y(A03)) {
                        z = bf2.T(ij7.s1(this.b.U).M0(Long.valueOf(-A03)));
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(this.b.E);
                        c0 = this.b.d.c0();
                        if (c0 == null) {
                            alertDialog$Builder3.k(fi6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                            alertDialog$Builder3.f(c0);
                        } else {
                            PhotoViewer photoViewer55 = this.b;
                            if (photoViewer55.s4 || (!((qt5Var2 = photoViewer55.Z4) == null || qt5Var2 == photoViewer55.Y4) || ((xa7Var2 = photoViewer55.S4) != null && xa7Var2.J4()))) {
                                alertDialog$Builder3.k(fi6.M0(2131754068, "AreYouSureDeleteVideoTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(fi6.Y(2131754069, "AreYouSureDeleteVideoEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(fi6.Y(2131754070, "AreYouSureDeleteVideo", new Object[0]));
                                }
                            } else {
                                xa7 xa7Var16 = this.b.S4;
                                if (xa7Var16 == null || !xa7Var16.s3()) {
                                    alertDialog$Builder3.k(fi6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(fi6.Y(2131754080, "AreYouSureDeletePhotoEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(fi6.Y(2131754081, "AreYouSureDeletePhoto", new Object[0]));
                                    }
                                } else {
                                    alertDialog$Builder3.k(fi6.M0(2131754082, "AreYouSureDeleteGIFTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(fi6.Y(2131754083, "AreYouSureDeleteGIFEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(fi6.Y(2131754084, "AreYouSureDeleteGIF", new Object[0]));
                                    }
                                }
                            }
                        }
                        boolean[] zArr = new boolean[1];
                        xa7Var3 = this.b.S4;
                        if (xa7Var3 != null && !xa7Var3.r1) {
                            A0 = xa7Var3.A0();
                            if (!ri3.B(A0)) {
                                boolean D = ri3.D(A0);
                                int i10 = this.b.U;
                                if (D) {
                                    user = ij7.s1(i10).X1(Long.valueOf(A0));
                                    M0 = null;
                                } else {
                                    M0 = ij7.s1(i10).M0(Long.valueOf(-A0));
                                    user = null;
                                }
                                if (user != null || !bf2.T(M0)) {
                                    int currentTime = ConnectionsManager.getInstance(this.b.U).getCurrentTime();
                                    int i11 = this.b.U;
                                    int i12 = user != null ? ij7.s1(i11).W2 : ij7.s1(i11).V2;
                                    if ((user != null && user.id != wkc.h(this.b.U).e()) || M0 != null) {
                                        boolean z15 = user != null && ij7.s1(this.b.U).X2;
                                        xa7 xa7Var17 = this.b.S4;
                                        TLRPC.MessageAction messageAction = xa7Var17.k.action;
                                        if ((messageAction == null || (messageAction instanceof TLRPC.TL_messageActionEmpty)) && ((xa7Var17.P3() || z15 || bf2.N(M0)) && currentTime - this.b.S4.k.date <= i12)) {
                                            FrameLayout frameLayout = new FrameLayout(this.b.E);
                                            dj2 dj2Var = new dj2(1, this.a, this.b.E);
                                            dj2Var.setBackgroundDrawable(vxb.K0(false));
                                            if (M0 != null) {
                                                i3 = 0;
                                                vdVar = null;
                                                dj2Var.e(fi6.M0(2131751499, "DeleteForAll"), "", false, false, false);
                                                str2 = "Cancel";
                                                i2 = 2131752564;
                                            } else {
                                                vdVar = null;
                                                str2 = "Cancel";
                                                i3 = 0;
                                                i2 = 2131752564;
                                                dj2Var.e(fi6.Y(2131751498, "DeleteForUser", klc.j(user)), "", false, false, false);
                                            }
                                            dj2Var.setPadding(fi6.a0 ? bm.M(16.0f) : bm.M(8.0f), i3, fi6.a0 ? bm.M(8.0f) : bm.M(16.0f), i3);
                                            frameLayout.addView(dj2Var, x2f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                            dj2Var.setOnClickListener(new xe(zArr, (byte) 12));
                                            alertDialog$Builder3.n(frameLayout);
                                            alertDialog$Builder3.a.H = (byte) 9;
                                            alertDialog$Builder3.j(fi6.M0(2131751557, "Delete"), new me8(this, zArr, (byte) 7));
                                            alertDialog$Builder3.g(fi6.M0(i2, str2), vdVar);
                                            de deVar3 = alertDialog$Builder3.a;
                                            this.b.b2(alertDialog$Builder3);
                                            textView = (TextView) deVar3.d(-1);
                                            if (textView == null) {
                                                xyb.X(textView, vxb.k7, this.b.w2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    str2 = "Cancel";
                                    vdVar = null;
                                    i2 = 2131752564;
                                    alertDialog$Builder3.j(fi6.M0(2131751557, "Delete"), new me8(this, zArr, (byte) 7));
                                    alertDialog$Builder3.g(fi6.M0(i2, str2), vdVar);
                                    de deVar32 = alertDialog$Builder3.a;
                                    this.b.b2(alertDialog$Builder3);
                                    textView = (TextView) deVar32.d(-1);
                                    if (textView == null) {
                                    }
                                }
                            }
                        }
                        i2 = 2131752564;
                        str2 = "Cancel";
                        vdVar = null;
                        alertDialog$Builder3.j(fi6.M0(2131751557, "Delete"), new me8(this, zArr, (byte) 7));
                        alertDialog$Builder3.g(fi6.M0(i2, str2), vdVar);
                        de deVar322 = alertDialog$Builder3.a;
                        this.b.b2(alertDialog$Builder3);
                        textView = (TextView) deVar322.d(-1);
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
                xa7Var3 = this.b.S4;
                if (xa7Var3 != null) {
                    A0 = xa7Var3.A0();
                    if (!ri3.B(A0)) {
                    }
                }
                i2 = 2131752564;
                str2 = "Cancel";
                vdVar = null;
                alertDialog$Builder32.j(fi6.M0(2131751557, "Delete"), new me8(this, zArr2, (byte) 7));
                alertDialog$Builder32.g(fi6.M0(i2, str2), vdVar);
                de deVar3222 = alertDialog$Builder32.a;
                this.b.b2(alertDialog$Builder32);
                textView = (TextView) deVar3222.d(-1);
                if (textView == null) {
                }
            }
        }
    }
}
