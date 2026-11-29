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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements i99 {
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
        z37 z37Var = (z37) this.b;
        w37 w37Var = (w37) this.c;
        if (i == 0) {
            z37Var.getClass();
            return;
        }
        p37 adapter = z37Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = z37Var.getAdapter().J(i2);
            int i3 = z37Var.getAdapter().Y;
            int i4 = z37Var.getAdapter().Z;
            if (z37Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = z37Var.getAdapter().m0;
                if (chat == null && z37Var.getAdapter().H0 != null) {
                    chat = z37Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(z37Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + de2.K(chat, false);
                } else {
                    str = "";
                }
                w37Var.W0(i3, i4, b10.k(sb, str, " "), false);
                return;
            }
            if (z37Var.getAdapter().G != null && i2 == 0) {
                w37Var.W0(i3, i4, b10.k(new StringBuilder(), z37Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof q5b) {
                    ((q5b) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                w37Var.B0(tL_document, s67.U(tL_document), z37Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = de2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    w37Var.W0(i3, i4, te4.y("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (nec.p(user) != null) {
                    w37Var.W0(i3, i4, "@" + nec.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(te4.o(nec.k(user, false), " "));
                    spannableString.setSpan(new lbc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    w37Var.W0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                w37Var.W0(i3, i4, J + " ", false);
            } else if (J instanceof eu6) {
                String str2 = ((eu6) J).a;
                w37Var.e1(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        w37Var.W0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = w37Var.p0();
                        } catch (Exception e) {
                            fd4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = wm.e(aec.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(s67.U(e2));
                        spannableString2.setSpan(e2 != null ? new hn(e2, fontMetricsInt) : new hn(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        w37Var.W0(i3, i4, spannableString2, false);
                        z37Var.o(false);
                    }
                }
                w37Var.W0(i3, i4, str2, true);
                z37Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    w37Var.v(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(z37Var.getAdapter().S);
                z37Var.R = arrayList;
                PhotoViewer.r0().T1(null, z37Var.h, z37Var.a);
                PhotoViewer.r0().o1(arrayList, z37Var.getAdapter().M(i2), 3, false, z37Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        gl8 gl8Var = (gl8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = gl8Var.u1;
        cl8 cl8Var = gl8Var.m1;
        if (hm.C1(context)) {
            ArrayList arrayList = gl8Var.z1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof tnb) {
                    int S = cl8Var.S(i) - 1;
                    int Q = cl8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    fl8 fl8Var = (fl8) gl8Var.w1.get(S);
                    if (Q != fl8Var.b() || hashSet.contains(fl8Var)) {
                        return;
                    }
                    if (fl8Var.e && fl8Var.f < fl8Var.b.size()) {
                        int min = Math.min(fl8Var.f + 50, fl8Var.b.size());
                        fl8Var.f = min;
                        if (min == fl8Var.b.size()) {
                            fl8Var.e = false;
                        }
                        gl8Var.E0(null);
                        cl8Var.X(true);
                        return;
                    }
                    hashSet.add(fl8Var);
                    TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                    tL_messages_getPollVotes.peer = gl8Var.t1;
                    tL_messages_getPollVotes.id = gl8Var.r1.e1();
                    tL_messages_getPollVotes.limit = 50;
                    int i3 = tL_messages_getPollVotes.flags;
                    tL_messages_getPollVotes.option = fl8Var.d;
                    tL_messages_getPollVotes.flags = i3 | 3;
                    tL_messages_getPollVotes.offset = fl8Var.c;
                    ConnectionsManager.getInstance(gl8Var.a).sendRequest(tL_messages_getPollVotes, new un7(gl8Var, fl8Var, (byte) 8));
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
                    gl8Var.dismiss();
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (S2 instanceof zv1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User i4 = ((zv1) S2).i();
                                gl8Var.l1.getChildAt(0);
                                if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.B3(i2);
                            } else {
                                TLRPC.Chat chat = ((zv1) S2).e;
                                if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                    i2 = 1;
                                }
                                profileActivity.B3(i2);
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
        r6a r6aVar = (r6a) this.b;
        lfb lfbVar = (lfb) this.c;
        e eVar = lfbVar.f;
        n6a n6aVar = r6aVar.x;
        a6a a6aVar = r6aVar.r;
        if (i < 0 || i >= n6aVar.c.size()) {
            return;
        }
        k6a k6aVar = (k6a) n6aVar.c.get(i);
        TL_stories.StoryView storyView = k6aVar.b;
        TL_stories.StoryReaction storyReaction = k6aVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            lfbVar.L(ProfileActivity.S2(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(r6aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) k6aVar.b).story, i9b.a(a6aVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            lfbVar.L(ProfileActivity.S2(fh3.n(storyReaction.peer_id)));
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
            long n = fh3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            lfbVar.L(new zv1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        q6a q6aVar = r6aVar.F;
        int i2 = 0;
        int i3 = -1;
        if (q6aVar != null) {
            int size = q6aVar.i.size();
            while (i2 < r6aVar.F.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) r6aVar.F.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = fh3.n(tL_storyReactionPublicRepost.peer_id);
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
            r6aVar.H = null;
            eVar.createOverlayStoryViewer().J(r6aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, i9b.a(a6aVar));
            return;
        }
        r6aVar.H = new u8b(r6aVar.w, arrayList);
        r6aVar.I = i2;
        q6a q6aVar2 = r6aVar.F;
        lfb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = r6aVar.getContext();
        u8b u8bVar = r6aVar.H;
        i9b a = i9b.a(a6aVar);
        a.e = new y89((Object) q6aVar2, (byte) 29);
        createOverlayStoryViewer.G(context, i3, u8bVar, a);
    }

    private final void e(int i, View view) {
        o3c o3cVar = (o3c) this.b;
        ct1 ct1Var = (ct1) this.c;
        EditText editText = o3cVar.w;
        long a = ((k3c) o3cVar.s.c.get(i)).a();
        zv1 zv1Var = ct1Var.a;
        if (zv1Var.d8()) {
            zv1Var.za(a);
        } else {
            m4c m4cVar = zv1Var.g2;
            if (m4cVar != null) {
                m4cVar.k(a, false);
            }
        }
        boolean h = o3cVar.h();
        o3cVar.V = 0L;
        o3cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            o3cVar.l(false);
            o3cVar.n();
        }
        editText.clearFocus();
        o3cVar.d();
    }

    private final void f(int i, View view) {
        c7c c7cVar = (c7c) this.b;
        wqb wqbVar = (wqb) this.c;
        ebc G = c7cVar.e2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = c7cVar.X1;
                if (charSequence == null || c7cVar.W1) {
                    return;
                }
                hm.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (aec.h(c7cVar.a).p()) {
                    ye7.t1(c7cVar.a).j4.K(0L, !r4.A(0L));
                    c7cVar.dismiss();
                } else if (LaunchActivity.S() != null) {
                    new jn8(13, wqbVar, c7cVar.getContext()).show();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x033b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x07ea  */
    @Override // i99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        si2 si2Var;
        ebc G;
        int i2;
        Object O;
        ow2 ow2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        sf2 sf2Var;
        bab babVar;
        byte b = 12;
        String str6 = null;
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                wqb wqbVar = (wqb) this.c;
                ebc G2 = s0Var.i2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, s0Var.getContext());
                    alertDialog$Builder.a.S = nd6.M0(2131754995, null);
                    alertDialog$Builder.a.U = nd6.M0(2131754994, null);
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    alertDialog$Builder.j(nd6.M0(2131751531, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                ap0 ap0Var = (ap0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = ap0Var.Y1;
                if (view instanceof ojb) {
                    ojb ojbVar = (ojb) view;
                    int type = ojbVar.getType();
                    boolean z = ojbVar.e.h;
                    boolean z2 = !z;
                    ojbVar.setChecked(z2);
                    int i5 = ojb.M;
                    if (type == 0) {
                        ap0Var.s2 = z2;
                        ap0Var.g1(false, false);
                    } else if (type == 1) {
                        ojbVar.setDivider(z2);
                        ap0Var.r2 = z2;
                        ap0Var.g1(false, false);
                        kn0 kn0Var = ap0Var.b2;
                        int i6 = 0;
                        while (true) {
                            if (i6 < kn0Var.e.size()) {
                                jn0 jn0Var = (jn0) kn0Var.e.get(i6);
                                if (jn0Var.a == 15) {
                                    byte b2 = jn0Var.l;
                                    int i7 = ojb.M;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            kn0Var.s(i8);
                                        } else {
                                            kn0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        ap0Var.b2.G();
                        boolean z3 = ap0Var.r2;
                        ro0 ro0Var = ap0Var.t2;
                        if (z3) {
                            hm.r(ro0Var);
                        } else {
                            hm.d3(ro0Var, 250L);
                        }
                    }
                }
                if (view instanceof ig0) {
                    if (view instanceof po0) {
                        int selectedType = ((po0) view).getSelectedType();
                        int i9 = po0.w;
                        if (selectedType == 2) {
                            if (ap0Var.c2 == selectedType) {
                                si2 si2Var2 = ap0Var.m2;
                                if (si2Var2 != null) {
                                    ((l5a) si2Var2.b).d1(1, arrayList);
                                    ((do0) si2Var2.c).l1.F(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                si2 si2Var3 = ap0Var.m2;
                                if (si2Var3 != null) {
                                    ((l5a) si2Var3.b).d1(1, arrayList);
                                    ((do0) si2Var3.c).l1.F(1);
                                }
                            } else {
                                ap0Var.d2 = selectedType;
                                ap0Var.g1(true, true);
                                ap0Var.f1(true);
                                ap0Var.X0();
                            }
                        }
                        ap0Var.c2 = selectedType;
                        ap0Var.g1(true, true);
                        ap0Var.f1(true);
                        ap0Var.X0();
                    } else {
                        ig0 ig0Var = (ig0) view;
                        u99 u99Var = ap0Var.n1;
                        if (ig0Var.b()) {
                            for (int i10 = 0; i10 < u99Var.getChildCount(); i10++) {
                                View childAt = u99Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(ig0Var)) {
                                    ((ig0) childAt).c(childAt == ig0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof t08) {
                    int selectedType2 = ((t08) view).getSelectedType();
                    if (ap0Var.e2 == selectedType2 && (si2Var = ap0Var.m2) != null) {
                        ((l5a) si2Var.b).d1(3, ap0Var.Z1);
                        ((do0) si2Var.c).l1.F(1);
                    }
                    ap0Var.e2 = selectedType2;
                    ap0Var.g1(false, false);
                    break;
                } else if (view instanceof lt3) {
                    ap0Var.g2 = ((TLRPC.TL_premiumGiftCodeOption) ((lt3) view).getGifCode()).months;
                    ap0Var.g1(false, false);
                    ap0Var.b2.G();
                    break;
                } else if (view instanceof ma3) {
                    Context context = eVar.getContext();
                    long j = ap0Var.h2;
                    so0 so0Var = new so0(ap0Var);
                    wqb wqbVar2 = ap0Var.J0;
                    gk gkVar = new gk(wqbVar2);
                    int i11 = gkVar.b;
                    jcd jcdVar = new jcd(context, wqbVar2);
                    ((my0) jcdVar.b).w0 = false;
                    ns7 ns7Var = new ns7(context, wqbVar2);
                    int i12 = gkVar.a;
                    ns7Var.setTextColor(i12);
                    ns7Var.setTextOffset(hm.L(10.0f));
                    ns7Var.setItemCount(5);
                    wn0 wn0Var = new wn0(context, wqbVar2);
                    wn0Var.setWrapSelectorWheel(true);
                    wn0Var.setAllItemsCount(24);
                    wn0Var.setItemCount(5);
                    wn0Var.setTextColor(i12);
                    wn0Var.setTextOffset(-hm.L(10.0f));
                    wn0Var.setTag("HOUR");
                    xn0 xn0Var = new xn0(context, wqbVar2);
                    xn0Var.setWrapSelectorWheel(true);
                    xn0Var.setAllItemsCount(60);
                    xn0Var.setItemCount(5);
                    xn0Var.setTextColor(i12);
                    xn0Var.setTextOffset(-hm.L(34.0f));
                    kj kjVar = new kj(context, gkVar, ns7Var, wn0Var, xn0Var);
                    kjVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    kjVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(nd6.M0(2131753248, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    ht2.t(textView, 1, 20.0f);
                    frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new p8((byte) 17));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    kjVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    xb xbVar = new xb(context, (byte) 12);
                    long f = ye7.t1(aec.t0).m4.G0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(ns7Var, dve.l(0.5f, 0, op7.s4));
                    ns7Var.setMinValue(0);
                    ns7Var.setMaxValue(i14 - 1);
                    ns7Var.setWrapSelectorWheel(false);
                    ns7Var.setTag("DAY");
                    ns7Var.setFormatter(new pn0(currentTimeMillis, calendar, i13, (byte) 0));
                    qn0 qn0Var = new qn0(kjVar, wn0Var, xn0Var, i15, i16, ns7Var);
                    ns7Var.setOnValueChangedListener(qn0Var);
                    wn0Var.setMinValue(0);
                    wn0Var.setMaxValue(23);
                    linearLayout.addView(wn0Var, dve.l(0.2f, 0, op7.s4));
                    wn0Var.setFormatter(new w00((byte) 29));
                    wn0Var.setOnValueChangedListener(qn0Var);
                    xn0Var.setMinValue(0);
                    xn0Var.setMaxValue(11);
                    xn0Var.setValue(0);
                    xn0Var.setFormatter(new rn0((byte) 0));
                    linearLayout.addView(xn0Var, dve.l(0.3f, 0, op7.s4));
                    xn0Var.setOnValueChangedListener(qn0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        xn0Var.setValue(calendar.get(12) / 5);
                        wn0Var.setValue(calendar.get(11));
                        ns7Var.setValue(timeInMillis);
                        ns7Var.getValue();
                        qn0Var.e(ns7Var, ns7Var.getValue());
                        wn0Var.getValue();
                        qn0Var.e(wn0Var, wn0Var.getValue());
                    }
                    xbVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(gkVar.g);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(hm.o());
                    xbVar.setBackground(sqb.e(gkVar.h, 8.0f));
                    xbVar.setText(nd6.M0(2131753504, "BoostingConfirm"));
                    kjVar.addView(xbVar, dve.t(-1, 48, 83, 16, 15, 16, 16));
                    xbVar.setOnClickListener(new xg(calendar, ns7Var, wn0Var, xn0Var, so0Var, jcdVar));
                    my0 my0Var = (my0) jcdVar.b;
                    my0Var.O = kjVar;
                    my0Var.show();
                    my0Var.t0(i11);
                    my0Var.K(i11);
                    hm.l3(my0Var, co2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof oa) {
                    si2 si2Var4 = ap0Var.m2;
                    if (si2Var4 != null) {
                        ((l5a) si2Var4.b).d1(2, ap0Var.X1);
                        ((do0) si2Var4.c).l1.F(1);
                        break;
                    }
                } else if (view instanceof wxa) {
                    TL_stars.TL_starsGiveawayOption option = ((wxa) view).getOption();
                    if (option != null) {
                        ap0Var.k2 = option.stars;
                        ap0Var.g1(true, true);
                        ap0Var.f1(true);
                        ap0Var.X0();
                        break;
                    }
                } else if (view instanceof r1b) {
                    ap0Var.f2 = true;
                    ap0Var.g1(true, true);
                    break;
                }
                break;
            case 2:
                ((lp0) this.b).E0((Context) this.c, view, i);
                break;
            case 3:
                js0 js0Var = (js0) this.b;
                zf2 zf2Var = (zf2) this.c;
                ncc nccVar = js0Var.U1;
                if (nccVar != null && (G = nccVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof u7c) {
                        zf2Var.a(((u7c) obj).a);
                        js0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((nh1) this.b).E0((Context) this.c, i);
                break;
            case 5:
                ((wi1) this.b).W0((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                ji1 ji1Var = (ji1) this.b;
                ni1 ni1Var = (ni1) this.c;
                wi1 wi1Var = ji1Var.c;
                int i17 = ni1Var.d;
                srb srbVar = ni1Var.b;
                pe7 pe7Var = ye7.t1(i17).F3;
                if (pe7Var != null) {
                    ArrayList arrayList2 = pe7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((oe7) arrayList2.get(i)).c;
                        wi1Var.f = i2;
                        wi1Var.e1(true);
                        wi1Var.h1(true);
                        wi1Var.i1();
                        if (view.getLeft() >= hm.L(24.0f) + srbVar.getPaddingLeft()) {
                            srbVar.y0(-((hm.L(48.0f) + srbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (srbVar.getMeasuredWidth() - srbVar.getPaddingRight()) - hm.L(24.0f)) {
                            srbVar.y0(mk9.f(48.0f, srbVar.getMeasuredWidth() - srbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                wi1Var.f = i2;
                wi1Var.e1(true);
                wi1Var.h1(true);
                wi1Var.i1();
                if (view.getLeft() >= hm.L(24.0f) + srbVar.getPaddingLeft()) {
                }
                break;
            case 7:
                zv1 zv1Var = (zv1) this.b;
                TLObject tLObject = (TLObject) ((b87) this.c).c.get(i);
                if (tLObject != null) {
                    zv1Var.M5(true);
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
                o22 o22Var = (o22) this.b;
                wqb wqbVar3 = (wqb) this.c;
                n12 n12Var = o22Var.v3;
                g22[] g22VarArr = o22Var.t2;
                e eVar2 = o22Var.Z1;
                e Q = eVar2 == null ? LaunchActivity.Q() : eVar2;
                if (Q != null && Q.getParentActivity() != null) {
                    if (view instanceof i22) {
                        Activity parentActivity = Q.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (o22Var.I3 || o22Var.J3 || !o22Var.G0()) {
                                if (!o22Var.I3 && !o22Var.J3) {
                                    z82 z82Var = new z82(1, o22Var, wqbVar3, o22Var.getContext());
                                    o22Var.N1 = z82Var;
                                    o22Var.B1(z82Var);
                                }
                                o22Var.B1(o22Var.d2);
                            }
                        } else if (intValue == 17) {
                            if (o22Var.q2 == null && (eVar2 instanceof zv1)) {
                                TLRPC.User i18 = ((zv1) eVar2).i();
                                if (o22.c1(i18)) {
                                    i52 i52Var = new i52(o22Var, o22Var.getContext(), o22Var.G3, i18, wqbVar3);
                                    o22Var.q2 = i52Var;
                                    g22VarArr[11] = i52Var;
                                }
                            }
                            i52 i52Var2 = o22Var.q2;
                            if (i52Var2 != null) {
                                o22Var.B1(i52Var2);
                            }
                        } else if (intValue == 3) {
                            if (o22Var.K3 || !o22Var.G0()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    hm.W(o22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                o22Var.l1(true);
                            }
                        } else if (intValue == 4) {
                            if (o22Var.H3 || !o22Var.G0()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    hm.W(o22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                o22Var.n1(true);
                            }
                        } else if (intValue == 5) {
                            if (o22Var.N3 || !o22Var.G0()) {
                                if (o22Var.N3 && o22Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    hm.W(o22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    o22Var.m1();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((o22Var.N3 || !o22Var.G0()) && hm.H1(eVar2)) {
                                if (o22Var.N3) {
                                    if (o22Var.i2 == null) {
                                        t52 t52Var = new t52(o22Var, o22Var.getContext(), wqbVar3, (o22Var.B1 || o22Var.O3) ? false : true);
                                        o22Var.i2 = t52Var;
                                        g22VarArr[5] = t52Var;
                                        s52 s52Var = o22Var.t4;
                                        if (s52Var != null) {
                                            t52Var.setDelegate(s52Var);
                                        } else {
                                            t52Var.setDelegate(new w02(o22Var, b));
                                        }
                                    }
                                    o22Var.B1(o22Var.i2);
                                } else {
                                    z82 z82Var2 = new z82(6, o22Var, wqbVar3, o22Var.getContext());
                                    o22Var.N1 = z82Var2;
                                    o22Var.B1(z82Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (o22Var.L3 || !o22Var.G0()) {
                                if (o22Var.L3) {
                                    o22Var.D1(true, null);
                                } else {
                                    z82 z82Var3 = new z82(9, o22Var, wqbVar3, o22Var.getContext());
                                    o22Var.N1 = z82Var3;
                                    o22Var.B1(z82Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (o22Var.m2 == null) {
                                i82 i82Var = new i82(o22Var, o22Var.J0, o22Var.getContext());
                                o22Var.m2 = i82Var;
                                g22VarArr[7] = i82Var;
                                i82Var.setupBlurredSearchField(o22Var.E4);
                            }
                            o22Var.B1(o22Var.m2);
                        } else if (intValue == 12) {
                            if (o22Var.M3 || !o22Var.G0()) {
                                if (o22Var.M3) {
                                    if (o22Var.h2 == null) {
                                        d82 d82Var = new d82(o22Var, o22Var.getContext(), true, wqbVar3, null);
                                        o22Var.h2 = d82Var;
                                        g22VarArr[1] = d82Var;
                                        d82Var.setDelegate(new w02(o22Var, (byte) 13));
                                    }
                                    o22Var.B1(o22Var.h2);
                                } else {
                                    z82 z82Var4 = new z82(9, o22Var, wqbVar3, o22Var.getContext());
                                    o22Var.N1 = z82Var4;
                                    o22Var.B1(z82Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (o22Var.o2 == null) {
                                w42 w42Var = new w42(o22Var, o22Var.getContext(), wqbVar3, true);
                                o22Var.o2 = w42Var;
                                g22VarArr[8] = w42Var;
                                w42Var.setDelegate(o22Var.X3);
                            }
                            o22Var.B1(o22Var.o2);
                        } else if (intValue == 14) {
                            if (o22Var.n2 == null) {
                                w42 w42Var2 = new w42(o22Var, o22Var.getContext(), wqbVar3, false);
                                o22Var.n2 = w42Var2;
                                g22VarArr[9] = w42Var2;
                                w42Var2.setDelegate(o22Var.X3);
                            }
                            o22Var.B1(o22Var.n2);
                        } else if (intValue == 16) {
                            y82 y82Var = o22Var.p2;
                            if (y82Var == null) {
                                y82Var = new y82(o22Var.G3, o22Var, wqbVar3, o22Var.getContext());
                                o22Var.p2 = y82Var;
                                g22VarArr[10] = y82Var;
                            }
                            o22Var.B1(y82Var);
                        } else if (view.getTag() instanceof Integer) {
                            o22Var.W3.H0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, o22Var.b1(), false, 0L);
                        }
                    } else if (view instanceof h22) {
                        h22 h22Var = (h22) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = h22Var.c;
                        if (tL_attachMenuBot == null) {
                            o22Var.W3.E0(h22Var.b);
                            o22Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            m0d.a(o22Var.getContext(), new ox1((Object) o22Var, (Object) h22Var, (byte) 2), null);
                        } else {
                            o22Var.y1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int L = hm.L(70.0f);
                    int i19 = left - L;
                    if (i19 < 0) {
                        n12Var.y0(i19, 0, null);
                        break;
                    } else {
                        int i20 = right + L;
                        if (i20 > n12Var.getMeasuredWidth()) {
                            n12Var.y0(i20 - n12Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                c42 c42Var = (c42) this.b;
                wqb wqbVar4 = (wqb) this.c;
                w32 w32Var = c42Var.F;
                aa9 adapter = c42Var.s.getAdapter();
                y32 y32Var = c42Var.G;
                if (adapter == y32Var) {
                    O = y32Var.E(i);
                } else {
                    int S = w32Var.S(i);
                    int Q2 = w32Var.Q(i);
                    if (Q2 >= 0 && S >= 0) {
                        O = w32Var.O(S, Q2);
                    }
                }
                if (O != null) {
                    if (c42Var.x.isEmpty()) {
                        if (O instanceof ow2) {
                            ow2 ow2Var2 = (ow2) O;
                            TLRPC.User user = ow2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = ow2Var2.i;
                                str4 = ow2Var2.j;
                            }
                            ow2Var = ow2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            ow2 ow2Var3 = new ow2();
                            String str7 = user2.first_name;
                            ow2Var3.i = str7;
                            String str8 = user2.last_name;
                            ow2Var3.j = str8;
                            ow2Var3.e.add(user2.phone);
                            ow2Var3.m = user2;
                            ow2Var = ow2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        aa8 aa8Var = new aa8(c42Var.b.Z1, ow2Var, null, null, null, null, str, str2, wqbVar4);
                        aa8Var.E1 = new o32(c42Var);
                        aa8Var.show();
                        break;
                    } else {
                        c42Var.P((b42) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((we2) this.b).j0((Context) this.c, view, i);
                break;
            case 11:
                ie3 ie3Var = (ie3) this.b;
                e eVar3 = (e) this.c;
                tf2 tf2Var = (tf2) ie3Var.c.d.get(i);
                arb i21 = tf2Var.a.i(ie3Var.r);
                fsb fsbVar = tf2Var.a.c;
                if (fsbVar == null) {
                    str5 = null;
                } else {
                    str5 = fsbVar.b;
                    if (str5 == null) {
                        str5 = fsbVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    fsb fsbVar2 = tf2Var.a.c;
                    if (fsbVar2 != null && (str6 = fsbVar2.b) == null) {
                        str6 = fsbVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i21 == null) {
                            TLRPC.TL_theme tL_theme = ((i04) tf2Var.a.f.get(ie3Var.r)).b;
                            arb O0 = brb.O0(brb.q0(tL_theme.settings.get(((i04) tf2Var.a.f.get(ie3Var.r)).d)));
                            if (O0 != null) {
                                zqb zqbVar = (zqb) O0.d0.get(tL_theme.id);
                                if (zqbVar == null) {
                                    zqbVar = O0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = zqbVar.a;
                                O0.u(i3);
                            }
                            i21 = O0;
                        }
                        brb.I1(i21, false, i3, view);
                        ie3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = ie3Var.c.d.size();
                            sf2Var = ie3Var.c;
                            if (i4 < size) {
                                sf2Var.E(ie3Var.h);
                                for (int i22 = 0; i22 < ie3Var.a.getChildCount(); i22++) {
                                    cub cubVar = (cub) ie3Var.a.getChildAt(i22);
                                    if (cubVar != view && (babVar = cubVar.K) != null) {
                                        hm.r(babVar);
                                        cubVar.K.run();
                                    }
                                }
                                ((cub) view).e();
                                if (i21 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((ie3Var.n == 1 || i21.o()) ? "lastDarkTheme" : "lastDayTheme", i21.k());
                                    edit.commit();
                                }
                                brb.K1(eVar3);
                                break;
                            } else {
                                ((tf2) sf2Var.d.get(i4)).d = i4 == ie3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((i04) tf2Var.a.f.get(ie3Var.r)).e;
                if (i21 == null) {
                }
                brb.I1(i21, false, i3, view);
                ie3Var.h = i;
                i4 = 0;
                while (true) {
                    size = ie3Var.c.d.size();
                    sf2Var = ie3Var.c;
                    if (i4 < size) {
                    }
                    ((tf2) sf2Var.d.get(i4)).d = i4 == ie3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((xv3) this.b).d0((Context) this.c, i);
                break;
            case 13:
                ((le5) this.b).p0((Context) this.c, view, i);
                break;
            case 14:
                xx5 xx5Var = (xx5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                tx5 tx5Var = xx5Var.p1;
                ArrayList arrayList3 = xx5Var.s1;
                if (!xx5Var.A1 && arrayList3.get(i) != xx5Var.w1) {
                    xx5Var.w1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof ue5;
                    if (z4) {
                        ((ue5) view).c(true, true);
                    } else if (view instanceof hha) {
                        ((hha) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = tx5Var.getChildCount();
                    for (int i23 = 0; i23 < childCount; i23++) {
                        View childAt2 = tx5Var.getChildAt(i23);
                        if (childAt2 != view) {
                            if (z4) {
                                ((ue5) childAt2).c(false, true);
                            } else if (view instanceof hha) {
                                ((hha) childAt2).b(false, true);
                            }
                        }
                    }
                    if (xx5Var.v1 != 0) {
                        xx5Var.H0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                cm6 cm6Var = (cm6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = cm6Var.l0;
                if (i == cm6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(cm6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        ye7.t1(aec.t0).j4(user3, false, false);
                        cm6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == cm6Var.y) {
                    t76 t76Var = new t76(0, cm6Var.n);
                    t76Var.T = cm6Var.t0;
                    cm6Var.presentFragment(t76Var);
                    break;
                } else {
                    int i24 = cm6Var.E;
                    if (i < i24 || i >= cm6Var.F) {
                        int i25 = cm6Var.I;
                        if (i < i25 || i >= cm6Var.J) {
                            if (i == cm6Var.O) {
                                if (!cm6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(cm6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = nd6.M0(2131751508, null);
                                    alertDialog$Builder2.a.U = nd6.M0(2131751509, null);
                                    alertDialog$Builder2.j(nd6.M0(2131751531, null), new ql6(cm6Var));
                                    alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                                    cm6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i26 = cm6Var.V;
                                if (i >= i26 && i < cm6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) cm6Var.n0.get(i - i26);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        cm6Var.getMessagesController().j4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    cm6 cm6Var2 = new cm6(cm6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    cm6Var2.m0(cm6Var.d, null);
                                    cm6Var.presentFragment(cm6Var2);
                                    break;
                                }
                            }
                        } else {
                            wu5 wu5Var = new wu5(context2, (TLRPC.TL_chatInviteExported) cm6Var.k0.get(i - i25), cm6Var.d, hashMap, cm6Var, cm6Var.n, false, cm6Var.h);
                            cm6Var.m0 = wu5Var;
                            wu5Var.show();
                            break;
                        }
                    } else {
                        wu5 wu5Var2 = new wu5(context2, (TLRPC.TL_chatInviteExported) cm6Var.j0.get(i - i24), cm6Var.d, hashMap, cm6Var, cm6Var.n, false, cm6Var.h);
                        cm6Var.m0 = wu5Var2;
                        wu5Var2.e2 = cm6Var.q0;
                        wu5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((gs7) this.b).e0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).C0((Context) this.c, view, i);
                break;
            case 20:
                y79 y79Var = (y79) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = y79Var.S1;
                if (view instanceof w5a) {
                    w5a w5aVar = (w5a) view;
                    if (w5aVar.getBoost().cooldown_until_date > 0) {
                        new d41(y79Var.c, y79Var.J0).G(R.raw.chats_infotip, 5, hm.S2(nd6.G(oo0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(w5aVar.getBoost())) {
                            arrayList4.remove(w5aVar.getBoost());
                        } else {
                            arrayList4.add(w5aVar.getBoost());
                        }
                        w5aVar.c(arrayList4.contains(w5aVar.getBoost()), true);
                        y79Var.Z0(true);
                        y79Var.W1.a(arrayList4, chat2);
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
