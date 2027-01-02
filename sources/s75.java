// default package

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.widget.ImageView;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s75 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ s75(e61 e61Var, e61 e61Var2, zl7 zl7Var, ave aveVar, pf4 pf4Var, b85 b85Var) {
        this.a = (byte) 1;
        this.b = e61Var;
        this.c = e61Var2;
        this.e = zl7Var;
        this.d = aveVar;
        this.f = pf4Var;
        this.g = b85Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        aj3 aj3Var;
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
                qm7 qm7Var = (qm7) obj4;
                ave aveVar = (ave) obj3;
                wr6 wr6Var = (wr6) obj2;
                String str = (String) obj;
                ((e61) obj7).setLoading(false);
                ((e61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    d41.e0(str, qm7Var.H, aveVar);
                    wr6Var.run();
                    break;
                } else {
                    qm7Var.dismiss();
                    break;
                }
            case 1:
                e61 e61Var = (e61) obj6;
                zl7 zl7Var = (zl7) obj5;
                ave aveVar2 = (ave) obj3;
                pf4 pf4Var = (pf4) obj4;
                b85 b85Var = (b85) obj2;
                String str2 = (String) obj;
                ((e61) obj7).setLoading(false);
                e61Var.setLoading(false);
                if (str2 != null) {
                    d41.e0(str2, zl7Var.H, aveVar2);
                    pf4Var.run();
                    e61Var.setEnabled((b85Var.n || b85Var.o) ? false : true);
                    break;
                } else {
                    zl7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                o11 o11Var = (o11) obj6;
                y06 y06Var = (y06) obj5;
                xy6 xy6Var = (xy6) obj4;
                Long l = (Long) obj3;
                nb2 nb2Var = (nb2) obj2;
                usd usdVar = (usd) obj;
                String str3 = LaunchActivity.I1;
                if (usdVar != null) {
                    xy6Var.W(l.longValue(), usdVar, new s75(launchActivity, o11Var, l, usdVar, nb2Var, y06Var, (byte) 3));
                    break;
                } else {
                    if (o11Var != null) {
                        o11Var.b();
                    }
                    if (y06Var != null) {
                        y06Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                o11 o11Var2 = (o11) obj6;
                Long l2 = (Long) obj5;
                usd usdVar2 = (usd) obj4;
                nb2 nb2Var2 = (nb2) obj3;
                y06 y06Var2 = (y06) obj2;
                ph1 ph1Var = (ph1) obj;
                String str4 = LaunchActivity.I1;
                if (o11Var2 != null) {
                    o11Var2.b();
                }
                e R = LaunchActivity.R();
                if (R instanceof dl6) {
                    R = ((dl6) R).u0();
                }
                e eVar = R;
                if (eVar != null) {
                    ave resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().N0) {
                        resourceProvider = eVar.getLastStoryViewer().H;
                    }
                    u56 u56Var = new u56(19, launchActivity2.S, resourceProvider, launchActivity2, eVar);
                    u56Var.n1(ph1Var);
                    if (!(eVar instanceof ku1) ? !(!(eVar instanceof dk3) || (aj3Var = ((dk3) eVar).K3) == null || aj3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((ku1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    u56Var.m1(usdVar2, z);
                    u56Var.o1(l2.longValue());
                    u56Var.a2 = nb2Var2;
                    eVar.showDialog(u56Var);
                    if (y06Var2 != null) {
                        try {
                            y06Var2.run();
                            break;
                        } catch (Exception e) {
                            xc4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final m7g m7gVar = (m7g) obj7;
                x76 x76Var = (x76) obj6;
                String str5 = (String) obj5;
                ppb ppbVar = (ppb) obj4;
                wu2 wu2Var = (wu2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final w8d w8dVar = (w8d) obj;
                e eVar2 = (e) m7gVar.b;
                if (eVar2.getParentActivity() != null) {
                    final x8d c2 = w8dVar != null ? m7gVar.s().c2(w8dVar.id) : null;
                    uv5 L = uv5.L(eVar2, x76Var);
                    fu9 fu9Var = new fu9(eVar2.getContext(), (ave) m7gVar.c);
                    L.p = new pm1(fu9Var, b2);
                    rq6 rq6Var = new rq6((byte) 3, (Object) m7gVar, (Object) w8dVar, str5);
                    uv5 M = L.M();
                    M.b(R.drawable.ic_ab_back, md6.M0(2131753710, null), new io1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, md6.M0(2131751640, null), new ka7(m7gVar, L, str5, (byte) 23), false);
                    M.b(R.drawable.menu_contact_existing, md6.M0(2131754368, null), new ht6(rq6Var, (byte) 26), false);
                    if (ppbVar == null && (w8dVar == null || !wu2Var.j0.containsKey(Long.valueOf(w8dVar.id)))) {
                        L.b(R.drawable.msg_contact_add, md6.M0(2131754370, null), new x20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (w8dVar == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, md6.M0(2131748749, null), new ka7(m7gVar, str5, wu2Var, (byte) 24), false);
                        L.b(R.drawable.msg_calls_regular, md6.M0(2131742869, null), new no7(m7gVar, str5, (byte) 5), false);
                        L.b(R.drawable.msg_copy, md6.M0(2131751683, null), new no7(m7gVar, str5, (byte) 6), false);
                        L.k();
                        L.p(13, -1, md6.M0(2131747365, null));
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, md6.M0(2131745124, null), new qo7(m7gVar, w8dVar, z ? (byte) 1 : (byte) 0), false);
                        if (!hif.D(w8dVar)) {
                            CharSequence M0 = md6.M0(2131742868, null);
                            final byte b3 = z ? (byte) 1 : (byte) 0;
                            L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: po7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    m7g m7gVar2 = m7gVar;
                                    switch (b4) {
                                        case 0:
                                            e eVar3 = (e) m7gVar2.b;
                                            m7gVar2.n();
                                            x8d x8dVar = c2;
                                            efi.m(w8dVar, false, x8dVar != null && x8dVar.video_calls_available, eVar3.getParentActivity(), x8dVar, eVar3.getAccountInstance());
                                            break;
                                        default:
                                            e eVar4 = (e) m7gVar2.b;
                                            m7gVar2.n();
                                            x8d x8dVar2 = c2;
                                            efi.m(w8dVar, true, x8dVar2 != null && x8dVar2.video_calls_available, eVar4.getParentActivity(), x8dVar2, eVar4.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            final byte b4 = 1;
                            L.b(R.drawable.msg_videocall, md6.M0(2131742959, null), new Runnable() { // from class: po7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b4;
                                    m7g m7gVar2 = m7gVar;
                                    switch (b42) {
                                        case 0:
                                            e eVar3 = (e) m7gVar2.b;
                                            m7gVar2.n();
                                            x8d x8dVar = c2;
                                            efi.m(w8dVar, false, x8dVar != null && x8dVar.video_calls_available, eVar3.getParentActivity(), x8dVar, eVar3.getAccountInstance());
                                            break;
                                        default:
                                            e eVar4 = (e) m7gVar2.b;
                                            m7gVar2.n();
                                            x8d x8dVar2 = c2;
                                            efi.m(w8dVar, true, x8dVar2 != null && x8dVar2.video_calls_available, eVar4.getParentActivity(), x8dVar2, eVar4.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, md6.M0(2131742869, null), new no7(m7gVar, str5, (byte) 3), false);
                        L.b(R.drawable.msg_copy, md6.M0(2131751683, null), new no7(m7gVar, str5, (byte) 4), false);
                        L.k();
                        L.n(w8dVar, md6.M0(2131742893, null), new ka7(m7gVar, fu9Var, w8dVar, (byte) 22));
                    }
                    if (characterStyle instanceof fff) {
                        String url = ((fff) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, jq7.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    m7gVar.j0(fu9Var, L, x76Var, characterStyle, spannableString2);
                    break;
                }
                break;
            default:
                f6c[] f6cVarArr = (f6c[]) obj5;
                v8d v8dVar = (v8d) obj4;
                ny0 ny0Var = (ny0) obj3;
                ug ugVar = (ug) obj2;
                f6c f6cVar = (f6c) obj;
                ((ny0[]) obj7)[0] = null;
                q5i.a = null;
                if (!((boolean[]) obj6)[0]) {
                    f6cVarArr[0] = f6cVar;
                    if (!v8dVar.request_write_access && !v8dVar.request_phone_number) {
                        ugVar.run();
                        break;
                    } else {
                        q5i.a = ny0Var;
                        ny0Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(f6cVar.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ s75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
