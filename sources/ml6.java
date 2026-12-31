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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ml6 implements tjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss7 b;

    public /* synthetic */ ml6(ss7 ss7Var, byte b) {
        this.a = b;
        this.b = ss7Var;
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
    @Override // tjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        z77 z77Var;
        z77 z77Var2;
        boolean z3;
        ky0 ky0Var;
        int i3;
        il2 il2Var;
        byte b = this.a;
        ss7 ss7Var = this.b;
        switch (b) {
            case 0:
                sl6 sl6Var = (sl6) ss7Var;
                Long l = (Long) obj;
                egd egdVar = (egd) obj2;
                String str2 = (String) obj3;
                aa6 aa6Var = sl6Var.n;
                tl6 tl6Var = sl6Var.n0;
                sl6Var.m0 = null;
                sl6Var.l0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (tl6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            zhf h = zhf.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == tl6Var.I) {
                                if (zhf.w0 != i4) {
                                    ((LaunchActivity) tl6Var.getParentActivity()).P0(i4);
                                }
                                tl6Var.finishFragment();
                                tl6Var.O1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = n21.a;
                            j41.b0(tl6Var).g0(str2, false);
                            break;
                        } else {
                            twd twdVar = new twd();
                            i = ((e) tl6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(twdVar, new nl6(sl6Var, (byte) 1), 10);
                        }
                    }
                    if (egdVar instanceof fgd) {
                        tl6Var.S1((fgd) egdVar, false);
                        break;
                    }
                } else if (aa6Var != null && "CANCELLED".equals(str2)) {
                    aa6Var.setText(pm.I2(pm.S2(rf6.M0(2131744324, null), -1, 0, new jl6(sl6Var, (byte) 5), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) ss7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (clickableSpan instanceof URLSpan) {
                    String url = ((URLSpan) clickableSpan).getURL();
                    sy0 sy0Var = new sy0(1, photoViewer.z2, (Context) photoViewer.H, false);
                    sy0Var.o0(-14933463);
                    sy0Var.E(-14933463);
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
                            if (i2 < 0 || (z77Var = photoViewer.V4) == null || z77Var.r1) {
                                z = true;
                            } else {
                                if (!z77.Z4(z77Var.k) && !photoViewer.V4.u4() && !z77.f5(photoViewer.V4.k) && !photoViewer.V4.W3() && (z77Var2 = photoViewer.V4.C) != null) {
                                    z77Var = z77Var2;
                                }
                                long E0 = z77.E0(z77Var.k);
                                int j1 = z77Var.j1();
                                jfc jfcVar = z77Var.k.fwd_from;
                                if (jfcVar != null) {
                                    bnc bncVar = jfcVar.saved_from_peer;
                                    if (bncVar != null) {
                                        E0 = z77.G1(bncVar);
                                        j1 = z77Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        bnc bncVar2 = jfcVar.from_id;
                                        if (bncVar2 != null) {
                                            E0 = z77.G1(bncVar2);
                                            j1 = z77Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = nth.y(E0);
                                int i5 = photoViewer.X;
                                boolean z5 = true;
                                if (y) {
                                    String K = gd2.K(false, gg7.w1(i5).O0(Long.valueOf(-E0)));
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + j1 + "?t=" + pm.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    s8d b2 = gg7.w1(i5).b2(Long.valueOf(E0));
                                    String p = iif.p(b2);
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
                        sy0Var.R = str;
                        sy0Var.S = false;
                        String M0 = rf6.M0(2131747349, null);
                        String M02 = rf6.M0(2131751685, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: rf8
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
                                    String M03 = z2 ? rf6.M0(2131746827, "PhoneCopied") : str3.startsWith("#") ? rf6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? rf6.M0(2131743078, "UsernameCopied") : rf6.M0(2131748557, "LinkCopied");
                                    if (pm.H3()) {
                                        new j41(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M03).j();
                                    }
                                }
                            }
                        };
                        sy0Var.O = charSequenceArr;
                        sy0Var.N = onClickListener;
                        sy0Var.J0 = new fg(runnable, (byte) 2);
                        sy0Var.s = z3;
                        sy0Var.show();
                        photoViewer.i0.performHapticFeedback(0, 2);
                        sy0Var.s0(0, -1, -1);
                        sy0Var.s0(1, -1, -1);
                        sy0Var.o0(-14933463);
                        ky0Var = sy0Var.n0;
                        if (ky0Var != null) {
                            ky0Var.setTextColor(-7697782);
                        }
                        sy0Var.j0 = true;
                        sy0Var.h = true;
                        pm.t3(sy0Var, -14933463, false, null);
                        pm.n3(sy0Var, false);
                        sy0Var.s = true;
                        break;
                    }
                    i2 = -1;
                    if (!url.startsWith("mailto:")) {
                    }
                    sy0Var.R = str;
                    sy0Var.S = false;
                    String M03 = rf6.M0(2131747349, null);
                    String M022 = rf6.M0(2131751685, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: rf8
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
                                String M032 = z2 ? rf6.M0(2131746827, "PhoneCopied") : str3.startsWith("#") ? rf6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? rf6.M0(2131743078, "UsernameCopied") : rf6.M0(2131748557, "LinkCopied");
                                if (pm.H3()) {
                                    new j41(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M032).j();
                                }
                            }
                        }
                    };
                    sy0Var.O = charSequenceArr2;
                    sy0Var.N = onClickListener2;
                    sy0Var.J0 = new fg(runnable, (byte) 2);
                    sy0Var.s = z3;
                    sy0Var.show();
                    photoViewer.i0.performHapticFeedback(0, 2);
                    sy0Var.s0(0, -1, -1);
                    sy0Var.s0(1, -1, -1);
                    sy0Var.o0(-14933463);
                    ky0Var = sy0Var.n0;
                    if (ky0Var != null) {
                    }
                    sy0Var.j0 = true;
                    sy0Var.h = true;
                    pm.t3(sy0Var, -14933463, false, null);
                    pm.n3(sy0Var, false);
                    sy0Var.s = true;
                } else if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                neb nebVar = (neb) ss7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (nebVar.j0 == 0 && arrayList != null && !arrayList.isEmpty() && nebVar.t2 == null && !nebVar.a0 && nebVar.I()) {
                    nebVar.L1 = null;
                    nebVar.M1 = null;
                    nebVar.N1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + nebVar.E0.getFilledCount() > nebVar.E0.getTotalCount()) {
                            int size = arrayList.size() + nebVar.E0.getFilledCount();
                            ArrayList a = il2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    il2Var = (il2) obj4;
                                    if (il2Var.e.size() >= size) {
                                    }
                                } else {
                                    il2Var = null;
                                }
                            }
                            ceb cebVar = nebVar.E0;
                            if (il2Var == null) {
                                cebVar.o(null);
                                nebVar.E0.b();
                                nebVar.M0.setSelected((il2) null);
                                tdb tdbVar = nebVar.F0;
                                if (tdbVar != null) {
                                    tdbVar.recordHevc = !nebVar.E0.i();
                                }
                                nebVar.M0.a(false, true);
                                nebVar.m0(true);
                                break;
                            } else {
                                nebVar.D0 = il2Var;
                                cebVar.o(il2Var);
                                nebVar.M0.setSelected(il2Var);
                                int indexOf = il2.a().indexOf(il2Var);
                                if (indexOf >= 0) {
                                    nebVar.M0.a.B0(indexOf);
                                }
                                tdb tdbVar2 = nebVar.F0;
                                if (tdbVar2 != null) {
                                    tdbVar2.recordHevc = !nebVar.E0.i();
                                }
                                nebVar.K0.setDrawable(new jl2(il2Var, false));
                                nebVar.c0(nebVar.L0, nebVar.M0.e, true);
                                nebVar.S0.e(true, nebVar.E0.i() ? nebVar.E0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    nebVar.P1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            bbb l2 = bbb.l((ds6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = nebVar.z0;
                            l2.K0 = nebVar.A0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (nebVar.O1 == null) {
                                    nebVar.O1 = l2;
                                } else {
                                    if (nebVar.L1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        nebVar.L1 = arrayList3;
                                        arrayList3.add(nebVar.O1);
                                    }
                                    if (nebVar.L1.size() < 10) {
                                        nebVar.L1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (nebVar.E0.l(l2)) {
                                nebVar.O1 = bbb.a(nebVar.E0.getLayout(), nebVar.E0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (nebVar.L1 != null) {
                        nebVar.i0(false, true);
                        nebVar.U0.a(nebVar.S1);
                        ka9 ka9Var = nebVar.S0;
                        boolean z6 = nebVar.S1 == 1;
                        ka9Var.r0 = -1.0f;
                        ka9Var.s0 = z6;
                        ka9Var.invalidate();
                        nebVar.M1 = new ArrayList();
                        nebVar.N1 = new ArrayList();
                        for (int i8 = 0; i8 < nebVar.L1.size(); i8 = zo6.h(i8, i8, 1, nebVar.N1)) {
                            nebVar.M1.add(Integer.valueOf(i8));
                        }
                        nebVar.E0.n(null);
                        nebVar.M0.a(false, true);
                        nebVar.m0(true);
                        nebVar.d(false);
                        nebVar.J(1, true);
                        kdb kdbVar = nebVar.h1;
                        if (kdbVar != null) {
                            pt6 pt6Var = kdbVar.h;
                            if (!kdbVar.M && !kdbVar.Q && (i3 = gg7.g1().getInt("multistorieshint", 0)) < 3) {
                                gg7.g1().edit().putInt("multistorieshint", i3 + 1).apply();
                                pm.r(pt6Var);
                                kdbVar.M = true;
                                kdbVar.invalidate();
                                pm.i3(pt6Var, 5500L);
                            }
                        }
                        uw4 uw4Var = nebVar.Q0;
                        if (uw4Var != null) {
                            nebVar.p2 = uw4Var.e.d0();
                            nebVar.q2 = nebVar.Q0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        bbb bbbVar = nebVar.O1;
                        if (bbbVar != null) {
                            bbbVar.A();
                        }
                        nebVar.M0.a(false, true);
                        nebVar.m0(true);
                        nebVar.d(false);
                        uw4 uw4Var2 = nebVar.Q0;
                        if (uw4Var2 != null) {
                            nebVar.p2 = uw4Var2.e.d0();
                            nebVar.q2 = nebVar.Q0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
