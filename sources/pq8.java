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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pq8 extends d6 {
    public final /* synthetic */ f6c a;
    public final /* synthetic */ PhotoViewer b;

    public pq8(PhotoViewer photoViewer, f6c f6cVar) {
        this.b = photoViewer;
        this.a = f6cVar;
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
                kj4.H(photoViewer.X);
                qy5 qy5Var = photoViewer.c5;
                File L = kj4.L(qy5Var == null ? null : qy5Var.f, PhotoViewer.n0(qy5Var), photoViewer.B5 != 0 || photoViewer.D5, true);
                File file = new File(kj4.A(4), L.getName());
                kj4.H(photoViewer.X);
                qy5 qy5Var2 = photoViewer.c5;
                File L2 = kj4.L(qy5Var2 != null ? qy5Var2.f : null, PhotoViewer.n0(qy5Var2), false, true);
                if (!L.exists() && !file.exists() && !L2.exists()) {
                    return false;
                }
            } else if (photoViewer.m7 == null) {
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x03d6, code lost:
    
        if (fr1.t(r0) != false) goto L196;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0898  */
    /* JADX WARN: Removed duplicated region for block: B:343:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0221  */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v19 */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        ug7 ug7Var;
        TLObject tLObject;
        qy5 qy5Var;
        TLRPC.Photo photo;
        String str;
        ot1 ot1Var;
        View findViewWithTag;
        boolean z;
        CharSequence c0;
        qy5 qy5Var2;
        ug7 ug7Var2;
        ug7 ug7Var3;
        int i2;
        String str2;
        wd wdVar;
        TextView textView;
        long A0;
        TLRPC.Chat M0;
        TLRPC.User user;
        int i3;
        ps8 ps8Var;
        boolean z2;
        ArrayList arrayList;
        pg7 Z6;
        boolean z3;
        ug7 ug7Var4;
        TLRPC.Message message;
        String str3;
        String str4;
        pg7 pg7Var;
        File file;
        ?? r13;
        boolean a;
        Object[] objArr;
        boolean z4 = true;
        z4 = true;
        z4 = true;
        if (i == -1) {
            sr8 sr8Var = this.b.P1;
            if (sr8Var == null || !sr8Var.j0()) {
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
            if (photoViewer2.m7 != null && !photoViewer2.o2) {
                return;
            }
            if ((Build.VERSION.SDK_INT <= 28 || g31.b) && photoViewer2.H.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.b.H.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
            final ArrayList arrayList2 = new ArrayList(1);
            PhotoViewer photoViewer3 = this.b;
            zw1 zw1Var = photoViewer3.n4;
            if (zw1Var != null) {
                str4 = "ThisPhoto";
                pg7Var = zw1Var.Z6(photoViewer3.V4.d1());
            } else {
                str4 = "ThisPhoto";
                pg7Var = null;
            }
            if (pg7Var != null) {
                arrayList2.addAll(pg7Var.d);
            } else {
                arrayList2.add(this.b.V4);
            }
            if (arrayList2.size() > 1) {
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ug7 ug7Var5 = (ug7) arrayList2.get(i4);
                    if (ug7Var5.I3()) {
                        z7 = true;
                    } else if (ug7Var5.M4()) {
                        z5 = true;
                    } else {
                        z6 = true;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.H, this.a);
                alertDialog$Builder.k(on6.M0(2131745545, "SaveGroupMedia"));
                alertDialog$Builder.f(on6.M0(2131745544, "SaveGroupMediaMessage"));
                alertDialog$Builder.a.M = j6c.Yg;
                ug7 ug7Var6 = this.b.V4;
                String M02 = (ug7Var6 == null || !ug7Var6.M4() || this.b.V4.I3()) ? on6.M0(2131743661, str4) : on6.M0(2131743662, "ThisMedia");
                final byte b2 = true ? (byte) 1 : (byte) 0;
                alertDialog$Builder.g(M02, new wd(this) { // from class: hq8
                    public final /* synthetic */ pq8 b;

                    {
                        this.b = this;
                    }

                    @Override // wd
                    public final void p(ee eeVar, int i5) {
                        File O;
                        byte b3 = b2;
                        pq8 pq8Var = this.b;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList3 = new ArrayList(1);
                                PhotoViewer photoViewer4 = pq8Var.b;
                                arrayList3.add(photoViewer4.V4);
                                photoViewer4.j2(arrayList3);
                                break;
                            default:
                                PhotoViewer photoViewer5 = pq8Var.b;
                                ug7 ug7Var7 = photoViewer5.V4;
                                if (ug7Var7 != null) {
                                    File file3 = null;
                                    if ((ug7.o1(ug7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && ug7.o1(photoViewer5.V4.k).webpage != null && ug7.o1(photoViewer5.V4.k).webpage.document == null) {
                                        TLObject m0 = photoViewer5.m0(photoViewer5.R4, null);
                                        kj4.H(photoViewer5.X);
                                        O = kj4.L(m0, null, true, true);
                                    } else {
                                        kj4.H(photoViewer5.X);
                                        O = kj4.O(photoViewer5.V4.k, false, true);
                                    }
                                    boolean Q4 = ug7.Q4(photoViewer5.V4.k);
                                    boolean I3 = photoViewer5.V4.I3();
                                    if (I3) {
                                        TLRPC.Document document = ug7.o1(photoViewer5.V4.k) != null ? ug7.o1(photoViewer5.V4.k).document : null;
                                        if (document != null) {
                                            kj4.H(photoViewer5.X);
                                            File L = kj4.L(document, null, false, true);
                                            if (L == null || !L.exists()) {
                                                kj4.H(photoViewer5.X);
                                                file3 = kj4.L(document, null, true, true);
                                            } else {
                                                file3 = L;
                                            }
                                        }
                                    }
                                    if (!I3) {
                                        if (O != null && O.exists()) {
                                            MediaController.b0(O.toString(), photoViewer5.H, Q4 ? 1 : 0, null, null, new kq8(pq8Var, Q4, (byte) 0));
                                            break;
                                        } else {
                                            photoViewer5.d2();
                                            break;
                                        }
                                    } else if (O != null && O.exists() && file3 != null && file3.exists()) {
                                        MediaController.a0(O.toString(), file3.toString(), photoViewer5.H, new gq8(pq8Var, (byte) 1));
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
                String G = (z5 || z7) ? on6.G(arrayList2.size(), "AllNMedia", new Object[0]) : on6.G(arrayList2.size(), "AllNPhotos", new Object[0]);
                final boolean z8 = z5;
                final boolean z9 = z6;
                final boolean z10 = z7;
                alertDialog$Builder.j(G, new wd() { // from class: mq8
                    /* JADX WARN: Type inference failed for: r1v0, types: [iq8] */
                    @Override // wd
                    public final void p(ee eeVar, int i5) {
                        File O;
                        final pq8 pq8Var = pq8.this;
                        PhotoViewer photoViewer4 = pq8Var.b;
                        final byte b3 = 1;
                        final int[] iArr = new int[1];
                        final int[] iArr2 = new int[1];
                        final boolean z11 = z8;
                        final boolean z12 = z9;
                        final boolean z13 = z10;
                        final ?? r1 = new Runnable() { // from class: iq8
                            @Override // java.lang.Runnable
                            public final void run() {
                                int[] iArr3 = iArr2;
                                int i6 = iArr3[0] + 1;
                                iArr3[0] = i6;
                                int i7 = iArr[0];
                                if (i6 == i7) {
                                    ls8 ls8Var = pq8.this.b.i0;
                                    boolean z14 = z11;
                                    int i8 = (z12 ? 1 : 0) + (z14 ? 1 : 0);
                                    boolean z15 = z13;
                                    new d51(ls8Var, null).m(i8 + (z15 ? 1 : 0) > 1 ? c51.w : z15 ? i7 > 1 ? c51.s : c51.r : z14 ? i7 > 1 ? c51.n : c51.h : i7 > 1 ? c51.f : c51.e, i7, -115203550, -1, null).j();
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
                            ug7 ug7Var7 = (ug7) arrayList3.get(i6);
                            if (ug7Var7 != null) {
                                File file3 = null;
                                if ((ug7.o1(ug7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && ug7.o1(ug7Var7.k).webpage != null && ug7.o1(ug7Var7.k).webpage.document == null) {
                                    kj4.H(photoViewer4.X);
                                    O = kj4.L(photoViewer4.m0(photoViewer4.R4, null), null, true, true);
                                } else {
                                    kj4.H(photoViewer4.X);
                                    O = kj4.O(ug7Var7.k, false, true);
                                }
                                boolean Q4 = ug7.Q4(ug7Var7.k);
                                boolean I3 = ug7Var7.I3();
                                if (I3) {
                                    TLRPC.Document document = ug7.o1(ug7Var7.k) != null ? ug7.o1(ug7Var7.k).document : null;
                                    if (document != null) {
                                        kj4.H(photoViewer4.X);
                                        File L = kj4.L(document, null, false, true);
                                        if (L == null || !L.exists()) {
                                            kj4.H(photoViewer4.X);
                                            file3 = kj4.L(document, null, true, true);
                                        } else {
                                            file3 = L;
                                        }
                                    }
                                }
                                if (I3 && O != null && O.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    if (file3 == null || !file3.exists()) {
                                        MediaController.b0(O.toString(), photoViewer4.H, 0, null, null, new yvc() { // from class: jq8
                                            @Override // yvc
                                            public final void a(Object obj) {
                                                byte b5 = b3;
                                                iq8 iq8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        cm.f3(iq8Var);
                                                        break;
                                                    case 1:
                                                        cm.f3(iq8Var);
                                                        break;
                                                    default:
                                                        cm.f3(iq8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        MediaController.a0(O.toString(), file3.toString(), photoViewer4.H, new yvc() { // from class: jq8
                                            @Override // yvc
                                            public final void a(Object obj) {
                                                byte b5 = b4;
                                                iq8 iq8Var = r1;
                                                switch (b5) {
                                                    case 0:
                                                        cm.f3(iq8Var);
                                                        break;
                                                    case 1:
                                                        cm.f3(iq8Var);
                                                        break;
                                                    default:
                                                        cm.f3(iq8Var);
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                } else if (!I3 && O != null && O.exists()) {
                                    iArr[0] = iArr[0] + 1;
                                    final byte b5 = 2;
                                    MediaController.b0(O.toString(), photoViewer4.H, Q4 ? 1 : 0, null, null, new yvc() { // from class: jq8
                                        @Override // yvc
                                        public final void a(Object obj) {
                                            byte b52 = b5;
                                            iq8 iq8Var = r1;
                                            switch (b52) {
                                                case 0:
                                                    cm.f3(iq8Var);
                                                    break;
                                                case 1:
                                                    cm.f3(iq8Var);
                                                    break;
                                                default:
                                                    cm.f3(iq8Var);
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
                alertDialog$Builder.h(on6.M0(2131752564, "Cancel"), new ce8((byte) 11));
                ee eeVar = alertDialog$Builder.a;
                eeVar.k(this.b.x0(j6c.dh));
                eeVar.show();
                View d = eeVar.d(-3);
                if (d instanceof TextView) {
                    int i5 = j6c.k7;
                    m7c.X((TextView) d, i5, this.b.z2);
                    d.setBackground(j6c.G0(cm.M(3.0f), this.b.x0(i5)));
                    ViewGroup viewGroup = eeVar.x0;
                    if ((viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getOrientation() == 1) {
                        d.bringToFront();
                    }
                }
                eeVar.p(this.b.x0(j6c.Qg));
                return;
            }
            PhotoViewer photoViewer4 = this.b;
            ug7 ug7Var7 = photoViewer4.V4;
            if (ug7Var7 == null) {
                qy5 qy5Var3 = photoViewer4.c5;
                if (qy5Var3 != null) {
                    String n0 = PhotoViewer.n0(qy5Var3);
                    kj4.H(this.b.X);
                    PhotoViewer photoViewer5 = this.b;
                    qy5 qy5Var4 = photoViewer5.c5;
                    File L = kj4.L(qy5Var4 == null ? null : qy5Var4.f, n0, photoViewer5.B5 != 0 || photoViewer5.D5, true);
                    if (L != null && !L.exists()) {
                        kj4.H(this.b.X);
                        qy5 qy5Var5 = this.b.c5;
                        L = kj4.L(qy5Var5 == null ? null : qy5Var5.f, n0, false, true);
                    }
                    if (n0 != null) {
                        n0 = n0.toLowerCase();
                    }
                    r13 = n0 != null && (n0.equals("webm") || n0.equals("mp4") || n0.equals("gif"));
                    file = L;
                } else {
                    ms8 ms8Var = photoViewer4.m7;
                    if (ms8Var != null) {
                        file = ms8Var.b(photoViewer4.R4);
                        PhotoViewer photoViewer6 = this.b;
                        a = photoViewer6.m7.a(photoViewer6.R4);
                    } else {
                        file = null;
                        r13 = 0;
                    }
                }
                if (file != null && !file.exists()) {
                    file = new File(kj4.A(4), file.getName());
                }
                ug7 ug7Var8 = this.b.V4;
                objArr = ug7Var8 == null && ug7Var8.I3();
                if (objArr != false) {
                    TLRPC.Document document = ug7.o1(this.b.V4.k) != null ? ug7.o1(this.b.V4.k).document : null;
                    if (document != null) {
                        kj4.H(this.b.X);
                        file2 = kj4.M(document, false);
                        if (file2 == null || !file2.exists()) {
                            kj4.H(this.b.X);
                            file2 = kj4.M(document, true);
                        }
                    }
                }
                if (objArr == true) {
                    if (file == null || !file.exists()) {
                        this.b.d2();
                        return;
                    } else {
                        MediaController.b0(file.toString(), this.b.H, r13, null, null, new kq8(this, r13, true ? (byte) 1 : (byte) 0));
                        return;
                    }
                }
                if (file == null || !file.exists() || file2 == null || !file2.exists()) {
                    this.b.d2();
                    return;
                } else {
                    MediaController.a0(file.toString(), file2.toString(), this.b.H, new gq8(this, b));
                    return;
                }
            }
            if ((ug7.o1(ug7Var7.k) instanceof TLRPC.TL_messageMediaWebPage) && ug7.o1(this.b.V4.k).webpage != null && ug7.o1(this.b.V4.k).webpage.document == null) {
                PhotoViewer photoViewer7 = this.b;
                TLObject m0 = photoViewer7.m0(photoViewer7.R4, null);
                kj4.H(this.b.X);
                file = kj4.M(m0, true);
                if (!file.exists()) {
                    file = new File(kj4.A(4), file.getName());
                }
            } else {
                kj4.H(this.b.X);
                file = kj4.N(this.b.V4.k);
            }
            a = this.b.V4.M4();
            r13 = a;
            if (file != null) {
                file = new File(kj4.A(4), file.getName());
            }
            ug7 ug7Var82 = this.b.V4;
            if (ug7Var82 == null) {
            }
            if (objArr != false) {
            }
            if (objArr == true) {
            }
        } else {
            if (i == 24) {
                yk2 A = yk2.A();
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                A.b0(photoViewer8.j0());
                this.b.K0.performClick();
                return;
            }
            if (i == 3) {
                PhotoViewer photoViewer9 = this.b;
                if (photoViewer9.G5 != 0) {
                    photoViewer9.u4 = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("dialog_id", this.b.G5);
                    uy6 uy6Var = new uy6(bundle, null);
                    PhotoViewer photoViewer10 = this.b;
                    zw1 zw1Var2 = photoViewer10.n4;
                    if (zw1Var2 != null) {
                        uy6Var.c = zw1Var2.v8;
                    }
                    photoViewer10.A(false, false);
                    Activity activity = this.b.H;
                    if (activity instanceof LaunchActivity) {
                        ((LaunchActivity) activity).u0(uy6Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 5 || i == 21) {
                if (this.b.V4 != null) {
                    Bundle bundle2 = new Bundle();
                    PhotoViewer photoViewer11 = this.b;
                    long j = photoViewer11.G5;
                    ug7 ug7Var9 = photoViewer11.V4;
                    if (ug7Var9 != null) {
                        j = ug7Var9.A0();
                    }
                    if (gl3.B(j)) {
                        bundle2.putInt("enc_id", gl3.h(j));
                    } else if (gl3.D(j)) {
                        bundle2.putLong("user_id", j);
                    } else {
                        TLRPC.Chat M03 = ep7.s1(this.b.X).M0(Long.valueOf(-j));
                        if (M03 != null && M03.migrated_to != null) {
                            bundle2.putLong("migrated_to", j);
                            j = -M03.migrated_to.channel_id;
                        }
                        bundle2.putLong("chat_id", -j);
                    }
                    bundle2.putInt("message_id", this.b.V4.f1());
                    if (i == 21) {
                        bundle2.putInt("reply_to", this.b.V4.f1());
                    }
                    v18.f(this.b.X).k(v18.s, new Object[0]);
                    Activity activity2 = this.b.H;
                    if (activity2 instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) activity2;
                        boolean z11 = launchActivity.R() > 1 || cm.R1();
                        zw1 zw1Var3 = new zw1(bundle2);
                        ps8 ps8Var2 = this.b.d;
                        if (ps8Var2 != null) {
                            ps8Var2.Y(zw1Var3);
                        }
                        launchActivity.u0(zw1Var3, z11, true);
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
                if (photoViewer13.o4 == null || photoViewer13.d == null || (ug7Var4 = photoViewer13.V4) == null || (message = ug7Var4.k) == null) {
                    return;
                }
                if (!TextUtils.isEmpty(message.attachPath)) {
                    str3 = this.b.V4.k.attachPath;
                    if (!TextUtils.isEmpty(str3)) {
                    }
                }
                str3 = null;
                if (TextUtils.isEmpty(str3)) {
                    kj4.H(this.b.X);
                    File P = kj4.P(this.b.V4.k);
                    if (P != null && P.exists()) {
                        str3 = P.getAbsolutePath();
                    }
                }
                String str5 = str3;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                zw1 zw1Var4 = this.b.n4;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new p07(0, str5, 0, false, 0, 0));
                this.b.o1(arrayList3, 0, 11, false, new nq8(), zw1Var4);
                this.b.U(null, null, false, null);
                this.b.u1();
                n03.e().T = null;
                return;
            }
            if (i == 4) {
                PhotoViewer photoViewer14 = this.b;
                ug7 ug7Var10 = photoViewer14.V4;
                if (ug7Var10 == null || !(photoViewer14.H instanceof LaunchActivity)) {
                    return;
                }
                if (!ug7Var10.r1) {
                    long A02 = ug7Var10.A0();
                    if (gl3.y(A02)) {
                        z2 = dg2.V(ep7.s1(this.b.X).M0(Long.valueOf(-A02)));
                        PhotoViewer photoViewer15 = this.b;
                        ((LaunchActivity) photoViewer15.H).N0(photoViewer15.V4.K1);
                        arrayList = new ArrayList(1);
                        PhotoViewer photoViewer16 = this.b;
                        zw1 zw1Var5 = photoViewer16.n4;
                        Z6 = zw1Var5 == null ? zw1Var5.Z6(photoViewer16.V4.d1()) : null;
                        if (Z6 == null) {
                            arrayList.addAll(Z6.d);
                        } else {
                            arrayList.add(this.b.V4);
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
                            bp3 bp3Var = new bp3(bundle3);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(this.b.V4);
                            PhotoViewer photoViewer17 = this.b;
                            bp3Var.H2 = new xj8(this, arrayList4, photoViewer17.n4, (byte) 2);
                            ((LaunchActivity) photoViewer17.H).u0(bp3Var, false, true);
                            this.b.A(false, false);
                            return;
                        }
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            if (!((ug7) arrayList.get(i6)).V3() || ((ug7) arrayList.get(i6)).M4()) {
                                z3 = false;
                                break;
                            }
                        }
                        z3 = true;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(this.b.H, this.a);
                        alertDialog$Builder2.k(on6.M0(2131750539, "ForwardGroupMedia"));
                        alertDialog$Builder2.f(on6.M0(2131750538, "ForwardGroupMediaMessage"));
                        alertDialog$Builder2.a.M = j6c.Yg;
                        alertDialog$Builder2.g(z3 ? on6.M0(2131743661, "ThisPhoto") : on6.M0(2131743662, "ThisMedia"), new wd(this) { // from class: hq8
                            public final /* synthetic */ pq8 b;

                            {
                                this.b = this;
                            }

                            @Override // wd
                            public final void p(ee eeVar2, int i52) {
                                File O;
                                byte b3 = b;
                                pq8 pq8Var = this.b;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList32 = new ArrayList(1);
                                        PhotoViewer photoViewer42 = pq8Var.b;
                                        arrayList32.add(photoViewer42.V4);
                                        photoViewer42.j2(arrayList32);
                                        break;
                                    default:
                                        PhotoViewer photoViewer52 = pq8Var.b;
                                        ug7 ug7Var72 = photoViewer52.V4;
                                        if (ug7Var72 != null) {
                                            File file3 = null;
                                            if ((ug7.o1(ug7Var72.k) instanceof TLRPC.TL_messageMediaWebPage) && ug7.o1(photoViewer52.V4.k).webpage != null && ug7.o1(photoViewer52.V4.k).webpage.document == null) {
                                                TLObject m02 = photoViewer52.m0(photoViewer52.R4, null);
                                                kj4.H(photoViewer52.X);
                                                O = kj4.L(m02, null, true, true);
                                            } else {
                                                kj4.H(photoViewer52.X);
                                                O = kj4.O(photoViewer52.V4.k, false, true);
                                            }
                                            boolean Q4 = ug7.Q4(photoViewer52.V4.k);
                                            boolean I3 = photoViewer52.V4.I3();
                                            if (I3) {
                                                TLRPC.Document document2 = ug7.o1(photoViewer52.V4.k) != null ? ug7.o1(photoViewer52.V4.k).document : null;
                                                if (document2 != null) {
                                                    kj4.H(photoViewer52.X);
                                                    File L2 = kj4.L(document2, null, false, true);
                                                    if (L2 == null || !L2.exists()) {
                                                        kj4.H(photoViewer52.X);
                                                        file3 = kj4.L(document2, null, true, true);
                                                    } else {
                                                        file3 = L2;
                                                    }
                                                }
                                            }
                                            if (!I3) {
                                                if (O != null && O.exists()) {
                                                    MediaController.b0(O.toString(), photoViewer52.H, Q4 ? 1 : 0, null, null, new kq8(pq8Var, Q4, (byte) 0));
                                                    break;
                                                } else {
                                                    photoViewer52.d2();
                                                    break;
                                                }
                                            } else if (O != null && O.exists() && file3 != null && file3.exists()) {
                                                MediaController.a0(O.toString(), file3.toString(), photoViewer52.H, new gq8(pq8Var, (byte) 1));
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
                        alertDialog$Builder2.j(z3 ? on6.G(arrayList.size(), "AllNPhotos", new Object[0]) : on6.G(arrayList.size(), "AllNMedia", new Object[0]), new kk8(this, arrayList, (byte) 7));
                        alertDialog$Builder2.h(on6.M0(2131752564, "Cancel"), new ce8((byte) 12));
                        ee eeVar2 = alertDialog$Builder2.a;
                        eeVar2.k(this.b.x0(j6c.dh));
                        eeVar2.show();
                        View d2 = eeVar2.d(-3);
                        if (d2 instanceof TextView) {
                            int i7 = j6c.k7;
                            m7c.X((TextView) d2, i7, this.b.z2);
                            d2.setBackground(j6c.G0(cm.M(3.0f), this.b.x0(i7)));
                            ViewGroup viewGroup2 = eeVar2.x0;
                            if ((viewGroup2 instanceof LinearLayout) && ((LinearLayout) viewGroup2).getOrientation() == 1) {
                                d2.bringToFront();
                            }
                        }
                        eeVar2.p(this.b.x0(j6c.Qg));
                        return;
                    }
                }
                z2 = false;
                PhotoViewer photoViewer152 = this.b;
                ((LaunchActivity) photoViewer152.H).N0(photoViewer152.V4.K1);
                arrayList = new ArrayList(1);
                PhotoViewer photoViewer162 = this.b;
                zw1 zw1Var52 = photoViewer162.n4;
                if (zw1Var52 == null) {
                }
                if (Z6 == null) {
                }
                if (!z2) {
                }
                if (arrayList.size() > 1) {
                }
            } else {
                if (i == 18) {
                    PhotoViewer photoViewer18 = this.b;
                    Drawable[] drawableArr2 = PhotoViewer.i9;
                    photoViewer18.i1();
                    return;
                }
                if (i == 26) {
                    PhotoViewer photoViewer19 = this.b;
                    if (photoViewer19.H == null || (ps8Var = photoViewer19.d) == null) {
                        return;
                    }
                    ps8Var.I();
                    this.b.A(true, false);
                    return;
                }
                if (i != 7) {
                    if (i == 9 || i == 16) {
                        PhotoViewer photoViewer20 = this.b;
                        Drawable[] drawableArr3 = PhotoViewer.i9;
                        photoViewer20.e1();
                        return;
                    }
                    if (i == 10) {
                        try {
                            PhotoViewer photoViewer21 = this.b;
                            if (photoViewer21.v4) {
                                l21.u(photoViewer21.H, ug7.o1(photoViewer21.V4.k).webpage.url);
                                this.b.A(false, false);
                                return;
                            }
                            ug7 ug7Var11 = photoViewer21.V4;
                            if (ug7Var11 == null) {
                                ms8 ms8Var2 = photoViewer21.m7;
                                if (ms8Var2 != null) {
                                    boolean w2 = cm.w2(ms8Var2.d(photoViewer21.R4), this.b.H);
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
                            Activity activity3 = photoViewer21.H;
                            f6c f6cVar = this.a;
                            if (!ug7Var11.M4() && !this.b.V4.V3() && !this.b.V4.x4()) {
                                z4 = false;
                            }
                            boolean u2 = cm.u2(ug7Var11, activity3, f6cVar, z4);
                            PhotoViewer photoViewer23 = this.b;
                            if (u2) {
                                photoViewer23.A(false, false);
                                return;
                            } else {
                                photoViewer23.d2();
                                return;
                            }
                        } catch (Exception e) {
                            pj4.f(e);
                            return;
                        }
                    }
                    if (i == 11 || i == 13) {
                        PhotoViewer photoViewer24 = this.b;
                        if (photoViewer24.H == null || (ug7Var = photoViewer24.V4) == null) {
                            return;
                        }
                        boolean z12 = ug7.o1(ug7Var.k) instanceof TLRPC.TL_messageMediaPhoto;
                        ug7 ug7Var12 = this.b.V4;
                        if (z12) {
                            tLObject = ug7.o1(ug7Var12.k).photo;
                        } else if (!(ug7.o1(ug7Var12.k) instanceof TLRPC.TL_messageMediaDocument)) {
                            return;
                        } else {
                            tLObject = ug7.o1(this.b.V4.k).document;
                        }
                        TLObject tLObject2 = tLObject;
                        PhotoViewer photoViewer25 = this.b;
                        PhotoViewer photoViewer26 = this.b;
                        photoViewer25.X3 = new oq8(this, photoViewer26.H, photoViewer26.V4, tLObject2, this.a);
                        this.b.X3.show();
                        return;
                    }
                    byte b3 = 6;
                    if (i == 6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.b.s0.b;
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(6)) == null || findViewWithTag.getVisibility() != 0) {
                            return;
                        }
                        PhotoViewer photoViewer27 = this.b;
                        if (!photoViewer27.v4) {
                            photoViewer27.r2();
                            return;
                        }
                        if (photoViewer27.j0.d()) {
                            if (PhotoViewer.p9 != null) {
                                PhotoViewer.p9.K();
                            }
                            this.b.M3 = true;
                            PhotoViewer.p9 = PhotoViewer.o9;
                            PhotoViewer.o9 = null;
                            PhotoViewer photoViewer28 = this.b;
                            photoViewer28.e = false;
                            photoViewer28.f = false;
                            qs8 qs8Var = photoViewer28.f5;
                            if (qs8Var != null) {
                                ImageReceiver imageReceiver = qs8Var.a;
                                if (!imageReceiver.U0) {
                                    imageReceiver.u0(true, true);
                                }
                            }
                            PhotoViewer photoViewer29 = this.b;
                            photoViewer29.o6 = 1.0f;
                            photoViewer29.i0.invalidate();
                            this.b.O();
                            return;
                        }
                        return;
                    }
                    if (i == 8) {
                        PhotoViewer photoViewer30 = this.b;
                        if (photoViewer30.V4 != null) {
                            kj4.H(photoViewer30.X).d(this.b.V4.F0());
                            this.b.w1(false);
                            this.b.m0.setTag(r2);
                            this.b.m0.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    if (i == 12) {
                        PhotoViewer photoViewer31 = this.b;
                        ug7 ug7Var13 = photoViewer31.V4;
                        if (ug7Var13 != null) {
                            TLRPC.Document F0 = ug7Var13.F0();
                            PhotoViewer photoViewer32 = this.b;
                            zw1 zw1Var6 = photoViewer32.n4;
                            if (zw1Var6 == null || (ot1Var = zw1Var6.d0) == null) {
                                l47.d0(photoViewer32.X).c(F0, (int) (System.currentTimeMillis() / 1000), true);
                            } else {
                                ot1Var.j(F0);
                            }
                            ep7.s1(this.b.X).F4(this.b.V4, F0);
                        } else {
                            ms8 ms8Var3 = photoViewer31.m7;
                            if (ms8Var3 == null) {
                                return;
                            }
                            TLObject d3 = ms8Var3.d(photoViewer31.R4);
                            if (d3 instanceof TLRPC.Document) {
                                TLRPC.Document document2 = (TLRPC.Document) d3;
                                l47.d0(this.b.X).c(document2, (int) (System.currentTimeMillis() / 1000), true);
                                ep7.s1(this.b.X).F4(this.b.m7.g(), document2);
                            }
                        }
                        ls8 ls8Var = this.b.i0;
                        if (ls8Var != null) {
                            d51.a0(ls8Var, this.a).o(c51.H, this.a).j();
                            return;
                        }
                        return;
                    }
                    if (i != 14) {
                        if (i == 15) {
                            kj4.H(this.b.X);
                            qy5 qy5Var6 = this.b.c5;
                            File L2 = kj4.L(qy5Var6 == null ? null : qy5Var6.f, PhotoViewer.n0(qy5Var6), true, true);
                            PhotoViewer photoViewer33 = this.b;
                            boolean z13 = photoViewer33.c5.p == 2;
                            if (z13) {
                                kj4.H(photoViewer33.X);
                                qy5 qy5Var7 = this.b.b5;
                                str = kj4.L(qy5Var7 == null ? null : qy5Var7.f, PhotoViewer.n0(qy5Var7), true, true).getAbsolutePath();
                            } else {
                                str = null;
                            }
                            this.b.d.g(L2.getAbsolutePath(), str, z13);
                            return;
                        }
                        if (i == 19) {
                            PhotoViewer photoViewer34 = this.b;
                            int i8 = photoViewer34.S4;
                            if (i8 < 0 || i8 >= photoViewer34.a7.size()) {
                                return;
                            }
                            PhotoViewer photoViewer35 = this.b;
                            ug7 ug7Var14 = (ug7) photoViewer35.a7.get(photoViewer35.S4);
                            this.b.p5 = true;
                            final byte b4 = true ? (byte) 1 : (byte) 0;
                            cm.g3(new Runnable(this) { // from class: lq8
                                public final /* synthetic */ pq8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    pq8 pq8Var = this.b;
                                    switch (b5) {
                                        case 0:
                                            t7 t7Var = pq8Var.b.s0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = pq8Var.b;
                                            photoViewer36.s0.u(19);
                                            photoViewer36.s0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = pq8Var.b;
                                            photoViewer37.s0.S(19);
                                            photoViewer37.s0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.F2();
                            ep7.s1(this.b.X).o4.M(ug7Var14, new xp8(this.b, b3));
                            return;
                        }
                        if (i == 20) {
                            this.b.p5 = false;
                            final byte b5 = 2;
                            cm.g3(new Runnable(this) { // from class: lq8
                                public final /* synthetic */ pq8 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    pq8 pq8Var = this.b;
                                    switch (b52) {
                                        case 0:
                                            t7 t7Var = pq8Var.b.s0;
                                            if (t7Var != null) {
                                                t7Var.u(14);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            PhotoViewer photoViewer36 = pq8Var.b;
                                            photoViewer36.s0.u(19);
                                            photoViewer36.s0.S(20);
                                            break;
                                        default:
                                            PhotoViewer photoViewer37 = pq8Var.b;
                                            photoViewer37.s0.S(19);
                                            photoViewer37.s0.u(20);
                                            break;
                                    }
                                }
                            }, 32L);
                            this.b.F2();
                            return;
                        }
                        if (i == 126) {
                            d0d d0dVar = this.b.o7;
                            if (d0dVar != null) {
                                d0dVar.e();
                                return;
                            }
                            return;
                        }
                        if (i != 22) {
                            if (i == 23) {
                                PhotoViewer photoViewer36 = this.b;
                                qy5 qy5Var8 = photoViewer36.b5;
                                TLRPC.Photo photo2 = ((qy5Var8 == null || (photo = qy5Var8.l) == null) && ((qy5Var = photoViewer36.c5) == null || (photo = qy5Var.l) == null)) ? null : photo;
                                if (photo2 != null) {
                                    ek.G(photoViewer36.X, photoViewer36.B5, new y93(), photoViewer36.H, photo2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        PhotoViewer photoViewer37 = this.b;
                        boolean z14 = !photoViewer37.c3;
                        photoViewer37.c3 = z14;
                        b0d.m0(photoViewer37.V4, z14);
                        PhotoViewer photoViewer38 = this.b;
                        b0d b0dVar = photoViewer38.J2;
                        if (b0dVar != null) {
                            b0dVar.r0(photoViewer38.c3);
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
                    TLRPC.PhotoSize v = kj4.v(800, photo3.sizes);
                    TLRPC.PhotoSize v2 = kj4.v(90, photo3.sizes);
                    ztc h = ztc.h(this.b.X);
                    PhotoViewer photoViewer42 = this.b;
                    if (photoViewer42.B5 == h.n) {
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = photo3.id;
                        tL_inputPhoto.access_hash = photo3.access_hash;
                        tL_inputPhoto.file_reference = photo3.file_reference;
                        ConnectionsManager.getInstance(this.b.X).sendRequest(tL_photos_updateProfilePhoto, new nh8(this, h, photo3, (byte) 2));
                        TLRPC.User X1 = ep7.s1(this.b.X).X1(Long.valueOf(h.n));
                        if (X1 != null) {
                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                            userProfilePhoto.photo_id = photo3.id;
                            userProfilePhoto.dc_id = photo3.dc_id;
                            userProfilePhoto.photo_small = v2.location;
                            userProfilePhoto.photo_big = v.location;
                            h.v(X1);
                            h.u(true);
                            v18.f(this.b.X).k(v18.l0, new Object[0]);
                        }
                    } else {
                        TLRPC.Chat M04 = ep7.s1(photoViewer42.X).M0(Long.valueOf(-this.b.B5));
                        if (M04 == null) {
                            return;
                        }
                        TLRPC.TL_inputChatPhoto tL_inputChatPhoto = new TLRPC.TL_inputChatPhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto2 = new TLRPC.TL_inputPhoto();
                        tL_inputChatPhoto.id = tL_inputPhoto2;
                        tL_inputPhoto2.id = photo3.id;
                        tL_inputPhoto2.access_hash = photo3.access_hash;
                        tL_inputPhoto2.file_reference = photo3.file_reference;
                        ep7.s1(this.b.X).z(-this.b.B5, tL_inputChatPhoto, null, null, null, 0.0d, null, null, null, null);
                        TLRPC.ChatPhoto chatPhoto = M04.photo;
                        chatPhoto.dc_id = photo3.dc_id;
                        chatPhoto.photo_small = v2.location;
                        chatPhoto.photo_big = v.location;
                        v18.f(this.b.X).k(2, 2);
                    }
                    this.b.k7 = qy5.i(v, photo3);
                    PhotoViewer photoViewer43 = this.b;
                    photoViewer43.h7.remove(photoViewer43.R4);
                    this.b.h7.add(0, photo3);
                    PhotoViewer photoViewer44 = this.b;
                    qy5 qy5Var9 = (qy5) photoViewer44.c7.get(photoViewer44.R4);
                    PhotoViewer photoViewer45 = this.b;
                    photoViewer45.c7.remove(photoViewer45.R4);
                    this.b.c7.add(0, qy5Var9);
                    PhotoViewer photoViewer46 = this.b;
                    qy5 qy5Var10 = (qy5) photoViewer46.d7.get(photoViewer46.R4);
                    PhotoViewer photoViewer47 = this.b;
                    photoViewer47.d7.remove(photoViewer47.R4);
                    this.b.d7.add(0, qy5Var10);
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
                    no7 U0 = ep7.s1(this.b.X).U0(this.b.B5);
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
                    photoViewer52.R4 = -1;
                    photoViewer52.K1(0);
                    ap5 ap5Var = this.b.p1;
                    ap5Var.d.clear();
                    ap5Var.e.clear();
                    ap5Var.c.clear();
                    this.b.p1.b();
                    PhotoViewer photoViewer53 = this.b;
                    photoViewer53.r1.m(photoViewer53.B5, photoViewer53.c5 == photoViewer53.b5 ? null : 1, 22);
                    cm.g3(new Runnable(this) { // from class: lq8
                        public final /* synthetic */ pq8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b52 = b;
                            pq8 pq8Var = this.b;
                            switch (b52) {
                                case 0:
                                    t7 t7Var = pq8Var.b.s0;
                                    if (t7Var != null) {
                                        t7Var.u(14);
                                        break;
                                    }
                                    break;
                                case 1:
                                    PhotoViewer photoViewer362 = pq8Var.b;
                                    photoViewer362.s0.u(19);
                                    photoViewer362.s0.S(20);
                                    break;
                                default:
                                    PhotoViewer photoViewer372 = pq8Var.b;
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
                ug7 ug7Var15 = photoViewer54.V4;
                if (ug7Var15 != null && !ug7Var15.r1) {
                    long A03 = ug7Var15.A0();
                    if (gl3.y(A03)) {
                        z = dg2.T(ep7.s1(this.b.X).M0(Long.valueOf(-A03)));
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(this.b.H);
                        c0 = this.b.d.c0();
                        if (c0 == null) {
                            alertDialog$Builder3.k(on6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                            alertDialog$Builder3.f(c0);
                        } else {
                            PhotoViewer photoViewer55 = this.b;
                            if (photoViewer55.v4 || (!((qy5Var2 = photoViewer55.c5) == null || qy5Var2 == photoViewer55.b5) || ((ug7Var2 = photoViewer55.V4) != null && ug7Var2.M4()))) {
                                alertDialog$Builder3.k(on6.M0(2131754068, "AreYouSureDeleteVideoTitle"));
                                if (z) {
                                    alertDialog$Builder3.f(on6.Y(2131754069, "AreYouSureDeleteVideoEveryone", new Object[0]));
                                } else {
                                    alertDialog$Builder3.f(on6.Y(2131754070, "AreYouSureDeleteVideo", new Object[0]));
                                }
                            } else {
                                ug7 ug7Var16 = this.b.V4;
                                if (ug7Var16 == null || !ug7Var16.v3()) {
                                    alertDialog$Builder3.k(on6.M0(2131754079, "AreYouSureDeletePhotoTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(on6.Y(2131754080, "AreYouSureDeletePhotoEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(on6.Y(2131754081, "AreYouSureDeletePhoto", new Object[0]));
                                    }
                                } else {
                                    alertDialog$Builder3.k(on6.M0(2131754082, "AreYouSureDeleteGIFTitle"));
                                    if (z) {
                                        alertDialog$Builder3.f(on6.Y(2131754083, "AreYouSureDeleteGIFEveryone", new Object[0]));
                                    } else {
                                        alertDialog$Builder3.f(on6.Y(2131754084, "AreYouSureDeleteGIF", new Object[0]));
                                    }
                                }
                            }
                        }
                        boolean[] zArr = new boolean[1];
                        ug7Var3 = this.b.V4;
                        if (ug7Var3 != null && !ug7Var3.r1) {
                            A0 = ug7Var3.A0();
                            if (!gl3.B(A0)) {
                                boolean D = gl3.D(A0);
                                int i10 = this.b.X;
                                if (D) {
                                    user = ep7.s1(i10).X1(Long.valueOf(A0));
                                    M0 = null;
                                } else {
                                    M0 = ep7.s1(i10).M0(Long.valueOf(-A0));
                                    user = null;
                                }
                                if (user != null || !dg2.T(M0)) {
                                    int currentTime = ConnectionsManager.getInstance(this.b.X).getCurrentTime();
                                    int i11 = this.b.X;
                                    int i12 = user != null ? ep7.s1(i11).Z2 : ep7.s1(i11).Y2;
                                    TLRPC.Chat chat = M0;
                                    if ((user != null && user.id != ztc.h(this.b.X).e()) || chat != null) {
                                        boolean z15 = user != null && ep7.s1(this.b.X).a3;
                                        ug7 ug7Var17 = this.b.V4;
                                        TLRPC.MessageAction messageAction = ug7Var17.k.action;
                                        if ((messageAction == null || (messageAction instanceof TLRPC.TL_messageActionEmpty)) && ((ug7Var17.S3() || z15 || dg2.N(chat)) && currentTime - this.b.V4.k.date <= i12)) {
                                            FrameLayout frameLayout = new FrameLayout(this.b.H);
                                            gk2 gk2Var = new gk2(1, this.a, this.b.H);
                                            gk2Var.setBackgroundDrawable(j6c.K0(false));
                                            if (chat != null) {
                                                i3 = 0;
                                                gk2Var.e(on6.M0(2131751499, "DeleteForAll"), "", false, false, false);
                                                wdVar = null;
                                                str2 = "Cancel";
                                                i2 = 2131752564;
                                            } else {
                                                String Y = on6.Y(2131751498, "DeleteForUser", muc.j(user));
                                                wdVar = null;
                                                str2 = "Cancel";
                                                i3 = 0;
                                                i2 = 2131752564;
                                                gk2Var.e(Y, "", false, false, false);
                                            }
                                            gk2Var.setPadding(on6.a0 ? cm.M(16.0f) : cm.M(8.0f), i3, on6.a0 ? cm.M(8.0f) : cm.M(16.0f), i3);
                                            frameLayout.addView(gk2Var, zdf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                            gk2Var.setOnClickListener(new ye(zArr, (byte) 12));
                                            alertDialog$Builder3.n(frameLayout);
                                            alertDialog$Builder3.a.K = (byte) 9;
                                            alertDialog$Builder3.j(on6.M0(2131751557, "Delete"), new kk8(this, zArr, (byte) 8));
                                            alertDialog$Builder3.g(on6.M0(i2, str2), wdVar);
                                            ee eeVar3 = alertDialog$Builder3.a;
                                            this.b.b2(alertDialog$Builder3);
                                            textView = (TextView) eeVar3.d(-1);
                                            if (textView == null) {
                                                m7c.X(textView, j6c.k7, this.b.z2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    str2 = "Cancel";
                                    i2 = 2131752564;
                                    wdVar = null;
                                    alertDialog$Builder3.j(on6.M0(2131751557, "Delete"), new kk8(this, zArr, (byte) 8));
                                    alertDialog$Builder3.g(on6.M0(i2, str2), wdVar);
                                    ee eeVar32 = alertDialog$Builder3.a;
                                    this.b.b2(alertDialog$Builder3);
                                    textView = (TextView) eeVar32.d(-1);
                                    if (textView == null) {
                                    }
                                }
                            }
                        }
                        i2 = 2131752564;
                        str2 = "Cancel";
                        wdVar = null;
                        alertDialog$Builder3.j(on6.M0(2131751557, "Delete"), new kk8(this, zArr, (byte) 8));
                        alertDialog$Builder3.g(on6.M0(i2, str2), wdVar);
                        ee eeVar322 = alertDialog$Builder3.a;
                        this.b.b2(alertDialog$Builder3);
                        textView = (TextView) eeVar322.d(-1);
                        if (textView == null) {
                        }
                    }
                }
                z = false;
                AlertDialog$Builder alertDialog$Builder32 = new AlertDialog$Builder(this.b.H);
                c0 = this.b.d.c0();
                if (c0 == null) {
                }
                boolean[] zArr2 = new boolean[1];
                ug7Var3 = this.b.V4;
                if (ug7Var3 != null) {
                    A0 = ug7Var3.A0();
                    if (!gl3.B(A0)) {
                    }
                }
                i2 = 2131752564;
                str2 = "Cancel";
                wdVar = null;
                alertDialog$Builder32.j(on6.M0(2131751557, "Delete"), new kk8(this, zArr2, (byte) 8));
                alertDialog$Builder32.g(on6.M0(i2, str2), wdVar);
                ee eeVar3222 = alertDialog$Builder32.a;
                this.b.b2(alertDialog$Builder32);
                textView = (TextView) eeVar3222.d(-1);
                if (textView == null) {
                }
            }
        }
    }
}
