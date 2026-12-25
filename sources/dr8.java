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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dr8 extends d6 {
    public final /* synthetic */ z6c a;
    public final /* synthetic */ PhotoViewer b;

    public dr8(PhotoViewer photoViewer, z6c z6cVar) {
        this.b = photoViewer;
        this.a = z6cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006d A[RETURN] */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        PhotoViewer photoViewer = this.b;
        if (photoViewer.V4 == null && photoViewer.d5 == null) {
            if (photoViewer.c5 != null) {
                mk4.I(photoViewer.X);
                tz5 tz5Var = photoViewer.c5;
                File M = mk4.M(tz5Var == null ? null : tz5Var.f, PhotoViewer.o0(tz5Var), photoViewer.B5 != 0 || photoViewer.D5, true);
                File file = new File(mk4.B(4), M.getName());
                mk4.I(photoViewer.X);
                tz5 tz5Var2 = photoViewer.c5;
                File M2 = mk4.M(tz5Var2 != null ? tz5Var2.f : null, PhotoViewer.o0(tz5Var2), false, true);
                if (!M.exists() && !file.exists() && !M2.exists()) {
                    return false;
                }
            } else if (photoViewer.m7 == null) {
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x03da, code lost:
    
        if (bs1.t(r0) != false) goto L197;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:340:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0661  */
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
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r2v182 */
    /* JADX WARN: Type inference failed for: r2v183 */
    /* JADX WARN: Type inference failed for: r2v189 */
    /* JADX WARN: Type inference failed for: r2v72, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v116, types: [org.telegram.ui.PhotoViewer] */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v64, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v70 */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        qh7 qh7Var;
        TLObject tLObject;
        tz5 tz5Var;
        TLRPC.Photo photo;
        String str;
        ju1 ju1Var;
        View findViewWithTag;
        boolean z;
        String c0;
        tz5 tz5Var2;
        qh7 qh7Var2;
        qh7 qh7Var3;
        int i2;
        String str2;
        we weVar;
        TextView textView;
        long D0;
        TLRPC.Chat O0;
        TLRPC.User user;
        ct8 ct8Var;
        boolean z2;
        ArrayList arrayList;
        lh7 a7;
        ?? r0;
        qh7 qh7Var4;
        TLRPC.Message message;
        String str3;
        String str4;
        lh7 lh7Var;
        File file;
        ?? r13;
        boolean a;
        ?? r2;
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (i == -1) {
            fs8 fs8Var = this.b.P1;
            if (fs8Var == null || !fs8Var.k0()) {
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
            if (photoViewer2.m7 != null && !photoViewer2.o2) {
                return;
            }
            if ((Build.VERSION.SDK_INT <= 28 || e41.b) && photoViewer2.H.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.b.H.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            final ArrayList arrayList2 = new ArrayList(1);
            PhotoViewer photoViewer3 = this.b;
            wx1 wx1Var = photoViewer3.n4;
            if (wx1Var != null) {
                str4 = "ThisPhoto";
                lh7Var = wx1Var.a7(photoViewer3.V4.g1());
            } else {
                str4 = "ThisPhoto";
                lh7Var = null;
            }
            if (lh7Var != null) {
                arrayList2.addAll(lh7Var.d);
            } else {
                arrayList2.add(this.b.V4);
            }
            if (arrayList2.size() > 1) {
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    qh7 qh7Var5 = (qh7) arrayList2.get(i3);
                    if (qh7Var5.P3()) {
                        z6 = true;
                    } else if (qh7Var5.T4()) {
                        z4 = true;
                    } else {
                        z5 = true;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.H, this.a);
                alertDialog$Builder.k(uo6.M0(2131745503, "SaveGroupMedia"));
                alertDialog$Builder.f(uo6.M0(2131745502, "SaveGroupMediaMessage"));
                alertDialog$Builder.a.M = d7c.Yg;
                qh7 qh7Var6 = this.b.V4;
                String M0 = (qh7Var6 == null || !qh7Var6.T4() || this.b.V4.P3()) ? uo6.M0(2131743590, str4) : uo6.M0(2131743591, "ThisMedia");
                final byte b2 = true ? (byte) 1 : (byte) 0;
                alertDialog$Builder.g(M0, new we(this) { // from class: vq8
                    public final /* synthetic */ dr8 b;

                    {
                        this.b = this;
                    }

                    @Override // we
                    public final void y(ef efVar, int i4) {
                        File P;
                        byte b3 = b2;
                        dr8 dr8Var = this.b;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList3 = new ArrayList(1);
                                PhotoViewer photoViewer4 = dr8Var.b;
                                arrayList3.add(photoViewer4.V4);
                                photoViewer4.k2(arrayList3);
                                break;
                            default:
                                PhotoViewer photoViewer5 = dr8Var.b;
                                qh7 qh7Var7 = photoViewer5.V4;
                                if (qh7Var7 != null) {
                                    File file3 = null;
                                    if ((qh7.r1(qh7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && qh7.r1(photoViewer5.V4.k).webpage != null && qh7.r1(photoViewer5.V4.k).webpage.document == null) {
                                        TLObject n0 = photoViewer5.n0(photoViewer5.R4, null);
                                        mk4.I(photoViewer5.X);
                                        P = mk4.M(n0, null, true, true);
                                    } else {
                                        mk4.I(photoViewer5.X);
                                        P = mk4.P(photoViewer5.V4.k, false, true);
                                    }
                                    boolean X4 = qh7.X4(photoViewer5.V4.k);
                                    boolean P3 = photoViewer5.V4.P3();
                                    if (P3) {
                                        TLRPC.Document document = qh7.r1(photoViewer5.V4.k) != null ? qh7.r1(photoViewer5.V4.k).document : null;
                                        if (document != null) {
                                            mk4.I(photoViewer5.X);
                                            File M = mk4.M(document, null, false, true);
                                            if (M == null || !M.exists()) {
                                                mk4.I(photoViewer5.X);
                                                file3 = mk4.M(document, null, true, true);
                                            } else {
                                                file3 = M;
                                            }
                                        }
                                    }
                                    if (!P3) {
                                        if (P != null && P.exists()) {
                                            MediaController.b0(P.toString(), photoViewer5.H, X4 ? 1 : 0, null, null, new yq8(dr8Var, X4, (byte) 0));
                                            break;
                                        } else {
                                            photoViewer5.e2();
                                            break;
                                        }
                                    } else if (P != null && P.exists() && file3 != null && file3.exists()) {
                                        MediaController.a0(P.toString(), file3.toString(), photoViewer5.H, new uq8(dr8Var, (byte) 1));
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
                String G = (z4 || z6) ? uo6.G(arrayList2.size(), "AllNMedia", new Object[0]) : uo6.G(arrayList2.size(), "AllNPhotos", new Object[0]);
                final boolean z7 = z4;
                final boolean z8 = z5;
                final boolean z9 = z6;
                alertDialog$Builder.j(G, new we() { // from class: ar8
                    /* JADX WARN: Type inference failed for: r1v0, types: [wq8] */
                    @Override // we
                    public final void y(ef efVar, int i4) {
                        File P;
                        final dr8 dr8Var = dr8.this;
                        PhotoViewer photoViewer4 = dr8Var.b;
                        final byte b3 = 1;
                        final int[] iArr = new int[1];
                        final int[] iArr2 = new int[1];
                        final boolean z10 = z7;
                        final boolean z11 = z8;
                        final boolean z12 = z9;
                        final ?? r1 = new Runnable() { // from class: wq8
                            @Override // java.lang.Runnable
                            public final void run() {
                                int[] iArr3 = iArr2;
                                int i5 = iArr3[0] + 1;
                                iArr3[0] = i5;
                                int i6 = iArr[0];
                                if (i5 == i6) {
                                    ys8 ys8Var = dr8.this.b.i0;
                                    boolean z13 = z10;
                                    int i7 = (z11 ? 1 : 0) + (z13 ? 1 : 0);
                                    boolean z14 = z12;
                                    new b61(ys8Var, null).m(i7 + (z14 ? 1 : 0) > 1 ? a61.w : z14 ? i6 > 1 ? a61.s : a61.r : z13 ? i6 > 1 ? a61.n : a61.h : i6 > 1 ? a61.f : a61.e, i6, -115203550, -1, null).j();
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
                            qh7 qh7Var7 = (qh7) arrayList3.get(i5);
                            if (qh7Var7 != null) {
                                File file3 = null;
                                if ((qh7.r1(qh7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && qh7.r1(qh7Var7.k).webpage != null && qh7.r1(qh7Var7.k).webpage.document == null) {
                                    mk4.I(photoViewer4.X);
                                    P = mk4.M(photoViewer4.n0(photoViewer4.R4, null), null, true, true);
                                } else {
                                    mk4.I(photoViewer4.X);
                                    P = mk4.P(qh7Var7.k, false, true);
                                }
                                boolean X4 = qh7.X4(qh7Var7.k);
                                boolean P3 = qh7Var7.P3();
                                if (P3) {
                                    TLRPC.Document document = qh7.r1(qh7Var7.k) != null ? qh7.r1(qh7Var7.k).document : null;
                                    if (document != null) {
                                        mk4.I(photoViewer4.X);
                                        File M = mk4.M(document, null, false, true);
                                        if (M == null || !M.exists()) {
                                            mk4.I(photoViewer4.X);
                                            file3 = mk4.M(document, null, true, true);
                                        } else {
                                            file3 = M;
                                        }
                                    }
                                }
                                if (P3 && P != null && P.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    if (file3 == null || !file3.exists()) {
                                        MediaController.b0(P.toString(), photoViewer4.H, 0, null, null, new cxc() { // from class: xq8
                                            @Override // cxc
                                            public final void a(Object obj) {
                                                byte b5 = b3;
                                                wq8 wq8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        cn.g3(wq8Var);
                                                        break;
                                                    case 1:
                                                        cn.g3(wq8Var);
                                                        break;
                                                    default:
                                                        cn.g3(wq8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        MediaController.a0(P.toString(), file3.toString(), photoViewer4.H, new cxc() { // from class: xq8
                                            @Override // cxc
                                            public final void a(Object obj) {
                                                byte b5 = b4;
                                                wq8 wq8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        cn.g3(wq8Var);
                                                        break;
                                                    case 1:
                                                        cn.g3(wq8Var);
                                                        break;
                                                    default:
                                                        cn.g3(wq8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                } else if (!P3 && P != null && P.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    final byte b5 = 2;
                                    MediaController.b0(P.toString(), photoViewer4.H, X4 ? 1 : 0, null, null, new cxc() { // from class: xq8
                                        @Override // cxc
                                        public final void a(Object obj) {
                                            byte b52 = b5;
                                            wq8 wq8Var = r1;
                                            switch (b52) {
                                                case 0:
                                                    cn.g3(wq8Var);
                                                    break;
                                                case 1:
                                                    cn.g3(wq8Var);
                                                    break;
                                                default:
                                                    cn.g3(wq8Var);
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
                alertDialog$Builder.h(uo6.M0(2131752532, "Cancel"), new qe8((byte) 11));
                ef efVar = alertDialog$Builder.a;
                efVar.k(this.b.z0(d7c.dh));
                efVar.show();
                View d = efVar.d(-3);
                if (d instanceof TextView) {
                    int i4 = d7c.k7;
                    f8c.X((TextView) d, i4, this.b.z2);
                    d.setBackground(d7c.H0(cn.M(3.0f), this.b.z0(i4)));
                    ViewGroup viewGroup = efVar.x0;
                    if ((viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getOrientation() == 1) {
                        d.bringToFront();
                    }
                }
                efVar.p(this.b.z0(d7c.Qg));
                return;
            }
            PhotoViewer photoViewer4 = this.b;
            qh7 qh7Var7 = photoViewer4.V4;
            if (qh7Var7 == null) {
                tz5 tz5Var3 = photoViewer4.c5;
                if (tz5Var3 != null) {
                    String o0 = PhotoViewer.o0(tz5Var3);
                    mk4.I(this.b.X);
                    PhotoViewer photoViewer5 = this.b;
                    tz5 tz5Var4 = photoViewer5.c5;
                    File M = mk4.M(tz5Var4 == null ? null : tz5Var4.f, o0, photoViewer5.B5 != 0 || photoViewer5.D5, true);
                    if (M != null && !M.exists()) {
                        mk4.I(this.b.X);
                        tz5 tz5Var5 = this.b.c5;
                        M = mk4.M(tz5Var5 == null ? null : tz5Var5.f, o0, false, true);
                    }
                    if (o0 != null) {
                        o0 = o0.toLowerCase();
                    }
                    r13 = o0 != null && (o0.equals("webm") || o0.equals("mp4") || o0.equals("gif"));
                    file = M;
                } else {
                    zs8 zs8Var = photoViewer4.m7;
                    if (zs8Var != null) {
                        file = zs8Var.b(photoViewer4.R4);
                        PhotoViewer photoViewer6 = this.b;
                        a = photoViewer6.m7.a(photoViewer6.R4);
                    } else {
                        file = null;
                        r13 = 0;
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(mk4.B(4), file.getName());
                }
                qh7 qh7Var8 = this.b.V4;
                r2 = qh7Var8 == null && qh7Var8.P3();
                if (r2 != false) {
                    TLRPC.Document document = qh7.r1(this.b.V4.k) != null ? qh7.r1(this.b.V4.k).document : null;
                    if (document != null) {
                        mk4.I(this.b.X);
                        file2 = mk4.N(document, false);
                        if (file2 == null || !file2.exists()) {
                            mk4.I(this.b.X);
                            file2 = mk4.N(document, true);
                        }
                    }
                }
                if (r2 == true) {
                    if (file == null || !file.exists()) {
                        this.b.e2();
                        return;
                    } else {
                        MediaController.b0(file.toString(), this.b.H, r13, null, null, new yq8(this, r13, true ? (byte) 1 : (byte) 0));
                        return;
                    }
                }
                if (file == null || !file.exists() || file2 == null || !file2.exists()) {
                    this.b.e2();
                    return;
                } else {
                    MediaController.a0(file.toString(), file2.toString(), this.b.H, new uq8(this, b));
                    return;
                }
            }
            if ((qh7.r1(qh7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && qh7.r1(this.b.V4.k).webpage != null && qh7.r1(this.b.V4.k).webpage.document == null) {
                PhotoViewer photoViewer7 = this.b;
                TLObject n0 = photoViewer7.n0(photoViewer7.R4, null);
                mk4.I(this.b.X);
                file = mk4.N(n0, true);
                if (!file.exists()) {
                    file = new File(mk4.B(4), file.getName());
                }
            } else {
                mk4.I(this.b.X);
                file = mk4.O(this.b.V4.k);
            }
            a = this.b.V4.T4();
            r13 = a;
            if (file != null) {
                file = new File(mk4.B(4), file.getName());
            }
            qh7 qh7Var82 = this.b.V4;
            if (qh7Var82 == null) {
            }
            if (r2 != false) {
            }
            if (r2 == true) {
            }
        } else {
            if (i == 24) {
                zl2 Q = zl2.Q();
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                Q.a0(photoViewer8.k0());
                this.b.K0.performClick();
                return;
            }
            if (i == 3) {
                PhotoViewer photoViewer9 = this.b;
                if (photoViewer9.G5 != 0) {
                    photoViewer9.u4 = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", this.b.G5);
                    qz6 qz6Var = new qz6(bundle, null);
                    PhotoViewer photoViewer10 = this.b;
                    wx1 wx1Var2 = photoViewer10.n4;
                    if (wx1Var2 != null) {
                        qz6Var.c = wx1Var2.x8;
                    }
                    photoViewer10.C(false, false);
                    Activity activity = this.b.H;
                    if (activity instanceof LaunchActivity) {
                        ((LaunchActivity) activity).v0(qz6Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 5 || i == 21 || i == 127) {
                if (this.b.V4 != null) {
                    Bundle bundle2 = new Bundle();
                    PhotoViewer photoViewer11 = this.b;
                    long j = photoViewer11.G5;
                    qh7 qh7Var9 = photoViewer11.V4;
                    if (qh7Var9 != null) {
                        j = qh7Var9.D0();
                    }
                    if (im3.B(j)) {
                        bundle2.putInt("enc_id", im3.h(j));
                    } else if (im3.D(j)) {
                        bundle2.putLong("user_id", j);
                    } else {
                        TLRPC.Chat O02 = cq7.w1(this.b.X).O0(Long.valueOf(-j));
                        if (O02 != null && O02.migrated_to != null) {
                            bundle2.putLong("migrated_to", j);
                            j = -O02.migrated_to.channel_id;
                        }
                        bundle2.putLong("chat_id", -j);
                    }
                    bundle2.putInt("message_id", this.b.V4.i1());
                    if (i == 21) {
                        bundle2.putInt("reply_to", this.b.V4.i1());
                    }
                    if (i == 127) {
                        bundle2.putInt("edit_message", this.b.V4.i1());
                    }
                    v28.f(this.b.X).k(v28.s, new Object[0]);
                    Activity activity2 = this.b.H;
                    if (activity2 instanceof LaunchActivity) {
                        ?? r02 = (LaunchActivity) activity2;
                        boolean z10 = r02.S() > 1 || cn.S1();
                        wx1 wx1Var3 = new wx1(bundle2);
                        ct8 ct8Var2 = this.b.d;
                        if (ct8Var2 != null) {
                            ct8Var2.Y(wx1Var3);
                        }
                        r02.v0(wx1Var3, z10, true);
                    }
                    this.b.C(false, false);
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
                if (photoViewer13.o4 == null || photoViewer13.d == null || (qh7Var4 = photoViewer13.V4) == null || (message = qh7Var4.k) == null) {
                    return;
                }
                if (!TextUtils.isEmpty(message.attachPath)) {
                    str3 = this.b.V4.k.attachPath;
                    if (!TextUtils.isEmpty(str3)) {
                    }
                }
                str3 = null;
                if (TextUtils.isEmpty(str3)) {
                    mk4.I(this.b.X);
                    File Q2 = mk4.Q(this.b.V4.k);
                    if (Q2 != null && Q2.exists()) {
                        str3 = Q2.getAbsolutePath();
                    }
                }
                String str5 = str3;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                wx1 wx1Var4 = this.b.n4;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new l17(0, str5, 0, false, 0, 0));
                this.b.p1(arrayList3, 0, 11, false, new br8(), wx1Var4);
                this.b.V(null, null, false, null);
                this.b.v1();
                n13.e().T = null;
                return;
            }
            if (i == 4) {
                PhotoViewer photoViewer14 = this.b;
                qh7 qh7Var10 = photoViewer14.V4;
                if (qh7Var10 == null || !(photoViewer14.H instanceof LaunchActivity)) {
                    return;
                }
                if (!qh7Var10.r1) {
                    long D02 = qh7Var10.D0();
                    if (im3.y(D02)) {
                        z2 = fh2.V(cq7.w1(this.b.X).O0(Long.valueOf(-D02)));
                        PhotoViewer photoViewer15 = this.b;
                        ((LaunchActivity) photoViewer15.H).P0(photoViewer15.V4.K1);
                        arrayList = new ArrayList(1);
                        PhotoViewer photoViewer16 = this.b;
                        wx1 wx1Var5 = photoViewer16.n4;
                        a7 = wx1Var5 != null ? wx1Var5.a7(photoViewer16.V4.g1()) : null;
                        if (a7 == null) {
                            arrayList.addAll(a7.d);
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
                            eq3 eq3Var = new eq3(bundle3);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(this.b.V4);
                            PhotoViewer photoViewer17 = this.b;
                            eq3Var.H2 = new jk8(this, arrayList4, photoViewer17.n4, (byte) 2);
                            ((LaunchActivity) photoViewer17.H).v0(eq3Var, false, true);
                            this.b.C(false, false);
                            return;
                        }
                        for (int i5 = 0; i5 < arrayList.size(); i5++) {
                            if (!((qh7) arrayList.get(i5)).c4() || ((qh7) arrayList.get(i5)).T4()) {
                                r0 = false;
                                break;
                            }
                        }
                        r0 = true;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this.b.H, this.a);
                        alertDialog$Builder2.k(uo6.M0(2131750503, "ForwardGroupMedia"));
                        alertDialog$Builder2.f(uo6.M0(2131750502, "ForwardGroupMediaMessage"));
                        alertDialog$Builder2.a.M = d7c.Yg;
                        final byte b3 = 0;
                        alertDialog$Builder2.g(r0 != false ? uo6.M0(2131743590, "ThisPhoto") : uo6.M0(2131743591, "ThisMedia"), new we(this) { // from class: vq8
                            public final /* synthetic */ dr8 b;

                            {
                                this.b = this;
                            }

                            @Override // we
                            public final void y(ef efVar2, int i42) {
                                File P;
                                byte b32 = b3;
                                dr8 dr8Var = this.b;
                                switch (b32) {
                                    case 0:
                                        ArrayList arrayList32 = new ArrayList(1);
                                        PhotoViewer photoViewer42 = dr8Var.b;
                                        arrayList32.add(photoViewer42.V4);
                                        photoViewer42.k2(arrayList32);
                                        break;
                                    default:
                                        PhotoViewer photoViewer52 = dr8Var.b;
                                        qh7 qh7Var72 = photoViewer52.V4;
                                        if (qh7Var72 != null) {
                                            File file3 = null;
                                            if ((qh7.r1(qh7Var72.k) instanceof TLRPC.TL_messageMediaWebPage) && qh7.r1(photoViewer52.V4.k).webpage != null && qh7.r1(photoViewer52.V4.k).webpage.document == null) {
                                                TLObject n02 = photoViewer52.n0(photoViewer52.R4, null);
                                                mk4.I(photoViewer52.X);
                                                P = mk4.M(n02, null, true, true);
                                            } else {
                                                mk4.I(photoViewer52.X);
                                                P = mk4.P(photoViewer52.V4.k, false, true);
                                            }
                                            boolean X4 = qh7.X4(photoViewer52.V4.k);
                                            boolean P3 = photoViewer52.V4.P3();
                                            if (P3) {
                                                TLRPC.Document document2 = qh7.r1(photoViewer52.V4.k) != null ? qh7.r1(photoViewer52.V4.k).document : null;
                                                if (document2 != null) {
                                                    mk4.I(photoViewer52.X);
                                                    File M2 = mk4.M(document2, null, false, true);
                                                    if (M2 == null || !M2.exists()) {
                                                        mk4.I(photoViewer52.X);
                                                        file3 = mk4.M(document2, null, true, true);
                                                    } else {
                                                        file3 = M2;
                                                    }
                                                }
                                            }
                                            if (!P3) {
                                                if (P != null && P.exists()) {
                                                    MediaController.b0(P.toString(), photoViewer52.H, X4 ? 1 : 0, null, null, new yq8(dr8Var, X4, (byte) 0));
                                                    break;
                                                } else {
                                                    photoViewer52.e2();
                                                    break;
                                                }
                                            } else if (P != null && P.exists() && file3 != null && file3.exists()) {
                                                MediaController.a0(P.toString(), file3.toString(), photoViewer52.H, new uq8(dr8Var, (byte) 1));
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
                        alertDialog$Builder2.j(r0 != false ? uo6.G(arrayList.size(), "AllNPhotos", new Object[0]) : uo6.G(arrayList.size(), "AllNMedia", new Object[0]), new nk8(this, arrayList, (byte) 8));
                        alertDialog$Builder2.h(uo6.M0(2131752532, "Cancel"), new qe8((byte) 12));
                        ef efVar2 = alertDialog$Builder2.a;
                        efVar2.k(this.b.z0(d7c.dh));
                        efVar2.show();
                        View d2 = efVar2.d(-3);
                        if (d2 instanceof TextView) {
                            int i6 = d7c.k7;
                            f8c.X((TextView) d2, i6, this.b.z2);
                            d2.setBackground(d7c.H0(cn.M(3.0f), this.b.z0(i6)));
                            ViewGroup viewGroup2 = efVar2.x0;
                            if ((viewGroup2 instanceof LinearLayout) && ((LinearLayout) viewGroup2).getOrientation() == 1) {
                                d2.bringToFront();
                            }
                        }
                        efVar2.p(this.b.z0(d7c.Qg));
                        return;
                    }
                }
                z2 = false;
                PhotoViewer photoViewer152 = this.b;
                ((LaunchActivity) photoViewer152.H).P0(photoViewer152.V4.K1);
                arrayList = new ArrayList(1);
                PhotoViewer photoViewer162 = this.b;
                wx1 wx1Var52 = photoViewer162.n4;
                if (wx1Var52 != null) {
                }
                if (a7 == null) {
                }
                if (!z2) {
                }
                if (arrayList.size() > 1) {
                }
            } else {
                if (i == 18) {
                    PhotoViewer photoViewer18 = this.b;
                    Drawable[] drawableArr2 = PhotoViewer.i9;
                    photoViewer18.j1();
                    return;
                }
                if (i == 26) {
                    PhotoViewer photoViewer19 = this.b;
                    if (photoViewer19.H == null || (ct8Var = photoViewer19.d) == null) {
                        return;
                    }
                    ct8Var.I();
                    this.b.C(true, false);
                    return;
                }
                if (i != 7) {
                    if (i == 9 || i == 16) {
                        PhotoViewer photoViewer20 = this.b;
                        Drawable[] drawableArr3 = PhotoViewer.i9;
                        photoViewer20.f1();
                        return;
                    }
                    if (i == 10) {
                        try {
                            PhotoViewer photoViewer21 = this.b;
                            if (photoViewer21.v4) {
                                k31.u(photoViewer21.H, qh7.r1(photoViewer21.V4.k).webpage.url);
                                this.b.C(false, false);
                                return;
                            }
                            qh7 qh7Var11 = photoViewer21.V4;
                            if (qh7Var11 == null) {
                                zs8 zs8Var2 = photoViewer21.m7;
                                if (zs8Var2 != null) {
                                    boolean x2 = cn.x2(zs8Var2.d(photoViewer21.R4), this.b.H);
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
                            Activity activity3 = photoViewer21.H;
                            z6c z6cVar = this.a;
                            if (!qh7Var11.T4() && !this.b.V4.c4() && !this.b.V4.E4()) {
                                z3 = false;
                            }
                            boolean v2 = cn.v2(qh7Var11, activity3, z6cVar, z3);
                            PhotoViewer photoViewer23 = this.b;
                            if (v2) {
                                photoViewer23.C(false, false);
                                return;
                            } else {
                                photoViewer23.e2();
                                return;
                            }
                        } catch (Exception e) {
                            rk4.f(e);
                            return;
                        }
                    }
                    if (i == 11 || i == 13) {
                        PhotoViewer photoViewer24 = this.b;
                        if (photoViewer24.H == null || (qh7Var = photoViewer24.V4) == null) {
                            return;
                        }
                        boolean z11 = qh7.r1(qh7Var.k) instanceof TLRPC.TL_messageMediaPhoto;
                        qh7 qh7Var12 = this.b.V4;
                        if (z11) {
                            tLObject = qh7.r1(qh7Var12.k).photo;
                        } else if (!(qh7.r1(qh7Var12.k) instanceof TLRPC.TL_messageMediaDocument)) {
                            return;
                        } else {
                            tLObject = qh7.r1(this.b.V4.k).document;
                        }
                        TLObject tLObject2 = tLObject;
                        PhotoViewer photoViewer25 = this.b;
                        PhotoViewer photoViewer26 = this.b;
                        photoViewer25.X3 = new cr8(this, photoViewer26.H, photoViewer26.V4, tLObject2, this.a);
                        this.b.X3.show();
                        return;
                    }
                    byte b4 = 6;
                    if (i == 6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b.s0.b;
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(6)) == null || findViewWithTag.getVisibility() != 0) {
                            return;
                        }
                        PhotoViewer photoViewer27 = this.b;
                        if (!photoViewer27.v4) {
                            photoViewer27.s2();
                            return;
                        }
                        if (photoViewer27.j0.d()) {
                            if (PhotoViewer.p9 != null) {
                                PhotoViewer.p9.M();
                            }
                            this.b.M3 = true;
                            PhotoViewer.p9 = PhotoViewer.o9;
                            PhotoViewer.o9 = null;
                            PhotoViewer photoViewer28 = this.b;
                            photoViewer28.e = false;
                            photoViewer28.f = false;
                            dt8 dt8Var = photoViewer28.f5;
                            if (dt8Var != null) {
                                ImageReceiver imageReceiver = dt8Var.a;
                                if (!imageReceiver.U0) {
                                    imageReceiver.u0(true, true);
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
                    if (i == 8) {
                        PhotoViewer photoViewer30 = this.b;
                        if (photoViewer30.V4 != null) {
                            mk4.I(photoViewer30.X).d(this.b.V4.I0());
                            this.b.x1(false);
                            this.b.m0.setTag(r2);
                            this.b.m0.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (i == 12) {
                        PhotoViewer photoViewer31 = this.b;
                        qh7 qh7Var13 = photoViewer31.V4;
                        if (qh7Var13 != null) {
                            TLRPC.Document I0 = qh7Var13.I0();
                            PhotoViewer photoViewer32 = this.b;
                            wx1 wx1Var6 = photoViewer32.n4;
                            if (wx1Var6 == null || (ju1Var = wx1Var6.e0) == null) {
                                i57.e0(photoViewer32.X).c(I0, (int) (System.currentTimeMillis() / 1000), true);
                            } else {
                                ju1Var.j(I0);
                            }
                            cq7.w1(this.b.X).K4(this.b.V4, I0);
                        } else {
                            zs8 zs8Var3 = photoViewer31.m7;
                            if (zs8Var3 == null) {
                                return;
                            }
                            TLObject d3 = zs8Var3.d(photoViewer31.R4);
                            if (d3 instanceof TLRPC.Document) {
                                TLRPC.Document document2 = (TLRPC.Document) d3;
                                i57.e0(this.b.X).c(document2, (int) (System.currentTimeMillis() / 1000), true);
                                cq7.w1(this.b.X).K4(this.b.m7.g(), document2);
                            }
                        }
                        ys8 ys8Var = this.b.i0;
                        if (ys8Var != null) {
                            b61.a0(ys8Var, this.a).o(a61.H, this.a).j();
                            return;
                        }
                        return;
                    }
                    if (i != 14) {
                        if (i == 15) {
                            mk4.I(this.b.X);
                            tz5 tz5Var6 = this.b.c5;
                            File M2 = mk4.M(tz5Var6 == null ? null : tz5Var6.f, PhotoViewer.o0(tz5Var6), true, true);
                            PhotoViewer photoViewer33 = this.b;
                            boolean z12 = photoViewer33.c5.p == 2;
                            if (z12) {
                                mk4.I(photoViewer33.X);
                                tz5 tz5Var7 = this.b.b5;
                                str = mk4.M(tz5Var7 == null ? null : tz5Var7.f, PhotoViewer.o0(tz5Var7), true, true).getAbsolutePath();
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
                            qh7 qh7Var14 = (qh7) photoViewer35.a7.get(photoViewer35.S4);
                            this.b.p5 = true;
                            final byte b5 = true ? (byte) 1 : (byte) 0;
                            cn.h3(new Runnable(this) { // from class: zq8
                                public final /* synthetic */ dr8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    dr8 dr8Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            t7 t7Var = dr8Var.b.s0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = dr8Var.b;
                                            photoViewer36.s0.u(19);
                                            photoViewer36.s0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = dr8Var.b;
                                            photoViewer37.s0.S(19);
                                            photoViewer37.s0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.G2();
                            cq7.w1(this.b.X).o4.M(qh7Var14, new lq8(this.b, b4));
                            return;
                        }
                        if (i == 20) {
                            this.b.p5 = false;
                            final byte b6 = 2;
                            cn.h3(new Runnable(this) { // from class: zq8
                                public final /* synthetic */ dr8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b62 = b6;
                                    dr8 dr8Var = this.b;
                                    switch (b62) {
                                        case 0:
                                            t7 t7Var = dr8Var.b.s0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = dr8Var.b;
                                            photoViewer36.s0.u(19);
                                            photoViewer36.s0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = dr8Var.b;
                                            photoViewer37.s0.S(19);
                                            photoViewer37.s0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.G2();
                            return;
                        }
                        if (i == 126) {
                            c1d c1dVar = this.b.o7;
                            if (c1dVar != null) {
                                c1dVar.j();
                                return;
                            }
                            return;
                        }
                        if (i != 22) {
                            if (i == 23) {
                                PhotoViewer photoViewer36 = this.b;
                                tz5 tz5Var8 = photoViewer36.b5;
                                TLRPC.Photo photo2 = ((tz5Var8 == null || (photo = tz5Var8.l) == null) && ((tz5Var = photoViewer36.c5) == null || (photo = tz5Var.l) == null)) ? null : photo;
                                if (photo2 != null) {
                                    el.G(photoViewer36.X, photoViewer36.B5, new ab3(), photoViewer36.H, photo2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        PhotoViewer photoViewer37 = this.b;
                        boolean z13 = !photoViewer37.c3;
                        photoViewer37.c3 = z13;
                        a1d.m0(photoViewer37.V4, z13);
                        PhotoViewer photoViewer38 = this.b;
                        a1d a1dVar = photoViewer38.J2;
                        if (a1dVar != null) {
                            a1dVar.r0(photoViewer38.c3);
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
                    TLRPC.PhotoSize w = mk4.w(800, photo3.sizes);
                    TLRPC.PhotoSize w2 = mk4.w(90, photo3.sizes);
                    yuc h = yuc.h(this.b.X);
                    PhotoViewer photoViewer42 = this.b;
                    if (photoViewer42.B5 == h.n) {
                        TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tLMethod_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = photo3.id;
                        tL_inputPhoto.access_hash = photo3.access_hash;
                        tL_inputPhoto.file_reference = photo3.file_reference;
                        ConnectionsManager.getInstance(this.b.X).sendRequest(tLMethod_photos_updateProfilePhoto, new vi5(this, h, photo3, (byte) 29));
                        TLRPC.User b22 = cq7.w1(this.b.X).b2(Long.valueOf(h.n));
                        if (b22 != null) {
                            TLRPC.UserProfilePhoto userProfilePhoto = b22.photo;
                            userProfilePhoto.photo_id = photo3.id;
                            userProfilePhoto.dc_id = photo3.dc_id;
                            userProfilePhoto.photo_small = w2.location;
                            userProfilePhoto.photo_big = w.location;
                            h.v(b22);
                            h.u(true);
                            v28.f(this.b.X).k(v28.l0, new Object[0]);
                        }
                    } else {
                        TLRPC.Chat O03 = cq7.w1(photoViewer42.X).O0(Long.valueOf(-this.b.B5));
                        if (O03 == null) {
                            return;
                        }
                        TLRPC.TL_inputChatPhoto tL_inputChatPhoto = new TLRPC.TL_inputChatPhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto2 = new TLRPC.TL_inputPhoto();
                        tL_inputChatPhoto.id = tL_inputPhoto2;
                        tL_inputPhoto2.id = photo3.id;
                        tL_inputPhoto2.access_hash = photo3.access_hash;
                        tL_inputPhoto2.file_reference = photo3.file_reference;
                        cq7.w1(this.b.X).z(-this.b.B5, tL_inputChatPhoto, null, null, null, 0.0d, null, null, null, null);
                        TLRPC.ChatPhoto chatPhoto = O03.photo;
                        chatPhoto.dc_id = photo3.dc_id;
                        chatPhoto.photo_small = w2.location;
                        chatPhoto.photo_big = w.location;
                        v28.f(this.b.X).k(2, 2);
                    }
                    this.b.k7 = tz5.i(w, photo3);
                    PhotoViewer photoViewer43 = this.b;
                    photoViewer43.h7.remove(photoViewer43.R4);
                    this.b.h7.add(0, photo3);
                    PhotoViewer photoViewer44 = this.b;
                    tz5 tz5Var9 = (tz5) photoViewer44.c7.get(photoViewer44.R4);
                    PhotoViewer photoViewer45 = this.b;
                    photoViewer45.c7.remove(photoViewer45.R4);
                    this.b.c7.add(0, tz5Var9);
                    PhotoViewer photoViewer46 = this.b;
                    tz5 tz5Var10 = (tz5) photoViewer46.d7.get(photoViewer46.R4);
                    PhotoViewer photoViewer47 = this.b;
                    photoViewer47.d7.remove(photoViewer47.R4);
                    this.b.d7.add(0, tz5Var10);
                    PhotoViewer photoViewer48 = this.b;
                    Long l = (Long) photoViewer48.e7.get(photoViewer48.R4);
                    PhotoViewer photoViewer49 = this.b;
                    photoViewer49.e7.remove(photoViewer49.R4);
                    this.b.e7.add(0, l);
                    PhotoViewer photoViewer50 = this.b;
                    TLRPC.Message message2 = (TLRPC.Message) photoViewer50.f7.get(photoViewer50.R4);
                    PhotoViewer photoViewer51 = this.b;
                    photoViewer51.f7.remove(photoViewer51.R4);
                    this.b.f7.add(0, message2);
                    lp7 W0 = cq7.w1(this.b.X).W0(this.b.B5);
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
                    dq5 dq5Var = this.b.p1;
                    dq5Var.d.clear();
                    dq5Var.e.clear();
                    dq5Var.c.clear();
                    this.b.p1.b();
                    PhotoViewer photoViewer53 = this.b;
                    photoViewer53.r1.m(photoViewer53.B5, photoViewer53.c5 == photoViewer53.b5 ? null : 1, 22);
                    final byte b7 = 0;
                    cn.h3(new Runnable(this) { // from class: zq8
                        public final /* synthetic */ dr8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b7;
                            dr8 dr8Var = this.b;
                            switch (b62) {
                                case 0:
                                    t7 t7Var = dr8Var.b.s0;
                                    if (t7Var != null) {
                                        t7Var.u(14);
                                        break;
                                    }
                                    break;
                                case 1:
                                    PhotoViewer photoViewer362 = dr8Var.b;
                                    photoViewer362.s0.u(19);
                                    photoViewer362.s0.S(20);
                                    break;
                                default:
                                    PhotoViewer photoViewer372 = dr8Var.b;
                                    photoViewer372.s0.S(19);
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
                qh7 qh7Var15 = photoViewer54.V4;
                if (qh7Var15 != null && !qh7Var15.r1) {
                    long D03 = qh7Var15.D0();
                    if (im3.y(D03)) {
                        z = fh2.T(cq7.w1(this.b.X).O0(Long.valueOf(-D03)));
                        ?? alertDialog$Builder3 = new AlertDialog$Builder(this.b.H);
                        c0 = this.b.d.c0();
                        if (c0 == null) {
                            alertDialog$Builder3.k(uo6.M0(2131754047, "AreYouSureDeletePhotoTitle"));
                            alertDialog$Builder3.f(c0);
                        } else {
                            PhotoViewer photoViewer55 = this.b;
                            if (photoViewer55.v4 || (!((tz5Var2 = photoViewer55.c5) == null || tz5Var2 == photoViewer55.b5) || ((qh7Var2 = photoViewer55.V4) != null && qh7Var2.T4()))) {
                                alertDialog$Builder3.k(uo6.M0(2131754036, "AreYouSureDeleteVideoTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(uo6.Y(2131754037, "AreYouSureDeleteVideoEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(uo6.Y(2131754038, "AreYouSureDeleteVideo", new Object[0]));
                                }
                            } else {
                                qh7 qh7Var16 = this.b.V4;
                                if (qh7Var16 == null || !qh7Var16.C3()) {
                                    alertDialog$Builder3.k(uo6.M0(2131754047, "AreYouSureDeletePhotoTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(uo6.Y(2131754048, "AreYouSureDeletePhotoEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(uo6.Y(2131754049, "AreYouSureDeletePhoto", new Object[0]));
                                    }
                                } else {
                                    alertDialog$Builder3.k(uo6.M0(2131754050, "AreYouSureDeleteGIFTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(uo6.Y(2131754051, "AreYouSureDeleteGIFEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(uo6.Y(2131754052, "AreYouSureDeleteGIF", new Object[0]));
                                    }
                                }
                            }
                        }
                        boolean[] zArr = new boolean[1];
                        qh7Var3 = this.b.V4;
                        if (qh7Var3 != null && !qh7Var3.r1) {
                            D0 = qh7Var3.D0();
                            if (!im3.B(D0)) {
                                boolean D = im3.D(D0);
                                int i9 = this.b.X;
                                if (D) {
                                    user = cq7.w1(i9).b2(Long.valueOf(D0));
                                    O0 = null;
                                } else {
                                    O0 = cq7.w1(i9).O0(Long.valueOf(-D0));
                                    user = null;
                                }
                                if (user != null || !fh2.T(O0)) {
                                    int currentTime = ConnectionsManager.getInstance(this.b.X).getCurrentTime();
                                    int i10 = this.b.X;
                                    int i11 = user != null ? cq7.w1(i10).Z2 : cq7.w1(i10).Y2;
                                    if ((user != null && user.id != yuc.h(this.b.X).e()) || O0 != null) {
                                        ?? r4 = user != null && cq7.w1(this.b.X).a3;
                                        qh7 qh7Var17 = this.b.V4;
                                        TLRPC.MessageAction messageAction = qh7Var17.k.action;
                                        if ((messageAction == null || (messageAction instanceof TLRPC.TL_messageActionEmpty)) && ((qh7Var17.Z3() || r4 != false || fh2.N(O0)) && currentTime - this.b.V4.k.date <= i11)) {
                                            ?? frameLayout = new FrameLayout(this.b.H);
                                            hl2 hl2Var = new hl2(1, this.a, this.b.H);
                                            hl2Var.setBackgroundDrawable(d7c.L0(false));
                                            if (O0 != null) {
                                                str2 = "Cancel";
                                                weVar = null;
                                                i2 = 2131752532;
                                                hl2Var.e(uo6.M0(2131751463, "DeleteForAll"), "", false, false, false);
                                            } else {
                                                weVar = null;
                                                i2 = 2131752532;
                                                str2 = "Cancel";
                                                hl2Var.e(uo6.Y(2131751462, "DeleteForUser", lvc.j(user)), "", false, false, false);
                                            }
                                            hl2Var.setPadding(uo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, uo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                                            frameLayout.addView(hl2Var, eff.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                            hl2Var.setOnClickListener(new zf(zArr, (byte) 12));
                                            alertDialog$Builder3.n(frameLayout);
                                            alertDialog$Builder3.a.K = (byte) 9;
                                            alertDialog$Builder3.j(uo6.M0(2131751521, "Delete"), new nk8(this, zArr, (byte) 9));
                                            alertDialog$Builder3.g(uo6.M0(i2, str2), weVar);
                                            ef efVar3 = alertDialog$Builder3.a;
                                            this.b.c2(alertDialog$Builder3);
                                            textView = (TextView) efVar3.d(-1);
                                            if (textView == null) {
                                                f8c.X(textView, d7c.k7, this.b.z2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    str2 = "Cancel";
                                    weVar = null;
                                    i2 = 2131752532;
                                    alertDialog$Builder3.j(uo6.M0(2131751521, "Delete"), new nk8(this, zArr, (byte) 9));
                                    alertDialog$Builder3.g(uo6.M0(i2, str2), weVar);
                                    ef efVar32 = alertDialog$Builder3.a;
                                    this.b.c2(alertDialog$Builder3);
                                    textView = (TextView) efVar32.d(-1);
                                    if (textView == null) {
                                    }
                                }
                            }
                        }
                        i2 = 2131752532;
                        str2 = "Cancel";
                        weVar = null;
                        alertDialog$Builder3.j(uo6.M0(2131751521, "Delete"), new nk8(this, zArr, (byte) 9));
                        alertDialog$Builder3.g(uo6.M0(i2, str2), weVar);
                        ef efVar322 = alertDialog$Builder3.a;
                        this.b.c2(alertDialog$Builder3);
                        textView = (TextView) efVar322.d(-1);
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
                qh7Var3 = this.b.V4;
                if (qh7Var3 != null) {
                    D0 = qh7Var3.D0();
                    if (!im3.B(D0)) {
                    }
                }
                i2 = 2131752532;
                str2 = "Cancel";
                weVar = null;
                alertDialog$Builder32.j(uo6.M0(2131751521, "Delete"), new nk8(this, zArr2, (byte) 9));
                alertDialog$Builder32.g(uo6.M0(i2, str2), weVar);
                ef efVar3222 = alertDialog$Builder32.a;
                this.b.c2(alertDialog$Builder32);
                textView = (TextView) efVar3222.d(-1);
                if (textView == null) {
                }
            }
        }
    }
}
