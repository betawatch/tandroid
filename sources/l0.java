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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements qd9 {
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
        q67 q67Var = (q67) this.b;
        n67 n67Var = (n67) this.c;
        if (i == 0) {
            q67Var.getClass();
            return;
        }
        g67 adapter = q67Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = q67Var.getAdapter().J(i2);
            int i3 = q67Var.getAdapter().Y;
            int i4 = q67Var.getAdapter().Z;
            if (q67Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = q67Var.getAdapter().m0;
                if (chat == null && q67Var.getAdapter().H0 != null) {
                    chat = q67Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(q67Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + se2.K(chat, false);
                } else {
                    str = "";
                }
                n67Var.G0(i3, i4, f10.k(sb, str, " "), false);
                return;
            }
            if (q67Var.getAdapter().G != null && i2 == 0) {
                n67Var.G0(i3, i4, f10.k(new StringBuilder(), q67Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof kab) {
                    ((kab) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                n67Var.u0(tL_document, k97.U(tL_document), q67Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = se2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    n67Var.G0(i3, i4, xg4.y("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (ijc.p(user) != null) {
                    n67Var.G0(i3, i4, "@" + ijc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(xg4.o(ijc.k(user, false), " "));
                    spannableString.setSpan(new fgc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    n67Var.G0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                n67Var.G0(i3, i4, J + " ", false);
            } else if (J instanceof uw6) {
                String str2 = ((uw6) J).a;
                n67Var.M0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        n67Var.G0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = n67Var.g0();
                        } catch (Exception e) {
                            if4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = jm.e(uic.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(k97.U(e2));
                        spannableString2.setSpan(e2 != null ? new um(e2, fontMetricsInt) : new um(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        n67Var.G0(i3, i4, spannableString2, false);
                        q67Var.o(false);
                    }
                }
                n67Var.G0(i3, i4, str2, true);
                q67Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    n67Var.G(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(q67Var.getAdapter().S);
                q67Var.R = arrayList;
                PhotoViewer.r0().T1(null, q67Var.h, q67Var.a);
                PhotoViewer.r0().o1(arrayList, q67Var.getAdapter().M(i2), 3, false, q67Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        rp8 rp8Var = (rp8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = rp8Var.q1;
        np8 np8Var = rp8Var.i1;
        if (ul.E1(context)) {
            ArrayList arrayList = rp8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof ksb) {
                    int S = np8Var.S(i) - 1;
                    int Q = np8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    qp8 qp8Var = (qp8) rp8Var.s1.get(S);
                    if (Q != qp8Var.b() || hashSet.contains(qp8Var)) {
                        return;
                    }
                    if (qp8Var.e && qp8Var.f < qp8Var.b.size()) {
                        int min = Math.min(qp8Var.f + 50, qp8Var.b.size());
                        qp8Var.f = min;
                        if (min == qp8Var.b.size()) {
                            qp8Var.e = false;
                        }
                        rp8Var.y0(null);
                        np8Var.X(true);
                        return;
                    }
                    hashSet.add(qp8Var);
                    TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                    tL_messages_getPollVotes.peer = rp8Var.p1;
                    tL_messages_getPollVotes.id = rp8Var.n1.f1();
                    tL_messages_getPollVotes.limit = 50;
                    int i3 = tL_messages_getPollVotes.flags;
                    tL_messages_getPollVotes.option = qp8Var.d;
                    tL_messages_getPollVotes.flags = i3 | 3;
                    tL_messages_getPollVotes.offset = qp8Var.c;
                    ConnectionsManager.getInstance(rp8Var.a).sendRequest(tL_messages_getPollVotes, new iq7(rp8Var, qp8Var, (byte) 8));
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
                    rp8Var.dismiss();
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (S2 instanceof gw1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User i4 = ((gw1) S2).i();
                                rp8Var.h1.getChildAt(0);
                                if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.I3(i2);
                            } else {
                                TLRPC.Chat chat = ((gw1) S2).e;
                                if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                    i2 = 1;
                                }
                                profileActivity.I3(i2);
                            }
                        }
                        S2.presentFragment(profileActivity);
                    }
                }
            }
        }
    }

    private final void c(int i, View view) {
        TLRPC.Message message;
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        cba cbaVar = (cba) this.b;
        dkb dkbVar = (dkb) this.c;
        e eVar = dkbVar.f;
        yaa yaaVar = cbaVar.x;
        laa laaVar = cbaVar.r;
        if (i < 0 || i >= yaaVar.c.size()) {
            return;
        }
        vaa vaaVar = (vaa) yaaVar.c.get(i);
        TL_stories.StoryView storyView = vaaVar.b;
        TL_stories.StoryReaction storyReaction = vaaVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            dkbVar.L(ProfileActivity.a3(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(cbaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) vaaVar.b).story, deb.a(laaVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            dkbVar.L(ProfileActivity.a3(ai3.n(storyReaction.peer_id)));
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
            long n = ai3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            dkbVar.L(new gw1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        bba bbaVar = cbaVar.F;
        int i2 = 0;
        int i3 = -1;
        if (bbaVar != null) {
            int size = bbaVar.i.size();
            while (i2 < cbaVar.F.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) cbaVar.F.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = ai3.n(tL_storyReactionPublicRepost.peer_id);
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
            cbaVar.H = null;
            eVar.createOverlayStoryViewer().J(cbaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, deb.a(laaVar));
            return;
        }
        cbaVar.H = new qdb(cbaVar.w, arrayList);
        cbaVar.I = i2;
        bba bbaVar2 = cbaVar.F;
        dkb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = cbaVar.getContext();
        qdb qdbVar = cbaVar.H;
        deb a = deb.a(laaVar);
        a.e = new am9(bbaVar2, (byte) 26);
        createOverlayStoryViewer.G(context, i3, qdbVar, a);
    }

    private final void e(int i, View view) {
        f8c f8cVar = (f8c) this.b;
        it1 it1Var = (it1) this.c;
        EditText editText = f8cVar.w;
        long a = ((b8c) f8cVar.s.c.get(i)).a();
        gw1 gw1Var = it1Var.a;
        if (gw1Var.c8()) {
            gw1Var.ya(a);
        } else {
            d9c d9cVar = gw1Var.g2;
            if (d9cVar != null) {
                d9cVar.k(a, false);
            }
        }
        boolean h = f8cVar.h();
        f8cVar.V = 0L;
        f8cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            f8cVar.l(false);
            f8cVar.n();
        }
        editText.clearFocus();
        f8cVar.d();
    }

    private final void f(int i, View view) {
        tbc tbcVar = (tbc) this.b;
        nvb nvbVar = (nvb) this.c;
        yfc G = tbcVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = tbcVar.T1;
                if (charSequence == null || tbcVar.S1) {
                    return;
                }
                ul.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (uic.h(tbcVar.a).p()) {
                    qh7.s1(tbcVar.a).l4.L(0L, !r4.B(0L));
                    tbcVar.dismiss();
                } else if (LaunchActivity.S() != null) {
                    new tr8(13, nvbVar, tbcVar.getContext()).show();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x033e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x07ee  */
    @Override // qd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        e27 e27Var;
        yfc G;
        int i2;
        Object O;
        kx2 kx2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        hg2 hg2Var;
        wub wubVar;
        byte b = 15;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                nvb nvbVar = (nvb) this.c;
                yfc G2 = s0Var.e2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, s0Var.getContext());
                    alertDialog$Builder.a.S = fg6.M0(2131754995, null);
                    alertDialog$Builder.a.U = fg6.M0(2131754994, null);
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    alertDialog$Builder.j(fg6.M0(2131751556, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                dp0 dp0Var = (dp0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = dp0Var.U1;
                if (view instanceof fob) {
                    fob fobVar = (fob) view;
                    int type = fobVar.getType();
                    boolean z = fobVar.e.h;
                    boolean z2 = !z;
                    fobVar.setChecked(z2);
                    int i5 = fob.M;
                    if (type == 0) {
                        dp0Var.o2 = z2;
                        dp0Var.a1(false, false);
                    } else if (type == 1) {
                        fobVar.setDivider(z2);
                        dp0Var.n2 = z2;
                        dp0Var.a1(false, false);
                        nn0 nn0Var = dp0Var.X1;
                        int i6 = 0;
                        while (true) {
                            if (i6 < nn0Var.e.size()) {
                                mn0 mn0Var = (mn0) nn0Var.e.get(i6);
                                if (mn0Var.a == 15) {
                                    byte b2 = mn0Var.l;
                                    int i7 = fob.M;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            nn0Var.r(i8);
                                        } else {
                                            nn0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        dp0Var.X1.G();
                        boolean z3 = dp0Var.n2;
                        uo0 uo0Var = dp0Var.p2;
                        if (z3) {
                            ul.r(uo0Var);
                        } else {
                            ul.f3(uo0Var, 250L);
                        }
                    }
                }
                if (view instanceof lg0) {
                    if (view instanceof so0) {
                        int selectedType = ((so0) view).getSelectedType();
                        int i9 = so0.w;
                        if (selectedType == 2) {
                            if (dp0Var.Y1 == selectedType) {
                                e27 e27Var2 = dp0Var.i2;
                                if (e27Var2 != null) {
                                    ((w9a) e27Var2.b).X0(1, arrayList);
                                    ((go0) e27Var2.c).h1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                e27 e27Var3 = dp0Var.i2;
                                if (e27Var3 != null) {
                                    ((w9a) e27Var3.b).X0(1, arrayList);
                                    ((go0) e27Var3.c).h1.E(1);
                                }
                            } else {
                                dp0Var.Z1 = selectedType;
                                dp0Var.a1(true, true);
                                dp0Var.Z0(true);
                                dp0Var.R0();
                            }
                        }
                        dp0Var.Y1 = selectedType;
                        dp0Var.a1(true, true);
                        dp0Var.Z0(true);
                        dp0Var.R0();
                    } else {
                        lg0 lg0Var = (lg0) view;
                        ce9 ce9Var = dp0Var.j1;
                        if (lg0Var.b()) {
                            for (int i10 = 0; i10 < ce9Var.getChildCount(); i10++) {
                                View childAt = ce9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(lg0Var)) {
                                    ((lg0) childAt).c(childAt == lg0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof x48) {
                    int selectedType2 = ((x48) view).getSelectedType();
                    if (dp0Var.a2 == selectedType2 && (e27Var = dp0Var.i2) != null) {
                        ((w9a) e27Var.b).X0(3, dp0Var.V1);
                        ((go0) e27Var.c).h1.E(1);
                    }
                    dp0Var.a2 = selectedType2;
                    dp0Var.a1(false, false);
                    break;
                } else if (view instanceof ku3) {
                    dp0Var.c2 = ((TLRPC.TL_premiumGiftCodeOption) ((ku3) view).getGifCode()).months;
                    dp0Var.a1(false, false);
                    dp0Var.X1.G();
                    break;
                } else if (view instanceof ib3) {
                    Context context = eVar.getContext();
                    long j = dp0Var.d2;
                    vo0 vo0Var = new vo0(dp0Var);
                    nvb nvbVar2 = dp0Var.H0;
                    uj ujVar = new uj(nvbVar2);
                    int i11 = ujVar.b;
                    in6 in6Var = new in6(context, nvbVar2);
                    ((qy0) in6Var.a).u0 = false;
                    ww7 ww7Var = new ww7(context, nvbVar2);
                    int i12 = ujVar.a;
                    ww7Var.setTextColor(i12);
                    ww7Var.setTextOffset(ul.M(10.0f));
                    ww7Var.setItemCount(5);
                    zn0 zn0Var = new zn0(context, nvbVar2);
                    zn0Var.setWrapSelectorWheel(true);
                    zn0Var.setAllItemsCount(24);
                    zn0Var.setItemCount(5);
                    zn0Var.setTextColor(i12);
                    zn0Var.setTextOffset(-ul.M(10.0f));
                    zn0Var.setTag("HOUR");
                    ao0 ao0Var = new ao0(context, nvbVar2);
                    ao0Var.setWrapSelectorWheel(true);
                    ao0Var.setAllItemsCount(60);
                    ao0Var.setItemCount(5);
                    ao0Var.setTextColor(i12);
                    ao0Var.setTextOffset(-ul.M(34.0f));
                    yi yiVar = new yi(context, ujVar, ww7Var, zn0Var, ao0Var);
                    yiVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    yiVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(fg6.M0(2131753273, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    gu2.s(textView, 1, 20.0f);
                    frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new r8((byte) 17));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    yiVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    zb zbVar = new zb(context, (byte) 12);
                    long f = qh7.s1(uic.t0).n4.J0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(ww7Var, n0f.l(0.5f, 0, yt7.s4));
                    ww7Var.setMinValue(0);
                    ww7Var.setMaxValue(i14 - 1);
                    ww7Var.setWrapSelectorWheel(false);
                    ww7Var.setTag("DAY");
                    ww7Var.setFormatter(new sn0(currentTimeMillis, calendar, i13, (byte) 0));
                    tn0 tn0Var = new tn0(yiVar, zn0Var, ao0Var, i15, i16, ww7Var);
                    ww7Var.setOnValueChangedListener(tn0Var);
                    zn0Var.setMinValue(0);
                    zn0Var.setMaxValue(23);
                    linearLayout.addView(zn0Var, n0f.l(0.2f, 0, yt7.s4));
                    zn0Var.setFormatter(new b10((byte) 29));
                    zn0Var.setOnValueChangedListener(tn0Var);
                    ao0Var.setMinValue(0);
                    ao0Var.setMaxValue(11);
                    ao0Var.setValue(0);
                    ao0Var.setFormatter(new un0((byte) 0));
                    linearLayout.addView(ao0Var, n0f.l(0.3f, 0, yt7.s4));
                    ao0Var.setOnValueChangedListener(tn0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        ao0Var.setValue(calendar.get(12) / 5);
                        zn0Var.setValue(calendar.get(11));
                        ww7Var.setValue(timeInMillis);
                        ww7Var.getValue();
                        tn0Var.h(ww7Var, ww7Var.getValue());
                        zn0Var.getValue();
                        tn0Var.h(zn0Var, zn0Var.getValue());
                    }
                    zbVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                    zbVar.setGravity(17);
                    zbVar.setTextColor(ujVar.g);
                    zbVar.setTextSize(1, 14.0f);
                    zbVar.setTypeface(ul.o());
                    zbVar.setBackground(jvb.e(ujVar.h, 8.0f));
                    zbVar.setText(fg6.M0(2131753529, "BoostingConfirm"));
                    yiVar.addView(zbVar, n0f.t(-1, 48, 83, 16, 15, 16, 16));
                    zbVar.setOnClickListener(new lg(calendar, ww7Var, zn0Var, ao0Var, vo0Var, in6Var));
                    qy0 qy0Var = (qy0) in6Var.a;
                    qy0Var.N = yiVar;
                    qy0Var.show();
                    qy0Var.o0(i11);
                    qy0Var.G(i11);
                    ul.n3(qy0Var, qo2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof qa) {
                    e27 e27Var4 = dp0Var.i2;
                    if (e27Var4 != null) {
                        ((w9a) e27Var4.b).X0(2, dp0Var.T1);
                        ((go0) e27Var4.c).h1.E(1);
                        break;
                    }
                } else if (view instanceof q2b) {
                    TL_stars.TL_starsGiveawayOption option = ((q2b) view).getOption();
                    if (option != null) {
                        dp0Var.g2 = option.stars;
                        dp0Var.a1(true, true);
                        dp0Var.Z0(true);
                        dp0Var.R0();
                        break;
                    }
                } else if (view instanceof k6b) {
                    dp0Var.b2 = true;
                    dp0Var.a1(true, true);
                    break;
                }
                break;
            case 2:
                ((op0) this.b).E0((Context) this.c, view, i);
                break;
            case 3:
                ms0 ms0Var = (ms0) this.b;
                og2 og2Var = (og2) this.c;
                hhc hhcVar = ms0Var.Q1;
                if (hhcVar != null && (G = hhcVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof lcc) {
                        og2Var.a(((lcc) obj).a);
                        ms0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((uh1) this.b).E0((Context) this.c, i);
                break;
            case 5:
                ((dj1) this.b).W0((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                qi1 qi1Var = (qi1) this.b;
                ui1 ui1Var = (ui1) this.c;
                dj1 dj1Var = qi1Var.c;
                int i17 = ui1Var.d;
                iwb iwbVar = ui1Var.b;
                hh7 hh7Var = qh7.s1(i17).H3;
                if (hh7Var != null) {
                    ArrayList arrayList2 = hh7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((gh7) arrayList2.get(i)).c;
                        dj1Var.f = i2;
                        dj1Var.e1(true);
                        dj1Var.h1(true);
                        dj1Var.i1();
                        if (view.getLeft() >= ul.M(24.0f) + iwbVar.getPaddingLeft()) {
                            iwbVar.A0(-((ul.M(48.0f) + iwbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (iwbVar.getMeasuredWidth() - iwbVar.getPaddingRight()) - ul.M(24.0f)) {
                            iwbVar.A0(to9.f(48.0f, iwbVar.getMeasuredWidth() - iwbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                dj1Var.f = i2;
                dj1Var.e1(true);
                dj1Var.h1(true);
                dj1Var.i1();
                if (view.getLeft() >= ul.M(24.0f) + iwbVar.getPaddingLeft()) {
                }
                break;
            case 7:
                gw1 gw1Var = (gw1) this.b;
                TLObject tLObject = (TLObject) ((ua7) this.c).c.get(i);
                if (tLObject != null) {
                    gw1Var.M5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    gw1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                b32 b32Var = (b32) this.b;
                nvb nvbVar3 = (nvb) this.c;
                w12 w12Var = b32Var.C2;
                p22[] p22VarArr = b32Var.F1;
                e eVar2 = b32Var.k1;
                e Q = eVar2 == null ? LaunchActivity.Q() : eVar2;
                if (Q != null && Q.getParentActivity() != null) {
                    if (view instanceof r22) {
                        Activity parentActivity = Q.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (b32Var.P2 || b32Var.Q2 || !b32Var.L()) {
                                if (!b32Var.P2 && !b32Var.Q2) {
                                    p92 p92Var = new p92(1, b32Var, nvbVar3, b32Var.getContext());
                                    b32Var.U0 = p92Var;
                                    b32Var.d1(p92Var);
                                }
                                b32Var.d1(b32Var.p1);
                            }
                        } else if (intValue == 17) {
                            if (b32Var.C1 == null && (eVar2 instanceof gw1)) {
                                TLRPC.User i18 = ((gw1) eVar2).i();
                                if (b32.z0(i18)) {
                                    u52 u52Var = new u52(b32Var, b32Var.getContext(), b32Var.N2, i18, nvbVar3);
                                    b32Var.C1 = u52Var;
                                    p22VarArr[11] = u52Var;
                                }
                            }
                            p22 p22Var = b32Var.C1;
                            if (p22Var != null) {
                                b32Var.d1(p22Var);
                            }
                        } else if (intValue == 3) {
                            if (b32Var.R2 || !b32Var.L()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    ul.X(b32Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                b32Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (b32Var.O2 || !b32Var.L()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    ul.X(b32Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                b32Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (b32Var.U2 || !b32Var.L()) {
                                if (b32Var.U2 && b32Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    ul.X(b32Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    b32Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((b32Var.U2 || !b32Var.L()) && ul.J1(eVar2)) {
                                if (b32Var.U2) {
                                    if (b32Var.u1 == null) {
                                        h62 h62Var = new h62(b32Var, b32Var.getContext(), nvbVar3, (b32Var.I0 || b32Var.V2) ? false : true);
                                        b32Var.u1 = h62Var;
                                        p22VarArr[5] = h62Var;
                                        f62 f62Var = b32Var.v4;
                                        if (f62Var != null) {
                                            h62Var.setDelegate(f62Var);
                                        } else {
                                            h62Var.setDelegate(new d12(b32Var, b));
                                        }
                                    }
                                    b32Var.d1(b32Var.u1);
                                } else {
                                    p92 p92Var2 = new p92(6, b32Var, nvbVar3, b32Var.getContext());
                                    b32Var.U0 = p92Var2;
                                    b32Var.d1(p92Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (b32Var.S2 || !b32Var.L()) {
                                if (b32Var.S2) {
                                    b32Var.f1(true, null);
                                } else {
                                    p92 p92Var3 = new p92(9, b32Var, nvbVar3, b32Var.getContext());
                                    b32Var.U0 = p92Var3;
                                    b32Var.d1(p92Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (b32Var.y1 == null) {
                                y82 y82Var = new y82(b32Var, b32Var.a, b32Var.getContext());
                                b32Var.y1 = y82Var;
                                p22VarArr[7] = y82Var;
                                y82Var.setupBlurredSearchField(b32Var.K4);
                            }
                            b32Var.d1(b32Var.y1);
                        } else {
                            byte b3 = 16;
                            if (intValue == 12) {
                                if (b32Var.T2 || !b32Var.L()) {
                                    if (b32Var.T2) {
                                        if (b32Var.t1 == null) {
                                            t82 t82Var = new t82(b32Var, b32Var.getContext(), true, nvbVar3, null);
                                            b32Var.t1 = t82Var;
                                            p22VarArr[12] = t82Var;
                                            t82Var.setDelegate(new d12(b32Var, b3));
                                        }
                                        b32Var.d1(b32Var.t1);
                                    } else {
                                        p92 p92Var4 = new p92(9, b32Var, nvbVar3, b32Var.getContext());
                                        b32Var.U0 = p92Var4;
                                        b32Var.d1(p92Var4);
                                    }
                                }
                            } else if (intValue == 13) {
                                if (b32Var.A1 == null) {
                                    i52 i52Var = new i52(b32Var, b32Var.getContext(), nvbVar3, true);
                                    b32Var.A1 = i52Var;
                                    p22VarArr[8] = i52Var;
                                    i52Var.setDelegate(b32Var.e3);
                                }
                                b32Var.d1(b32Var.A1);
                            } else if (intValue == 14) {
                                if (b32Var.z1 == null) {
                                    i52 i52Var2 = new i52(b32Var, b32Var.getContext(), nvbVar3, false);
                                    b32Var.z1 = i52Var2;
                                    p22VarArr[9] = i52Var2;
                                    i52Var2.setDelegate(b32Var.e3);
                                }
                                b32Var.d1(b32Var.z1);
                            } else if (intValue == 16) {
                                o92 o92Var = b32Var.B1;
                                if (o92Var == null) {
                                    o92Var = new o92(b32Var.N2, b32Var, nvbVar3, b32Var.getContext());
                                    b32Var.B1 = o92Var;
                                    p22VarArr[10] = o92Var;
                                }
                                b32Var.d1(o92Var);
                            } else if (view.getTag() instanceof Integer) {
                                b32Var.d3.C0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, b32Var.w0(), false, 0L);
                            }
                        }
                    } else if (view instanceof q22) {
                        q22 q22Var = (q22) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = q22Var.c;
                        if (tL_attachMenuBot == null) {
                            b32Var.d3.y0(q22Var.b);
                            b32Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            s5d.a(b32Var.getContext(), new yy1((Object) b32Var, (Object) q22Var, (byte) (c == true ? 1 : 0)), null);
                        } else {
                            b32Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = ul.M(70.0f);
                    int i19 = left - M;
                    if (i19 < 0) {
                        w12Var.A0(i19, 0, null);
                        break;
                    } else {
                        int i20 = right + M;
                        if (i20 > w12Var.getMeasuredWidth()) {
                            w12Var.A0(i20 - w12Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                o42 o42Var = (o42) this.b;
                nvb nvbVar4 = (nvb) this.c;
                i42 i42Var = o42Var.Q;
                ie9 adapter = o42Var.L.getAdapter();
                k42 k42Var = o42Var.R;
                if (adapter == k42Var) {
                    O = k42Var.E(i);
                } else {
                    int S = i42Var.S(i);
                    int Q2 = i42Var.Q(i);
                    if (Q2 >= 0 && S >= 0) {
                        O = i42Var.O(S, Q2);
                    }
                }
                if (O != null) {
                    if (o42Var.N.isEmpty()) {
                        if (O instanceof kx2) {
                            kx2 kx2Var2 = (kx2) O;
                            TLRPC.User user = kx2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = kx2Var2.i;
                                str4 = kx2Var2.j;
                            }
                            kx2Var = kx2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            kx2 kx2Var3 = new kx2();
                            String str7 = user2.first_name;
                            kx2Var3.i = str7;
                            String str8 = user2.last_name;
                            kx2Var3.j = str8;
                            kx2Var3.e.add(user2.phone);
                            kx2Var3.m = user2;
                            kx2Var = kx2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        ge8 ge8Var = new ge8(o42Var.d.k1, kx2Var, null, null, null, null, str, str2, nvbVar4);
                        ge8Var.A1 = new a42(o42Var);
                        ge8Var.show();
                        break;
                    } else {
                        o42Var.d0((n42) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((lf2) this.b).j0((Context) this.c, view, i);
                break;
            case 11:
                ff3 ff3Var = (ff3) this.b;
                e eVar3 = (e) this.c;
                ig2 ig2Var = (ig2) ff3Var.c.d.get(i);
                rvb i21 = ig2Var.a.i(ff3Var.r);
                vwb vwbVar = ig2Var.a.c;
                if (vwbVar == null) {
                    str5 = null;
                } else {
                    str5 = vwbVar.b;
                    if (str5 == null) {
                        str5 = vwbVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    vwb vwbVar2 = ig2Var.a.c;
                    if (vwbVar2 != null && (str6 = vwbVar2.b) == null) {
                        str6 = vwbVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i21 == null) {
                            TLRPC.TL_theme tL_theme = ((l14) ig2Var.a.f.get(ff3Var.r)).b;
                            rvb P0 = svb.P0(svb.q0(tL_theme.settings.get(((l14) ig2Var.a.f.get(ff3Var.r)).d)));
                            if (P0 != null) {
                                qvb qvbVar = (qvb) P0.d0.get(tL_theme.id);
                                if (qvbVar == null) {
                                    qvbVar = P0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = qvbVar.a;
                                P0.u(i3);
                            }
                            i21 = P0;
                        }
                        svb.K1(i21, false, i3, view);
                        ff3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = ff3Var.c.d.size();
                            hg2Var = ff3Var.c;
                            if (i4 < size) {
                                hg2Var.E(ff3Var.h);
                                for (int i22 = 0; i22 < ff3Var.a.getChildCount(); i22++) {
                                    uyb uybVar = (uyb) ff3Var.a.getChildAt(i22);
                                    if (uybVar != view && (wubVar = uybVar.K) != null) {
                                        ul.r(wubVar);
                                        uybVar.K.run();
                                    }
                                }
                                ((uyb) view).e();
                                if (i21 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((ff3Var.n == 1 || i21.o()) ? "lastDarkTheme" : "lastDayTheme", i21.k());
                                    edit.commit();
                                }
                                svb.M1(eVar3);
                                break;
                            } else {
                                ((ig2) hg2Var.d.get(i4)).d = i4 == ff3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((l14) ig2Var.a.f.get(ff3Var.r)).e;
                if (i21 == null) {
                }
                svb.K1(i21, false, i3, view);
                ff3Var.h = i;
                i4 = 0;
                while (true) {
                    size = ff3Var.c.d.size();
                    hg2Var = ff3Var.c;
                    if (i4 < size) {
                    }
                    ((ig2) hg2Var.d.get(i4)).d = i4 == ff3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((bx3) this.b).d0((Context) this.c, i);
                break;
            case 13:
                ((ah5) this.b).p0((Context) this.c, view, i);
                break;
            case 14:
                n06 n06Var = (n06) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                j06 j06Var = n06Var.l1;
                ArrayList arrayList3 = n06Var.o1;
                if (!n06Var.w1 && arrayList3.get(i) != n06Var.s1) {
                    n06Var.s1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof jh5;
                    if (z4) {
                        ((jh5) view).c(true, true);
                    } else if (view instanceof tla) {
                        ((tla) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = j06Var.getChildCount();
                    for (int i23 = 0; i23 < childCount; i23++) {
                        View childAt2 = j06Var.getChildAt(i23);
                        if (childAt2 != view) {
                            if (z4) {
                                ((jh5) childAt2).c(false, true);
                            } else if (view instanceof tla) {
                                ((tla) childAt2).b(false, true);
                            }
                        }
                    }
                    if (n06Var.r1 != 0) {
                        n06Var.B0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                to6 to6Var = (to6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = to6Var.l0;
                if (i == to6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(to6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        qh7.s1(uic.t0).j4(user3, false, false);
                        to6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == to6Var.y) {
                    ja6 ja6Var = new ja6(0, to6Var.n);
                    ja6Var.T = to6Var.t0;
                    to6Var.presentFragment(ja6Var);
                    break;
                } else {
                    int i24 = to6Var.E;
                    if (i < i24 || i >= to6Var.F) {
                        int i25 = to6Var.I;
                        if (i < i25 || i >= to6Var.J) {
                            if (i == to6Var.O) {
                                if (!to6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(to6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = fg6.M0(2131751533, null);
                                    alertDialog$Builder2.a.U = fg6.M0(2131751534, null);
                                    alertDialog$Builder2.j(fg6.M0(2131751556, null), new ho6(to6Var));
                                    alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                                    to6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i26 = to6Var.V;
                                if (i >= i26 && i < to6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) to6Var.n0.get(i - i26);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        to6Var.getMessagesController().j4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    to6 to6Var2 = new to6(to6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    to6Var2.m0(to6Var.d, null);
                                    to6Var.presentFragment(to6Var2);
                                    break;
                                }
                            }
                        } else {
                            lx5 lx5Var = new lx5(context2, (TLRPC.TL_chatInviteExported) to6Var.k0.get(i - i25), to6Var.d, hashMap, to6Var, to6Var.n, false, to6Var.h);
                            to6Var.m0 = lx5Var;
                            lx5Var.show();
                            break;
                        }
                    } else {
                        lx5 lx5Var2 = new lx5(context2, (TLRPC.TL_chatInviteExported) to6Var.j0.get(i - i24), to6Var.d, hashMap, to6Var, to6Var.n, false, to6Var.h);
                        to6Var.m0 = lx5Var2;
                        lx5Var2.a2 = to6Var.q0;
                        lx5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((pw7) this.b).e0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).C0((Context) this.c, view, i);
                break;
            case 20:
                jc9 jc9Var = (jc9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = jc9Var.O1;
                if (view instanceof haa) {
                    haa haaVar = (haa) view;
                    if (haaVar.getBoost().cooldown_until_date > 0) {
                        new h41(jc9Var.c, jc9Var.H0).G(R.raw.chats_infotip, 5, ul.U2(fg6.G(ro0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(haaVar.getBoost())) {
                            arrayList4.remove(haaVar.getBoost());
                        } else {
                            arrayList4.add(haaVar.getBoost());
                        }
                        haaVar.c(arrayList4.contains(haaVar.getBoost()), true);
                        jc9Var.T0(true);
                        jc9Var.S1.a(arrayList4, chat2);
                        break;
                    }
                }
                break;
            case 21:
                c(i, view);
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
