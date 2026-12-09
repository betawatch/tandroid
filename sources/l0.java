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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements ve9 {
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
        u77 u77Var = (u77) this.b;
        r77 r77Var = (r77) this.c;
        if (i == 0) {
            u77Var.getClass();
            return;
        }
        k77 adapter = u77Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = u77Var.getAdapter().J(i2);
            int i3 = u77Var.getAdapter().Y;
            int i4 = u77Var.getAdapter().Z;
            if (u77Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = u77Var.getAdapter().m0;
                if (chat == null && u77Var.getAdapter().H0 != null) {
                    chat = u77Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(u77Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + we2.K(chat, false);
                } else {
                    str = "";
                }
                r77Var.G0(i3, i4, k10.k(sb, str, " "), false);
                return;
            }
            if (u77Var.getAdapter().G != null && i2 == 0) {
                r77Var.G0(i3, i4, k10.k(new StringBuilder(), u77Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof fbb) {
                    ((fbb) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                r77Var.u0(tL_document, pa7.U(tL_document), u77Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = we2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    r77Var.G0(i3, i4, bh4.y("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (bkc.p(user) != null) {
                    r77Var.G0(i3, i4, "@" + bkc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(bh4.o(bkc.k(user, false), " "));
                    spannableString.setSpan(new zgc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    r77Var.G0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                r77Var.G0(i3, i4, J + " ", false);
            } else if (J instanceof zx6) {
                String str2 = ((zx6) J).a;
                r77Var.M0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        r77Var.G0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = r77Var.g0();
                        } catch (Exception e) {
                            mf4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = qm.e(njc.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(pa7.U(e2));
                        spannableString2.setSpan(e2 != null ? new bn(e2, fontMetricsInt) : new bn(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        r77Var.G0(i3, i4, spannableString2, false);
                        u77Var.o(false);
                    }
                }
                r77Var.G0(i3, i4, str2, true);
                u77Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    r77Var.G(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(u77Var.getAdapter().S);
                u77Var.R = arrayList;
                PhotoViewer.r0().T1(null, u77Var.h, u77Var.a);
                PhotoViewer.r0().o1(arrayList, u77Var.getAdapter().M(i2), 3, false, u77Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        wq8 wq8Var = (wq8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = wq8Var.q1;
        sq8 sq8Var = wq8Var.i1;
        if (bm.F1(context)) {
            ArrayList arrayList = wq8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof gtb) {
                    int S = sq8Var.S(i) - 1;
                    int Q = sq8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    vq8 vq8Var = (vq8) wq8Var.s1.get(S);
                    if (Q != vq8Var.b() || hashSet.contains(vq8Var)) {
                        return;
                    }
                    if (vq8Var.e && vq8Var.f < vq8Var.b.size()) {
                        int min = Math.min(vq8Var.f + 50, vq8Var.b.size());
                        vq8Var.f = min;
                        if (min == vq8Var.b.size()) {
                            vq8Var.e = false;
                        }
                        wq8Var.y0(null);
                        sq8Var.X(true);
                        return;
                    }
                    hashSet.add(vq8Var);
                    TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                    tL_messages_getPollVotes.peer = wq8Var.p1;
                    tL_messages_getPollVotes.id = wq8Var.n1.f1();
                    tL_messages_getPollVotes.limit = 50;
                    int i3 = tL_messages_getPollVotes.flags;
                    tL_messages_getPollVotes.option = vq8Var.d;
                    tL_messages_getPollVotes.flags = i3 | 3;
                    tL_messages_getPollVotes.offset = vq8Var.c;
                    ConnectionsManager.getInstance(wq8Var.a).sendRequest(tL_messages_getPollVotes, new qr7(wq8Var, vq8Var, (byte) 8));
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
                    wq8Var.dismiss();
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (S2 instanceof kw1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User i4 = ((kw1) S2).i();
                                wq8Var.h1.getChildAt(0);
                                if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.I3(i2);
                            } else {
                                TLRPC.Chat chat = ((kw1) S2).e;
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
        xba xbaVar = (xba) this.b;
        zkb zkbVar = (zkb) this.c;
        e eVar = zkbVar.f;
        tba tbaVar = xbaVar.x;
        gba gbaVar = xbaVar.r;
        if (i < 0 || i >= tbaVar.c.size()) {
            return;
        }
        qba qbaVar = (qba) tbaVar.c.get(i);
        TL_stories.StoryView storyView = qbaVar.b;
        TL_stories.StoryReaction storyReaction = qbaVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            zkbVar.L(ProfileActivity.a3(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(xbaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) qbaVar.b).story, zeb.a(gbaVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            zkbVar.L(ProfileActivity.a3(gi3.n(storyReaction.peer_id)));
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
            long n = gi3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            zkbVar.L(new kw1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        wba wbaVar = xbaVar.F;
        int i2 = 0;
        int i3 = -1;
        if (wbaVar != null) {
            int size = wbaVar.i.size();
            while (i2 < xbaVar.F.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) xbaVar.F.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = gi3.n(tL_storyReactionPublicRepost.peer_id);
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
            xbaVar.H = null;
            eVar.createOverlayStoryViewer().J(xbaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, zeb.a(gbaVar));
            return;
        }
        xbaVar.H = new meb(xbaVar.w, arrayList);
        xbaVar.I = i2;
        wba wbaVar2 = xbaVar.F;
        zkb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = xbaVar.getContext();
        meb mebVar = xbaVar.H;
        zeb a = zeb.a(gbaVar);
        a.e = new qj9(wbaVar2, (byte) 27);
        createOverlayStoryViewer.G(context, i3, mebVar, a);
    }

    private final void e(int i, View view) {
        z8c z8cVar = (z8c) this.b;
        nt1 nt1Var = (nt1) this.c;
        EditText editText = z8cVar.w;
        long a = ((v8c) z8cVar.s.c.get(i)).a();
        kw1 kw1Var = nt1Var.a;
        if (kw1Var.c8()) {
            kw1Var.ya(a);
        } else {
            x9c x9cVar = kw1Var.g2;
            if (x9cVar != null) {
                x9cVar.k(a, false);
            }
        }
        boolean h = z8cVar.h();
        z8cVar.V = 0L;
        z8cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            z8cVar.l(false);
            z8cVar.n();
        }
        editText.clearFocus();
        z8cVar.d();
    }

    private final void f(int i, View view) {
        ncc nccVar = (ncc) this.b;
        iwb iwbVar = (iwb) this.c;
        sgc G = nccVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = nccVar.T1;
                if (charSequence == null || nccVar.S1) {
                    return;
                }
                bm.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (njc.h(nccVar.a).p()) {
                    xi7.s1(nccVar.a).l4.L(0L, !r4.B(0L));
                    nccVar.dismiss();
                } else if (LaunchActivity.S() != null) {
                    new ys8(13, iwbVar, nccVar.getContext()).show();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0342 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x07f3  */
    @Override // ve9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        i37 i37Var;
        sgc G;
        int i2;
        Object O;
        px2 px2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        lg2 lg2Var;
        psb psbVar;
        byte b = 15;
        String str6 = null;
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                iwb iwbVar = (iwb) this.c;
                sgc G2 = s0Var.e2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, s0Var.getContext());
                    alertDialog$Builder.a.S = kh6.M0(2131754995, null);
                    alertDialog$Builder.a.U = kh6.M0(2131754994, null);
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    alertDialog$Builder.j(kh6.M0(2131751556, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                ip0 ip0Var = (ip0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = ip0Var.U1;
                if (view instanceof bpb) {
                    bpb bpbVar = (bpb) view;
                    int type = bpbVar.getType();
                    boolean z = bpbVar.e.h;
                    boolean z2 = !z;
                    bpbVar.setChecked(z2);
                    int i5 = bpb.M;
                    if (type == 0) {
                        ip0Var.o2 = z2;
                        ip0Var.a1(false, false);
                    } else if (type == 1) {
                        bpbVar.setDivider(z2);
                        ip0Var.n2 = z2;
                        ip0Var.a1(false, false);
                        sn0 sn0Var = ip0Var.X1;
                        int i6 = 0;
                        while (true) {
                            if (i6 < sn0Var.e.size()) {
                                rn0 rn0Var = (rn0) sn0Var.e.get(i6);
                                if (rn0Var.a == 15) {
                                    byte b2 = rn0Var.l;
                                    int i7 = bpb.M;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            sn0Var.s(i8);
                                        } else {
                                            sn0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        ip0Var.X1.G();
                        boolean z3 = ip0Var.n2;
                        zo0 zo0Var = ip0Var.p2;
                        if (z3) {
                            bm.r(zo0Var);
                        } else {
                            bm.g3(zo0Var, 250L);
                        }
                    }
                }
                if (view instanceof qg0) {
                    if (view instanceof xo0) {
                        int selectedType = ((xo0) view).getSelectedType();
                        int i9 = xo0.w;
                        if (selectedType == 2) {
                            if (ip0Var.Y1 == selectedType) {
                                i37 i37Var2 = ip0Var.i2;
                                if (i37Var2 != null) {
                                    ((raa) i37Var2.b).X0(1, arrayList);
                                    ((lo0) i37Var2.c).h1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                i37 i37Var3 = ip0Var.i2;
                                if (i37Var3 != null) {
                                    ((raa) i37Var3.b).X0(1, arrayList);
                                    ((lo0) i37Var3.c).h1.E(1);
                                }
                            } else {
                                ip0Var.Z1 = selectedType;
                                ip0Var.a1(true, true);
                                ip0Var.Z0(true);
                                ip0Var.R0();
                            }
                        }
                        ip0Var.Y1 = selectedType;
                        ip0Var.a1(true, true);
                        ip0Var.Z0(true);
                        ip0Var.R0();
                    } else {
                        qg0 qg0Var = (qg0) view;
                        hf9 hf9Var = ip0Var.j1;
                        if (qg0Var.b()) {
                            for (int i10 = 0; i10 < hf9Var.getChildCount(); i10++) {
                                View childAt = hf9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(qg0Var)) {
                                    ((qg0) childAt).c(childAt == qg0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof f68) {
                    int selectedType2 = ((f68) view).getSelectedType();
                    if (ip0Var.a2 == selectedType2 && (i37Var = ip0Var.i2) != null) {
                        ((raa) i37Var.b).X0(3, ip0Var.V1);
                        ((lo0) i37Var.c).h1.E(1);
                    }
                    ip0Var.a2 = selectedType2;
                    ip0Var.a1(false, false);
                    break;
                } else if (view instanceof ou3) {
                    ip0Var.c2 = ((TLRPC.TL_premiumGiftCodeOption) ((ou3) view).getGifCode()).months;
                    ip0Var.a1(false, false);
                    ip0Var.X1.G();
                    break;
                } else if (view instanceof nb3) {
                    Context context = eVar.getContext();
                    long j = ip0Var.d2;
                    ap0 ap0Var = new ap0(ip0Var);
                    iwb iwbVar2 = ip0Var.H0;
                    ak akVar = new ak(iwbVar2);
                    int i11 = akVar.b;
                    oo6 oo6Var = new oo6(context, iwbVar2);
                    ((vy0) oo6Var.a).u0 = false;
                    by7 by7Var = new by7(context, iwbVar2);
                    int i12 = akVar.a;
                    by7Var.setTextColor(i12);
                    by7Var.setTextOffset(bm.M(10.0f));
                    by7Var.setItemCount(5);
                    eo0 eo0Var = new eo0(context, iwbVar2);
                    eo0Var.setWrapSelectorWheel(true);
                    eo0Var.setAllItemsCount(24);
                    eo0Var.setItemCount(5);
                    eo0Var.setTextColor(i12);
                    eo0Var.setTextOffset(-bm.M(10.0f));
                    eo0Var.setTag("HOUR");
                    fo0 fo0Var = new fo0(context, iwbVar2);
                    fo0Var.setWrapSelectorWheel(true);
                    fo0Var.setAllItemsCount(60);
                    fo0Var.setItemCount(5);
                    fo0Var.setTextColor(i12);
                    fo0Var.setTextOffset(-bm.M(34.0f));
                    ej ejVar = new ej(context, akVar, by7Var, eo0Var, fo0Var);
                    ejVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    ejVar.addView(frameLayout, k1f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(kh6.M0(2131753273, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    lu2.s(textView, 1, 20.0f);
                    frameLayout.addView(textView, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new r8((byte) 17));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ejVar.addView(linearLayout, k1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    ac acVar = new ac(context, (byte) 12);
                    long f = xi7.s1(njc.t0).n4.J0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(by7Var, k1f.l(0.5f, 0, dv7.s4));
                    by7Var.setMinValue(0);
                    by7Var.setMaxValue(i14 - 1);
                    by7Var.setWrapSelectorWheel(false);
                    by7Var.setTag("DAY");
                    by7Var.setFormatter(new xn0(currentTimeMillis, calendar, i13, (byte) 0));
                    yn0 yn0Var = new yn0(ejVar, eo0Var, fo0Var, i15, i16, by7Var);
                    by7Var.setOnValueChangedListener(yn0Var);
                    eo0Var.setMinValue(0);
                    eo0Var.setMaxValue(23);
                    linearLayout.addView(eo0Var, k1f.l(0.2f, 0, dv7.s4));
                    eo0Var.setFormatter(new g10((byte) 29));
                    eo0Var.setOnValueChangedListener(yn0Var);
                    fo0Var.setMinValue(0);
                    fo0Var.setMaxValue(11);
                    fo0Var.setValue(0);
                    fo0Var.setFormatter(new zn0((byte) 0));
                    linearLayout.addView(fo0Var, k1f.l(0.3f, 0, dv7.s4));
                    fo0Var.setOnValueChangedListener(yn0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        fo0Var.setValue(calendar.get(12) / 5);
                        eo0Var.setValue(calendar.get(11));
                        by7Var.setValue(timeInMillis);
                        by7Var.getValue();
                        yn0Var.i(by7Var, by7Var.getValue());
                        eo0Var.getValue();
                        yn0Var.i(eo0Var, eo0Var.getValue());
                    }
                    acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(akVar.g);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(bm.o());
                    acVar.setBackground(ewb.e(akVar.h, 8.0f));
                    acVar.setText(kh6.M0(2131753529, "BoostingConfirm"));
                    ejVar.addView(acVar, k1f.t(-1, 48, 83, 16, 15, 16, 16));
                    acVar.setOnClickListener(new rg(calendar, by7Var, eo0Var, fo0Var, ap0Var, oo6Var));
                    vy0 vy0Var = (vy0) oo6Var.a;
                    vy0Var.N = ejVar;
                    vy0Var.show();
                    vy0Var.o0(i11);
                    vy0Var.H(i11);
                    bm.o3(vy0Var, vo2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof ra) {
                    i37 i37Var4 = ip0Var.i2;
                    if (i37Var4 != null) {
                        ((raa) i37Var4.b).X0(2, ip0Var.T1);
                        ((lo0) i37Var4.c).h1.E(1);
                        break;
                    }
                } else if (view instanceof l3b) {
                    TL_stars.TL_starsGiveawayOption option = ((l3b) view).getOption();
                    if (option != null) {
                        ip0Var.g2 = option.stars;
                        ip0Var.a1(true, true);
                        ip0Var.Z0(true);
                        ip0Var.R0();
                        break;
                    }
                } else if (view instanceof g7b) {
                    ip0Var.b2 = true;
                    ip0Var.a1(true, true);
                    break;
                }
                break;
            case 2:
                ((tp0) this.b).E0((Context) this.c, view, i);
                break;
            case 3:
                rs0 rs0Var = (rs0) this.b;
                sg2 sg2Var = (sg2) this.c;
                bic bicVar = rs0Var.Q1;
                if (bicVar != null && (G = bicVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof fdc) {
                        sg2Var.a(((fdc) obj).a);
                        rs0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((yh1) this.b).E0((Context) this.c, i);
                break;
            case 5:
                ((hj1) this.b).W0((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                ui1 ui1Var = (ui1) this.b;
                yi1 yi1Var = (yi1) this.c;
                hj1 hj1Var = ui1Var.c;
                int i17 = yi1Var.d;
                dxb dxbVar = yi1Var.b;
                oi7 oi7Var = xi7.s1(i17).H3;
                if (oi7Var != null) {
                    ArrayList arrayList2 = oi7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((ni7) arrayList2.get(i)).c;
                        hj1Var.f = i2;
                        hj1Var.e1(true);
                        hj1Var.h1(true);
                        hj1Var.i1();
                        if (view.getLeft() >= bm.M(24.0f) + dxbVar.getPaddingLeft()) {
                            dxbVar.A0(-((bm.M(48.0f) + dxbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (dxbVar.getMeasuredWidth() - dxbVar.getPaddingRight()) - bm.M(24.0f)) {
                            dxbVar.A0(op9.f(48.0f, dxbVar.getMeasuredWidth() - dxbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                hj1Var.f = i2;
                hj1Var.e1(true);
                hj1Var.h1(true);
                hj1Var.i1();
                if (view.getLeft() >= bm.M(24.0f) + dxbVar.getPaddingLeft()) {
                }
                break;
            case 7:
                kw1 kw1Var = (kw1) this.b;
                TLObject tLObject = (TLObject) ((zb7) this.c).c.get(i);
                if (tLObject != null) {
                    kw1Var.M5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    kw1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                f32 f32Var = (f32) this.b;
                iwb iwbVar3 = (iwb) this.c;
                a22 a22Var = f32Var.C2;
                t22[] t22VarArr = f32Var.F1;
                e eVar2 = f32Var.k1;
                e Q = eVar2 == null ? LaunchActivity.Q() : eVar2;
                if (Q != null && Q.getParentActivity() != null) {
                    if (view instanceof v22) {
                        Activity parentActivity = Q.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (f32Var.P2 || f32Var.Q2 || !f32Var.L()) {
                                if (!f32Var.P2 && !f32Var.Q2) {
                                    t92 t92Var = new t92(1, f32Var, iwbVar3, f32Var.getContext());
                                    f32Var.U0 = t92Var;
                                    f32Var.d1(t92Var);
                                }
                                f32Var.d1(f32Var.p1);
                            }
                        } else if (intValue == 17) {
                            if (f32Var.C1 == null && (eVar2 instanceof kw1)) {
                                TLRPC.User i18 = ((kw1) eVar2).i();
                                if (f32.z0(i18)) {
                                    y52 y52Var = new y52(f32Var, f32Var.getContext(), f32Var.N2, i18, iwbVar3);
                                    f32Var.C1 = y52Var;
                                    t22VarArr[11] = y52Var;
                                }
                            }
                            y52 y52Var2 = f32Var.C1;
                            if (y52Var2 != null) {
                                f32Var.d1(y52Var2);
                            }
                        } else if (intValue == 3) {
                            if (f32Var.R2 || !f32Var.L()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    bm.X(f32Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                f32Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (f32Var.O2 || !f32Var.L()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    bm.X(f32Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                f32Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (f32Var.U2 || !f32Var.L()) {
                                if (f32Var.U2 && f32Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    bm.X(f32Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    f32Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((f32Var.U2 || !f32Var.L()) && bm.K1(eVar2)) {
                                if (f32Var.U2) {
                                    if (f32Var.u1 == null) {
                                        l62 l62Var = new l62(f32Var, f32Var.getContext(), iwbVar3, (f32Var.I0 || f32Var.V2) ? false : true);
                                        f32Var.u1 = l62Var;
                                        t22VarArr[5] = l62Var;
                                        j62 j62Var = f32Var.v4;
                                        if (j62Var != null) {
                                            l62Var.setDelegate(j62Var);
                                        } else {
                                            l62Var.setDelegate(new h12(f32Var, b));
                                        }
                                    }
                                    f32Var.d1(f32Var.u1);
                                } else {
                                    t92 t92Var2 = new t92(6, f32Var, iwbVar3, f32Var.getContext());
                                    f32Var.U0 = t92Var2;
                                    f32Var.d1(t92Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (f32Var.S2 || !f32Var.L()) {
                                if (f32Var.S2) {
                                    f32Var.f1(true, null);
                                } else {
                                    t92 t92Var3 = new t92(9, f32Var, iwbVar3, f32Var.getContext());
                                    f32Var.U0 = t92Var3;
                                    f32Var.d1(t92Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (f32Var.y1 == null) {
                                c92 c92Var = new c92(f32Var, f32Var.a, f32Var.getContext());
                                f32Var.y1 = c92Var;
                                t22VarArr[7] = c92Var;
                                c92Var.setupBlurredSearchField(f32Var.K4);
                            }
                            f32Var.d1(f32Var.y1);
                        } else {
                            byte b3 = 16;
                            if (intValue == 12) {
                                if (f32Var.T2 || !f32Var.L()) {
                                    if (f32Var.T2) {
                                        if (f32Var.t1 == null) {
                                            x82 x82Var = new x82(f32Var, f32Var.getContext(), true, iwbVar3, null);
                                            f32Var.t1 = x82Var;
                                            t22VarArr[12] = x82Var;
                                            x82Var.setDelegate(new h12(f32Var, b3));
                                        }
                                        f32Var.d1(f32Var.t1);
                                    } else {
                                        t92 t92Var4 = new t92(9, f32Var, iwbVar3, f32Var.getContext());
                                        f32Var.U0 = t92Var4;
                                        f32Var.d1(t92Var4);
                                    }
                                }
                            } else if (intValue == 13) {
                                if (f32Var.A1 == null) {
                                    m52 m52Var = new m52(f32Var, f32Var.getContext(), iwbVar3, true);
                                    f32Var.A1 = m52Var;
                                    t22VarArr[8] = m52Var;
                                    m52Var.setDelegate(f32Var.e3);
                                }
                                f32Var.d1(f32Var.A1);
                            } else if (intValue == 14) {
                                if (f32Var.z1 == null) {
                                    m52 m52Var2 = new m52(f32Var, f32Var.getContext(), iwbVar3, false);
                                    f32Var.z1 = m52Var2;
                                    t22VarArr[9] = m52Var2;
                                    m52Var2.setDelegate(f32Var.e3);
                                }
                                f32Var.d1(f32Var.z1);
                            } else if (intValue == 16) {
                                s92 s92Var = f32Var.B1;
                                if (s92Var == null) {
                                    s92Var = new s92(f32Var.N2, f32Var, iwbVar3, f32Var.getContext());
                                    f32Var.B1 = s92Var;
                                    t22VarArr[10] = s92Var;
                                }
                                f32Var.d1(s92Var);
                            } else if (view.getTag() instanceof Integer) {
                                f32Var.d3.x0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, f32Var.w0(), false, 0L);
                            }
                        }
                    } else if (view instanceof u22) {
                        u22 u22Var = (u22) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = u22Var.c;
                        if (tL_attachMenuBot == null) {
                            f32Var.d3.i0(u22Var.b);
                            f32Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            l6d.a(f32Var.getContext(), new xx1((Object) f32Var, (Object) u22Var, (byte) 2), null);
                        } else {
                            f32Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = bm.M(70.0f);
                    int i19 = left - M;
                    if (i19 < 0) {
                        a22Var.A0(i19, 0, null);
                        break;
                    } else {
                        int i20 = right + M;
                        if (i20 > a22Var.getMeasuredWidth()) {
                            a22Var.A0(i20 - a22Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                s42 s42Var = (s42) this.b;
                iwb iwbVar4 = (iwb) this.c;
                m42 m42Var = s42Var.Q;
                mf9 adapter = s42Var.L.getAdapter();
                o42 o42Var = s42Var.R;
                if (adapter == o42Var) {
                    O = o42Var.E(i);
                } else {
                    int S = m42Var.S(i);
                    int Q2 = m42Var.Q(i);
                    if (Q2 >= 0 && S >= 0) {
                        O = m42Var.O(S, Q2);
                    }
                }
                if (O != null) {
                    if (s42Var.N.isEmpty()) {
                        if (O instanceof px2) {
                            px2 px2Var2 = (px2) O;
                            TLRPC.User user = px2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = px2Var2.i;
                                str4 = px2Var2.j;
                            }
                            px2Var = px2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            px2 px2Var3 = new px2();
                            String str7 = user2.first_name;
                            px2Var3.i = str7;
                            String str8 = user2.last_name;
                            px2Var3.j = str8;
                            px2Var3.e.add(user2.phone);
                            px2Var3.m = user2;
                            px2Var = px2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        lf8 lf8Var = new lf8(s42Var.d.k1, px2Var, null, null, null, null, str, str2, iwbVar4);
                        lf8Var.A1 = new e42(s42Var);
                        lf8Var.show();
                        break;
                    } else {
                        s42Var.d0((r42) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((pf2) this.b).j0((Context) this.c, view, i);
                break;
            case 11:
                kf3 kf3Var = (kf3) this.b;
                e eVar3 = (e) this.c;
                mg2 mg2Var = (mg2) kf3Var.c.d.get(i);
                mwb i21 = mg2Var.a.i(kf3Var.r);
                qxb qxbVar = mg2Var.a.c;
                if (qxbVar == null) {
                    str5 = null;
                } else {
                    str5 = qxbVar.b;
                    if (str5 == null) {
                        str5 = qxbVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    qxb qxbVar2 = mg2Var.a.c;
                    if (qxbVar2 != null && (str6 = qxbVar2.b) == null) {
                        str6 = qxbVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i21 == null) {
                            TLRPC.TL_theme tL_theme = ((q14) mg2Var.a.f.get(kf3Var.r)).b;
                            mwb P0 = nwb.P0(nwb.q0(tL_theme.settings.get(((q14) mg2Var.a.f.get(kf3Var.r)).d)));
                            if (P0 != null) {
                                lwb lwbVar = (lwb) P0.d0.get(tL_theme.id);
                                if (lwbVar == null) {
                                    lwbVar = P0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = lwbVar.a;
                                P0.u(i3);
                            }
                            i21 = P0;
                        }
                        nwb.K1(i21, false, i3, view);
                        kf3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = kf3Var.c.d.size();
                            lg2Var = kf3Var.c;
                            if (i4 < size) {
                                lg2Var.E(kf3Var.h);
                                for (int i22 = 0; i22 < kf3Var.a.getChildCount(); i22++) {
                                    ozb ozbVar = (ozb) kf3Var.a.getChildAt(i22);
                                    if (ozbVar != view && (psbVar = ozbVar.K) != null) {
                                        bm.r(psbVar);
                                        ozbVar.K.run();
                                    }
                                }
                                ((ozb) view).e();
                                if (i21 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((kf3Var.n == 1 || i21.o()) ? "lastDarkTheme" : "lastDayTheme", i21.k());
                                    edit.commit();
                                }
                                nwb.M1(eVar3);
                                break;
                            } else {
                                ((mg2) lg2Var.d.get(i4)).d = i4 == kf3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((q14) mg2Var.a.f.get(kf3Var.r)).e;
                if (i21 == null) {
                }
                nwb.K1(i21, false, i3, view);
                kf3Var.h = i;
                i4 = 0;
                while (true) {
                    size = kf3Var.c.d.size();
                    lg2Var = kf3Var.c;
                    if (i4 < size) {
                    }
                    ((mg2) lg2Var.d.get(i4)).d = i4 == kf3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((fx3) this.b).d0((Context) this.c, i);
                break;
            case 13:
                ((ei5) this.b).p0((Context) this.c, view, i);
                break;
            case 14:
                r16 r16Var = (r16) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                n16 n16Var = r16Var.l1;
                ArrayList arrayList3 = r16Var.o1;
                if (!r16Var.w1 && arrayList3.get(i) != r16Var.s1) {
                    r16Var.s1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof ni5;
                    if (z4) {
                        ((ni5) view).c(true, true);
                    } else if (view instanceof qma) {
                        ((qma) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = n16Var.getChildCount();
                    for (int i23 = 0; i23 < childCount; i23++) {
                        View childAt2 = n16Var.getChildAt(i23);
                        if (childAt2 != view) {
                            if (z4) {
                                ((ni5) childAt2).c(false, true);
                            } else if (view instanceof qma) {
                                ((qma) childAt2).b(false, true);
                            }
                        }
                    }
                    if (r16Var.r1 != 0) {
                        r16Var.B0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                aq6 aq6Var = (aq6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = aq6Var.l0;
                if (i == aq6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(aq6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        xi7.s1(njc.t0).j4(user3, false, false);
                        aq6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == aq6Var.y) {
                    pb6 pb6Var = new pb6(0, aq6Var.n);
                    pb6Var.T = aq6Var.t0;
                    aq6Var.presentFragment(pb6Var);
                    break;
                } else {
                    int i24 = aq6Var.E;
                    if (i < i24 || i >= aq6Var.F) {
                        int i25 = aq6Var.I;
                        if (i < i25 || i >= aq6Var.J) {
                            if (i == aq6Var.O) {
                                if (!aq6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(aq6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = kh6.M0(2131751533, null);
                                    alertDialog$Builder2.a.U = kh6.M0(2131751534, null);
                                    alertDialog$Builder2.j(kh6.M0(2131751556, null), new op6(aq6Var));
                                    alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                    aq6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i26 = aq6Var.V;
                                if (i >= i26 && i < aq6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) aq6Var.n0.get(i - i26);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        aq6Var.getMessagesController().j4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    aq6 aq6Var2 = new aq6(aq6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    aq6Var2.m0(aq6Var.d, null);
                                    aq6Var.presentFragment(aq6Var2);
                                    break;
                                }
                            }
                        } else {
                            py5 py5Var = new py5(context2, (TLRPC.TL_chatInviteExported) aq6Var.k0.get(i - i25), aq6Var.d, hashMap, aq6Var, aq6Var.n, false, aq6Var.h);
                            aq6Var.m0 = py5Var;
                            py5Var.show();
                            break;
                        }
                    } else {
                        py5 py5Var2 = new py5(context2, (TLRPC.TL_chatInviteExported) aq6Var.j0.get(i - i24), aq6Var.d, hashMap, aq6Var, aq6Var.n, false, aq6Var.h);
                        aq6Var.m0 = py5Var2;
                        py5Var2.a2 = aq6Var.q0;
                        py5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((ux7) this.b).e0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).C0((Context) this.c, view, i);
                break;
            case 20:
                od9 od9Var = (od9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = od9Var.O1;
                if (view instanceof cba) {
                    cba cbaVar = (cba) view;
                    if (cbaVar.getBoost().cooldown_until_date > 0) {
                        new m41(od9Var.c, od9Var.H0).G(R.raw.chats_infotip, 5, bm.V2(kh6.G(wo0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(cbaVar.getBoost())) {
                            arrayList4.remove(cbaVar.getBoost());
                        } else {
                            arrayList4.add(cbaVar.getBoost());
                        }
                        cbaVar.c(arrayList4.contains(cbaVar.getBoost()), true);
                        od9Var.T0(true);
                        od9Var.S1.a(arrayList4, chat2);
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
