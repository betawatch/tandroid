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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qu6 implements lhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a38 b;

    public /* synthetic */ qu6(a38 a38Var, byte b) {
        this.a = b;
        this.b = a38Var;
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
    @Override // lhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        vh7 vh7Var;
        vh7 vh7Var2;
        boolean z3;
        vz0 vz0Var;
        int i3;
        jp2 jp2Var;
        byte b = this.a;
        a38 a38Var = this.b;
        switch (b) {
            case 0:
                wu6 wu6Var = (wu6) a38Var;
                Long l = (Long) obj;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj2;
                String str2 = (String) obj3;
                pj6 pj6Var = wu6Var.n;
                xu6 xu6Var = wu6Var.m0;
                wu6Var.l0 = null;
                wu6Var.k0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (xu6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            mfe h = mfe.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == xu6Var.I) {
                                if (mfe.w0 != i4) {
                                    ((LaunchActivity) xu6Var.getParentActivity()).P0(i4);
                                }
                                xu6Var.finishFragment();
                                xu6Var.O1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = a41.a;
                            x51.b0(xu6Var).f0(str2, false);
                            break;
                        } else {
                            psc pscVar = new psc();
                            i = ((e) xu6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(pscVar, new ru6(wu6Var, (byte) 1), 10);
                        }
                    }
                    if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
                        xu6Var.S1((TLRPC.TL_auth_authorization) auth_authorization, false);
                        break;
                    }
                } else if (pj6Var != null && "CANCELLED".equals(str2)) {
                    pj6Var.setText(an.I2(an.S2(qo6.M0(2131744359, null), -1, 0, new nu6(wu6Var, (byte) 5), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) a38Var;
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
                            if (i2 < 0 || (vh7Var = photoViewer.V4) == null || vh7Var.r1) {
                                z = true;
                            } else {
                                if (!vh7.X4(vh7Var.k) && !photoViewer.V4.s4() && !vh7.d5(photoViewer.V4.k) && !photoViewer.V4.U3() && (vh7Var2 = photoViewer.V4.C) != null) {
                                    vh7Var = vh7Var2;
                                }
                                long E0 = vh7.E0(vh7Var.k);
                                int i1 = vh7Var.i1();
                                TLRPC.MessageFwdHeader messageFwdHeader = vh7Var.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                                    if (peer != null) {
                                        E0 = vh7.F1(peer);
                                        i1 = vh7Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        TLRPC.Peer peer2 = messageFwdHeader.from_id;
                                        if (peer2 != null) {
                                            E0 = vh7.F1(peer2);
                                            i1 = vh7Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = dm3.y(E0);
                                int i5 = photoViewer.X;
                                boolean z5 = true;
                                if (y) {
                                    String K = yg2.K(kq7.w1(i5).O0(Long.valueOf(-E0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + i1 + "?t=" + an.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    TLRPC.User b2 = kq7.w1(i5).b2(Long.valueOf(E0));
                                    String p = zfe.p(b2);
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
                        String M0 = qo6.M0(2131747382, null);
                        String M02 = qo6.M0(2131751685, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: er8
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
                                    String M03 = z2 ? qo6.M0(2131746860, "PhoneCopied") : str3.startsWith("#") ? qo6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? qo6.M0(2131743114, "UsernameCopied") : qo6.M0(2131748560, "LinkCopied");
                                    if (an.H3()) {
                                        new x51(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M03).j();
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
                    String M03 = qo6.M0(2131747382, null);
                    String M022 = qo6.M0(2131751685, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: er8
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
                                String M032 = z2 ? qo6.M0(2131746860, "PhoneCopied") : str3.startsWith("#") ? qo6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? qo6.M0(2131743114, "UsernameCopied") : qo6.M0(2131748560, "LinkCopied");
                                if (an.H3()) {
                                    new x51(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M032).j();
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
                lvb lvbVar = (lvb) a38Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (lvbVar.j0 == 0 && arrayList != null && !arrayList.isEmpty() && lvbVar.t2 == null && !lvbVar.a0 && lvbVar.I()) {
                    lvbVar.L1 = null;
                    lvbVar.M1 = null;
                    lvbVar.N1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + lvbVar.E0.getFilledCount() > lvbVar.E0.getTotalCount()) {
                            int size = arrayList.size() + lvbVar.E0.getFilledCount();
                            ArrayList a = jp2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    jp2Var = (jp2) obj4;
                                    if (jp2Var.e.size() >= size) {
                                    }
                                } else {
                                    jp2Var = null;
                                }
                            }
                            avb avbVar = lvbVar.E0;
                            if (jp2Var == null) {
                                avbVar.o(null);
                                lvbVar.E0.b();
                                lvbVar.M0.setSelected((jp2) null);
                                rub rubVar = lvbVar.F0;
                                if (rubVar != null) {
                                    rubVar.recordHevc = !lvbVar.E0.i();
                                }
                                lvbVar.M0.a(false, true);
                                lvbVar.m0(true);
                                break;
                            } else {
                                lvbVar.D0 = jp2Var;
                                avbVar.o(jp2Var);
                                lvbVar.M0.setSelected(jp2Var);
                                int indexOf = jp2.a().indexOf(jp2Var);
                                if (indexOf >= 0) {
                                    lvbVar.M0.a.B0(indexOf);
                                }
                                rub rubVar2 = lvbVar.F0;
                                if (rubVar2 != null) {
                                    rubVar2.recordHevc = !lvbVar.E0.i();
                                }
                                lvbVar.K0.setDrawable(new kp2(jp2Var, false));
                                lvbVar.c0(lvbVar.L0, lvbVar.M0.e, true);
                                lvbVar.S0.e(true, lvbVar.E0.i() ? lvbVar.E0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    lvbVar.P1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            urb l2 = urb.l((t17) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = lvbVar.z0;
                            l2.K0 = lvbVar.A0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (lvbVar.O1 == null) {
                                    lvbVar.O1 = l2;
                                } else {
                                    if (lvbVar.L1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        lvbVar.L1 = arrayList3;
                                        arrayList3.add(lvbVar.O1);
                                    }
                                    if (lvbVar.L1.size() < 10) {
                                        lvbVar.L1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (lvbVar.E0.l(l2)) {
                                lvbVar.O1 = urb.a(lvbVar.E0.getLayout(), lvbVar.E0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (lvbVar.L1 != null) {
                        lvbVar.i0(false, true);
                        lvbVar.U0.a(lvbVar.S1);
                        hn9 hn9Var = lvbVar.S0;
                        boolean z6 = lvbVar.S1 == 1;
                        hn9Var.r0 = -1.0f;
                        hn9Var.s0 = z6;
                        hn9Var.invalidate();
                        lvbVar.M1 = new ArrayList();
                        lvbVar.N1 = new ArrayList();
                        for (int i8 = 0; i8 < lvbVar.L1.size(); i8 = qz6.f(i8, i8, 1, lvbVar.N1)) {
                            lvbVar.M1.add(Integer.valueOf(i8));
                        }
                        lvbVar.E0.n(null);
                        lvbVar.M0.a(false, true);
                        lvbVar.m0(true);
                        lvbVar.d(false);
                        lvbVar.J(1, true);
                        hub hubVar = lvbVar.h1;
                        if (hubVar != null) {
                            c57 c57Var = hubVar.h;
                            if (!hubVar.M && !hubVar.Q && (i3 = kq7.g1().getInt("multistorieshint", 0)) < 3) {
                                kq7.g1().edit().putInt("multistorieshint", i3 + 1).apply();
                                an.r(c57Var);
                                hubVar.M = true;
                                hubVar.invalidate();
                                an.i3(c57Var, 5500L);
                            }
                        }
                        k35 k35Var = lvbVar.Q0;
                        if (k35Var != null) {
                            lvbVar.p2 = k35Var.e.d0();
                            lvbVar.q2 = lvbVar.Q0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        urb urbVar = lvbVar.O1;
                        if (urbVar != null) {
                            urbVar.A();
                        }
                        lvbVar.M0.a(false, true);
                        lvbVar.m0(true);
                        lvbVar.d(false);
                        k35 k35Var2 = lvbVar.Q0;
                        if (k35Var2 != null) {
                            lvbVar.p2 = k35Var2.e.d0();
                            lvbVar.q2 = lvbVar.Q0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
