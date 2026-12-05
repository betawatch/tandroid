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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UsersSelectActivity;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements hd9 {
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
        k67 k67Var = (k67) this.b;
        h67 h67Var = (h67) this.c;
        if (i == 0) {
            k67Var.getClass();
            return;
        }
        a67 adapter = k67Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = k67Var.getAdapter().J(i2);
            int i3 = k67Var.getAdapter().Y;
            int i4 = k67Var.getAdapter().Z;
            if (k67Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = k67Var.getAdapter().m0;
                if (chat == null && k67Var.getAdapter().H0 != null) {
                    chat = k67Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(k67Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + ne2.K(chat, false);
                } else {
                    str = "";
                }
                h67Var.y0(i3, i4, a10.k(sb, str, " "), false);
                return;
            }
            if (k67Var.getAdapter().G != null && i2 == 0) {
                h67Var.y0(i3, i4, a10.k(new StringBuilder(), k67Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof bab) {
                    ((bab) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                h67Var.k0(tL_document, e97.U(tL_document), k67Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = ne2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    h67Var.y0(i3, i4, wx6.o("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (bjc.p(user) != null) {
                    h67Var.y0(i3, i4, "@" + bjc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(tg4.p(bjc.k(user, false), " "));
                    spannableString.setSpan(new yfc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    h67Var.y0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                h67Var.y0(i3, i4, J + " ", false);
            } else if (J instanceof ow6) {
                String str2 = ((ow6) J).a;
                h67Var.F0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        h67Var.y0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = h67Var.X();
                        } catch (Exception e) {
                            ef4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = em.e(nic.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(e97.U(e2));
                        spannableString2.setSpan(e2 != null ? new pm(e2, fontMetricsInt) : new pm(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        h67Var.y0(i3, i4, spannableString2, false);
                        k67Var.o(false);
                    }
                }
                h67Var.y0(i3, i4, str2, true);
                k67Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    h67Var.w(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(k67Var.getAdapter().S);
                k67Var.R = arrayList;
                PhotoViewer.r0().T1(null, k67Var.h, k67Var.a);
                PhotoViewer.r0().o1(arrayList, k67Var.getAdapter().M(i2), 3, false, k67Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        jp8 jp8Var = (jp8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = jp8Var.q1;
        fp8 fp8Var = jp8Var.i1;
        if (pl.E1(context)) {
            ArrayList arrayList = jp8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof dsb) {
                    int S = fp8Var.S(i) - 1;
                    int Q = fp8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    ip8 ip8Var = (ip8) jp8Var.s1.get(S);
                    if (Q != ip8Var.b() || hashSet.contains(ip8Var)) {
                        return;
                    }
                    if (ip8Var.e && ip8Var.f < ip8Var.b.size()) {
                        int min = Math.min(ip8Var.f + 50, ip8Var.b.size());
                        ip8Var.f = min;
                        if (min == ip8Var.b.size()) {
                            ip8Var.e = false;
                        }
                        jp8Var.y0(null);
                        fp8Var.X(true);
                        return;
                    }
                    hashSet.add(ip8Var);
                    TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                    tL_messages_getPollVotes.peer = jp8Var.p1;
                    tL_messages_getPollVotes.id = jp8Var.n1.f1();
                    tL_messages_getPollVotes.limit = 50;
                    int i3 = tL_messages_getPollVotes.flags;
                    tL_messages_getPollVotes.option = ip8Var.d;
                    tL_messages_getPollVotes.flags = i3 | 3;
                    tL_messages_getPollVotes.offset = ip8Var.c;
                    ConnectionsManager.getInstance(jp8Var.a).sendRequest(tL_messages_getPollVotes, new cq7(jp8Var, ip8Var, (byte) 8));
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
                    jp8Var.dismiss();
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (S2 instanceof bw1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User h = ((bw1) S2).h();
                                jp8Var.h1.getChildAt(0);
                                if (h != null && h.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.y3(i2);
                            } else {
                                TLRPC.Chat chat = ((bw1) S2).e;
                                if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                    i2 = 1;
                                }
                                profileActivity.y3(i2);
                            }
                        }
                        S2.presentFragment(profileActivity);
                    }
                }
            }
        }
    }

    private final void d(int i, View view) {
        TLRPC.Message message;
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        raa raaVar = (raa) this.b;
        ujb ujbVar = (ujb) this.c;
        e eVar = ujbVar.f;
        naa naaVar = raaVar.x;
        aaa aaaVar = raaVar.r;
        if (i < 0 || i >= naaVar.c.size()) {
            return;
        }
        kaa kaaVar = (kaa) naaVar.c.get(i);
        TL_stories.StoryView storyView = kaaVar.b;
        TL_stories.StoryReaction storyReaction = kaaVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            ujbVar.L(ProfileActivity.Q2(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(raaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) kaaVar.b).story, udb.a(aaaVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            ujbVar.L(ProfileActivity.Q2(uh3.n(storyReaction.peer_id)));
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
            long n = uh3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            ujbVar.L(new bw1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        qaa qaaVar = raaVar.F;
        int i2 = 0;
        int i3 = -1;
        if (qaaVar != null) {
            int size = qaaVar.i.size();
            while (i2 < raaVar.F.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) raaVar.F.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = uh3.n(tL_storyReactionPublicRepost.peer_id);
                    if (storyReaction2 == storyReaction) {
                        i3 = arrayList.size();
                    }
                    arrayList.add(storyItem);
                }
                i2++;
            }
            i2 = size;
        }
        if (i3 < 0 || arrayList.size() <= 1) {
            raaVar.H = null;
            eVar.createOverlayStoryViewer().J(raaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, udb.a(aaaVar));
            return;
        }
        raaVar.H = new hdb(raaVar.w, arrayList);
        raaVar.I = i2;
        qaa qaaVar2 = raaVar.F;
        ujb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = raaVar.getContext();
        hdb hdbVar = raaVar.H;
        udb a = udb.a(aaaVar);
        a.e = new pl9(qaaVar2, (byte) 26);
        createOverlayStoryViewer.G(context, i3, hdbVar, a);
    }

    private final void e(int i, View view) {
        z7c z7cVar = (z7c) this.b;
        ct1 ct1Var = (ct1) this.c;
        EditText editText = z7cVar.w;
        long a = ((v7c) z7cVar.s.c.get(i)).a();
        bw1 bw1Var = ct1Var.a;
        if (bw1Var.c8()) {
            bw1Var.ya(a);
        } else {
            x8c x8cVar = bw1Var.g2;
            if (x8cVar != null) {
                x8cVar.k(a, false);
            }
        }
        boolean h = z7cVar.h();
        z7cVar.V = 0L;
        z7cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            z7cVar.l(false);
            z7cVar.n();
        }
        editText.clearFocus();
        z7cVar.d();
    }

    private final void f(int i, View view) {
        nbc nbcVar = (nbc) this.b;
        hvb hvbVar = (hvb) this.c;
        rfc G = nbcVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = nbcVar.T1;
                if (charSequence == null || nbcVar.S1) {
                    return;
                }
                pl.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (nic.h(nbcVar.a).p()) {
                    kh7.s1(nbcVar.a).l4.L(0L, !r4.B(0L));
                    nbcVar.dismiss();
                } else if (LaunchActivity.S() != null) {
                    new mr8(13, hvbVar, nbcVar.getContext()).show();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x033e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x07ee  */
    @Override // hd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        y17 y17Var;
        rfc G;
        int i2;
        Object O;
        fx2 fx2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        cg2 cg2Var;
        pub pubVar;
        byte b = 15;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                hvb hvbVar = (hvb) this.c;
                rfc G2 = s0Var.e2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, s0Var.getContext());
                    alertDialog$Builder.a.S = ag6.M0(2131754995, null);
                    alertDialog$Builder.a.U = ag6.M0(2131754994, null);
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    alertDialog$Builder.j(ag6.M0(2131751555, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                yo0 yo0Var = (yo0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = yo0Var.U1;
                if (view instanceof xnb) {
                    xnb xnbVar = (xnb) view;
                    int type = xnbVar.getType();
                    boolean z = xnbVar.e.h;
                    boolean z2 = !z;
                    xnbVar.setChecked(z2);
                    int i5 = xnb.M;
                    if (type == 0) {
                        yo0Var.o2 = z2;
                        yo0Var.a1(false, false);
                    } else if (type == 1) {
                        xnbVar.setDivider(z2);
                        yo0Var.n2 = z2;
                        yo0Var.a1(false, false);
                        in0 in0Var = yo0Var.X1;
                        int i6 = 0;
                        while (true) {
                            if (i6 < in0Var.e.size()) {
                                hn0 hn0Var = (hn0) in0Var.e.get(i6);
                                if (hn0Var.a == 15) {
                                    byte b2 = hn0Var.l;
                                    int i7 = xnb.M;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            in0Var.s(i8);
                                        } else {
                                            in0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        yo0Var.X1.G();
                        boolean z3 = yo0Var.n2;
                        po0 po0Var = yo0Var.p2;
                        if (z3) {
                            pl.r(po0Var);
                        } else {
                            pl.f3(po0Var, 250L);
                        }
                    }
                }
                if (view instanceof gg0) {
                    if (view instanceof no0) {
                        int selectedType = ((no0) view).getSelectedType();
                        int i9 = no0.w;
                        if (selectedType == 2) {
                            if (yo0Var.Y1 == selectedType) {
                                y17 y17Var2 = yo0Var.i2;
                                if (y17Var2 != null) {
                                    ((l9a) y17Var2.b).X0(1, arrayList);
                                    ((bo0) y17Var2.c).h1.D(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                y17 y17Var3 = yo0Var.i2;
                                if (y17Var3 != null) {
                                    ((l9a) y17Var3.b).X0(1, arrayList);
                                    ((bo0) y17Var3.c).h1.D(1);
                                }
                            } else {
                                yo0Var.Z1 = selectedType;
                                yo0Var.a1(true, true);
                                yo0Var.Z0(true);
                                yo0Var.R0();
                            }
                        }
                        yo0Var.Y1 = selectedType;
                        yo0Var.a1(true, true);
                        yo0Var.Z0(true);
                        yo0Var.R0();
                    } else {
                        gg0 gg0Var = (gg0) view;
                        td9 td9Var = yo0Var.j1;
                        if (gg0Var.b()) {
                            for (int i10 = 0; i10 < td9Var.getChildCount(); i10++) {
                                View childAt = td9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(gg0Var)) {
                                    ((gg0) childAt).c(childAt == gg0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof r48) {
                    int selectedType2 = ((r48) view).getSelectedType();
                    if (yo0Var.a2 == selectedType2 && (y17Var = yo0Var.i2) != null) {
                        ((l9a) y17Var.b).X0(3, yo0Var.V1);
                        ((bo0) y17Var.c).h1.D(1);
                    }
                    yo0Var.a2 = selectedType2;
                    yo0Var.a1(false, false);
                    break;
                } else if (view instanceof gu3) {
                    yo0Var.c2 = ((TLRPC.TL_premiumGiftCodeOption) ((gu3) view).getGifCode()).months;
                    yo0Var.a1(false, false);
                    yo0Var.X1.G();
                    break;
                } else if (view instanceof db3) {
                    Context context = eVar.getContext();
                    long j = yo0Var.d2;
                    qo0 qo0Var = new qo0(yo0Var);
                    hvb hvbVar2 = yo0Var.H0;
                    oj ojVar = new oj(hvbVar2);
                    int i11 = ojVar.b;
                    ghd ghdVar = new ghd(context, hvbVar2);
                    ((ly0) ghdVar.a).u0 = false;
                    pw7 pw7Var = new pw7(context, hvbVar2);
                    int i12 = ojVar.a;
                    pw7Var.setTextColor(i12);
                    pw7Var.setTextOffset(pl.M(10.0f));
                    pw7Var.setItemCount(5);
                    un0 un0Var = new un0(context, hvbVar2);
                    un0Var.setWrapSelectorWheel(true);
                    un0Var.setAllItemsCount(24);
                    un0Var.setItemCount(5);
                    un0Var.setTextColor(i12);
                    un0Var.setTextOffset(-pl.M(10.0f));
                    un0Var.setTag("HOUR");
                    vn0 vn0Var = new vn0(context, hvbVar2);
                    vn0Var.setWrapSelectorWheel(true);
                    vn0Var.setAllItemsCount(60);
                    vn0Var.setItemCount(5);
                    vn0Var.setTextColor(i12);
                    vn0Var.setTextOffset(-pl.M(34.0f));
                    si siVar = new si(context, ojVar, pw7Var, un0Var, vn0Var);
                    siVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    siVar.addView(frameLayout, j0f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(ag6.M0(2131753272, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    zt2.s(textView, 1, 20.0f);
                    frameLayout.addView(textView, j0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new q8((byte) 17));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    siVar.addView(linearLayout, j0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    xb xbVar = new xb(context, (byte) 12);
                    long f = kh7.s1(nic.t0).n4.J0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(pw7Var, j0f.l(0.5f, 0, rt7.s4));
                    pw7Var.setMinValue(0);
                    pw7Var.setMaxValue(i14 - 1);
                    pw7Var.setWrapSelectorWheel(false);
                    pw7Var.setTag("DAY");
                    pw7Var.setFormatter(new nn0(currentTimeMillis, calendar, i13, (byte) 0));
                    on0 on0Var = new on0(siVar, un0Var, vn0Var, i15, i16, pw7Var);
                    pw7Var.setOnValueChangedListener(on0Var);
                    un0Var.setMinValue(0);
                    un0Var.setMaxValue(23);
                    linearLayout.addView(un0Var, j0f.l(0.2f, 0, rt7.s4));
                    un0Var.setFormatter(new w00((byte) 29));
                    un0Var.setOnValueChangedListener(on0Var);
                    vn0Var.setMinValue(0);
                    vn0Var.setMaxValue(11);
                    vn0Var.setValue(0);
                    vn0Var.setFormatter(new pn0((byte) 0));
                    linearLayout.addView(vn0Var, j0f.l(0.3f, 0, rt7.s4));
                    vn0Var.setOnValueChangedListener(on0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        vn0Var.setValue(calendar.get(12) / 5);
                        un0Var.setValue(calendar.get(11));
                        pw7Var.setValue(timeInMillis);
                        pw7Var.getValue();
                        on0Var.i(pw7Var, pw7Var.getValue());
                        un0Var.getValue();
                        on0Var.i(un0Var, un0Var.getValue());
                    }
                    xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(ojVar.g);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(pl.o());
                    xbVar.setBackground(dvb.e(ojVar.h, 8.0f));
                    xbVar.setText(ag6.M0(2131753528, "BoostingConfirm"));
                    siVar.addView(xbVar, j0f.t(-1, 48, 83, 16, 15, 16, 16));
                    xbVar.setOnClickListener(new fg(calendar, pw7Var, un0Var, vn0Var, qo0Var, ghdVar));
                    ly0 ly0Var = (ly0) ghdVar.a;
                    ly0Var.N = siVar;
                    ly0Var.show();
                    ly0Var.o0(i11);
                    ly0Var.G(i11);
                    pl.n3(ly0Var, mo2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof oa) {
                    y17 y17Var4 = yo0Var.i2;
                    if (y17Var4 != null) {
                        ((l9a) y17Var4.b).X0(2, yo0Var.T1);
                        ((bo0) y17Var4.c).h1.D(1);
                        break;
                    }
                } else if (view instanceof h2b) {
                    TL_stars.TL_starsGiveawayOption option = ((h2b) view).getOption();
                    if (option != null) {
                        yo0Var.g2 = option.stars;
                        yo0Var.a1(true, true);
                        yo0Var.Z0(true);
                        yo0Var.R0();
                        break;
                    }
                } else if (view instanceof b6b) {
                    yo0Var.b2 = true;
                    yo0Var.a1(true, true);
                    break;
                }
                break;
            case 2:
                ((jp0) this.b).E0((Context) this.c, view, i);
                break;
            case 3:
                hs0 hs0Var = (hs0) this.b;
                jg2 jg2Var = (jg2) this.c;
                ahc ahcVar = hs0Var.Q1;
                if (ahcVar != null && (G = ahcVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof fcc) {
                        jg2Var.a(((fcc) obj).a);
                        hs0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((oh1) this.b).E0((Context) this.c, i);
                break;
            case 5:
                ((xi1) this.b).W0((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                ki1 ki1Var = (ki1) this.b;
                oi1 oi1Var = (oi1) this.c;
                xi1 xi1Var = ki1Var.c;
                int i17 = oi1Var.d;
                bwb bwbVar = oi1Var.b;
                bh7 bh7Var = kh7.s1(i17).H3;
                if (bh7Var != null) {
                    ArrayList arrayList2 = bh7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((ah7) arrayList2.get(i)).c;
                        xi1Var.f = i2;
                        xi1Var.e1(true);
                        xi1Var.h1(true);
                        xi1Var.i1();
                        if (view.getLeft() >= pl.M(24.0f) + bwbVar.getPaddingLeft()) {
                            bwbVar.A0(-((pl.M(48.0f) + bwbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (bwbVar.getMeasuredWidth() - bwbVar.getPaddingRight()) - pl.M(24.0f)) {
                            bwbVar.A0(io9.f(48.0f, bwbVar.getMeasuredWidth() - bwbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                xi1Var.f = i2;
                xi1Var.e1(true);
                xi1Var.h1(true);
                xi1Var.i1();
                if (view.getLeft() >= pl.M(24.0f) + bwbVar.getPaddingLeft()) {
                }
                break;
            case 7:
                bw1 bw1Var = (bw1) this.b;
                TLObject tLObject = (TLObject) ((oa7) this.c).c.get(i);
                if (tLObject != null) {
                    bw1Var.M5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    bw1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                w22 w22Var = (w22) this.b;
                hvb hvbVar3 = (hvb) this.c;
                r12 r12Var = w22Var.C2;
                k22[] k22VarArr = w22Var.F1;
                e eVar2 = w22Var.k1;
                e Q = eVar2 == null ? LaunchActivity.Q() : eVar2;
                if (Q != null && Q.getParentActivity() != null) {
                    if (view instanceof m22) {
                        Activity parentActivity = Q.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (w22Var.P2 || w22Var.Q2 || !w22Var.L()) {
                                if (!w22Var.P2 && !w22Var.Q2) {
                                    k92 k92Var = new k92(1, w22Var, hvbVar3, w22Var.getContext());
                                    w22Var.U0 = k92Var;
                                    w22Var.d1(k92Var);
                                }
                                w22Var.d1(w22Var.p1);
                            }
                        } else if (intValue == 17) {
                            if (w22Var.C1 == null && (eVar2 instanceof bw1)) {
                                TLRPC.User h = ((bw1) eVar2).h();
                                if (w22.z0(h)) {
                                    p52 p52Var = new p52(w22Var, w22Var.getContext(), w22Var.N2, h, hvbVar3);
                                    w22Var.C1 = p52Var;
                                    k22VarArr[11] = p52Var;
                                }
                            }
                            k22 k22Var = w22Var.C1;
                            if (k22Var != null) {
                                w22Var.d1(k22Var);
                            }
                        } else if (intValue == 3) {
                            if (w22Var.R2 || !w22Var.L()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    pl.X(w22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                w22Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (w22Var.O2 || !w22Var.L()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    pl.X(w22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                w22Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (w22Var.U2 || !w22Var.L()) {
                                if (w22Var.U2 && w22Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    pl.X(w22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    w22Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((w22Var.U2 || !w22Var.L()) && pl.J1(eVar2)) {
                                if (w22Var.U2) {
                                    if (w22Var.u1 == null) {
                                        c62 c62Var = new c62(w22Var, w22Var.getContext(), hvbVar3, (w22Var.I0 || w22Var.V2) ? false : true);
                                        w22Var.u1 = c62Var;
                                        k22VarArr[5] = c62Var;
                                        a62 a62Var = w22Var.v4;
                                        if (a62Var != null) {
                                            c62Var.setDelegate(a62Var);
                                        } else {
                                            c62Var.setDelegate(new y02(w22Var, b));
                                        }
                                    }
                                    w22Var.d1(w22Var.u1);
                                } else {
                                    k92 k92Var2 = new k92(6, w22Var, hvbVar3, w22Var.getContext());
                                    w22Var.U0 = k92Var2;
                                    w22Var.d1(k92Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (w22Var.S2 || !w22Var.L()) {
                                if (w22Var.S2) {
                                    w22Var.f1(true, null);
                                } else {
                                    k92 k92Var3 = new k92(9, w22Var, hvbVar3, w22Var.getContext());
                                    w22Var.U0 = k92Var3;
                                    w22Var.d1(k92Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (w22Var.y1 == null) {
                                t82 t82Var = new t82(w22Var, w22Var.a, w22Var.getContext());
                                w22Var.y1 = t82Var;
                                k22VarArr[7] = t82Var;
                                t82Var.setupBlurredSearchField(w22Var.K4);
                            }
                            w22Var.d1(w22Var.y1);
                        } else {
                            byte b3 = 16;
                            if (intValue == 12) {
                                if (w22Var.T2 || !w22Var.L()) {
                                    if (w22Var.T2) {
                                        if (w22Var.t1 == null) {
                                            o82 o82Var = new o82(w22Var, w22Var.getContext(), true, hvbVar3, null);
                                            w22Var.t1 = o82Var;
                                            k22VarArr[12] = o82Var;
                                            o82Var.setDelegate(new y02(w22Var, b3));
                                        }
                                        w22Var.d1(w22Var.t1);
                                    } else {
                                        k92 k92Var4 = new k92(9, w22Var, hvbVar3, w22Var.getContext());
                                        w22Var.U0 = k92Var4;
                                        w22Var.d1(k92Var4);
                                    }
                                }
                            } else if (intValue == 13) {
                                if (w22Var.A1 == null) {
                                    d52 d52Var = new d52(w22Var, w22Var.getContext(), hvbVar3, true);
                                    w22Var.A1 = d52Var;
                                    k22VarArr[8] = d52Var;
                                    d52Var.setDelegate(w22Var.e3);
                                }
                                w22Var.d1(w22Var.A1);
                            } else if (intValue == 14) {
                                if (w22Var.z1 == null) {
                                    d52 d52Var2 = new d52(w22Var, w22Var.getContext(), hvbVar3, false);
                                    w22Var.z1 = d52Var2;
                                    k22VarArr[9] = d52Var2;
                                    d52Var2.setDelegate(w22Var.e3);
                                }
                                w22Var.d1(w22Var.z1);
                            } else if (intValue == 16) {
                                j92 j92Var = w22Var.B1;
                                if (j92Var == null) {
                                    j92Var = new j92(w22Var.N2, w22Var, hvbVar3, w22Var.getContext());
                                    w22Var.B1 = j92Var;
                                    k22VarArr[10] = j92Var;
                                }
                                w22Var.d1(j92Var);
                            } else if (view.getTag() instanceof Integer) {
                                w22Var.d3.u0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, w22Var.w0(), false, 0L);
                            }
                        }
                    } else if (view instanceof l22) {
                        l22 l22Var = (l22) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = l22Var.c;
                        if (tL_attachMenuBot == null) {
                            w22Var.d3.p0(l22Var.b);
                            w22Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            l5d.a(w22Var.getContext(), new ty1((Object) w22Var, (Object) l22Var, (byte) (c == true ? 1 : 0)), null);
                        } else {
                            w22Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = pl.M(70.0f);
                    int i18 = left - M;
                    if (i18 < 0) {
                        r12Var.A0(i18, 0, null);
                        break;
                    } else {
                        int i19 = right + M;
                        if (i19 > r12Var.getMeasuredWidth()) {
                            r12Var.A0(i19 - r12Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                j42 j42Var = (j42) this.b;
                hvb hvbVar4 = (hvb) this.c;
                d42 d42Var = j42Var.Q;
                yd9 adapter = j42Var.L.getAdapter();
                f42 f42Var = j42Var.R;
                if (adapter == f42Var) {
                    O = f42Var.E(i);
                } else {
                    int S = d42Var.S(i);
                    int Q2 = d42Var.Q(i);
                    if (Q2 >= 0 && S >= 0) {
                        O = d42Var.O(S, Q2);
                    }
                }
                if (O != null) {
                    if (j42Var.N.isEmpty()) {
                        if (O instanceof fx2) {
                            fx2 fx2Var2 = (fx2) O;
                            TLRPC.User user = fx2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = fx2Var2.i;
                                str4 = fx2Var2.j;
                            }
                            fx2Var = fx2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            fx2 fx2Var3 = new fx2();
                            String str7 = user2.first_name;
                            fx2Var3.i = str7;
                            String str8 = user2.last_name;
                            fx2Var3.j = str8;
                            fx2Var3.e.add(user2.phone);
                            fx2Var3.m = user2;
                            fx2Var = fx2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        zd8 zd8Var = new zd8(j42Var.d.k1, fx2Var, null, null, null, null, str, str2, hvbVar4);
                        zd8Var.A1 = new v32(j42Var);
                        zd8Var.show();
                        break;
                    } else {
                        j42Var.d0((i42) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((gf2) this.b).j0((Context) this.c, view, i);
                break;
            case 11:
                ze3 ze3Var = (ze3) this.b;
                e eVar3 = (e) this.c;
                dg2 dg2Var = (dg2) ze3Var.c.d.get(i);
                kvb i20 = dg2Var.a.i(ze3Var.r);
                owb owbVar = dg2Var.a.c;
                if (owbVar == null) {
                    str5 = null;
                } else {
                    str5 = owbVar.b;
                    if (str5 == null) {
                        str5 = owbVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    owb owbVar2 = dg2Var.a.c;
                    if (owbVar2 != null && (str6 = owbVar2.b) == null) {
                        str6 = owbVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i20 == null) {
                            TLRPC.TL_theme tL_theme = ((h14) dg2Var.a.f.get(ze3Var.r)).b;
                            kvb O0 = lvb.O0(lvb.q0(tL_theme.settings.get(((h14) dg2Var.a.f.get(ze3Var.r)).d)));
                            if (O0 != null) {
                                jvb jvbVar = (jvb) O0.d0.get(tL_theme.id);
                                if (jvbVar == null) {
                                    jvbVar = O0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = jvbVar.a;
                                O0.u(i3);
                            }
                            i20 = O0;
                        }
                        lvb.I1(i20, false, i3, view);
                        ze3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = ze3Var.c.d.size();
                            cg2Var = ze3Var.c;
                            if (i4 < size) {
                                cg2Var.E(ze3Var.h);
                                for (int i21 = 0; i21 < ze3Var.a.getChildCount(); i21++) {
                                    nyb nybVar = (nyb) ze3Var.a.getChildAt(i21);
                                    if (nybVar != view && (pubVar = nybVar.K) != null) {
                                        pl.r(pubVar);
                                        nybVar.K.run();
                                    }
                                }
                                ((nyb) view).e();
                                if (i20 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((ze3Var.n == 1 || i20.o()) ? "lastDarkTheme" : "lastDayTheme", i20.k());
                                    edit.commit();
                                }
                                lvb.K1(eVar3);
                                break;
                            } else {
                                ((dg2) cg2Var.d.get(i4)).d = i4 == ze3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((h14) dg2Var.a.f.get(ze3Var.r)).e;
                if (i20 == null) {
                }
                lvb.I1(i20, false, i3, view);
                ze3Var.h = i;
                i4 = 0;
                while (true) {
                    size = ze3Var.c.d.size();
                    cg2Var = ze3Var.c;
                    if (i4 < size) {
                    }
                    ((dg2) cg2Var.d.get(i4)).d = i4 == ze3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((xw3) this.b).d0((Context) this.c, i);
                break;
            case 13:
                ((ug5) this.b).p0((Context) this.c, view, i);
                break;
            case 14:
                i06 i06Var = (i06) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                e06 e06Var = i06Var.l1;
                ArrayList arrayList3 = i06Var.o1;
                if (!i06Var.w1 && arrayList3.get(i) != i06Var.s1) {
                    i06Var.s1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof dh5;
                    if (z4) {
                        ((dh5) view).c(true, true);
                    } else if (view instanceof ila) {
                        ((ila) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = e06Var.getChildCount();
                    for (int i22 = 0; i22 < childCount; i22++) {
                        View childAt2 = e06Var.getChildAt(i22);
                        if (childAt2 != view) {
                            if (z4) {
                                ((dh5) childAt2).c(false, true);
                            } else if (view instanceof ila) {
                                ((ila) childAt2).b(false, true);
                            }
                        }
                    }
                    if (i06Var.r1 != 0) {
                        i06Var.B0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                no6 no6Var = (no6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = no6Var.l0;
                if (i == no6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(no6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        kh7.s1(nic.t0).j4(user3, false, false);
                        no6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == no6Var.y) {
                    ea6 ea6Var = new ea6(0, no6Var.n);
                    ea6Var.T = no6Var.t0;
                    no6Var.presentFragment(ea6Var);
                    break;
                } else {
                    int i23 = no6Var.E;
                    if (i < i23 || i >= no6Var.F) {
                        int i24 = no6Var.I;
                        if (i < i24 || i >= no6Var.J) {
                            if (i == no6Var.O) {
                                if (!no6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(no6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = ag6.M0(2131751532, null);
                                    alertDialog$Builder2.a.U = ag6.M0(2131751533, null);
                                    alertDialog$Builder2.j(ag6.M0(2131751555, null), new bo6(no6Var));
                                    alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                    no6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i25 = no6Var.V;
                                if (i >= i25 && i < no6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) no6Var.n0.get(i - i25);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        no6Var.getMessagesController().j4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    no6 no6Var2 = new no6(no6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    no6Var2.m0(no6Var.d, null);
                                    no6Var.presentFragment(no6Var2);
                                    break;
                                }
                            }
                        } else {
                            gx5 gx5Var = new gx5(context2, (TLRPC.TL_chatInviteExported) no6Var.k0.get(i - i24), no6Var.d, hashMap, no6Var, no6Var.n, false, no6Var.h);
                            no6Var.m0 = gx5Var;
                            gx5Var.show();
                            break;
                        }
                    } else {
                        gx5 gx5Var2 = new gx5(context2, (TLRPC.TL_chatInviteExported) no6Var.j0.get(i - i23), no6Var.d, hashMap, no6Var, no6Var.n, false, no6Var.h);
                        no6Var.m0 = gx5Var2;
                        gx5Var2.a2 = no6Var.q0;
                        gx5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((iw7) this.b).e0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).C0((Context) this.c, view, i);
                break;
            case 20:
                ac9 ac9Var = (ac9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = ac9Var.O1;
                if (view instanceof w9a) {
                    w9a w9aVar = (w9a) view;
                    if (w9aVar.getBoost().cooldown_until_date > 0) {
                        new c41(ac9Var.c, ac9Var.H0).G(R.raw.chats_infotip, 5, pl.U2(ag6.G(mo0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(w9aVar.getBoost())) {
                            arrayList4.remove(w9aVar.getBoost());
                        } else {
                            arrayList4.add(w9aVar.getBoost());
                        }
                        w9aVar.c(arrayList4.contains(w9aVar.getBoost()), true);
                        ac9Var.T0(true);
                        ac9Var.S1.a(arrayList4, chat2);
                        break;
                    }
                }
                break;
            case 21:
                d(i, view);
                break;
            case 22:
                e(i, view);
                break;
            case 23:
                f(i, view);
                break;
            default:
                ((UsersSelectActivity) this.b).b0((Context) this.c, view, i);
                break;
        }
    }
}
