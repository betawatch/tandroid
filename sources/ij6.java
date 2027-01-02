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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ij6 implements sjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fq7 b;

    public /* synthetic */ ij6(fq7 fq7Var, byte b) {
        this.a = b;
        this.b = fq7Var;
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
    @Override // sjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        n57 n57Var;
        n57 n57Var2;
        boolean z3;
        fy0 fy0Var;
        int i3;
        mk2 mk2Var;
        byte b = this.a;
        fq7 fq7Var = this.b;
        switch (b) {
            case 0:
                oj6 oj6Var = (oj6) fq7Var;
                Long l = (Long) obj;
                hgd hgdVar = (hgd) obj2;
                String str2 = (String) obj3;
                x76 x76Var = oj6Var.n;
                pj6 pj6Var = oj6Var.n0;
                oj6Var.m0 = null;
                oj6Var.l0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (pj6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            yhf h = yhf.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == pj6Var.I) {
                                if (yhf.w0 != i4) {
                                    ((LaunchActivity) pj6Var.getParentActivity()).P0(i4);
                                }
                                pj6Var.finishFragment();
                                pj6Var.O1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = i21.a;
                            d41.b0(pj6Var).g0(str2, false);
                            break;
                        } else {
                            ywd ywdVar = new ywd();
                            i = ((e) pj6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(ywdVar, new jj6(oj6Var, (byte) 1), 10);
                        }
                    }
                    if (hgdVar instanceof igd) {
                        pj6Var.S1((igd) hgdVar, false);
                        break;
                    }
                } else if (x76Var != null && "CANCELLED".equals(str2)) {
                    x76Var.setText(pm.I2(pm.S2(md6.M0(2131744314, null), -1, 0, new fj6(oj6Var, (byte) 5), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) fq7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    ny0 ny0Var = new ny0(1, photoViewer.z2, (Context) photoViewer.H, false);
                    ny0Var.p0(-14933463);
                    ny0Var.E(-14933463);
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
                            if (i2 < 0 || (n57Var = photoViewer.V4) == null || n57Var.r1) {
                                z = true;
                            } else {
                                if (!n57.Z4(n57Var.k) && !photoViewer.V4.u4() && !n57.f5(photoViewer.V4.k) && !photoViewer.V4.W3() && (n57Var2 = photoViewer.V4.C) != null) {
                                    n57Var = n57Var2;
                                }
                                long E0 = n57.E0(n57Var.k);
                                int j1 = n57Var.j1();
                                cec cecVar = n57Var.k.fwd_from;
                                if (cecVar != null) {
                                    ylc ylcVar = cecVar.saved_from_peer;
                                    if (ylcVar != null) {
                                        E0 = n57.G1(ylcVar);
                                        j1 = n57Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        ylc ylcVar2 = cecVar.from_id;
                                        if (ylcVar2 != null) {
                                            E0 = n57.G1(ylcVar2);
                                            j1 = n57Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = pth.y(E0);
                                int i5 = photoViewer.X;
                                boolean z5 = true;
                                if (y) {
                                    String K = lc2.K(false, rd7.w1(i5).O0(Long.valueOf(-E0)));
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + j1 + "?t=" + pm.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    w8d b2 = rd7.w1(i5).b2(Long.valueOf(E0));
                                    String p = hif.p(b2);
                                    z = z5;
                                    z = z5;
                                    if (b2 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + j1 + "?t=" + pm.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        ny0Var.R = str;
                        ny0Var.S = false;
                        String M0 = md6.M0(2131747349, null);
                        String M02 = md6.M0(2131751685, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: yc8
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i6) {
                                Drawable[] drawableArr2 = PhotoViewer.m9;
                                PhotoViewer photoViewer2 = PhotoViewer.this;
                                if (i6 == 0) {
                                    photoViewer2.c1(clickableSpan, textView);
                                    return;
                                }
                                if (i6 == 1) {
                                    String str3 = str;
                                    pm.g(str3);
                                    String M03 = z2 ? md6.M0(2131746827, "PhoneCopied") : str3.startsWith("#") ? md6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? md6.M0(2131743016, "UsernameCopied") : md6.M0(2131748557, "LinkCopied");
                                    if (pm.H3()) {
                                        new d41(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        ny0Var.O = charSequenceArr;
                        ny0Var.N = onClickListener;
                        ny0Var.J0 = new hg(runnable, (byte) 2);
                        ny0Var.s = z3;
                        ny0Var.show();
                        photoViewer.i0.performHapticFeedback(0, 2);
                        ny0Var.t0(0, -1, -1);
                        ny0Var.t0(1, -1, -1);
                        ny0Var.p0(-14933463);
                        fy0Var = ny0Var.n0;
                        if (fy0Var != null) {
                            fy0Var.setTextColor(-7697782);
                        }
                        ny0Var.j0 = true;
                        ny0Var.h = true;
                        pm.t3(ny0Var, -14933463, false, null);
                        pm.n3(ny0Var, false);
                        ny0Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    ny0Var.R = str;
                    ny0Var.S = false;
                    String M03 = md6.M0(2131747349, null);
                    String M022 = md6.M0(2131751685, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: yc8
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i6) {
                            Drawable[] drawableArr2 = PhotoViewer.m9;
                            PhotoViewer photoViewer2 = PhotoViewer.this;
                            if (i6 == 0) {
                                photoViewer2.c1(clickableSpan, textView);
                                return;
                            }
                            if (i6 == 1) {
                                String str3 = str;
                                pm.g(str3);
                                String M032 = z2 ? md6.M0(2131746827, "PhoneCopied") : str3.startsWith("#") ? md6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? md6.M0(2131743016, "UsernameCopied") : md6.M0(2131748557, "LinkCopied");
                                if (pm.H3()) {
                                    new d41(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    ny0Var.O = charSequenceArr2;
                    ny0Var.N = onClickListener2;
                    ny0Var.J0 = new hg(runnable, (byte) 2);
                    ny0Var.s = z3;
                    ny0Var.show();
                    photoViewer.i0.performHapticFeedback(0, 2);
                    ny0Var.t0(0, -1, -1);
                    ny0Var.t0(1, -1, -1);
                    ny0Var.p0(-14933463);
                    fy0Var = ny0Var.n0;
                    if (fy0Var != null) {
                    }
                    ny0Var.j0 = true;
                    ny0Var.h = true;
                    pm.t3(ny0Var, -14933463, false, null);
                    pm.n3(ny0Var, false);
                    ny0Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                e9b e9bVar = (e9b) fq7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (e9bVar.j0 == 0 && arrayList != null && !arrayList.isEmpty() && e9bVar.t2 == null && !e9bVar.a0 && e9bVar.I()) {
                    e9bVar.L1 = null;
                    e9bVar.M1 = null;
                    e9bVar.N1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + e9bVar.E0.getFilledCount() > e9bVar.E0.getTotalCount()) {
                            int size = arrayList.size() + e9bVar.E0.getFilledCount();
                            ArrayList a = mk2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    mk2Var = (mk2) obj4;
                                    if (mk2Var.e.size() >= size) {
                                    }
                                } else {
                                    mk2Var = null;
                                }
                            }
                            t8b t8bVar = e9bVar.E0;
                            if (mk2Var == null) {
                                t8bVar.o(null);
                                e9bVar.E0.b();
                                e9bVar.M0.setSelected((mk2) null);
                                k8b k8bVar = e9bVar.F0;
                                if (k8bVar != null) {
                                    k8bVar.recordHevc = !e9bVar.E0.i();
                                }
                                e9bVar.M0.a(false, true);
                                e9bVar.m0(true);
                                break;
                            } else {
                                e9bVar.D0 = mk2Var;
                                t8bVar.o(mk2Var);
                                e9bVar.M0.setSelected(mk2Var);
                                int indexOf = mk2.a().indexOf(mk2Var);
                                if (indexOf >= 0) {
                                    e9bVar.M0.a.B0(indexOf);
                                }
                                k8b k8bVar2 = e9bVar.F0;
                                if (k8bVar2 != null) {
                                    k8bVar2.recordHevc = !e9bVar.E0.i();
                                }
                                e9bVar.K0.setDrawable(new nk2(mk2Var, false));
                                e9bVar.c0(e9bVar.L0, e9bVar.M0.e, true);
                                e9bVar.S0.e(true, e9bVar.E0.i() ? e9bVar.E0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    e9bVar.P1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            s5b l2 = s5b.l((vp6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = e9bVar.z0;
                            l2.K0 = e9bVar.A0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (e9bVar.O1 == null) {
                                    e9bVar.O1 = l2;
                                } else {
                                    if (e9bVar.L1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        e9bVar.L1 = arrayList3;
                                        arrayList3.add(e9bVar.O1);
                                    }
                                    if (e9bVar.L1.size() < 10) {
                                        e9bVar.L1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (e9bVar.E0.l(l2)) {
                                e9bVar.O1 = s5b.a(e9bVar.E0.getLayout(), e9bVar.E0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (e9bVar.L1 != null) {
                        e9bVar.i0(false, true);
                        e9bVar.U0.a(e9bVar.S1);
                        u69 u69Var = e9bVar.S0;
                        boolean z6 = e9bVar.S1 == 1;
                        u69Var.r0 = -1.0f;
                        u69Var.s0 = z6;
                        u69Var.invalidate();
                        e9bVar.M1 = new ArrayList();
                        e9bVar.N1 = new ArrayList();
                        for (int i8 = 0; i8 < e9bVar.L1.size(); i8 = tm6.i(i8, i8, 1, e9bVar.N1)) {
                            e9bVar.M1.add(Integer.valueOf(i8));
                        }
                        e9bVar.E0.n(null);
                        e9bVar.M0.a(false, true);
                        e9bVar.m0(true);
                        e9bVar.d(false);
                        e9bVar.J(1, true);
                        b8b b8bVar = e9bVar.h1;
                        if (b8bVar != null) {
                            ht6 ht6Var = b8bVar.h;
                            if (!b8bVar.M && !b8bVar.Q && (i3 = rd7.g1().getInt("multistorieshint", 0)) < 3) {
                                rd7.g1().edit().putInt("multistorieshint", i3 + 1).apply();
                                pm.r(ht6Var);
                                b8bVar.M = true;
                                b8bVar.invalidate();
                                pm.i3(ht6Var, 5500L);
                            }
                        }
                        av4 av4Var = e9bVar.Q0;
                        if (av4Var != null) {
                            e9bVar.p2 = av4Var.e.d0();
                            e9bVar.q2 = e9bVar.Q0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        s5b s5bVar = e9bVar.O1;
                        if (s5bVar != null) {
                            s5bVar.A();
                        }
                        e9bVar.M0.a(false, true);
                        e9bVar.m0(true);
                        e9bVar.d(false);
                        av4 av4Var2 = e9bVar.Q0;
                        if (av4Var2 != null) {
                            e9bVar.p2 = av4Var2.e.d0();
                            e9bVar.q2 = e9bVar.Q0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
