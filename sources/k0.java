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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0 implements dn9 {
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
        pe7 pe7Var = (pe7) this.b;
        ne7 ne7Var = (ne7) this.c;
        if (i == 0) {
            pe7Var.getClass();
            return;
        }
        ge7 adapter = pe7Var.getAdapter();
        if (adapter.A0 == null || adapter.l0) {
            int i2 = i - 1;
            Object J = pe7Var.getAdapter().J(i2);
            int i3 = pe7Var.getAdapter().b0;
            int i4 = pe7Var.getAdapter().c0;
            if (pe7Var.getAdapter().J != null && i2 == 1) {
                TLRPC.Chat chat = pe7Var.getAdapter().p0;
                if (chat == null && pe7Var.getAdapter().K0 != null) {
                    chat = pe7Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(pe7Var.getAdapter().J);
                if (chat != null) {
                    str = "@" + xg2.K(chat, false);
                } else {
                    str = "";
                }
                ne7Var.C0(i3, i4, w50.k(sb, str, " "), false);
                return;
            }
            if (pe7Var.getAdapter().J != null && i2 == 0) {
                ne7Var.C0(i3, i4, w50.k(new StringBuilder(), pe7Var.getAdapter().J, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof dlb) {
                    ((dlb) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                ne7Var.j0(tL_document, hh7.V(tL_document), pe7Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = xg2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    ne7Var.C0(i3, i4, cz6.n("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (nee.p(user) != null) {
                    ne7Var.C0(i3, i4, "@" + nee.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(jl4.q(nee.k(user, false), " "));
                    spannableString.setSpan(new gbe(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    ne7Var.C0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                ne7Var.C0(i3, i4, J + " ", false);
            } else if (J instanceof y47) {
                String str2 = ((y47) J).a;
                ne7Var.L0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        ne7Var.C0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = ne7Var.W();
                        } catch (Exception e) {
                            lk4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = pn.e(aee.w0, parseLong);
                        SpannableString spannableString2 = new SpannableString(hh7.V(e2));
                        spannableString2.setSpan(e2 != null ? new ao(e2, fontMetricsInt) : new ao(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        ne7Var.C0(i3, i4, spannableString2, false);
                        pe7Var.o(false);
                    }
                }
                ne7Var.C0(i3, i4, str2, true);
                pe7Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    ne7Var.w(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(pe7Var.getAdapter().V);
                pe7Var.U = arrayList;
                PhotoViewer.s0().U1(null, pe7Var.h, pe7Var.a);
                PhotoViewer.s0().p1(arrayList, pe7Var.getAdapter().M(i2), 3, false, pe7Var.V, null);
            }
        }
    }

    private final void b(int i, View view) {
        sy8 sy8Var = (sy8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = sy8Var.t1;
        ny8 ny8Var = sy8Var.l1;
        if (an.G1(context)) {
            ArrayList arrayList = sy8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof ymd) {
                    int S = ny8Var.S(i) - 1;
                    int Q = ny8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    ry8 ry8Var = (ry8) sy8Var.v1.get(S);
                    if (Q != ry8Var.b() || hashSet.contains(ry8Var)) {
                        return;
                    }
                    if (ry8Var.e && ry8Var.f < ry8Var.b.size()) {
                        int min = Math.min(ry8Var.f + 50, ry8Var.b.size());
                        ry8Var.f = min;
                        if (min == ry8Var.b.size()) {
                            ry8Var.e = false;
                        }
                        sy8Var.z0(null);
                        ny8Var.X(true);
                        return;
                    }
                    hashSet.add(ry8Var);
                    e6d e6dVar = new e6d();
                    e6dVar.peer = sy8Var.s1;
                    e6dVar.id = sy8Var.q1.i1();
                    e6dVar.limit = 50;
                    e6dVar.option = ry8Var.d;
                    e6dVar.offset = ry8Var.c;
                    ConnectionsManager.getInstance(sy8Var.a).sendRequest(e6dVar, new tn7(sy8Var, ry8Var, (byte) 10));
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
                    sy8Var.dismiss();
                    e T = LaunchActivity.T();
                    if (T != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (T instanceof qx1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User j = ((qx1) T).j();
                                sy8Var.k1.getChildAt(0);
                                if (j != null && j.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.V3(i2);
                            } else {
                                TLRPC.Chat chat = ((qx1) T).e;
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
        ela elaVar = (ela) this.b;
        gvb gvbVar = (gvb) this.c;
        e eVar = gvbVar.f;
        ala alaVar = elaVar.x;
        nka nkaVar = elaVar.r;
        if (i < 0 || i >= alaVar.c.size()) {
            return;
        }
        xka xkaVar = (xka) alaVar.c.get(i);
        TL_stories.StoryView storyView = xkaVar.b;
        TL_stories.StoryReaction storyReaction = xkaVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            gvbVar.L(ProfileActivity.m3(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(elaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) xkaVar.b).story, vob.a(nkaVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            gvbVar.L(ProfileActivity.m3(cm3.n(storyReaction.peer_id)));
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
            long n = cm3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            gvbVar.L(new qx1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        dla dlaVar = elaVar.I;
        int i2 = 0;
        int i3 = -1;
        if (dlaVar != null) {
            int size = dlaVar.i.size();
            while (i2 < elaVar.I.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) elaVar.I.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = cm3.n(tL_storyReactionPublicRepost.peer_id);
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
                elaVar.K = new iob(elaVar.w, arrayList);
                elaVar.L = i2;
                dla dlaVar2 = elaVar.I;
                gvb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                Context context = elaVar.getContext();
                iob iobVar = elaVar.K;
                vob a = vob.a(nkaVar);
                a.e = new vja(dlaVar2, b);
                createOverlayStoryViewer.G(context, i3, iobVar, a);
                return;
            }
        }
        elaVar.K = null;
        eVar.createOverlayStoryViewer().J(elaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, vob.a(nkaVar));
    }

    private final void d(int i, View view) {
        a3e a3eVar = (a3e) this.b;
        su1 su1Var = (su1) this.c;
        EditText editText = a3eVar.w;
        long a = ((w2e) a3eVar.s.c.get(i)).a();
        qx1 qx1Var = su1Var.a;
        if (qx1Var.n8()) {
            qx1Var.Ja(a);
        } else {
            z3e z3eVar = qx1Var.k2;
            if (z3eVar != null) {
                z3eVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        a3eVar.d();
    }

    private final void f(int i, View view) {
        z6e z6eVar = (z6e) this.b;
        bqd bqdVar = (bqd) this.c;
        zae G = z6eVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = z6eVar.W1;
                if (charSequence == null || z6eVar.V1) {
                    return;
                }
                an.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (aee.h(z6eVar.a).p()) {
                    wp7.w1(z6eVar.a).o4.M(0L, !r4.C(0L));
                    z6eVar.dismiss();
                } else if (LaunchActivity.T() != null) {
                    new w09(13, bqdVar, z6eVar.getContext()).show();
                }
            }
        }
    }

    private final void g(int i, View view) {
        String a0;
        String str;
        ffe ffeVar = (ffe) this.b;
        efe efeVar = (efe) this.c;
        zae G = ffeVar.S1.G(i - 1);
        if (G == null || !G.J(dfe.class) || G.e) {
            return;
        }
        boolean z = efeVar.p;
        String str2 = efeVar.d;
        int i2 = efeVar.b;
        if (z) {
            return;
        }
        Object obj = G.H;
        if (obj == null) {
            if (!c.F(i2).R()) {
                gfe.j(efeVar.o, "WALLET_UNAVAILABLE");
                return;
            }
            if (efeVar.p) {
                return;
            }
            efeVar.p = true;
            f1d f1dVar = new f1d();
            f1dVar.username = str2;
            Pattern pattern = gfe.a;
            df dfVar = new df(3, efeVar.f, efeVar.a);
            dfVar.setOnCancelListener(new xv0(efeVar, ConnectionsManager.getInstance(i2).sendRequest(f1dVar, new z2b(efeVar, dfVar, (byte) 26), 1024), (byte) 10));
            dfVar.r(300L);
            return;
        }
        TLObject tLObject = (TLObject) obj;
        wp7 w1 = wp7.w1(i2);
        long j = efeVar.j;
        TLObject b2 = j == 0 ? null : j > 0 ? w1.b2(Long.valueOf(j)) : w1.O0(Long.valueOf(-j));
        String i3 = w50.i("@", str2);
        if (b2 != null || efeVar.e.is_assigned_to_my_wallet) {
            String M0 = oo6.M0(2131750399, null);
            a0 = oo6.a0(null, null, 2131750400, i3, gfe.h(i2, b2), gfe.h(i2, tLObject));
            str = M0;
        } else {
            str = oo6.M0(2131750430, null);
            a0 = oo6.a0(null, null, 2131750431, i3, gfe.h(i2, tLObject));
        }
        gfe.b(efeVar, tLObject, str, a0, new vvd((Object) efeVar, (Object) tLObject, (byte) 27));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x07f3  */
    @Override // dn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, View view) {
        rl2 rl2Var;
        zae G;
        int i2;
        Object O;
        xz2 xz2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        qi2 qi2Var;
        ptb ptbVar;
        byte b = 15;
        byte b2 = 3;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                r0 r0Var = (r0) this.b;
                bqd bqdVar = (bqd) this.c;
                zae G2 = r0Var.h2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, r0Var.getContext());
                    alertDialog$Builder.a.V = oo6.M0(2131754995, null);
                    alertDialog$Builder.a.X = oo6.M0(2131754994, null);
                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(oo6.M0(2131751521, null), new l0(r0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                vq0 vq0Var = (vq0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = vq0Var.X1;
                if (view instanceof kzb) {
                    kzb kzbVar = (kzb) view;
                    int type = kzbVar.getType();
                    boolean z = kzbVar.e.h;
                    boolean z2 = !z;
                    kzbVar.setChecked(z2);
                    int i5 = kzb.P;
                    if (type == 0) {
                        vq0Var.r2 = z2;
                        vq0Var.b1(false, false);
                    } else if (type == 1) {
                        kzbVar.setDivider(z2);
                        vq0Var.q2 = z2;
                        vq0Var.b1(false, false);
                        gp0 gp0Var = vq0Var.a2;
                        int i6 = 0;
                        while (true) {
                            if (i6 < gp0Var.e.size()) {
                                fp0 fp0Var = (fp0) gp0Var.e.get(i6);
                                if (fp0Var.a == 15) {
                                    byte b3 = fp0Var.l;
                                    int i7 = kzb.P;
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
                                rl2 rl2Var2 = vq0Var.l2;
                                if (rl2Var2 != null) {
                                    ((yja) rl2Var2.b).Y0(1, arrayList);
                                    ((yp0) rl2Var2.c).k1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                rl2 rl2Var3 = vq0Var.l2;
                                if (rl2Var3 != null) {
                                    ((yja) rl2Var3.b).Y0(1, arrayList);
                                    ((yp0) rl2Var3.c).k1.E(1);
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
                        pn9 pn9Var = vq0Var.m1;
                        if (zh0Var.b()) {
                            for (int i10 = 0; i10 < pn9Var.getChildCount(); i10++) {
                                View childAt = pn9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(zh0Var)) {
                                    ((zh0) childAt).c(childAt == zh0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof zd8) {
                    int selectedType2 = ((zd8) view).getSelectedType();
                    if (vq0Var.d2 == selectedType2 && (rl2Var = vq0Var.l2) != null) {
                        ((yja) rl2Var.b).Y0(3, vq0Var.Y1);
                        ((yp0) rl2Var.c).k1.E(1);
                    }
                    vq0Var.d2 = selectedType2;
                    vq0Var.b1(false, false);
                    break;
                } else if (view instanceof ry3) {
                    vq0Var.f2 = ((TLRPC.TL_premiumGiftCodeOption) ((ry3) view).getGifCode()).months;
                    vq0Var.b1(false, false);
                    vq0Var.a2.G();
                    break;
                } else if (view instanceof ae3) {
                    Context context = eVar.getContext();
                    long j = vq0Var.g2;
                    nq0 nq0Var = new nq0(vq0Var);
                    bqd bqdVar2 = vq0Var.K0;
                    al alVar = new al(bqdVar2);
                    int i11 = alVar.b;
                    xef xefVar = new xef(context, bqdVar2);
                    ((d01) xefVar.b).x0 = false;
                    o58 o58Var = new o58(context, bqdVar2);
                    int i12 = alVar.a;
                    o58Var.setTextColor(i12);
                    o58Var.setTextOffset(an.M(10.0f));
                    o58Var.setItemCount(5);
                    rp0 rp0Var = new rp0(context, bqdVar2);
                    rp0Var.setWrapSelectorWheel(true);
                    rp0Var.setAllItemsCount(24);
                    rp0Var.setItemCount(5);
                    rp0Var.setTextColor(i12);
                    rp0Var.setTextOffset(-an.M(10.0f));
                    rp0Var.setTag("HOUR");
                    sp0 sp0Var = new sp0(context, bqdVar2);
                    sp0Var.setWrapSelectorWheel(true);
                    sp0Var.setAllItemsCount(60);
                    sp0Var.setItemCount(5);
                    sp0Var.setTextColor(i12);
                    sp0Var.setTextOffset(-an.M(34.0f));
                    ek ekVar = new ek(context, alVar, o58Var, rp0Var, sp0Var);
                    ekVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    ekVar.addView(frameLayout, hyg.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(oo6.M0(2131753242, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    rw2.t(textView, 1, 20.0f);
                    frameLayout.addView(textView, hyg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 16));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ekVar.addView(linearLayout, hyg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    ac acVar = new ac(context, (byte) 12);
                    long f = wp7.w1(aee.w0).r4.O0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(o58Var, hyg.l(0.5f, 0, q28.s4));
                    o58Var.setMinValue(0);
                    o58Var.setMaxValue(i14 - 1);
                    o58Var.setWrapSelectorWheel(false);
                    o58Var.setTag("DAY");
                    o58Var.setFormatter(new lp0(currentTimeMillis, calendar, i13, (byte) 0));
                    mp0 mp0Var = new mp0(ekVar, rp0Var, sp0Var, i15, i16, o58Var);
                    o58Var.setOnValueChangedListener(mp0Var);
                    rp0Var.setMinValue(0);
                    rp0Var.setMaxValue(23);
                    linearLayout.addView(rp0Var, hyg.l(0.2f, 0, q28.s4));
                    rp0Var.setFormatter(new lo0(c == true ? 1 : 0));
                    rp0Var.setOnValueChangedListener(mp0Var);
                    sp0Var.setMinValue(0);
                    sp0Var.setMaxValue(11);
                    sp0Var.setValue(0);
                    sp0Var.setFormatter(new lo0((byte) 2));
                    linearLayout.addView(sp0Var, hyg.l(0.3f, 0, q28.s4));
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
                        o58Var.setValue(timeInMillis);
                        o58Var.getValue();
                        mp0Var.f(o58Var, o58Var.getValue());
                        rp0Var.getValue();
                        mp0Var.f(rp0Var, rp0Var.getValue());
                    }
                    acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(alVar.g);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(an.o());
                    acVar.setBackground(xpd.e(alVar.h, 8.0f));
                    acVar.setText(oo6.M0(2131753498, "BoostingConfirm"));
                    ekVar.addView(acVar, hyg.t(-1, 48, 83, 16, 15, 16, 16));
                    acVar.setOnClickListener(new rh(calendar, o58Var, rp0Var, sp0Var, nq0Var, xefVar));
                    d01 d01Var = (d01) xefVar.b;
                    d01Var.Q = ekVar;
                    d01Var.show();
                    d01Var.p0(i11);
                    d01Var.E(i11);
                    an.q3(d01Var, fr2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof ra) {
                    rl2 rl2Var4 = vq0Var.l2;
                    if (rl2Var4 != null) {
                        ((yja) rl2Var4.b).Y0(2, vq0Var.W1);
                        ((yp0) rl2Var4.c).k1.E(1);
                        break;
                    }
                } else if (view instanceof ldb) {
                    TL_stars.TL_starsGiveawayOption option = ((ldb) view).getOption();
                    if (option != null) {
                        vq0Var.j2 = option.stars;
                        vq0Var.b1(true, true);
                        vq0Var.a1(true);
                        vq0Var.S0();
                        break;
                    }
                } else if (view instanceof ghb) {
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
                xi2 xi2Var = (xi2) this.c;
                kce kceVar = bu0Var.T1;
                if (kceVar != null && (G = kceVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof r7e) {
                        xi2Var.a(((r7e) obj).a);
                        bu0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((kj1) this.b).M0((Context) this.c, i);
                break;
            case 5:
                ((tk1) this.b).e1((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                gk1 gk1Var = (gk1) this.b;
                kk1 kk1Var = (kk1) this.c;
                tk1 tk1Var = gk1Var.c;
                int i17 = kk1Var.d;
                vqd vqdVar = kk1Var.b;
                np7 np7Var = wp7.w1(i17).K3;
                if (np7Var != null) {
                    ArrayList arrayList2 = np7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((mp7) arrayList2.get(i)).c;
                        tk1Var.f = i2;
                        tk1Var.m1(true);
                        tk1Var.p1(true);
                        tk1Var.q1();
                        if (view.getLeft() >= an.M(24.0f) + vqdVar.getPaddingLeft()) {
                            vqdVar.C0(-((an.M(48.0f) + vqdVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (vqdVar.getMeasuredWidth() - vqdVar.getPaddingRight()) - an.M(24.0f)) {
                            vqdVar.C0(dd9.f(48.0f, vqdVar.getMeasuredWidth() - vqdVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                tk1Var.f = i2;
                tk1Var.m1(true);
                tk1Var.p1(true);
                tk1Var.q1();
                if (view.getLeft() >= an.M(24.0f) + vqdVar.getPaddingLeft()) {
                }
                break;
            case 7:
                qx1 qx1Var = (qx1) this.b;
                TLObject tLObject = (TLObject) ((ri7) this.c).c.get(i);
                if (tLObject != null) {
                    qx1Var.T5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    qx1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                s42 s42Var = (s42) this.b;
                bqd bqdVar3 = (bqd) this.c;
                n32 n32Var = s42Var.F2;
                g42[] g42VarArr = s42Var.I1;
                e eVar2 = s42Var.n1;
                e R = eVar2 == null ? LaunchActivity.R() : eVar2;
                if (R != null && R.getParentActivity() != null) {
                    if (view instanceof i42) {
                        Activity parentActivity = R.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (s42Var.S2 || s42Var.T2 || !s42Var.J()) {
                                if (!s42Var.S2 && !s42Var.T2) {
                                    ib2 ib2Var = new ib2(1, s42Var, bqdVar3, s42Var.getContext());
                                    s42Var.X0 = ib2Var;
                                    s42Var.d1(ib2Var);
                                }
                                s42Var.d1(s42Var.s1);
                            }
                        } else if (intValue == 17) {
                            if (s42Var.F1 == null && (eVar2 instanceof qx1)) {
                                TLRPC.User j2 = ((qx1) eVar2).j();
                                if (s42.z0(j2)) {
                                    l72 l72Var = new l72(s42Var, s42Var.getContext(), s42Var.Q2, j2, bqdVar3);
                                    s42Var.F1 = l72Var;
                                    g42VarArr[11] = l72Var;
                                }
                            }
                            g42 g42Var = s42Var.F1;
                            if (g42Var != null) {
                                s42Var.d1(g42Var);
                            }
                        } else if (intValue == 3) {
                            if (s42Var.U2 || !s42Var.J()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    an.X(s42Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                s42Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (s42Var.R2 || !s42Var.J()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    an.X(s42Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                s42Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (s42Var.X2 || !s42Var.J()) {
                                if (s42Var.X2 && s42Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    an.X(s42Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    s42Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((s42Var.X2 || !s42Var.J()) && an.L1(eVar2)) {
                                if (s42Var.X2) {
                                    if (s42Var.x1 == null) {
                                        z72 z72Var = new z72(s42Var, s42Var.getContext(), bqdVar3, (s42Var.L0 || s42Var.Y2) ? false : true);
                                        s42Var.x1 = z72Var;
                                        g42VarArr[5] = z72Var;
                                        x72 x72Var = s42Var.y4;
                                        if (x72Var != null) {
                                            z72Var.setDelegate(x72Var);
                                        } else {
                                            z72Var.setDelegate(new v22(s42Var, b));
                                        }
                                    }
                                    s42Var.d1(s42Var.x1);
                                } else {
                                    ib2 ib2Var2 = new ib2(6, s42Var, bqdVar3, s42Var.getContext());
                                    s42Var.X0 = ib2Var2;
                                    s42Var.d1(ib2Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (s42Var.V2 || !s42Var.J()) {
                                if (s42Var.V2) {
                                    s42Var.f1(true, null);
                                } else {
                                    ib2 ib2Var3 = new ib2(9, s42Var, bqdVar3, s42Var.getContext());
                                    s42Var.X0 = ib2Var3;
                                    s42Var.d1(ib2Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (s42Var.B1 == null) {
                                sa2 sa2Var = new sa2(s42Var, s42Var.a, s42Var.getContext());
                                s42Var.B1 = sa2Var;
                                g42VarArr[7] = sa2Var;
                                sa2Var.setupBlurredSearchField(s42Var.N4);
                            }
                            s42Var.d1(s42Var.B1);
                        } else if (intValue == 12) {
                            if (s42Var.W2 || !s42Var.J()) {
                                if (s42Var.W2) {
                                    if (s42Var.w1 == null) {
                                        na2 na2Var = new na2(s42Var, s42Var.getContext(), true, bqdVar3, null);
                                        s42Var.w1 = na2Var;
                                        g42VarArr[12] = na2Var;
                                        na2Var.setDelegate(new v22(s42Var, (byte) 16));
                                    }
                                    s42Var.d1(s42Var.w1);
                                } else {
                                    ib2 ib2Var4 = new ib2(9, s42Var, bqdVar3, s42Var.getContext());
                                    s42Var.X0 = ib2Var4;
                                    s42Var.d1(ib2Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (s42Var.D1 == null) {
                                z62 z62Var = new z62(s42Var, s42Var.getContext(), bqdVar3, true);
                                s42Var.D1 = z62Var;
                                g42VarArr[8] = z62Var;
                                z62Var.setDelegate(s42Var.h3);
                            }
                            s42Var.d1(s42Var.D1);
                        } else if (intValue == 14) {
                            if (s42Var.C1 == null) {
                                z62 z62Var2 = new z62(s42Var, s42Var.getContext(), bqdVar3, false);
                                s42Var.C1 = z62Var2;
                                g42VarArr[9] = z62Var2;
                                z62Var2.setDelegate(s42Var.h3);
                            }
                            s42Var.d1(s42Var.C1);
                        } else if (intValue == 16) {
                            hb2 hb2Var = s42Var.E1;
                            if (hb2Var == null) {
                                hb2Var = new hb2(s42Var.Q2, s42Var, bqdVar3, s42Var.getContext());
                                s42Var.E1 = hb2Var;
                                g42VarArr[10] = hb2Var;
                            }
                            s42Var.d1(hb2Var);
                        } else if (view.getTag() instanceof Integer) {
                            s42Var.g3.I0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, s42Var.w0(), false, 0L);
                        }
                    } else if (view instanceof h42) {
                        h42 h42Var = (h42) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = h42Var.c;
                        if (tL_attachMenuBot == null) {
                            s42Var.g3.D0(h42Var.b);
                            s42Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            w2f.a(s42Var.getContext(), new ow1(s42Var, h42Var, b2), null);
                        } else {
                            s42Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = an.M(70.0f);
                    int i18 = left - M;
                    if (i18 < 0) {
                        n32Var.C0(i18, 0, null);
                        break;
                    } else {
                        int i19 = right + M;
                        if (i19 > n32Var.getMeasuredWidth()) {
                            n32Var.C0(i19 - n32Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                f62 f62Var = (f62) this.b;
                bqd bqdVar4 = (bqd) this.c;
                z52 z52Var = f62Var.T;
                un9 adapter = f62Var.O.getAdapter();
                b62 b62Var = f62Var.U;
                if (adapter == b62Var) {
                    O = b62Var.E(i);
                } else {
                    int S = z52Var.S(i);
                    int Q = z52Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        O = z52Var.O(S, Q);
                    }
                }
                if (O != null) {
                    if (f62Var.Q.isEmpty()) {
                        if (O instanceof xz2) {
                            xz2 xz2Var2 = (xz2) O;
                            TLRPC.User user = xz2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = xz2Var2.i;
                                str4 = xz2Var2.j;
                            }
                            xz2Var = xz2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            xz2 xz2Var3 = new xz2();
                            String str7 = user2.first_name;
                            xz2Var3.i = str7;
                            String str8 = user2.last_name;
                            xz2Var3.j = str8;
                            xz2Var3.e.add(user2.phone);
                            xz2Var3.m = user2;
                            xz2Var = xz2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        in8 in8Var = new in8(f62Var.d.n1, xz2Var, null, null, null, null, str, str2, bqdVar4);
                        in8Var.D1 = new r52(f62Var);
                        in8Var.show();
                        break;
                    } else {
                        f62Var.d0((e62) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((th2) this.b).r0((Context) this.c, view, i);
                break;
            case 11:
                oi3 oi3Var = (oi3) this.b;
                e eVar3 = (e) this.c;
                ri2 ri2Var = (ri2) oi3Var.c.d.get(i);
                eqd j3 = ri2Var.a.j(oi3Var.r);
                mrd mrdVar = ri2Var.a.c;
                if (mrdVar == null) {
                    str5 = null;
                } else {
                    str5 = mrdVar.b;
                    if (str5 == null) {
                        str5 = mrdVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    mrd mrdVar2 = ri2Var.a.c;
                    if (mrdVar2 != null && (str6 = mrdVar2.b) == null) {
                        str6 = mrdVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (j3 == null) {
                            TLRPC.TL_theme tL_theme = ((z54) ri2Var.a.f.get(oi3Var.r)).b;
                            eqd Q0 = fqd.Q0(fqd.p0(tL_theme.settings.get(((z54) ri2Var.a.f.get(oi3Var.r)).d)));
                            if (Q0 != null) {
                                dqd dqdVar = (dqd) Q0.g0.get(tL_theme.id);
                                if (dqdVar == null) {
                                    dqdVar = Q0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = dqdVar.a;
                                Q0.u(i3);
                            }
                            j3 = Q0;
                        }
                        fqd.K1(j3, false, i3, view);
                        oi3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = oi3Var.c.d.size();
                            qi2Var = oi3Var.c;
                            if (i4 < size) {
                                qi2Var.E(oi3Var.h);
                                for (int i20 = 0; i20 < oi3Var.a.getChildCount(); i20++) {
                                    mtd mtdVar = (mtd) oi3Var.a.getChildAt(i20);
                                    if (mtdVar != view && (ptbVar = mtdVar.N) != null) {
                                        an.r(ptbVar);
                                        mtdVar.N.run();
                                    }
                                }
                                ((mtd) view).e();
                                if (j3 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((oi3Var.n == 1 || j3.o()) ? "lastDarkTheme" : "lastDayTheme", j3.k());
                                    edit.commit();
                                }
                                fqd.M1(eVar3);
                                break;
                            } else {
                                ((ri2) qi2Var.d.get(i4)).d = i4 == oi3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((z54) ri2Var.a.f.get(oi3Var.r)).e;
                if (j3 == null) {
                }
                fqd.K1(j3, false, i3, view);
                oi3Var.h = i;
                i4 = 0;
                while (true) {
                    size = oi3Var.c.d.size();
                    qi2Var = oi3Var.c;
                    if (i4 < size) {
                    }
                    ((ri2) qi2Var.d.get(i4)).d = i4 == oi3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((i14) this.b).l0((Context) this.c, i);
                break;
            case 13:
                ((to5) this.b).x0((Context) this.c, view, i);
                break;
            case 14:
                t86 t86Var = (t86) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                p86 p86Var = t86Var.o1;
                ArrayList arrayList3 = t86Var.r1;
                if (!t86Var.z1 && arrayList3.get(i) != t86Var.v1) {
                    t86Var.v1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof bp5;
                    if (z4) {
                        ((bp5) view).c(true, true);
                    } else if (view instanceof ewa) {
                        ((ewa) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = p86Var.getChildCount();
                    for (int i21 = 0; i21 < childCount; i21++) {
                        View childAt2 = p86Var.getChildAt(i21);
                        if (childAt2 != view) {
                            if (z4) {
                                ((bp5) childAt2).c(false, true);
                            } else if (view instanceof ewa) {
                                ((ewa) childAt2).b(false, true);
                            }
                        }
                    }
                    if (t86Var.u1 != 0) {
                        t86Var.C0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                hx6 hx6Var = (hx6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = hx6Var.o0;
                if (i == hx6Var.U) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(hx6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        wp7.w1(aee.w0).p4(user3, false, false);
                        hx6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == hx6Var.y) {
                    ui6 ui6Var = new ui6(0, hx6Var.n);
                    ui6Var.W = hx6Var.w0;
                    hx6Var.presentFragment(ui6Var);
                    break;
                } else {
                    int i22 = hx6Var.H;
                    if (i < i22 || i >= hx6Var.I) {
                        int i23 = hx6Var.L;
                        if (i < i23 || i >= hx6Var.M) {
                            if (i == hx6Var.R) {
                                if (!hx6Var.g0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(hx6Var.getParentActivity());
                                    alertDialog$Builder2.a.V = oo6.M0(2131751498, null);
                                    alertDialog$Builder2.a.X = oo6.M0(2131751499, null);
                                    alertDialog$Builder2.j(oo6.M0(2131751521, null), new vw6(hx6Var));
                                    alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                    hx6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i24 = hx6Var.Y;
                                if (i >= i24 && i < hx6Var.Z) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) hx6Var.q0.get(i - i24);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        hx6Var.getMessagesController().p4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    hx6 hx6Var2 = new hx6(hx6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    hx6Var2.u0(hx6Var.d, null);
                                    hx6Var.presentFragment(hx6Var2);
                                    break;
                                }
                            }
                        } else {
                            q56 q56Var = new q56(context2, (TLRPC.TL_chatInviteExported) hx6Var.n0.get(i - i23), hx6Var.d, hashMap, hx6Var, hx6Var.n, false, hx6Var.h);
                            hx6Var.p0 = q56Var;
                            q56Var.show();
                            break;
                        }
                    } else {
                        q56 q56Var2 = new q56(context2, (TLRPC.TL_chatInviteExported) hx6Var.m0.get(i - i22), hx6Var.d, hashMap, hx6Var, hx6Var.n, false, hx6Var.h);
                        hx6Var.p0 = q56Var2;
                        q56Var2.d2 = hx6Var.t0;
                        q56Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((h58) this.b).m0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).K0((Context) this.c, view, i);
                break;
            case 20:
                xl9 xl9Var = (xl9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = xl9Var.R1;
                if (view instanceof jka) {
                    jka jkaVar = (jka) view;
                    if (jkaVar.getBoost().cooldown_until_date > 0) {
                        new w51(xl9Var.c, xl9Var.K0).G(R.raw.chats_infotip, 5, an.X2(oo6.G(jq0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(jkaVar.getBoost())) {
                            arrayList4.remove(jkaVar.getBoost());
                        } else {
                            arrayList4.add(jkaVar.getBoost());
                        }
                        jkaVar.c(arrayList4.contains(jkaVar.getBoost()), true);
                        xl9Var.U0(true);
                        xl9Var.V1.a(arrayList4, chat2);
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
