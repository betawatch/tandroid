// default package

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class io6 implements y7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv7 b;

    public /* synthetic */ io6(uv7 uv7Var, byte b) {
        this.a = b;
        this.b = uv7Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:114|(11:116|117|118|119|(1:121)(2:132|(1:134)(2:(1:169)(6:140|(1:150)|151|(2:153|(1:155)(2:156|(1:158)))|159|(2:161|(1:163))(2:165|(1:168)))|164))|122|123|124|125|(1:127)|128)|172|119|(0)(0)|122|123|124|125|(0)|128) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0293  */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // y7f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        xa7 xa7Var;
        xa7 xa7Var2;
        boolean z3;
        vy0 vy0Var;
        int i3;
        um2 um2Var;
        byte b = this.a;
        uv7 uv7Var = this.b;
        switch (b) {
            case 0:
                oo6 oo6Var = (oo6) uv7Var;
                Long l = (Long) obj;
                i5d i5dVar = (i5d) obj2;
                String str2 = (String) obj3;
                kd6 kd6Var = oo6Var.n;
                po6 po6Var = oo6Var.m0;
                oo6Var.l0 = null;
                oo6Var.k0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (po6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            b6f h = b6f.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == po6Var.I) {
                                if (b6f.w0 != i4) {
                                    ((LaunchActivity) po6Var.getParentActivity()).P0(i4);
                                }
                                po6Var.finishFragment();
                                po6Var.O1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = y21.a;
                            u41.b0(po6Var).f0(str2, false);
                            break;
                        } else {
                            wkd wkdVar = new wkd();
                            i = ((e) po6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(wkdVar, new jo6(oo6Var, (byte) 1), 10);
                        }
                    }
                    if (i5dVar instanceof j5d) {
                        po6Var.S1((j5d) i5dVar, false);
                        break;
                    }
                } else if (kd6Var != null && "CANCELLED".equals(str2)) {
                    kd6Var.setText(nm.I2(nm.S2(ki6.M0(2131744359, null), -1, 0, new fo6(oo6Var, (byte) 5), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) uv7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    dz0 dz0Var = new dz0(1, photoViewer.z2, (Context) photoViewer.H, false);
                    dz0Var.p0(-14933463);
                    dz0Var.E(-14933463);
                    if (url.startsWith("video?")) {
                        try {
                            i2 = Integer.parseInt(url.substring(url.indexOf(63) + 1));
                        } catch (Throwable unused) {
                        }
                        if (!url.startsWith("mailto:")) {
                            str = url.substring(7);
                            z2 = false;
                            z3 = 1;
                        } else if (url.startsWith("tel:")) {
                            str = url.substring(4);
                            z2 = true;
                            z3 = 1;
                        } else {
                            if (i2 < 0 || (xa7Var = photoViewer.V4) == null || xa7Var.r1) {
                                z = true;
                            } else {
                                if (!xa7.Y4(xa7Var.k) && !photoViewer.V4.t4() && !xa7.e5(photoViewer.V4.k) && !photoViewer.V4.V3() && (xa7Var2 = photoViewer.V4.C) != null) {
                                    xa7Var = xa7Var2;
                                }
                                long E0 = xa7.E0(xa7Var.k);
                                int j1 = xa7Var.j1();
                                hfc hfcVar = xa7Var.k.fwd_from;
                                if (hfcVar != null) {
                                    cic cicVar = hfcVar.saved_from_peer;
                                    if (cicVar != null) {
                                        E0 = xa7.G1(cicVar);
                                        j1 = xa7Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        cic cicVar2 = hfcVar.from_id;
                                        if (cicVar2 != null) {
                                            E0 = xa7.G1(cicVar2);
                                            j1 = xa7Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = fj3.y(E0);
                                int i5 = photoViewer.X;
                                boolean z5 = true;
                                if (y) {
                                    String K = pe2.K(gj7.w1(i5).O0(Long.valueOf(-E0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + j1 + "?t=" + nm.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    qzc b2 = gj7.w1(i5).b2(Long.valueOf(E0));
                                    String p = n6f.p(b2);
                                    z = z5;
                                    z = z5;
                                    if (b2 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + j1 + "?t=" + nm.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        dz0Var.R = str;
                        dz0Var.S = false;
                        String M0 = ki6.M0(2131747382, null);
                        String M02 = ki6.M0(2131751685, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: vi8
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i6) {
                                Drawable[] drawableArr2 = PhotoViewer.i9;
                                PhotoViewer photoViewer2 = PhotoViewer.this;
                                if (i6 == 0) {
                                    photoViewer2.c1(clickableSpan, textView);
                                    return;
                                }
                                if (i6 == 1) {
                                    String str3 = str;
                                    nm.g(str3);
                                    String M03 = z2 ? ki6.M0(2131746860, "PhoneCopied") : str3.startsWith("#") ? ki6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? ki6.M0(2131743114, "UsernameCopied") : ki6.M0(2131748560, "LinkCopied");
                                    if (nm.H3()) {
                                        new u41(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        dz0Var.O = charSequenceArr;
                        dz0Var.N = onClickListener;
                        dz0Var.J0 = new dg(runnable, (byte) 2);
                        dz0Var.s = z3;
                        dz0Var.show();
                        photoViewer.i0.performHapticFeedback(0, 2);
                        dz0Var.t0(0, -1, -1);
                        dz0Var.t0(1, -1, -1);
                        dz0Var.p0(-14933463);
                        vy0Var = dz0Var.n0;
                        if (vy0Var != null) {
                            vy0Var.setTextColor(-7697782);
                        }
                        dz0Var.j0 = true;
                        dz0Var.h = true;
                        nm.t3(dz0Var, -14933463, false, null);
                        nm.n3(dz0Var, false);
                        dz0Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    dz0Var.R = str;
                    dz0Var.S = false;
                    String M03 = ki6.M0(2131747382, null);
                    String M022 = ki6.M0(2131751685, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: vi8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i6) {
                            Drawable[] drawableArr2 = PhotoViewer.i9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            if (i6 == 0) {
                                photoViewer2.c1(clickableSpan, textView);
                                return;
                            }
                            if (i6 == 1) {
                                String str3 = str;
                                nm.g(str3);
                                String M032 = z2 ? ki6.M0(2131746860, "PhoneCopied") : str3.startsWith("#") ? ki6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? ki6.M0(2131743114, "UsernameCopied") : ki6.M0(2131748560, "LinkCopied");
                                if (nm.H3()) {
                                    new u41(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    dz0Var.O = charSequenceArr2;
                    dz0Var.N = onClickListener2;
                    dz0Var.J0 = new dg(runnable, (byte) 2);
                    dz0Var.s = z3;
                    dz0Var.show();
                    photoViewer.i0.performHapticFeedback(0, 2);
                    dz0Var.t0(0, -1, -1);
                    dz0Var.t0(1, -1, -1);
                    dz0Var.p0(-14933463);
                    vy0Var = dz0Var.n0;
                    if (vy0Var != null) {
                    }
                    dz0Var.j0 = true;
                    dz0Var.h = true;
                    nm.t3(dz0Var, -14933463, false, null);
                    nm.n3(dz0Var, false);
                    dz0Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                xjb xjbVar = (xjb) uv7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (xjbVar.j0 == 0 && arrayList != null && !arrayList.isEmpty() && xjbVar.t2 == null && !xjbVar.a0 && xjbVar.I()) {
                    xjbVar.L1 = null;
                    xjbVar.M1 = null;
                    xjbVar.N1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + xjbVar.E0.getFilledCount() > xjbVar.E0.getTotalCount()) {
                            int size = arrayList.size() + xjbVar.E0.getFilledCount();
                            ArrayList a = um2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    um2Var = (um2) obj4;
                                    if (um2Var.e.size() >= size) {
                                    }
                                } else {
                                    um2Var = null;
                                }
                            }
                            ljb ljbVar = xjbVar.E0;
                            if (um2Var == null) {
                                ljbVar.o(null);
                                xjbVar.E0.b();
                                xjbVar.M0.setSelected((um2) null);
                                cjb cjbVar = xjbVar.F0;
                                if (cjbVar != null) {
                                    cjbVar.recordHevc = !xjbVar.E0.i();
                                }
                                xjbVar.M0.a(false, true);
                                xjbVar.m0(true);
                                break;
                            } else {
                                xjbVar.D0 = um2Var;
                                ljbVar.o(um2Var);
                                xjbVar.M0.setSelected(um2Var);
                                int indexOf = um2.a().indexOf(um2Var);
                                if (indexOf >= 0) {
                                    xjbVar.M0.a.B0(indexOf);
                                }
                                cjb cjbVar2 = xjbVar.F0;
                                if (cjbVar2 != null) {
                                    cjbVar2.recordHevc = !xjbVar.E0.i();
                                }
                                xjbVar.K0.setDrawable(new vm2(um2Var, false));
                                xjbVar.c0(xjbVar.L0, xjbVar.M0.e, true);
                                xjbVar.S0.e(true, xjbVar.E0.i() ? xjbVar.E0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    xjbVar.P1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            kgb l2 = kgb.l((uu6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = xjbVar.z0;
                            l2.K0 = xjbVar.A0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (xjbVar.O1 == null) {
                                    xjbVar.O1 = l2;
                                } else {
                                    if (xjbVar.L1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        xjbVar.L1 = arrayList3;
                                        arrayList3.add(xjbVar.O1);
                                    }
                                    if (xjbVar.L1.size() < 10) {
                                        xjbVar.L1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (xjbVar.E0.l(l2)) {
                                xjbVar.O1 = kgb.a(xjbVar.E0.getLayout(), xjbVar.E0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (xjbVar.L1 != null) {
                        xjbVar.i0(false, true);
                        xjbVar.U0.a(xjbVar.S1);
                        de9 de9Var = xjbVar.S0;
                        boolean z6 = xjbVar.S1 == 1;
                        de9Var.r0 = -1.0f;
                        de9Var.s0 = z6;
                        de9Var.invalidate();
                        xjbVar.M1 = new ArrayList();
                        xjbVar.N1 = new ArrayList();
                        for (int i8 = 0; i8 < xjbVar.L1.size(); i8 = ss6.g(i8, i8, 1, xjbVar.N1)) {
                            xjbVar.M1.add(Integer.valueOf(i8));
                        }
                        xjbVar.E0.n(null);
                        xjbVar.M0.a(false, true);
                        xjbVar.m0(true);
                        xjbVar.d(false);
                        xjbVar.J(1, true);
                        tib tibVar = xjbVar.h1;
                        if (tibVar != null) {
                            av6 av6Var = tibVar.h;
                            if (!tibVar.M && !tibVar.Q && (i3 = gj7.g1().getInt("multistorieshint", 0)) < 3) {
                                gj7.g1().edit().putInt("multistorieshint", i3 + 1).apply();
                                nm.r(av6Var);
                                tibVar.M = true;
                                tibVar.invalidate();
                                nm.i3(av6Var, 5500L);
                            }
                        }
                        jz4 jz4Var = xjbVar.Q0;
                        if (jz4Var != null) {
                            xjbVar.p2 = jz4Var.e.d0();
                            xjbVar.q2 = xjbVar.Q0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        kgb kgbVar = xjbVar.O1;
                        if (kgbVar != null) {
                            kgbVar.A();
                        }
                        xjbVar.M0.a(false, true);
                        xjbVar.m0(true);
                        xjbVar.d(false);
                        jz4 jz4Var2 = xjbVar.Q0;
                        if (jz4Var2 != null) {
                            xjbVar.p2 = jz4Var2.e.d0();
                            xjbVar.q2 = xjbVar.Q0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
