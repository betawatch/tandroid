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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements me9 {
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
        i77 i77Var = (i77) this.b;
        f77 f77Var = (f77) this.c;
        if (i == 0) {
            i77Var.getClass();
            return;
        }
        y67 adapter = i77Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = i77Var.getAdapter().J(i2);
            int i3 = i77Var.getAdapter().Y;
            int i4 = i77Var.getAdapter().Z;
            if (i77Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = i77Var.getAdapter().m0;
                if (chat == null && i77Var.getAdapter().H0 != null) {
                    chat = i77Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(i77Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + ve2.K(chat, false);
                } else {
                    str = "";
                }
                f77Var.I0(i3, i4, j10.k(sb, str, " "), false);
                return;
            }
            if (i77Var.getAdapter().G != null && i2 == 0) {
                f77Var.I0(i3, i4, j10.k(new StringBuilder(), i77Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof bbb) {
                    ((bbb) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                f77Var.u0(tL_document, ca7.U(tL_document), i77Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = ve2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    f77Var.I0(i3, i4, ah4.y("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (rjc.p(user) != null) {
                    f77Var.I0(i3, i4, "@" + rjc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(ah4.o(rjc.k(user, false), " "));
                    spannableString.setSpan(new ngc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    f77Var.I0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                f77Var.I0(i3, i4, J + " ", false);
            } else if (J instanceof nx6) {
                String str2 = ((nx6) J).a;
                f77Var.M0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        f77Var.I0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = f77Var.f0();
                        } catch (Exception e) {
                            lf4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = pm.e(djc.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(ca7.U(e2));
                        spannableString2.setSpan(e2 != null ? new an(e2, fontMetricsInt) : new an(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        f77Var.I0(i3, i4, spannableString2, false);
                        i77Var.o(false);
                    }
                }
                f77Var.I0(i3, i4, str2, true);
                i77Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    f77Var.E(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(i77Var.getAdapter().S);
                i77Var.R = arrayList;
                PhotoViewer.r0().T1(null, i77Var.h, i77Var.a);
                PhotoViewer.r0().o1(arrayList, i77Var.getAdapter().M(i2), 3, false, i77Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        mq8 mq8Var = (mq8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = mq8Var.q1;
        iq8 iq8Var = mq8Var.i1;
        if (am.F1(context)) {
            ArrayList arrayList = mq8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof btb) {
                    int S = iq8Var.S(i) - 1;
                    int Q = iq8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    lq8 lq8Var = (lq8) mq8Var.s1.get(S);
                    if (Q != lq8Var.b() || hashSet.contains(lq8Var)) {
                        return;
                    }
                    if (lq8Var.e && lq8Var.f < lq8Var.b.size()) {
                        int min = Math.min(lq8Var.f + 50, lq8Var.b.size());
                        lq8Var.f = min;
                        if (min == lq8Var.b.size()) {
                            lq8Var.e = false;
                        }
                        mq8Var.y0(null);
                        iq8Var.X(true);
                        return;
                    }
                    hashSet.add(lq8Var);
                    TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                    tL_messages_getPollVotes.peer = mq8Var.p1;
                    tL_messages_getPollVotes.id = mq8Var.n1.f1();
                    tL_messages_getPollVotes.limit = 50;
                    int i3 = tL_messages_getPollVotes.flags;
                    tL_messages_getPollVotes.option = lq8Var.d;
                    tL_messages_getPollVotes.flags = i3 | 3;
                    tL_messages_getPollVotes.offset = lq8Var.c;
                    ConnectionsManager.getInstance(mq8Var.a).sendRequest(tL_messages_getPollVotes, new dr7(mq8Var, lq8Var, (byte) 8));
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
                    mq8Var.dismiss();
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (S2 instanceof hw1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User i4 = ((hw1) S2).i();
                                mq8Var.h1.getChildAt(0);
                                if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.J3(i2);
                            } else {
                                TLRPC.Chat chat = ((hw1) S2).e;
                                if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                    i2 = 1;
                                }
                                profileActivity.J3(i2);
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
        qba qbaVar = (qba) this.b;
        ukb ukbVar = (ukb) this.c;
        e eVar = ukbVar.f;
        mba mbaVar = qbaVar.x;
        zaa zaaVar = qbaVar.r;
        if (i < 0 || i >= mbaVar.c.size()) {
            return;
        }
        jba jbaVar = (jba) mbaVar.c.get(i);
        TL_stories.StoryView storyView = jbaVar.b;
        TL_stories.StoryReaction storyReaction = jbaVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            ukbVar.L(ProfileActivity.b3(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(qbaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) jbaVar.b).story, ueb.a(zaaVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            ukbVar.L(ProfileActivity.b3(fi3.n(storyReaction.peer_id)));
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
            long n = fi3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            ukbVar.L(new hw1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        pba pbaVar = qbaVar.F;
        int i2 = 0;
        int i3 = -1;
        if (pbaVar != null) {
            int size = pbaVar.i.size();
            while (i2 < qbaVar.F.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) qbaVar.F.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = fi3.n(tL_storyReactionPublicRepost.peer_id);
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
            qbaVar.H = null;
            eVar.createOverlayStoryViewer().J(qbaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, ueb.a(zaaVar));
            return;
        }
        qbaVar.H = new heb(qbaVar.w, arrayList);
        qbaVar.I = i2;
        pba pbaVar2 = qbaVar.F;
        ukb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = qbaVar.getContext();
        heb hebVar = qbaVar.H;
        ueb a = ueb.a(zaaVar);
        a.e = new hj9(pbaVar2, (byte) 28);
        createOverlayStoryViewer.G(context, i3, hebVar, a);
    }

    private final void e(int i, View view) {
        s8c s8cVar = (s8c) this.b;
        kt1 kt1Var = (kt1) this.c;
        EditText editText = s8cVar.w;
        long a = ((o8c) s8cVar.s.c.get(i)).a();
        hw1 hw1Var = kt1Var.a;
        if (hw1Var.d8()) {
            hw1Var.za(a);
        } else {
            r9c r9cVar = hw1Var.g2;
            if (r9cVar != null) {
                r9cVar.k(a, false);
            }
        }
        boolean h = s8cVar.h();
        s8cVar.V = 0L;
        s8cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            s8cVar.l(false);
            s8cVar.n();
        }
        editText.clearFocus();
        s8cVar.d();
    }

    private final void f(int i, View view) {
        hcc hccVar = (hcc) this.b;
        ewb ewbVar = (ewb) this.c;
        ggc G = hccVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = hccVar.T1;
                if (charSequence == null || hccVar.S1) {
                    return;
                }
                am.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (djc.h(hccVar.a).p()) {
                    li7.s1(hccVar.a).l4.L(0L, !r4.B(0L));
                    hccVar.dismiss();
                } else if (LaunchActivity.S() != null) {
                    new os8(13, ewbVar, hccVar.getContext()).show();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x033e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07f1  */
    @Override // me9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        w27 w27Var;
        ggc G;
        int i2;
        Object O;
        mx2 mx2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        kg2 kg2Var;
        hub hubVar;
        byte b = 15;
        String str6 = null;
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                ewb ewbVar = (ewb) this.c;
                ggc G2 = s0Var.e2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, s0Var.getContext());
                    alertDialog$Builder.a.S = jh6.M0(2131754995, null);
                    alertDialog$Builder.a.U = jh6.M0(2131754994, null);
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    alertDialog$Builder.j(jh6.M0(2131751557, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                jp0 jp0Var = (jp0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = jp0Var.U1;
                if (view instanceof xob) {
                    xob xobVar = (xob) view;
                    int type = xobVar.getType();
                    boolean z = xobVar.e.h;
                    boolean z2 = !z;
                    xobVar.setChecked(z2);
                    int i5 = xob.M;
                    if (type == 0) {
                        jp0Var.o2 = z2;
                        jp0Var.a1(false, false);
                    } else if (type == 1) {
                        xobVar.setDivider(z2);
                        jp0Var.n2 = z2;
                        jp0Var.a1(false, false);
                        tn0 tn0Var = jp0Var.X1;
                        int i6 = 0;
                        while (true) {
                            if (i6 < tn0Var.e.size()) {
                                sn0 sn0Var = (sn0) tn0Var.e.get(i6);
                                if (sn0Var.a == 15) {
                                    byte b2 = sn0Var.l;
                                    int i7 = xob.M;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            tn0Var.r(i8);
                                        } else {
                                            tn0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        jp0Var.X1.G();
                        boolean z3 = jp0Var.n2;
                        ap0 ap0Var = jp0Var.p2;
                        if (z3) {
                            am.r(ap0Var);
                        } else {
                            am.g3(ap0Var, 250L);
                        }
                    }
                }
                if (view instanceof qg0) {
                    if (view instanceof yo0) {
                        int selectedType = ((yo0) view).getSelectedType();
                        int i9 = yo0.w;
                        if (selectedType == 2) {
                            if (jp0Var.Y1 == selectedType) {
                                w27 w27Var2 = jp0Var.i2;
                                if (w27Var2 != null) {
                                    ((jaa) w27Var2.b).X0(1, arrayList);
                                    ((mo0) w27Var2.c).h1.C(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                w27 w27Var3 = jp0Var.i2;
                                if (w27Var3 != null) {
                                    ((jaa) w27Var3.b).X0(1, arrayList);
                                    ((mo0) w27Var3.c).h1.C(1);
                                }
                            } else {
                                jp0Var.Z1 = selectedType;
                                jp0Var.a1(true, true);
                                jp0Var.Z0(true);
                                jp0Var.R0();
                            }
                        }
                        jp0Var.Y1 = selectedType;
                        jp0Var.a1(true, true);
                        jp0Var.Z0(true);
                        jp0Var.R0();
                    } else {
                        qg0 qg0Var = (qg0) view;
                        ye9 ye9Var = jp0Var.j1;
                        if (qg0Var.b()) {
                            for (int i10 = 0; i10 < ye9Var.getChildCount(); i10++) {
                                View childAt = ye9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(qg0Var)) {
                                    ((qg0) childAt).c(childAt == qg0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof u58) {
                    int selectedType2 = ((u58) view).getSelectedType();
                    if (jp0Var.a2 == selectedType2 && (w27Var = jp0Var.i2) != null) {
                        ((jaa) w27Var.b).X0(3, jp0Var.V1);
                        ((mo0) w27Var.c).h1.C(1);
                    }
                    jp0Var.a2 = selectedType2;
                    jp0Var.a1(false, false);
                    break;
                } else if (view instanceof mu3) {
                    jp0Var.c2 = ((TLRPC.TL_premiumGiftCodeOption) ((mu3) view).getGifCode()).months;
                    jp0Var.a1(false, false);
                    jp0Var.X1.G();
                    break;
                } else if (view instanceof lb3) {
                    Context context = eVar.getContext();
                    long j = jp0Var.d2;
                    bp0 bp0Var = new bp0(jp0Var);
                    ewb ewbVar2 = jp0Var.H0;
                    zj zjVar = new zj(ewbVar2);
                    int i11 = zjVar.b;
                    xhd xhdVar = new xhd(context, ewbVar2);
                    ((vy0) xhdVar.a).u0 = false;
                    ox7 ox7Var = new ox7(context, ewbVar2);
                    int i12 = zjVar.a;
                    ox7Var.setTextColor(i12);
                    ox7Var.setTextOffset(am.M(10.0f));
                    ox7Var.setItemCount(5);
                    fo0 fo0Var = new fo0(context, ewbVar2);
                    fo0Var.setWrapSelectorWheel(true);
                    fo0Var.setAllItemsCount(24);
                    fo0Var.setItemCount(5);
                    fo0Var.setTextColor(i12);
                    fo0Var.setTextOffset(-am.M(10.0f));
                    fo0Var.setTag("HOUR");
                    go0 go0Var = new go0(context, ewbVar2);
                    go0Var.setWrapSelectorWheel(true);
                    go0Var.setAllItemsCount(60);
                    go0Var.setItemCount(5);
                    go0Var.setTextColor(i12);
                    go0Var.setTextOffset(-am.M(34.0f));
                    dj djVar = new dj(context, zjVar, ox7Var, fo0Var, go0Var);
                    djVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    djVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(jh6.M0(2131753274, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    ku2.s(textView, 1, 20.0f);
                    frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new r8((byte) 16));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    djVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    zb zbVar = new zb(context, (byte) 12);
                    long f = li7.s1(djc.t0).n4.I0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(ox7Var, b1f.l(0.5f, 0, ru7.s4));
                    ox7Var.setMinValue(0);
                    ox7Var.setMaxValue(i14 - 1);
                    ox7Var.setWrapSelectorWheel(false);
                    ox7Var.setTag("DAY");
                    ox7Var.setFormatter(new yn0(currentTimeMillis, calendar, i13, (byte) 0));
                    zn0 zn0Var = new zn0(djVar, fo0Var, go0Var, i15, i16, ox7Var);
                    fo0 fo0Var2 = fo0Var;
                    ox7Var.setOnValueChangedListener(zn0Var);
                    fo0Var2.setMinValue(0);
                    fo0Var2.setMaxValue(23);
                    linearLayout.addView(fo0Var2, b1f.l(0.2f, 0, ru7.s4));
                    fo0Var2.setFormatter(new f10((byte) 29));
                    fo0Var2.setOnValueChangedListener(zn0Var);
                    go0Var.setMinValue(0);
                    go0Var.setMaxValue(11);
                    go0Var.setValue(0);
                    go0Var.setFormatter(new ao0((byte) 0));
                    linearLayout.addView(go0Var, b1f.l(0.3f, 0, ru7.s4));
                    go0Var.setOnValueChangedListener(zn0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        go0Var.setValue(calendar.get(12) / 5);
                        int i17 = calendar.get(11);
                        fo0Var2 = fo0Var2;
                        fo0Var2.setValue(i17);
                        ox7Var.setValue(timeInMillis);
                        ox7Var.getValue();
                        zn0Var.i(ox7Var, ox7Var.getValue());
                        fo0Var2.getValue();
                        zn0Var.i(fo0Var2, fo0Var2.getValue());
                    }
                    zbVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                    zbVar.setGravity(17);
                    zbVar.setTextColor(zjVar.g);
                    zbVar.setTextSize(1, 14.0f);
                    zbVar.setTypeface(am.o());
                    zbVar.setBackground(awb.e(zjVar.h, 8.0f));
                    zbVar.setText(jh6.M0(2131753530, "BoostingConfirm"));
                    djVar.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
                    zbVar.setOnClickListener(new qg(calendar, ox7Var, fo0Var2, go0Var, bp0Var, xhdVar));
                    vy0 vy0Var = (vy0) xhdVar.a;
                    vy0Var.N = djVar;
                    vy0Var.show();
                    vy0Var.o0(i11);
                    vy0Var.G(i11);
                    am.o3(vy0Var, vo2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof qa) {
                    w27 w27Var4 = jp0Var.i2;
                    if (w27Var4 != null) {
                        ((jaa) w27Var4.b).X0(2, jp0Var.T1);
                        ((mo0) w27Var4.c).h1.C(1);
                        break;
                    }
                } else if (view instanceof h3b) {
                    TL_stars.TL_starsGiveawayOption option = ((h3b) view).getOption();
                    if (option != null) {
                        jp0Var.g2 = option.stars;
                        jp0Var.a1(true, true);
                        jp0Var.Z0(true);
                        jp0Var.R0();
                        break;
                    }
                } else if (view instanceof c7b) {
                    jp0Var.b2 = true;
                    jp0Var.a1(true, true);
                    break;
                }
                break;
            case 2:
                ((up0) this.b).F0((Context) this.c, view, i);
                break;
            case 3:
                ss0 ss0Var = (ss0) this.b;
                rg2 rg2Var = (rg2) this.c;
                rhc rhcVar = ss0Var.Q1;
                if (rhcVar != null && (G = rhcVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof zcc) {
                        rg2Var.a(((zcc) obj).a);
                        ss0Var.dismiss();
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
                zwb zwbVar = wi1Var.b;
                bi7 bi7Var = li7.s1(i18).H3;
                if (bi7Var != null) {
                    ArrayList arrayList2 = bi7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((ai7) arrayList2.get(i)).c;
                        fj1Var.f = i2;
                        fj1Var.f1(true);
                        fj1Var.i1(true);
                        fj1Var.j1();
                        if (view.getLeft() >= am.M(24.0f) + zwbVar.getPaddingLeft()) {
                            zwbVar.A0(-((am.M(48.0f) + zwbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (zwbVar.getMeasuredWidth() - zwbVar.getPaddingRight()) - am.M(24.0f)) {
                            zwbVar.A0(gp9.f(48.0f, zwbVar.getMeasuredWidth() - zwbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                fj1Var.f = i2;
                fj1Var.f1(true);
                fj1Var.i1(true);
                fj1Var.j1();
                if (view.getLeft() >= am.M(24.0f) + zwbVar.getPaddingLeft()) {
                }
                break;
            case 7:
                hw1 hw1Var = (hw1) this.b;
                TLObject tLObject = (TLObject) ((nb7) this.c).c.get(i);
                if (tLObject != null) {
                    hw1Var.N5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    hw1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                b32 b32Var = (b32) this.b;
                ewb ewbVar3 = (ewb) this.c;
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
                                    r92 r92Var = new r92(1, b32Var, ewbVar3, b32Var.getContext());
                                    b32Var.U0 = r92Var;
                                    b32Var.d1(r92Var);
                                }
                                b32Var.d1(b32Var.p1);
                            }
                        } else if (intValue == 17) {
                            if (b32Var.C1 == null && (eVar2 instanceof hw1)) {
                                TLRPC.User i19 = ((hw1) eVar2).i();
                                if (b32.z0(i19)) {
                                    u52 u52Var = new u52(b32Var, b32Var.getContext(), b32Var.N2, i19, ewbVar3);
                                    b32Var.C1 = u52Var;
                                    p22VarArr[11] = u52Var;
                                }
                            }
                            u52 u52Var2 = b32Var.C1;
                            if (u52Var2 != null) {
                                b32Var.d1(u52Var2);
                            }
                        } else if (intValue == 3) {
                            if (b32Var.R2 || !b32Var.L()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    am.X(b32Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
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
                                    am.X(b32Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                b32Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (b32Var.U2 || !b32Var.L()) {
                                if (b32Var.U2 && b32Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    am.X(b32Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    b32Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((b32Var.U2 || !b32Var.L()) && am.K1(eVar2)) {
                                if (b32Var.U2) {
                                    if (b32Var.u1 == null) {
                                        i62 i62Var = new i62(b32Var, b32Var.getContext(), ewbVar3, (b32Var.I0 || b32Var.V2) ? false : true);
                                        b32Var.u1 = i62Var;
                                        p22VarArr[5] = i62Var;
                                        g62 g62Var = b32Var.v4;
                                        if (g62Var != null) {
                                            i62Var.setDelegate(g62Var);
                                        } else {
                                            i62Var.setDelegate(new e12(b32Var, b));
                                        }
                                    }
                                    b32Var.d1(b32Var.u1);
                                } else {
                                    r92 r92Var2 = new r92(6, b32Var, ewbVar3, b32Var.getContext());
                                    b32Var.U0 = r92Var2;
                                    b32Var.d1(r92Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (b32Var.S2 || !b32Var.L()) {
                                if (b32Var.S2) {
                                    b32Var.f1(true, null);
                                } else {
                                    r92 r92Var3 = new r92(9, b32Var, ewbVar3, b32Var.getContext());
                                    b32Var.U0 = r92Var3;
                                    b32Var.d1(r92Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (b32Var.y1 == null) {
                                a92 a92Var = new a92(b32Var, b32Var.a, b32Var.getContext());
                                b32Var.y1 = a92Var;
                                p22VarArr[7] = a92Var;
                                a92Var.setupBlurredSearchField(b32Var.K4);
                            }
                            b32Var.d1(b32Var.y1);
                        } else if (intValue == 12) {
                            if (b32Var.T2 || !b32Var.L()) {
                                if (b32Var.T2) {
                                    if (b32Var.t1 == null) {
                                        v82 v82Var = new v82(b32Var, b32Var.getContext(), true, ewbVar3, null);
                                        b32Var.t1 = v82Var;
                                        p22VarArr[12] = v82Var;
                                        v82Var.setDelegate(new e12(b32Var, (byte) 16));
                                    }
                                    b32Var.d1(b32Var.t1);
                                } else {
                                    r92 r92Var4 = new r92(9, b32Var, ewbVar3, b32Var.getContext());
                                    b32Var.U0 = r92Var4;
                                    b32Var.d1(r92Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (b32Var.A1 == null) {
                                i52 i52Var = new i52(b32Var, b32Var.getContext(), ewbVar3, true);
                                b32Var.A1 = i52Var;
                                p22VarArr[8] = i52Var;
                                i52Var.setDelegate(b32Var.e3);
                            }
                            b32Var.d1(b32Var.A1);
                        } else if (intValue == 14) {
                            if (b32Var.z1 == null) {
                                i52 i52Var2 = new i52(b32Var, b32Var.getContext(), ewbVar3, false);
                                b32Var.z1 = i52Var2;
                                p22VarArr[9] = i52Var2;
                                i52Var2.setDelegate(b32Var.e3);
                            }
                            b32Var.d1(b32Var.z1);
                        } else if (intValue == 16) {
                            q92 q92Var = b32Var.B1;
                            if (q92Var == null) {
                                q92Var = new q92(b32Var.N2, b32Var, ewbVar3, b32Var.getContext());
                                b32Var.B1 = q92Var;
                                p22VarArr[10] = q92Var;
                            }
                            b32Var.d1(q92Var);
                        } else if (view.getTag() instanceof Integer) {
                            b32Var.d3.D0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, b32Var.w0(), false, 0L);
                        }
                    } else if (view instanceof q22) {
                        q22 q22Var = (q22) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = q22Var.c;
                        if (tL_attachMenuBot == null) {
                            b32Var.d3.z0(q22Var.b);
                            b32Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            b6d.a(b32Var.getContext(), new tx1((Object) b32Var, (Object) q22Var, (byte) 2), null);
                        } else {
                            b32Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = am.M(70.0f);
                    int i20 = left - M;
                    if (i20 < 0) {
                        w12Var.A0(i20, 0, null);
                        break;
                    } else {
                        int i21 = right + M;
                        if (i21 > w12Var.getMeasuredWidth()) {
                            w12Var.A0(i21 - w12Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                o42 o42Var = (o42) this.b;
                ewb ewbVar4 = (ewb) this.c;
                i42 i42Var = o42Var.Q;
                df9 adapter = o42Var.L.getAdapter();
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
                        if (O instanceof mx2) {
                            mx2 mx2Var2 = (mx2) O;
                            TLRPC.User user = mx2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = mx2Var2.i;
                                str4 = mx2Var2.j;
                            }
                            mx2Var = mx2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            mx2 mx2Var3 = new mx2();
                            String str7 = user2.first_name;
                            mx2Var3.i = str7;
                            String str8 = user2.last_name;
                            mx2Var3.j = str8;
                            mx2Var3.e.add(user2.phone);
                            mx2Var3.m = user2;
                            mx2Var = mx2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        cf8 cf8Var = new cf8(o42Var.d.k1, mx2Var, null, null, null, null, str, str2, ewbVar4);
                        cf8Var.A1 = new a42(o42Var);
                        cf8Var.show();
                        break;
                    } else {
                        o42Var.d0((n42) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((of2) this.b).k0((Context) this.c, view, i);
                break;
            case 11:
                if3 if3Var = (if3) this.b;
                e eVar3 = (e) this.c;
                lg2 lg2Var = (lg2) if3Var.c.d.get(i);
                iwb i22 = lg2Var.a.i(if3Var.r);
                mxb mxbVar = lg2Var.a.c;
                if (mxbVar == null) {
                    str5 = null;
                } else {
                    str5 = mxbVar.b;
                    if (str5 == null) {
                        str5 = mxbVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    mxb mxbVar2 = lg2Var.a.c;
                    if (mxbVar2 != null && (str6 = mxbVar2.b) == null) {
                        str6 = mxbVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i22 == null) {
                            TLRPC.TL_theme tL_theme = ((o14) lg2Var.a.f.get(if3Var.r)).b;
                            iwb P0 = jwb.P0(jwb.q0(tL_theme.settings.get(((o14) lg2Var.a.f.get(if3Var.r)).d)));
                            if (P0 != null) {
                                hwb hwbVar = (hwb) P0.d0.get(tL_theme.id);
                                if (hwbVar == null) {
                                    hwbVar = P0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = hwbVar.a;
                                P0.u(i3);
                            }
                            i22 = P0;
                        }
                        jwb.K1(i22, false, i3, view);
                        if3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = if3Var.c.d.size();
                            kg2Var = if3Var.c;
                            if (i4 < size) {
                                kg2Var.E(if3Var.h);
                                for (int i23 = 0; i23 < if3Var.a.getChildCount(); i23++) {
                                    jzb jzbVar = (jzb) if3Var.a.getChildAt(i23);
                                    if (jzbVar != view && (hubVar = jzbVar.K) != null) {
                                        am.r(hubVar);
                                        jzbVar.K.run();
                                    }
                                }
                                ((jzb) view).e();
                                if (i22 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((if3Var.n == 1 || i22.o()) ? "lastDarkTheme" : "lastDayTheme", i22.k());
                                    edit.commit();
                                }
                                jwb.M1(eVar3);
                                break;
                            } else {
                                ((lg2) kg2Var.d.get(i4)).d = i4 == if3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((o14) lg2Var.a.f.get(if3Var.r)).e;
                if (i22 == null) {
                }
                jwb.K1(i22, false, i3, view);
                if3Var.h = i;
                i4 = 0;
                while (true) {
                    size = if3Var.c.d.size();
                    kg2Var = if3Var.c;
                    if (i4 < size) {
                    }
                    ((lg2) kg2Var.d.get(i4)).d = i4 == if3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((dx3) this.b).e0((Context) this.c, i);
                break;
            case 13:
                ((ei5) this.b).q0((Context) this.c, view, i);
                break;
            case 14:
                p16 p16Var = (p16) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                l16 l16Var = p16Var.l1;
                ArrayList arrayList3 = p16Var.o1;
                if (!p16Var.w1 && arrayList3.get(i) != p16Var.s1) {
                    p16Var.s1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof mi5;
                    if (z4) {
                        ((mi5) view).c(true, true);
                    } else if (view instanceof jma) {
                        ((jma) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = l16Var.getChildCount();
                    for (int i24 = 0; i24 < childCount; i24++) {
                        View childAt2 = l16Var.getChildAt(i24);
                        if (childAt2 != view) {
                            if (z4) {
                                ((mi5) childAt2).c(false, true);
                            } else if (view instanceof jma) {
                                ((jma) childAt2).b(false, true);
                            }
                        }
                    }
                    if (p16Var.r1 != 0) {
                        p16Var.B0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                zp6 zp6Var = (zp6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = zp6Var.l0;
                if (i == zp6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(zp6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        li7.s1(djc.t0).j4(user3, false, false);
                        zp6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == zp6Var.y) {
                    ob6 ob6Var = new ob6(0, zp6Var.n);
                    ob6Var.T = zp6Var.t0;
                    zp6Var.presentFragment(ob6Var);
                    break;
                } else {
                    int i25 = zp6Var.E;
                    if (i < i25 || i >= zp6Var.F) {
                        int i26 = zp6Var.I;
                        if (i < i26 || i >= zp6Var.J) {
                            if (i == zp6Var.O) {
                                if (!zp6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(zp6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = jh6.M0(2131751534, null);
                                    alertDialog$Builder2.a.U = jh6.M0(2131751535, null);
                                    alertDialog$Builder2.j(jh6.M0(2131751557, null), new np6(zp6Var));
                                    alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                                    zp6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i27 = zp6Var.V;
                                if (i >= i27 && i < zp6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) zp6Var.n0.get(i - i27);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        zp6Var.getMessagesController().j4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    zp6 zp6Var2 = new zp6(zp6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    zp6Var2.n0(zp6Var.d, null);
                                    zp6Var.presentFragment(zp6Var2);
                                    break;
                                }
                            }
                        } else {
                            ny5 ny5Var = new ny5(context2, (TLRPC.TL_chatInviteExported) zp6Var.k0.get(i - i26), zp6Var.d, hashMap, zp6Var, zp6Var.n, false, zp6Var.h);
                            zp6Var.m0 = ny5Var;
                            ny5Var.show();
                            break;
                        }
                    } else {
                        ny5 ny5Var2 = new ny5(context2, (TLRPC.TL_chatInviteExported) zp6Var.j0.get(i - i25), zp6Var.d, hashMap, zp6Var, zp6Var.n, false, zp6Var.h);
                        zp6Var.m0 = ny5Var2;
                        ny5Var2.a2 = zp6Var.q0;
                        ny5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((hx7) this.b).f0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).D0((Context) this.c, view, i);
                break;
            case 20:
                fd9 fd9Var = (fd9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = fd9Var.O1;
                if (view instanceof vaa) {
                    vaa vaaVar = (vaa) view;
                    if (vaaVar.getBoost().cooldown_until_date > 0) {
                        new m41(fd9Var.c, fd9Var.H0).G(R.raw.chats_infotip, 5, am.V2(jh6.G(xo0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(vaaVar.getBoost())) {
                            arrayList4.remove(vaaVar.getBoost());
                        } else {
                            arrayList4.add(vaaVar.getBoost());
                        }
                        vaaVar.c(arrayList4.contains(vaaVar.getBoost()), true);
                        fd9Var.T0(true);
                        fd9Var.S1.a(arrayList4, chat2);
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
                ((UsersSelectActivity) this.b).c0((Context) this.c, view, i);
                break;
        }
    }
}
