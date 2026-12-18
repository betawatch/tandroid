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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0 implements pm9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(int i, View view) {
        Paint.FontMetricsInt fontMetricsInt;
        String str;
        zd7 zd7Var = (zd7) this.b;
        wd7 wd7Var = (wd7) this.c;
        if (i == 0) {
            zd7Var.getClass();
            return;
        }
        pd7 adapter = zd7Var.getAdapter();
        if (adapter.A0 == null || adapter.l0) {
            int i2 = i - 1;
            Object J = zd7Var.getAdapter().J(i2);
            int i3 = zd7Var.getAdapter().b0;
            int i4 = zd7Var.getAdapter().c0;
            if (zd7Var.getAdapter().J != null && i2 == 1) {
                TLRPC.Chat chat = zd7Var.getAdapter().p0;
                if (chat == null && zd7Var.getAdapter().K0 != null) {
                    chat = zd7Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(zd7Var.getAdapter().J);
                if (chat != null) {
                    str = "@" + dg2.K(chat, false);
                } else {
                    str = "";
                }
                wd7Var.W(i3, i4, y40.k(sb, str, " "), false);
                return;
            }
            if (zd7Var.getAdapter().J != null && i2 == 0) {
                wd7Var.W(i3, i4, y40.k(new StringBuilder(), zd7Var.getAdapter().J, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof mkb) {
                    ((mkb) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                wd7Var.Q(tL_document, ug7.U(tL_document), zd7Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = dg2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    wd7Var.W(i3, i4, ny6.m("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (muc.p(user) != null) {
                    wd7Var.W(i3, i4, "@" + muc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(nk4.q(muc.k(user, false), " "));
                    spannableString.setSpan(new grc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    wd7Var.W(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                wd7Var.W(i3, i4, J + " ", false);
            } else if (J instanceof h47) {
                String str2 = ((h47) J).a;
                wd7Var.X(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        wd7Var.W(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = wd7Var.F();
                        } catch (Exception e) {
                            pj4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = rm.e(ztc.w0, parseLong);
                        SpannableString spannableString2 = new SpannableString(ug7.U(e2));
                        spannableString2.setSpan(e2 != null ? new cn(e2, fontMetricsInt) : new cn(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        wd7Var.W(i3, i4, spannableString2, false);
                        zd7Var.o(false);
                    }
                }
                wd7Var.W(i3, i4, str2, true);
                zd7Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    wd7Var.s(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(zd7Var.getAdapter().V);
                zd7Var.U = arrayList;
                PhotoViewer.q0().T1(null, zd7Var.h, zd7Var.a);
                PhotoViewer.q0().o1(arrayList, zd7Var.getAdapter().M(i2), 3, false, zd7Var.V, null);
            }
        }
    }

    private final void b(int i, View view) {
        jy8 jy8Var = (jy8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = jy8Var.t1;
        fy8 fy8Var = jy8Var.l1;
        if (cm.F1(context)) {
            ArrayList arrayList = jy8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof b3c) {
                    int S = fy8Var.S(i) - 1;
                    int Q = fy8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    iy8 iy8Var = (iy8) jy8Var.v1.get(S);
                    if (Q != iy8Var.b() || hashSet.contains(iy8Var)) {
                        return;
                    }
                    if (iy8Var.e && iy8Var.f < iy8Var.b.size()) {
                        int min = Math.min(iy8Var.f + 50, iy8Var.b.size());
                        iy8Var.f = min;
                        if (min == iy8Var.b.size()) {
                            iy8Var.e = false;
                        }
                        jy8Var.x0(null);
                        fy8Var.X(true);
                        return;
                    }
                    hashSet.add(iy8Var);
                    TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                    tL_messages_getPollVotes.peer = jy8Var.s1;
                    tL_messages_getPollVotes.id = jy8Var.q1.f1();
                    tL_messages_getPollVotes.limit = 50;
                    int i3 = tL_messages_getPollVotes.flags;
                    tL_messages_getPollVotes.option = iy8Var.d;
                    tL_messages_getPollVotes.flags = i3 | 3;
                    tL_messages_getPollVotes.offset = iy8Var.c;
                    ConnectionsManager.getInstance(jy8Var.a).sendRequest(tL_messages_getPollVotes, new ym7(jy8Var, iy8Var, (byte) 9));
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
                    jy8Var.dismiss();
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (S2 instanceof zw1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User j = ((zw1) S2).j();
                                jy8Var.k1.getChildAt(0);
                                if (j != null && j.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.Q3(i2);
                            } else {
                                TLRPC.Chat chat = ((zw1) S2).e;
                                if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                    i2 = 1;
                                }
                                profileActivity.Q3(i2);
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
        uka ukaVar = (uka) this.b;
        kub kubVar = (kub) this.c;
        e eVar = kubVar.f;
        qka qkaVar = ukaVar.x;
        cka ckaVar = ukaVar.r;
        if (i < 0 || i >= qkaVar.c.size()) {
            return;
        }
        nka nkaVar = (nka) qkaVar.c.get(i);
        TL_stories.StoryView storyView = nkaVar.b;
        TL_stories.StoryReaction storyReaction = nkaVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            kubVar.L(ProfileActivity.i3(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(ukaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) nkaVar.b).story, dob.a(ckaVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            kubVar.L(ProfileActivity.i3(gl3.n(storyReaction.peer_id)));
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
            long n = gl3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            kubVar.L(new zw1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        tka tkaVar = ukaVar.I;
        int i2 = 0;
        int i3 = -1;
        if (tkaVar != null) {
            int size = tkaVar.i.size();
            while (i2 < ukaVar.I.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) ukaVar.I.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = gl3.n(tL_storyReactionPublicRepost.peer_id);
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
            ukaVar.K = null;
            eVar.createOverlayStoryViewer().J(ukaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, dob.a(ckaVar));
            return;
        }
        ukaVar.K = new qnb(ukaVar.w, arrayList);
        ukaVar.L = i2;
        tka tkaVar2 = ukaVar.I;
        kub createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = ukaVar.getContext();
        qnb qnbVar = ukaVar.K;
        dob a = dob.a(ckaVar);
        a.e = new dp9((Object) tkaVar2, (byte) 29);
        createOverlayStoryViewer.G(context, i3, qnbVar, a);
    }

    private final void e(int i, View view) {
        fjc fjcVar = (fjc) this.b;
        cu1 cu1Var = (cu1) this.c;
        EditText editText = fjcVar.w;
        long a = ((bjc) fjcVar.s.c.get(i)).a();
        zw1 zw1Var = cu1Var.a;
        if (zw1Var.g8()) {
            zw1Var.Ca(a);
        } else {
            ekc ekcVar = zw1Var.j2;
            if (ekcVar != null) {
                ekcVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        fjcVar.d();
    }

    private final void f(int i, View view) {
        bnc bncVar = (bnc) this.b;
        f6c f6cVar = (f6c) this.c;
        zqc G = bncVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = bncVar.W1;
                if (charSequence == null || bncVar.V1) {
                    return;
                }
                cm.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (ztc.h(bncVar.a).p()) {
                    ep7.s1(bncVar.a).o4.L(0L, !r4.B(0L));
                    bncVar.dismiss();
                } else if (LaunchActivity.S() != null) {
                    new m09(13, f6cVar, bncVar.getContext()).show();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0359 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x080c  */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.view.View, s48] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.view.View, s48] */
    /* JADX WARN: Type inference failed for: r15v2, types: [android.view.View, s48, vo0] */
    /* JADX WARN: Type inference failed for: r23v1, types: [q48, qo0] */
    /* JADX WARN: Type inference failed for: r29v0, types: [android.view.ViewGroup, android.widget.LinearLayout, fj] */
    /* JADX WARN: Type inference failed for: r4v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    @Override // pm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        o97 o97Var;
        zqc G;
        int i2;
        Object O;
        dz2 dz2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        wh2 wh2Var;
        stb stbVar;
        byte b = 15;
        String str6 = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                r0 r0Var = (r0) this.b;
                f6c f6cVar = (f6c) this.c;
                zqc G2 = r0Var.h2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, r0Var.getContext());
                    alertDialog$Builder.a.V = on6.M0(2131754995, null);
                    alertDialog$Builder.a.X = on6.M0(2131754994, null);
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    alertDialog$Builder.j(on6.M0(2131751557, null), new l0(r0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                zp0 zp0Var = (zp0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = zp0Var.X1;
                if (view instanceof wyb) {
                    wyb wybVar = (wyb) view;
                    int type = wybVar.getType();
                    boolean z2 = wybVar.e.h;
                    boolean z3 = !z2;
                    wybVar.setChecked(z3);
                    int i5 = wyb.P;
                    if (type == 0) {
                        zp0Var.r2 = z3;
                        zp0Var.a1(false, false);
                    } else if (type == 1) {
                        wybVar.setDivider(z3);
                        zp0Var.q2 = z3;
                        zp0Var.a1(false, false);
                        ko0 ko0Var = zp0Var.a2;
                        int i6 = 0;
                        while (true) {
                            if (i6 < ko0Var.e.size()) {
                                jo0 jo0Var = (jo0) ko0Var.e.get(i6);
                                if (jo0Var.a == 15) {
                                    byte b2 = jo0Var.l;
                                    int i7 = wyb.P;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z2) {
                                            ko0Var.s(i8);
                                        } else {
                                            ko0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        zp0Var.a2.G();
                        boolean z4 = zp0Var.q2;
                        qp0 qp0Var = zp0Var.s2;
                        if (z4) {
                            cm.r(qp0Var);
                        } else {
                            cm.g3(qp0Var, 250L);
                        }
                    }
                }
                if (view instanceof bh0) {
                    if (view instanceof op0) {
                        int selectedType = ((op0) view).getSelectedType();
                        int i9 = op0.w;
                        if (selectedType == 2) {
                            if (zp0Var.b2 == selectedType) {
                                o97 o97Var2 = zp0Var.l2;
                                if (o97Var2 != null) {
                                    ((nja) o97Var2.a).X0(1, arrayList);
                                    ((cp0) o97Var2.b).k1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                o97 o97Var3 = zp0Var.l2;
                                if (o97Var3 != null) {
                                    ((nja) o97Var3.a).X0(1, arrayList);
                                    ((cp0) o97Var3.b).k1.E(1);
                                }
                            } else {
                                zp0Var.c2 = selectedType;
                                zp0Var.a1(true, true);
                                zp0Var.Z0(true);
                                zp0Var.R0();
                            }
                        }
                        zp0Var.b2 = selectedType;
                        zp0Var.a1(true, true);
                        zp0Var.Z0(true);
                        zp0Var.R0();
                    } else {
                        bh0 bh0Var = (bh0) view;
                        bn9 bn9Var = zp0Var.m1;
                        if (bh0Var.b()) {
                            for (int i10 = 0; i10 < bn9Var.getChildCount(); i10++) {
                                View childAt = bn9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(bh0Var)) {
                                    ((bh0) childAt).c(childAt == bh0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof pd8) {
                    int selectedType2 = ((pd8) view).getSelectedType();
                    if (zp0Var.d2 == selectedType2 && (o97Var = zp0Var.l2) != null) {
                        ((nja) o97Var.a).X0(3, zp0Var.Y1);
                        ((cp0) o97Var.b).k1.E(1);
                    }
                    zp0Var.d2 = selectedType2;
                    zp0Var.a1(false, false);
                    break;
                } else if (view instanceof qx3) {
                    zp0Var.f2 = ((TLRPC.TL_premiumGiftCodeOption) ((qx3) view).getGifCode()).months;
                    zp0Var.a1(false, false);
                    zp0Var.a2.G();
                    break;
                } else if (view instanceof fd3) {
                    Context context = eVar.getContext();
                    long j = zp0Var.g2;
                    rp0 rp0Var = new rp0(zp0Var);
                    f6c f6cVar2 = zp0Var.K0;
                    bk bkVar = new bk(f6cVar2);
                    int i11 = bkVar.b;
                    sud sudVar = new sud(context, f6cVar2);
                    ((jz0) sudVar.b).x0 = false;
                    ?? s48Var = new s48(context, f6cVar2);
                    int i12 = bkVar.a;
                    s48Var.setTextColor(i12);
                    s48Var.setTextOffset(cm.M(10.0f));
                    s48Var.setItemCount(5);
                    ?? vo0Var = new vo0(context, f6cVar2);
                    vo0Var.setWrapSelectorWheel(true);
                    vo0Var.setAllItemsCount(24);
                    vo0Var.setItemCount(5);
                    vo0Var.setTextColor(i12);
                    vo0Var.setTextOffset(-cm.M(10.0f));
                    vo0Var.setTag("HOUR");
                    wo0 wo0Var = new wo0(context, f6cVar2);
                    wo0Var.setWrapSelectorWheel(true);
                    wo0Var.setAllItemsCount(60);
                    wo0Var.setItemCount(5);
                    wo0Var.setTextColor(i12);
                    wo0Var.setTextOffset(-cm.M(34.0f));
                    ?? fjVar = new fj(context, bkVar, (s48) s48Var, (vo0) vo0Var, wo0Var);
                    fjVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    fjVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(on6.M0(2131753274, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    xv2.t(textView, 1, 20.0f);
                    frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 16));
                    ?? linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    fjVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    ac acVar = new ac(context, (byte) 12);
                    long f = ep7.s1(ztc.w0).q4.I0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(s48Var, zdf.l(0.5f, 0, v18.s4));
                    s48Var.setMinValue(0);
                    s48Var.setMaxValue(i14 - 1);
                    s48Var.setWrapSelectorWheel(false);
                    s48Var.setTag("DAY");
                    s48Var.setFormatter(new po0(currentTimeMillis, calendar, i13, (byte) 0));
                    ?? qo0Var = new qo0((fj) fjVar, (vo0) vo0Var, wo0Var, i15, i16, (s48) s48Var);
                    ?? r11 = wo0Var;
                    s48Var.setOnValueChangedListener(qo0Var);
                    vo0Var.setMinValue(0);
                    vo0Var.setMaxValue(23);
                    linearLayout.addView(vo0Var, zdf.l(0.2f, 0, v18.s4));
                    vo0Var.setFormatter(new pn0(z ? 1 : 0));
                    vo0Var.setOnValueChangedListener(qo0Var);
                    r11.setMinValue(0);
                    r11.setMaxValue(11);
                    r11.setValue(0);
                    r11.setFormatter(new pn0((byte) 2));
                    linearLayout.addView(r11, zdf.l(0.3f, 0, v18.s4));
                    r11.setOnValueChangedListener(qo0Var);
                    wo0 wo0Var2 = r11;
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        wo0 wo0Var3 = r11;
                        wo0Var3.setValue(calendar.get(12) / 5);
                        vo0Var.setValue(calendar.get(11));
                        s48Var.setValue(timeInMillis);
                        s48Var.getValue();
                        qo0Var.h(s48Var, s48Var.getValue());
                        vo0Var.getValue();
                        qo0Var.h(vo0Var, vo0Var.getValue());
                        wo0Var2 = wo0Var3;
                    }
                    acVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(bkVar.g);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(cm.o());
                    acVar.setBackground(b6c.e(bkVar.h, 8.0f));
                    acVar.setText(on6.M0(2131753530, "BoostingConfirm"));
                    fjVar.addView(acVar, zdf.t(-1, 48, 83, 16, 15, 16, 16));
                    acVar.setOnClickListener(new sg(calendar, s48Var, vo0Var, wo0Var2, rp0Var, sudVar));
                    jz0 jz0Var = (jz0) sudVar.b;
                    jz0Var.Q = fjVar;
                    jz0Var.show();
                    jz0Var.n0(i11);
                    jz0Var.E(i11);
                    cm.o3(jz0Var, lq2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof ra) {
                    o97 o97Var4 = zp0Var.l2;
                    if (o97Var4 != null) {
                        ((nja) o97Var4.a).X0(2, zp0Var.W1);
                        ((cp0) o97Var4.b).k1.E(1);
                        break;
                    }
                } else if (view instanceof tcb) {
                    TL_stars.TL_starsGiveawayOption option = ((tcb) view).getOption();
                    if (option != null) {
                        zp0Var.j2 = option.stars;
                        zp0Var.a1(true, true);
                        zp0Var.Z0(true);
                        zp0Var.R0();
                        break;
                    }
                } else if (view instanceof ogb) {
                    zp0Var.e2 = true;
                    zp0Var.a1(true, true);
                    break;
                }
                break;
            case 2:
                ((kq0) this.b).M0((Context) this.c, view, i);
                break;
            case 3:
                gt0 gt0Var = (gt0) this.b;
                di2 di2Var = (di2) this.c;
                ksc kscVar = gt0Var.T1;
                if (kscVar != null && (G = kscVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof tnc) {
                        di2Var.a(((tnc) obj).a);
                        gt0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((ti1) this.b).M0((Context) this.c, i);
                break;
            case 5:
                ((ck1) this.b).e1((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                pj1 pj1Var = (pj1) this.b;
                tj1 tj1Var = (tj1) this.c;
                ck1 ck1Var = pj1Var.c;
                int i17 = tj1Var.d;
                a7c a7cVar = tj1Var.b;
                vo7 vo7Var = ep7.s1(i17).K3;
                if (vo7Var != null) {
                    ArrayList arrayList2 = vo7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((uo7) arrayList2.get(i)).c;
                        ck1Var.f = i2;
                        ck1Var.m1(true);
                        ck1Var.p1(true);
                        ck1Var.q1();
                        if (view.getLeft() >= cm.M(24.0f) + a7cVar.getPaddingLeft()) {
                            a7cVar.C0(-((cm.M(48.0f) + a7cVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (a7cVar.getMeasuredWidth() - a7cVar.getPaddingRight()) - cm.M(24.0f)) {
                            a7cVar.C0(le9.g(48.0f, a7cVar.getMeasuredWidth() - a7cVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                ck1Var.f = i2;
                ck1Var.m1(true);
                ck1Var.p1(true);
                ck1Var.q1();
                if (view.getLeft() >= cm.M(24.0f) + a7cVar.getPaddingLeft()) {
                }
                break;
            case 7:
                zw1 zw1Var = (zw1) this.b;
                TLObject tLObject = (TLObject) ((di7) this.c).c.get(i);
                if (tLObject != null) {
                    zw1Var.S5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    zw1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                d42 d42Var = (d42) this.b;
                f6c f6cVar3 = (f6c) this.c;
                y22 y22Var = d42Var.F2;
                r32[] r32VarArr = d42Var.I1;
                e eVar2 = d42Var.n1;
                e Q = eVar2 == null ? LaunchActivity.Q() : eVar2;
                if (Q != null && Q.getParentActivity() != null) {
                    if (view instanceof t32) {
                        Activity parentActivity = Q.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (d42Var.S2 || d42Var.T2 || !d42Var.J()) {
                                if (!d42Var.S2 && !d42Var.T2) {
                                    ua2 ua2Var = new ua2(1, d42Var, f6cVar3, d42Var.getContext());
                                    d42Var.X0 = ua2Var;
                                    d42Var.d1(ua2Var);
                                }
                                d42Var.d1(d42Var.s1);
                            }
                        } else if (intValue == 17) {
                            if (d42Var.F1 == null && (eVar2 instanceof zw1)) {
                                TLRPC.User j2 = ((zw1) eVar2).j();
                                if (d42.y0(j2)) {
                                    w62 w62Var = new w62(d42Var, d42Var.getContext(), d42Var.Q2, j2, f6cVar3);
                                    d42Var.F1 = w62Var;
                                    r32VarArr[11] = w62Var;
                                }
                            }
                            w62 w62Var2 = d42Var.F1;
                            if (w62Var2 != null) {
                                d42Var.d1(w62Var2);
                            }
                        } else if (intValue == 3) {
                            if (d42Var.U2 || !d42Var.J()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    cm.X(d42Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                d42Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (d42Var.R2 || !d42Var.J()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    cm.X(d42Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                d42Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (d42Var.X2 || !d42Var.J()) {
                                if (d42Var.X2 && d42Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    cm.X(d42Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    d42Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((d42Var.X2 || !d42Var.J()) && cm.K1(eVar2)) {
                                if (d42Var.X2) {
                                    if (d42Var.x1 == null) {
                                        k72 k72Var = new k72(d42Var, d42Var.getContext(), f6cVar3, (d42Var.L0 || d42Var.Y2) ? false : true);
                                        d42Var.x1 = k72Var;
                                        r32VarArr[5] = k72Var;
                                        i72 i72Var = d42Var.y4;
                                        if (i72Var != null) {
                                            k72Var.setDelegate(i72Var);
                                        } else {
                                            k72Var.setDelegate(new g22(d42Var, b));
                                        }
                                    }
                                    d42Var.d1(d42Var.x1);
                                } else {
                                    ua2 ua2Var2 = new ua2(6, d42Var, f6cVar3, d42Var.getContext());
                                    d42Var.X0 = ua2Var2;
                                    d42Var.d1(ua2Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (d42Var.V2 || !d42Var.J()) {
                                if (d42Var.V2) {
                                    d42Var.f1(true, null);
                                } else {
                                    ua2 ua2Var3 = new ua2(9, d42Var, f6cVar3, d42Var.getContext());
                                    d42Var.X0 = ua2Var3;
                                    d42Var.d1(ua2Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (d42Var.B1 == null) {
                                da2 da2Var = new da2(d42Var, d42Var.a, d42Var.getContext());
                                d42Var.B1 = da2Var;
                                r32VarArr[7] = da2Var;
                                da2Var.setupBlurredSearchField(d42Var.N4);
                            }
                            d42Var.d1(d42Var.B1);
                        } else if (intValue == 12) {
                            if (d42Var.W2 || !d42Var.J()) {
                                if (d42Var.W2) {
                                    if (d42Var.w1 == null) {
                                        y92 y92Var = new y92(d42Var, d42Var.getContext(), true, f6cVar3, null);
                                        d42Var.w1 = y92Var;
                                        r32VarArr[12] = y92Var;
                                        y92Var.setDelegate(new g22(d42Var, (byte) 16));
                                    }
                                    d42Var.d1(d42Var.w1);
                                } else {
                                    ua2 ua2Var4 = new ua2(9, d42Var, f6cVar3, d42Var.getContext());
                                    d42Var.X0 = ua2Var4;
                                    d42Var.d1(ua2Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (d42Var.D1 == null) {
                                k62 k62Var = new k62(d42Var, d42Var.getContext(), f6cVar3, true);
                                d42Var.D1 = k62Var;
                                r32VarArr[8] = k62Var;
                                k62Var.setDelegate(d42Var.h3);
                            }
                            d42Var.d1(d42Var.D1);
                        } else if (intValue == 14) {
                            if (d42Var.C1 == null) {
                                k62 k62Var2 = new k62(d42Var, d42Var.getContext(), f6cVar3, false);
                                d42Var.C1 = k62Var2;
                                r32VarArr[9] = k62Var2;
                                k62Var2.setDelegate(d42Var.h3);
                            }
                            d42Var.d1(d42Var.C1);
                        } else if (intValue == 16) {
                            ta2 ta2Var = d42Var.E1;
                            if (ta2Var == null) {
                                ta2Var = new ta2(d42Var.Q2, d42Var, f6cVar3, d42Var.getContext());
                                d42Var.E1 = ta2Var;
                                r32VarArr[10] = ta2Var;
                            }
                            d42Var.d1(ta2Var);
                        } else if (view.getTag() instanceof Integer) {
                            d42Var.g3.G0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, d42Var.v0(), false, 0L);
                        }
                    } else if (view instanceof s32) {
                        s32 s32Var = (s32) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = s32Var.c;
                        if (tL_attachMenuBot == null) {
                            d42Var.g3.C0(s32Var.b);
                            d42Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            qid.a(d42Var.getContext(), new py1((Object) d42Var, (Object) s32Var, (byte) 2), null);
                        } else {
                            d42Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = cm.M(70.0f);
                    int i18 = left - M;
                    if (i18 < 0) {
                        y22Var.C0(i18, 0, null);
                        break;
                    } else {
                        int i19 = right + M;
                        if (i19 > y22Var.getMeasuredWidth()) {
                            y22Var.C0(i19 - y22Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                q52 q52Var = (q52) this.b;
                f6c f6cVar4 = (f6c) this.c;
                k52 k52Var = q52Var.T;
                gn9 adapter = q52Var.O.getAdapter();
                m52 m52Var = q52Var.U;
                if (adapter == m52Var) {
                    O = m52Var.E(i);
                } else {
                    int S = k52Var.S(i);
                    int Q2 = k52Var.Q(i);
                    if (Q2 >= 0 && S >= 0) {
                        O = k52Var.O(S, Q2);
                    }
                }
                if (O != null) {
                    if (q52Var.Q.isEmpty()) {
                        if (O instanceof dz2) {
                            dz2 dz2Var2 = (dz2) O;
                            TLRPC.User user = dz2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = dz2Var2.i;
                                str4 = dz2Var2.j;
                            }
                            dz2Var = dz2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            dz2 dz2Var3 = new dz2();
                            String str7 = user2.first_name;
                            dz2Var3.i = str7;
                            String str8 = user2.last_name;
                            dz2Var3.j = str8;
                            dz2Var3.e.add(user2.phone);
                            dz2Var3.m = user2;
                            dz2Var = dz2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        an8 an8Var = new an8(q52Var.d.n1, dz2Var, null, null, null, null, str, str2, f6cVar4);
                        an8Var.D1 = new c52(q52Var);
                        an8Var.show();
                        break;
                    } else {
                        q52Var.d0((p52) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((ah2) this.b).q0((Context) this.c, view, i);
                break;
            case 11:
                th3 th3Var = (th3) this.b;
                e eVar3 = (e) this.c;
                xh2 xh2Var = (xh2) th3Var.c.d.get(i);
                i6c i20 = xh2Var.a.i(th3Var.r);
                r7c r7cVar = xh2Var.a.c;
                if (r7cVar == null) {
                    str5 = null;
                } else {
                    str5 = r7cVar.b;
                    if (str5 == null) {
                        str5 = r7cVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    r7c r7cVar2 = xh2Var.a.c;
                    if (r7cVar2 != null && (str6 = r7cVar2.b) == null) {
                        str6 = r7cVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i20 == null) {
                            TLRPC.TL_theme tL_theme = ((z44) xh2Var.a.f.get(th3Var.r)).b;
                            i6c O0 = j6c.O0(j6c.o0(tL_theme.settings.get(((z44) xh2Var.a.f.get(th3Var.r)).d)));
                            if (O0 != null) {
                                h6c h6cVar = (h6c) O0.g0.get(tL_theme.id);
                                if (h6cVar == null) {
                                    h6cVar = O0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = h6cVar.a;
                                O0.u(i3);
                            }
                            i20 = O0;
                        }
                        j6c.J1(i20, false, i3, view);
                        th3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = th3Var.c.d.size();
                            wh2Var = th3Var.c;
                            if (i4 < size) {
                                wh2Var.E(th3Var.h);
                                for (int i21 = 0; i21 < th3Var.a.getChildCount(); i21++) {
                                    q9c q9cVar = (q9c) th3Var.a.getChildAt(i21);
                                    if (q9cVar != view && (stbVar = q9cVar.N) != null) {
                                        cm.r(stbVar);
                                        q9cVar.N.run();
                                    }
                                }
                                ((q9c) view).e();
                                if (i20 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((th3Var.n == 1 || i20.o()) ? "lastDarkTheme" : "lastDayTheme", i20.k());
                                    edit.commit();
                                }
                                j6c.L1(eVar3);
                                break;
                            } else {
                                ((xh2) wh2Var.d.get(i4)).d = i4 == th3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((z44) xh2Var.a.f.get(th3Var.r)).e;
                if (i20 == null) {
                }
                j6c.J1(i20, false, i3, view);
                th3Var.h = i;
                i4 = 0;
                while (true) {
                    size = th3Var.c.d.size();
                    wh2Var = th3Var.c;
                    if (i4 < size) {
                    }
                    ((xh2) wh2Var.d.get(i4)).d = i4 == th3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((h04) this.b).k0((Context) this.c, i);
                break;
            case 13:
                ((xn5) this.b).w0((Context) this.c, view, i);
                break;
            case 14:
                v76 v76Var = (v76) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                r76 r76Var = v76Var.o1;
                ArrayList arrayList3 = v76Var.r1;
                if (!v76Var.z1 && arrayList3.get(i) != v76Var.v1) {
                    v76Var.v1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z5 = view instanceof fo5;
                    if (z5) {
                        ((fo5) view).c(true, true);
                    } else if (view instanceof xva) {
                        ((xva) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = r76Var.getChildCount();
                    for (int i22 = 0; i22 < childCount; i22++) {
                        View childAt2 = r76Var.getChildAt(i22);
                        if (childAt2 != view) {
                            if (z5) {
                                ((fo5) childAt2).c(false, true);
                            } else if (view instanceof xva) {
                                ((xva) childAt2).b(false, true);
                            }
                        }
                    }
                    if (v76Var.u1 != 0) {
                        v76Var.B0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                fw6 fw6Var = (fw6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = fw6Var.o0;
                if (i == fw6Var.U) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(fw6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        ep7.s1(ztc.w0).j4(user3, false, false);
                        fw6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == fw6Var.y) {
                    th6 th6Var = new th6(0, fw6Var.n);
                    th6Var.W = fw6Var.w0;
                    fw6Var.presentFragment(th6Var);
                    break;
                } else {
                    int i23 = fw6Var.H;
                    if (i < i23 || i >= fw6Var.I) {
                        int i24 = fw6Var.L;
                        if (i < i24 || i >= fw6Var.M) {
                            if (i == fw6Var.R) {
                                if (!fw6Var.g0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(fw6Var.getParentActivity());
                                    alertDialog$Builder2.a.V = on6.M0(2131751534, null);
                                    alertDialog$Builder2.a.X = on6.M0(2131751535, null);
                                    alertDialog$Builder2.j(on6.M0(2131751557, null), new tv6(fw6Var));
                                    alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                    fw6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i25 = fw6Var.Y;
                                if (i >= i25 && i < fw6Var.Z) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) fw6Var.q0.get(i - i25);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        fw6Var.getMessagesController().j4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    fw6 fw6Var2 = new fw6(fw6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    fw6Var2.t0(fw6Var.d, null);
                                    fw6Var.presentFragment(fw6Var2);
                                    break;
                                }
                            }
                        } else {
                            r46 r46Var = new r46(context2, (TLRPC.TL_chatInviteExported) fw6Var.n0.get(i - i24), fw6Var.d, hashMap, fw6Var, fw6Var.n, false, fw6Var.h);
                            fw6Var.p0 = r46Var;
                            r46Var.show();
                            break;
                        }
                    } else {
                        r46 r46Var2 = new r46(context2, (TLRPC.TL_chatInviteExported) fw6Var.m0.get(i - i23), fw6Var.d, hashMap, fw6Var, fw6Var.n, false, fw6Var.h);
                        fw6Var.p0 = r46Var2;
                        r46Var2.d2 = fw6Var.t0;
                        r46Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((l48) this.b).l0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).K0((Context) this.c, view, i);
                break;
            case 20:
                il9 il9Var = (il9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = il9Var.R1;
                if (view instanceof yja) {
                    yja yjaVar = (yja) view;
                    if (yjaVar.getBoost().cooldown_until_date > 0) {
                        new d51(il9Var.c, il9Var.K0).G(R.raw.chats_infotip, 5, cm.V2(on6.G(np0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(yjaVar.getBoost())) {
                            arrayList4.remove(yjaVar.getBoost());
                        } else {
                            arrayList4.add(yjaVar.getBoost());
                        }
                        yjaVar.c(arrayList4.contains(yjaVar.getBoost()), true);
                        il9Var.T0(true);
                        il9Var.V1.a(arrayList4, chat2);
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
            case 24:
                pd4 pd4Var = (pd4) this.b;
                yuc yucVar = (yuc) this.c;
                if (i > 0) {
                    bvc.b(yucVar, ((ksc) pd4Var.T1).G(i - 1));
                    break;
                }
                break;
            default:
                ((UsersSelectActivity) this.b).i0((Context) this.c, view, i);
                break;
        }
    }
}
