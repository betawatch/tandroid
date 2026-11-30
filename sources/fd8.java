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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fd8 extends d6 {
    public final /* synthetic */ kqb a;
    public final /* synthetic */ PhotoViewer b;

    public fd8(PhotoViewer photoViewer, kqb kqbVar) {
        this.b = photoViewer;
        this.a = kqbVar;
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
                tc4.H(photoViewer.U);
                io5 io5Var = photoViewer.Z4;
                File K = tc4.K(io5Var == null ? null : io5Var.f, PhotoViewer.n0(io5Var), photoViewer.y5 != 0 || photoViewer.A5, true);
                File file = new File(tc4.A(4), K.getName());
                tc4.H(photoViewer.U);
                io5 io5Var2 = photoViewer.Z4;
                File K2 = tc4.K(io5Var2 != null ? io5Var2.f : null, PhotoViewer.n0(io5Var2), false, true);
                if (!K.exists() && !file.exists() && !K2.exists()) {
                    return false;
                }
            } else if (photoViewer.i7 == null) {
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x03d6, code lost:
    
        if (dp1.t(r0) != false) goto L196;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0221  */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v20 */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        y57 y57Var;
        TLObject tLObject;
        io5 io5Var;
        TLRPC.Photo photo;
        String str;
        pr1 pr1Var;
        View findViewWithTag;
        boolean z;
        CharSequence c0;
        io5 io5Var2;
        y57 y57Var2;
        y57 y57Var3;
        int i2;
        String str2;
        ed edVar;
        TextView textView;
        long A0;
        TLRPC.Chat M0;
        TLRPC.User user;
        ef8 ef8Var;
        boolean z2;
        ArrayList arrayList;
        cv1 cv1Var;
        String str3;
        t57 t57Var;
        boolean z3;
        y57 y57Var4;
        TLRPC.Message message;
        String str4;
        String str5;
        t57 t57Var2;
        File file;
        ?? r13;
        boolean a;
        Object[] objArr;
        boolean z4 = true;
        z4 = true;
        z4 = true;
        if (i == -1) {
            he8 he8Var = this.b.M1;
            if (he8Var == null || !he8Var.p0()) {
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
            if (photoViewer2.i7 != null && !photoViewer2.l2) {
                return;
            }
            if ((Build.VERSION.SDK_INT <= 28 || g11.b) && photoViewer2.E.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.b.E.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            final ArrayList arrayList2 = new ArrayList(1);
            PhotoViewer photoViewer3 = this.b;
            cv1 cv1Var2 = photoViewer3.k4;
            if (cv1Var2 != null) {
                str5 = "ThisPhoto";
                t57Var2 = cv1Var2.S6(photoViewer3.S4.c1());
            } else {
                str5 = "ThisPhoto";
                t57Var2 = null;
            }
            if (t57Var2 != null) {
                arrayList2.addAll(t57Var2.d);
            } else {
                arrayList2.add(this.b.S4);
            }
            if (arrayList2.size() > 1) {
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    y57 y57Var5 = (y57) arrayList2.get(i3);
                    if (y57Var5.D3()) {
                        z7 = true;
                    } else if (y57Var5.G4()) {
                        z5 = true;
                    } else {
                        z6 = true;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.E, this.a);
                alertDialog$Builder.k(sc6.M0(2131745661, "SaveGroupMedia"));
                alertDialog$Builder.f(sc6.M0(2131745660, "SaveGroupMediaMessage"));
                alertDialog$Builder.a.J = pqb.gh;
                y57 y57Var6 = this.b.S4;
                String M02 = (y57Var6 == null || !y57Var6.G4() || this.b.S4.D3()) ? sc6.M0(2131743786, str5) : sc6.M0(2131743787, "ThisMedia");
                final byte b2 = true ? (byte) 1 : (byte) 0;
                alertDialog$Builder.g(M02, new ed(this) { // from class: xc8
                    public final /* synthetic */ fd8 b;

                    {
                        this.b = this;
                    }

                    @Override // ed
                    public final void w(hd hdVar, int i4) {
                        File N;
                        byte b3 = b2;
                        fd8 fd8Var = this.b;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList3 = new ArrayList(1);
                                PhotoViewer photoViewer4 = fd8Var.b;
                                arrayList3.add(photoViewer4.S4);
                                photoViewer4.j2(arrayList3);
                                break;
                            default:
                                PhotoViewer photoViewer5 = fd8Var.b;
                                y57 y57Var7 = photoViewer5.S4;
                                if (y57Var7 != null) {
                                    File file3 = null;
                                    if ((y57.n1(y57Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && y57.n1(photoViewer5.S4.k).webpage != null && y57.n1(photoViewer5.S4.k).webpage.document == null) {
                                        TLObject m0 = photoViewer5.m0(photoViewer5.O4, null);
                                        tc4.H(photoViewer5.U);
                                        N = tc4.K(m0, null, true, true);
                                    } else {
                                        tc4.H(photoViewer5.U);
                                        N = tc4.N(photoViewer5.S4.k, false, true);
                                    }
                                    boolean K4 = y57.K4(photoViewer5.S4.k);
                                    boolean D3 = photoViewer5.S4.D3();
                                    if (D3) {
                                        TLRPC.Document document = y57.n1(photoViewer5.S4.k) != null ? y57.n1(photoViewer5.S4.k).document : null;
                                        if (document != null) {
                                            tc4.H(photoViewer5.U);
                                            File K = tc4.K(document, null, false, true);
                                            if (K == null || !K.exists()) {
                                                tc4.H(photoViewer5.U);
                                                file3 = tc4.K(document, null, true, true);
                                            } else {
                                                file3 = K;
                                            }
                                        }
                                    }
                                    if (!D3) {
                                        if (N != null && N.exists()) {
                                            MediaController.h0(N.toString(), photoViewer5.E, K4 ? 1 : 0, null, null, new ad8(fd8Var, K4, (byte) 0));
                                            break;
                                        } else {
                                            photoViewer5.d2();
                                            break;
                                        }
                                    } else if (N != null && N.exists() && file3 != null && file3.exists()) {
                                        MediaController.g0(N.toString(), file3.toString(), photoViewer5.E, new wc8(fd8Var, (byte) 1));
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
                String G = (z5 || z7) ? sc6.G(arrayList2.size(), "AllNMedia", new Object[0]) : sc6.G(arrayList2.size(), "AllNPhotos", new Object[0]);
                final boolean z8 = z5;
                final boolean z9 = z6;
                final boolean z10 = z7;
                alertDialog$Builder.j(G, new ed() { // from class: cd8
                    /* JADX WARN: Type inference failed for: r1v0, types: [yc8] */
                    @Override // ed
                    public final void w(hd hdVar, int i4) {
                        File N;
                        final fd8 fd8Var = fd8.this;
                        PhotoViewer photoViewer4 = fd8Var.b;
                        final byte b3 = 1;
                        final int[] iArr = new int[1];
                        final int[] iArr2 = new int[1];
                        final boolean z11 = z8;
                        final boolean z12 = z9;
                        final boolean z13 = z10;
                        final ?? r1 = new Runnable() { // from class: yc8
                            @Override // java.lang.Runnable
                            public final void run() {
                                int[] iArr3 = iArr2;
                                int i5 = iArr3[0] + 1;
                                iArr3[0] = i5;
                                int i6 = iArr[0];
                                if (i5 == i6) {
                                    af8 af8Var = fd8.this.b.f0;
                                    boolean z14 = z11;
                                    int i7 = (z12 ? 1 : 0) + (z14 ? 1 : 0);
                                    boolean z15 = z13;
                                    new e31(af8Var, null).m(i7 + (z15 ? 1 : 0) > 1 ? d31.w : z15 ? i6 > 1 ? d31.s : d31.r : z14 ? i6 > 1 ? d31.n : d31.h : i6 > 1 ? d31.f : d31.e, i6, -115203550, -1, null).j();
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
                            y57 y57Var7 = (y57) arrayList3.get(i5);
                            if (y57Var7 != null) {
                                File file3 = null;
                                if ((y57.n1(y57Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && y57.n1(y57Var7.k).webpage != null && y57.n1(y57Var7.k).webpage.document == null) {
                                    tc4.H(photoViewer4.U);
                                    N = tc4.K(photoViewer4.m0(photoViewer4.O4, null), null, true, true);
                                } else {
                                    tc4.H(photoViewer4.U);
                                    N = tc4.N(y57Var7.k, false, true);
                                }
                                boolean K4 = y57.K4(y57Var7.k);
                                boolean D3 = y57Var7.D3();
                                if (D3) {
                                    TLRPC.Document document = y57.n1(y57Var7.k) != null ? y57.n1(y57Var7.k).document : null;
                                    if (document != null) {
                                        tc4.H(photoViewer4.U);
                                        File K = tc4.K(document, null, false, true);
                                        if (K == null || !K.exists()) {
                                            tc4.H(photoViewer4.U);
                                            file3 = tc4.K(document, null, true, true);
                                        } else {
                                            file3 = K;
                                        }
                                    }
                                }
                                if (D3 && N != null && N.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    if (file3 == null || !file3.exists()) {
                                        MediaController.h0(N.toString(), photoViewer4.E, 0, null, null, new gfc() { // from class: zc8
                                            @Override // gfc
                                            public final void a(Object obj) {
                                                byte b5 = b3;
                                                yc8 yc8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        gl.d3(yc8Var);
                                                        break;
                                                    case 1:
                                                        gl.d3(yc8Var);
                                                        break;
                                                    default:
                                                        gl.d3(yc8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        MediaController.g0(N.toString(), file3.toString(), photoViewer4.E, new gfc() { // from class: zc8
                                            @Override // gfc
                                            public final void a(Object obj) {
                                                byte b5 = b4;
                                                yc8 yc8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        gl.d3(yc8Var);
                                                        break;
                                                    case 1:
                                                        gl.d3(yc8Var);
                                                        break;
                                                    default:
                                                        gl.d3(yc8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                } else if (!D3 && N != null && N.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    final byte b5 = 2;
                                    MediaController.h0(N.toString(), photoViewer4.E, K4 ? 1 : 0, null, null, new gfc() { // from class: zc8
                                        @Override // gfc
                                        public final void a(Object obj) {
                                            byte b52 = b5;
                                            yc8 yc8Var = r1;
                                            switch (b52) {
                                                case 0:
                                                    gl.d3(yc8Var);
                                                    break;
                                                case 1:
                                                    gl.d3(yc8Var);
                                                    break;
                                                default:
                                                    gl.d3(yc8Var);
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
                alertDialog$Builder.h(sc6.M0(2131752562, "Cancel"), new gw7((byte) 20));
                hd hdVar = alertDialog$Builder.a;
                hdVar.j(this.b.y0(pqb.lh));
                hdVar.show();
                View c = hdVar.c(-3);
                if (c instanceof TextView) {
                    int i4 = pqb.q7;
                    nrb.X((TextView) c, i4, this.b.w2);
                    c.setBackground(pqb.H0(gl.M(3.0f), this.b.y0(i4)));
                    ViewGroup viewGroup = hdVar.u0;
                    if ((viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getOrientation() == 1) {
                        c.bringToFront();
                    }
                }
                hdVar.o(this.b.y0(pqb.Yg));
                return;
            }
            PhotoViewer photoViewer4 = this.b;
            y57 y57Var7 = photoViewer4.S4;
            if (y57Var7 == null) {
                io5 io5Var3 = photoViewer4.Z4;
                if (io5Var3 != null) {
                    String n0 = PhotoViewer.n0(io5Var3);
                    tc4.H(this.b.U);
                    PhotoViewer photoViewer5 = this.b;
                    io5 io5Var4 = photoViewer5.Z4;
                    File K = tc4.K(io5Var4 == null ? null : io5Var4.f, n0, photoViewer5.y5 != 0 || photoViewer5.A5, true);
                    if (K != null && !K.exists()) {
                        tc4.H(this.b.U);
                        io5 io5Var5 = this.b.Z4;
                        K = tc4.K(io5Var5 == null ? null : io5Var5.f, n0, false, true);
                    }
                    if (n0 != null) {
                        n0 = n0.toLowerCase();
                    }
                    r13 = n0 != null && (n0.equals("webm") || n0.equals("mp4") || n0.equals("gif"));
                    file = K;
                } else {
                    bf8 bf8Var = photoViewer4.i7;
                    if (bf8Var != null) {
                        file = bf8Var.b(photoViewer4.O4);
                        PhotoViewer photoViewer6 = this.b;
                        a = photoViewer6.i7.a(photoViewer6.O4);
                    } else {
                        file = null;
                        r13 = 0;
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(tc4.A(4), file.getName());
                }
                y57 y57Var8 = this.b.S4;
                objArr = y57Var8 == null && y57Var8.D3();
                if (objArr != false) {
                    TLRPC.Document document = y57.n1(this.b.S4.k) != null ? y57.n1(this.b.S4.k).document : null;
                    if (document != null) {
                        tc4.H(this.b.U);
                        file2 = tc4.L(document, false);
                        if (file2 == null || !file2.exists()) {
                            tc4.H(this.b.U);
                            file2 = tc4.L(document, true);
                        }
                    }
                }
                if (objArr == true) {
                    if (file == null || !file.exists()) {
                        this.b.d2();
                        return;
                    } else {
                        MediaController.h0(file.toString(), this.b.E, r13, null, null, new ad8(this, r13, true ? (byte) 1 : (byte) 0));
                        return;
                    }
                }
                if (file == null || !file.exists() || file2 == null || !file2.exists()) {
                    this.b.d2();
                    return;
                } else {
                    MediaController.g0(file.toString(), file2.toString(), this.b.E, new wc8(this, b));
                    return;
                }
            }
            if ((y57.n1(y57Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && y57.n1(this.b.S4.k).webpage != null && y57.n1(this.b.S4.k).webpage.document == null) {
                PhotoViewer photoViewer7 = this.b;
                TLObject m0 = photoViewer7.m0(photoViewer7.O4, null);
                tc4.H(this.b.U);
                file = tc4.L(m0, true);
                if (!file.exists()) {
                    file = new File(tc4.A(4), file.getName());
                }
            } else {
                tc4.H(this.b.U);
                file = tc4.M(this.b.S4.k);
            }
            a = this.b.S4.G4();
            r13 = a;
            if (file != null) {
                file = new File(tc4.A(4), file.getName());
            }
            y57 y57Var82 = this.b.S4;
            if (y57Var82 == null) {
            }
            if (objArr != false) {
            }
            if (objArr == true) {
            }
        } else {
            if (i == 24) {
                th2 t = th2.t();
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr = PhotoViewer.d9;
                t.T(photoViewer8.j0());
                this.b.H0.performClick();
                return;
            }
            if (i == 3) {
                PhotoViewer photoViewer9 = this.b;
                if (photoViewer9.D5 != 0) {
                    photoViewer9.r4 = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", this.b.D5);
                    jn6 jn6Var = new jn6(bundle, null);
                    PhotoViewer photoViewer10 = this.b;
                    cv1 cv1Var3 = photoViewer10.k4;
                    if (cv1Var3 != null) {
                        jn6Var.c = cv1Var3.r8;
                    }
                    photoViewer10.A(false, false);
                    Activity activity = this.b.E;
                    if (activity instanceof LaunchActivity) {
                        ((LaunchActivity) activity).u0(jn6Var, false, true);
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
                    y57 y57Var9 = photoViewer11.S4;
                    if (y57Var9 != null) {
                        j = y57Var9.A0();
                    }
                    if (fg3.B(j)) {
                        bundle2.putInt("enc_id", fg3.h(j));
                    } else if (fg3.D(j)) {
                        bundle2.putLong("user_id", j);
                    } else {
                        TLRPC.Chat M03 = ce7.s1(this.b.U).M0(Long.valueOf(-j));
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
                    ep7.f(this.b.U).k(ep7.s, new Object[0]);
                    Activity activity2 = this.b.E;
                    if (activity2 instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) activity2;
                        boolean z11 = launchActivity.R() > 1 || gl.P1();
                        cv1 cv1Var4 = new cv1(bundle2);
                        ef8 ef8Var2 = this.b.d;
                        if (ef8Var2 != null) {
                            ef8Var2.Y(cv1Var4);
                        }
                        launchActivity.u0(cv1Var4, z11, true);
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
                if (photoViewer13.l4 == null || photoViewer13.d == null || (y57Var4 = photoViewer13.S4) == null || (message = y57Var4.k) == null) {
                    return;
                }
                if (!TextUtils.isEmpty(message.attachPath)) {
                    str4 = this.b.S4.k.attachPath;
                    if (!TextUtils.isEmpty(str4)) {
                    }
                }
                str4 = null;
                if (TextUtils.isEmpty(str4)) {
                    tc4.H(this.b.U);
                    File O = tc4.O(this.b.S4.k);
                    if (O != null && O.exists()) {
                        str4 = O.getAbsolutePath();
                    }
                }
                String str6 = str4;
                if (TextUtils.isEmpty(str6)) {
                    return;
                }
                cv1 cv1Var5 = this.b.k4;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new rp6(0, str6, 0, false, 0, 0));
                this.b.o1(arrayList3, 0, 11, false, new dd8(), cv1Var5);
                this.b.U(null, null, false, null);
                this.b.u1();
                ax2.e().T = null;
                return;
            }
            if (i == 4) {
                PhotoViewer photoViewer14 = this.b;
                y57 y57Var10 = photoViewer14.S4;
                if (y57Var10 == null || !(photoViewer14.E instanceof LaunchActivity)) {
                    return;
                }
                if (!y57Var10.r1) {
                    long A02 = y57Var10.A0();
                    if (fg3.y(A02)) {
                        z2 = fd2.V(ce7.s1(this.b.U).M0(Long.valueOf(-A02)));
                        PhotoViewer photoViewer15 = this.b;
                        ((LaunchActivity) photoViewer15.E).N0(photoViewer15.S4.K1);
                        arrayList = new ArrayList(1);
                        PhotoViewer photoViewer16 = this.b;
                        cv1Var = photoViewer16.k4;
                        if (cv1Var == null) {
                            str3 = "AllNPhotos";
                            t57Var = cv1Var.S6(photoViewer16.S4.c1());
                        } else {
                            str3 = "AllNPhotos";
                            t57Var = null;
                        }
                        if (t57Var == null) {
                            arrayList.addAll(t57Var.d);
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
                            dk3 dk3Var = new dk3(bundle3);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(this.b.S4);
                            PhotoViewer photoViewer17 = this.b;
                            dk3Var.E2 = new n68(this, arrayList4, photoViewer17.k4, (byte) 2);
                            ((LaunchActivity) photoViewer17.E).u0(dk3Var, false, true);
                            this.b.A(false, false);
                            return;
                        }
                        for (int i5 = 0; i5 < arrayList.size(); i5++) {
                            if (!((y57) arrayList.get(i5)).Q3() || ((y57) arrayList.get(i5)).G4()) {
                                z3 = false;
                                break;
                            }
                        }
                        z3 = true;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this.b.E, this.a);
                        alertDialog$Builder2.k(sc6.M0(2131750537, "ForwardGroupMedia"));
                        alertDialog$Builder2.f(sc6.M0(2131750536, "ForwardGroupMediaMessage"));
                        alertDialog$Builder2.a.J = pqb.gh;
                        alertDialog$Builder2.g(z3 ? sc6.M0(2131743786, "ThisPhoto") : sc6.M0(2131743787, "ThisMedia"), new ed(this) { // from class: xc8
                            public final /* synthetic */ fd8 b;

                            {
                                this.b = this;
                            }

                            @Override // ed
                            public final void w(hd hdVar2, int i42) {
                                File N;
                                byte b3 = b;
                                fd8 fd8Var = this.b;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList32 = new ArrayList(1);
                                        PhotoViewer photoViewer42 = fd8Var.b;
                                        arrayList32.add(photoViewer42.S4);
                                        photoViewer42.j2(arrayList32);
                                        break;
                                    default:
                                        PhotoViewer photoViewer52 = fd8Var.b;
                                        y57 y57Var72 = photoViewer52.S4;
                                        if (y57Var72 != null) {
                                            File file3 = null;
                                            if ((y57.n1(y57Var72.k) instanceof TLRPC.TL_messageMediaWebPage) && y57.n1(photoViewer52.S4.k).webpage != null && y57.n1(photoViewer52.S4.k).webpage.document == null) {
                                                TLObject m02 = photoViewer52.m0(photoViewer52.O4, null);
                                                tc4.H(photoViewer52.U);
                                                N = tc4.K(m02, null, true, true);
                                            } else {
                                                tc4.H(photoViewer52.U);
                                                N = tc4.N(photoViewer52.S4.k, false, true);
                                            }
                                            boolean K4 = y57.K4(photoViewer52.S4.k);
                                            boolean D3 = photoViewer52.S4.D3();
                                            if (D3) {
                                                TLRPC.Document document2 = y57.n1(photoViewer52.S4.k) != null ? y57.n1(photoViewer52.S4.k).document : null;
                                                if (document2 != null) {
                                                    tc4.H(photoViewer52.U);
                                                    File K2 = tc4.K(document2, null, false, true);
                                                    if (K2 == null || !K2.exists()) {
                                                        tc4.H(photoViewer52.U);
                                                        file3 = tc4.K(document2, null, true, true);
                                                    } else {
                                                        file3 = K2;
                                                    }
                                                }
                                            }
                                            if (!D3) {
                                                if (N != null && N.exists()) {
                                                    MediaController.h0(N.toString(), photoViewer52.E, K4 ? 1 : 0, null, null, new ad8(fd8Var, K4, (byte) 0));
                                                    break;
                                                } else {
                                                    photoViewer52.d2();
                                                    break;
                                                }
                                            } else if (N != null && N.exists() && file3 != null && file3.exists()) {
                                                MediaController.g0(N.toString(), file3.toString(), photoViewer52.E, new wc8(fd8Var, (byte) 1));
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
                        alertDialog$Builder2.j(z3 ? sc6.G(arrayList.size(), str3, new Object[0]) : sc6.G(arrayList.size(), "AllNMedia", new Object[0]), new ka8(this, arrayList, (byte) 4));
                        alertDialog$Builder2.h(sc6.M0(2131752562, "Cancel"), new gw7((byte) 21));
                        hd hdVar2 = alertDialog$Builder2.a;
                        hdVar2.j(this.b.y0(pqb.lh));
                        hdVar2.show();
                        View c2 = hdVar2.c(-3);
                        if (c2 instanceof TextView) {
                            int i6 = pqb.q7;
                            nrb.X((TextView) c2, i6, this.b.w2);
                            c2.setBackground(pqb.H0(gl.M(3.0f), this.b.y0(i6)));
                            ViewGroup viewGroup2 = hdVar2.u0;
                            if ((viewGroup2 instanceof LinearLayout) && ((LinearLayout) viewGroup2).getOrientation() == 1) {
                                c2.bringToFront();
                            }
                        }
                        hdVar2.o(this.b.y0(pqb.Yg));
                        return;
                    }
                }
                z2 = false;
                PhotoViewer photoViewer152 = this.b;
                ((LaunchActivity) photoViewer152.E).N0(photoViewer152.S4.K1);
                arrayList = new ArrayList(1);
                PhotoViewer photoViewer162 = this.b;
                cv1Var = photoViewer162.k4;
                if (cv1Var == null) {
                }
                if (t57Var == null) {
                }
                if (!z2) {
                }
                if (arrayList.size() > 1) {
                }
            } else {
                if (i == 18) {
                    PhotoViewer photoViewer18 = this.b;
                    Drawable[] drawableArr2 = PhotoViewer.d9;
                    photoViewer18.i1();
                    return;
                }
                if (i == 26) {
                    PhotoViewer photoViewer19 = this.b;
                    if (photoViewer19.E == null || (ef8Var = photoViewer19.d) == null) {
                        return;
                    }
                    ef8Var.I();
                    this.b.A(true, false);
                    return;
                }
                if (i != 7) {
                    if (i == 9 || i == 16) {
                        PhotoViewer photoViewer20 = this.b;
                        Drawable[] drawableArr3 = PhotoViewer.d9;
                        photoViewer20.e1();
                        return;
                    }
                    if (i == 10) {
                        try {
                            PhotoViewer photoViewer21 = this.b;
                            if (photoViewer21.s4) {
                                n01.u(photoViewer21.E, y57.n1(photoViewer21.S4.k).webpage.url);
                                this.b.A(false, false);
                                return;
                            }
                            y57 y57Var11 = photoViewer21.S4;
                            if (y57Var11 == null) {
                                bf8 bf8Var2 = photoViewer21.i7;
                                if (bf8Var2 != null) {
                                    boolean u2 = gl.u2(bf8Var2.d(photoViewer21.O4), this.b.E);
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
                            kqb kqbVar = this.a;
                            if (!y57Var11.G4() && !this.b.S4.Q3() && !this.b.S4.s4()) {
                                z4 = false;
                            }
                            boolean s2 = gl.s2(y57Var11, activity3, kqbVar, z4);
                            PhotoViewer photoViewer23 = this.b;
                            if (s2) {
                                photoViewer23.A(false, false);
                                return;
                            } else {
                                photoViewer23.d2();
                                return;
                            }
                        } catch (Exception e) {
                            yc4.f(e);
                            return;
                        }
                    }
                    if (i == 11 || i == 13) {
                        PhotoViewer photoViewer24 = this.b;
                        if (photoViewer24.E == null || (y57Var = photoViewer24.S4) == null) {
                            return;
                        }
                        boolean z12 = y57.n1(y57Var.k) instanceof TLRPC.TL_messageMediaPhoto;
                        y57 y57Var12 = this.b.S4;
                        if (z12) {
                            tLObject = y57.n1(y57Var12.k).photo;
                        } else if (!(y57.n1(y57Var12.k) instanceof TLRPC.TL_messageMediaDocument)) {
                            return;
                        } else {
                            tLObject = y57.n1(this.b.S4.k).document;
                        }
                        TLObject tLObject2 = tLObject;
                        PhotoViewer photoViewer25 = this.b;
                        PhotoViewer photoViewer26 = this.b;
                        photoViewer25.U3 = new ed8(this, photoViewer26.E, photoViewer26.S4, tLObject2, this.a);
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
                            if (PhotoViewer.k9 != null) {
                                PhotoViewer.k9.L();
                            }
                            this.b.J3 = true;
                            PhotoViewer.k9 = PhotoViewer.j9;
                            PhotoViewer.j9 = null;
                            PhotoViewer photoViewer28 = this.b;
                            photoViewer28.e = false;
                            photoViewer28.f = false;
                            ff8 ff8Var = photoViewer28.c5;
                            if (ff8Var != null) {
                                ImageReceiver imageReceiver = ff8Var.a;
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
                            tc4.H(photoViewer30.U).d(this.b.S4.F0());
                            this.b.w1(false);
                            this.b.j0.setTag(r2);
                            this.b.j0.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (i == 12) {
                        PhotoViewer photoViewer31 = this.b;
                        y57 y57Var13 = photoViewer31.S4;
                        if (y57Var13 != null) {
                            TLRPC.Document F0 = y57Var13.F0();
                            PhotoViewer photoViewer32 = this.b;
                            cv1 cv1Var6 = photoViewer32.k4;
                            if (cv1Var6 == null || (pr1Var = cv1Var6.a0) == null) {
                                ot6.d0(photoViewer32.U).c(F0, (int) (System.currentTimeMillis() / 1000), true);
                            } else {
                                pr1Var.i(F0);
                            }
                            ce7.s1(this.b.U).E4(this.b.S4, F0);
                        } else {
                            bf8 bf8Var3 = photoViewer31.i7;
                            if (bf8Var3 == null) {
                                return;
                            }
                            TLObject d = bf8Var3.d(photoViewer31.O4);
                            if (d instanceof TLRPC.Document) {
                                TLRPC.Document document2 = (TLRPC.Document) d;
                                ot6.d0(this.b.U).c(document2, (int) (System.currentTimeMillis() / 1000), true);
                                ce7.s1(this.b.U).E4(this.b.i7.g(), document2);
                            }
                        }
                        af8 af8Var = this.b.f0;
                        if (af8Var != null) {
                            e31.a0(af8Var, this.a).o(d31.E, this.a).j();
                            return;
                        }
                        return;
                    }
                    if (i != 14) {
                        if (i == 15) {
                            tc4.H(this.b.U);
                            io5 io5Var6 = this.b.Z4;
                            File K2 = tc4.K(io5Var6 == null ? null : io5Var6.f, PhotoViewer.n0(io5Var6), true, true);
                            PhotoViewer photoViewer33 = this.b;
                            boolean z13 = photoViewer33.Z4.p == 2;
                            if (z13) {
                                tc4.H(photoViewer33.U);
                                io5 io5Var7 = this.b.Y4;
                                str = tc4.K(io5Var7 == null ? null : io5Var7.f, PhotoViewer.n0(io5Var7), true, true).getAbsolutePath();
                            } else {
                                str = null;
                            }
                            this.b.d.g(K2.getAbsolutePath(), str, z13);
                            return;
                        }
                        if (i == 19) {
                            PhotoViewer photoViewer34 = this.b;
                            int i7 = photoViewer34.P4;
                            if (i7 < 0 || i7 >= photoViewer34.X6.size()) {
                                return;
                            }
                            PhotoViewer photoViewer35 = this.b;
                            y57 y57Var14 = (y57) photoViewer35.X6.get(photoViewer35.P4);
                            this.b.m5 = true;
                            final byte b4 = true ? (byte) 1 : (byte) 0;
                            gl.e3(new Runnable(this) { // from class: bd8
                                public final /* synthetic */ fd8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    fd8 fd8Var = this.b;
                                    switch (b5) {
                                        case 0:
                                            r7 r7Var = fd8Var.b.p0;
                                            if (r7Var != null) {
                                                r7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = fd8Var.b;
                                            photoViewer36.p0.u(19);
                                            photoViewer36.p0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = fd8Var.b;
                                            photoViewer37.p0.S(19);
                                            photoViewer37.p0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.F2();
                            ce7.s1(this.b.U).j4.L(y57Var14, new nc8(this.b, b3));
                            return;
                        }
                        if (i == 20) {
                            this.b.m5 = false;
                            final byte b5 = 2;
                            gl.e3(new Runnable(this) { // from class: bd8
                                public final /* synthetic */ fd8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    fd8 fd8Var = this.b;
                                    switch (b52) {
                                        case 0:
                                            r7 r7Var = fd8Var.b.p0;
                                            if (r7Var != null) {
                                                r7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = fd8Var.b;
                                            photoViewer36.p0.u(19);
                                            photoViewer36.p0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = fd8Var.b;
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
                            cic cicVar = this.b.k7;
                            if (cicVar != null) {
                                cicVar.d();
                                return;
                            }
                            return;
                        }
                        if (i != 22) {
                            if (i == 23) {
                                PhotoViewer photoViewer36 = this.b;
                                io5 io5Var8 = photoViewer36.Y4;
                                TLRPC.Photo photo2 = ((io5Var8 == null || (photo = io5Var8.l) == null) && ((io5Var = photoViewer36.Z4) == null || (photo = io5Var.l) == null)) ? null : photo;
                                if (photo2 != null) {
                                    ij.G(photoViewer36.U, photoViewer36.y5, new g63(), photoViewer36.E, photo2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        PhotoViewer photoViewer37 = this.b;
                        boolean z14 = !photoViewer37.Z2;
                        photoViewer37.Z2 = z14;
                        bic.m0(photoViewer37.S4, z14);
                        PhotoViewer photoViewer38 = this.b;
                        bic bicVar = photoViewer38.G2;
                        if (bicVar != null) {
                            bicVar.r0(photoViewer38.Z2);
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
                    TLRPC.PhotoSize v = tc4.v(800, photo3.sizes);
                    TLRPC.PhotoSize v2 = tc4.v(90, photo3.sizes);
                    pdc h = pdc.h(this.b.U);
                    PhotoViewer photoViewer42 = this.b;
                    if (photoViewer42.y5 == h.n) {
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = photo3.id;
                        tL_inputPhoto.access_hash = photo3.access_hash;
                        tL_inputPhoto.file_reference = photo3.file_reference;
                        ConnectionsManager.getInstance(this.b.U).sendRequest(tL_photos_updateProfilePhoto, new j75(this, h, photo3, (byte) 29));
                        TLRPC.User X1 = ce7.s1(this.b.U).X1(Long.valueOf(h.n));
                        if (X1 != null) {
                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                            userProfilePhoto.photo_id = photo3.id;
                            userProfilePhoto.dc_id = photo3.dc_id;
                            userProfilePhoto.photo_small = v2.location;
                            userProfilePhoto.photo_big = v.location;
                            h.v(X1);
                            h.u(true);
                            ep7.f(this.b.U).k(ep7.j0, new Object[0]);
                        }
                    } else {
                        TLRPC.Chat M04 = ce7.s1(photoViewer42.U).M0(Long.valueOf(-this.b.y5));
                        if (M04 == null) {
                            return;
                        }
                        TLRPC.TL_inputChatPhoto tL_inputChatPhoto = new TLRPC.TL_inputChatPhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto2 = new TLRPC.TL_inputPhoto();
                        tL_inputChatPhoto.id = tL_inputPhoto2;
                        tL_inputPhoto2.id = photo3.id;
                        tL_inputPhoto2.access_hash = photo3.access_hash;
                        tL_inputPhoto2.file_reference = photo3.file_reference;
                        ce7.s1(this.b.U).z(-this.b.y5, tL_inputChatPhoto, null, null, null, 0.0d, null, null, null, null);
                        TLRPC.ChatPhoto chatPhoto = M04.photo;
                        chatPhoto.dc_id = photo3.dc_id;
                        chatPhoto.photo_small = v2.location;
                        chatPhoto.photo_big = v.location;
                        ep7.f(this.b.U).k(2, 2);
                    }
                    this.b.g7 = io5.i(v, photo3);
                    PhotoViewer photoViewer43 = this.b;
                    photoViewer43.e7.remove(photoViewer43.O4);
                    this.b.e7.add(0, photo3);
                    PhotoViewer photoViewer44 = this.b;
                    io5 io5Var9 = (io5) photoViewer44.Z6.get(photoViewer44.O4);
                    PhotoViewer photoViewer45 = this.b;
                    photoViewer45.Z6.remove(photoViewer45.O4);
                    this.b.Z6.add(0, io5Var9);
                    PhotoViewer photoViewer46 = this.b;
                    io5 io5Var10 = (io5) photoViewer46.a7.get(photoViewer46.O4);
                    PhotoViewer photoViewer47 = this.b;
                    photoViewer47.a7.remove(photoViewer47.O4);
                    this.b.a7.add(0, io5Var10);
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
                    ld7 U0 = ce7.s1(this.b.U).U0(this.b.y5);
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
                    ue5 ue5Var = this.b.m1;
                    ue5Var.d.clear();
                    ue5Var.e.clear();
                    ue5Var.c.clear();
                    this.b.m1.b();
                    PhotoViewer photoViewer53 = this.b;
                    photoViewer53.o1.m(photoViewer53.y5, photoViewer53.Z4 == photoViewer53.Y4 ? null : 1, 22);
                    gl.e3(new Runnable(this) { // from class: bd8
                        public final /* synthetic */ fd8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b;
                            fd8 fd8Var = this.b;
                            switch (b52) {
                                case 0:
                                    r7 r7Var = fd8Var.b.p0;
                                    if (r7Var != null) {
                                        r7Var.u(14);
                                        break;
                                    }
                                    break;
                                case 1:
                                    PhotoViewer photoViewer362 = fd8Var.b;
                                    photoViewer362.p0.u(19);
                                    photoViewer362.p0.S(20);
                                    break;
                                default:
                                    PhotoViewer photoViewer372 = fd8Var.b;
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
                y57 y57Var15 = photoViewer54.S4;
                if (y57Var15 != null && !y57Var15.r1) {
                    long A03 = y57Var15.A0();
                    if (fg3.y(A03)) {
                        z = fd2.T(ce7.s1(this.b.U).M0(Long.valueOf(-A03)));
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(this.b.E);
                        c0 = this.b.d.c0();
                        if (c0 == null) {
                            alertDialog$Builder3.k(sc6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                            alertDialog$Builder3.f(c0);
                        } else {
                            PhotoViewer photoViewer55 = this.b;
                            if (photoViewer55.s4 || (!((io5Var2 = photoViewer55.Z4) == null || io5Var2 == photoViewer55.Y4) || ((y57Var2 = photoViewer55.S4) != null && y57Var2.G4()))) {
                                alertDialog$Builder3.k(sc6.M0(2131754068, "AreYouSureDeleteVideoTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(sc6.Y(2131754069, "AreYouSureDeleteVideoEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(sc6.Y(2131754070, "AreYouSureDeleteVideo", new Object[0]));
                                }
                            } else {
                                y57 y57Var16 = this.b.S4;
                                if (y57Var16 == null || !y57Var16.q3()) {
                                    alertDialog$Builder3.k(sc6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(sc6.Y(2131754080, "AreYouSureDeletePhotoEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(sc6.Y(2131754081, "AreYouSureDeletePhoto", new Object[0]));
                                    }
                                } else {
                                    alertDialog$Builder3.k(sc6.M0(2131754082, "AreYouSureDeleteGIFTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(sc6.Y(2131754083, "AreYouSureDeleteGIFEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(sc6.Y(2131754084, "AreYouSureDeleteGIF", new Object[0]));
                                    }
                                }
                            }
                        }
                        boolean[] zArr = new boolean[1];
                        y57Var3 = this.b.S4;
                        if (y57Var3 != null && !y57Var3.r1) {
                            A0 = y57Var3.A0();
                            if (!fg3.B(A0)) {
                                boolean D = fg3.D(A0);
                                int i9 = this.b.U;
                                if (D) {
                                    user = ce7.s1(i9).X1(Long.valueOf(A0));
                                    M0 = null;
                                } else {
                                    M0 = ce7.s1(i9).M0(Long.valueOf(-A0));
                                    user = null;
                                }
                                if (user != null || !fd2.T(M0)) {
                                    int currentTime = ConnectionsManager.getInstance(this.b.U).getCurrentTime();
                                    int i10 = this.b.U;
                                    int i11 = user != null ? ce7.s1(i10).U2 : ce7.s1(i10).T2;
                                    if ((user != null && user.id != pdc.h(this.b.U).e()) || M0 != null) {
                                        boolean z15 = user != null && ce7.s1(this.b.U).V2;
                                        y57 y57Var17 = this.b.S4;
                                        TLRPC.MessageAction messageAction = y57Var17.k.action;
                                        if ((messageAction == null || (messageAction instanceof TLRPC.TL_messageActionEmpty)) && ((y57Var17.N3() || z15 || fd2.N(M0)) && currentTime - this.b.S4.k.date <= i11)) {
                                            FrameLayout frameLayout = new FrameLayout(this.b.E);
                                            bh2 bh2Var = new bh2(1, this.a, this.b.E);
                                            bh2Var.setBackgroundDrawable(pqb.L0(false));
                                            if (M0 != null) {
                                                edVar = null;
                                                bh2Var.e(sc6.M0(2131751497, "DeleteForAll"), "", false, false, false);
                                                str2 = "Cancel";
                                                i2 = 2131752562;
                                            } else {
                                                edVar = null;
                                                Object[] objArr2 = {cec.j(user)};
                                                str2 = "Cancel";
                                                i2 = 2131752562;
                                                bh2Var.e(sc6.Y(2131751496, "DeleteForUser", objArr2), "", false, false, false);
                                            }
                                            bh2Var.setPadding(sc6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, sc6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                                            frameLayout.addView(bh2Var, que.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                            bh2Var.setOnClickListener(new ce(zArr, (byte) 12));
                                            alertDialog$Builder3.n(frameLayout);
                                            alertDialog$Builder3.a.H = (byte) 9;
                                            alertDialog$Builder3.j(sc6.M0(2131751555, "Delete"), new ka8(this, zArr, (byte) 5));
                                            alertDialog$Builder3.g(sc6.M0(i2, str2), edVar);
                                            hd hdVar3 = alertDialog$Builder3.a;
                                            this.b.b2(alertDialog$Builder3);
                                            textView = (TextView) hdVar3.c(-1);
                                            if (textView != null) {
                                                nrb.X(textView, pqb.q7, this.b.w2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        i2 = 2131752562;
                        str2 = "Cancel";
                        edVar = null;
                        alertDialog$Builder3.j(sc6.M0(2131751555, "Delete"), new ka8(this, zArr, (byte) 5));
                        alertDialog$Builder3.g(sc6.M0(i2, str2), edVar);
                        hd hdVar32 = alertDialog$Builder3.a;
                        this.b.b2(alertDialog$Builder3);
                        textView = (TextView) hdVar32.c(-1);
                        if (textView != null) {
                        }
                    }
                }
                z = false;
                AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(this.b.E);
                c0 = this.b.d.c0();
                if (c0 == null) {
                }
                boolean[] zArr2 = new boolean[1];
                y57Var3 = this.b.S4;
                if (y57Var3 != null) {
                    A0 = y57Var3.A0();
                    if (!fg3.B(A0)) {
                    }
                }
                i2 = 2131752562;
                str2 = "Cancel";
                edVar = null;
                alertDialog$Builder32.j(sc6.M0(2131751555, "Delete"), new ka8(this, zArr2, (byte) 5));
                alertDialog$Builder32.g(sc6.M0(i2, str2), edVar);
                hd hdVar322 = alertDialog$Builder32.a;
                this.b.b2(alertDialog$Builder32);
                textView = (TextView) hdVar322.c(-1);
                if (textView != null) {
                }
            }
        }
    }
}
