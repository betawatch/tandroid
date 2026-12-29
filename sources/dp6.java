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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class dp6 implements pbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax7 b;

    public /* synthetic */ dp6(ax7 ax7Var, byte b) {
        this.a = b;
        this.b = ax7Var;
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
    @Override // pbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        boolean z;
        final String str;
        final boolean z2;
        dc7 dc7Var;
        dc7 dc7Var2;
        boolean z3;
        vy0 vy0Var;
        int i3;
        vm2 vm2Var;
        byte b = this.a;
        ax7 ax7Var = this.b;
        switch (b) {
            case 0:
                jp6 jp6Var = (jp6) ax7Var;
                Long l = (Long) obj;
                c8d c8dVar = (c8d) obj2;
                String str2 = (String) obj3;
                od6 od6Var = jp6Var.n;
                kp6 kp6Var = jp6Var.m0;
                jp6Var.l0 = null;
                jp6Var.k0 = false;
                if (str2 == null || (!"EMPTY".equals(str2) && !"CANCELLED".equals(str2))) {
                    if (l.longValue() != 0 && (kp6Var.getParentActivity() instanceof LaunchActivity)) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            t9f h = t9f.h(i4);
                            if (h.o() && h.e() == l.longValue() && ConnectionsManager.getInstance(i4).isTestBackend() == kp6Var.I) {
                                if (t9f.w0 != i4) {
                                    ((LaunchActivity) kp6Var.getParentActivity()).P0(i4);
                                }
                                kp6Var.finishFragment();
                                kp6Var.O1(false, true);
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (!str2.contains("SESSION_PASSWORD_NEEDED")) {
                            boolean z4 = z21.a;
                            v41.b0(kp6Var).f0(str2, false);
                            break;
                        } else {
                            rnd rndVar = new rnd();
                            i = ((e) kp6Var).currentAccount;
                            ConnectionsManager.getInstance(i).sendRequest(rndVar, new ep6(jp6Var, (byte) 1), 10);
                        }
                    }
                    if (c8dVar instanceof d8d) {
                        kp6Var.S1((d8d) c8dVar, false);
                        break;
                    }
                } else if (od6Var != null && "CANCELLED".equals(str2)) {
                    od6Var.setText(nm.I2(nm.S2(fj6.M0(2131744326, null), -1, 0, new ap6(jp6Var, (byte) 5), null), true));
                    break;
                }
                break;
            case 1:
                final PhotoViewer photoViewer = (PhotoViewer) ax7Var;
                final ClickableSpan clickableSpan = (ClickableSpan) obj;
                final TextView textView = (TextView) obj2;
                Runnable runnable = (Runnable) obj3;
                Drawable[] drawableArr = PhotoViewer.m9;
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
                            if (i2 < 0 || (dc7Var = photoViewer.V4) == null || dc7Var.r1) {
                                z = true;
                            } else {
                                if (!dc7.Z4(dc7Var.k) && !photoViewer.V4.u4() && !dc7.f5(photoViewer.V4.k) && !photoViewer.V4.W3() && (dc7Var2 = photoViewer.V4.C) != null) {
                                    dc7Var = dc7Var2;
                                }
                                long E0 = dc7.E0(dc7Var.k);
                                int j1 = dc7Var.j1();
                                zhc zhcVar = dc7Var.k.fwd_from;
                                if (zhcVar != null) {
                                    ukc ukcVar = zhcVar.saved_from_peer;
                                    if (ukcVar != null) {
                                        E0 = dc7.G1(ukcVar);
                                        j1 = dc7Var.k.fwd_from.saved_from_msg_id;
                                    } else {
                                        ukc ukcVar2 = zhcVar.from_id;
                                        if (ukcVar2 != null) {
                                            E0 = dc7.G1(ukcVar2);
                                            j1 = dc7Var.k.fwd_from.channel_post;
                                        }
                                    }
                                }
                                boolean y = gj3.y(E0);
                                int i5 = photoViewer.X;
                                boolean z5 = true;
                                if (y) {
                                    String K = qe2.K(mk7.w1(i5).O0(Long.valueOf(-E0)), false);
                                    z = z5;
                                    if (K != null) {
                                        url = "https://t.me/" + K + "/" + j1 + "?t=" + nm.o0(i2);
                                        z = z5;
                                    }
                                } else {
                                    k2d b2 = mk7.w1(i5).b2(Long.valueOf(E0));
                                    String p = faf.p(b2);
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
                        String M0 = fj6.M0(2131747349, null);
                        String M02 = fj6.M0(2131751685, null);
                        CharSequence[] charSequenceArr = new CharSequence[2];
                        charSequenceArr[0] = M0;
                        charSequenceArr[z3] = M02;
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: mk8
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
                                    nm.g(str3);
                                    String M03 = z2 ? fj6.M0(2131746827, "PhoneCopied") : str3.startsWith("#") ? fj6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? fj6.M0(2131743080, "UsernameCopied") : fj6.M0(2131748557, "LinkCopied");
                                    if (nm.H3()) {
                                        new v41(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M03).j();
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
                    String M03 = fj6.M0(2131747349, null);
                    String M022 = fj6.M0(2131751685, null);
                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                    charSequenceArr2[0] = M03;
                    charSequenceArr2[z3] = M022;
                    DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: mk8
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
                                nm.g(str3);
                                String M032 = z2 ? fj6.M0(2131746827, "PhoneCopied") : str3.startsWith("#") ? fj6.M0(2131749004, "HashtagCopied") : str3.startsWith("@") ? fj6.M0(2131743080, "UsernameCopied") : fj6.M0(2131748557, "LinkCopied");
                                if (nm.H3()) {
                                    new v41(photoViewer2.i0, photoViewer2.z2).Q(R.raw.voip_invite, 36, M032).j();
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
                rlb rlbVar = (rlb) ax7Var;
                Boolean bool = (Boolean) obj;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj3;
                if (rlbVar.j0 == 0 && arrayList != null && !arrayList.isEmpty() && rlbVar.t2 == null && !rlbVar.a0 && rlbVar.I()) {
                    rlbVar.L1 = null;
                    rlbVar.M1 = null;
                    rlbVar.N1 = null;
                    if (bool.booleanValue()) {
                        if (arrayList.size() + rlbVar.E0.getFilledCount() > rlbVar.E0.getTotalCount()) {
                            int size = arrayList.size() + rlbVar.E0.getFilledCount();
                            ArrayList a = vm2.a();
                            int size2 = a.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size2) {
                                    Object obj4 = a.get(i6);
                                    i6++;
                                    vm2Var = (vm2) obj4;
                                    if (vm2Var.e.size() >= size) {
                                    }
                                } else {
                                    vm2Var = null;
                                }
                            }
                            glb glbVar = rlbVar.E0;
                            if (vm2Var == null) {
                                glbVar.o(null);
                                rlbVar.E0.b();
                                rlbVar.M0.setSelected((vm2) null);
                                xkb xkbVar = rlbVar.F0;
                                if (xkbVar != null) {
                                    xkbVar.recordHevc = !rlbVar.E0.i();
                                }
                                rlbVar.M0.a(false, true);
                                rlbVar.m0(true);
                                break;
                            } else {
                                rlbVar.D0 = vm2Var;
                                glbVar.o(vm2Var);
                                rlbVar.M0.setSelected(vm2Var);
                                int indexOf = vm2.a().indexOf(vm2Var);
                                if (indexOf >= 0) {
                                    rlbVar.M0.a.B0(indexOf);
                                }
                                xkb xkbVar2 = rlbVar.F0;
                                if (xkbVar2 != null) {
                                    xkbVar2.recordHevc = !rlbVar.E0.i();
                                }
                                rlbVar.K0.setDrawable(new wm2(vm2Var, false));
                                rlbVar.c0(rlbVar.L0, rlbVar.M0.e, true);
                                rlbVar.S0.e(true, rlbVar.E0.i() ? rlbVar.E0.getFilledProgress() : 0.0f);
                            }
                        }
                    }
                    rlbVar.P1 = true;
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList.size()) {
                            fib l2 = fib.l((bw6) arrayList.get(i7));
                            l2.M0 = (Bitmap) arrayList2.get(i7);
                            l2.J0 = rlbVar.z0;
                            l2.K0 = rlbVar.A0;
                            l2.z();
                            if (!bool.booleanValue()) {
                                if (rlbVar.O1 == null) {
                                    rlbVar.O1 = l2;
                                } else {
                                    if (rlbVar.L1 == null) {
                                        ArrayList arrayList3 = new ArrayList();
                                        rlbVar.L1 = arrayList3;
                                        arrayList3.add(rlbVar.O1);
                                    }
                                    if (rlbVar.L1.size() < 10) {
                                        rlbVar.L1.add(l2);
                                    }
                                }
                                i7++;
                            } else if (rlbVar.E0.l(l2)) {
                                rlbVar.O1 = fib.a(rlbVar.E0.getLayout(), rlbVar.E0.getContent());
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (rlbVar.L1 != null) {
                        rlbVar.i0(false, true);
                        rlbVar.U0.a(rlbVar.S1);
                        vf9 vf9Var = rlbVar.S0;
                        boolean z6 = rlbVar.S1 == 1;
                        vf9Var.r0 = -1.0f;
                        vf9Var.s0 = z6;
                        vf9Var.invalidate();
                        rlbVar.M1 = new ArrayList();
                        rlbVar.N1 = new ArrayList();
                        for (int i8 = 0; i8 < rlbVar.L1.size(); i8 = zt6.g(i8, i8, 1, rlbVar.N1)) {
                            rlbVar.M1.add(Integer.valueOf(i8));
                        }
                        rlbVar.E0.n(null);
                        rlbVar.M0.a(false, true);
                        rlbVar.m0(true);
                        rlbVar.d(false);
                        rlbVar.J(1, true);
                        okb okbVar = rlbVar.h1;
                        if (okbVar != null) {
                            yv6 yv6Var = okbVar.h;
                            if (!okbVar.M && !okbVar.Q && (i3 = mk7.g1().getInt("multistorieshint", 0)) < 3) {
                                mk7.g1().edit().putInt("multistorieshint", i3 + 1).apply();
                                nm.r(yv6Var);
                                okbVar.M = true;
                                okbVar.invalidate();
                                nm.i3(yv6Var, 5500L);
                            }
                        }
                        kz4 kz4Var = rlbVar.Q0;
                        if (kz4Var != null) {
                            rlbVar.p2 = kz4Var.e.d0();
                            rlbVar.q2 = rlbVar.Q0.getSelectedAlbum();
                            break;
                        }
                    } else {
                        fib fibVar = rlbVar.O1;
                        if (fibVar != null) {
                            fibVar.A();
                        }
                        rlbVar.M0.a(false, true);
                        rlbVar.m0(true);
                        rlbVar.d(false);
                        kz4 kz4Var2 = rlbVar.Q0;
                        if (kz4Var2 != null) {
                            rlbVar.p2 = kz4Var2.e.d0();
                            rlbVar.q2 = rlbVar.Q0.getSelectedAlbum();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
