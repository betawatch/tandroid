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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements zb9 {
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
        y57 y57Var = (y57) this.b;
        v57 v57Var = (v57) this.c;
        if (i == 0) {
            y57Var.getClass();
            return;
        }
        o57 adapter = y57Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = y57Var.getAdapter().J(i2);
            int i3 = y57Var.getAdapter().Y;
            int i4 = y57Var.getAdapter().Z;
            if (y57Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = y57Var.getAdapter().m0;
                if (chat == null && y57Var.getAdapter().H0 != null) {
                    chat = y57Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(y57Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + ne2.K(chat, false);
                } else {
                    str = "";
                }
                v57Var.z0(i3, i4, z00.k(sb, str, " "), false);
                return;
            }
            if (y57Var.getAdapter().G != null && i2 == 0) {
                v57Var.z0(i3, i4, z00.k(new StringBuilder(), y57Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof n8b) {
                    ((n8b) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                v57Var.m0(tL_document, s87.U(tL_document), y57Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = ne2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    v57Var.z0(i3, i4, ig4.y("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (lhc.p(user) != null) {
                    v57Var.z0(i3, i4, "@" + lhc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(ig4.o(lhc.k(user, false), " "));
                    spannableString.setSpan(new iec(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    v57Var.z0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                v57Var.z0(i3, i4, J + " ", false);
            } else if (J instanceof cw6) {
                String str2 = ((cw6) J).a;
                v57Var.F0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        v57Var.z0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = v57Var.Z();
                        } catch (Exception e) {
                            ue4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = dm.e(xgc.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(s87.U(e2));
                        spannableString2.setSpan(e2 != null ? new om(e2, fontMetricsInt) : new om(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        v57Var.z0(i3, i4, spannableString2, false);
                        y57Var.o(false);
                    }
                }
                v57Var.z0(i3, i4, str2, true);
                y57Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    v57Var.y(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(y57Var.getAdapter().S);
                y57Var.R = arrayList;
                PhotoViewer.r0().T1(null, y57Var.h, y57Var.a);
                PhotoViewer.r0().o1(arrayList, y57Var.getAdapter().M(i2), 3, false, y57Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        ao8 ao8Var = (ao8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = ao8Var.q1;
        wn8 wn8Var = ao8Var.i1;
        if (ol.D1(context)) {
            ArrayList arrayList = ao8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof pqb) {
                    int S = wn8Var.S(i) - 1;
                    int Q = wn8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    zn8 zn8Var = (zn8) ao8Var.s1.get(S);
                    if (Q != zn8Var.b() || hashSet.contains(zn8Var)) {
                        return;
                    }
                    if (zn8Var.e && zn8Var.f < zn8Var.b.size()) {
                        int min = Math.min(zn8Var.f + 50, zn8Var.b.size());
                        zn8Var.f = min;
                        if (min == zn8Var.b.size()) {
                            zn8Var.e = false;
                        }
                        ao8Var.y0(null);
                        wn8Var.X(true);
                        return;
                    }
                    hashSet.add(zn8Var);
                    TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                    tL_messages_getPollVotes.peer = ao8Var.p1;
                    tL_messages_getPollVotes.id = ao8Var.n1.e1();
                    tL_messages_getPollVotes.limit = 50;
                    int i3 = tL_messages_getPollVotes.flags;
                    tL_messages_getPollVotes.option = zn8Var.d;
                    tL_messages_getPollVotes.flags = i3 | 3;
                    tL_messages_getPollVotes.offset = zn8Var.c;
                    ConnectionsManager.getInstance(ao8Var.a).sendRequest(tL_messages_getPollVotes, new qp7(ao8Var, zn8Var, (byte) 8));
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
                    ao8Var.dismiss();
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (S2 instanceof bw1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User i4 = ((bw1) S2).i();
                                ao8Var.h1.getChildAt(0);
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
        j9a j9aVar = (j9a) this.b;
        gib gibVar = (gib) this.c;
        e eVar = gibVar.f;
        f9a f9aVar = j9aVar.x;
        s8a s8aVar = j9aVar.r;
        if (i < 0 || i >= f9aVar.c.size()) {
            return;
        }
        c9a c9aVar = (c9a) f9aVar.c.get(i);
        TL_stories.StoryView storyView = c9aVar.b;
        TL_stories.StoryReaction storyReaction = c9aVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            gibVar.L(ProfileActivity.Q2(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(j9aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) c9aVar.b).story, ecb.a(s8aVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            gibVar.L(ProfileActivity.Q2(uh3.n(storyReaction.peer_id)));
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
            gibVar.L(new bw1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        i9a i9aVar = j9aVar.F;
        int i2 = 0;
        int i3 = -1;
        if (i9aVar != null) {
            int size = i9aVar.i.size();
            while (i2 < j9aVar.F.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) j9aVar.F.i.get(i2);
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
            j9aVar.H = null;
            eVar.createOverlayStoryViewer().J(j9aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, ecb.a(s8aVar));
            return;
        }
        j9aVar.H = new rbb(j9aVar.w, arrayList);
        j9aVar.I = i2;
        i9a i9aVar2 = j9aVar.F;
        gib createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = j9aVar.getContext();
        rbb rbbVar = j9aVar.H;
        ecb a = ecb.a(s8aVar);
        a.e = new ik9(i9aVar2, (byte) 26);
        createOverlayStoryViewer.G(context, i3, rbbVar, a);
    }

    private final void e(int i, View view) {
        k6c k6cVar = (k6c) this.b;
        ct1 ct1Var = (ct1) this.c;
        EditText editText = k6cVar.w;
        long a = ((g6c) k6cVar.s.c.get(i)).a();
        bw1 bw1Var = ct1Var.a;
        if (bw1Var.c8()) {
            bw1Var.ya(a);
        } else {
            i7c i7cVar = bw1Var.g2;
            if (i7cVar != null) {
                i7cVar.k(a, false);
            }
        }
        boolean h = k6cVar.h();
        k6cVar.V = 0L;
        k6cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            k6cVar.l(false);
            k6cVar.n();
        }
        editText.clearFocus();
        k6cVar.d();
    }

    private final void f(int i, View view) {
        y9c y9cVar = (y9c) this.b;
        rtb rtbVar = (rtb) this.c;
        bec G = y9cVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = y9cVar.T1;
                if (charSequence == null || y9cVar.S1) {
                    return;
                }
                ol.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (xgc.h(y9cVar.a).p()) {
                    yg7.s1(y9cVar.a).j4.K(0L, !r4.A(0L));
                    y9cVar.dismiss();
                } else if (LaunchActivity.S() != null) {
                    new cq8(13, rtbVar, y9cVar.getContext()).show();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x033e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x07ee  */
    @Override // zb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        m17 m17Var;
        bec G;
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
        ncb ncbVar;
        byte b = 15;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                rtb rtbVar = (rtb) this.c;
                bec G2 = s0Var.e2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, s0Var.getContext());
                    alertDialog$Builder.a.S = of6.M0(2131754995, null);
                    alertDialog$Builder.a.U = of6.M0(2131754994, null);
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    alertDialog$Builder.j(of6.M0(2131751555, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                xo0 xo0Var = (xo0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = xo0Var.U1;
                if (view instanceof jmb) {
                    jmb jmbVar = (jmb) view;
                    int type = jmbVar.getType();
                    boolean z = jmbVar.e.h;
                    boolean z2 = !z;
                    jmbVar.setChecked(z2);
                    int i5 = jmb.M;
                    if (type == 0) {
                        xo0Var.o2 = z2;
                        xo0Var.a1(false, false);
                    } else if (type == 1) {
                        jmbVar.setDivider(z2);
                        xo0Var.n2 = z2;
                        xo0Var.a1(false, false);
                        hn0 hn0Var = xo0Var.X1;
                        int i6 = 0;
                        while (true) {
                            if (i6 < hn0Var.e.size()) {
                                gn0 gn0Var = (gn0) hn0Var.e.get(i6);
                                if (gn0Var.a == 15) {
                                    byte b2 = gn0Var.l;
                                    int i7 = jmb.M;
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
                                m17 m17Var2 = xo0Var.i2;
                                if (m17Var2 != null) {
                                    ((d8a) m17Var2.b).X0(1, arrayList);
                                    ((ao0) m17Var2.c).h1.D(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                m17 m17Var3 = xo0Var.i2;
                                if (m17Var3 != null) {
                                    ((d8a) m17Var3.b).X0(1, arrayList);
                                    ((ao0) m17Var3.c).h1.D(1);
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
                        lc9 lc9Var = xo0Var.j1;
                        if (fg0Var.b()) {
                            for (int i10 = 0; i10 < lc9Var.getChildCount(); i10++) {
                                View childAt = lc9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(fg0Var)) {
                                    ((fg0) childAt).c(childAt == fg0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof i38) {
                    int selectedType2 = ((i38) view).getSelectedType();
                    if (xo0Var.a2 == selectedType2 && (m17Var = xo0Var.i2) != null) {
                        ((d8a) m17Var.b).X0(3, xo0Var.V1);
                        ((ao0) m17Var.c).h1.D(1);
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
                    rtb rtbVar2 = xo0Var.H0;
                    nj njVar = new nj(rtbVar2);
                    int i11 = njVar.b;
                    rfd rfdVar = new rfd(context, rtbVar2);
                    ((ky0) rfdVar.a).u0 = false;
                    ev7 ev7Var = new ev7(context, rtbVar2);
                    int i12 = njVar.a;
                    ev7Var.setTextColor(i12);
                    ev7Var.setTextOffset(ol.M(10.0f));
                    ev7Var.setItemCount(5);
                    tn0 tn0Var = new tn0(context, rtbVar2);
                    tn0Var.setWrapSelectorWheel(true);
                    tn0Var.setAllItemsCount(24);
                    tn0Var.setItemCount(5);
                    tn0Var.setTextColor(i12);
                    tn0Var.setTextOffset(-ol.M(10.0f));
                    tn0Var.setTag("HOUR");
                    un0 un0Var = new un0(context, rtbVar2);
                    un0Var.setWrapSelectorWheel(true);
                    un0Var.setAllItemsCount(60);
                    un0Var.setItemCount(5);
                    un0Var.setTextColor(i12);
                    un0Var.setTextOffset(-ol.M(34.0f));
                    ri riVar = new ri(context, njVar, ev7Var, tn0Var, un0Var);
                    riVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    riVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(of6.M0(2131753272, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    wt2.t(textView, 1, 20.0f);
                    frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new p8((byte) 17));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    riVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    xb xbVar = new xb(context, (byte) 12);
                    long f = yg7.s1(xgc.t0).l4.I0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(ev7Var, sye.l(0.5f, 0, ds7.s4));
                    ev7Var.setMinValue(0);
                    ev7Var.setMaxValue(i14 - 1);
                    ev7Var.setWrapSelectorWheel(false);
                    ev7Var.setTag("DAY");
                    ev7Var.setFormatter(new mn0(currentTimeMillis, calendar, i13, (byte) 0));
                    nn0 nn0Var = new nn0(riVar, tn0Var, un0Var, i15, i16, ev7Var);
                    ev7Var.setOnValueChangedListener(nn0Var);
                    tn0Var.setMinValue(0);
                    tn0Var.setMaxValue(23);
                    linearLayout.addView(tn0Var, sye.l(0.2f, 0, ds7.s4));
                    tn0Var.setFormatter(new v00((byte) 29));
                    tn0Var.setOnValueChangedListener(nn0Var);
                    un0Var.setMinValue(0);
                    un0Var.setMaxValue(11);
                    un0Var.setValue(0);
                    un0Var.setFormatter(new on0((byte) 0));
                    linearLayout.addView(un0Var, sye.l(0.3f, 0, ds7.s4));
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
                        ev7Var.setValue(timeInMillis);
                        ev7Var.getValue();
                        nn0Var.e(ev7Var, ev7Var.getValue());
                        tn0Var.getValue();
                        nn0Var.e(tn0Var, tn0Var.getValue());
                    }
                    xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(njVar.g);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(ol.o());
                    xbVar.setBackground(ntb.e(njVar.h, 8.0f));
                    xbVar.setText(of6.M0(2131753528, "BoostingConfirm"));
                    riVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
                    xbVar.setOnClickListener(new eg(calendar, ev7Var, tn0Var, un0Var, po0Var, rfdVar));
                    ky0 ky0Var = (ky0) rfdVar.a;
                    ky0Var.N = riVar;
                    ky0Var.show();
                    ky0Var.o0(i11);
                    ky0Var.H(i11);
                    ol.m3(ky0Var, lo2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof oa) {
                    m17 m17Var4 = xo0Var.i2;
                    if (m17Var4 != null) {
                        ((d8a) m17Var4.b).X0(2, xo0Var.T1);
                        ((ao0) m17Var4.c).h1.D(1);
                        break;
                    }
                } else if (view instanceof t0b) {
                    TL_stars.TL_starsGiveawayOption option = ((t0b) view).getOption();
                    if (option != null) {
                        xo0Var.g2 = option.stars;
                        xo0Var.a1(true, true);
                        xo0Var.Z0(true);
                        xo0Var.R0();
                        break;
                    }
                } else if (view instanceof o4b) {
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
                kfc kfcVar = gs0Var.Q1;
                if (kfcVar != null && (G = kfcVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof rac) {
                        jg2Var.a(((rac) obj).a);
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
                mub mubVar = oi1Var.b;
                pg7 pg7Var = yg7.s1(i17).F3;
                if (pg7Var != null) {
                    ArrayList arrayList2 = pg7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((og7) arrayList2.get(i)).c;
                        xi1Var.f = i2;
                        xi1Var.e1(true);
                        xi1Var.h1(true);
                        xi1Var.i1();
                        if (view.getLeft() >= ol.M(24.0f) + mubVar.getPaddingLeft()) {
                            mubVar.A0(-((ol.M(48.0f) + mubVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (mubVar.getMeasuredWidth() - mubVar.getPaddingRight()) - ol.M(24.0f)) {
                            mubVar.A0(cn9.f(48.0f, mubVar.getMeasuredWidth() - mubVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                xi1Var.f = i2;
                xi1Var.e1(true);
                xi1Var.h1(true);
                xi1Var.i1();
                if (view.getLeft() >= ol.M(24.0f) + mubVar.getPaddingLeft()) {
                }
                break;
            case 7:
                bw1 bw1Var = (bw1) this.b;
                TLObject tLObject = (TLObject) ((ca7) this.c).c.get(i);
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
                rtb rtbVar3 = (rtb) this.c;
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
                                    k92 k92Var = new k92(1, w22Var, rtbVar3, w22Var.getContext());
                                    w22Var.U0 = k92Var;
                                    w22Var.d1(k92Var);
                                }
                                w22Var.d1(w22Var.p1);
                            }
                        } else if (intValue == 17) {
                            if (w22Var.C1 == null && (eVar2 instanceof bw1)) {
                                TLRPC.User i18 = ((bw1) eVar2).i();
                                if (w22.z0(i18)) {
                                    p52 p52Var = new p52(w22Var, w22Var.getContext(), w22Var.N2, i18, rtbVar3);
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
                                        c62 c62Var = new c62(w22Var, w22Var.getContext(), rtbVar3, (w22Var.I0 || w22Var.V2) ? false : true);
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
                                    k92 k92Var2 = new k92(6, w22Var, rtbVar3, w22Var.getContext());
                                    w22Var.U0 = k92Var2;
                                    w22Var.d1(k92Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (w22Var.S2 || !w22Var.L()) {
                                if (w22Var.S2) {
                                    w22Var.f1(true, null);
                                } else {
                                    k92 k92Var3 = new k92(9, w22Var, rtbVar3, w22Var.getContext());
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
                                            o82 o82Var = new o82(w22Var, w22Var.getContext(), true, rtbVar3, null);
                                            w22Var.t1 = o82Var;
                                            k22VarArr[12] = o82Var;
                                            o82Var.setDelegate(new y02(w22Var, b3));
                                        }
                                        w22Var.d1(w22Var.t1);
                                    } else {
                                        k92 k92Var4 = new k92(9, w22Var, rtbVar3, w22Var.getContext());
                                        w22Var.U0 = k92Var4;
                                        w22Var.d1(k92Var4);
                                    }
                                }
                            } else if (intValue == 13) {
                                if (w22Var.A1 == null) {
                                    d52 d52Var = new d52(w22Var, w22Var.getContext(), rtbVar3, true);
                                    w22Var.A1 = d52Var;
                                    k22VarArr[8] = d52Var;
                                    d52Var.setDelegate(w22Var.e3);
                                }
                                w22Var.d1(w22Var.A1);
                            } else if (intValue == 14) {
                                if (w22Var.z1 == null) {
                                    d52 d52Var2 = new d52(w22Var, w22Var.getContext(), rtbVar3, false);
                                    w22Var.z1 = d52Var2;
                                    k22VarArr[9] = d52Var2;
                                    d52Var2.setDelegate(w22Var.e3);
                                }
                                w22Var.d1(w22Var.z1);
                            } else if (intValue == 16) {
                                j92 j92Var = w22Var.B1;
                                if (j92Var == null) {
                                    j92Var = new j92(w22Var.N2, w22Var, rtbVar3, w22Var.getContext());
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
                            v3d.a(w22Var.getContext(), new ty1((Object) w22Var, (Object) l22Var, (byte) (c == true ? 1 : 0)), null);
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
                rtb rtbVar4 = (rtb) this.c;
                d42 d42Var = j42Var.Q;
                rc9 adapter = j42Var.L.getAdapter();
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
                        qc8 qc8Var = new qc8(j42Var.d.k1, fx2Var, null, null, null, null, str, str2, rtbVar4);
                        qc8Var.A1 = new v32(j42Var);
                        qc8Var.show();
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
                vtb i21 = dg2Var.a.i(ze3Var.r);
                zub zubVar = dg2Var.a.c;
                if (zubVar == null) {
                    str5 = null;
                } else {
                    str5 = zubVar.b;
                    if (str5 == null) {
                        str5 = zubVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    zub zubVar2 = dg2Var.a.c;
                    if (zubVar2 != null && (str6 = zubVar2.b) == null) {
                        str6 = zubVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i21 == null) {
                            TLRPC.TL_theme tL_theme = ((g14) dg2Var.a.f.get(ze3Var.r)).b;
                            vtb O0 = wtb.O0(wtb.q0(tL_theme.settings.get(((g14) dg2Var.a.f.get(ze3Var.r)).d)));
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
                        ze3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = ze3Var.c.d.size();
                            cg2Var = ze3Var.c;
                            if (i4 < size) {
                                cg2Var.E(ze3Var.h);
                                for (int i22 = 0; i22 < ze3Var.a.getChildCount(); i22++) {
                                    wwb wwbVar = (wwb) ze3Var.a.getChildAt(i22);
                                    if (wwbVar != view && (ncbVar = wwbVar.K) != null) {
                                        ol.r(ncbVar);
                                        wwbVar.K.run();
                                    }
                                }
                                ((wwb) view).e();
                                if (i21 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((ze3Var.n == 1 || i21.o()) ? "lastDarkTheme" : "lastDayTheme", i21.k());
                                    edit.commit();
                                }
                                wtb.K1(eVar3);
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
                wtb.I1(i21, false, i3, view);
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
                ((lg5) this.b).p0((Context) this.c, view, i);
                break;
            case 14:
                xz5 xz5Var = (xz5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                tz5 tz5Var = xz5Var.l1;
                ArrayList arrayList3 = xz5Var.o1;
                if (!xz5Var.w1 && arrayList3.get(i) != xz5Var.s1) {
                    xz5Var.s1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof ug5;
                    if (z4) {
                        ((ug5) view).c(true, true);
                    } else if (view instanceof bka) {
                        ((bka) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = tz5Var.getChildCount();
                    for (int i23 = 0; i23 < childCount; i23++) {
                        View childAt2 = tz5Var.getChildAt(i23);
                        if (childAt2 != view) {
                            if (z4) {
                                ((ug5) childAt2).c(false, true);
                            } else if (view instanceof bka) {
                                ((bka) childAt2).b(false, true);
                            }
                        }
                    }
                    if (xz5Var.r1 != 0) {
                        xz5Var.B0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                bo6 bo6Var = (bo6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = bo6Var.l0;
                if (i == bo6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(bo6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        yg7.s1(xgc.t0).h4(user3, false, false);
                        bo6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == bo6Var.y) {
                    s96 s96Var = new s96(0, bo6Var.n);
                    s96Var.T = bo6Var.t0;
                    bo6Var.presentFragment(s96Var);
                    break;
                } else {
                    int i24 = bo6Var.E;
                    if (i < i24 || i >= bo6Var.F) {
                        int i25 = bo6Var.I;
                        if (i < i25 || i >= bo6Var.J) {
                            if (i == bo6Var.O) {
                                if (!bo6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bo6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = of6.M0(2131751532, null);
                                    alertDialog$Builder2.a.U = of6.M0(2131751533, null);
                                    alertDialog$Builder2.j(of6.M0(2131751555, null), new pn6(bo6Var));
                                    alertDialog$Builder2.g(of6.M0(2131752562, null), null);
                                    bo6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i26 = bo6Var.V;
                                if (i >= i26 && i < bo6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) bo6Var.n0.get(i - i26);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        bo6Var.getMessagesController().h4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    bo6 bo6Var2 = new bo6(bo6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    bo6Var2.m0(bo6Var.d, null);
                                    bo6Var.presentFragment(bo6Var2);
                                    break;
                                }
                            }
                        } else {
                            ww5 ww5Var = new ww5(context2, (TLRPC.TL_chatInviteExported) bo6Var.k0.get(i - i25), bo6Var.d, hashMap, bo6Var, bo6Var.n, false, bo6Var.h);
                            bo6Var.m0 = ww5Var;
                            ww5Var.show();
                            break;
                        }
                    } else {
                        ww5 ww5Var2 = new ww5(context2, (TLRPC.TL_chatInviteExported) bo6Var.j0.get(i - i24), bo6Var.d, hashMap, bo6Var, bo6Var.n, false, bo6Var.h);
                        bo6Var.m0 = ww5Var2;
                        ww5Var2.a2 = bo6Var.q0;
                        ww5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((xu7) this.b).e0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).C0((Context) this.c, view, i);
                break;
            case 20:
                ra9 ra9Var = (ra9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = ra9Var.O1;
                if (view instanceof o8a) {
                    o8a o8aVar = (o8a) view;
                    if (o8aVar.getBoost().cooldown_until_date > 0) {
                        new b41(ra9Var.c, ra9Var.H0).G(R.raw.chats_infotip, 5, ol.T2(of6.G(lo0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(o8aVar.getBoost())) {
                            arrayList4.remove(o8aVar.getBoost());
                        } else {
                            arrayList4.add(o8aVar.getBoost());
                        }
                        o8aVar.c(arrayList4.contains(o8aVar.getBoost()), true);
                        ra9Var.T0(true);
                        ra9Var.S1.a(arrayList4, chat2);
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
