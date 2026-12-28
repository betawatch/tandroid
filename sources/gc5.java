// default package

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.widget.ImageView;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc5 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ gc5(v61 v61Var, v61 v61Var2, or7 or7Var, wie wieVar, rj4 rj4Var, pc5 pc5Var) {
        this.a = (byte) 1;
        this.b = v61Var;
        this.c = v61Var2;
        this.e = or7Var;
        this.d = wieVar;
        this.f = rj4Var;
        this.g = pc5Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        tl3 tl3Var;
        SpannableString spannableString;
        SpannableString spannableString2;
        byte b = this.a;
        byte b2 = 1;
        Object obj2 = this.g;
        Object obj3 = this.d;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.c;
        Object obj7 = this.b;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        switch (b) {
            case 0:
                fs7 fs7Var = (fs7) obj4;
                wie wieVar = (wie) obj3;
                uw6 uw6Var = (uw6) obj2;
                String str = (String) obj;
                ((v61) obj7).setLoading(false);
                ((v61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    u41.d0(str, fs7Var.H, wieVar);
                    uw6Var.run();
                    break;
                } else {
                    fs7Var.dismiss();
                    break;
                }
            case 1:
                v61 v61Var = (v61) obj6;
                or7 or7Var = (or7) obj5;
                wie wieVar2 = (wie) obj3;
                rj4 rj4Var = (rj4) obj4;
                pc5 pc5Var = (pc5) obj2;
                String str2 = (String) obj;
                ((v61) obj7).setLoading(false);
                v61Var.setLoading(false);
                if (str2 != null) {
                    u41.d0(str2, or7Var.H, wieVar2);
                    rj4Var.run();
                    v61Var.setEnabled((pc5Var.n || pc5Var.o) ? false : true);
                    break;
                } else {
                    or7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                d21 d21Var = (d21) obj6;
                j66 j66Var = (j66) obj5;
                ki1 ki1Var = (ki1) obj4;
                Long l = (Long) obj3;
                od2 od2Var = (od2) obj2;
                ahd ahdVar = (ahd) obj;
                String str3 = LaunchActivity.I1;
                if (ahdVar != null) {
                    ki1Var.b(l.longValue(), ahdVar, new gc5(launchActivity, d21Var, l, ahdVar, od2Var, j66Var, (byte) 3));
                    break;
                } else {
                    if (d21Var != null) {
                        d21Var.b();
                    }
                    if (j66Var != null) {
                        j66Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                d21 d21Var2 = (d21) obj6;
                Long l2 = (Long) obj5;
                ahd ahdVar2 = (ahd) obj4;
                od2 od2Var2 = (od2) obj3;
                j66 j66Var2 = (j66) obj2;
                ji1 ji1Var = (ji1) obj;
                String str4 = LaunchActivity.I1;
                if (d21Var2 != null) {
                    d21Var2.b();
                }
                e R = LaunchActivity.R();
                if (R instanceof dq6) {
                    R = ((dq6) R).k0();
                }
                e eVar = R;
                if (eVar != null) {
                    wie resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().N0) {
                        resourceProvider = eVar.getLastStoryViewer().H;
                    }
                    gb6 gb6Var = new gb6(19, launchActivity2.S, resourceProvider, launchActivity2, eVar);
                    gb6Var.n1(ji1Var);
                    if (!(eVar instanceof yv1) ? !(!(eVar instanceof zm3) || (tl3Var = ((zm3) eVar).K3) == null || tl3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((yv1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    gb6Var.m1(ahdVar2, z);
                    gb6Var.o1(l2.longValue());
                    gb6Var.a2 = od2Var2;
                    eVar.showDialog(gb6Var);
                    if (j66Var2 != null) {
                        try {
                            j66Var2.run();
                            break;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final gu7 gu7Var = (gu7) obj7;
                kd6 kd6Var = (kd6) obj6;
                String str5 = (String) obj5;
                rxb rxbVar = (rxb) obj4;
                hx2 hx2Var = (hx2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final qzc qzcVar = (qzc) obj;
                st7 st7Var = gu7Var.a;
                if (st7Var.getParentActivity() != null) {
                    final rzc c2 = qzcVar != null ? gu7Var.a().c2(qzcVar.id) : null;
                    g16 L = g16.L(st7Var, kd6Var);
                    q2a q2aVar = new q2a(st7Var.getParentActivity(), gu7Var.b);
                    L.p = new on1(q2aVar, b2);
                    bg7 bg7Var = new bg7(gu7Var, qzcVar, str5, b2);
                    g16 M = L.M();
                    M.b(R.drawable.ic_ab_back, ki6.M0(2131753710, null), new dp1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, ki6.M0(2131751640, null), new jg7(gu7Var, L, str5, (byte) 20), false);
                    M.b(R.drawable.menu_contact_existing, ki6.M0(2131754368, null), new av6(bg7Var, (byte) 28), false);
                    if (rxbVar == null && (qzcVar == null || !hx2Var.j0.containsKey(Long.valueOf(qzcVar.id)))) {
                        L.b(R.drawable.msg_contact_add, ki6.M0(2131754370, null), new d30(L, M, (byte) 7), false);
                        L.k();
                    }
                    byte b3 = 4;
                    if (qzcVar == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, ki6.M0(2131748749, null), new jg7(gu7Var, str5, hx2Var, (byte) 21), false);
                        L.b(R.drawable.msg_calls_regular, ki6.M0(2131742968, null), new bu7(gu7Var, str5, b3), false);
                        L.b(R.drawable.msg_copy, ki6.M0(2131751683, null), new bu7(gu7Var, str5, (byte) 5), false);
                        L.k();
                        L.p(13, -1, ki6.M0(2131747398, null));
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, ki6.M0(2131745157, null), new yj7(gu7Var, qzcVar, (byte) 25), false);
                        if (!n6f.D(qzcVar)) {
                            CharSequence M0 = ki6.M0(2131742967, null);
                            final byte b4 = z ? (byte) 1 : (byte) 0;
                            L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: cu7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    gu7 gu7Var2 = gu7Var;
                                    switch (b5) {
                                        case 0:
                                            st7 st7Var2 = gu7Var2.a;
                                            rzc rzcVar = c2;
                                            yhf.m(qzcVar, false, rzcVar != null && rzcVar.video_calls_available, st7Var2.getParentActivity(), rzcVar, st7Var2.getAccountInstance());
                                            break;
                                        default:
                                            st7 st7Var3 = gu7Var2.a;
                                            rzc rzcVar2 = c2;
                                            yhf.m(qzcVar, true, rzcVar2 != null && rzcVar2.video_calls_available, st7Var3.getParentActivity(), rzcVar2, st7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            final byte b5 = 1;
                            L.b(R.drawable.msg_videocall, ki6.M0(2131743057, null), new Runnable() { // from class: cu7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b52 = b5;
                                    gu7 gu7Var2 = gu7Var;
                                    switch (b52) {
                                        case 0:
                                            st7 st7Var2 = gu7Var2.a;
                                            rzc rzcVar = c2;
                                            yhf.m(qzcVar, false, rzcVar != null && rzcVar.video_calls_available, st7Var2.getParentActivity(), rzcVar, st7Var2.getAccountInstance());
                                            break;
                                        default:
                                            st7 st7Var3 = gu7Var2.a;
                                            rzc rzcVar2 = c2;
                                            yhf.m(qzcVar, true, rzcVar2 != null && rzcVar2.video_calls_available, st7Var3.getParentActivity(), rzcVar2, st7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, ki6.M0(2131742968, null), new bu7(gu7Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, ki6.M0(2131751683, null), new bu7(gu7Var, str5, (byte) 3), false);
                        L.k();
                        L.n(qzcVar, ki6.M0(2131742992, null), new jg7(gu7Var, q2aVar, qzcVar, (byte) 19));
                    }
                    if (characterStyle instanceof j3f) {
                        String url = ((j3f) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, yv7.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    gu7Var.h(q2aVar, L, kd6Var, characterStyle, spannableString2);
                    break;
                }
                break;
            default:
                a9c[] a9cVarArr = (a9c[]) obj5;
                pzc pzcVar = (pzc) obj4;
                dz0 dz0Var = (dz0) obj3;
                pg pgVar = (pg) obj2;
                a9c a9cVar = (a9c) obj;
                ((dz0[]) obj7)[0] = null;
                hz7.a = null;
                if (!((boolean[]) obj6)[0]) {
                    a9cVarArr[0] = a9cVar;
                    if (!pzcVar.request_write_access && !pzcVar.request_phone_number) {
                        pgVar.run();
                        break;
                    } else {
                        hz7.a = dz0Var;
                        dz0Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(a9cVar.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gc5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
