// default package

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.widget.ImageView;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic5 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ic5(w61 w61Var, w61 w61Var2, ts7 ts7Var, ule uleVar, oj4 oj4Var, rc5 rc5Var) {
        this.a = (byte) 1;
        this.b = w61Var;
        this.c = w61Var2;
        this.e = ts7Var;
        this.d = uleVar;
        this.f = oj4Var;
        this.g = rc5Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        ul3 ul3Var;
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
                kt7 kt7Var = (kt7) obj4;
                ule uleVar = (ule) obj3;
                ay6 ay6Var = (ay6) obj2;
                String str = (String) obj;
                ((w61) obj7).setLoading(false);
                ((w61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    v41.d0(str, kt7Var.H, uleVar);
                    ay6Var.run();
                    break;
                } else {
                    kt7Var.dismiss();
                    break;
                }
            case 1:
                w61 w61Var = (w61) obj6;
                ts7 ts7Var = (ts7) obj5;
                ule uleVar2 = (ule) obj3;
                oj4 oj4Var = (oj4) obj4;
                rc5 rc5Var = (rc5) obj2;
                String str2 = (String) obj;
                ((w61) obj7).setLoading(false);
                w61Var.setLoading(false);
                if (str2 != null) {
                    v41.d0(str2, ts7Var.H, uleVar2);
                    oj4Var.run();
                    w61Var.setEnabled((rc5Var.n || rc5Var.o) ? false : true);
                    break;
                } else {
                    ts7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                e21 e21Var = (e21) obj6;
                m66 m66Var = (m66) obj5;
                li1 li1Var = (li1) obj4;
                Long l = (Long) obj3;
                pd2 pd2Var = (pd2) obj2;
                ujd ujdVar = (ujd) obj;
                String str3 = LaunchActivity.I1;
                if (ujdVar != null) {
                    li1Var.b(l.longValue(), ujdVar, new ic5(launchActivity, e21Var, l, ujdVar, pd2Var, m66Var, (byte) 3));
                    break;
                } else {
                    if (e21Var != null) {
                        e21Var.b();
                    }
                    if (m66Var != null) {
                        m66Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                e21 e21Var2 = (e21) obj6;
                Long l2 = (Long) obj5;
                ujd ujdVar2 = (ujd) obj4;
                pd2 pd2Var2 = (pd2) obj3;
                m66 m66Var2 = (m66) obj2;
                ki1 ki1Var = (ki1) obj;
                String str4 = LaunchActivity.I1;
                if (e21Var2 != null) {
                    e21Var2.b();
                }
                e R = LaunchActivity.R();
                if (R instanceof yq6) {
                    R = ((yq6) R).k0();
                }
                e eVar = R;
                if (eVar != null) {
                    ule resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().N0) {
                        resourceProvider = eVar.getLastStoryViewer().H;
                    }
                    kb6 kb6Var = new kb6(19, launchActivity2.S, resourceProvider, launchActivity2, eVar);
                    kb6Var.n1(ki1Var);
                    if (!(eVar instanceof yv1) ? !(!(eVar instanceof an3) || (ul3Var = ((an3) eVar).K3) == null || ul3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((yv1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    kb6Var.m1(ujdVar2, z);
                    kb6Var.o1(l2.longValue());
                    kb6Var.a2 = pd2Var2;
                    eVar.showDialog(kb6Var);
                    if (m66Var2 != null) {
                        try {
                            m66Var2.run();
                            break;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final ov7 ov7Var = (ov7) obj7;
                od6 od6Var = (od6) obj6;
                String str5 = (String) obj5;
                zzb zzbVar = (zzb) obj4;
                jx2 jx2Var = (jx2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final k2d k2dVar = (k2d) obj;
                e eVar2 = ov7Var.a;
                if (eVar2.getParentActivity() != null) {
                    final l2d c2 = k2dVar != null ? ov7Var.d().c2(k2dVar.id) : null;
                    h16 L = h16.L(eVar2, od6Var);
                    l4a l4aVar = new l4a(eVar2.getContext(), ov7Var.b);
                    L.p = new pn1(l4aVar, b2);
                    wy6 wy6Var = new wy6((Object) ov7Var, (Object) k2dVar, (Object) str5, (byte) 3);
                    h16 M = L.M();
                    M.b(R.drawable.ic_ab_back, fj6.M0(2131753710, null), new hp1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, fj6.M0(2131751640, null), new kh7(ov7Var, L, str5, (byte) 23), false);
                    M.b(R.drawable.menu_contact_existing, fj6.M0(2131754368, null), new kv7(wy6Var, z ? (byte) 1 : (byte) 0), false);
                    if (zzbVar == null && (k2dVar == null || !jx2Var.j0.containsKey(Long.valueOf(k2dVar.id)))) {
                        L.b(R.drawable.msg_contact_add, fj6.M0(2131754370, null), new d30(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (k2dVar == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, fj6.M0(2131748749, null), new kh7(ov7Var, str5, jx2Var, (byte) 24), false);
                        L.b(R.drawable.msg_calls_regular, fj6.M0(2131742933, null), new hv7(ov7Var, str5, (byte) 5), false);
                        L.b(R.drawable.msg_copy, fj6.M0(2131751683, null), new hv7(ov7Var, str5, (byte) 6), false);
                        L.k();
                        L.p(13, -1, fj6.M0(2131747365, null));
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, fj6.M0(2131745124, null), new lv7(ov7Var, k2dVar, z ? (byte) 1 : (byte) 0), false);
                        if (!faf.D(k2dVar)) {
                            CharSequence M0 = fj6.M0(2131742932, null);
                            final byte b3 = z ? (byte) 1 : (byte) 0;
                            L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: jv7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    ov7 ov7Var2 = ov7Var;
                                    switch (b4) {
                                        case 0:
                                            e eVar3 = ov7Var2.a;
                                            ov7Var2.a();
                                            l2d l2dVar = c2;
                                            ulf.m(k2dVar, false, l2dVar != null && l2dVar.video_calls_available, eVar3.getParentActivity(), l2dVar, eVar3.getAccountInstance());
                                            break;
                                        default:
                                            e eVar4 = ov7Var2.a;
                                            ov7Var2.a();
                                            l2d l2dVar2 = c2;
                                            ulf.m(k2dVar, true, l2dVar2 != null && l2dVar2.video_calls_available, eVar4.getParentActivity(), l2dVar2, eVar4.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            final byte b4 = 1;
                            L.b(R.drawable.msg_videocall, fj6.M0(2131743023, null), new Runnable() { // from class: jv7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b4;
                                    ov7 ov7Var2 = ov7Var;
                                    switch (b42) {
                                        case 0:
                                            e eVar3 = ov7Var2.a;
                                            ov7Var2.a();
                                            l2d l2dVar = c2;
                                            ulf.m(k2dVar, false, l2dVar != null && l2dVar.video_calls_available, eVar3.getParentActivity(), l2dVar, eVar3.getAccountInstance());
                                            break;
                                        default:
                                            e eVar4 = ov7Var2.a;
                                            ov7Var2.a();
                                            l2d l2dVar2 = c2;
                                            ulf.m(k2dVar, true, l2dVar2 != null && l2dVar2.video_calls_available, eVar4.getParentActivity(), l2dVar2, eVar4.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, fj6.M0(2131742933, null), new hv7(ov7Var, str5, (byte) 3), false);
                        L.b(R.drawable.msg_copy, fj6.M0(2131751683, null), new hv7(ov7Var, str5, (byte) 4), false);
                        L.k();
                        L.n(k2dVar, fj6.M0(2131742957, null), new kh7(ov7Var, l4aVar, k2dVar, (byte) 22));
                    }
                    if (characterStyle instanceof b7f) {
                        String url = ((b7f) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, ex7.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    ov7Var.n(l4aVar, L, od6Var, characterStyle, spannableString2);
                    break;
                }
                break;
            default:
                rbc[] rbcVarArr = (rbc[]) obj5;
                j2d j2dVar = (j2d) obj4;
                dz0 dz0Var = (dz0) obj3;
                pg pgVar = (pg) obj2;
                rbc rbcVar = (rbc) obj;
                ((dz0[]) obj7)[0] = null;
                n08.a = null;
                if (!((boolean[]) obj6)[0]) {
                    rbcVarArr[0] = rbcVar;
                    if (!j2dVar.request_write_access && !j2dVar.request_phone_number) {
                        pgVar.run();
                        break;
                    } else {
                        n08.a = dz0Var;
                        dz0Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(rbcVar.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ic5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
