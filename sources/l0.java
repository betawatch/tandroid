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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements ac9 {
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
        a67 a67Var = (a67) this.b;
        x57 x57Var = (x57) this.c;
        if (i == 0) {
            a67Var.getClass();
            return;
        }
        q57 adapter = a67Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = a67Var.getAdapter().J(i2);
            int i3 = a67Var.getAdapter().Y;
            int i4 = a67Var.getAdapter().Z;
            if (a67Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = a67Var.getAdapter().m0;
                if (chat == null && a67Var.getAdapter().H0 != null) {
                    chat = a67Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(a67Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + oe2.K(chat, false);
                } else {
                    str = "";
                }
                x57Var.z0(i3, i4, a10.k(sb, str, " "), false);
                return;
            }
            if (a67Var.getAdapter().G != null && i2 == 0) {
                x57Var.z0(i3, i4, a10.k(new StringBuilder(), a67Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof o8b) {
                    ((o8b) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                x57Var.m0(tL_document, u87.U(tL_document), a67Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = oe2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    x57Var.z0(i3, i4, en4.x("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (mhc.p(user) != null) {
                    x57Var.z0(i3, i4, "@" + mhc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(en4.o(mhc.k(user, false), " "));
                    spannableString.setSpan(new jec(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    x57Var.z0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                x57Var.z0(i3, i4, J + " ", false);
            } else if (J instanceof ew6) {
                String str2 = ((ew6) J).a;
                x57Var.F0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        x57Var.z0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = x57Var.Z();
                        } catch (Exception e) {
                            ve4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = em.e(ygc.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(u87.U(e2));
                        spannableString2.setSpan(e2 != null ? new pm(e2, fontMetricsInt) : new pm(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        x57Var.z0(i3, i4, spannableString2, false);
                        a67Var.o(false);
                    }
                }
                x57Var.z0(i3, i4, str2, true);
                a67Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    x57Var.y(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(a67Var.getAdapter().S);
                a67Var.R = arrayList;
                PhotoViewer.r0().T1(null, a67Var.h, a67Var.a);
                PhotoViewer.r0().o1(arrayList, a67Var.getAdapter().M(i2), 3, false, a67Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        bo8 bo8Var = (bo8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = bo8Var.q1;
        xn8 xn8Var = bo8Var.i1;
        if (pl.E1(context)) {
            ArrayList arrayList = bo8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof qqb) {
                    int S = xn8Var.S(i) - 1;
                    int Q = xn8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    ao8 ao8Var = (ao8) bo8Var.s1.get(S);
                    if (Q != ao8Var.b() || hashSet.contains(ao8Var)) {
                        return;
                    }
                    if (ao8Var.e && ao8Var.f < ao8Var.b.size()) {
                        int min = Math.min(ao8Var.f + 50, ao8Var.b.size());
                        ao8Var.f = min;
                        if (min == ao8Var.b.size()) {
                            ao8Var.e = false;
                        }
                        bo8Var.y0(null);
                        xn8Var.X(true);
                        return;
                    }
                    hashSet.add(ao8Var);
                    TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                    tL_messages_getPollVotes.peer = bo8Var.p1;
                    tL_messages_getPollVotes.id = bo8Var.n1.f1();
                    tL_messages_getPollVotes.limit = 50;
                    int i3 = tL_messages_getPollVotes.flags;
                    tL_messages_getPollVotes.option = ao8Var.d;
                    tL_messages_getPollVotes.flags = i3 | 3;
                    tL_messages_getPollVotes.offset = ao8Var.c;
                    ConnectionsManager.getInstance(bo8Var.a).sendRequest(tL_messages_getPollVotes, new rp7(bo8Var, ao8Var, (byte) 8));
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
                    bo8Var.dismiss();
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (S2 instanceof cw1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User i4 = ((cw1) S2).i();
                                bo8Var.h1.getChildAt(0);
                                if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.y3(i2);
                            } else {
                                TLRPC.Chat chat = ((cw1) S2).e;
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
        k9a k9aVar = (k9a) this.b;
        hib hibVar = (hib) this.c;
        e eVar = hibVar.f;
        g9a g9aVar = k9aVar.x;
        t8a t8aVar = k9aVar.r;
        if (i < 0 || i >= g9aVar.c.size()) {
            return;
        }
        d9a d9aVar = (d9a) g9aVar.c.get(i);
        TL_stories.StoryView storyView = d9aVar.b;
        TL_stories.StoryReaction storyReaction = d9aVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            hibVar.L(ProfileActivity.Q2(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(k9aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) d9aVar.b).story, fcb.a(t8aVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            hibVar.L(ProfileActivity.Q2(vh3.n(storyReaction.peer_id)));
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
            long n = vh3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            hibVar.L(new cw1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        j9a j9aVar = k9aVar.F;
        int i2 = 0;
        int i3 = -1;
        if (j9aVar != null) {
            int size = j9aVar.i.size();
            while (i2 < k9aVar.F.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) k9aVar.F.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = vh3.n(tL_storyReactionPublicRepost.peer_id);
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
            k9aVar.H = null;
            eVar.createOverlayStoryViewer().J(k9aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, fcb.a(t8aVar));
            return;
        }
        k9aVar.H = new sbb(k9aVar.w, arrayList);
        k9aVar.I = i2;
        j9a j9aVar2 = k9aVar.F;
        hib createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = k9aVar.getContext();
        sbb sbbVar = k9aVar.H;
        fcb a = fcb.a(t8aVar);
        a.e = new jk9(j9aVar2, (byte) 26);
        createOverlayStoryViewer.G(context, i3, sbbVar, a);
    }

    private final void e(int i, View view) {
        l6c l6cVar = (l6c) this.b;
        dt1 dt1Var = (dt1) this.c;
        EditText editText = l6cVar.w;
        long a = ((h6c) l6cVar.s.c.get(i)).a();
        cw1 cw1Var = dt1Var.a;
        if (cw1Var.c8()) {
            cw1Var.ya(a);
        } else {
            j7c j7cVar = cw1Var.g2;
            if (j7cVar != null) {
                j7cVar.k(a, false);
            }
        }
        boolean h = l6cVar.h();
        l6cVar.V = 0L;
        l6cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            l6cVar.l(false);
            l6cVar.n();
        }
        editText.clearFocus();
        l6cVar.d();
    }

    private final void f(int i, View view) {
        z9c z9cVar = (z9c) this.b;
        stb stbVar = (stb) this.c;
        cec G = z9cVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = z9cVar.T1;
                if (charSequence == null || z9cVar.S1) {
                    return;
                }
                pl.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (ygc.h(z9cVar.a).p()) {
                    ah7.s1(z9cVar.a).l4.K(0L, !r4.A(0L));
                    z9cVar.dismiss();
                } else if (LaunchActivity.S() != null) {
                    new dq8(13, stbVar, z9cVar.getContext()).show();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x033e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x07ee  */
    @Override // ac9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        o17 o17Var;
        cec G;
        int i2;
        Object O;
        gx2 gx2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        dg2 dg2Var;
        jcb jcbVar;
        byte b = 15;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                stb stbVar = (stb) this.c;
                cec G2 = s0Var.e2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, s0Var.getContext());
                    alertDialog$Builder.a.S = qf6.M0(2131754995, null);
                    alertDialog$Builder.a.U = qf6.M0(2131754994, null);
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                    alertDialog$Builder.j(qf6.M0(2131751555, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                yo0 yo0Var = (yo0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = yo0Var.U1;
                if (view instanceof kmb) {
                    kmb kmbVar = (kmb) view;
                    int type = kmbVar.getType();
                    boolean z = kmbVar.e.h;
                    boolean z2 = !z;
                    kmbVar.setChecked(z2);
                    int i5 = kmb.M;
                    if (type == 0) {
                        yo0Var.o2 = z2;
                        yo0Var.a1(false, false);
                    } else if (type == 1) {
                        kmbVar.setDivider(z2);
                        yo0Var.n2 = z2;
                        yo0Var.a1(false, false);
                        in0 in0Var = yo0Var.X1;
                        int i6 = 0;
                        while (true) {
                            if (i6 < in0Var.e.size()) {
                                hn0 hn0Var = (hn0) in0Var.e.get(i6);
                                if (hn0Var.a == 15) {
                                    byte b2 = hn0Var.l;
                                    int i7 = kmb.M;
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
                                o17 o17Var2 = yo0Var.i2;
                                if (o17Var2 != null) {
                                    ((e8a) o17Var2.b).X0(1, arrayList);
                                    ((bo0) o17Var2.c).h1.D(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                o17 o17Var3 = yo0Var.i2;
                                if (o17Var3 != null) {
                                    ((e8a) o17Var3.b).X0(1, arrayList);
                                    ((bo0) o17Var3.c).h1.D(1);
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
                        mc9 mc9Var = yo0Var.j1;
                        if (gg0Var.b()) {
                            for (int i10 = 0; i10 < mc9Var.getChildCount(); i10++) {
                                View childAt = mc9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(gg0Var)) {
                                    ((gg0) childAt).c(childAt == gg0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof j38) {
                    int selectedType2 = ((j38) view).getSelectedType();
                    if (yo0Var.a2 == selectedType2 && (o17Var = yo0Var.i2) != null) {
                        ((e8a) o17Var.b).X0(3, yo0Var.V1);
                        ((bo0) o17Var.c).h1.D(1);
                    }
                    yo0Var.a2 = selectedType2;
                    yo0Var.a1(false, false);
                    break;
                } else if (view instanceof fu3) {
                    yo0Var.c2 = ((TLRPC.TL_premiumGiftCodeOption) ((fu3) view).getGifCode()).months;
                    yo0Var.a1(false, false);
                    yo0Var.X1.G();
                    break;
                } else if (view instanceof eb3) {
                    Context context = eVar.getContext();
                    long j = yo0Var.d2;
                    qo0 qo0Var = new qo0(yo0Var);
                    stb stbVar2 = yo0Var.H0;
                    oj ojVar = new oj(stbVar2);
                    int i11 = ojVar.b;
                    rfd rfdVar = new rfd(context, stbVar2);
                    ((ly0) rfdVar.a).u0 = false;
                    fv7 fv7Var = new fv7(context, stbVar2);
                    int i12 = ojVar.a;
                    fv7Var.setTextColor(i12);
                    fv7Var.setTextOffset(pl.M(10.0f));
                    fv7Var.setItemCount(5);
                    un0 un0Var = new un0(context, stbVar2);
                    un0Var.setWrapSelectorWheel(true);
                    un0Var.setAllItemsCount(24);
                    un0Var.setItemCount(5);
                    un0Var.setTextColor(i12);
                    un0Var.setTextOffset(-pl.M(10.0f));
                    un0Var.setTag("HOUR");
                    vn0 vn0Var = new vn0(context, stbVar2);
                    vn0Var.setWrapSelectorWheel(true);
                    vn0Var.setAllItemsCount(60);
                    vn0Var.setItemCount(5);
                    vn0Var.setTextColor(i12);
                    vn0Var.setTextOffset(-pl.M(34.0f));
                    si siVar = new si(context, ojVar, fv7Var, un0Var, vn0Var);
                    siVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    siVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(qf6.M0(2131753272, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    zt2.s(textView, 1, 20.0f);
                    frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new p8((byte) 17));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    siVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    xb xbVar = new xb(context, (byte) 12);
                    long f = ah7.s1(ygc.t0).n4.I0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(fv7Var, sye.l(0.5f, 0, es7.s4));
                    fv7Var.setMinValue(0);
                    fv7Var.setMaxValue(i14 - 1);
                    fv7Var.setWrapSelectorWheel(false);
                    fv7Var.setTag("DAY");
                    fv7Var.setFormatter(new nn0(currentTimeMillis, calendar, i13, (byte) 0));
                    on0 on0Var = new on0(siVar, un0Var, vn0Var, i15, i16, fv7Var);
                    fv7Var.setOnValueChangedListener(on0Var);
                    un0Var.setMinValue(0);
                    un0Var.setMaxValue(23);
                    linearLayout.addView(un0Var, sye.l(0.2f, 0, es7.s4));
                    un0Var.setFormatter(new w00((byte) 29));
                    un0Var.setOnValueChangedListener(on0Var);
                    vn0Var.setMinValue(0);
                    vn0Var.setMaxValue(11);
                    vn0Var.setValue(0);
                    vn0Var.setFormatter(new pn0((byte) 0));
                    linearLayout.addView(vn0Var, sye.l(0.3f, 0, es7.s4));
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
                        fv7Var.setValue(timeInMillis);
                        fv7Var.getValue();
                        on0Var.e(fv7Var, fv7Var.getValue());
                        un0Var.getValue();
                        on0Var.e(un0Var, un0Var.getValue());
                    }
                    xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(ojVar.g);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(pl.o());
                    xbVar.setBackground(otb.e(ojVar.h, 8.0f));
                    xbVar.setText(qf6.M0(2131753528, "BoostingConfirm"));
                    siVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
                    xbVar.setOnClickListener(new fg(calendar, fv7Var, un0Var, vn0Var, qo0Var, rfdVar));
                    ly0 ly0Var = (ly0) rfdVar.a;
                    ly0Var.N = siVar;
                    ly0Var.show();
                    ly0Var.o0(i11);
                    ly0Var.H(i11);
                    pl.n3(ly0Var, mo2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof oa) {
                    o17 o17Var4 = yo0Var.i2;
                    if (o17Var4 != null) {
                        ((e8a) o17Var4.b).X0(2, yo0Var.T1);
                        ((bo0) o17Var4.c).h1.D(1);
                        break;
                    }
                } else if (view instanceof u0b) {
                    TL_stars.TL_starsGiveawayOption option = ((u0b) view).getOption();
                    if (option != null) {
                        yo0Var.g2 = option.stars;
                        yo0Var.a1(true, true);
                        yo0Var.Z0(true);
                        yo0Var.R0();
                        break;
                    }
                } else if (view instanceof p4b) {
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
                kg2 kg2Var = (kg2) this.c;
                lfc lfcVar = hs0Var.Q1;
                if (lfcVar != null && (G = lfcVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof sac) {
                        kg2Var.a(((sac) obj).a);
                        hs0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((ph1) this.b).E0((Context) this.c, i);
                break;
            case 5:
                ((yi1) this.b).W0((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                li1 li1Var = (li1) this.b;
                pi1 pi1Var = (pi1) this.c;
                yi1 yi1Var = li1Var.c;
                int i17 = pi1Var.d;
                mub mubVar = pi1Var.b;
                rg7 rg7Var = ah7.s1(i17).H3;
                if (rg7Var != null) {
                    ArrayList arrayList2 = rg7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((qg7) arrayList2.get(i)).c;
                        yi1Var.f = i2;
                        yi1Var.e1(true);
                        yi1Var.h1(true);
                        yi1Var.i1();
                        if (view.getLeft() >= pl.M(24.0f) + mubVar.getPaddingLeft()) {
                            mubVar.A0(-((pl.M(48.0f) + mubVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (mubVar.getMeasuredWidth() - mubVar.getPaddingRight()) - pl.M(24.0f)) {
                            mubVar.A0(ep9.f(48.0f, mubVar.getMeasuredWidth() - mubVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                yi1Var.f = i2;
                yi1Var.e1(true);
                yi1Var.h1(true);
                yi1Var.i1();
                if (view.getLeft() >= pl.M(24.0f) + mubVar.getPaddingLeft()) {
                }
                break;
            case 7:
                cw1 cw1Var = (cw1) this.b;
                TLObject tLObject = (TLObject) ((ea7) this.c).c.get(i);
                if (tLObject != null) {
                    cw1Var.M5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    cw1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                x22 x22Var = (x22) this.b;
                stb stbVar3 = (stb) this.c;
                s12 s12Var = x22Var.C2;
                l22[] l22VarArr = x22Var.F1;
                e eVar2 = x22Var.k1;
                e Q = eVar2 == null ? LaunchActivity.Q() : eVar2;
                if (Q != null && Q.getParentActivity() != null) {
                    if (view instanceof n22) {
                        Activity parentActivity = Q.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (x22Var.P2 || x22Var.Q2 || !x22Var.L()) {
                                if (!x22Var.P2 && !x22Var.Q2) {
                                    l92 l92Var = new l92(1, x22Var, stbVar3, x22Var.getContext());
                                    x22Var.U0 = l92Var;
                                    x22Var.d1(l92Var);
                                }
                                x22Var.d1(x22Var.p1);
                            }
                        } else if (intValue == 17) {
                            if (x22Var.C1 == null && (eVar2 instanceof cw1)) {
                                TLRPC.User i18 = ((cw1) eVar2).i();
                                if (x22.z0(i18)) {
                                    q52 q52Var = new q52(x22Var, x22Var.getContext(), x22Var.N2, i18, stbVar3);
                                    x22Var.C1 = q52Var;
                                    l22VarArr[11] = q52Var;
                                }
                            }
                            l22 l22Var = x22Var.C1;
                            if (l22Var != null) {
                                x22Var.d1(l22Var);
                            }
                        } else if (intValue == 3) {
                            if (x22Var.R2 || !x22Var.L()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    pl.X(x22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                x22Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (x22Var.O2 || !x22Var.L()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    pl.X(x22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                x22Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (x22Var.U2 || !x22Var.L()) {
                                if (x22Var.U2 && x22Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    pl.X(x22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    x22Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((x22Var.U2 || !x22Var.L()) && pl.J1(eVar2)) {
                                if (x22Var.U2) {
                                    if (x22Var.u1 == null) {
                                        d62 d62Var = new d62(x22Var, x22Var.getContext(), stbVar3, (x22Var.I0 || x22Var.V2) ? false : true);
                                        x22Var.u1 = d62Var;
                                        l22VarArr[5] = d62Var;
                                        b62 b62Var = x22Var.v4;
                                        if (b62Var != null) {
                                            d62Var.setDelegate(b62Var);
                                        } else {
                                            d62Var.setDelegate(new z02(x22Var, b));
                                        }
                                    }
                                    x22Var.d1(x22Var.u1);
                                } else {
                                    l92 l92Var2 = new l92(6, x22Var, stbVar3, x22Var.getContext());
                                    x22Var.U0 = l92Var2;
                                    x22Var.d1(l92Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (x22Var.S2 || !x22Var.L()) {
                                if (x22Var.S2) {
                                    x22Var.f1(true, null);
                                } else {
                                    l92 l92Var3 = new l92(9, x22Var, stbVar3, x22Var.getContext());
                                    x22Var.U0 = l92Var3;
                                    x22Var.d1(l92Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (x22Var.y1 == null) {
                                u82 u82Var = new u82(x22Var, x22Var.a, x22Var.getContext());
                                x22Var.y1 = u82Var;
                                l22VarArr[7] = u82Var;
                                u82Var.setupBlurredSearchField(x22Var.K4);
                            }
                            x22Var.d1(x22Var.y1);
                        } else {
                            byte b3 = 16;
                            if (intValue == 12) {
                                if (x22Var.T2 || !x22Var.L()) {
                                    if (x22Var.T2) {
                                        if (x22Var.t1 == null) {
                                            p82 p82Var = new p82(x22Var, x22Var.getContext(), true, stbVar3, null);
                                            x22Var.t1 = p82Var;
                                            l22VarArr[12] = p82Var;
                                            p82Var.setDelegate(new z02(x22Var, b3));
                                        }
                                        x22Var.d1(x22Var.t1);
                                    } else {
                                        l92 l92Var4 = new l92(9, x22Var, stbVar3, x22Var.getContext());
                                        x22Var.U0 = l92Var4;
                                        x22Var.d1(l92Var4);
                                    }
                                }
                            } else if (intValue == 13) {
                                if (x22Var.A1 == null) {
                                    e52 e52Var = new e52(x22Var, x22Var.getContext(), stbVar3, true);
                                    x22Var.A1 = e52Var;
                                    l22VarArr[8] = e52Var;
                                    e52Var.setDelegate(x22Var.e3);
                                }
                                x22Var.d1(x22Var.A1);
                            } else if (intValue == 14) {
                                if (x22Var.z1 == null) {
                                    e52 e52Var2 = new e52(x22Var, x22Var.getContext(), stbVar3, false);
                                    x22Var.z1 = e52Var2;
                                    l22VarArr[9] = e52Var2;
                                    e52Var2.setDelegate(x22Var.e3);
                                }
                                x22Var.d1(x22Var.z1);
                            } else if (intValue == 16) {
                                k92 k92Var = x22Var.B1;
                                if (k92Var == null) {
                                    k92Var = new k92(x22Var.N2, x22Var, stbVar3, x22Var.getContext());
                                    x22Var.B1 = k92Var;
                                    l22VarArr[10] = k92Var;
                                }
                                x22Var.d1(k92Var);
                            } else if (view.getTag() instanceof Integer) {
                                x22Var.d3.t0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, x22Var.w0(), false, 0L);
                            }
                        }
                    } else if (view instanceof m22) {
                        m22 m22Var = (m22) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = m22Var.c;
                        if (tL_attachMenuBot == null) {
                            x22Var.d3.p0(m22Var.b);
                            x22Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            w3d.a(x22Var.getContext(), new uy1((Object) x22Var, (Object) m22Var, (byte) (c == true ? 1 : 0)), null);
                        } else {
                            x22Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = pl.M(70.0f);
                    int i19 = left - M;
                    if (i19 < 0) {
                        s12Var.A0(i19, 0, null);
                        break;
                    } else {
                        int i20 = right + M;
                        if (i20 > s12Var.getMeasuredWidth()) {
                            s12Var.A0(i20 - s12Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                k42 k42Var = (k42) this.b;
                stb stbVar4 = (stb) this.c;
                e42 e42Var = k42Var.Q;
                sc9 adapter = k42Var.L.getAdapter();
                g42 g42Var = k42Var.R;
                if (adapter == g42Var) {
                    O = g42Var.E(i);
                } else {
                    int S = e42Var.S(i);
                    int Q2 = e42Var.Q(i);
                    if (Q2 >= 0 && S >= 0) {
                        O = e42Var.O(S, Q2);
                    }
                }
                if (O != null) {
                    if (k42Var.N.isEmpty()) {
                        if (O instanceof gx2) {
                            gx2 gx2Var2 = (gx2) O;
                            TLRPC.User user = gx2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = gx2Var2.i;
                                str4 = gx2Var2.j;
                            }
                            gx2Var = gx2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            gx2 gx2Var3 = new gx2();
                            String str7 = user2.first_name;
                            gx2Var3.i = str7;
                            String str8 = user2.last_name;
                            gx2Var3.j = str8;
                            gx2Var3.e.add(user2.phone);
                            gx2Var3.m = user2;
                            gx2Var = gx2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        rc8 rc8Var = new rc8(k42Var.d.k1, gx2Var, null, null, null, null, str, str2, stbVar4);
                        rc8Var.A1 = new w32(k42Var);
                        rc8Var.show();
                        break;
                    } else {
                        k42Var.d0((j42) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((hf2) this.b).j0((Context) this.c, view, i);
                break;
            case 11:
                af3 af3Var = (af3) this.b;
                e eVar3 = (e) this.c;
                eg2 eg2Var = (eg2) af3Var.c.d.get(i);
                vtb i21 = eg2Var.a.i(af3Var.r);
                zub zubVar = eg2Var.a.c;
                if (zubVar == null) {
                    str5 = null;
                } else {
                    str5 = zubVar.b;
                    if (str5 == null) {
                        str5 = zubVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    zub zubVar2 = eg2Var.a.c;
                    if (zubVar2 != null && (str6 = zubVar2.b) == null) {
                        str6 = zubVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i21 == null) {
                            TLRPC.TL_theme tL_theme = ((h14) eg2Var.a.f.get(af3Var.r)).b;
                            vtb O0 = wtb.O0(wtb.q0(tL_theme.settings.get(((h14) eg2Var.a.f.get(af3Var.r)).d)));
                            if (O0 != null) {
                                utb utbVar = (utb) O0.d0.get(tL_theme.id);
                                if (utbVar == null) {
                                    utbVar = O0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = utbVar.a;
                                O0.u(i3);
                            }
                            i21 = O0;
                        }
                        wtb.I1(i21, false, i3, view);
                        af3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = af3Var.c.d.size();
                            dg2Var = af3Var.c;
                            if (i4 < size) {
                                dg2Var.E(af3Var.h);
                                for (int i22 = 0; i22 < af3Var.a.getChildCount(); i22++) {
                                    wwb wwbVar = (wwb) af3Var.a.getChildAt(i22);
                                    if (wwbVar != view && (jcbVar = wwbVar.K) != null) {
                                        pl.r(jcbVar);
                                        wwbVar.K.run();
                                    }
                                }
                                ((wwb) view).e();
                                if (i21 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((af3Var.n == 1 || i21.o()) ? "lastDarkTheme" : "lastDayTheme", i21.k());
                                    edit.commit();
                                }
                                wtb.K1(eVar3);
                                break;
                            } else {
                                ((eg2) dg2Var.d.get(i4)).d = i4 == af3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((h14) eg2Var.a.f.get(af3Var.r)).e;
                if (i21 == null) {
                }
                wtb.I1(i21, false, i3, view);
                af3Var.h = i;
                i4 = 0;
                while (true) {
                    size = af3Var.c.d.size();
                    dg2Var = af3Var.c;
                    if (i4 < size) {
                    }
                    ((eg2) dg2Var.d.get(i4)).d = i4 == af3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((ww3) this.b).d0((Context) this.c, i);
                break;
            case 13:
                ((ng5) this.b).p0((Context) this.c, view, i);
                break;
            case 14:
                zz5 zz5Var = (zz5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                vz5 vz5Var = zz5Var.l1;
                ArrayList arrayList3 = zz5Var.o1;
                if (!zz5Var.w1 && arrayList3.get(i) != zz5Var.s1) {
                    zz5Var.s1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof wg5;
                    if (z4) {
                        ((wg5) view).c(true, true);
                    } else if (view instanceof cka) {
                        ((cka) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = vz5Var.getChildCount();
                    for (int i23 = 0; i23 < childCount; i23++) {
                        View childAt2 = vz5Var.getChildAt(i23);
                        if (childAt2 != view) {
                            if (z4) {
                                ((wg5) childAt2).c(false, true);
                            } else if (view instanceof cka) {
                                ((cka) childAt2).b(false, true);
                            }
                        }
                    }
                    if (zz5Var.r1 != 0) {
                        zz5Var.B0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                do6 do6Var = (do6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = do6Var.l0;
                if (i == do6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(do6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        ah7.s1(ygc.t0).j4(user3, false, false);
                        do6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == do6Var.y) {
                    u96 u96Var = new u96(0, do6Var.n);
                    u96Var.T = do6Var.t0;
                    do6Var.presentFragment(u96Var);
                    break;
                } else {
                    int i24 = do6Var.E;
                    if (i < i24 || i >= do6Var.F) {
                        int i25 = do6Var.I;
                        if (i < i25 || i >= do6Var.J) {
                            if (i == do6Var.O) {
                                if (!do6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(do6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = qf6.M0(2131751532, null);
                                    alertDialog$Builder2.a.U = qf6.M0(2131751533, null);
                                    alertDialog$Builder2.j(qf6.M0(2131751555, null), new rn6(do6Var));
                                    alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                                    do6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i26 = do6Var.V;
                                if (i >= i26 && i < do6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) do6Var.n0.get(i - i26);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        do6Var.getMessagesController().j4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    do6 do6Var2 = new do6(do6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    do6Var2.m0(do6Var.d, null);
                                    do6Var.presentFragment(do6Var2);
                                    break;
                                }
                            }
                        } else {
                            yw5 yw5Var = new yw5(context2, (TLRPC.TL_chatInviteExported) do6Var.k0.get(i - i25), do6Var.d, hashMap, do6Var, do6Var.n, false, do6Var.h);
                            do6Var.m0 = yw5Var;
                            yw5Var.show();
                            break;
                        }
                    } else {
                        yw5 yw5Var2 = new yw5(context2, (TLRPC.TL_chatInviteExported) do6Var.j0.get(i - i24), do6Var.d, hashMap, do6Var, do6Var.n, false, do6Var.h);
                        do6Var.m0 = yw5Var2;
                        yw5Var2.a2 = do6Var.q0;
                        yw5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((yu7) this.b).e0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).C0((Context) this.c, view, i);
                break;
            case 20:
                ta9 ta9Var = (ta9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = ta9Var.O1;
                if (view instanceof p8a) {
                    p8a p8aVar = (p8a) view;
                    if (p8aVar.getBoost().cooldown_until_date > 0) {
                        new c41(ta9Var.c, ta9Var.H0).G(R.raw.chats_infotip, 5, pl.U2(qf6.G(mo0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(p8aVar.getBoost())) {
                            arrayList4.remove(p8aVar.getBoost());
                        } else {
                            arrayList4.add(p8aVar.getBoost());
                        }
                        p8aVar.c(arrayList4.contains(p8aVar.getBoost()), true);
                        ta9Var.T0(true);
                        ta9Var.S1.a(arrayList4, chat2);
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
