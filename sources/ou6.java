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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ou6 implements zfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m28 b;

    public /* synthetic */ ou6(m28 m28Var, byte b) {
        this.a = b;
        this.b = m28Var;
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
    @Override // zfe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        hh7 hh7Var;
        hh7 hh7Var2;
        boolean z3;
        vz0 vz0Var;
        int i3;
        ip2 ip2Var;
        byte b = this.a;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                uu6 uu6Var = (uu6) m28Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                nj6 nj6Var = uu6Var.n;
                vu6 vu6Var = uu6Var.m0;
                uu6Var.l0 = null;
                uu6Var.k0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (vu6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            aee h = aee.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == vu6Var.I) {
                                if (aee.w0 != i4) {
                                    ((LaunchActivity) vu6Var.getParentActivity()).P0(i4);
                                }
                                vu6Var.finishFragment();
                                vu6Var.O1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = z31.a;
                            w51.b0(vu6Var).f0(str2, false);
                            break;
                        } else {
                            hrc hrcVar = new hrc();
                            i = ((e) vu6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(hrcVar, new pu6(uu6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        vu6Var.S1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (nj6Var != null && "CANCELLED".equals(str2)) {
                    nj6Var.setText(an.I2(an.S2(oo6.M0(2131744359, null), -1, 0, new lu6(uu6Var, (byte) 5), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) m28Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    d01 d01Var = new d01(1, photoViewer.z2, (Context) photoViewer.H, false);
                    d01Var.p0(-14933463);
                    d01Var.E(-14933463);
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
                            if (i2 < 0 || (hh7Var = photoViewer.V4) == null || hh7Var.r1) {
                                z = true;
                            } else {
                                if (!hh7.X4(hh7Var.k) && !photoViewer.V4.s4() && !hh7.d5(photoViewer.V4.k) && !photoViewer.V4.U3() && (hh7Var2 = photoViewer.V4.C) != null) {
                                    hh7Var = hh7Var2;
                                }
                                long E0 = hh7.E0(hh7Var.k);
                                int i1 = hh7Var.i1();
                                TLRPC.MessageFwdHeader messageFwdHeader = hh7Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        E0 = hh7.F1(peer);
                                        i1 = hh7Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            E0 = hh7.F1(peer2);
                                            i1 = hh7Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = cm3.y(E0);
                                int i5 = photoViewer.X;
                                boolean z5 = true;
                                if (y) {
                                    String K = xg2.K(wp7.w1(i5).O0(Long.valueOf(-E0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + i1 + "?t=" + an.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User b2 = wp7.w1(i5).b2(Long.valueOf(E0));
                                    String p = nee.p(b2);
                                    z = z5;
                                    z = z5;
                                    if (b2 != null && p != null) {
                                        url = "https://t.me/" + p + "/" + i1 + "?t=" + an.o0(i2);
                                        z = z5;
                                    }
                                }
                            }
                            str = url;
                            z2 = false;
                            z3 = z;
                        }
                        d01Var.R = str;
                        d01Var.S = false;
                        String M0 = oo6.M0(2131747382, null);
                        String M02 = oo6.M0(2131751685, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: eq8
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
                                    an.g(str3);
                                    String M03 = z2 ? oo6.M0(2131746860, "PhoneCopied") : str3.startsWith("#") ? oo6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? oo6.M0(2131743114, "UsernameCopied") : oo6.M0(2131748560, "LinkCopied");
                                    if (an.H3()) {
                                        new w51(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        d01Var.O = charSequenceArr;
                        d01Var.N = onClickListener;
                        d01Var.J0 = new qf(runnable, (byte) 2);
                        d01Var.s = z3;
                        d01Var.show();
                        photoViewer.i0.performHapticFeedback(0, 2);
                        d01Var.t0(0, -1, -1);
                        d01Var.t0(1, -1, -1);
                        d01Var.p0(-14933463);
                        vz0Var = d01Var.n0;
                        if (vz0Var != null) {
                            vz0Var.setTextColor(-7697782);
                        }
                        d01Var.j0 = true;
                        d01Var.h = true;
                        an.t3(d01Var, -14933463, false, null);
                        an.n3(d01Var, false);
                        d01Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    d01Var.R = str;
                    d01Var.S = false;
                    String M03 = oo6.M0(2131747382, null);
                    String M022 = oo6.M0(2131751685, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: eq8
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
                                an.g(str3);
                                String M032 = z2 ? oo6.M0(2131746860, "PhoneCopied") : str3.startsWith("#") ? oo6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? oo6.M0(2131743114, "UsernameCopied") : oo6.M0(2131748560, "LinkCopied");
                                if (an.H3()) {
                                    new w51(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    d01Var.O = charSequenceArr2;
                    d01Var.N = onClickListener2;
                    d01Var.J0 = new qf(runnable, (byte) 2);
                    d01Var.s = z3;
                    d01Var.show();
                    photoViewer.i0.performHapticFeedback(0, 2);
                    d01Var.t0(0, -1, -1);
                    d01Var.t0(1, -1, -1);
                    d01Var.p0(-14933463);
                    vz0Var = d01Var.n0;
                    if (vz0Var != null) {
                    }
                    d01Var.j0 = true;
                    d01Var.h = true;
                    an.t3(d01Var, -14933463, false, null);
                    an.n3(d01Var, false);
                    d01Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                nub nubVar = (nub) m28Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (nubVar.j0 == 0 && arrayList != null && !arrayList.isEmpty() && nubVar.t2 == null && !nubVar.a0 && nubVar.I()) {
                    nubVar.L1 = null;
                    nubVar.M1 = null;
                    nubVar.N1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + nubVar.E0.getFilledCount() > nubVar.E0.getTotalCount()) {
                            int size = arrayList.size() + nubVar.E0.getFilledCount();
                            ArrayList a = ip2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    ip2Var = (ip2) obj4;
                                    if (ip2Var.e.size() >= size) {
                                    }
                                } else {
                                    ip2Var = null;
                                }
                            }
                            bub bubVar = nubVar.E0;
                            if (ip2Var == null) {
                                bubVar.o(null);
                                nubVar.E0.b();
                                nubVar.M0.setSelected((ip2) null);
                                stb stbVar = nubVar.F0;
                                if (stbVar != null) {
                                    stbVar.recordHevc = !nubVar.E0.i();
                                }
                                nubVar.M0.a(false, true);
                                nubVar.m0(true);
                                break;
                            } else {
                                nubVar.D0 = ip2Var;
                                bubVar.o(ip2Var);
                                nubVar.M0.setSelected(ip2Var);
                                int indexOf = ip2.a().indexOf(ip2Var);
                                if (indexOf >= 0) {
                                    nubVar.M0.a.B0(indexOf);
                                }
                                stb stbVar2 = nubVar.F0;
                                if (stbVar2 != null) {
                                    stbVar2.recordHevc = !nubVar.E0.i();
                                }
                                nubVar.K0.setDrawable(new jp2(ip2Var, false));
                                nubVar.c0(nubVar.L0, nubVar.M0.e, true);
                                nubVar.S0.e(true, nubVar.E0.i() ? nubVar.E0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    nubVar.P1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            vqb l2 = vqb.l((f17) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = nubVar.z0;
                            l2.K0 = nubVar.A0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (nubVar.O1 == null) {
                                    nubVar.O1 = l2;
                                } else {
                                    if (nubVar.L1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        nubVar.L1 = arrayList3;
                                        arrayList3.add(nubVar.O1);
                                    }
                                    if (nubVar.L1.size() < 10) {
                                        nubVar.L1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (nubVar.E0.l(l2)) {
                                nubVar.O1 = vqb.a(nubVar.E0.getLayout(), nubVar.E0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (nubVar.L1 != null) {
                        nubVar.i0(false, true);
                        nubVar.U0.a(nubVar.S1);
                        im9 im9Var = nubVar.S0;
                        boolean z6 = nubVar.S1 == 1;
                        im9Var.r0 = -1.0f;
                        im9Var.s0 = z6;
                        im9Var.invalidate();
                        nubVar.M1 = new ArrayList();
                        nubVar.N1 = new ArrayList();
                        for (int i8 = 0; i8 < nubVar.L1.size(); i8 = cz6.f(i8, i8, 1, nubVar.N1)) {
                            nubVar.M1.add(Integer.valueOf(i8));
                        }
                        nubVar.E0.n(null);
                        nubVar.M0.a(false, true);
                        nubVar.m0(true);
                        nubVar.d(false);
                        nubVar.J(1, true);
                        itb itbVar = nubVar.h1;
                        if (itbVar != null) {
                            o47 o47Var = itbVar.h;
                            if (!itbVar.M && !itbVar.Q && (i3 = wp7.g1().getInt("multistorieshint", 0)) < 3) {
                                wp7.g1().edit().putInt("multistorieshint", i3 + 1).apply();
                                an.r(o47Var);
                                itbVar.M = true;
                                itbVar.invalidate();
                                an.i3(o47Var, 5500L);
                            }
                        }
                        j35 j35Var = nubVar.Q0;
                        if (j35Var != null) {
                            nubVar.p2 = j35Var.e.d0();
                            nubVar.q2 = nubVar.Q0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        vqb vqbVar = nubVar.O1;
                        if (vqbVar != null) {
                            vqbVar.A();
                        }
                        nubVar.M0.a(false, true);
                        nubVar.m0(true);
                        nubVar.d(false);
                        j35 j35Var2 = nubVar.Q0;
                        if (j35Var2 != null) {
                            nubVar.p2 = j35Var2.e.d0();
                            nubVar.q2 = nubVar.Q0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
