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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0 implements co9 {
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
        df7 df7Var = (df7) this.b;
        bf7 bf7Var = (bf7) this.c;
        if (i == 0) {
            df7Var.getClass();
            return;
        }
        ue7 adapter = df7Var.getAdapter();
        if (adapter.A0 == null || adapter.l0) {
            int i2 = i - 1;
            Object J = df7Var.getAdapter().J(i2);
            int i3 = df7Var.getAdapter().b0;
            int i4 = df7Var.getAdapter().c0;
            if (df7Var.getAdapter().J != null && i2 == 1) {
                TLRPC.Chat chat = df7Var.getAdapter().p0;
                if (chat == null && df7Var.getAdapter().K0 != null) {
                    chat = df7Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(df7Var.getAdapter().J);
                if (chat != null) {
                    str = "@" + yg2.K(chat, false);
                } else {
                    str = "";
                }
                bf7Var.D0(i3, i4, w50.k(sb, str, " "), false);
                return;
            }
            if (df7Var.getAdapter().J != null && i2 == 0) {
                bf7Var.D0(i3, i4, w50.k(new StringBuilder(), df7Var.getAdapter().J, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof cmb) {
                    ((cmb) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                bf7Var.j0(tL_document, vh7.V(tL_document), df7Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = yg2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    bf7Var.D0(i3, i4, qz6.n("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (zfe.p(user) != null) {
                    bf7Var.D0(i3, i4, "@" + zfe.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(kl4.q(zfe.k(user, false), " "));
                    spannableString.setSpan(new sce(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    bf7Var.D0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                bf7Var.D0(i3, i4, J + " ", false);
            } else if (J instanceof m57) {
                String str2 = ((m57) J).a;
                bf7Var.L0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        bf7Var.D0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = bf7Var.W();
                        } catch (Exception e) {
                            mk4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = pn.e(mfe.w0, parseLong);
                        SpannableString spannableString2 = new SpannableString(vh7.V(e2));
                        spannableString2.setSpan(e2 != null ? new ao(e2, fontMetricsInt) : new ao(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        bf7Var.D0(i3, i4, spannableString2, false);
                        df7Var.o(false);
                    }
                }
                bf7Var.D0(i3, i4, str2, true);
                df7Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    bf7Var.w(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(df7Var.getAdapter().V);
                df7Var.U = arrayList;
                PhotoViewer.s0().U1(null, df7Var.h, df7Var.a);
                PhotoViewer.s0().p1(arrayList, df7Var.getAdapter().M(i2), 3, false, df7Var.V, null);
            }
        }
    }

    private final void b(int i, View view) {
        sz8 sz8Var = (sz8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = sz8Var.t1;
        nz8 nz8Var = sz8Var.l1;
        if (an.G1(context)) {
            ArrayList arrayList = sz8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof hod) {
                    int S = nz8Var.S(i) - 1;
                    int Q = nz8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    rz8 rz8Var = (rz8) sz8Var.v1.get(S);
                    if (Q != rz8Var.b() || hashSet.contains(rz8Var)) {
                        return;
                    }
                    if (rz8Var.e && rz8Var.f < rz8Var.b.size()) {
                        int min = Math.min(rz8Var.f + 50, rz8Var.b.size());
                        rz8Var.f = min;
                        if (min == rz8Var.b.size()) {
                            rz8Var.e = false;
                        }
                        sz8Var.z0(null);
                        nz8Var.X(true);
                        return;
                    }
                    hashSet.add(rz8Var);
                    o7d o7dVar = new o7d();
                    o7dVar.peer = sz8Var.s1;
                    o7dVar.id = sz8Var.q1.i1();
                    o7dVar.limit = 50;
                    o7dVar.option = rz8Var.d;
                    o7dVar.offset = rz8Var.c;
                    ConnectionsManager.getInstance(sz8Var.a).sendRequest(o7dVar, new pk7(sz8Var, rz8Var, (byte) 11));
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
                    sz8Var.dismiss();
                    e T = LaunchActivity.T();
                    if (T != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (T instanceof rx1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User j = ((rx1) T).j();
                                sz8Var.k1.getChildAt(0);
                                if (j != null && j.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.V3(i2);
                            } else {
                                TLRPC.Chat chat = ((rx1) T).e;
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
        ema emaVar = (ema) this.b;
        ewb ewbVar = (ewb) this.c;
        e eVar = ewbVar.f;
        ama amaVar = emaVar.x;
        nla nlaVar = emaVar.r;
        if (i < 0 || i >= amaVar.c.size()) {
            return;
        }
        xla xlaVar = (xla) amaVar.c.get(i);
        TL_stories.StoryView storyView = xlaVar.b;
        TL_stories.StoryReaction storyReaction = xlaVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            ewbVar.L(ProfileActivity.m3(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(emaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) xlaVar.b).story, vpb.a(nlaVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            ewbVar.L(ProfileActivity.m3(dm3.n(storyReaction.peer_id)));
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
            long n = dm3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            ewbVar.L(new rx1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        dma dmaVar = emaVar.I;
        int i2 = 0;
        int i3 = -1;
        if (dmaVar != null) {
            int size = dmaVar.i.size();
            while (i2 < emaVar.I.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) emaVar.I.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = dm3.n(tL_storyReactionPublicRepost.peer_id);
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
            emaVar.K = null;
            eVar.createOverlayStoryViewer().J(emaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, vpb.a(nlaVar));
            return;
        }
        emaVar.K = new hpb(emaVar.w, arrayList);
        emaVar.L = i2;
        dma dmaVar2 = emaVar.I;
        ewb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = emaVar.getContext();
        hpb hpbVar = emaVar.K;
        vpb a = vpb.a(nlaVar);
        a.e = new qha(dmaVar2, (byte) 3);
        createOverlayStoryViewer.G(context, i3, hpbVar, a);
    }

    private final void d(int i, View view) {
        n4e n4eVar = (n4e) this.b;
        tu1 tu1Var = (tu1) this.c;
        EditText editText = n4eVar.w;
        long a = ((j4e) n4eVar.s.c.get(i)).a();
        rx1 rx1Var = tu1Var.a;
        if (rx1Var.n8()) {
            rx1Var.Ja(a);
        } else {
            m5e m5eVar = rx1Var.k2;
            if (m5eVar != null) {
                m5eVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        n4eVar.d();
    }

    private final void f(int i, View view) {
        l8e l8eVar = (l8e) this.b;
        krd krdVar = (krd) this.c;
        lce G = l8eVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = l8eVar.W1;
                if (charSequence == null || l8eVar.V1) {
                    return;
                }
                an.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (mfe.h(l8eVar.a).p()) {
                    kq7.w1(l8eVar.a).o4.M(0L, !r4.C(0L));
                    l8eVar.dismiss();
                } else if (LaunchActivity.T() != null) {
                    new w19(13, krdVar, l8eVar.getContext()).show();
                }
            }
        }
    }

    private final void g(int i, View view) {
        String a0;
        String str;
        sge sgeVar = (sge) this.b;
        rge rgeVar = (rge) this.c;
        lce G = sgeVar.S1.G(i - 1);
        if (G == null || !G.J(qge.class) || G.e) {
            return;
        }
        boolean z = rgeVar.p;
        String str2 = rgeVar.d;
        int i2 = rgeVar.b;
        if (z) {
            return;
        }
        Object obj = G.H;
        if (obj == null) {
            if (!c.F(i2).R()) {
                tge.j(rgeVar.o, "WALLET_UNAVAILABLE");
                return;
            }
            if (rgeVar.p) {
                return;
            }
            rgeVar.p = true;
            n2d n2dVar = new n2d();
            n2dVar.username = str2;
            Pattern pattern = tge.a;
            df dfVar = new df(3, rgeVar.f, rgeVar.a);
            dfVar.setOnCancelListener(new xv0(rgeVar, ConnectionsManager.getInstance(i2).sendRequest(n2dVar, new x3b(rgeVar, dfVar, (byte) 27), 1024), (byte) 10));
            dfVar.r(300L);
            return;
        }
        TLObject tLObject = (TLObject) obj;
        kq7 w1 = kq7.w1(i2);
        long j = rgeVar.j;
        TLObject b2 = j == 0 ? null : j > 0 ? w1.b2(Long.valueOf(j)) : w1.O0(Long.valueOf(-j));
        String i3 = w50.i("@", str2);
        byte b = 0;
        if (b2 != null || rgeVar.e.is_assigned_to_my_wallet) {
            String M0 = qo6.M0(2131750399, null);
            a0 = qo6.a0(null, null, 2131750400, i3, tge.h(i2, b2), tge.h(i2, tLObject));
            str = M0;
        } else {
            str = qo6.M0(2131750430, null);
            a0 = qo6.a0(null, null, 2131750431, i3, tge.h(i2, tLObject));
        }
        tge.b(rgeVar, tLObject, str, a0, new mge(rgeVar, tLObject, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x07f3  */
    @Override // co9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, View view) {
        sl2 sl2Var;
        lce G;
        int i2;
        Object O;
        yz2 yz2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        ri2 ri2Var;
        oub oubVar;
        byte b = 15;
        byte b2 = 3;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                r0 r0Var = (r0) this.b;
                krd krdVar = (krd) this.c;
                lce G2 = r0Var.h2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, r0Var.getContext());
                    alertDialog$Builder.a.V = qo6.M0(2131754995, null);
                    alertDialog$Builder.a.X = qo6.M0(2131754994, null);
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(qo6.M0(2131751521, null), new l0(r0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                vq0 vq0Var = (vq0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = vq0Var.X1;
                if (view instanceof r0c) {
                    r0c r0cVar = (r0c) view;
                    int type = r0cVar.getType();
                    boolean z = r0cVar.e.h;
                    boolean z2 = !z;
                    r0cVar.setChecked(z2);
                    int i5 = r0c.P;
                    if (type == 0) {
                        vq0Var.r2 = z2;
                        vq0Var.b1(false, false);
                    } else if (type == 1) {
                        r0cVar.setDivider(z2);
                        vq0Var.q2 = z2;
                        vq0Var.b1(false, false);
                        gp0 gp0Var = vq0Var.a2;
                        int i6 = 0;
                        while (true) {
                            if (i6 < gp0Var.e.size()) {
                                fp0 fp0Var = (fp0) gp0Var.e.get(i6);
                                if (fp0Var.a == 15) {
                                    byte b3 = fp0Var.l;
                                    int i7 = r0c.P;
                                    if (b3 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            gp0Var.s(i8);
                                        } else {
                                            gp0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        vq0Var.a2.G();
                        boolean z3 = vq0Var.q2;
                        mq0 mq0Var = vq0Var.s2;
                        if (z3) {
                            an.r(mq0Var);
                        } else {
                            an.i3(mq0Var, 250L);
                        }
                    }
                }
                if (view instanceof zh0) {
                    if (view instanceof kq0) {
                        int selectedType = ((kq0) view).getSelectedType();
                        int i9 = kq0.w;
                        if (selectedType == 2) {
                            if (vq0Var.b2 == selectedType) {
                                sl2 sl2Var2 = vq0Var.l2;
                                if (sl2Var2 != null) {
                                    ((yka) sl2Var2.b).Y0(1, arrayList);
                                    ((yp0) sl2Var2.c).k1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                sl2 sl2Var3 = vq0Var.l2;
                                if (sl2Var3 != null) {
                                    ((yka) sl2Var3.b).Y0(1, arrayList);
                                    ((yp0) sl2Var3.c).k1.E(1);
                                }
                            } else {
                                vq0Var.c2 = selectedType;
                                vq0Var.b1(true, true);
                                vq0Var.a1(true);
                                vq0Var.S0();
                            }
                        }
                        vq0Var.b2 = selectedType;
                        vq0Var.b1(true, true);
                        vq0Var.a1(true);
                        vq0Var.S0();
                    } else {
                        zh0 zh0Var = (zh0) view;
                        oo9 oo9Var = vq0Var.m1;
                        if (zh0Var.b()) {
                            for (int i10 = 0; i10 < oo9Var.getChildCount(); i10++) {
                                View childAt = oo9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(zh0Var)) {
                                    ((zh0) childAt).c(childAt == zh0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof ze8) {
                    int selectedType2 = ((ze8) view).getSelectedType();
                    if (vq0Var.d2 == selectedType2 && (sl2Var = vq0Var.l2) != null) {
                        ((yka) sl2Var.b).Y0(3, vq0Var.Y1);
                        ((yp0) sl2Var.c).k1.E(1);
                    }
                    vq0Var.d2 = selectedType2;
                    vq0Var.b1(false, false);
                    break;
                } else if (view instanceof sy3) {
                    vq0Var.f2 = ((TLRPC.TL_premiumGiftCodeOption) ((sy3) view).getGifCode()).months;
                    vq0Var.b1(false, false);
                    vq0Var.a2.G();
                    break;
                } else if (view instanceof be3) {
                    Context context = eVar.getContext();
                    long j = vq0Var.g2;
                    nq0 nq0Var = new nq0(vq0Var);
                    krd krdVar2 = vq0Var.K0;
                    al alVar = new al(krdVar2);
                    int i11 = alVar.b;
                    mgf mgfVar = new mgf(context, krdVar2);
                    ((d01) mgfVar.b).x0 = false;
                    c68 c68Var = new c68(context, krdVar2);
                    int i12 = alVar.a;
                    c68Var.setTextColor(i12);
                    c68Var.setTextOffset(an.M(10.0f));
                    c68Var.setItemCount(5);
                    rp0 rp0Var = new rp0(context, krdVar2);
                    rp0Var.setWrapSelectorWheel(true);
                    rp0Var.setAllItemsCount(24);
                    rp0Var.setItemCount(5);
                    rp0Var.setTextColor(i12);
                    rp0Var.setTextOffset(-an.M(10.0f));
                    rp0Var.setTag("HOUR");
                    sp0 sp0Var = new sp0(context, krdVar2);
                    sp0Var.setWrapSelectorWheel(true);
                    sp0Var.setAllItemsCount(60);
                    sp0Var.setItemCount(5);
                    sp0Var.setTextColor(i12);
                    sp0Var.setTextOffset(-an.M(34.0f));
                    ek ekVar = new ek(context, alVar, c68Var, rp0Var, sp0Var);
                    ekVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    ekVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(qo6.M0(2131753242, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    sw2.t(textView, 1, 20.0f);
                    frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 16));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ekVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    ac acVar = new ac(context, (byte) 12);
                    long f = kq7.w1(mfe.w0).r4.P0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(c68Var, tzg.l(0.5f, 0, e38.s4));
                    c68Var.setMinValue(0);
                    c68Var.setMaxValue(i14 - 1);
                    c68Var.setWrapSelectorWheel(false);
                    c68Var.setTag("DAY");
                    c68Var.setFormatter(new lp0(currentTimeMillis, calendar, i13, (byte) 0));
                    mp0 mp0Var = new mp0(ekVar, rp0Var, sp0Var, i15, i16, c68Var);
                    c68Var.setOnValueChangedListener(mp0Var);
                    rp0Var.setMinValue(0);
                    rp0Var.setMaxValue(23);
                    linearLayout.addView(rp0Var, tzg.l(0.2f, 0, e38.s4));
                    rp0Var.setFormatter(new lo0(c == true ? 1 : 0));
                    rp0Var.setOnValueChangedListener(mp0Var);
                    sp0Var.setMinValue(0);
                    sp0Var.setMaxValue(11);
                    sp0Var.setValue(0);
                    sp0Var.setFormatter(new lo0((byte) 2));
                    linearLayout.addView(sp0Var, tzg.l(0.3f, 0, e38.s4));
                    sp0Var.setOnValueChangedListener(mp0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        sp0Var.setValue(calendar.get(12) / 5);
                        rp0Var.setValue(calendar.get(11));
                        c68Var.setValue(timeInMillis);
                        c68Var.getValue();
                        mp0Var.f(c68Var, c68Var.getValue());
                        rp0Var.getValue();
                        mp0Var.f(rp0Var, rp0Var.getValue());
                    }
                    acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(alVar.g);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(an.o());
                    acVar.setBackground(grd.e(alVar.h, 8.0f));
                    acVar.setText(qo6.M0(2131753498, "BoostingConfirm"));
                    ekVar.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
                    acVar.setOnClickListener(new rh(calendar, c68Var, rp0Var, sp0Var, nq0Var, mgfVar));
                    d01 d01Var = (d01) mgfVar.b;
                    d01Var.Q = ekVar;
                    d01Var.show();
                    d01Var.p0(i11);
                    d01Var.E(i11);
                    an.q3(d01Var, gr2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof ra) {
                    sl2 sl2Var4 = vq0Var.l2;
                    if (sl2Var4 != null) {
                        ((yka) sl2Var4.b).Y0(2, vq0Var.W1);
                        ((yp0) sl2Var4.c).k1.E(1);
                        break;
                    }
                } else if (view instanceof keb) {
                    TL_stars.TL_starsGiveawayOption option = ((keb) view).getOption();
                    if (option != null) {
                        vq0Var.j2 = option.stars;
                        vq0Var.b1(true, true);
                        vq0Var.a1(true);
                        vq0Var.S0();
                        break;
                    }
                } else if (view instanceof fib) {
                    vq0Var.e2 = true;
                    vq0Var.b1(true, true);
                    break;
                }
                break;
            case 2:
                ((fr0) this.b).M0((Context) this.c, view, i);
                break;
            case 3:
                bu0 bu0Var = (bu0) this.b;
                yi2 yi2Var = (yi2) this.c;
                wde wdeVar = bu0Var.T1;
                if (wdeVar != null && (G = wdeVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof d9e) {
                        yi2Var.a(((d9e) obj).a);
                        bu0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((lj1) this.b).M0((Context) this.c, i);
                break;
            case 5:
                ((uk1) this.b).e1((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                hk1 hk1Var = (hk1) this.b;
                lk1 lk1Var = (lk1) this.c;
                uk1 uk1Var = hk1Var.c;
                int i17 = lk1Var.d;
                esd esdVar = lk1Var.b;
                bq7 bq7Var = kq7.w1(i17).K3;
                if (bq7Var != null) {
                    ArrayList arrayList2 = bq7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((aq7) arrayList2.get(i)).c;
                        uk1Var.f = i2;
                        uk1Var.m1(true);
                        uk1Var.p1(true);
                        uk1Var.q1();
                        if (view.getLeft() >= an.M(24.0f) + esdVar.getPaddingLeft()) {
                            esdVar.C0(-((an.M(48.0f) + esdVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (esdVar.getMeasuredWidth() - esdVar.getPaddingRight()) - an.M(24.0f)) {
                            esdVar.C0(de9.f(48.0f, esdVar.getMeasuredWidth() - esdVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                uk1Var.f = i2;
                uk1Var.m1(true);
                uk1Var.p1(true);
                uk1Var.q1();
                if (view.getLeft() >= an.M(24.0f) + esdVar.getPaddingLeft()) {
                }
                break;
            case 7:
                rx1 rx1Var = (rx1) this.b;
                TLObject tLObject = (TLObject) ((fj7) this.c).c.get(i);
                if (tLObject != null) {
                    rx1Var.T5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    rx1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                t42 t42Var = (t42) this.b;
                krd krdVar3 = (krd) this.c;
                o32 o32Var = t42Var.F2;
                h42[] h42VarArr = t42Var.I1;
                e eVar2 = t42Var.n1;
                e R = eVar2 == null ? LaunchActivity.R() : eVar2;
                if (R != null && R.getParentActivity() != null) {
                    if (view instanceof j42) {
                        Activity parentActivity = R.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (t42Var.S2 || t42Var.T2 || !t42Var.J()) {
                                if (!t42Var.S2 && !t42Var.T2) {
                                    jb2 jb2Var = new jb2(1, t42Var, krdVar3, t42Var.getContext());
                                    t42Var.X0 = jb2Var;
                                    t42Var.d1(jb2Var);
                                }
                                t42Var.d1(t42Var.s1);
                            }
                        } else if (intValue == 17) {
                            if (t42Var.F1 == null && (eVar2 instanceof rx1)) {
                                TLRPC.User j2 = ((rx1) eVar2).j();
                                if (t42.z0(j2)) {
                                    m72 m72Var = new m72(t42Var, t42Var.getContext(), t42Var.Q2, j2, krdVar3);
                                    t42Var.F1 = m72Var;
                                    h42VarArr[11] = m72Var;
                                }
                            }
                            h42 h42Var = t42Var.F1;
                            if (h42Var != null) {
                                t42Var.d1(h42Var);
                            }
                        } else if (intValue == 3) {
                            if (t42Var.U2 || !t42Var.J()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    an.X(t42Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                t42Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (t42Var.R2 || !t42Var.J()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    an.X(t42Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                t42Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (t42Var.X2 || !t42Var.J()) {
                                if (t42Var.X2 && t42Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    an.X(t42Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    t42Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((t42Var.X2 || !t42Var.J()) && an.L1(eVar2)) {
                                if (t42Var.X2) {
                                    if (t42Var.x1 == null) {
                                        a82 a82Var = new a82(t42Var, t42Var.getContext(), krdVar3, (t42Var.L0 || t42Var.Y2) ? false : true);
                                        t42Var.x1 = a82Var;
                                        h42VarArr[5] = a82Var;
                                        y72 y72Var = t42Var.y4;
                                        if (y72Var != null) {
                                            a82Var.setDelegate(y72Var);
                                        } else {
                                            a82Var.setDelegate(new w22(t42Var, b));
                                        }
                                    }
                                    t42Var.d1(t42Var.x1);
                                } else {
                                    jb2 jb2Var2 = new jb2(6, t42Var, krdVar3, t42Var.getContext());
                                    t42Var.X0 = jb2Var2;
                                    t42Var.d1(jb2Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (t42Var.V2 || !t42Var.J()) {
                                if (t42Var.V2) {
                                    t42Var.f1(true, null);
                                } else {
                                    jb2 jb2Var3 = new jb2(9, t42Var, krdVar3, t42Var.getContext());
                                    t42Var.X0 = jb2Var3;
                                    t42Var.d1(jb2Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (t42Var.B1 == null) {
                                ta2 ta2Var = new ta2(t42Var, t42Var.a, t42Var.getContext());
                                t42Var.B1 = ta2Var;
                                h42VarArr[7] = ta2Var;
                                ta2Var.setupBlurredSearchField(t42Var.N4);
                            }
                            t42Var.d1(t42Var.B1);
                        } else if (intValue == 12) {
                            if (t42Var.W2 || !t42Var.J()) {
                                if (t42Var.W2) {
                                    if (t42Var.w1 == null) {
                                        oa2 oa2Var = new oa2(t42Var, t42Var.getContext(), true, krdVar3, null);
                                        t42Var.w1 = oa2Var;
                                        h42VarArr[12] = oa2Var;
                                        oa2Var.setDelegate(new w22(t42Var, (byte) 16));
                                    }
                                    t42Var.d1(t42Var.w1);
                                } else {
                                    jb2 jb2Var4 = new jb2(9, t42Var, krdVar3, t42Var.getContext());
                                    t42Var.X0 = jb2Var4;
                                    t42Var.d1(jb2Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (t42Var.D1 == null) {
                                a72 a72Var = new a72(t42Var, t42Var.getContext(), krdVar3, true);
                                t42Var.D1 = a72Var;
                                h42VarArr[8] = a72Var;
                                a72Var.setDelegate(t42Var.h3);
                            }
                            t42Var.d1(t42Var.D1);
                        } else if (intValue == 14) {
                            if (t42Var.C1 == null) {
                                a72 a72Var2 = new a72(t42Var, t42Var.getContext(), krdVar3, false);
                                t42Var.C1 = a72Var2;
                                h42VarArr[9] = a72Var2;
                                a72Var2.setDelegate(t42Var.h3);
                            }
                            t42Var.d1(t42Var.C1);
                        } else if (intValue == 16) {
                            ib2 ib2Var = t42Var.E1;
                            if (ib2Var == null) {
                                ib2Var = new ib2(t42Var.Q2, t42Var, krdVar3, t42Var.getContext());
                                t42Var.E1 = ib2Var;
                                h42VarArr[10] = ib2Var;
                            }
                            t42Var.d1(ib2Var);
                        } else if (view.getTag() instanceof Integer) {
                            t42Var.g3.J0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, t42Var.w0(), false, 0L);
                        }
                    } else if (view instanceof i42) {
                        i42 i42Var = (i42) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = i42Var.c;
                        if (tL_attachMenuBot == null) {
                            t42Var.g3.E0(i42Var.b);
                            t42Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            m4f.a(t42Var.getContext(), new pw1(t42Var, i42Var, b2), null);
                        } else {
                            t42Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = an.M(70.0f);
                    int i18 = left - M;
                    if (i18 < 0) {
                        o32Var.C0(i18, 0, null);
                        break;
                    } else {
                        int i19 = right + M;
                        if (i19 > o32Var.getMeasuredWidth()) {
                            o32Var.C0(i19 - o32Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                g62 g62Var = (g62) this.b;
                krd krdVar4 = (krd) this.c;
                a62 a62Var = g62Var.T;
                to9 adapter = g62Var.O.getAdapter();
                c62 c62Var = g62Var.U;
                if (adapter == c62Var) {
                    O = c62Var.E(i);
                } else {
                    int S = a62Var.S(i);
                    int Q = a62Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        O = a62Var.O(S, Q);
                    }
                }
                if (O != null) {
                    if (g62Var.Q.isEmpty()) {
                        if (O instanceof yz2) {
                            yz2 yz2Var2 = (yz2) O;
                            TLRPC.User user = yz2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = yz2Var2.i;
                                str4 = yz2Var2.j;
                            }
                            yz2Var = yz2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            yz2 yz2Var3 = new yz2();
                            String str7 = user2.first_name;
                            yz2Var3.i = str7;
                            String str8 = user2.last_name;
                            yz2Var3.j = str8;
                            yz2Var3.e.add(user2.phone);
                            yz2Var3.m = user2;
                            yz2Var = yz2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        io8 io8Var = new io8(g62Var.d.n1, yz2Var, null, null, null, null, str, str2, krdVar4);
                        io8Var.D1 = new s52(g62Var);
                        io8Var.show();
                        break;
                    } else {
                        g62Var.d0((f62) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((uh2) this.b).r0((Context) this.c, view, i);
                break;
            case 11:
                pi3 pi3Var = (pi3) this.b;
                e eVar3 = (e) this.c;
                si2 si2Var = (si2) pi3Var.c.d.get(i);
                nrd j3 = si2Var.a.j(pi3Var.r);
                vsd vsdVar = si2Var.a.c;
                if (vsdVar == null) {
                    str5 = null;
                } else {
                    str5 = vsdVar.b;
                    if (str5 == null) {
                        str5 = vsdVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    vsd vsdVar2 = si2Var.a.c;
                    if (vsdVar2 != null && (str6 = vsdVar2.b) == null) {
                        str6 = vsdVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (j3 == null) {
                            TLRPC.TL_theme tL_theme = ((a64) si2Var.a.f.get(pi3Var.r)).b;
                            nrd Q0 = ord.Q0(ord.p0(tL_theme.settings.get(((a64) si2Var.a.f.get(pi3Var.r)).d)));
                            if (Q0 != null) {
                                mrd mrdVar = (mrd) Q0.g0.get(tL_theme.id);
                                if (mrdVar == null) {
                                    mrdVar = Q0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = mrdVar.a;
                                Q0.u(i3);
                            }
                            j3 = Q0;
                        }
                        ord.K1(j3, false, i3, view);
                        pi3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = pi3Var.c.d.size();
                            ri2Var = pi3Var.c;
                            if (i4 < size) {
                                ri2Var.E(pi3Var.h);
                                for (int i20 = 0; i20 < pi3Var.a.getChildCount(); i20++) {
                                    wud wudVar = (wud) pi3Var.a.getChildAt(i20);
                                    if (wudVar != view && (oubVar = wudVar.N) != null) {
                                        an.r(oubVar);
                                        wudVar.N.run();
                                    }
                                }
                                ((wud) view).e();
                                if (j3 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((pi3Var.n == 1 || j3.o()) ? "lastDarkTheme" : "lastDayTheme", j3.k());
                                    edit.commit();
                                }
                                ord.M1(eVar3);
                                break;
                            } else {
                                ((si2) ri2Var.d.get(i4)).d = i4 == pi3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((a64) si2Var.a.f.get(pi3Var.r)).e;
                if (j3 == null) {
                }
                ord.K1(j3, false, i3, view);
                pi3Var.h = i;
                i4 = 0;
                while (true) {
                    size = pi3Var.c.d.size();
                    ri2Var = pi3Var.c;
                    if (i4 < size) {
                    }
                    ((si2) ri2Var.d.get(i4)).d = i4 == pi3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((j14) this.b).l0((Context) this.c, i);
                break;
            case 13:
                ((vo5) this.b).x0((Context) this.c, view, i);
                break;
            case 14:
                v86 v86Var = (v86) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                r86 r86Var = v86Var.o1;
                ArrayList arrayList3 = v86Var.r1;
                if (!v86Var.z1 && arrayList3.get(i) != v86Var.v1) {
                    v86Var.v1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof dp5;
                    if (z4) {
                        ((dp5) view).c(true, true);
                    } else if (view instanceof exa) {
                        ((exa) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = r86Var.getChildCount();
                    for (int i21 = 0; i21 < childCount; i21++) {
                        View childAt2 = r86Var.getChildAt(i21);
                        if (childAt2 != view) {
                            if (z4) {
                                ((dp5) childAt2).c(false, true);
                            } else if (view instanceof exa) {
                                ((exa) childAt2).b(false, true);
                            }
                        }
                    }
                    if (v86Var.u1 != 0) {
                        v86Var.C0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                jx6 jx6Var = (jx6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = jx6Var.o0;
                if (i == jx6Var.U) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(jx6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        kq7.w1(mfe.w0).p4(user3, false, false);
                        jx6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == jx6Var.y) {
                    wi6 wi6Var = new wi6(0, jx6Var.n);
                    wi6Var.W = jx6Var.w0;
                    jx6Var.presentFragment(wi6Var);
                    break;
                } else {
                    int i22 = jx6Var.H;
                    if (i < i22 || i >= jx6Var.I) {
                        int i23 = jx6Var.L;
                        if (i < i23 || i >= jx6Var.M) {
                            if (i == jx6Var.R) {
                                if (!jx6Var.g0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jx6Var.getParentActivity());
                                    alertDialog$Builder2.a.V = qo6.M0(2131751498, null);
                                    alertDialog$Builder2.a.X = qo6.M0(2131751499, null);
                                    alertDialog$Builder2.j(qo6.M0(2131751521, null), new xw6(jx6Var));
                                    alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                    jx6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i24 = jx6Var.Y;
                                if (i >= i24 && i < jx6Var.Z) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) jx6Var.q0.get(i - i24);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        jx6Var.getMessagesController().p4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    jx6 jx6Var2 = new jx6(jx6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    jx6Var2.u0(jx6Var.d, null);
                                    jx6Var.presentFragment(jx6Var2);
                                    break;
                                }
                            }
                        } else {
                            s56 s56Var = new s56(context2, (TLRPC.TL_chatInviteExported) jx6Var.n0.get(i - i23), jx6Var.d, hashMap, jx6Var, jx6Var.n, false, jx6Var.h);
                            jx6Var.p0 = s56Var;
                            s56Var.show();
                            break;
                        }
                    } else {
                        s56 s56Var2 = new s56(context2, (TLRPC.TL_chatInviteExported) jx6Var.m0.get(i - i22), jx6Var.d, hashMap, jx6Var, jx6Var.n, false, jx6Var.h);
                        jx6Var.p0 = s56Var2;
                        s56Var2.d2 = jx6Var.t0;
                        s56Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((v58) this.b).m0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).K0((Context) this.c, view, i);
                break;
            case 20:
                wm9 wm9Var = (wm9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = wm9Var.R1;
                if (view instanceof jla) {
                    jla jlaVar = (jla) view;
                    if (jlaVar.getBoost().cooldown_until_date > 0) {
                        new x51(wm9Var.c, wm9Var.K0).G(R.raw.chats_infotip, 5, an.X2(qo6.G(jq0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(jlaVar.getBoost())) {
                            arrayList4.remove(jlaVar.getBoost());
                        } else {
                            arrayList4.add(jlaVar.getBoost());
                        }
                        jlaVar.c(arrayList4.contains(jlaVar.getBoost()), true);
                        wm9Var.U0(true);
                        wm9Var.V1.a(arrayList4, chat2);
                        break;
                    }
                }
                break;
            case 21:
                c(i, view);
                break;
            case 22:
                d(i, view);
                break;
            case 23:
                f(i, view);
                break;
            case 24:
                g(i, view);
                break;
            default:
                ((UsersSelectActivity) this.b).j0((Context) this.c, view, i);
                break;
        }
    }
}
