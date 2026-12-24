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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0 implements io9 {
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
        mf7 mf7Var = (mf7) this.b;
        jf7 jf7Var = (jf7) this.c;
        if (i == 0) {
            mf7Var.getClass();
            return;
        }
        cf7 adapter = mf7Var.getAdapter();
        if (adapter.A0 == null || adapter.l0) {
            int i2 = i - 1;
            Object J = mf7Var.getAdapter().J(i2);
            int i3 = mf7Var.getAdapter().b0;
            int i4 = mf7Var.getAdapter().c0;
            if (mf7Var.getAdapter().J != null && i2 == 1) {
                TLRPC.Chat chat = mf7Var.getAdapter().p0;
                if (chat == null && mf7Var.getAdapter().K0 != null) {
                    chat = mf7Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(mf7Var.getAdapter().J);
                if (chat != null) {
                    str = "@" + hh2.K(chat, false);
                } else {
                    str = "";
                }
                jf7Var.W(i3, i4, y50.k(sb, str, " "), false);
                return;
            }
            if (mf7Var.getAdapter().J != null && i2 == 0) {
                jf7Var.W(i3, i4, y50.k(new StringBuilder(), mf7Var.getAdapter().J, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof jmb) {
                    ((jmb) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                jf7Var.J(tL_document, fi7.V(tL_document), mf7Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = hh2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    jf7Var.W(i3, i4, yz6.m("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (uwc.p(user) != null) {
                    jf7Var.W(i3, i4, "@" + uwc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(rl4.q(uwc.k(user, false), " "));
                    spannableString.setSpan(new otc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    jf7Var.W(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                jf7Var.W(i3, i4, J + " ", false);
            } else if (J instanceof t57) {
                String str2 = ((t57) J).a;
                jf7Var.X(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        jf7Var.W(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = jf7Var.E();
                        } catch (Exception e) {
                            tk4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = rn.e(hwc.w0, parseLong);
                        SpannableString spannableString2 = new SpannableString(fi7.V(e2));
                        spannableString2.setSpan(e2 != null ? new co(e2, fontMetricsInt) : new co(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        jf7Var.W(i3, i4, spannableString2, false);
                        mf7Var.o(false);
                    }
                }
                jf7Var.W(i3, i4, str2, true);
                mf7Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    jf7Var.t(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(mf7Var.getAdapter().V);
                mf7Var.U = arrayList;
                PhotoViewer.r0().U1(null, mf7Var.h, mf7Var.a);
                PhotoViewer.r0().p1(arrayList, mf7Var.getAdapter().M(i2), 3, false, mf7Var.V, null);
            }
        }
    }

    private final void b(int i, View view) {
        wz8 wz8Var = (wz8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = wz8Var.t1;
        sz8 sz8Var = wz8Var.l1;
        if (cn.G1(context)) {
            ArrayList arrayList = wz8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof c5c) {
                    int S = sz8Var.S(i) - 1;
                    int Q = sz8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    vz8 vz8Var = (vz8) wz8Var.v1.get(S);
                    if (Q != vz8Var.b() || hashSet.contains(vz8Var)) {
                        return;
                    }
                    if (vz8Var.e && vz8Var.f < vz8Var.b.size()) {
                        int min = Math.min(vz8Var.f + 50, vz8Var.b.size());
                        vz8Var.f = min;
                        if (min == vz8Var.b.size()) {
                            vz8Var.e = false;
                        }
                        wz8Var.z0(null);
                        sz8Var.X(true);
                        return;
                    }
                    hashSet.add(vz8Var);
                    TLMethod_messages_getPollVotes tLMethod_messages_getPollVotes = new TLMethod_messages_getPollVotes();
                    tLMethod_messages_getPollVotes.peer = wz8Var.s1;
                    tLMethod_messages_getPollVotes.id = wz8Var.q1.i1();
                    tLMethod_messages_getPollVotes.limit = 50;
                    tLMethod_messages_getPollVotes.option = vz8Var.d;
                    tLMethod_messages_getPollVotes.offset = vz8Var.c;
                    ConnectionsManager.getInstance(wz8Var.a).sendRequest(tLMethod_messages_getPollVotes, new al7(wz8Var, vz8Var, (byte) 11));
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
                    wz8Var.dismiss();
                    e T = LaunchActivity.T();
                    if (T != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (T instanceof yx1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User j = ((yx1) T).j();
                                wz8Var.k1.getChildAt(0);
                                if (j != null && j.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.V3(i2);
                            } else {
                                TLRPC.Chat chat = ((yx1) T).e;
                                if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                    i2 = 1;
                                }
                                profileActivity.V3(i2);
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
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        mma mmaVar = (mma) this.b;
        lwb lwbVar = (lwb) this.c;
        e eVar = lwbVar.f;
        ima imaVar = mmaVar.x;
        vla vlaVar = mmaVar.r;
        if (i < 0 || i >= imaVar.c.size()) {
            return;
        }
        fma fmaVar = (fma) imaVar.c.get(i);
        TL_stories.StoryView storyView = fmaVar.b;
        TL_stories.StoryReaction storyReaction = fmaVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            lwbVar.L(ProfileActivity.m3(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(mmaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) fmaVar.b).story, cqb.a(vlaVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            lwbVar.L(ProfileActivity.m3(km3.n(storyReaction.peer_id)));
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
            long n = km3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            lwbVar.L(new yx1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        lma lmaVar = mmaVar.I;
        int i2 = 0;
        int i3 = -1;
        if (lmaVar != null) {
            int size = lmaVar.i.size();
            while (i2 < mmaVar.I.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) mmaVar.I.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = km3.n(tL_storyReactionPublicRepost.peer_id);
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
            mmaVar.K = null;
            eVar.createOverlayStoryViewer().J(mmaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, cqb.a(vlaVar));
            return;
        }
        mmaVar.K = new opb(mmaVar.w, arrayList);
        mmaVar.L = i2;
        lma lmaVar2 = mmaVar.I;
        lwb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = mmaVar.getContext();
        opb opbVar = mmaVar.K;
        cqb a = cqb.a(vlaVar);
        a.e = new wka(lmaVar2, (byte) 2);
        createOverlayStoryViewer.G(context, i3, opbVar, a);
    }

    private final void e(int i, View view) {
        jlc jlcVar = (jlc) this.b;
        av1 av1Var = (av1) this.c;
        EditText editText = jlcVar.w;
        long a = ((flc) jlcVar.s.c.get(i)).a();
        yx1 yx1Var = av1Var.a;
        if (yx1Var.j8()) {
            yx1Var.Fa(a);
        } else {
            imc imcVar = yx1Var.k2;
            if (imcVar != null) {
                imcVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        jlcVar.d();
    }

    private final void f(int i, View view) {
        gpc gpcVar = (gpc) this.b;
        h8c h8cVar = (h8c) this.c;
        htc G = gpcVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = gpcVar.W1;
                if (charSequence == null || gpcVar.V1) {
                    return;
                }
                cn.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (hwc.h(gpcVar.a).p()) {
                    pq7.v1(gpcVar.a).o4.L(0L, !r4.B(0L));
                    gpcVar.dismiss();
                } else if (LaunchActivity.T() != null) {
                    new z19(13, h8cVar, gpcVar.getContext()).show();
                }
            }
        }
    }

    private final void g(int i, View view) {
        String a0;
        String str;
        mxc mxcVar = (mxc) this.b;
        lxc lxcVar = (lxc) this.c;
        byte b = 1;
        htc G = mxcVar.S1.G(i - 1);
        if (G == null || !G.J(kxc.class) || G.e) {
            return;
        }
        boolean z = lxcVar.p;
        String str2 = lxcVar.d;
        int i2 = lxcVar.b;
        if (z) {
            return;
        }
        Object obj = G.H;
        if (obj == null) {
            if (!c.F(i2).R()) {
                nxc.j(lxcVar.o, "WALLET_UNAVAILABLE");
                return;
            } else {
                if (lxcVar.p) {
                    return;
                }
                lxcVar.p = true;
                TLMethod_fragment_assignUsername tLMethod_fragment_assignUsername = new TLMethod_fragment_assignUsername();
                tLMethod_fragment_assignUsername.username = str2;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_fragment_assignUsername, new aka(lxcVar, (byte) 23), 1024);
                return;
            }
        }
        TLObject tLObject = (TLObject) obj;
        pq7 v1 = pq7.v1(i2);
        long j = lxcVar.j;
        TLObject a2 = j == 0 ? null : j > 0 ? v1.a2(Long.valueOf(j)) : v1.N0(Long.valueOf(-j));
        String i3 = y50.i("@", str2);
        if (a2 == null) {
            str = xo6.M0(2131750430, null);
            a0 = xo6.a0(null, null, 2131750431, i3, nxc.h(i2, tLObject));
        } else {
            String M0 = xo6.M0(2131750400, null);
            a0 = xo6.a0(null, null, 2131750401, i3, nxc.h(i2, a2), nxc.h(i2, tLObject));
            str = M0;
        }
        nxc.b(lxcVar, tLObject, str, a0, new fxc(lxcVar, tLObject, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x07f3  */
    @Override // io9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        bm2 bm2Var;
        htc G;
        int i2;
        Object O;
        g03 g03Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        aj2 aj2Var;
        vub vubVar;
        byte b = 15;
        byte b2 = 3;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                r0 r0Var = (r0) this.b;
                h8c h8cVar = (h8c) this.c;
                htc G2 = r0Var.h2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, r0Var.getContext());
                    alertDialog$Builder.a.V = xo6.M0(2131754995, null);
                    alertDialog$Builder.a.X = xo6.M0(2131754994, null);
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(xo6.M0(2131751521, null), new l0(r0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                zq0 zq0Var = (zq0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = zq0Var.X1;
                if (view instanceof y0c) {
                    y0c y0cVar = (y0c) view;
                    int type = y0cVar.getType();
                    boolean z = y0cVar.e.h;
                    boolean z2 = !z;
                    y0cVar.setChecked(z2);
                    int i5 = y0c.P;
                    if (type == 0) {
                        zq0Var.r2 = z2;
                        zq0Var.b1(false, false);
                    } else if (type == 1) {
                        y0cVar.setDivider(z2);
                        zq0Var.q2 = z2;
                        zq0Var.b1(false, false);
                        kp0 kp0Var = zq0Var.a2;
                        int i6 = 0;
                        while (true) {
                            if (i6 < kp0Var.e.size()) {
                                jp0 jp0Var = (jp0) kp0Var.e.get(i6);
                                if (jp0Var.a == 15) {
                                    byte b3 = jp0Var.l;
                                    int i7 = y0c.P;
                                    if (b3 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            kp0Var.s(i8);
                                        } else {
                                            kp0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        zq0Var.a2.G();
                        boolean z3 = zq0Var.q2;
                        qq0 qq0Var = zq0Var.s2;
                        if (z3) {
                            cn.r(qq0Var);
                        } else {
                            cn.h3(qq0Var, 250L);
                        }
                    }
                }
                if (view instanceof ci0) {
                    if (view instanceof oq0) {
                        int selectedType = ((oq0) view).getSelectedType();
                        int i9 = oq0.w;
                        if (selectedType == 2) {
                            if (zq0Var.b2 == selectedType) {
                                bm2 bm2Var2 = zq0Var.l2;
                                if (bm2Var2 != null) {
                                    ((gla) bm2Var2.b).Y0(1, arrayList);
                                    ((cq0) bm2Var2.c).k1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                bm2 bm2Var3 = zq0Var.l2;
                                if (bm2Var3 != null) {
                                    ((gla) bm2Var3.b).Y0(1, arrayList);
                                    ((cq0) bm2Var3.c).k1.E(1);
                                }
                            } else {
                                zq0Var.c2 = selectedType;
                                zq0Var.b1(true, true);
                                zq0Var.a1(true);
                                zq0Var.S0();
                            }
                        }
                        zq0Var.b2 = selectedType;
                        zq0Var.b1(true, true);
                        zq0Var.a1(true);
                        zq0Var.S0();
                    } else {
                        ci0 ci0Var = (ci0) view;
                        uo9 uo9Var = zq0Var.m1;
                        if (ci0Var.b()) {
                            for (int i10 = 0; i10 < uo9Var.getChildCount(); i10++) {
                                View childAt = uo9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(ci0Var)) {
                                    ((ci0) childAt).c(childAt == ci0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof ef8) {
                    int selectedType2 = ((ef8) view).getSelectedType();
                    if (zq0Var.d2 == selectedType2 && (bm2Var = zq0Var.l2) != null) {
                        ((gla) bm2Var.b).Y0(3, zq0Var.Y1);
                        ((cq0) bm2Var.c).k1.E(1);
                    }
                    zq0Var.d2 = selectedType2;
                    zq0Var.b1(false, false);
                    break;
                } else if (view instanceof yy3) {
                    zq0Var.f2 = ((TLRPC.TL_premiumGiftCodeOption) ((yy3) view).getGifCode()).months;
                    zq0Var.b1(false, false);
                    zq0Var.a2.G();
                    break;
                } else if (view instanceof je3) {
                    Context context = eVar.getContext();
                    long j = zq0Var.g2;
                    rq0 rq0Var = new rq0(zq0Var);
                    h8c h8cVar2 = zq0Var.K0;
                    bl blVar = new bl(h8cVar2);
                    int i11 = blVar.b;
                    fxd fxdVar = new fxd(context, h8cVar2);
                    ((i01) fxdVar.b).x0 = false;
                    h68 h68Var = new h68(context, h8cVar2);
                    int i12 = blVar.a;
                    h68Var.setTextColor(i12);
                    h68Var.setTextOffset(cn.M(10.0f));
                    h68Var.setItemCount(5);
                    vp0 vp0Var = new vp0(context, h8cVar2);
                    vp0Var.setWrapSelectorWheel(true);
                    vp0Var.setAllItemsCount(24);
                    vp0Var.setItemCount(5);
                    vp0Var.setTextColor(i12);
                    vp0Var.setTextOffset(-cn.M(10.0f));
                    vp0Var.setTag("HOUR");
                    wp0 wp0Var = new wp0(context, h8cVar2);
                    wp0Var.setWrapSelectorWheel(true);
                    wp0Var.setAllItemsCount(60);
                    wp0Var.setItemCount(5);
                    wp0Var.setTextColor(i12);
                    wp0Var.setTextOffset(-cn.M(34.0f));
                    fk fkVar = new fk(context, blVar, h68Var, vp0Var, wp0Var);
                    fkVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    fkVar.addView(frameLayout, mgf.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(xo6.M0(2131753242, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    ax2.t(textView, 1, 20.0f);
                    frameLayout.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 16));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    fkVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    ac acVar = new ac(context, (byte) 12);
                    long f = pq7.v1(hwc.w0).r4.N0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(h68Var, mgf.l(0.5f, 0, j38.s4));
                    h68Var.setMinValue(0);
                    h68Var.setMaxValue(i14 - 1);
                    h68Var.setWrapSelectorWheel(false);
                    h68Var.setTag("DAY");
                    h68Var.setFormatter(new pp0(currentTimeMillis, calendar, i13, (byte) 0));
                    qp0 qp0Var = new qp0(fkVar, vp0Var, wp0Var, i15, i16, h68Var);
                    h68Var.setOnValueChangedListener(qp0Var);
                    vp0Var.setMinValue(0);
                    vp0Var.setMaxValue(23);
                    linearLayout.addView(vp0Var, mgf.l(0.2f, 0, j38.s4));
                    vp0Var.setFormatter(new po0(c == true ? 1 : 0));
                    vp0Var.setOnValueChangedListener(qp0Var);
                    wp0Var.setMinValue(0);
                    wp0Var.setMaxValue(11);
                    wp0Var.setValue(0);
                    wp0Var.setFormatter(new po0((byte) 2));
                    linearLayout.addView(wp0Var, mgf.l(0.3f, 0, j38.s4));
                    wp0Var.setOnValueChangedListener(qp0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        wp0Var.setValue(calendar.get(12) / 5);
                        vp0Var.setValue(calendar.get(11));
                        h68Var.setValue(timeInMillis);
                        h68Var.getValue();
                        qp0Var.g(h68Var, h68Var.getValue());
                        vp0Var.getValue();
                        qp0Var.g(vp0Var, vp0Var.getValue());
                    }
                    acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(blVar.g);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(cn.o());
                    acVar.setBackground(d8c.e(blVar.h, 8.0f));
                    acVar.setText(xo6.M0(2131753498, "BoostingConfirm"));
                    fkVar.addView(acVar, mgf.t(-1, 48, 83, 16, 15, 16, 16));
                    acVar.setOnClickListener(new sh(calendar, h68Var, vp0Var, wp0Var, rq0Var, fxdVar));
                    i01 i01Var = (i01) fxdVar.b;
                    i01Var.Q = fkVar;
                    i01Var.show();
                    i01Var.o0(i11);
                    i01Var.F(i11);
                    cn.p3(i01Var, or2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof ra) {
                    bm2 bm2Var4 = zq0Var.l2;
                    if (bm2Var4 != null) {
                        ((gla) bm2Var4.b).Y0(2, zq0Var.W1);
                        ((cq0) bm2Var4.c).k1.E(1);
                        break;
                    }
                } else if (view instanceof qeb) {
                    TL_stars.TL_starsGiveawayOption option = ((qeb) view).getOption();
                    if (option != null) {
                        zq0Var.j2 = option.stars;
                        zq0Var.b1(true, true);
                        zq0Var.a1(true);
                        zq0Var.S0();
                        break;
                    }
                } else if (view instanceof lib) {
                    zq0Var.e2 = true;
                    zq0Var.b1(true, true);
                    break;
                }
                break;
            case 2:
                ((kr0) this.b).M0((Context) this.c, view, i);
                break;
            case 3:
                gu0 gu0Var = (gu0) this.b;
                hj2 hj2Var = (hj2) this.c;
                suc sucVar = gu0Var.T1;
                if (sucVar != null && (G = sucVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof zpc) {
                        hj2Var.a(((zpc) obj).a);
                        gu0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((rj1) this.b).M0((Context) this.c, i);
                break;
            case 5:
                ((al1) this.b).e1((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                nk1 nk1Var = (nk1) this.b;
                rk1 rk1Var = (rk1) this.c;
                al1 al1Var = nk1Var.c;
                int i17 = rk1Var.d;
                b9c b9cVar = rk1Var.b;
                gq7 gq7Var = pq7.v1(i17).K3;
                if (gq7Var != null) {
                    ArrayList arrayList2 = gq7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((fq7) arrayList2.get(i)).c;
                        al1Var.f = i2;
                        al1Var.m1(true);
                        al1Var.p1(true);
                        al1Var.q1();
                        if (view.getLeft() >= cn.M(24.0f) + b9cVar.getPaddingLeft()) {
                            b9cVar.C0(-((cn.M(48.0f) + b9cVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (b9cVar.getMeasuredWidth() - b9cVar.getPaddingRight()) - cn.M(24.0f)) {
                            b9cVar.C0(dg9.f(48.0f, b9cVar.getMeasuredWidth() - b9cVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                al1Var.f = i2;
                al1Var.m1(true);
                al1Var.p1(true);
                al1Var.q1();
                if (view.getLeft() >= cn.M(24.0f) + b9cVar.getPaddingLeft()) {
                }
                break;
            case 7:
                yx1 yx1Var = (yx1) this.b;
                TLObject tLObject = (TLObject) ((oj7) this.c).c.get(i);
                if (tLObject != null) {
                    yx1Var.S5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    yx1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                a52 a52Var = (a52) this.b;
                h8c h8cVar3 = (h8c) this.c;
                v32 v32Var = a52Var.F2;
                o42[] o42VarArr = a52Var.I1;
                e eVar2 = a52Var.n1;
                e R = eVar2 == null ? LaunchActivity.R() : eVar2;
                if (R != null && R.getParentActivity() != null) {
                    if (view instanceof q42) {
                        Activity parentActivity = R.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (a52Var.S2 || a52Var.T2 || !a52Var.K()) {
                                if (!a52Var.S2 && !a52Var.T2) {
                                    rb2 rb2Var = new rb2(1, a52Var, h8cVar3, a52Var.getContext());
                                    a52Var.X0 = rb2Var;
                                    a52Var.d1(rb2Var);
                                }
                                a52Var.d1(a52Var.s1);
                            }
                        } else if (intValue == 17) {
                            if (a52Var.F1 == null && (eVar2 instanceof yx1)) {
                                TLRPC.User j2 = ((yx1) eVar2).j();
                                if (a52.z0(j2)) {
                                    t72 t72Var = new t72(a52Var, a52Var.getContext(), a52Var.Q2, j2, h8cVar3);
                                    a52Var.F1 = t72Var;
                                    o42VarArr[11] = t72Var;
                                }
                            }
                            o42 o42Var = a52Var.F1;
                            if (o42Var != null) {
                                a52Var.d1(o42Var);
                            }
                        } else if (intValue == 3) {
                            if (a52Var.U2 || !a52Var.K()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    cn.X(a52Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                a52Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (a52Var.R2 || !a52Var.K()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    cn.X(a52Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                a52Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (a52Var.X2 || !a52Var.K()) {
                                if (a52Var.X2 && a52Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    cn.X(a52Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    a52Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((a52Var.X2 || !a52Var.K()) && cn.L1(eVar2)) {
                                if (a52Var.X2) {
                                    if (a52Var.x1 == null) {
                                        h82 h82Var = new h82(a52Var, a52Var.getContext(), h8cVar3, (a52Var.L0 || a52Var.Y2) ? false : true);
                                        a52Var.x1 = h82Var;
                                        o42VarArr[5] = h82Var;
                                        f82 f82Var = a52Var.y4;
                                        if (f82Var != null) {
                                            h82Var.setDelegate(f82Var);
                                        } else {
                                            h82Var.setDelegate(new d32(a52Var, b));
                                        }
                                    }
                                    a52Var.d1(a52Var.x1);
                                } else {
                                    rb2 rb2Var2 = new rb2(6, a52Var, h8cVar3, a52Var.getContext());
                                    a52Var.X0 = rb2Var2;
                                    a52Var.d1(rb2Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (a52Var.V2 || !a52Var.K()) {
                                if (a52Var.V2) {
                                    a52Var.f1(true, null);
                                } else {
                                    rb2 rb2Var3 = new rb2(9, a52Var, h8cVar3, a52Var.getContext());
                                    a52Var.X0 = rb2Var3;
                                    a52Var.d1(rb2Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (a52Var.B1 == null) {
                                ab2 ab2Var = new ab2(a52Var, a52Var.a, a52Var.getContext());
                                a52Var.B1 = ab2Var;
                                o42VarArr[7] = ab2Var;
                                ab2Var.setupBlurredSearchField(a52Var.N4);
                            }
                            a52Var.d1(a52Var.B1);
                        } else if (intValue == 12) {
                            if (a52Var.W2 || !a52Var.K()) {
                                if (a52Var.W2) {
                                    if (a52Var.w1 == null) {
                                        va2 va2Var = new va2(a52Var, a52Var.getContext(), true, h8cVar3, null);
                                        a52Var.w1 = va2Var;
                                        o42VarArr[12] = va2Var;
                                        va2Var.setDelegate(new d32(a52Var, (byte) 16));
                                    }
                                    a52Var.d1(a52Var.w1);
                                } else {
                                    rb2 rb2Var4 = new rb2(9, a52Var, h8cVar3, a52Var.getContext());
                                    a52Var.X0 = rb2Var4;
                                    a52Var.d1(rb2Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (a52Var.D1 == null) {
                                h72 h72Var = new h72(a52Var, a52Var.getContext(), h8cVar3, true);
                                a52Var.D1 = h72Var;
                                o42VarArr[8] = h72Var;
                                h72Var.setDelegate(a52Var.h3);
                            }
                            a52Var.d1(a52Var.D1);
                        } else if (intValue == 14) {
                            if (a52Var.C1 == null) {
                                h72 h72Var2 = new h72(a52Var, a52Var.getContext(), h8cVar3, false);
                                a52Var.C1 = h72Var2;
                                o42VarArr[9] = h72Var2;
                                h72Var2.setDelegate(a52Var.h3);
                            }
                            a52Var.d1(a52Var.C1);
                        } else if (intValue == 16) {
                            qb2 qb2Var = a52Var.E1;
                            if (qb2Var == null) {
                                qb2Var = new qb2(a52Var.Q2, a52Var, h8cVar3, a52Var.getContext());
                                a52Var.E1 = qb2Var;
                                o42VarArr[10] = qb2Var;
                            }
                            a52Var.d1(qb2Var);
                        } else if (view.getTag() instanceof Integer) {
                            a52Var.g3.J0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, a52Var.w0(), false, 0L);
                        }
                    } else if (view instanceof p42) {
                        p42 p42Var = (p42) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = p42Var.c;
                        if (tL_attachMenuBot == null) {
                            a52Var.g3.B0(p42Var.b);
                            a52Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            fld.a(a52Var.getContext(), new ww1(a52Var, p42Var, b2), null);
                        } else {
                            a52Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = cn.M(70.0f);
                    int i18 = left - M;
                    if (i18 < 0) {
                        v32Var.C0(i18, 0, null);
                        break;
                    } else {
                        int i19 = right + M;
                        if (i19 > v32Var.getMeasuredWidth()) {
                            v32Var.C0(i19 - v32Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                n62 n62Var = (n62) this.b;
                h8c h8cVar4 = (h8c) this.c;
                h62 h62Var = n62Var.T;
                zo9 adapter = n62Var.O.getAdapter();
                j62 j62Var = n62Var.U;
                if (adapter == j62Var) {
                    O = j62Var.E(i);
                } else {
                    int S = h62Var.S(i);
                    int Q = h62Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        O = h62Var.O(S, Q);
                    }
                }
                if (O != null) {
                    if (n62Var.Q.isEmpty()) {
                        if (O instanceof g03) {
                            g03 g03Var2 = (g03) O;
                            TLRPC.User user = g03Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = g03Var2.i;
                                str4 = g03Var2.j;
                            }
                            g03Var = g03Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            g03 g03Var3 = new g03();
                            String str7 = user2.first_name;
                            g03Var3.i = str7;
                            String str8 = user2.last_name;
                            g03Var3.j = str8;
                            g03Var3.e.add(user2.phone);
                            g03Var3.m = user2;
                            g03Var = g03Var3;
                            str = str7;
                            str2 = str8;
                        }
                        mo8 mo8Var = new mo8(n62Var.d.n1, g03Var, null, null, null, null, str, str2, h8cVar4);
                        mo8Var.D1 = new z52(n62Var);
                        mo8Var.show();
                        break;
                    } else {
                        n62Var.d0((m62) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((di2) this.b).q0((Context) this.c, view, i);
                break;
            case 11:
                yi3 yi3Var = (yi3) this.b;
                e eVar3 = (e) this.c;
                bj2 bj2Var = (bj2) yi3Var.c.d.get(i);
                k8c j3 = bj2Var.a.j(yi3Var.r);
                s9c s9cVar = bj2Var.a.c;
                if (s9cVar == null) {
                    str5 = null;
                } else {
                    str5 = s9cVar.b;
                    if (str5 == null) {
                        str5 = s9cVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    s9c s9cVar2 = bj2Var.a.c;
                    if (s9cVar2 != null && (str6 = s9cVar2.b) == null) {
                        str6 = s9cVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (j3 == null) {
                            TLRPC.TL_theme tL_theme = ((g64) bj2Var.a.f.get(yi3Var.r)).b;
                            k8c Q0 = l8c.Q0(l8c.p0(tL_theme.settings.get(((g64) bj2Var.a.f.get(yi3Var.r)).d)));
                            if (Q0 != null) {
                                j8c j8cVar = (j8c) Q0.g0.get(tL_theme.id);
                                if (j8cVar == null) {
                                    j8cVar = Q0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = j8cVar.a;
                                Q0.u(i3);
                            }
                            j3 = Q0;
                        }
                        l8c.K1(j3, false, i3, view);
                        yi3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = yi3Var.c.d.size();
                            aj2Var = yi3Var.c;
                            if (i4 < size) {
                                aj2Var.E(yi3Var.h);
                                for (int i20 = 0; i20 < yi3Var.a.getChildCount(); i20++) {
                                    sbc sbcVar = (sbc) yi3Var.a.getChildAt(i20);
                                    if (sbcVar != view && (vubVar = sbcVar.N) != null) {
                                        cn.r(vubVar);
                                        sbcVar.N.run();
                                    }
                                }
                                ((sbc) view).e();
                                if (j3 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((yi3Var.n == 1 || j3.o()) ? "lastDarkTheme" : "lastDayTheme", j3.k());
                                    edit.commit();
                                }
                                l8c.M1(eVar3);
                                break;
                            } else {
                                ((bj2) aj2Var.d.get(i4)).d = i4 == yi3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((g64) bj2Var.a.f.get(yi3Var.r)).e;
                if (j3 == null) {
                }
                l8c.K1(j3, false, i3, view);
                yi3Var.h = i;
                i4 = 0;
                while (true) {
                    size = yi3Var.c.d.size();
                    aj2Var = yi3Var.c;
                    if (i4 < size) {
                    }
                    ((bj2) aj2Var.d.get(i4)).d = i4 == yi3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((o14) this.b).k0((Context) this.c, i);
                break;
            case 13:
                ((ep5) this.b).x0((Context) this.c, view, i);
                break;
            case 14:
                d96 d96Var = (d96) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                z86 z86Var = d96Var.o1;
                ArrayList arrayList3 = d96Var.r1;
                if (!d96Var.z1 && arrayList3.get(i) != d96Var.v1) {
                    d96Var.v1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof mp5;
                    if (z4) {
                        ((mp5) view).c(true, true);
                    } else if (view instanceof mxa) {
                        ((mxa) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = z86Var.getChildCount();
                    for (int i21 = 0; i21 < childCount; i21++) {
                        View childAt2 = z86Var.getChildAt(i21);
                        if (childAt2 != view) {
                            if (z4) {
                                ((mp5) childAt2).c(false, true);
                            } else if (view instanceof mxa) {
                                ((mxa) childAt2).b(false, true);
                            }
                        }
                    }
                    if (d96Var.u1 != 0) {
                        d96Var.C0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                qx6 qx6Var = (qx6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = qx6Var.o0;
                if (i == qx6Var.U) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(qx6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        pq7.v1(hwc.w0).n4(user3, false, false);
                        qx6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == qx6Var.y) {
                    cj6 cj6Var = new cj6(0, qx6Var.n);
                    cj6Var.W = qx6Var.w0;
                    qx6Var.presentFragment(cj6Var);
                    break;
                } else {
                    int i22 = qx6Var.H;
                    if (i < i22 || i >= qx6Var.I) {
                        int i23 = qx6Var.L;
                        if (i < i23 || i >= qx6Var.M) {
                            if (i == qx6Var.R) {
                                if (!qx6Var.g0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(qx6Var.getParentActivity());
                                    alertDialog$Builder2.a.V = xo6.M0(2131751498, null);
                                    alertDialog$Builder2.a.X = xo6.M0(2131751499, null);
                                    alertDialog$Builder2.j(xo6.M0(2131751521, null), new dx6(qx6Var));
                                    alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                    qx6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i24 = qx6Var.Y;
                                if (i >= i24 && i < qx6Var.Z) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) qx6Var.q0.get(i - i24);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        qx6Var.getMessagesController().n4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    qx6 qx6Var2 = new qx6(qx6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    qx6Var2.t0(qx6Var.d, null);
                                    qx6Var.presentFragment(qx6Var2);
                                    break;
                                }
                            }
                        } else {
                            a66 a66Var = new a66(context2, (TLRPC.TL_chatInviteExported) qx6Var.n0.get(i - i23), qx6Var.d, hashMap, qx6Var, qx6Var.n, false, qx6Var.h);
                            qx6Var.p0 = a66Var;
                            a66Var.show();
                            break;
                        }
                    } else {
                        a66 a66Var2 = new a66(context2, (TLRPC.TL_chatInviteExported) qx6Var.m0.get(i - i22), qx6Var.d, hashMap, qx6Var, qx6Var.n, false, qx6Var.h);
                        qx6Var.p0 = a66Var2;
                        a66Var2.d2 = qx6Var.t0;
                        a66Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((a68) this.b).l0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).K0((Context) this.c, view, i);
                break;
            case 20:
                cn9 cn9Var = (cn9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = cn9Var.R1;
                if (view instanceof rla) {
                    rla rlaVar = (rla) view;
                    if (rlaVar.getBoost().cooldown_until_date > 0) {
                        new d61(cn9Var.c, cn9Var.K0).G(R.raw.chats_infotip, 5, cn.W2(xo6.G(nq0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(rlaVar.getBoost())) {
                            arrayList4.remove(rlaVar.getBoost());
                        } else {
                            arrayList4.add(rlaVar.getBoost());
                        }
                        rlaVar.c(arrayList4.contains(rlaVar.getBoost()), true);
                        cn9Var.U0(true);
                        cn9Var.V1.a(arrayList4, chat2);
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
                g(i, view);
                break;
            default:
                ((UsersSelectActivity) this.b).i0((Context) this.c, view, i);
                break;
        }
    }
}
