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
import java.util.regex.Pattern;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0 implements in9 {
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
        xe7 xe7Var = (xe7) this.b;
        ue7 ue7Var = (ue7) this.c;
        if (i == 0) {
            xe7Var.getClass();
            return;
        }
        ne7 adapter = xe7Var.getAdapter();
        if (adapter.A0 == null || adapter.l0) {
            int i2 = i - 1;
            Object J = xe7Var.getAdapter().J(i2);
            int i3 = xe7Var.getAdapter().b0;
            int i4 = xe7Var.getAdapter().c0;
            if (xe7Var.getAdapter().J != null && i2 == 1) {
                TLRPC.Chat chat = xe7Var.getAdapter().p0;
                if (chat == null && xe7Var.getAdapter().K0 != null) {
                    chat = xe7Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(xe7Var.getAdapter().J);
                if (chat != null) {
                    str = "@" + fh2.K(chat, false);
                } else {
                    str = "";
                }
                ue7Var.W(i3, i4, y50.k(sb, str, " "), false);
                return;
            }
            if (xe7Var.getAdapter().J != null && i2 == 0) {
                ue7Var.W(i3, i4, y50.k(new StringBuilder(), xe7Var.getAdapter().J, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof klb) {
                    ((klb) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                ue7Var.J(tL_document, qh7.V(tL_document), xe7Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = fh2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    ue7Var.W(i3, i4, jz6.n("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (lvc.p(user) != null) {
                    ue7Var.W(i3, i4, "@" + lvc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(pl4.q(lvc.k(user, false), " "));
                    spannableString.setSpan(new fsc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    ue7Var.W(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                ue7Var.W(i3, i4, J + " ", false);
            } else if (J instanceof e57) {
                String str2 = ((e57) J).a;
                ue7Var.X(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        ue7Var.W(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = ue7Var.E();
                        } catch (Exception e) {
                            rk4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = rn.e(yuc.w0, parseLong);
                        SpannableString spannableString2 = new SpannableString(qh7.V(e2));
                        spannableString2.setSpan(e2 != null ? new co(e2, fontMetricsInt) : new co(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        ue7Var.W(i3, i4, spannableString2, false);
                        xe7Var.o(false);
                    }
                }
                ue7Var.W(i3, i4, str2, true);
                xe7Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    ue7Var.t(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(xe7Var.getAdapter().V);
                xe7Var.U = arrayList;
                PhotoViewer.r0().U1(null, xe7Var.h, xe7Var.a);
                PhotoViewer.r0().p1(arrayList, xe7Var.getAdapter().M(i2), 3, false, xe7Var.V, null);
            }
        }
    }

    private final void b(int i, View view) {
        xy8 xy8Var = (xy8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = xy8Var.t1;
        sy8 sy8Var = xy8Var.l1;
        if (cn.G1(context)) {
            ArrayList arrayList = xy8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof w3c) {
                    int S = sy8Var.S(i) - 1;
                    int Q = sy8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    wy8 wy8Var = (wy8) xy8Var.v1.get(S);
                    if (Q != wy8Var.b() || hashSet.contains(wy8Var)) {
                        return;
                    }
                    if (wy8Var.e && wy8Var.f < wy8Var.b.size()) {
                        int min = Math.min(wy8Var.f + 50, wy8Var.b.size());
                        wy8Var.f = min;
                        if (min == wy8Var.b.size()) {
                            wy8Var.e = false;
                        }
                        xy8Var.z0(null);
                        sy8Var.X(true);
                        return;
                    }
                    hashSet.add(wy8Var);
                    TLMethod_messages_getPollVotes tLMethod_messages_getPollVotes = new TLMethod_messages_getPollVotes();
                    tLMethod_messages_getPollVotes.peer = xy8Var.s1;
                    tLMethod_messages_getPollVotes.id = xy8Var.q1.i1();
                    tLMethod_messages_getPollVotes.limit = 50;
                    tLMethod_messages_getPollVotes.option = wy8Var.d;
                    tLMethod_messages_getPollVotes.offset = wy8Var.c;
                    ConnectionsManager.getInstance(xy8Var.a).sendRequest(tLMethod_messages_getPollVotes, new ao7(xy8Var, wy8Var, (byte) 10));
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
                    xy8Var.dismiss();
                    e T = LaunchActivity.T();
                    if (T != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (T instanceof wx1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User j = ((wx1) T).j();
                                xy8Var.k1.getChildAt(0);
                                if (j != null && j.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.V3(i2);
                            } else {
                                TLRPC.Chat chat = ((wx1) T).e;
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
        mla mlaVar = (mla) this.b;
        nvb nvbVar = (nvb) this.c;
        e eVar = nvbVar.f;
        ila ilaVar = mlaVar.x;
        uka ukaVar = mlaVar.r;
        if (i < 0 || i >= ilaVar.c.size()) {
            return;
        }
        fla flaVar = (fla) ilaVar.c.get(i);
        TL_stories.StoryView storyView = flaVar.b;
        TL_stories.StoryReaction storyReaction = flaVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            nvbVar.L(ProfileActivity.m3(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(mlaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) flaVar.b).story, cpb.a(ukaVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            nvbVar.L(ProfileActivity.m3(im3.n(storyReaction.peer_id)));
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
            long n = im3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            nvbVar.L(new wx1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        lla llaVar = mlaVar.I;
        int i2 = 0;
        int i3 = -1;
        if (llaVar != null) {
            int size = llaVar.i.size();
            while (i2 < mlaVar.I.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) mlaVar.I.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = im3.n(tL_storyReactionPublicRepost.peer_id);
                    if (storyReaction2 == storyReaction) {
                        i3 = arrayList.size();
                    }
                    arrayList.add(storyItem);
                }
                i2++;
            }
            i2 = size;
        }
        if (i3 >= 0) {
            byte b = 1;
            if (arrayList.size() > 1) {
                mlaVar.K = new pob(mlaVar.w, arrayList);
                mlaVar.L = i2;
                lla llaVar2 = mlaVar.I;
                nvb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                Context context = mlaVar.getContext();
                pob pobVar = mlaVar.K;
                cpb a = cpb.a(ukaVar);
                a.e = new cka(llaVar2, b);
                createOverlayStoryViewer.G(context, i3, pobVar, a);
                return;
            }
        }
        mlaVar.K = null;
        eVar.createOverlayStoryViewer().J(mlaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, cpb.a(ukaVar));
    }

    private final void e(int i, View view) {
        zjc zjcVar = (zjc) this.b;
        yu1 yu1Var = (yu1) this.c;
        EditText editText = zjcVar.w;
        long a = ((vjc) zjcVar.s.c.get(i)).a();
        wx1 wx1Var = yu1Var.a;
        if (wx1Var.k8()) {
            wx1Var.Ga(a);
        } else {
            ykc ykcVar = wx1Var.k2;
            if (ykcVar != null) {
                ykcVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        zjcVar.d();
    }

    private final void f(int i, View view) {
        ync yncVar = (ync) this.b;
        z6c z6cVar = (z6c) this.c;
        yrc G = yncVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = yncVar.W1;
                if (charSequence == null || yncVar.V1) {
                    return;
                }
                cn.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (yuc.h(yncVar.a).p()) {
                    cq7.w1(yncVar.a).o4.L(0L, !r4.B(0L));
                    yncVar.dismiss();
                } else if (LaunchActivity.T() != null) {
                    new a19(13, z6cVar, yncVar.getContext()).show();
                }
            }
        }
    }

    private final void g(int i, View view) {
        String a0;
        String str;
        ewc ewcVar = (ewc) this.b;
        dwc dwcVar = (dwc) this.c;
        yrc G = ewcVar.S1.G(i - 1);
        if (G == null || !G.J(cwc.class) || G.e) {
            return;
        }
        boolean z = dwcVar.p;
        String str2 = dwcVar.d;
        int i2 = dwcVar.b;
        if (z) {
            return;
        }
        Object obj = G.H;
        if (obj == null) {
            if (!c.F(i2).R()) {
                fwc.j(dwcVar.o, "WALLET_UNAVAILABLE");
                return;
            }
            if (dwcVar.p) {
                return;
            }
            dwcVar.p = true;
            TLMethod_fragment_assignUsername tLMethod_fragment_assignUsername = new TLMethod_fragment_assignUsername();
            tLMethod_fragment_assignUsername.username = str2;
            Pattern pattern = fwc.a;
            ef efVar = new ef(3, dwcVar.f, dwcVar.a);
            efVar.setOnCancelListener(new bw0(dwcVar, ConnectionsManager.getInstance(i2).sendRequest(tLMethod_fragment_assignUsername, new g3b(dwcVar, efVar, (byte) 26), 1024), (byte) 10));
            efVar.r(300L);
            return;
        }
        TLObject tLObject = (TLObject) obj;
        cq7 w1 = cq7.w1(i2);
        long j = dwcVar.j;
        TLObject b2 = j == 0 ? null : j > 0 ? w1.b2(Long.valueOf(j)) : w1.O0(Long.valueOf(-j));
        String i3 = y50.i("@", str2);
        if (b2 != null || dwcVar.e.is_assigned_to_my_wallet) {
            String M0 = uo6.M0(2131750399, null);
            a0 = uo6.a0(null, null, 2131750400, i3, fwc.h(i2, b2), fwc.h(i2, tLObject));
            str = M0;
        } else {
            str = uo6.M0(2131750430, null);
            a0 = uo6.a0(null, null, 2131750431, i3, fwc.h(i2, tLObject));
        }
        fwc.b(dwcVar, tLObject, str, a0, new wbc((Object) dwcVar, (Object) tLObject, (byte) 28));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x07f3  */
    @Override // in9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        zl2 zl2Var;
        yrc G;
        int i2;
        Object O;
        e03 e03Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        yi2 yi2Var;
        tsb tsbVar;
        byte b = 15;
        byte b2 = 3;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                r0 r0Var = (r0) this.b;
                z6c z6cVar = (z6c) this.c;
                yrc G2 = r0Var.h2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, r0Var.getContext());
                    alertDialog$Builder.a.V = uo6.M0(2131754995, null);
                    alertDialog$Builder.a.X = uo6.M0(2131754994, null);
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(uo6.M0(2131751521, null), new l0(r0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                yq0 yq0Var = (yq0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = yq0Var.X1;
                if (view instanceof rzb) {
                    rzb rzbVar = (rzb) view;
                    int type = rzbVar.getType();
                    boolean z = rzbVar.e.h;
                    boolean z2 = !z;
                    rzbVar.setChecked(z2);
                    int i5 = rzb.P;
                    if (type == 0) {
                        yq0Var.r2 = z2;
                        yq0Var.b1(false, false);
                    } else if (type == 1) {
                        rzbVar.setDivider(z2);
                        yq0Var.q2 = z2;
                        yq0Var.b1(false, false);
                        jp0 jp0Var = yq0Var.a2;
                        int i6 = 0;
                        while (true) {
                            if (i6 < jp0Var.e.size()) {
                                ip0 ip0Var = (ip0) jp0Var.e.get(i6);
                                if (ip0Var.a == 15) {
                                    byte b3 = ip0Var.l;
                                    int i7 = rzb.P;
                                    if (b3 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            jp0Var.s(i8);
                                        } else {
                                            jp0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        yq0Var.a2.G();
                        boolean z3 = yq0Var.q2;
                        pq0 pq0Var = yq0Var.s2;
                        if (z3) {
                            cn.r(pq0Var);
                        } else {
                            cn.h3(pq0Var, 250L);
                        }
                    }
                }
                if (view instanceof ci0) {
                    if (view instanceof nq0) {
                        int selectedType = ((nq0) view).getSelectedType();
                        int i9 = nq0.w;
                        if (selectedType == 2) {
                            if (yq0Var.b2 == selectedType) {
                                zl2 zl2Var2 = yq0Var.l2;
                                if (zl2Var2 != null) {
                                    ((fka) zl2Var2.b).Y0(1, arrayList);
                                    ((bq0) zl2Var2.c).k1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                zl2 zl2Var3 = yq0Var.l2;
                                if (zl2Var3 != null) {
                                    ((fka) zl2Var3.b).Y0(1, arrayList);
                                    ((bq0) zl2Var3.c).k1.E(1);
                                }
                            } else {
                                yq0Var.c2 = selectedType;
                                yq0Var.b1(true, true);
                                yq0Var.a1(true);
                                yq0Var.S0();
                            }
                        }
                        yq0Var.b2 = selectedType;
                        yq0Var.b1(true, true);
                        yq0Var.a1(true);
                        yq0Var.S0();
                    } else {
                        ci0 ci0Var = (ci0) view;
                        un9 un9Var = yq0Var.m1;
                        if (ci0Var.b()) {
                            for (int i10 = 0; i10 < un9Var.getChildCount(); i10++) {
                                View childAt = un9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(ci0Var)) {
                                    ((ci0) childAt).c(childAt == ci0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof ee8) {
                    int selectedType2 = ((ee8) view).getSelectedType();
                    if (yq0Var.d2 == selectedType2 && (zl2Var = yq0Var.l2) != null) {
                        ((fka) zl2Var.b).Y0(3, yq0Var.Y1);
                        ((bq0) zl2Var.c).k1.E(1);
                    }
                    yq0Var.d2 = selectedType2;
                    yq0Var.b1(false, false);
                    break;
                } else if (view instanceof wy3) {
                    yq0Var.f2 = ((TLRPC.TL_premiumGiftCodeOption) ((wy3) view).getGifCode()).months;
                    yq0Var.b1(false, false);
                    yq0Var.a2.G();
                    break;
                } else if (view instanceof he3) {
                    Context context = eVar.getContext();
                    long j = yq0Var.g2;
                    qq0 qq0Var = new qq0(yq0Var);
                    z6c z6cVar2 = yq0Var.K0;
                    bl blVar = new bl(z6cVar2);
                    int i11 = blVar.b;
                    wvd wvdVar = new wvd(context, z6cVar2);
                    ((h01) wvdVar.b).x0 = false;
                    t58 t58Var = new t58(context, z6cVar2);
                    int i12 = blVar.a;
                    t58Var.setTextColor(i12);
                    t58Var.setTextOffset(cn.M(10.0f));
                    t58Var.setItemCount(5);
                    up0 up0Var = new up0(context, z6cVar2);
                    up0Var.setWrapSelectorWheel(true);
                    up0Var.setAllItemsCount(24);
                    up0Var.setItemCount(5);
                    up0Var.setTextColor(i12);
                    up0Var.setTextOffset(-cn.M(10.0f));
                    up0Var.setTag("HOUR");
                    vp0 vp0Var = new vp0(context, z6cVar2);
                    vp0Var.setWrapSelectorWheel(true);
                    vp0Var.setAllItemsCount(60);
                    vp0Var.setItemCount(5);
                    vp0Var.setTextColor(i12);
                    vp0Var.setTextOffset(-cn.M(34.0f));
                    fk fkVar = new fk(context, blVar, t58Var, up0Var, vp0Var);
                    fkVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    fkVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(uo6.M0(2131753242, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    yw2.t(textView, 1, 20.0f);
                    frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 16));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    fkVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    ac acVar = new ac(context, (byte) 12);
                    long f = cq7.w1(yuc.w0).r4.N0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(t58Var, eff.l(0.5f, 0, v28.s4));
                    t58Var.setMinValue(0);
                    t58Var.setMaxValue(i14 - 1);
                    t58Var.setWrapSelectorWheel(false);
                    t58Var.setTag("DAY");
                    t58Var.setFormatter(new op0(currentTimeMillis, calendar, i13, (byte) 0));
                    pp0 pp0Var = new pp0(fkVar, up0Var, vp0Var, i15, i16, t58Var);
                    t58Var.setOnValueChangedListener(pp0Var);
                    up0Var.setMinValue(0);
                    up0Var.setMaxValue(23);
                    linearLayout.addView(up0Var, eff.l(0.2f, 0, v28.s4));
                    up0Var.setFormatter(new oo0(c == true ? 1 : 0));
                    up0Var.setOnValueChangedListener(pp0Var);
                    vp0Var.setMinValue(0);
                    vp0Var.setMaxValue(11);
                    vp0Var.setValue(0);
                    vp0Var.setFormatter(new oo0((byte) 2));
                    linearLayout.addView(vp0Var, eff.l(0.3f, 0, v28.s4));
                    vp0Var.setOnValueChangedListener(pp0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        vp0Var.setValue(calendar.get(12) / 5);
                        up0Var.setValue(calendar.get(11));
                        t58Var.setValue(timeInMillis);
                        t58Var.getValue();
                        pp0Var.g(t58Var, t58Var.getValue());
                        up0Var.getValue();
                        pp0Var.g(up0Var, up0Var.getValue());
                    }
                    acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(blVar.g);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(cn.o());
                    acVar.setBackground(v6c.e(blVar.h, 8.0f));
                    acVar.setText(uo6.M0(2131753498, "BoostingConfirm"));
                    fkVar.addView(acVar, eff.t(-1, 48, 83, 16, 15, 16, 16));
                    acVar.setOnClickListener(new sh(calendar, t58Var, up0Var, vp0Var, qq0Var, wvdVar));
                    h01 h01Var = (h01) wvdVar.b;
                    h01Var.Q = fkVar;
                    h01Var.show();
                    h01Var.o0(i11);
                    h01Var.F(i11);
                    cn.p3(h01Var, mr2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof ra) {
                    zl2 zl2Var4 = yq0Var.l2;
                    if (zl2Var4 != null) {
                        ((fka) zl2Var4.b).Y0(2, yq0Var.W1);
                        ((bq0) zl2Var4.c).k1.E(1);
                        break;
                    }
                } else if (view instanceof rdb) {
                    TL_stars.TL_starsGiveawayOption option = ((rdb) view).getOption();
                    if (option != null) {
                        yq0Var.j2 = option.stars;
                        yq0Var.b1(true, true);
                        yq0Var.a1(true);
                        yq0Var.S0();
                        break;
                    }
                } else if (view instanceof mhb) {
                    yq0Var.e2 = true;
                    yq0Var.b1(true, true);
                    break;
                }
                break;
            case 2:
                ((jr0) this.b).M0((Context) this.c, view, i);
                break;
            case 3:
                fu0 fu0Var = (fu0) this.b;
                fj2 fj2Var = (fj2) this.c;
                jtc jtcVar = fu0Var.T1;
                if (jtcVar != null && (G = jtcVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof qoc) {
                        fj2Var.a(((qoc) obj).a);
                        fu0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((pj1) this.b).M0((Context) this.c, i);
                break;
            case 5:
                ((yk1) this.b).e1((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                lk1 lk1Var = (lk1) this.b;
                pk1 pk1Var = (pk1) this.c;
                yk1 yk1Var = lk1Var.c;
                int i17 = pk1Var.d;
                t7c t7cVar = pk1Var.b;
                tp7 tp7Var = cq7.w1(i17).K3;
                if (tp7Var != null) {
                    ArrayList arrayList2 = tp7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((sp7) arrayList2.get(i)).c;
                        yk1Var.f = i2;
                        yk1Var.m1(true);
                        yk1Var.p1(true);
                        yk1Var.q1();
                        if (view.getLeft() >= cn.M(24.0f) + t7cVar.getPaddingLeft()) {
                            t7cVar.C0(-((cn.M(48.0f) + t7cVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (t7cVar.getMeasuredWidth() - t7cVar.getPaddingRight()) - cn.M(24.0f)) {
                            t7cVar.C0(hd9.f(48.0f, t7cVar.getMeasuredWidth() - t7cVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                yk1Var.f = i2;
                yk1Var.m1(true);
                yk1Var.p1(true);
                yk1Var.q1();
                if (view.getLeft() >= cn.M(24.0f) + t7cVar.getPaddingLeft()) {
                }
                break;
            case 7:
                wx1 wx1Var = (wx1) this.b;
                TLObject tLObject = (TLObject) ((aj7) this.c).c.get(i);
                if (tLObject != null) {
                    wx1Var.S5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    wx1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                y42 y42Var = (y42) this.b;
                z6c z6cVar3 = (z6c) this.c;
                t32 t32Var = y42Var.F2;
                m42[] m42VarArr = y42Var.I1;
                e eVar2 = y42Var.n1;
                e R = eVar2 == null ? LaunchActivity.R() : eVar2;
                if (R != null && R.getParentActivity() != null) {
                    if (view instanceof o42) {
                        Activity parentActivity = R.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (y42Var.S2 || y42Var.T2 || !y42Var.K()) {
                                if (!y42Var.S2 && !y42Var.T2) {
                                    pb2 pb2Var = new pb2(1, y42Var, z6cVar3, y42Var.getContext());
                                    y42Var.X0 = pb2Var;
                                    y42Var.d1(pb2Var);
                                }
                                y42Var.d1(y42Var.s1);
                            }
                        } else if (intValue == 17) {
                            if (y42Var.F1 == null && (eVar2 instanceof wx1)) {
                                TLRPC.User j2 = ((wx1) eVar2).j();
                                if (y42.z0(j2)) {
                                    r72 r72Var = new r72(y42Var, y42Var.getContext(), y42Var.Q2, j2, z6cVar3);
                                    y42Var.F1 = r72Var;
                                    m42VarArr[11] = r72Var;
                                }
                            }
                            m42 m42Var = y42Var.F1;
                            if (m42Var != null) {
                                y42Var.d1(m42Var);
                            }
                        } else if (intValue == 3) {
                            if (y42Var.U2 || !y42Var.K()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    cn.X(y42Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                y42Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (y42Var.R2 || !y42Var.K()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    cn.X(y42Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                y42Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (y42Var.X2 || !y42Var.K()) {
                                if (y42Var.X2 && y42Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    cn.X(y42Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    y42Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((y42Var.X2 || !y42Var.K()) && cn.L1(eVar2)) {
                                if (y42Var.X2) {
                                    if (y42Var.x1 == null) {
                                        f82 f82Var = new f82(y42Var, y42Var.getContext(), z6cVar3, (y42Var.L0 || y42Var.Y2) ? false : true);
                                        y42Var.x1 = f82Var;
                                        m42VarArr[5] = f82Var;
                                        d82 d82Var = y42Var.y4;
                                        if (d82Var != null) {
                                            f82Var.setDelegate(d82Var);
                                        } else {
                                            f82Var.setDelegate(new b32(y42Var, b));
                                        }
                                    }
                                    y42Var.d1(y42Var.x1);
                                } else {
                                    pb2 pb2Var2 = new pb2(6, y42Var, z6cVar3, y42Var.getContext());
                                    y42Var.X0 = pb2Var2;
                                    y42Var.d1(pb2Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (y42Var.V2 || !y42Var.K()) {
                                if (y42Var.V2) {
                                    y42Var.f1(true, null);
                                } else {
                                    pb2 pb2Var3 = new pb2(9, y42Var, z6cVar3, y42Var.getContext());
                                    y42Var.X0 = pb2Var3;
                                    y42Var.d1(pb2Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (y42Var.B1 == null) {
                                ya2 ya2Var = new ya2(y42Var, y42Var.a, y42Var.getContext());
                                y42Var.B1 = ya2Var;
                                m42VarArr[7] = ya2Var;
                                ya2Var.setupBlurredSearchField(y42Var.N4);
                            }
                            y42Var.d1(y42Var.B1);
                        } else if (intValue == 12) {
                            if (y42Var.W2 || !y42Var.K()) {
                                if (y42Var.W2) {
                                    if (y42Var.w1 == null) {
                                        ta2 ta2Var = new ta2(y42Var, y42Var.getContext(), true, z6cVar3, null);
                                        y42Var.w1 = ta2Var;
                                        m42VarArr[12] = ta2Var;
                                        ta2Var.setDelegate(new b32(y42Var, (byte) 16));
                                    }
                                    y42Var.d1(y42Var.w1);
                                } else {
                                    pb2 pb2Var4 = new pb2(9, y42Var, z6cVar3, y42Var.getContext());
                                    y42Var.X0 = pb2Var4;
                                    y42Var.d1(pb2Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (y42Var.D1 == null) {
                                f72 f72Var = new f72(y42Var, y42Var.getContext(), z6cVar3, true);
                                y42Var.D1 = f72Var;
                                m42VarArr[8] = f72Var;
                                f72Var.setDelegate(y42Var.h3);
                            }
                            y42Var.d1(y42Var.D1);
                        } else if (intValue == 14) {
                            if (y42Var.C1 == null) {
                                f72 f72Var2 = new f72(y42Var, y42Var.getContext(), z6cVar3, false);
                                y42Var.C1 = f72Var2;
                                m42VarArr[9] = f72Var2;
                                f72Var2.setDelegate(y42Var.h3);
                            }
                            y42Var.d1(y42Var.C1);
                        } else if (intValue == 16) {
                            ob2 ob2Var = y42Var.E1;
                            if (ob2Var == null) {
                                ob2Var = new ob2(y42Var.Q2, y42Var, z6cVar3, y42Var.getContext());
                                y42Var.E1 = ob2Var;
                                m42VarArr[10] = ob2Var;
                            }
                            y42Var.d1(ob2Var);
                        } else if (view.getTag() instanceof Integer) {
                            y42Var.g3.I0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, y42Var.w0(), false, 0L);
                        }
                    } else if (view instanceof n42) {
                        n42 n42Var = (n42) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = n42Var.c;
                        if (tL_attachMenuBot == null) {
                            y42Var.g3.A0(n42Var.b);
                            y42Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            vjd.a(y42Var.getContext(), new uw1(y42Var, n42Var, b2), null);
                        } else {
                            y42Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = cn.M(70.0f);
                    int i18 = left - M;
                    if (i18 < 0) {
                        t32Var.C0(i18, 0, null);
                        break;
                    } else {
                        int i19 = right + M;
                        if (i19 > t32Var.getMeasuredWidth()) {
                            t32Var.C0(i19 - t32Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                l62 l62Var = (l62) this.b;
                z6c z6cVar4 = (z6c) this.c;
                f62 f62Var = l62Var.T;
                zn9 adapter = l62Var.O.getAdapter();
                h62 h62Var = l62Var.U;
                if (adapter == h62Var) {
                    O = h62Var.E(i);
                } else {
                    int S = f62Var.S(i);
                    int Q = f62Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        O = f62Var.O(S, Q);
                    }
                }
                if (O != null) {
                    if (l62Var.Q.isEmpty()) {
                        if (O instanceof e03) {
                            e03 e03Var2 = (e03) O;
                            TLRPC.User user = e03Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = e03Var2.i;
                                str4 = e03Var2.j;
                            }
                            e03Var = e03Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            e03 e03Var3 = new e03();
                            String str7 = user2.first_name;
                            e03Var3.i = str7;
                            String str8 = user2.last_name;
                            e03Var3.j = str8;
                            e03Var3.e.add(user2.phone);
                            e03Var3.m = user2;
                            e03Var = e03Var3;
                            str = str7;
                            str2 = str8;
                        }
                        mn8 mn8Var = new mn8(l62Var.d.n1, e03Var, null, null, null, null, str, str2, z6cVar4);
                        mn8Var.D1 = new x52(l62Var);
                        mn8Var.show();
                        break;
                    } else {
                        l62Var.d0((k62) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((bi2) this.b).q0((Context) this.c, view, i);
                break;
            case 11:
                wi3 wi3Var = (wi3) this.b;
                e eVar3 = (e) this.c;
                zi2 zi2Var = (zi2) wi3Var.c.d.get(i);
                c7c j3 = zi2Var.a.j(wi3Var.r);
                k8c k8cVar = zi2Var.a.c;
                if (k8cVar == null) {
                    str5 = null;
                } else {
                    str5 = k8cVar.b;
                    if (str5 == null) {
                        str5 = k8cVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    k8c k8cVar2 = zi2Var.a.c;
                    if (k8cVar2 != null && (str6 = k8cVar2.b) == null) {
                        str6 = k8cVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (j3 == null) {
                            TLRPC.TL_theme tL_theme = ((e64) zi2Var.a.f.get(wi3Var.r)).b;
                            c7c Q0 = d7c.Q0(d7c.p0(tL_theme.settings.get(((e64) zi2Var.a.f.get(wi3Var.r)).d)));
                            if (Q0 != null) {
                                b7c b7cVar = (b7c) Q0.g0.get(tL_theme.id);
                                if (b7cVar == null) {
                                    b7cVar = Q0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = b7cVar.a;
                                Q0.u(i3);
                            }
                            j3 = Q0;
                        }
                        d7c.K1(j3, false, i3, view);
                        wi3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = wi3Var.c.d.size();
                            yi2Var = wi3Var.c;
                            if (i4 < size) {
                                yi2Var.E(wi3Var.h);
                                for (int i20 = 0; i20 < wi3Var.a.getChildCount(); i20++) {
                                    jac jacVar = (jac) wi3Var.a.getChildAt(i20);
                                    if (jacVar != view && (tsbVar = jacVar.N) != null) {
                                        cn.r(tsbVar);
                                        jacVar.N.run();
                                    }
                                }
                                ((jac) view).e();
                                if (j3 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((wi3Var.n == 1 || j3.o()) ? "lastDarkTheme" : "lastDayTheme", j3.k());
                                    edit.commit();
                                }
                                d7c.M1(eVar3);
                                break;
                            } else {
                                ((zi2) yi2Var.d.get(i4)).d = i4 == wi3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((e64) zi2Var.a.f.get(wi3Var.r)).e;
                if (j3 == null) {
                }
                d7c.K1(j3, false, i3, view);
                wi3Var.h = i;
                i4 = 0;
                while (true) {
                    size = wi3Var.c.d.size();
                    yi2Var = wi3Var.c;
                    if (i4 < size) {
                    }
                    ((zi2) yi2Var.d.get(i4)).d = i4 == wi3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((m14) this.b).k0((Context) this.c, i);
                break;
            case 13:
                ((ap5) this.b).x0((Context) this.c, view, i);
                break;
            case 14:
                a96 a96Var = (a96) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                w86 w86Var = a96Var.o1;
                ArrayList arrayList3 = a96Var.r1;
                if (!a96Var.z1 && arrayList3.get(i) != a96Var.v1) {
                    a96Var.v1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof ip5;
                    if (z4) {
                        ((ip5) view).c(true, true);
                    } else if (view instanceof mwa) {
                        ((mwa) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = w86Var.getChildCount();
                    for (int i21 = 0; i21 < childCount; i21++) {
                        View childAt2 = w86Var.getChildAt(i21);
                        if (childAt2 != view) {
                            if (z4) {
                                ((ip5) childAt2).c(false, true);
                            } else if (view instanceof mwa) {
                                ((mwa) childAt2).b(false, true);
                            }
                        }
                    }
                    if (a96Var.u1 != 0) {
                        a96Var.C0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                nx6 nx6Var = (nx6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = nx6Var.o0;
                if (i == nx6Var.U) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(nx6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        cq7.w1(yuc.w0).o4(user3, false, false);
                        nx6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == nx6Var.y) {
                    aj6 aj6Var = new aj6(0, nx6Var.n);
                    aj6Var.W = nx6Var.w0;
                    nx6Var.presentFragment(aj6Var);
                    break;
                } else {
                    int i22 = nx6Var.H;
                    if (i < i22 || i >= nx6Var.I) {
                        int i23 = nx6Var.L;
                        if (i < i23 || i >= nx6Var.M) {
                            if (i == nx6Var.R) {
                                if (!nx6Var.g0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nx6Var.getParentActivity());
                                    alertDialog$Builder2.a.V = uo6.M0(2131751498, null);
                                    alertDialog$Builder2.a.X = uo6.M0(2131751499, null);
                                    alertDialog$Builder2.j(uo6.M0(2131751521, null), new bx6(nx6Var));
                                    alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                    nx6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i24 = nx6Var.Y;
                                if (i >= i24 && i < nx6Var.Z) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) nx6Var.q0.get(i - i24);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        nx6Var.getMessagesController().o4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    nx6 nx6Var2 = new nx6(nx6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    nx6Var2.t0(nx6Var.d, null);
                                    nx6Var.presentFragment(nx6Var2);
                                    break;
                                }
                            }
                        } else {
                            x56 x56Var = new x56(context2, (TLRPC.TL_chatInviteExported) nx6Var.n0.get(i - i23), nx6Var.d, hashMap, nx6Var, nx6Var.n, false, nx6Var.h);
                            nx6Var.p0 = x56Var;
                            x56Var.show();
                            break;
                        }
                    } else {
                        x56 x56Var2 = new x56(context2, (TLRPC.TL_chatInviteExported) nx6Var.m0.get(i - i22), nx6Var.d, hashMap, nx6Var, nx6Var.n, false, nx6Var.h);
                        nx6Var.p0 = x56Var2;
                        x56Var2.d2 = nx6Var.t0;
                        x56Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((m58) this.b).l0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).K0((Context) this.c, view, i);
                break;
            case 20:
                cm9 cm9Var = (cm9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = cm9Var.R1;
                if (view instanceof qka) {
                    qka qkaVar = (qka) view;
                    if (qkaVar.getBoost().cooldown_until_date > 0) {
                        new b61(cm9Var.c, cm9Var.K0).G(R.raw.chats_infotip, 5, cn.W2(uo6.G(mq0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(qkaVar.getBoost())) {
                            arrayList4.remove(qkaVar.getBoost());
                        } else {
                            arrayList4.add(qkaVar.getBoost());
                        }
                        qkaVar.c(arrayList4.contains(qkaVar.getBoost()), true);
                        cm9Var.U0(true);
                        cm9Var.V1.a(arrayList4, chat2);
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
