// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_fragment_assignUsername;
import org.telegram.tlgen.TLMethod_messages_getPollVotes;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.Wallet.c;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements ph9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(int i, View view) {
        Paint.FontMetricsInt fontMetricsInt;
        String str;
        l97 l97Var = (l97) this.b;
        i97 i97Var = (i97) this.c;
        if (i == 0) {
            l97Var.getClass();
            return;
        }
        b97 adapter = l97Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = l97Var.getAdapter().J(i2);
            int i3 = l97Var.getAdapter().Y;
            int i4 = l97Var.getAdapter().Z;
            if (l97Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = l97Var.getAdapter().m0;
                if (chat == null && l97Var.getAdapter().H0 != null) {
                    chat = l97Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(l97Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + bf2.K(chat, false);
                } else {
                    str = "";
                }
                i97Var.E(i3, i4, o40.l(sb, str, " "), false);
                return;
            }
            if (l97Var.getAdapter().G != null && i2 == 0) {
                i97Var.E(i3, i4, o40.l(new StringBuilder(), l97Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof oeb) {
                    ((oeb) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                i97Var.z(tL_document, fc7.V(tL_document), l97Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = bf2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    i97Var.E(i3, i4, ho4.x("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (moc.p(user) != null) {
                    i97Var.E(i3, i4, "@" + moc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(ho4.o(moc.k(user, false), " "));
                    spannableString.setSpan(new flc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    i97Var.E(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                i97Var.E(i3, i4, J + " ", false);
            } else if (J instanceof qz6) {
                String str2 = ((qz6) J).a;
                i97Var.I(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        i97Var.E(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = i97Var.r();
                        } catch (Exception e) {
                            zf4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = qm.e(znc.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(fc7.V(e2));
                        spannableString2.setSpan(e2 != null ? new bn(e2, fontMetricsInt) : new bn(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        i97Var.E(i3, i4, spannableString2, false);
                        l97Var.o(false);
                    }
                }
                i97Var.E(i3, i4, str2, true);
                l97Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    i97Var.k(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(l97Var.getAdapter().S);
                l97Var.R = arrayList;
                PhotoViewer.s0().U1(null, l97Var.h, l97Var.a);
                PhotoViewer.s0().p1(arrayList, l97Var.getAdapter().M(i2), 3, false, l97Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        it8 it8Var = (it8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = it8Var.q1;
        et8 et8Var = it8Var.i1;
        if (bm.G1(context)) {
            ArrayList arrayList = it8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof gxb) {
                    int S = et8Var.S(i) - 1;
                    int Q = et8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    ht8 ht8Var = (ht8) it8Var.s1.get(S);
                    if (Q != ht8Var.b() || hashSet.contains(ht8Var)) {
                        return;
                    }
                    if (ht8Var.e && ht8Var.f < ht8Var.b.size()) {
                        int min = Math.min(ht8Var.f + 50, ht8Var.b.size());
                        ht8Var.f = min;
                        if (min == ht8Var.b.size()) {
                            ht8Var.e = false;
                        }
                        it8Var.z0(null);
                        et8Var.X(true);
                        return;
                    }
                    hashSet.add(ht8Var);
                    TLMethod_messages_getPollVotes tLMethod_messages_getPollVotes = new TLMethod_messages_getPollVotes();
                    tLMethod_messages_getPollVotes.peer = it8Var.p1;
                    tLMethod_messages_getPollVotes.id = it8Var.n1.i1();
                    tLMethod_messages_getPollVotes.limit = 50;
                    tLMethod_messages_getPollVotes.option = ht8Var.d;
                    tLMethod_messages_getPollVotes.offset = ht8Var.c;
                    ConnectionsManager.getInstance(it8Var.a).sendRequest(tLMethod_messages_getPollVotes, new ze7(it8Var, ht8Var, (byte) 11));
                    return;
                }
                if (view instanceof PollVotesAlert$UserCell) {
                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) view;
                    if (pollVotesAlert$UserCell.h == null && pollVotesAlert$UserCell.n == null) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    TLRPC.User user = pollVotesAlert$UserCell.h;
                    if (user != null) {
                        bundle.putLong("user_id", user.id);
                    } else {
                        bundle.putLong("chat_id", pollVotesAlert$UserCell.n.id);
                    }
                    it8Var.dismiss();
                    e T = LaunchActivity.T();
                    if (T != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (T instanceof zv1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User i3 = ((zv1) T).i();
                                it8Var.h1.getChildAt(0);
                                if (i3 != null && i3.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.L3(i2);
                            } else {
                                TLRPC.Chat chat = ((zv1) T).e;
                                if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                    i2 = 1;
                                }
                                profileActivity.L3(i2);
                            }
                        }
                        T.presentFragment(profileActivity);
                    }
                }
            }
        }
    }

    private final void c(int i, View view) {
        TLRPC.Message message;
        int i2;
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        wea weaVar = (wea) this.b;
        qob qobVar = (qob) this.c;
        e eVar = qobVar.f;
        sea seaVar = weaVar.x;
        fea feaVar = weaVar.r;
        if (i < 0 || i >= seaVar.c.size()) {
            return;
        }
        pea peaVar = (pea) seaVar.c.get(i);
        TL_stories.StoryView storyView = peaVar.b;
        TL_stories.StoryReaction storyReaction = peaVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            qobVar.L(ProfileActivity.d3(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(weaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) peaVar.b).story, gib.a(feaVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            qobVar.L(ProfileActivity.d3(qi3.n(storyReaction.peer_id)));
            return;
        }
        if (!(storyReaction instanceof TL_stories.TL_storyReactionPublicRepost)) {
            if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                message = storyReaction.message;
            } else if (!(storyView instanceof TL_stories.TL_storyViewPublicForward)) {
                return;
            } else {
                message = storyView.message;
            }
            Bundle bundle = new Bundle();
            long n = qi3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            qobVar.L(new zv1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        vea veaVar = weaVar.F;
        byte b = 0;
        int i3 = -1;
        if (veaVar != null) {
            i2 = veaVar.i.size();
            for (int i4 = 0; i4 < weaVar.F.i.size(); i4++) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) weaVar.F.i.get(i4);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = qi3.n(tL_storyReactionPublicRepost.peer_id);
                    if (storyReaction2 == storyReaction) {
                        i3 = arrayList.size();
                    }
                    arrayList.add(storyItem);
                }
            }
        } else {
            i2 = 0;
        }
        if (i3 < 0 || arrayList.size() <= 1) {
            weaVar.H = null;
            eVar.createOverlayStoryViewer().J(weaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, gib.a(feaVar));
            return;
        }
        weaVar.H = new thb(weaVar.w, arrayList);
        weaVar.I = i2;
        vea veaVar2 = weaVar.F;
        qob createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = weaVar.getContext();
        thb thbVar = weaVar.H;
        gib a = gib.a(feaVar);
        a.e = new eea(veaVar2, b);
        createOverlayStoryViewer.G(context, i3, thbVar, a);
    }

    private final void d(int i, View view) {
        ldc ldcVar = (ldc) this.b;
        et1 et1Var = (et1) this.c;
        EditText editText = ldcVar.w;
        long a = ((hdc) ldcVar.s.c.get(i)).a();
        zv1 zv1Var = et1Var.a;
        if (zv1Var.b8()) {
            zv1Var.xa(a);
        } else {
            kec kecVar = zv1Var.h2;
            if (kecVar != null) {
                kecVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        ldcVar.d();
    }

    private final void f(int i, View view) {
        ahc ahcVar = (ahc) this.b;
        k0c k0cVar = (k0c) this.c;
        ykc G = ahcVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = ahcVar.T1;
                if (charSequence == null || ahcVar.S1) {
                    return;
                }
                bm.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (znc.h(ahcVar.a).p()) {
                    pk7.u1(ahcVar.a).l4.L(0L, !r4.B(0L));
                    ahcVar.dismiss();
                } else if (LaunchActivity.T() != null) {
                    new lv8(13, k0cVar, ahcVar.getContext()).show();
                }
            }
        }
    }

    private final void g(int i, View view) {
        String a0;
        String str;
        dpc dpcVar = (dpc) this.b;
        cpc cpcVar = (cpc) this.c;
        ykc G = dpcVar.P1.G(i - 1);
        if (G == null || !G.J(bpc.class) || G.e) {
            return;
        }
        boolean z = cpcVar.p;
        String str2 = cpcVar.d;
        int i2 = cpcVar.b;
        if (z) {
            return;
        }
        Object obj = G.H;
        if (obj == null) {
            if (!c.F(i2).R()) {
                epc.j(cpcVar.o, "WALLET_UNAVAILABLE");
                return;
            } else {
                if (cpcVar.p) {
                    return;
                }
                cpcVar.p = true;
                TLMethod_fragment_assignUsername tLMethod_fragment_assignUsername = new TLMethod_fragment_assignUsername();
                tLMethod_fragment_assignUsername.username = str2;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_fragment_assignUsername, new mca(cpcVar, (byte) 23), 1024);
                return;
            }
        }
        TLObject tLObject = (TLObject) obj;
        pk7 u1 = pk7.u1(i2);
        long j = cpcVar.j;
        TLObject Z1 = j == 0 ? null : j > 0 ? u1.Z1(Long.valueOf(j)) : u1.M0(Long.valueOf(-j));
        String j2 = o40.j("@", str2);
        if (Z1 == null) {
            str = wi6.M0(2131750463, null);
            a0 = wi6.a0(null, null, 2131750464, j2, epc.h(i2, tLObject));
        } else {
            String M0 = wi6.M0(2131750433, null);
            a0 = wi6.a0(null, null, 2131750434, j2, epc.h(i2, Z1), epc.h(i2, tLObject));
            str = M0;
        }
        epc.b(cpcVar, tLObject, str, a0, new pfc(cpcVar, tLObject, (byte) 16));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0342 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x07f5  */
    @Override // ph9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, View view) {
        a57 a57Var;
        ykc G;
        int i2;
        Object O;
        vx2 vx2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        tg2 tg2Var;
        eyb eybVar;
        byte b = 15;
        String str6 = null;
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                k0c k0cVar = (k0c) this.c;
                ykc G2 = s0Var.e2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, s0Var.getContext());
                    alertDialog$Builder.a.S = wi6.M0(2131754995, null);
                    alertDialog$Builder.a.U = wi6.M0(2131754994, null);
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    alertDialog$Builder.j(wi6.M0(2131751554, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                hp0 hp0Var = (hp0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = hp0Var.U1;
                if (view instanceof btb) {
                    btb btbVar = (btb) view;
                    int type = btbVar.getType();
                    boolean z = btbVar.e.h;
                    boolean z2 = !z;
                    btbVar.setChecked(z2);
                    int i5 = btb.M;
                    if (type == 0) {
                        hp0Var.o2 = z2;
                        hp0Var.b1(false, false);
                    } else if (type == 1) {
                        btbVar.setDivider(z2);
                        hp0Var.n2 = z2;
                        hp0Var.b1(false, false);
                        rn0 rn0Var = hp0Var.X1;
                        int i6 = 0;
                        while (true) {
                            if (i6 < rn0Var.e.size()) {
                                qn0 qn0Var = (qn0) rn0Var.e.get(i6);
                                if (qn0Var.a == 15) {
                                    byte b2 = qn0Var.l;
                                    int i7 = btb.M;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            rn0Var.s(i8);
                                        } else {
                                            rn0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        hp0Var.X1.G();
                        boolean z3 = hp0Var.n2;
                        yo0 yo0Var = hp0Var.p2;
                        if (z3) {
                            bm.r(yo0Var);
                        } else {
                            bm.h3(yo0Var, 250L);
                        }
                    }
                }
                if (view instanceof qg0) {
                    if (view instanceof wo0) {
                        int selectedType = ((wo0) view).getSelectedType();
                        int i9 = wo0.w;
                        if (selectedType == 2) {
                            if (hp0Var.Y1 == selectedType) {
                                a57 a57Var2 = hp0Var.i2;
                                if (a57Var2 != null) {
                                    ((pda) a57Var2.b).Y0(1, arrayList);
                                    ((ko0) a57Var2.c).h1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                a57 a57Var3 = hp0Var.i2;
                                if (a57Var3 != null) {
                                    ((pda) a57Var3.b).Y0(1, arrayList);
                                    ((ko0) a57Var3.c).h1.E(1);
                                }
                            } else {
                                hp0Var.Z1 = selectedType;
                                hp0Var.b1(true, true);
                                hp0Var.a1(true);
                                hp0Var.S0();
                            }
                        }
                        hp0Var.Y1 = selectedType;
                        hp0Var.b1(true, true);
                        hp0Var.a1(true);
                        hp0Var.S0();
                    } else {
                        qg0 qg0Var = (qg0) view;
                        bi9 bi9Var = hp0Var.j1;
                        if (qg0Var.b()) {
                            for (int i10 = 0; i10 < bi9Var.getChildCount(); i10++) {
                                View childAt = bi9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(qg0Var)) {
                                    ((qg0) childAt).c(childAt == qg0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof s88) {
                    int selectedType2 = ((s88) view).getSelectedType();
                    if (hp0Var.a2 == selectedType2 && (a57Var = hp0Var.i2) != null) {
                        ((pda) a57Var.b).Y0(3, hp0Var.V1);
                        ((ko0) a57Var.c).h1.E(1);
                    }
                    hp0Var.a2 = selectedType2;
                    hp0Var.b1(false, false);
                    break;
                } else if (view instanceof ev3) {
                    hp0Var.c2 = ((TLRPC.TL_premiumGiftCodeOption) ((ev3) view).getGifCode()).months;
                    hp0Var.b1(false, false);
                    hp0Var.X1.G();
                    break;
                } else if (view instanceof ub3) {
                    Context context = eVar.getContext();
                    long j = hp0Var.d2;
                    zo0 zo0Var = new zo0(hp0Var);
                    k0c k0cVar2 = hp0Var.H0;
                    ak akVar = new ak(k0cVar2);
                    int i11 = akVar.b;
                    mnd mndVar = new mnd(context, k0cVar2);
                    ((ry0) mndVar.b).u0 = false;
                    uz7 uz7Var = new uz7(context, k0cVar2);
                    int i12 = akVar.a;
                    uz7Var.setTextColor(i12);
                    uz7Var.setTextOffset(bm.M(10.0f));
                    uz7Var.setItemCount(5);
                    do0 do0Var = new do0(context, k0cVar2);
                    do0Var.setWrapSelectorWheel(true);
                    do0Var.setAllItemsCount(24);
                    do0Var.setItemCount(5);
                    do0Var.setTextColor(i12);
                    do0Var.setTextOffset(-bm.M(10.0f));
                    do0Var.setTag("HOUR");
                    eo0 eo0Var = new eo0(context, k0cVar2);
                    eo0Var.setWrapSelectorWheel(true);
                    eo0Var.setAllItemsCount(60);
                    eo0Var.setItemCount(5);
                    eo0Var.setTextColor(i12);
                    eo0Var.setTextOffset(-bm.M(34.0f));
                    ej ejVar = new ej(context, akVar, uz7Var, do0Var, eo0Var);
                    ejVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    ejVar.addView(frameLayout, o6f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(wi6.M0(2131753274, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    xu2.r(textView, 1, 20.0f);
                    frameLayout.addView(textView, o6f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 16));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ejVar.addView(linearLayout, o6f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    ac acVar = new ac(context, (byte) 12);
                    long f = pk7.u1(znc.t0).n4.N0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(uz7Var, o6f.l(0.5f, 0, xw7.s4));
                    uz7Var.setMinValue(0);
                    uz7Var.setMaxValue(i14 - 1);
                    uz7Var.setWrapSelectorWheel(false);
                    uz7Var.setTag("DAY");
                    uz7Var.setFormatter(new wn0(currentTimeMillis, calendar, i13, (byte) 0));
                    xn0 xn0Var = new xn0(ejVar, do0Var, eo0Var, i15, i16, uz7Var);
                    do0 do0Var2 = do0Var;
                    uz7Var.setOnValueChangedListener(xn0Var);
                    do0Var2.setMinValue(0);
                    do0Var2.setMaxValue(23);
                    linearLayout.addView(do0Var2, o6f.l(0.2f, 0, xw7.s4));
                    do0Var2.setFormatter(new sz((byte) 29));
                    do0Var2.setOnValueChangedListener(xn0Var);
                    eo0Var.setMinValue(0);
                    eo0Var.setMaxValue(11);
                    eo0Var.setValue(0);
                    eo0Var.setFormatter(new yn0((byte) 0));
                    linearLayout.addView(eo0Var, o6f.l(0.3f, 0, xw7.s4));
                    eo0Var.setOnValueChangedListener(xn0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        eo0Var.setValue(calendar.get(12) / 5);
                        int i17 = calendar.get(11);
                        do0Var2 = do0Var2;
                        do0Var2.setValue(i17);
                        uz7Var.setValue(timeInMillis);
                        uz7Var.getValue();
                        xn0Var.e(uz7Var, uz7Var.getValue());
                        do0Var2.getValue();
                        xn0Var.e(do0Var2, do0Var2.getValue());
                    }
                    acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(akVar.g);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(bm.o());
                    acVar.setBackground(g0c.e(akVar.h, 8.0f));
                    acVar.setText(wi6.M0(2131753530, "BoostingConfirm"));
                    ejVar.addView(acVar, o6f.t(-1, 48, 83, 16, 15, 16, 16));
                    acVar.setOnClickListener(new rg(calendar, uz7Var, do0Var2, eo0Var, zo0Var, mndVar));
                    ry0 ry0Var = (ry0) mndVar.b;
                    ry0Var.N = ejVar;
                    ry0Var.show();
                    ry0Var.p0(i11);
                    ry0Var.G(i11);
                    bm.p3(ry0Var, fp2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof ra) {
                    a57 a57Var4 = hp0Var.i2;
                    if (a57Var4 != null) {
                        ((pda) a57Var4.b).Y0(2, hp0Var.T1);
                        ((ko0) a57Var4.c).h1.E(1);
                        break;
                    }
                } else if (view instanceof s6b) {
                    TL_stars.TL_starsGiveawayOption option = ((s6b) view).getOption();
                    if (option != null) {
                        hp0Var.g2 = option.stars;
                        hp0Var.b1(true, true);
                        hp0Var.a1(true);
                        hp0Var.S0();
                        break;
                    }
                } else if (view instanceof oab) {
                    hp0Var.b2 = true;
                    hp0Var.b1(true, true);
                    break;
                }
                break;
            case 2:
                ((sp0) this.b).F0((Context) this.c, view, i);
                break;
            case 3:
                os0 os0Var = (os0) this.b;
                ah2 ah2Var = (ah2) this.c;
                jmc jmcVar = os0Var.Q1;
                if (jmcVar != null && (G = jmcVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof shc) {
                        ah2Var.a(((shc) obj).a);
                        os0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((wh1) this.b).F0((Context) this.c, i);
                break;
            case 5:
                ((fj1) this.b).X0((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                si1 si1Var = (si1) this.b;
                wi1 wi1Var = (wi1) this.c;
                fj1 fj1Var = si1Var.c;
                int i18 = wi1Var.d;
                f1c f1cVar = wi1Var.b;
                gk7 gk7Var = pk7.u1(i18).H3;
                if (gk7Var != null) {
                    ArrayList arrayList2 = gk7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((fk7) arrayList2.get(i)).c;
                        fj1Var.f = i2;
                        fj1Var.f1(true);
                        fj1Var.i1(true);
                        fj1Var.j1();
                        if (view.getLeft() >= bm.M(24.0f) + f1cVar.getPaddingLeft()) {
                            f1cVar.C0(-((bm.M(48.0f) + f1cVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (f1cVar.getMeasuredWidth() - f1cVar.getPaddingRight()) - bm.M(24.0f)) {
                            f1cVar.C0(nu9.f(48.0f, f1cVar.getMeasuredWidth() - f1cVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                fj1Var.f = i2;
                fj1Var.f1(true);
                fj1Var.i1(true);
                fj1Var.j1();
                if (view.getLeft() >= bm.M(24.0f) + f1cVar.getPaddingLeft()) {
                }
                break;
            case 7:
                zv1 zv1Var = (zv1) this.b;
                TLObject tLObject = (TLObject) ((pd7) this.c).c.get(i);
                if (tLObject != null) {
                    zv1Var.L5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    zv1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                u22 u22Var = (u22) this.b;
                k0c k0cVar3 = (k0c) this.c;
                p12 p12Var = u22Var.C2;
                i22[] i22VarArr = u22Var.F1;
                e eVar2 = u22Var.k1;
                e R = eVar2 == null ? LaunchActivity.R() : eVar2;
                if (R != null && R.getParentActivity() != null) {
                    if (view instanceof k22) {
                        Activity parentActivity = R.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (u22Var.P2 || u22Var.Q2 || !u22Var.K()) {
                                if (!u22Var.P2 && !u22Var.Q2) {
                                    m92 m92Var = new m92(1, u22Var, k0cVar3, u22Var.getContext());
                                    u22Var.U0 = m92Var;
                                    u22Var.d1(m92Var);
                                }
                                u22Var.d1(u22Var.p1);
                            }
                        } else if (intValue == 17) {
                            if (u22Var.C1 == null && (eVar2 instanceof zv1)) {
                                TLRPC.User i19 = ((zv1) eVar2).i();
                                if (u22.z0(i19)) {
                                    o52 o52Var = new o52(u22Var, u22Var.getContext(), u22Var.N2, i19, k0cVar3);
                                    u22Var.C1 = o52Var;
                                    i22VarArr[11] = o52Var;
                                }
                            }
                            o52 o52Var2 = u22Var.C1;
                            if (o52Var2 != null) {
                                u22Var.d1(o52Var2);
                            }
                        } else if (intValue == 3) {
                            if (u22Var.R2 || !u22Var.K()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    bm.X(u22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                u22Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (u22Var.O2 || !u22Var.K()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    bm.X(u22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                u22Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (u22Var.U2 || !u22Var.K()) {
                                if (u22Var.U2 && u22Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    bm.X(u22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    u22Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((u22Var.U2 || !u22Var.K()) && bm.L1(eVar2)) {
                                if (u22Var.U2) {
                                    if (u22Var.u1 == null) {
                                        c62 c62Var = new c62(u22Var, u22Var.getContext(), k0cVar3, (u22Var.I0 || u22Var.V2) ? false : true);
                                        u22Var.u1 = c62Var;
                                        i22VarArr[5] = c62Var;
                                        a62 a62Var = u22Var.v4;
                                        if (a62Var != null) {
                                            c62Var.setDelegate(a62Var);
                                        } else {
                                            c62Var.setDelegate(new x02(u22Var, b));
                                        }
                                    }
                                    u22Var.d1(u22Var.u1);
                                } else {
                                    m92 m92Var2 = new m92(6, u22Var, k0cVar3, u22Var.getContext());
                                    u22Var.U0 = m92Var2;
                                    u22Var.d1(m92Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (u22Var.S2 || !u22Var.K()) {
                                if (u22Var.S2) {
                                    u22Var.f1(true, null);
                                } else {
                                    m92 m92Var3 = new m92(9, u22Var, k0cVar3, u22Var.getContext());
                                    u22Var.U0 = m92Var3;
                                    u22Var.d1(m92Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (u22Var.y1 == null) {
                                v82 v82Var = new v82(u22Var, u22Var.a, u22Var.getContext());
                                u22Var.y1 = v82Var;
                                i22VarArr[7] = v82Var;
                                v82Var.setupBlurredSearchField(u22Var.K4);
                            }
                            u22Var.d1(u22Var.y1);
                        } else if (intValue == 12) {
                            if (u22Var.T2 || !u22Var.K()) {
                                if (u22Var.T2) {
                                    if (u22Var.t1 == null) {
                                        q82 q82Var = new q82(u22Var, u22Var.getContext(), true, k0cVar3, null);
                                        u22Var.t1 = q82Var;
                                        i22VarArr[12] = q82Var;
                                        q82Var.setDelegate(new x02(u22Var, (byte) 16));
                                    }
                                    u22Var.d1(u22Var.t1);
                                } else {
                                    m92 m92Var4 = new m92(9, u22Var, k0cVar3, u22Var.getContext());
                                    u22Var.U0 = m92Var4;
                                    u22Var.d1(m92Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (u22Var.A1 == null) {
                                c52 c52Var = new c52(u22Var, u22Var.getContext(), k0cVar3, true);
                                u22Var.A1 = c52Var;
                                i22VarArr[8] = c52Var;
                                c52Var.setDelegate(u22Var.e3);
                            }
                            u22Var.d1(u22Var.A1);
                        } else if (intValue == 14) {
                            if (u22Var.z1 == null) {
                                c52 c52Var2 = new c52(u22Var, u22Var.getContext(), k0cVar3, false);
                                u22Var.z1 = c52Var2;
                                i22VarArr[9] = c52Var2;
                                c52Var2.setDelegate(u22Var.e3);
                            }
                            u22Var.d1(u22Var.z1);
                        } else if (intValue == 16) {
                            l92 l92Var = u22Var.B1;
                            if (l92Var == null) {
                                l92Var = new l92(u22Var.N2, u22Var, k0cVar3, u22Var.getContext());
                                u22Var.B1 = l92Var;
                                i22VarArr[10] = l92Var;
                            }
                            u22Var.d1(l92Var);
                        } else if (view.getTag() instanceof Integer) {
                            u22Var.d3.E0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, u22Var.w0(), false, 0L);
                        }
                    } else if (view instanceof j22) {
                        j22 j22Var = (j22) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = j22Var.c;
                        if (tL_attachMenuBot == null) {
                            u22Var.d3.u0(j22Var.b);
                            u22Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            qbd.a(u22Var.getContext(), new nx1(u22Var, j22Var, (byte) 2), null);
                        } else {
                            u22Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = bm.M(70.0f);
                    int i20 = left - M;
                    if (i20 < 0) {
                        p12Var.C0(i20, 0, null);
                        break;
                    } else {
                        int i21 = right + M;
                        if (i21 > p12Var.getMeasuredWidth()) {
                            p12Var.C0(i21 - p12Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                i42 i42Var = (i42) this.b;
                k0c k0cVar4 = (k0c) this.c;
                c42 c42Var = i42Var.Q;
                gi9 adapter = i42Var.L.getAdapter();
                e42 e42Var = i42Var.R;
                if (adapter == e42Var) {
                    O = e42Var.E(i);
                } else {
                    int S = c42Var.S(i);
                    int Q = c42Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        O = c42Var.O(S, Q);
                    }
                }
                if (O != null) {
                    if (i42Var.N.isEmpty()) {
                        if (O instanceof vx2) {
                            vx2 vx2Var2 = (vx2) O;
                            TLRPC.User user = vx2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = vx2Var2.i;
                                str4 = vx2Var2.j;
                            }
                            vx2Var = vx2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            vx2 vx2Var3 = new vx2();
                            String str7 = user2.first_name;
                            vx2Var3.i = str7;
                            String str8 = user2.last_name;
                            vx2Var3.j = str8;
                            vx2Var3.e.add(user2.phone);
                            vx2Var3.m = user2;
                            vx2Var = vx2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        zh8 zh8Var = new zh8(i42Var.d.k1, vx2Var, null, null, null, null, str, str2, k0cVar4);
                        zh8Var.A1 = new u32(i42Var);
                        zh8Var.show();
                        break;
                    } else {
                        i42Var.d0((h42) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((xf2) this.b).j0((Context) this.c, view, i);
                break;
            case 11:
                sf3 sf3Var = (sf3) this.b;
                e eVar3 = (e) this.c;
                ug2 ug2Var = (ug2) sf3Var.c.d.get(i);
                o0c i22 = ug2Var.a.i(sf3Var.r);
                w1c w1cVar = ug2Var.a.c;
                if (w1cVar == null) {
                    str5 = null;
                } else {
                    str5 = w1cVar.b;
                    if (str5 == null) {
                        str5 = w1cVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    w1c w1cVar2 = ug2Var.a.c;
                    if (w1cVar2 != null && (str6 = w1cVar2.b) == null) {
                        str6 = w1cVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i22 == null) {
                            TLRPC.TL_theme tL_theme = ((d24) ug2Var.a.f.get(sf3Var.r)).b;
                            o0c P0 = p0c.P0(p0c.p0(tL_theme.settings.get(((d24) ug2Var.a.f.get(sf3Var.r)).d)));
                            if (P0 != null) {
                                n0c n0cVar = (n0c) P0.d0.get(tL_theme.id);
                                if (n0cVar == null) {
                                    n0cVar = P0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = n0cVar.a;
                                P0.u(i3);
                            }
                            i22 = P0;
                        }
                        p0c.J1(i22, false, i3, view);
                        sf3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = sf3Var.c.d.size();
                            tg2Var = sf3Var.c;
                            if (i4 < size) {
                                tg2Var.E(sf3Var.h);
                                for (int i23 = 0; i23 < sf3Var.a.getChildCount(); i23++) {
                                    v3c v3cVar = (v3c) sf3Var.a.getChildAt(i23);
                                    if (v3cVar != view && (eybVar = v3cVar.K) != null) {
                                        bm.r(eybVar);
                                        v3cVar.K.run();
                                    }
                                }
                                ((v3c) view).e();
                                if (i22 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((sf3Var.n == 1 || i22.o()) ? "lastDarkTheme" : "lastDayTheme", i22.k());
                                    edit.commit();
                                }
                                p0c.L1(eVar3);
                                break;
                            } else {
                                ((ug2) tg2Var.d.get(i4)).d = i4 == sf3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((d24) ug2Var.a.f.get(sf3Var.r)).e;
                if (i22 == null) {
                }
                p0c.J1(i22, false, i3, view);
                sf3Var.h = i;
                i4 = 0;
                while (true) {
                    size = sf3Var.c.d.size();
                    tg2Var = sf3Var.c;
                    if (i4 < size) {
                    }
                    ((ug2) tg2Var.d.get(i4)).d = i4 == sf3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((vx3) this.b).d0((Context) this.c, i);
                break;
            case 13:
                ((pj5) this.b).q0((Context) this.c, view, i);
                break;
            case 14:
                b36 b36Var = (b36) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                x26 x26Var = b36Var.l1;
                ArrayList arrayList3 = b36Var.o1;
                if (!b36Var.w1 && arrayList3.get(i) != b36Var.s1) {
                    b36Var.s1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof xj5;
                    if (z4) {
                        ((xj5) view).c(true, true);
                    } else if (view instanceof wpa) {
                        ((wpa) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = x26Var.getChildCount();
                    for (int i24 = 0; i24 < childCount; i24++) {
                        View childAt2 = x26Var.getChildAt(i24);
                        if (childAt2 != view) {
                            if (z4) {
                                ((xj5) childAt2).c(false, true);
                            } else if (view instanceof wpa) {
                                ((wpa) childAt2).b(false, true);
                            }
                        }
                    }
                    if (b36Var.r1 != 0) {
                        b36Var.C0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                or6 or6Var = (or6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = or6Var.l0;
                if (i == or6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(or6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        pk7.u1(znc.t0).l4(user3, false, false);
                        or6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == or6Var.y) {
                    bd6 bd6Var = new bd6(0, or6Var.n);
                    bd6Var.T = or6Var.t0;
                    or6Var.presentFragment(bd6Var);
                    break;
                } else {
                    int i25 = or6Var.E;
                    if (i < i25 || i >= or6Var.F) {
                        int i26 = or6Var.I;
                        if (i < i26 || i >= or6Var.J) {
                            if (i == or6Var.O) {
                                if (!or6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(or6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = wi6.M0(2131751531, null);
                                    alertDialog$Builder2.a.U = wi6.M0(2131751532, null);
                                    alertDialog$Builder2.j(wi6.M0(2131751554, null), new cr6(or6Var));
                                    alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                    or6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i27 = or6Var.V;
                                if (i >= i27 && i < or6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) or6Var.n0.get(i - i27);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        or6Var.getMessagesController().l4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    or6 or6Var2 = new or6(or6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    or6Var2.m0(or6Var.d, null);
                                    or6Var.presentFragment(or6Var2);
                                    break;
                                }
                            }
                        } else {
                            a06 a06Var = new a06(context2, (TLRPC.TL_chatInviteExported) or6Var.k0.get(i - i26), or6Var.d, hashMap, or6Var, or6Var.n, false, or6Var.h);
                            or6Var.m0 = a06Var;
                            a06Var.show();
                            break;
                        }
                    } else {
                        a06 a06Var2 = new a06(context2, (TLRPC.TL_chatInviteExported) or6Var.j0.get(i - i25), or6Var.d, hashMap, or6Var, or6Var.n, false, or6Var.h);
                        or6Var.m0 = a06Var2;
                        a06Var2.a2 = or6Var.q0;
                        a06Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((nz7) this.b).e0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).D0((Context) this.c, view, i);
                break;
            case 20:
                ig9 ig9Var = (ig9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = ig9Var.O1;
                if (view instanceof aea) {
                    aea aeaVar = (aea) view;
                    if (aeaVar.getBoost().cooldown_until_date > 0) {
                        new j41(ig9Var.c, ig9Var.H0).G(R.raw.chats_infotip, 5, bm.W2(wi6.G(vo0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(aeaVar.getBoost())) {
                            arrayList4.remove(aeaVar.getBoost());
                        } else {
                            arrayList4.add(aeaVar.getBoost());
                        }
                        aeaVar.c(arrayList4.contains(aeaVar.getBoost()), true);
                        ig9Var.U0(true);
                        ig9Var.S1.a(arrayList4, chat2);
                        break;
                    }
                }
                break;
            case 21:
                c(i, view);
                break;
            case 22:
                d(i, view);
                break;
            case 23:
                f(i, view);
                break;
            case 24:
                g(i, view);
                break;
            default:
                ((UsersSelectActivity) this.b).b0((Context) this.c, view, i);
                break;
        }
    }
}
