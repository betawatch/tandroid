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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bj8 extends d6 {
    public final /* synthetic */ iwb a;
    public final /* synthetic */ PhotoViewer b;

    public bj8(PhotoViewer photoViewer, iwb iwbVar) {
        this.b = photoViewer;
        this.a = iwbVar;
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
                hf4.H(photoViewer.U);
                ws5 ws5Var = photoViewer.Z4;
                File L = hf4.L(ws5Var == null ? null : ws5Var.f, PhotoViewer.o0(ws5Var), photoViewer.y5 != 0 || photoViewer.A5, true);
                File file = new File(hf4.A(4), L.getName());
                hf4.H(photoViewer.U);
                ws5 ws5Var2 = photoViewer.Z4;
                File L2 = hf4.L(ws5Var2 != null ? ws5Var2.f : null, PhotoViewer.o0(ws5Var2), false, true);
                if (!L.exists() && !file.exists() && !L2.exists()) {
                    return false;
                }
            } else if (photoViewer.j7 == null) {
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x03d5, code lost:
    
        if (nq1.u(r0) != false) goto L196;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:342:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0661  */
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
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r2v178 */
    /* JADX WARN: Type inference failed for: r2v179 */
    /* JADX WARN: Type inference failed for: r2v185 */
    /* JADX WARN: Type inference failed for: r2v69, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r3v99, types: [org.telegram.ui.PhotoViewer] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v40, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v47 */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        pa7 pa7Var;
        TLObject tLObject;
        ws5 ws5Var;
        TLRPC.Photo photo;
        String str;
        ys1 ys1Var;
        View findViewWithTag;
        boolean z;
        String c0;
        ws5 ws5Var2;
        pa7 pa7Var2;
        pa7 pa7Var3;
        int i2;
        vd vdVar;
        TextView textView;
        long A0;
        TLRPC.Chat M0;
        TLRPC.User user;
        int i3;
        dl8 dl8Var;
        boolean z2;
        ArrayList arrayList;
        ka7 T6;
        ?? r0;
        pa7 pa7Var4;
        TLRPC.Message message;
        String str2;
        String str3;
        ka7 ka7Var;
        File file;
        ?? r13;
        boolean a;
        ?? r2;
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (i == -1) {
            ek8 ek8Var = this.b.M1;
            if (ek8Var == null || !ek8Var.j0()) {
                boolean K0 = this.b.K0();
                PhotoViewer photoViewer = this.b;
                if (K0) {
                    photoViewer.z(false);
                    return;
                } else {
                    photoViewer.B(true, false);
                    return;
                }
            }
            return;
        }
        byte b = 0;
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
            kw1 kw1Var = photoViewer3.k4;
            if (kw1Var != null) {
                str3 = "ThisPhoto";
                ka7Var = kw1Var.T6(photoViewer3.S4.d1());
            } else {
                str3 = "ThisPhoto";
                ka7Var = null;
            }
            if (ka7Var != null) {
                arrayList2.addAll(ka7Var.d);
            } else {
                arrayList2.add(this.b.S4);
            }
            if (arrayList2.size() > 1) {
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    pa7 pa7Var5 = (pa7) arrayList2.get(i4);
                    if (pa7Var5.E3()) {
                        z6 = true;
                    } else if (pa7Var5.H4()) {
                        z4 = true;
                    } else {
                        z5 = true;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.E, this.a);
                alertDialog$Builder.k(kh6.M0(2131745605, "SaveGroupMedia"));
                alertDialog$Builder.f(kh6.M0(2131745604, "SaveGroupMediaMessage"));
                alertDialog$Builder.a.J = nwb.eh;
                pa7 pa7Var6 = this.b.S4;
                String M02 = (pa7Var6 == null || !pa7Var6.H4() || this.b.S4.E3()) ? kh6.M0(2131743727, str3) : kh6.M0(2131743728, "ThisMedia");
                final byte b2 = true ? (byte) 1 : (byte) 0;
                alertDialog$Builder.g(M02, new vd(this) { // from class: ti8
                    public final /* synthetic */ bj8 b;

                    {
                        this.b = this;
                    }

                    @Override // vd
                    public final void m(de deVar, int i5) {
                        File O;
                        byte b3 = b2;
                        bj8 bj8Var = this.b;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList3 = new ArrayList(1);
                                PhotoViewer photoViewer4 = bj8Var.b;
                                arrayList3.add(photoViewer4.S4);
                                photoViewer4.j2(arrayList3);
                                break;
                            default:
                                PhotoViewer photoViewer5 = bj8Var.b;
                                pa7 pa7Var7 = photoViewer5.S4;
                                if (pa7Var7 != null) {
                                    File file3 = null;
                                    if ((pa7.o1(pa7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && pa7.o1(photoViewer5.S4.k).webpage != null && pa7.o1(photoViewer5.S4.k).webpage.document == null) {
                                        TLObject n0 = photoViewer5.n0(photoViewer5.O4, null);
                                        hf4.H(photoViewer5.U);
                                        O = hf4.L(n0, null, true, true);
                                    } else {
                                        hf4.H(photoViewer5.U);
                                        O = hf4.O(photoViewer5.S4.k, false, true);
                                    }
                                    boolean L4 = pa7.L4(photoViewer5.S4.k);
                                    boolean E3 = photoViewer5.S4.E3();
                                    if (E3) {
                                        TLRPC.Document document = pa7.o1(photoViewer5.S4.k) != null ? pa7.o1(photoViewer5.S4.k).document : null;
                                        if (document != null) {
                                            hf4.H(photoViewer5.U);
                                            File L = hf4.L(document, null, false, true);
                                            if (L == null || !L.exists()) {
                                                hf4.H(photoViewer5.U);
                                                file3 = hf4.L(document, null, true, true);
                                            } else {
                                                file3 = L;
                                            }
                                        }
                                    }
                                    if (!E3) {
                                        if (O != null && O.exists()) {
                                            MediaController.g0(O.toString(), photoViewer5.E, L4 ? 1 : 0, null, null, new wi8(bj8Var, L4, (byte) 0));
                                            break;
                                        } else {
                                            photoViewer5.d2();
                                            break;
                                        }
                                    } else if (O != null && O.exists() && file3 != null && file3.exists()) {
                                        MediaController.f0(O.toString(), file3.toString(), photoViewer5.E, new si8(bj8Var, (byte) 1));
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
                String G = (z4 || z6) ? kh6.G(arrayList2.size(), "AllNMedia", new Object[0]) : kh6.G(arrayList2.size(), "AllNPhotos", new Object[0]);
                final boolean z7 = z4;
                final boolean z8 = z5;
                final boolean z9 = z6;
                alertDialog$Builder.j(G, new vd() { // from class: yi8
                    /* JADX WARN: Type inference failed for: r1v0, types: [ui8] */
                    @Override // vd
                    public final void m(de deVar, int i5) {
                        File O;
                        final bj8 bj8Var = bj8.this;
                        PhotoViewer photoViewer4 = bj8Var.b;
                        final byte b3 = 1;
                        final int[] iArr = new int[1];
                        final int[] iArr2 = new int[1];
                        final boolean z10 = z7;
                        final boolean z11 = z8;
                        final boolean z12 = z9;
                        final ?? r1 = new Runnable() { // from class: ui8
                            @Override // java.lang.Runnable
                            public final void run() {
                                int[] iArr3 = iArr2;
                                int i6 = iArr3[0] + 1;
                                iArr3[0] = i6;
                                int i7 = iArr[0];
                                if (i6 == i7) {
                                    zk8 zk8Var = bj8.this.b.f0;
                                    boolean z13 = z10;
                                    int i8 = (z11 ? 1 : 0) + (z13 ? 1 : 0);
                                    boolean z14 = z12;
                                    new m41(zk8Var, null).m(i8 + (z14 ? 1 : 0) > 1 ? l41.w : z14 ? i7 > 1 ? l41.s : l41.r : z13 ? i7 > 1 ? l41.n : l41.h : i7 > 1 ? l41.f : l41.e, i7, -115203550, -1, null).j();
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
                            pa7 pa7Var7 = (pa7) arrayList3.get(i6);
                            if (pa7Var7 != null) {
                                File file3 = null;
                                if ((pa7.o1(pa7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && pa7.o1(pa7Var7.k).webpage != null && pa7.o1(pa7Var7.k).webpage.document == null) {
                                    hf4.H(photoViewer4.U);
                                    O = hf4.L(photoViewer4.n0(photoViewer4.O4, null), null, true, true);
                                } else {
                                    hf4.H(photoViewer4.U);
                                    O = hf4.O(pa7Var7.k, false, true);
                                }
                                boolean L4 = pa7.L4(pa7Var7.k);
                                boolean E3 = pa7Var7.E3();
                                if (E3) {
                                    TLRPC.Document document = pa7.o1(pa7Var7.k) != null ? pa7.o1(pa7Var7.k).document : null;
                                    if (document != null) {
                                        hf4.H(photoViewer4.U);
                                        File L = hf4.L(document, null, false, true);
                                        if (L == null || !L.exists()) {
                                            hf4.H(photoViewer4.U);
                                            file3 = hf4.L(document, null, true, true);
                                        } else {
                                            file3 = L;
                                        }
                                    }
                                }
                                if (E3 && O != null && O.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    if (file3 == null || !file3.exists()) {
                                        MediaController.g0(O.toString(), photoViewer4.E, 0, null, null, new glc() { // from class: vi8
                                            @Override // glc
                                            public final void a(Object obj) {
                                                byte b5 = b3;
                                                ui8 ui8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        bm.f3(ui8Var);
                                                        break;
                                                    case 1:
                                                        bm.f3(ui8Var);
                                                        break;
                                                    default:
                                                        bm.f3(ui8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        MediaController.f0(O.toString(), file3.toString(), photoViewer4.E, new glc() { // from class: vi8
                                            @Override // glc
                                            public final void a(Object obj) {
                                                byte b5 = b4;
                                                ui8 ui8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        bm.f3(ui8Var);
                                                        break;
                                                    case 1:
                                                        bm.f3(ui8Var);
                                                        break;
                                                    default:
                                                        bm.f3(ui8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                } else if (!E3 && O != null && O.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    final byte b5 = 2;
                                    MediaController.g0(O.toString(), photoViewer4.E, L4 ? 1 : 0, null, null, new glc() { // from class: vi8
                                        @Override // glc
                                        public final void a(Object obj) {
                                            byte b52 = b5;
                                            ui8 ui8Var = r1;
                                            switch (b52) {
                                                case 0:
                                                    bm.f3(ui8Var);
                                                    break;
                                                case 1:
                                                    bm.f3(ui8Var);
                                                    break;
                                                default:
                                                    bm.f3(ui8Var);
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
                alertDialog$Builder.h(kh6.M0(2131752563, "Cancel"), new mc8((byte) 5));
                de deVar = alertDialog$Builder.a;
                deVar.k(this.b.y0(nwb.jh));
                deVar.show();
                View d = deVar.d(-3);
                if (d instanceof TextView) {
                    int i5 = nwb.q7;
                    lxb.X((TextView) d, i5, this.b.w2);
                    d.setBackground(nwb.I0(bm.M(3.0f), this.b.y0(i5)));
                    ViewGroup viewGroup = deVar.u0;
                    if ((viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getOrientation() == 1) {
                        d.bringToFront();
                    }
                }
                deVar.p(this.b.y0(nwb.Wg));
                return;
            }
            PhotoViewer photoViewer4 = this.b;
            pa7 pa7Var7 = photoViewer4.S4;
            if (pa7Var7 == null) {
                ws5 ws5Var3 = photoViewer4.Z4;
                if (ws5Var3 != null) {
                    String o0 = PhotoViewer.o0(ws5Var3);
                    hf4.H(this.b.U);
                    PhotoViewer photoViewer5 = this.b;
                    ws5 ws5Var4 = photoViewer5.Z4;
                    File L = hf4.L(ws5Var4 == null ? null : ws5Var4.f, o0, photoViewer5.y5 != 0 || photoViewer5.A5, true);
                    if (L != null && !L.exists()) {
                        hf4.H(this.b.U);
                        ws5 ws5Var5 = this.b.Z4;
                        L = hf4.L(ws5Var5 == null ? null : ws5Var5.f, o0, false, true);
                    }
                    if (o0 != null) {
                        o0 = o0.toLowerCase();
                    }
                    r13 = o0 != null && (o0.equals("webm") || o0.equals("mp4") || o0.equals("gif"));
                    file = L;
                } else {
                    al8 al8Var = photoViewer4.j7;
                    if (al8Var != null) {
                        file = al8Var.b(photoViewer4.O4);
                        PhotoViewer photoViewer6 = this.b;
                        a = photoViewer6.j7.a(photoViewer6.O4);
                    } else {
                        file = null;
                        r13 = 0;
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(hf4.A(4), file.getName());
                }
                pa7 pa7Var8 = this.b.S4;
                r2 = pa7Var8 == null && pa7Var8.E3();
                if (r2 != false) {
                    TLRPC.Document document = pa7.o1(this.b.S4.k) != null ? pa7.o1(this.b.S4.k).document : null;
                    if (document != null) {
                        hf4.H(this.b.U);
                        file2 = hf4.M(document, false);
                        if (file2 == null || !file2.exists()) {
                            hf4.H(this.b.U);
                            file2 = hf4.M(document, true);
                        }
                    }
                }
                if (r2 == true) {
                    if (file == null || !file.exists()) {
                        this.b.d2();
                        return;
                    } else {
                        MediaController.g0(file.toString(), this.b.E, r13, null, null, new wi8(this, r13, true ? (byte) 1 : (byte) 0));
                        return;
                    }
                }
                if (file == null || !file.exists() || file2 == null || !file2.exists()) {
                    this.b.d2();
                    return;
                } else {
                    MediaController.f0(file.toString(), file2.toString(), this.b.E, new si8(this, b));
                    return;
                }
            }
            if ((pa7.o1(pa7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && pa7.o1(this.b.S4.k).webpage != null && pa7.o1(this.b.S4.k).webpage.document == null) {
                PhotoViewer photoViewer7 = this.b;
                TLObject n0 = photoViewer7.n0(photoViewer7.O4, null);
                hf4.H(this.b.U);
                file = hf4.M(n0, true);
                if (!file.exists()) {
                    file = new File(hf4.A(4), file.getName());
                }
            } else {
                hf4.H(this.b.U);
                file = hf4.N(this.b.S4.k);
            }
            a = this.b.S4.H4();
            r13 = a;
            if (file != null) {
                file = new File(hf4.A(4), file.getName());
            }
            pa7 pa7Var82 = this.b.S4;
            if (pa7Var82 == null) {
            }
            if (r2 != false) {
            }
            if (r2 == true) {
            }
        } else {
            if (i == 24) {
                jj2 r = jj2.r();
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                r.I(photoViewer8.k0());
                this.b.H0.performClick();
                return;
            }
            if (i == 3) {
                PhotoViewer photoViewer9 = this.b;
                if (photoViewer9.D5 != 0) {
                    photoViewer9.r4 = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", this.b.D5);
                    as6 as6Var = new as6(bundle, null);
                    PhotoViewer photoViewer10 = this.b;
                    kw1 kw1Var2 = photoViewer10.k4;
                    if (kw1Var2 != null) {
                        as6Var.c = kw1Var2.s8;
                    }
                    photoViewer10.B(false, false);
                    Activity activity = this.b.E;
                    if (activity instanceof LaunchActivity) {
                        ((LaunchActivity) activity).u0(as6Var, false, true);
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
                    pa7 pa7Var9 = photoViewer11.S4;
                    if (pa7Var9 != null) {
                        j = pa7Var9.A0();
                    }
                    if (gi3.B(j)) {
                        bundle2.putInt("enc_id", gi3.h(j));
                    } else if (gi3.D(j)) {
                        bundle2.putLong("user_id", j);
                    } else {
                        TLRPC.Chat M03 = xi7.s1(this.b.U).M0(Long.valueOf(-j));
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
                    dv7.f(this.b.U).k(dv7.s, new Object[0]);
                    Activity activity2 = this.b.E;
                    if (activity2 instanceof LaunchActivity) {
                        ?? r02 = (LaunchActivity) activity2;
                        boolean z10 = r02.R() > 1 || bm.R1();
                        kw1 kw1Var3 = new kw1(bundle2);
                        dl8 dl8Var2 = this.b.d;
                        if (dl8Var2 != null) {
                            dl8Var2.Y(kw1Var3);
                        }
                        r02.u0(kw1Var3, z10, true);
                    }
                    this.b.B(false, false);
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
                if (photoViewer13.l4 == null || photoViewer13.d == null || (pa7Var4 = photoViewer13.S4) == null || (message = pa7Var4.k) == null) {
                    return;
                }
                if (!TextUtils.isEmpty(message.attachPath)) {
                    str2 = this.b.S4.k.attachPath;
                    if (!TextUtils.isEmpty(str2)) {
                    }
                }
                str2 = null;
                if (TextUtils.isEmpty(str2)) {
                    hf4.H(this.b.U);
                    File P = hf4.P(this.b.S4.k);
                    if (P != null && P.exists()) {
                        str2 = P.getAbsolutePath();
                    }
                }
                String str4 = str2;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                kw1 kw1Var4 = this.b.k4;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new hu6(0, str4, 0, false, 0, 0));
                this.b.o1(arrayList3, 0, 11, false, new zi8(), kw1Var4);
                this.b.V(null, null, false, null);
                this.b.u1();
                yy2.e().T = null;
                return;
            }
            if (i == 4) {
                PhotoViewer photoViewer14 = this.b;
                pa7 pa7Var10 = photoViewer14.S4;
                if (pa7Var10 == null || !(photoViewer14.E instanceof LaunchActivity)) {
                    return;
                }
                if (!pa7Var10.r1) {
                    long A02 = pa7Var10.A0();
                    if (gi3.y(A02)) {
                        z2 = we2.V(xi7.s1(this.b.U).M0(Long.valueOf(-A02)));
                        PhotoViewer photoViewer15 = this.b;
                        ((LaunchActivity) photoViewer15.E).N0(photoViewer15.S4.K1);
                        arrayList = new ArrayList(1);
                        PhotoViewer photoViewer16 = this.b;
                        kw1 kw1Var5 = photoViewer16.k4;
                        T6 = kw1Var5 == null ? kw1Var5.T6(photoViewer16.S4.d1()) : null;
                        if (T6 == null) {
                            arrayList.addAll(T6.d);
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
                            bm3 bm3Var = new bm3(bundle3);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(this.b.S4);
                            PhotoViewer photoViewer17 = this.b;
                            bm3Var.E2 = new ic8(this, arrayList4, photoViewer17.k4, (byte) 2);
                            ((LaunchActivity) photoViewer17.E).u0(bm3Var, false, true);
                            this.b.B(false, false);
                            return;
                        }
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            if (!((pa7) arrayList.get(i6)).R3() || ((pa7) arrayList.get(i6)).H4()) {
                                r0 = false;
                                break;
                            }
                        }
                        r0 = true;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this.b.E, this.a);
                        alertDialog$Builder2.k(kh6.M0(2131750538, "ForwardGroupMedia"));
                        alertDialog$Builder2.f(kh6.M0(2131750537, "ForwardGroupMediaMessage"));
                        alertDialog$Builder2.a.J = nwb.eh;
                        final byte b3 = 0;
                        alertDialog$Builder2.g(r0 != false ? kh6.M0(2131743727, "ThisPhoto") : kh6.M0(2131743728, "ThisMedia"), new vd(this) { // from class: ti8
                            public final /* synthetic */ bj8 b;

                            {
                                this.b = this;
                            }

                            @Override // vd
                            public final void m(de deVar2, int i52) {
                                File O;
                                byte b32 = b3;
                                bj8 bj8Var = this.b;
                                switch (b32) {
                                    case 0:
                                        ArrayList arrayList32 = new ArrayList(1);
                                        PhotoViewer photoViewer42 = bj8Var.b;
                                        arrayList32.add(photoViewer42.S4);
                                        photoViewer42.j2(arrayList32);
                                        break;
                                    default:
                                        PhotoViewer photoViewer52 = bj8Var.b;
                                        pa7 pa7Var72 = photoViewer52.S4;
                                        if (pa7Var72 != null) {
                                            File file3 = null;
                                            if ((pa7.o1(pa7Var72.k) instanceof TLRPC.TL_messageMediaWebPage) && pa7.o1(photoViewer52.S4.k).webpage != null && pa7.o1(photoViewer52.S4.k).webpage.document == null) {
                                                TLObject n02 = photoViewer52.n0(photoViewer52.O4, null);
                                                hf4.H(photoViewer52.U);
                                                O = hf4.L(n02, null, true, true);
                                            } else {
                                                hf4.H(photoViewer52.U);
                                                O = hf4.O(photoViewer52.S4.k, false, true);
                                            }
                                            boolean L4 = pa7.L4(photoViewer52.S4.k);
                                            boolean E3 = photoViewer52.S4.E3();
                                            if (E3) {
                                                TLRPC.Document document2 = pa7.o1(photoViewer52.S4.k) != null ? pa7.o1(photoViewer52.S4.k).document : null;
                                                if (document2 != null) {
                                                    hf4.H(photoViewer52.U);
                                                    File L2 = hf4.L(document2, null, false, true);
                                                    if (L2 == null || !L2.exists()) {
                                                        hf4.H(photoViewer52.U);
                                                        file3 = hf4.L(document2, null, true, true);
                                                    } else {
                                                        file3 = L2;
                                                    }
                                                }
                                            }
                                            if (!E3) {
                                                if (O != null && O.exists()) {
                                                    MediaController.g0(O.toString(), photoViewer52.E, L4 ? 1 : 0, null, null, new wi8(bj8Var, L4, (byte) 0));
                                                    break;
                                                } else {
                                                    photoViewer52.d2();
                                                    break;
                                                }
                                            } else if (O != null && O.exists() && file3 != null && file3.exists()) {
                                                MediaController.f0(O.toString(), file3.toString(), photoViewer52.E, new si8(bj8Var, (byte) 1));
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
                        alertDialog$Builder2.j(r0 != false ? kh6.G(arrayList.size(), "AllNPhotos", new Object[0]) : kh6.G(arrayList.size(), "AllNMedia", new Object[0]), new gg8(this, arrayList, (byte) 4));
                        alertDialog$Builder2.h(kh6.M0(2131752563, "Cancel"), new mc8((byte) 6));
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.k(this.b.y0(nwb.jh));
                        deVar2.show();
                        View d2 = deVar2.d(-3);
                        if (d2 instanceof TextView) {
                            int i7 = nwb.q7;
                            lxb.X((TextView) d2, i7, this.b.w2);
                            d2.setBackground(nwb.I0(bm.M(3.0f), this.b.y0(i7)));
                            ViewGroup viewGroup2 = deVar2.u0;
                            if ((viewGroup2 instanceof LinearLayout) && ((LinearLayout) viewGroup2).getOrientation() == 1) {
                                d2.bringToFront();
                            }
                        }
                        deVar2.p(this.b.y0(nwb.Wg));
                        return;
                    }
                }
                z2 = false;
                PhotoViewer photoViewer152 = this.b;
                ((LaunchActivity) photoViewer152.E).N0(photoViewer152.S4.K1);
                arrayList = new ArrayList(1);
                PhotoViewer photoViewer162 = this.b;
                kw1 kw1Var52 = photoViewer162.k4;
                if (kw1Var52 == null) {
                }
                if (T6 == null) {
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
                    if (photoViewer19.E == null || (dl8Var = photoViewer19.d) == null) {
                        return;
                    }
                    dl8Var.I();
                    this.b.B(true, false);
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
                                v11.u(photoViewer21.E, pa7.o1(photoViewer21.S4.k).webpage.url);
                                this.b.B(false, false);
                                return;
                            }
                            pa7 pa7Var11 = photoViewer21.S4;
                            if (pa7Var11 == null) {
                                al8 al8Var2 = photoViewer21.j7;
                                if (al8Var2 != null) {
                                    boolean w2 = bm.w2(al8Var2.d(photoViewer21.O4), this.b.E);
                                    PhotoViewer photoViewer22 = this.b;
                                    if (w2) {
                                        photoViewer22.B(false, false);
                                        return;
                                    } else {
                                        photoViewer22.d2();
                                        return;
                                    }
                                }
                                return;
                            }
                            Activity activity3 = photoViewer21.E;
                            iwb iwbVar = this.a;
                            if (!pa7Var11.H4() && !this.b.S4.R3() && !this.b.S4.t4()) {
                                z3 = false;
                            }
                            boolean u2 = bm.u2(pa7Var11, activity3, iwbVar, z3);
                            PhotoViewer photoViewer23 = this.b;
                            if (u2) {
                                photoViewer23.B(false, false);
                                return;
                            } else {
                                photoViewer23.d2();
                                return;
                            }
                        } catch (Exception e) {
                            mf4.f(e);
                            return;
                        }
                    }
                    if (i == 11 || i == 13) {
                        PhotoViewer photoViewer24 = this.b;
                        if (photoViewer24.E == null || (pa7Var = photoViewer24.S4) == null) {
                            return;
                        }
                        boolean z11 = pa7.o1(pa7Var.k) instanceof TLRPC.TL_messageMediaPhoto;
                        pa7 pa7Var12 = this.b.S4;
                        if (z11) {
                            tLObject = pa7.o1(pa7Var12.k).photo;
                        } else if (!(pa7.o1(pa7Var12.k) instanceof TLRPC.TL_messageMediaDocument)) {
                            return;
                        } else {
                            tLObject = pa7.o1(this.b.S4.k).document;
                        }
                        TLObject tLObject2 = tLObject;
                        PhotoViewer photoViewer25 = this.b;
                        PhotoViewer photoViewer26 = this.b;
                        photoViewer25.U3 = new aj8(this, photoViewer26.E, photoViewer26.S4, tLObject2, this.a);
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
                            el8 el8Var = photoViewer28.c5;
                            if (el8Var != null) {
                                ImageReceiver imageReceiver = el8Var.a;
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
                            hf4.H(photoViewer30.U).d(this.b.S4.F0());
                            this.b.w1(false);
                            this.b.j0.setTag(r2);
                            this.b.j0.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (i == 12) {
                        PhotoViewer photoViewer31 = this.b;
                        pa7 pa7Var13 = photoViewer31.S4;
                        if (pa7Var13 != null) {
                            TLRPC.Document F0 = pa7Var13.F0();
                            PhotoViewer photoViewer32 = this.b;
                            kw1 kw1Var6 = photoViewer32.k4;
                            if (kw1Var6 == null || (ys1Var = kw1Var6.a0) == null) {
                                dy6.d0(photoViewer32.U).c(F0, (int) (System.currentTimeMillis() / 1000), true);
                            } else {
                                ys1Var.i(F0);
                            }
                            xi7.s1(this.b.U).F4(this.b.S4, F0);
                        } else {
                            al8 al8Var3 = photoViewer31.j7;
                            if (al8Var3 == null) {
                                return;
                            }
                            TLObject d3 = al8Var3.d(photoViewer31.O4);
                            if (d3 instanceof TLRPC.Document) {
                                TLRPC.Document document2 = (TLRPC.Document) d3;
                                dy6.d0(this.b.U).c(document2, (int) (System.currentTimeMillis() / 1000), true);
                                xi7.s1(this.b.U).F4(this.b.j7.g(), document2);
                            }
                        }
                        zk8 zk8Var = this.b.f0;
                        if (zk8Var != null) {
                            m41.a0(zk8Var, this.a).o(l41.E, this.a).j();
                            return;
                        }
                        return;
                    }
                    if (i != 14) {
                        if (i == 15) {
                            hf4.H(this.b.U);
                            ws5 ws5Var6 = this.b.Z4;
                            File L2 = hf4.L(ws5Var6 == null ? null : ws5Var6.f, PhotoViewer.o0(ws5Var6), true, true);
                            PhotoViewer photoViewer33 = this.b;
                            boolean z12 = photoViewer33.Z4.p == 2;
                            if (z12) {
                                hf4.H(photoViewer33.U);
                                ws5 ws5Var7 = this.b.Y4;
                                str = hf4.L(ws5Var7 == null ? null : ws5Var7.f, PhotoViewer.o0(ws5Var7), true, true).getAbsolutePath();
                            } else {
                                str = null;
                            }
                            this.b.d.g(L2.getAbsolutePath(), str, z12);
                            return;
                        }
                        if (i == 19) {
                            PhotoViewer photoViewer34 = this.b;
                            int i8 = photoViewer34.P4;
                            if (i8 < 0 || i8 >= photoViewer34.X6.size()) {
                                return;
                            }
                            PhotoViewer photoViewer35 = this.b;
                            pa7 pa7Var14 = (pa7) photoViewer35.X6.get(photoViewer35.P4);
                            this.b.m5 = true;
                            final byte b4 = true ? (byte) 1 : (byte) 0;
                            bm.g3(new Runnable(this) { // from class: xi8
                                public final /* synthetic */ bj8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    bj8 bj8Var = this.b;
                                    switch (b5) {
                                        case 0:
                                            t7 t7Var = bj8Var.b.p0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = bj8Var.b;
                                            photoViewer36.p0.u(19);
                                            photoViewer36.p0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = bj8Var.b;
                                            photoViewer37.p0.S(19);
                                            photoViewer37.p0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.F2();
                            xi7.s1(this.b.U).l4.M(pa7Var14, new ji8(this.b, (byte) 6));
                            return;
                        }
                        if (i == 20) {
                            this.b.m5 = false;
                            final byte b5 = 2;
                            bm.g3(new Runnable(this) { // from class: xi8
                                public final /* synthetic */ bj8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    bj8 bj8Var = this.b;
                                    switch (b52) {
                                        case 0:
                                            t7 t7Var = bj8Var.b.p0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = bj8Var.b;
                                            photoViewer36.p0.u(19);
                                            photoViewer36.p0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = bj8Var.b;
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
                            eoc eocVar = this.b.l7;
                            if (eocVar != null) {
                                eocVar.d();
                                return;
                            }
                            return;
                        }
                        if (i != 22) {
                            if (i == 23) {
                                PhotoViewer photoViewer36 = this.b;
                                ws5 ws5Var8 = photoViewer36.Y4;
                                TLRPC.Photo photo2 = ((ws5Var8 == null || (photo = ws5Var8.l) == null) && ((ws5Var = photoViewer36.Z4) == null || (photo = ws5Var.l) == null)) ? null : photo;
                                if (photo2 != null) {
                                    dk.G(photoViewer36.U, photoViewer36.y5, new g83(), photoViewer36.E, photo2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        PhotoViewer photoViewer37 = this.b;
                        boolean z13 = !photoViewer37.Z2;
                        photoViewer37.Z2 = z13;
                        doc.m0(photoViewer37.S4, z13);
                        PhotoViewer photoViewer38 = this.b;
                        doc docVar = photoViewer38.G2;
                        if (docVar != null) {
                            docVar.r0(photoViewer38.Z2);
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
                    TLRPC.PhotoSize v = hf4.v(800, photo3.sizes);
                    TLRPC.PhotoSize v2 = hf4.v(90, photo3.sizes);
                    njc h = njc.h(this.b.U);
                    PhotoViewer photoViewer42 = this.b;
                    if (photoViewer42.y5 == h.n) {
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = photo3.id;
                        tL_inputPhoto.access_hash = photo3.access_hash;
                        tL_inputPhoto.file_reference = photo3.file_reference;
                        ConnectionsManager.getInstance(this.b.U).sendRequest(tL_photos_updateProfilePhoto, new zb5(this, h, photo3, (byte) 29));
                        TLRPC.User X1 = xi7.s1(this.b.U).X1(Long.valueOf(h.n));
                        if (X1 != null) {
                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                            userProfilePhoto.photo_id = photo3.id;
                            userProfilePhoto.dc_id = photo3.dc_id;
                            userProfilePhoto.photo_small = v2.location;
                            userProfilePhoto.photo_big = v.location;
                            h.v(X1);
                            h.u(true);
                            dv7.f(this.b.U).k(dv7.l0, new Object[0]);
                        }
                    } else {
                        TLRPC.Chat M04 = xi7.s1(photoViewer42.U).M0(Long.valueOf(-this.b.y5));
                        if (M04 == null) {
                            return;
                        }
                        TLRPC.TL_inputChatPhoto tL_inputChatPhoto = new TLRPC.TL_inputChatPhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto2 = new TLRPC.TL_inputPhoto();
                        tL_inputChatPhoto.id = tL_inputPhoto2;
                        tL_inputPhoto2.id = photo3.id;
                        tL_inputPhoto2.access_hash = photo3.access_hash;
                        tL_inputPhoto2.file_reference = photo3.file_reference;
                        xi7.s1(this.b.U).z(-this.b.y5, tL_inputChatPhoto, null, null, null, 0.0d, null, null, null, null);
                        TLRPC.ChatPhoto chatPhoto = M04.photo;
                        chatPhoto.dc_id = photo3.dc_id;
                        chatPhoto.photo_small = v2.location;
                        chatPhoto.photo_big = v.location;
                        dv7.f(this.b.U).k(2, 2);
                    }
                    this.b.h7 = ws5.i(v, photo3);
                    PhotoViewer photoViewer43 = this.b;
                    photoViewer43.e7.remove(photoViewer43.O4);
                    this.b.e7.add(0, photo3);
                    PhotoViewer photoViewer44 = this.b;
                    ws5 ws5Var9 = (ws5) photoViewer44.Z6.get(photoViewer44.O4);
                    PhotoViewer photoViewer45 = this.b;
                    photoViewer45.Z6.remove(photoViewer45.O4);
                    this.b.Z6.add(0, ws5Var9);
                    PhotoViewer photoViewer46 = this.b;
                    ws5 ws5Var10 = (ws5) photoViewer46.a7.get(photoViewer46.O4);
                    PhotoViewer photoViewer47 = this.b;
                    photoViewer47.a7.remove(photoViewer47.O4);
                    this.b.a7.add(0, ws5Var10);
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
                    gi7 U0 = xi7.s1(this.b.U).U0(this.b.y5);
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
                    jj5 jj5Var = this.b.m1;
                    jj5Var.d.clear();
                    jj5Var.e.clear();
                    jj5Var.c.clear();
                    this.b.m1.b();
                    PhotoViewer photoViewer53 = this.b;
                    photoViewer53.o1.m(photoViewer53.y5, photoViewer53.Z4 == photoViewer53.Y4 ? null : 1, 22);
                    final byte b6 = 0;
                    bm.g3(new Runnable(this) { // from class: xi8
                        public final /* synthetic */ bj8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b6;
                            bj8 bj8Var = this.b;
                            switch (b52) {
                                case 0:
                                    t7 t7Var = bj8Var.b.p0;
                                    if (t7Var != null) {
                                        t7Var.u(14);
                                        break;
                                    }
                                    break;
                                case 1:
                                    PhotoViewer photoViewer362 = bj8Var.b;
                                    photoViewer362.p0.u(19);
                                    photoViewer362.p0.S(20);
                                    break;
                                default:
                                    PhotoViewer photoViewer372 = bj8Var.b;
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
                pa7 pa7Var15 = photoViewer54.S4;
                if (pa7Var15 != null && !pa7Var15.r1) {
                    long A03 = pa7Var15.A0();
                    if (gi3.y(A03)) {
                        z = we2.T(xi7.s1(this.b.U).M0(Long.valueOf(-A03)));
                        ?? alertDialog$Builder3 = new AlertDialog$Builder(this.b.E);
                        c0 = this.b.d.c0();
                        if (c0 == null) {
                            alertDialog$Builder3.k(kh6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                            alertDialog$Builder3.f(c0);
                        } else {
                            PhotoViewer photoViewer55 = this.b;
                            if (photoViewer55.s4 || (!((ws5Var2 = photoViewer55.Z4) == null || ws5Var2 == photoViewer55.Y4) || ((pa7Var2 = photoViewer55.S4) != null && pa7Var2.H4()))) {
                                alertDialog$Builder3.k(kh6.M0(2131754068, "AreYouSureDeleteVideoTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(kh6.Y(2131754069, "AreYouSureDeleteVideoEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(kh6.Y(2131754070, "AreYouSureDeleteVideo", new Object[0]));
                                }
                            } else {
                                pa7 pa7Var16 = this.b.S4;
                                if (pa7Var16 == null || !pa7Var16.r3()) {
                                    alertDialog$Builder3.k(kh6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(kh6.Y(2131754080, "AreYouSureDeletePhotoEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(kh6.Y(2131754081, "AreYouSureDeletePhoto", new Object[0]));
                                    }
                                } else {
                                    alertDialog$Builder3.k(kh6.M0(2131754082, "AreYouSureDeleteGIFTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(kh6.Y(2131754083, "AreYouSureDeleteGIFEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(kh6.Y(2131754084, "AreYouSureDeleteGIF", new Object[0]));
                                    }
                                }
                            }
                        }
                        boolean[] zArr = new boolean[1];
                        pa7Var3 = this.b.S4;
                        if (pa7Var3 != null && !pa7Var3.r1) {
                            A0 = pa7Var3.A0();
                            if (!gi3.B(A0)) {
                                boolean D = gi3.D(A0);
                                int i10 = this.b.U;
                                if (D) {
                                    user = xi7.s1(i10).X1(Long.valueOf(A0));
                                    M0 = null;
                                } else {
                                    M0 = xi7.s1(i10).M0(Long.valueOf(-A0));
                                    user = null;
                                }
                                if (user != null || !we2.T(M0)) {
                                    int currentTime = ConnectionsManager.getInstance(this.b.U).getCurrentTime();
                                    int i11 = this.b.U;
                                    int i12 = user != null ? xi7.s1(i11).W2 : xi7.s1(i11).V2;
                                    if ((user != null && user.id != njc.h(this.b.U).e()) || M0 != null) {
                                        ?? r4 = user != null && xi7.s1(this.b.U).X2;
                                        pa7 pa7Var17 = this.b.S4;
                                        TLRPC.MessageAction messageAction = pa7Var17.k.action;
                                        if ((messageAction == null || (messageAction instanceof TLRPC.TL_messageActionEmpty)) && ((pa7Var17.O3() || r4 != false || we2.N(M0)) && currentTime - this.b.S4.k.date <= i12)) {
                                            ?? frameLayout = new FrameLayout(this.b.E);
                                            TLRPC.Chat chat = M0;
                                            ri2 ri2Var = new ri2(1, this.a, this.b.E);
                                            ri2Var.setBackgroundDrawable(nwb.M0(false));
                                            if (chat != null) {
                                                i3 = 0;
                                                vdVar = null;
                                                ri2Var.e(kh6.M0(2131751498, "DeleteForAll"), "", false, false, false);
                                                i2 = 2131752563;
                                            } else {
                                                i3 = 0;
                                                vdVar = null;
                                                Object[] objArr = {bkc.j(user)};
                                                i2 = 2131752563;
                                                ri2Var.e(kh6.Y(2131751497, "DeleteForUser", objArr), "", false, false, false);
                                            }
                                            ri2Var.setPadding(kh6.a0 ? bm.M(16.0f) : bm.M(8.0f), i3, kh6.a0 ? bm.M(8.0f) : bm.M(16.0f), i3);
                                            frameLayout.addView(ri2Var, k1f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                            ri2Var.setOnClickListener(new xe(zArr, (byte) 12));
                                            alertDialog$Builder3.n(frameLayout);
                                            alertDialog$Builder3.a.H = (byte) 9;
                                            alertDialog$Builder3.j(kh6.M0(2131751556, "Delete"), new gg8(this, zArr, (byte) 5));
                                            alertDialog$Builder3.g(kh6.M0(i2, "Cancel"), vdVar);
                                            de deVar3 = alertDialog$Builder3.a;
                                            this.b.b2(alertDialog$Builder3);
                                            textView = (TextView) deVar3.d(-1);
                                            if (textView == null) {
                                                lxb.X(textView, nwb.q7, this.b.w2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    i2 = 2131752563;
                                    vdVar = null;
                                    alertDialog$Builder3.j(kh6.M0(2131751556, "Delete"), new gg8(this, zArr, (byte) 5));
                                    alertDialog$Builder3.g(kh6.M0(i2, "Cancel"), vdVar);
                                    de deVar32 = alertDialog$Builder3.a;
                                    this.b.b2(alertDialog$Builder3);
                                    textView = (TextView) deVar32.d(-1);
                                    if (textView == null) {
                                    }
                                }
                            }
                        }
                        i2 = 2131752563;
                        vdVar = null;
                        alertDialog$Builder3.j(kh6.M0(2131751556, "Delete"), new gg8(this, zArr, (byte) 5));
                        alertDialog$Builder3.g(kh6.M0(i2, "Cancel"), vdVar);
                        de deVar322 = alertDialog$Builder3.a;
                        this.b.b2(alertDialog$Builder3);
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
                pa7Var3 = this.b.S4;
                if (pa7Var3 != null) {
                    A0 = pa7Var3.A0();
                    if (!gi3.B(A0)) {
                    }
                }
                i2 = 2131752563;
                vdVar = null;
                alertDialog$Builder32.j(kh6.M0(2131751556, "Delete"), new gg8(this, zArr2, (byte) 5));
                alertDialog$Builder32.g(kh6.M0(i2, "Cancel"), vdVar);
                de deVar3222 = alertDialog$Builder32.a;
                this.b.b2(alertDialog$Builder32);
                textView = (TextView) deVar3222.d(-1);
                if (textView == null) {
                }
            }
        }
    }
}
