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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        z57 z57Var = (z57) this.b;
        w57 w57Var = (w57) this.c;
        if (i == 0) {
            z57Var.getClass();
            return;
        }
        p57 adapter = z57Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = z57Var.getAdapter().J(i2);
            int i3 = z57Var.getAdapter().Y;
            int i4 = z57Var.getAdapter().Z;
            if (z57Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = z57Var.getAdapter().m0;
                if (chat == null && z57Var.getAdapter().H0 != null) {
                    chat = z57Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(z57Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + ne2.K(chat, false);
                } else {
                    str = "";
                }
                w57Var.z0(i3, i4, z00.k(sb, str, " "), false);
                return;
            }
            if (z57Var.getAdapter().G != null && i2 == 0) {
                w57Var.z0(i3, i4, z00.k(new StringBuilder(), z57Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof o8b) {
                    ((o8b) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                w57Var.m0(tL_document, t87.U(tL_document), z57Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = ne2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    w57Var.z0(i3, i4, jg4.y("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (mhc.p(user) != null) {
                    w57Var.z0(i3, i4, "@" + mhc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(jg4.o(mhc.k(user, false), " "));
                    spannableString.setSpan(new jec(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    w57Var.z0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                w57Var.z0(i3, i4, J + " ", false);
            } else if (J instanceof dw6) {
                String str2 = ((dw6) J).a;
                w57Var.F0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        w57Var.z0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = w57Var.Z();
                        } catch (Exception e) {
                            ve4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = dm.e(ygc.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(t87.U(e2));
                        spannableString2.setSpan(e2 != null ? new om(e2, fontMetricsInt) : new om(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        w57Var.z0(i3, i4, spannableString2, false);
                        z57Var.o(false);
                    }
                }
                w57Var.z0(i3, i4, str2, true);
                z57Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    w57Var.y(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(z57Var.getAdapter().S);
                z57Var.R = arrayList;
                PhotoViewer.r0().T1(null, z57Var.h, z57Var.a);
                PhotoViewer.r0().o1(arrayList, z57Var.getAdapter().M(i2), 3, false, z57Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        bo8 bo8Var = (bo8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = bo8Var.q1;
        xn8 xn8Var = bo8Var.i1;
        if (ol.D1(context)) {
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
                    tL_messages_getPollVotes.id = bo8Var.n1.e1();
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
                        if (S2 instanceof bw1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User i4 = ((bw1) S2).i();
                                bo8Var.h1.getChildAt(0);
                                if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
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
            hibVar.L(ProfileActivity.Q2(uh3.n(storyReaction.peer_id)));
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
            hibVar.L(new bw1(bundle));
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
        ct1 ct1Var = (ct1) this.c;
        EditText editText = l6cVar.w;
        long a = ((h6c) l6cVar.s.c.get(i)).a();
        bw1 bw1Var = ct1Var.a;
        if (bw1Var.c8()) {
            bw1Var.ya(a);
        } else {
            j7c j7cVar = bw1Var.g2;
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
                ol.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (ygc.h(z9cVar.a).p()) {
                    zg7.s1(z9cVar.a).j4.K(0L, !r4.A(0L));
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
        n17 n17Var;
        cec G;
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
        ocb ocbVar;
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
                    alertDialog$Builder.a.S = pf6.M0(2131754995, null);
                    alertDialog$Builder.a.U = pf6.M0(2131754994, null);
                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                    alertDialog$Builder.j(pf6.M0(2131751555, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                xo0 xo0Var = (xo0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = xo0Var.U1;
                if (view instanceof kmb) {
                    kmb kmbVar = (kmb) view;
                    int type = kmbVar.getType();
                    boolean z = kmbVar.e.h;
                    boolean z2 = !z;
                    kmbVar.setChecked(z2);
                    int i5 = kmb.M;
                    if (type == 0) {
                        xo0Var.o2 = z2;
                        xo0Var.a1(false, false);
                    } else if (type == 1) {
                        kmbVar.setDivider(z2);
                        xo0Var.n2 = z2;
                        xo0Var.a1(false, false);
                        hn0 hn0Var = xo0Var.X1;
                        int i6 = 0;
                        while (true) {
                            if (i6 < hn0Var.e.size()) {
                                gn0 gn0Var = (gn0) hn0Var.e.get(i6);
                                if (gn0Var.a == 15) {
                                    byte b2 = gn0Var.l;
                                    int i7 = kmb.M;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            hn0Var.s(i8);
                                        } else {
                                            hn0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        xo0Var.X1.G();
                        boolean z3 = xo0Var.n2;
                        oo0 oo0Var = xo0Var.p2;
                        if (z3) {
                            ol.r(oo0Var);
                        } else {
                            ol.e3(oo0Var, 250L);
                        }
                    }
                }
                if (view instanceof fg0) {
                    if (view instanceof mo0) {
                        int selectedType = ((mo0) view).getSelectedType();
                        int i9 = mo0.w;
                        if (selectedType == 2) {
                            if (xo0Var.Y1 == selectedType) {
                                n17 n17Var2 = xo0Var.i2;
                                if (n17Var2 != null) {
                                    ((e8a) n17Var2.b).X0(1, arrayList);
                                    ((ao0) n17Var2.c).h1.D(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                n17 n17Var3 = xo0Var.i2;
                                if (n17Var3 != null) {
                                    ((e8a) n17Var3.b).X0(1, arrayList);
                                    ((ao0) n17Var3.c).h1.D(1);
                                }
                            } else {
                                xo0Var.Z1 = selectedType;
                                xo0Var.a1(true, true);
                                xo0Var.Z0(true);
                                xo0Var.R0();
                            }
                        }
                        xo0Var.Y1 = selectedType;
                        xo0Var.a1(true, true);
                        xo0Var.Z0(true);
                        xo0Var.R0();
                    } else {
                        fg0 fg0Var = (fg0) view;
                        mc9 mc9Var = xo0Var.j1;
                        if (fg0Var.b()) {
                            for (int i10 = 0; i10 < mc9Var.getChildCount(); i10++) {
                                View childAt = mc9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(fg0Var)) {
                                    ((fg0) childAt).c(childAt == fg0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof j38) {
                    int selectedType2 = ((j38) view).getSelectedType();
                    if (xo0Var.a2 == selectedType2 && (n17Var = xo0Var.i2) != null) {
                        ((e8a) n17Var.b).X0(3, xo0Var.V1);
                        ((ao0) n17Var.c).h1.D(1);
                    }
                    xo0Var.a2 = selectedType2;
                    xo0Var.a1(false, false);
                    break;
                } else if (view instanceof eu3) {
                    xo0Var.c2 = ((TLRPC.TL_premiumGiftCodeOption) ((eu3) view).getGifCode()).months;
                    xo0Var.a1(false, false);
                    xo0Var.X1.G();
                    break;
                } else if (view instanceof db3) {
                    Context context = eVar.getContext();
                    long j = xo0Var.d2;
                    po0 po0Var = new po0(xo0Var);
                    stb stbVar2 = xo0Var.H0;
                    nj njVar = new nj(stbVar2);
                    int i11 = njVar.b;
                    sfd sfdVar = new sfd(context, stbVar2);
                    ((ky0) sfdVar.a).u0 = false;
                    fv7 fv7Var = new fv7(context, stbVar2);
                    int i12 = njVar.a;
                    fv7Var.setTextColor(i12);
                    fv7Var.setTextOffset(ol.M(10.0f));
                    fv7Var.setItemCount(5);
                    tn0 tn0Var = new tn0(context, stbVar2);
                    tn0Var.setWrapSelectorWheel(true);
                    tn0Var.setAllItemsCount(24);
                    tn0Var.setItemCount(5);
                    tn0Var.setTextColor(i12);
                    tn0Var.setTextOffset(-ol.M(10.0f));
                    tn0Var.setTag("HOUR");
                    un0 un0Var = new un0(context, stbVar2);
                    un0Var.setWrapSelectorWheel(true);
                    un0Var.setAllItemsCount(60);
                    un0Var.setItemCount(5);
                    un0Var.setTextColor(i12);
                    un0Var.setTextOffset(-ol.M(34.0f));
                    ri riVar = new ri(context, njVar, fv7Var, tn0Var, un0Var);
                    riVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    riVar.addView(frameLayout, tye.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(pf6.M0(2131753272, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    wt2.t(textView, 1, 20.0f);
                    frameLayout.addView(textView, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new p8((byte) 17));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    riVar.addView(linearLayout, tye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    xb xbVar = new xb(context, (byte) 12);
                    long f = zg7.s1(ygc.t0).l4.H0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(fv7Var, tye.l(0.5f, 0, es7.s4));
                    fv7Var.setMinValue(0);
                    fv7Var.setMaxValue(i14 - 1);
                    fv7Var.setWrapSelectorWheel(false);
                    fv7Var.setTag("DAY");
                    fv7Var.setFormatter(new mn0(currentTimeMillis, calendar, i13, (byte) 0));
                    nn0 nn0Var = new nn0(riVar, tn0Var, un0Var, i15, i16, fv7Var);
                    fv7Var.setOnValueChangedListener(nn0Var);
                    tn0Var.setMinValue(0);
                    tn0Var.setMaxValue(23);
                    linearLayout.addView(tn0Var, tye.l(0.2f, 0, es7.s4));
                    tn0Var.setFormatter(new v00((byte) 29));
                    tn0Var.setOnValueChangedListener(nn0Var);
                    un0Var.setMinValue(0);
                    un0Var.setMaxValue(11);
                    un0Var.setValue(0);
                    un0Var.setFormatter(new on0((byte) 0));
                    linearLayout.addView(un0Var, tye.l(0.3f, 0, es7.s4));
                    un0Var.setOnValueChangedListener(nn0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        un0Var.setValue(calendar.get(12) / 5);
                        tn0Var.setValue(calendar.get(11));
                        fv7Var.setValue(timeInMillis);
                        fv7Var.getValue();
                        nn0Var.e(fv7Var, fv7Var.getValue());
                        tn0Var.getValue();
                        nn0Var.e(tn0Var, tn0Var.getValue());
                    }
                    xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(njVar.g);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(ol.o());
                    xbVar.setBackground(otb.e(njVar.h, 8.0f));
                    xbVar.setText(pf6.M0(2131753528, "BoostingConfirm"));
                    riVar.addView(xbVar, tye.t(-1, 48, 83, 16, 15, 16, 16));
                    xbVar.setOnClickListener(new eg(calendar, fv7Var, tn0Var, un0Var, po0Var, sfdVar));
                    ky0 ky0Var = (ky0) sfdVar.a;
                    ky0Var.N = riVar;
                    ky0Var.show();
                    ky0Var.o0(i11);
                    ky0Var.H(i11);
                    ol.m3(ky0Var, lo2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof oa) {
                    n17 n17Var4 = xo0Var.i2;
                    if (n17Var4 != null) {
                        ((e8a) n17Var4.b).X0(2, xo0Var.T1);
                        ((ao0) n17Var4.c).h1.D(1);
                        break;
                    }
                } else if (view instanceof u0b) {
                    TL_stars.TL_starsGiveawayOption option = ((u0b) view).getOption();
                    if (option != null) {
                        xo0Var.g2 = option.stars;
                        xo0Var.a1(true, true);
                        xo0Var.Z0(true);
                        xo0Var.R0();
                        break;
                    }
                } else if (view instanceof p4b) {
                    xo0Var.b2 = true;
                    xo0Var.a1(true, true);
                    break;
                }
                break;
            case 2:
                ((ip0) this.b).E0((Context) this.c, view, i);
                break;
            case 3:
                gs0 gs0Var = (gs0) this.b;
                jg2 jg2Var = (jg2) this.c;
                lfc lfcVar = gs0Var.Q1;
                if (lfcVar != null && (G = lfcVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof sac) {
                        jg2Var.a(((sac) obj).a);
                        gs0Var.dismiss();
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
                nub nubVar = oi1Var.b;
                qg7 qg7Var = zg7.s1(i17).F3;
                if (qg7Var != null) {
                    ArrayList arrayList2 = qg7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((pg7) arrayList2.get(i)).c;
                        xi1Var.f = i2;
                        xi1Var.e1(true);
                        xi1Var.h1(true);
                        xi1Var.i1();
                        if (view.getLeft() >= ol.M(24.0f) + nubVar.getPaddingLeft()) {
                            nubVar.A0(-((ol.M(48.0f) + nubVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (nubVar.getMeasuredWidth() - nubVar.getPaddingRight()) - ol.M(24.0f)) {
                            nubVar.A0(dn9.f(48.0f, nubVar.getMeasuredWidth() - nubVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                xi1Var.f = i2;
                xi1Var.e1(true);
                xi1Var.h1(true);
                xi1Var.i1();
                if (view.getLeft() >= ol.M(24.0f) + nubVar.getPaddingLeft()) {
                }
                break;
            case 7:
                bw1 bw1Var = (bw1) this.b;
                TLObject tLObject = (TLObject) ((da7) this.c).c.get(i);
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
                stb stbVar3 = (stb) this.c;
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
                                    k92 k92Var = new k92(1, w22Var, stbVar3, w22Var.getContext());
                                    w22Var.U0 = k92Var;
                                    w22Var.d1(k92Var);
                                }
                                w22Var.d1(w22Var.p1);
                            }
                        } else if (intValue == 17) {
                            if (w22Var.C1 == null && (eVar2 instanceof bw1)) {
                                TLRPC.User i18 = ((bw1) eVar2).i();
                                if (w22.z0(i18)) {
                                    p52 p52Var = new p52(w22Var, w22Var.getContext(), w22Var.N2, i18, stbVar3);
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
                                    ol.X(w22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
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
                                    ol.X(w22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                w22Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (w22Var.U2 || !w22Var.L()) {
                                if (w22Var.U2 && w22Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    ol.X(w22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    w22Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((w22Var.U2 || !w22Var.L()) && ol.I1(eVar2)) {
                                if (w22Var.U2) {
                                    if (w22Var.u1 == null) {
                                        c62 c62Var = new c62(w22Var, w22Var.getContext(), stbVar3, (w22Var.I0 || w22Var.V2) ? false : true);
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
                                    k92 k92Var2 = new k92(6, w22Var, stbVar3, w22Var.getContext());
                                    w22Var.U0 = k92Var2;
                                    w22Var.d1(k92Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (w22Var.S2 || !w22Var.L()) {
                                if (w22Var.S2) {
                                    w22Var.f1(true, null);
                                } else {
                                    k92 k92Var3 = new k92(9, w22Var, stbVar3, w22Var.getContext());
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
                                            o82 o82Var = new o82(w22Var, w22Var.getContext(), true, stbVar3, null);
                                            w22Var.t1 = o82Var;
                                            k22VarArr[12] = o82Var;
                                            o82Var.setDelegate(new y02(w22Var, b3));
                                        }
                                        w22Var.d1(w22Var.t1);
                                    } else {
                                        k92 k92Var4 = new k92(9, w22Var, stbVar3, w22Var.getContext());
                                        w22Var.U0 = k92Var4;
                                        w22Var.d1(k92Var4);
                                    }
                                }
                            } else if (intValue == 13) {
                                if (w22Var.A1 == null) {
                                    d52 d52Var = new d52(w22Var, w22Var.getContext(), stbVar3, true);
                                    w22Var.A1 = d52Var;
                                    k22VarArr[8] = d52Var;
                                    d52Var.setDelegate(w22Var.e3);
                                }
                                w22Var.d1(w22Var.A1);
                            } else if (intValue == 14) {
                                if (w22Var.z1 == null) {
                                    d52 d52Var2 = new d52(w22Var, w22Var.getContext(), stbVar3, false);
                                    w22Var.z1 = d52Var2;
                                    k22VarArr[9] = d52Var2;
                                    d52Var2.setDelegate(w22Var.e3);
                                }
                                w22Var.d1(w22Var.z1);
                            } else if (intValue == 16) {
                                j92 j92Var = w22Var.B1;
                                if (j92Var == null) {
                                    j92Var = new j92(w22Var.N2, w22Var, stbVar3, w22Var.getContext());
                                    w22Var.B1 = j92Var;
                                    k22VarArr[10] = j92Var;
                                }
                                w22Var.d1(j92Var);
                            } else if (view.getTag() instanceof Integer) {
                                w22Var.d3.t0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, w22Var.w0(), false, 0L);
                            }
                        }
                    } else if (view instanceof l22) {
                        l22 l22Var = (l22) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = l22Var.c;
                        if (tL_attachMenuBot == null) {
                            w22Var.d3.p0(l22Var.b);
                            w22Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            w3d.a(w22Var.getContext(), new ty1((Object) w22Var, (Object) l22Var, (byte) (c == true ? 1 : 0)), null);
                        } else {
                            w22Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = ol.M(70.0f);
                    int i19 = left - M;
                    if (i19 < 0) {
                        r12Var.A0(i19, 0, null);
                        break;
                    } else {
                        int i20 = right + M;
                        if (i20 > r12Var.getMeasuredWidth()) {
                            r12Var.A0(i20 - r12Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                j42 j42Var = (j42) this.b;
                stb stbVar4 = (stb) this.c;
                d42 d42Var = j42Var.Q;
                sc9 adapter = j42Var.L.getAdapter();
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
                        rc8 rc8Var = new rc8(j42Var.d.k1, fx2Var, null, null, null, null, str, str2, stbVar4);
                        rc8Var.A1 = new v32(j42Var);
                        rc8Var.show();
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
                wtb i21 = dg2Var.a.i(ze3Var.r);
                avb avbVar = dg2Var.a.c;
                if (avbVar == null) {
                    str5 = null;
                } else {
                    str5 = avbVar.b;
                    if (str5 == null) {
                        str5 = avbVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    avb avbVar2 = dg2Var.a.c;
                    if (avbVar2 != null && (str6 = avbVar2.b) == null) {
                        str6 = avbVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i21 == null) {
                            TLRPC.TL_theme tL_theme = ((g14) dg2Var.a.f.get(ze3Var.r)).b;
                            wtb O0 = xtb.O0(xtb.q0(tL_theme.settings.get(((g14) dg2Var.a.f.get(ze3Var.r)).d)));
                            if (O0 != null) {
                                vtb vtbVar = (vtb) O0.d0.get(tL_theme.id);
                                if (vtbVar == null) {
                                    vtbVar = O0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = vtbVar.a;
                                O0.u(i3);
                            }
                            i21 = O0;
                        }
                        xtb.I1(i21, false, i3, view);
                        ze3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = ze3Var.c.d.size();
                            cg2Var = ze3Var.c;
                            if (i4 < size) {
                                cg2Var.E(ze3Var.h);
                                for (int i22 = 0; i22 < ze3Var.a.getChildCount(); i22++) {
                                    xwb xwbVar = (xwb) ze3Var.a.getChildAt(i22);
                                    if (xwbVar != view && (ocbVar = xwbVar.K) != null) {
                                        ol.r(ocbVar);
                                        xwbVar.K.run();
                                    }
                                }
                                ((xwb) view).e();
                                if (i21 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((ze3Var.n == 1 || i21.o()) ? "lastDarkTheme" : "lastDayTheme", i21.k());
                                    edit.commit();
                                }
                                xtb.K1(eVar3);
                                break;
                            } else {
                                ((dg2) cg2Var.d.get(i4)).d = i4 == ze3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((g14) dg2Var.a.f.get(ze3Var.r)).e;
                if (i21 == null) {
                }
                xtb.I1(i21, false, i3, view);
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
                ((vw3) this.b).d0((Context) this.c, i);
                break;
            case 13:
                ((mg5) this.b).p0((Context) this.c, view, i);
                break;
            case 14:
                yz5 yz5Var = (yz5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                uz5 uz5Var = yz5Var.l1;
                ArrayList arrayList3 = yz5Var.o1;
                if (!yz5Var.w1 && arrayList3.get(i) != yz5Var.s1) {
                    yz5Var.s1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof vg5;
                    if (z4) {
                        ((vg5) view).c(true, true);
                    } else if (view instanceof cka) {
                        ((cka) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = uz5Var.getChildCount();
                    for (int i23 = 0; i23 < childCount; i23++) {
                        View childAt2 = uz5Var.getChildAt(i23);
                        if (childAt2 != view) {
                            if (z4) {
                                ((vg5) childAt2).c(false, true);
                            } else if (view instanceof cka) {
                                ((cka) childAt2).b(false, true);
                            }
                        }
                    }
                    if (yz5Var.r1 != 0) {
                        yz5Var.B0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                co6 co6Var = (co6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = co6Var.l0;
                if (i == co6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(co6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        zg7.s1(ygc.t0).h4(user3, false, false);
                        co6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == co6Var.y) {
                    t96 t96Var = new t96(0, co6Var.n);
                    t96Var.T = co6Var.t0;
                    co6Var.presentFragment(t96Var);
                    break;
                } else {
                    int i24 = co6Var.E;
                    if (i < i24 || i >= co6Var.F) {
                        int i25 = co6Var.I;
                        if (i < i25 || i >= co6Var.J) {
                            if (i == co6Var.O) {
                                if (!co6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(co6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = pf6.M0(2131751532, null);
                                    alertDialog$Builder2.a.U = pf6.M0(2131751533, null);
                                    alertDialog$Builder2.j(pf6.M0(2131751555, null), new qn6(co6Var));
                                    alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                                    co6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i26 = co6Var.V;
                                if (i >= i26 && i < co6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) co6Var.n0.get(i - i26);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        co6Var.getMessagesController().h4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    co6 co6Var2 = new co6(co6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    co6Var2.m0(co6Var.d, null);
                                    co6Var.presentFragment(co6Var2);
                                    break;
                                }
                            }
                        } else {
                            xw5 xw5Var = new xw5(context2, (TLRPC.TL_chatInviteExported) co6Var.k0.get(i - i25), co6Var.d, hashMap, co6Var, co6Var.n, false, co6Var.h);
                            co6Var.m0 = xw5Var;
                            xw5Var.show();
                            break;
                        }
                    } else {
                        xw5 xw5Var2 = new xw5(context2, (TLRPC.TL_chatInviteExported) co6Var.j0.get(i - i24), co6Var.d, hashMap, co6Var, co6Var.n, false, co6Var.h);
                        co6Var.m0 = xw5Var2;
                        xw5Var2.a2 = co6Var.q0;
                        xw5Var2.show();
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
                sa9 sa9Var = (sa9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = sa9Var.O1;
                if (view instanceof p8a) {
                    p8a p8aVar = (p8a) view;
                    if (p8aVar.getBoost().cooldown_until_date > 0) {
                        new b41(sa9Var.c, sa9Var.H0).G(R.raw.chats_infotip, 5, ol.T2(pf6.G(lo0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(p8aVar.getBoost())) {
                            arrayList4.remove(p8aVar.getBoost());
                        } else {
                            arrayList4.add(p8aVar.getBoost());
                        }
                        p8aVar.c(arrayList4.contains(p8aVar.getBoost()), true);
                        sa9Var.T0(true);
                        sa9Var.S1.a(arrayList4, chat2);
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
