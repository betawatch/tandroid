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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0 implements qg9 {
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
        l97 l97Var = (l97) this.b;
        j97 j97Var = (j97) this.c;
        if (i == 0) {
            l97Var.getClass();
            return;
        }
        d97 adapter = l97Var.getAdapter();
        if (adapter.A0 == null || adapter.l0) {
            int i2 = i - 1;
            Object J = l97Var.getAdapter().J(i2);
            int i3 = l97Var.getAdapter().b0;
            int i4 = l97Var.getAdapter().c0;
            if (l97Var.getAdapter().J != null && i2 == 1) {
                bxb bxbVar = l97Var.getAdapter().p0;
                if (bxbVar == null && l97Var.getAdapter().K0 != null) {
                    bxbVar = l97Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(l97Var.getAdapter().J);
                if (bxbVar != null) {
                    str = "@" + qe2.K(bxbVar, false);
                } else {
                    str = "";
                }
                j97Var.x0(i3, i4, h50.k(sb, str, " "), false);
                return;
            }
            if (l97Var.getAdapter().J != null && i2 == 0) {
                j97Var.x0(i3, i4, h50.k(new StringBuilder(), l97Var.getAdapter().J, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof ncb) {
                    ((ncb) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                j97Var.g0(tL_document, dc7.V(tL_document), l97Var.getAdapter().L(i2));
            } else if (J instanceof bxb) {
                String K = qe2.K((bxb) J, false);
                if (K != null) {
                    j97Var.x0(i3, i4, zt6.o("@", K, " "), false);
                }
            } else if (J instanceof k2d) {
                k2d k2dVar = (k2d) J;
                if (faf.p(k2dVar) != null) {
                    j97Var.x0(i3, i4, "@" + faf.p(k2dVar) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(sh4.q(faf.k(k2dVar, false), " "));
                    spannableString.setSpan(new c7f(String.valueOf(k2dVar.id), 3, null), 0, spannableString.length(), 33);
                    j97Var.x0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                j97Var.x0(i3, i4, J + " ", false);
            } else if (J instanceof vz6) {
                String str2 = ((vz6) J).a;
                j97Var.H0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        j97Var.x0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = j97Var.S();
                        } catch (Exception e) {
                            ug4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = cn.e(t9f.w0, parseLong);
                        SpannableString spannableString2 = new SpannableString(dc7.V(e2));
                        spannableString2.setSpan(e2 != null ? new nn(e2, fontMetricsInt) : new nn(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        j97Var.x0(i3, i4, spannableString2, false);
                        l97Var.o(false);
                    }
                }
                j97Var.x0(i3, i4, str2, true);
                l97Var.o(false);
            }
            if (J instanceof ntb) {
                ntb ntbVar = (ntb) J;
                if ((!ntbVar.type.equals("photo") || (ntbVar.photo == null && ntbVar.content == null)) && ((!ntbVar.type.equals("gif") || (ntbVar.document == null && ntbVar.content == null)) && (!ntbVar.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || ntbVar.document == null))) {
                    j97Var.t0(ntbVar, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(l97Var.getAdapter().V);
                l97Var.U = arrayList;
                PhotoViewer.s0().U1(null, l97Var.h, l97Var.a);
                PhotoViewer.s0().p1(arrayList, l97Var.getAdapter().M(i2), 3, false, l97Var.V, null);
            }
        }
    }

    private final void b(int i, View view) {
        at8 at8Var = (at8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = at8Var.t1;
        vs8 vs8Var = at8Var.l1;
        if (nm.G1(context)) {
            ArrayList arrayList = at8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof pie) {
                    int S = vs8Var.S(i) - 1;
                    int Q = vs8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    zs8 zs8Var = (zs8) at8Var.v1.get(S);
                    if (Q != zs8Var.b() || hashSet.contains(zs8Var)) {
                        return;
                    }
                    if (zs8Var.e && zs8Var.f < zs8Var.b.size()) {
                        int min = Math.min(zs8Var.f + 50, zs8Var.b.size());
                        zs8Var.f = min;
                        if (min == zs8Var.b.size()) {
                            zs8Var.e = false;
                        }
                        at8Var.z0(null);
                        vs8Var.X(true);
                        return;
                    }
                    hashSet.add(zs8Var);
                    j2e j2eVar = new j2e();
                    j2eVar.peer = at8Var.s1;
                    j2eVar.id = at8Var.q1.j1();
                    j2eVar.limit = 50;
                    j2eVar.option = zs8Var.d;
                    j2eVar.offset = zs8Var.c;
                    ConnectionsManager.getInstance(at8Var.a).sendRequest(j2eVar, new se7(at8Var, zs8Var, (byte) 11));
                    return;
                }
                if (view instanceof PollVotesAlert$UserCell) {
                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) view;
                    if (pollVotesAlert$UserCell.h == null && pollVotesAlert$UserCell.n == null) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    k2d k2dVar = pollVotesAlert$UserCell.h;
                    if (k2dVar != null) {
                        bundle.putLong("user_id", k2dVar.id);
                    } else {
                        bundle.putLong("chat_id", pollVotesAlert$UserCell.n.id);
                    }
                    at8Var.dismiss();
                    e T = LaunchActivity.T();
                    if (T != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (T instanceof yv1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                k2d i3 = ((yv1) T).i();
                                at8Var.k1.getChildAt(0);
                                if (i3 != null && i3.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.V3(i2);
                            } else {
                                bxb bxbVar = ((yv1) T).e;
                                if (bxbVar != null && bxbVar.id == pollVotesAlert$UserCell.n.id) {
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
        wda wdaVar = (wda) this.b;
        lmb lmbVar = (lmb) this.c;
        e eVar = lmbVar.f;
        sda sdaVar = wdaVar.x;
        fda fdaVar = wdaVar.r;
        if (i < 0 || i >= sdaVar.c.size()) {
            return;
        }
        pda pdaVar = (pda) sdaVar.c.get(i);
        ruc rucVar = pdaVar.b;
        TL_stories.StoryReaction storyReaction = pdaVar.c;
        if (rucVar instanceof suc) {
            lmbVar.L(ProfileActivity.m3(rucVar.user_id));
            return;
        }
        if (rucVar instanceof uuc) {
            eVar.createOverlayStoryViewer().J(wdaVar.getContext(), ((uuc) pdaVar.b).story, fgb.a(fdaVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            lmbVar.L(ProfileActivity.m3(gj3.n(storyReaction.peer_id)));
            return;
        }
        if (!(storyReaction instanceof TL_stories.TL_storyReactionPublicRepost)) {
            if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                message = storyReaction.message;
            } else if (!(rucVar instanceof tuc)) {
                return;
            } else {
                message = rucVar.message;
            }
            Bundle bundle = new Bundle();
            long n = gj3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            lmbVar.L(new yv1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        vda vdaVar = wdaVar.I;
        int i2 = 0;
        int i3 = -1;
        if (vdaVar != null) {
            int size = vdaVar.i.size();
            while (i2 < wdaVar.I.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) wdaVar.I.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = gj3.n(tL_storyReactionPublicRepost.peer_id);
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
            wdaVar.K = null;
            eVar.createOverlayStoryViewer().J(wdaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, fgb.a(fdaVar));
            return;
        }
        wdaVar.K = new rfb(wdaVar.w, arrayList);
        wdaVar.L = i2;
        vda vdaVar2 = wdaVar.I;
        lmb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = wdaVar.getContext();
        rfb rfbVar = wdaVar.K;
        fgb a = fgb.a(fdaVar);
        a.e = new w6a(vdaVar2, (byte) 5);
        createOverlayStoryViewer.G(context, i3, rfbVar, a);
    }

    private final void d(int i, View view) {
        rye ryeVar = (rye) this.b;
        ht1 ht1Var = (ht1) this.c;
        EditText editText = ryeVar.w;
        long a = ((nye) ryeVar.s.c.get(i)).a();
        yv1 yv1Var = ht1Var.a;
        if (yv1Var.n8()) {
            yv1Var.Ja(a);
        } else {
            rze rzeVar = yv1Var.k2;
            if (rzeVar != null) {
                rzeVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        ryeVar.d();
    }

    private final void e(int i, View view) {
        r2f r2fVar = (r2f) this.b;
        ule uleVar = (ule) this.c;
        v6f G = r2fVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = r2fVar.W1;
                if (charSequence == null || r2fVar.V1) {
                    return;
                }
                nm.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (t9f.h(r2fVar.a).p()) {
                    mk7.w1(r2fVar.a).o4.U(0L, !r4.F(0L));
                    r2fVar.dismiss();
                } else if (LaunchActivity.T() != null) {
                    new dv8(13, uleVar, r2fVar.getContext()).show();
                }
            }
        }
    }

    private final void g(int i, View view) {
        String a0;
        String str;
        xaf xafVar = (xaf) this.b;
        waf wafVar = (waf) this.c;
        v6f G = xafVar.S1.G(i - 1);
        if (G == null || !G.J(vaf.class) || G.e) {
            return;
        }
        boolean z = wafVar.p;
        String str2 = wafVar.d;
        int i2 = wafVar.b;
        if (z) {
            return;
        }
        Object obj = G.H;
        byte b = 3;
        if (obj == null) {
            if (!c.F(i2).R()) {
                yaf.j(wafVar.o, "WALLET_UNAVAILABLE");
                return;
            }
            if (wafVar.p) {
                return;
            }
            wafVar.p = true;
            lxd lxdVar = new lxd();
            lxdVar.username = str2;
            Pattern pattern = yaf.a;
            ze zeVar = new ze(3, wafVar.f, wafVar.a);
            zeVar.setOnCancelListener(new xu0(wafVar, ConnectionsManager.getInstance(i2).sendRequest(lxdVar, new sua(wafVar, zeVar, (byte) 27), 1024), (byte) 10));
            zeVar.r(300L);
            return;
        }
        TLObject tLObject = (TLObject) obj;
        mk7 w1 = mk7.w1(i2);
        long j = wafVar.j;
        TLObject b2 = j == 0 ? null : j > 0 ? w1.b2(Long.valueOf(j)) : w1.O0(Long.valueOf(-j));
        String i3 = h50.i("@", str2);
        if (b2 != null || wafVar.e.is_assigned_to_my_wallet) {
            String M0 = fj6.M0(2131750399, null);
            a0 = fj6.a0(null, null, 2131750400, i3, yaf.h(i2, b2), yaf.h(i2, tLObject));
            str = M0;
        } else {
            str = fj6.M0(2131750430, null);
            a0 = fj6.a0(null, null, 2131750431, i3, yaf.h(i2, tLObject));
        }
        yaf.b(wafVar, tLObject, str, a0, new jaf(wafVar, tLObject, b));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0342 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07e2  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x07f7  */
    @Override // qg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, View view) {
        gj2 gj2Var;
        v6f G;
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
        gg2 gg2Var;
        vib vibVar;
        byte b = 15;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                r0 r0Var = (r0) this.b;
                ule uleVar = (ule) this.c;
                v6f G2 = r0Var.h2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, r0Var.getContext());
                    alertDialog$Builder.a.V = fj6.M0(2131754995, null);
                    alertDialog$Builder.a.X = fj6.M0(2131754994, null);
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    alertDialog$Builder.j(fj6.M0(2131751521, null), new l0(r0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                yp0 yp0Var = (yp0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = yp0Var.X1;
                if (view instanceof brb) {
                    brb brbVar = (brb) view;
                    int type = brbVar.getType();
                    boolean z = brbVar.e.h;
                    boolean z2 = !z;
                    brbVar.setChecked(z2);
                    int i5 = brb.P;
                    if (type == 0) {
                        yp0Var.r2 = z2;
                        yp0Var.b1(false, false);
                    } else if (type == 1) {
                        brbVar.setDivider(z2);
                        yp0Var.q2 = z2;
                        yp0Var.b1(false, false);
                        ko0 ko0Var = yp0Var.a2;
                        int i6 = 0;
                        while (true) {
                            if (i6 < ko0Var.e.size()) {
                                jo0 jo0Var = (jo0) ko0Var.e.get(i6);
                                if (jo0Var.a == 15) {
                                    byte b2 = jo0Var.l;
                                    int i7 = brb.P;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            ko0Var.s(i8);
                                        } else {
                                            ko0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        yp0Var.a2.G();
                        boolean z3 = yp0Var.q2;
                        pp0 pp0Var = yp0Var.s2;
                        if (z3) {
                            nm.r(pp0Var);
                        } else {
                            nm.i3(pp0Var, 250L);
                        }
                    }
                }
                if (view instanceof gh0) {
                    if (view instanceof np0) {
                        int selectedType = ((np0) view).getSelectedType();
                        int i9 = np0.w;
                        if (selectedType == 2) {
                            if (yp0Var.b2 == selectedType) {
                                gj2 gj2Var2 = yp0Var.l2;
                                if (gj2Var2 != null) {
                                    ((qca) gj2Var2.b).Y0(1, arrayList);
                                    ((bp0) gj2Var2.c).k1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                gj2 gj2Var3 = yp0Var.l2;
                                if (gj2Var3 != null) {
                                    ((qca) gj2Var3.b).Y0(1, arrayList);
                                    ((bp0) gj2Var3.c).k1.E(1);
                                }
                            } else {
                                yp0Var.c2 = selectedType;
                                yp0Var.b1(true, true);
                                yp0Var.a1(true);
                                yp0Var.S0();
                            }
                        }
                        yp0Var.b2 = selectedType;
                        yp0Var.b1(true, true);
                        yp0Var.a1(true);
                        yp0Var.S0();
                    } else {
                        gh0 gh0Var = (gh0) view;
                        ch9 ch9Var = yp0Var.m1;
                        if (gh0Var.b()) {
                            for (int i10 = 0; i10 < ch9Var.getChildCount(); i10++) {
                                View childAt = ch9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(gh0Var)) {
                                    ((gh0) childAt).c(childAt == gh0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof x88) {
                    int selectedType2 = ((x88) view).getSelectedType();
                    if (yp0Var.d2 == selectedType2 && (gj2Var = yp0Var.l2) != null) {
                        ((qca) gj2Var.b).Y0(3, yp0Var.Y1);
                        ((bp0) gj2Var.c).k1.E(1);
                    }
                    yp0Var.d2 = selectedType2;
                    yp0Var.b1(false, false);
                    break;
                } else if (view instanceof sv3) {
                    yp0Var.f2 = ((umc) ((sv3) view).getGifCode()).months;
                    yp0Var.b1(false, false);
                    yp0Var.a2.G();
                    break;
                } else if (view instanceof fb3) {
                    Context context = eVar.getContext();
                    long j = yp0Var.g2;
                    qp0 qp0Var = new qp0(yp0Var);
                    ule uleVar2 = yp0Var.K0;
                    nk nkVar = new nk(uleVar2);
                    int i11 = nkVar.b;
                    j75 j75Var = new j75(context, uleVar2);
                    ((dz0) j75Var.b).x0 = false;
                    c08 c08Var = new c08(context, uleVar2);
                    int i12 = nkVar.a;
                    c08Var.setTextColor(i12);
                    c08Var.setTextOffset(nm.M(10.0f));
                    c08Var.setItemCount(5);
                    vo0 vo0Var = new vo0(context, uleVar2);
                    vo0Var.setWrapSelectorWheel(true);
                    vo0Var.setAllItemsCount(24);
                    vo0Var.setItemCount(5);
                    vo0Var.setTextColor(i12);
                    vo0Var.setTextOffset(-nm.M(10.0f));
                    vo0Var.setTag("HOUR");
                    wo0 wo0Var = new wo0(context, uleVar2);
                    wo0Var.setWrapSelectorWheel(true);
                    wo0Var.setAllItemsCount(60);
                    wo0Var.setItemCount(5);
                    wo0Var.setTextColor(i12);
                    wo0Var.setTextOffset(-nm.M(34.0f));
                    uj ujVar = new uj(context, nkVar, c08Var, vo0Var, wo0Var);
                    ujVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    ujVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(fj6.M0(2131753242, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    eu2.t(textView, 1, 20.0f);
                    frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new q8((byte) 16));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ujVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    yb ybVar = new yb(context, (byte) 16);
                    long f = mk7.w1(t9f.w0).r4.Q0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(c08Var, euh.l(0.5f, 0, ex7.s4));
                    c08Var.setMinValue(0);
                    c08Var.setMaxValue(i14 - 1);
                    c08Var.setWrapSelectorWheel(false);
                    c08Var.setTag("DAY");
                    c08Var.setFormatter(new po0(currentTimeMillis, calendar, i13, (byte) 0));
                    qo0 qo0Var = new qo0(ujVar, vo0Var, wo0Var, i15, i16, c08Var);
                    c08Var.setOnValueChangedListener(qo0Var);
                    vo0Var.setMinValue(0);
                    vo0Var.setMaxValue(23);
                    linearLayout.addView(vo0Var, euh.l(0.2f, 0, ex7.s4));
                    vo0Var.setFormatter(new pn0(c == true ? 1 : 0));
                    vo0Var.setOnValueChangedListener(qo0Var);
                    wo0Var.setMinValue(0);
                    wo0Var.setMaxValue(11);
                    wo0Var.setValue(0);
                    wo0Var.setFormatter(new pn0((byte) 2));
                    linearLayout.addView(wo0Var, euh.l(0.3f, 0, ex7.s4));
                    wo0Var.setOnValueChangedListener(qo0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        wo0Var.setValue(calendar.get(12) / 5);
                        vo0Var.setValue(calendar.get(11));
                        c08Var.setValue(timeInMillis);
                        c08Var.getValue();
                        qo0Var.f(c08Var, c08Var.getValue());
                        vo0Var.getValue();
                        qo0Var.f(vo0Var, vo0Var.getValue());
                    }
                    ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    ybVar.setGravity(17);
                    ybVar.setTextColor(nkVar.g);
                    ybVar.setTextSize(1, 14.0f);
                    ybVar.setTypeface(nm.o());
                    ybVar.setBackground(qle.e(nkVar.h, 8.0f));
                    ybVar.setText(fj6.M0(2131753498, "BoostingConfirm"));
                    ujVar.addView(ybVar, euh.t(-1, 48, 83, 16, 15, 16, 16));
                    ybVar.setOnClickListener(new oh(calendar, c08Var, vo0Var, wo0Var, qp0Var, j75Var));
                    dz0 dz0Var = (dz0) j75Var.b;
                    dz0Var.Q = ujVar;
                    dz0Var.show();
                    dz0Var.p0(i11);
                    dz0Var.E(i11);
                    nm.q3(dz0Var, so2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof pa) {
                    gj2 gj2Var4 = yp0Var.l2;
                    if (gj2Var4 != null) {
                        ((qca) gj2Var4.b).Y0(2, yp0Var.W1);
                        ((bp0) gj2Var4.c).k1.E(1);
                        break;
                    }
                } else if (view instanceof z4b) {
                    etc option = ((z4b) view).getOption();
                    if (option != null) {
                        yp0Var.j2 = option.stars;
                        yp0Var.b1(true, true);
                        yp0Var.a1(true);
                        yp0Var.S0();
                        break;
                    }
                } else if (view instanceof u8b) {
                    yp0Var.e2 = true;
                    yp0Var.b1(true, true);
                    break;
                }
                break;
            case 2:
                ((hq0) this.b).M0((Context) this.c, view, i);
                break;
            case 3:
                et0 et0Var = (et0) this.b;
                ng2 ng2Var = (ng2) this.c;
                f8f f8fVar = et0Var.T1;
                if (f8fVar != null && (G = f8fVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof p3f) {
                        ng2Var.a(((p3f) obj).a);
                        et0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((bi1) this.b).M0((Context) this.c, i);
                break;
            case 5:
                ((kj1) this.b).e1((dxb) this.c, view, i);
                break;
            case 6:
                xi1 xi1Var = (xi1) this.b;
                bj1 bj1Var = (bj1) this.c;
                kj1 kj1Var = xi1Var.c;
                int i17 = bj1Var.d;
                ome omeVar = bj1Var.b;
                l01 l01Var = mk7.w1(i17).K3;
                if (l01Var != null) {
                    ArrayList arrayList2 = (ArrayList) l01Var.d;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((ck7) arrayList2.get(i)).c;
                        kj1Var.f = i2;
                        kj1Var.m1(true);
                        kj1Var.p1(true);
                        kj1Var.q1();
                        if (view.getLeft() >= nm.M(24.0f) + omeVar.getPaddingLeft()) {
                            omeVar.C0(-((nm.M(48.0f) + omeVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (omeVar.getMeasuredWidth() - omeVar.getPaddingRight()) - nm.M(24.0f)) {
                            omeVar.C0(y69.f(48.0f, omeVar.getMeasuredWidth() - omeVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                kj1Var.f = i2;
                kj1Var.m1(true);
                kj1Var.p1(true);
                kj1Var.q1();
                if (view.getLeft() >= nm.M(24.0f) + omeVar.getPaddingLeft()) {
                }
                break;
            case 7:
                yv1 yv1Var = (yv1) this.b;
                TLObject tLObject = (TLObject) ((kd7) this.c).c.get(i);
                if (tLObject != null) {
                    yv1Var.T5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof k2d) {
                        bundle.putLong("user_id", ((k2d) tLObject).id);
                    } else if (tLObject instanceof bxb) {
                        bundle.putLong("chat_id", ((bxb) tLObject).id);
                    }
                    yv1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                w22 w22Var = (w22) this.b;
                ule uleVar3 = (ule) this.c;
                u12 u12Var = w22Var.F2;
                k22[] k22VarArr = w22Var.I1;
                e eVar2 = w22Var.n1;
                e R = eVar2 == null ? LaunchActivity.R() : eVar2;
                if (R != null && R.getParentActivity() != null) {
                    if (view instanceof m22) {
                        Activity parentActivity = R.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (w22Var.S2 || w22Var.T2 || !w22Var.K()) {
                                if (!w22Var.S2 && !w22Var.T2) {
                                    j92 j92Var = new j92(1, w22Var, uleVar3, w22Var.getContext());
                                    w22Var.X0 = j92Var;
                                    w22Var.d1(j92Var);
                                }
                                w22Var.d1(w22Var.s1);
                            }
                        } else if (intValue == 17) {
                            if (w22Var.F1 == null && (eVar2 instanceof yv1)) {
                                k2d i18 = ((yv1) eVar2).i();
                                if (w22.z0(i18)) {
                                    n52 n52Var = new n52(w22Var, w22Var.getContext(), w22Var.Q2, i18, uleVar3);
                                    w22Var.F1 = n52Var;
                                    k22VarArr[11] = n52Var;
                                }
                            }
                            k22 k22Var = w22Var.F1;
                            if (k22Var != null) {
                                w22Var.d1(k22Var);
                            }
                        } else if (intValue == 3) {
                            if (w22Var.U2 || !w22Var.K()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    nm.X(w22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                w22Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (w22Var.R2 || !w22Var.K()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    nm.X(w22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                w22Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (w22Var.X2 || !w22Var.K()) {
                                if (w22Var.X2 && w22Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    nm.X(w22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    w22Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((w22Var.X2 || !w22Var.K()) && nm.L1(eVar2)) {
                                if (w22Var.X2) {
                                    if (w22Var.x1 == null) {
                                        b62 b62Var = new b62(w22Var, w22Var.getContext(), uleVar3, (w22Var.L0 || w22Var.Y2) ? false : true);
                                        w22Var.x1 = b62Var;
                                        k22VarArr[5] = b62Var;
                                        z52 z52Var = w22Var.y4;
                                        if (z52Var != null) {
                                            b62Var.setDelegate(z52Var);
                                        } else {
                                            b62Var.setDelegate(new c12(w22Var, b));
                                        }
                                    }
                                    w22Var.d1(w22Var.x1);
                                } else {
                                    j92 j92Var2 = new j92(6, w22Var, uleVar3, w22Var.getContext());
                                    w22Var.X0 = j92Var2;
                                    w22Var.d1(j92Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (w22Var.V2 || !w22Var.K()) {
                                if (w22Var.V2) {
                                    w22Var.f1(true, null);
                                } else {
                                    j92 j92Var3 = new j92(9, w22Var, uleVar3, w22Var.getContext());
                                    w22Var.X0 = j92Var3;
                                    w22Var.d1(j92Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (w22Var.B1 == null) {
                                u82 u82Var = new u82(w22Var, w22Var.a, w22Var.getContext());
                                w22Var.B1 = u82Var;
                                k22VarArr[7] = u82Var;
                                u82Var.setupBlurredSearchField(w22Var.N4);
                            }
                            w22Var.d1(w22Var.B1);
                        } else if (intValue == 12) {
                            if (w22Var.W2 || !w22Var.K()) {
                                if (w22Var.W2) {
                                    if (w22Var.w1 == null) {
                                        p82 p82Var = new p82(w22Var, w22Var.getContext(), true, uleVar3, null);
                                        w22Var.w1 = p82Var;
                                        k22VarArr[12] = p82Var;
                                        p82Var.setDelegate(new c12(w22Var, (byte) 16));
                                    }
                                    w22Var.d1(w22Var.w1);
                                } else {
                                    j92 j92Var4 = new j92(9, w22Var, uleVar3, w22Var.getContext());
                                    w22Var.X0 = j92Var4;
                                    w22Var.d1(j92Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (w22Var.D1 == null) {
                                d52 d52Var = new d52(w22Var, w22Var.getContext(), uleVar3, true);
                                w22Var.D1 = d52Var;
                                k22VarArr[8] = d52Var;
                                d52Var.setDelegate(w22Var.h3);
                            }
                            w22Var.d1(w22Var.D1);
                        } else if (intValue == 14) {
                            if (w22Var.C1 == null) {
                                d52 d52Var2 = new d52(w22Var, w22Var.getContext(), uleVar3, false);
                                w22Var.C1 = d52Var2;
                                k22VarArr[9] = d52Var2;
                                d52Var2.setDelegate(w22Var.h3);
                            }
                            w22Var.d1(w22Var.C1);
                        } else if (intValue == 16) {
                            i92 i92Var = w22Var.E1;
                            if (i92Var == null) {
                                i92Var = new i92(w22Var.Q2, w22Var, uleVar3, w22Var.getContext());
                                w22Var.E1 = i92Var;
                                k22VarArr[10] = i92Var;
                            }
                            w22Var.d1(i92Var);
                        } else if (view.getTag() instanceof Integer) {
                            w22Var.g3.r1(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, w22Var.w0(), false, 0L);
                        }
                    } else if (view instanceof l22) {
                        l22 l22Var = (l22) view;
                        wrb wrbVar = l22Var.c;
                        if (wrbVar == null) {
                            w22Var.g3.V(l22Var.b);
                            w22Var.dismiss();
                        } else if (wrbVar.inactive) {
                            cc7.S(w22Var.getContext(), new ox1(w22Var, l22Var, (byte) 2), null);
                        } else {
                            w22Var.a1(wrbVar.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = nm.M(70.0f);
                    int i19 = left - M;
                    if (i19 < 0) {
                        u12Var.C0(i19, 0, null);
                        break;
                    } else {
                        int i20 = right + M;
                        if (i20 > u12Var.getMeasuredWidth()) {
                            u12Var.C0(i20 - u12Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                j42 j42Var = (j42) this.b;
                ule uleVar4 = (ule) this.c;
                d42 d42Var = j42Var.T;
                gh9 adapter = j42Var.O.getAdapter();
                f42 f42Var = j42Var.U;
                if (adapter == f42Var) {
                    O = f42Var.E(i);
                } else {
                    int S = d42Var.S(i);
                    int Q = d42Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        O = d42Var.O(S, Q);
                    }
                }
                if (O != null) {
                    if (j42Var.Q.isEmpty()) {
                        if (O instanceof gx2) {
                            gx2 gx2Var2 = (gx2) O;
                            k2d k2dVar = gx2Var2.m;
                            if (k2dVar != null) {
                                str3 = k2dVar.first_name;
                                str4 = k2dVar.last_name;
                            } else {
                                str3 = gx2Var2.i;
                                str4 = gx2Var2.j;
                            }
                            gx2Var = gx2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            k2d k2dVar2 = (k2d) O;
                            gx2 gx2Var3 = new gx2();
                            String str7 = k2dVar2.first_name;
                            gx2Var3.i = str7;
                            String str8 = k2dVar2.last_name;
                            gx2Var3.j = str8;
                            gx2Var3.e.add(k2dVar2.phone);
                            gx2Var3.m = k2dVar2;
                            gx2Var = gx2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        rh8 rh8Var = new rh8(j42Var.d.n1, gx2Var, null, null, null, null, str, str2, uleVar4);
                        rh8Var.D1 = new v32(j42Var);
                        rh8Var.show();
                        break;
                    } else {
                        j42Var.e0((i42) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((mf2) this.b).r0((Context) this.c, view, i);
                break;
            case 11:
                vf3 vf3Var = (vf3) this.b;
                e eVar3 = (e) this.c;
                hg2 hg2Var = (hg2) vf3Var.c.d.get(i);
                xle j2 = hg2Var.a.j(vf3Var.r);
                fne fneVar = hg2Var.a.c;
                if (fneVar == null) {
                    str5 = null;
                } else {
                    str5 = fneVar.b;
                    if (str5 == null) {
                        str5 = fneVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    fne fneVar2 = hg2Var.a.c;
                    if (fneVar2 != null && (str6 = fneVar2.b) == null) {
                        str6 = fneVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (j2 == null) {
                            TLRPC.TL_theme tL_theme = ((x24) hg2Var.a.f.get(vf3Var.r)).b;
                            xle Q0 = yle.Q0(yle.p0(tL_theme.settings.get(((x24) hg2Var.a.f.get(vf3Var.r)).d)));
                            if (Q0 != null) {
                                wle wleVar = (wle) Q0.g0.get(tL_theme.id);
                                if (wleVar == null) {
                                    wleVar = Q0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = wleVar.a;
                                Q0.u(i3);
                            }
                            j2 = Q0;
                        }
                        yle.K1(j2, false, i3, view);
                        vf3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = vf3Var.c.d.size();
                            gg2Var = vf3Var.c;
                            if (i4 < size) {
                                gg2Var.E(vf3Var.h);
                                for (int i21 = 0; i21 < vf3Var.a.getChildCount(); i21++) {
                                    zoe zoeVar = (zoe) vf3Var.a.getChildAt(i21);
                                    if (zoeVar != view && (vibVar = zoeVar.N) != null) {
                                        nm.r(vibVar);
                                        zoeVar.N.run();
                                    }
                                }
                                ((zoe) view).e();
                                if (j2 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((vf3Var.n == 1 || j2.o()) ? "lastDarkTheme" : "lastDayTheme", j2.k());
                                    edit.commit();
                                }
                                yle.M1(eVar3);
                                break;
                            } else {
                                ((hg2) gg2Var.d.get(i4)).d = i4 == vf3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((x24) hg2Var.a.f.get(vf3Var.r)).e;
                if (j2 == null) {
                }
                yle.K1(j2, false, i3, view);
                vf3Var.h = i;
                i4 = 0;
                while (true) {
                    size = vf3Var.c.d.size();
                    gg2Var = vf3Var.c;
                    if (i4 < size) {
                    }
                    ((hg2) gg2Var.d.get(i4)).d = i4 == vf3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((iy3) this.b).l0((Context) this.c, i);
                break;
            case 13:
                ((lj5) this.b).x0((Context) this.c, view, i);
                break;
            case 14:
                z26 z26Var = (z26) this.b;
                bxb bxbVar = (bxb) this.c;
                ov ovVar = z26Var.o1;
                ArrayList arrayList3 = z26Var.r1;
                if (!z26Var.z1 && arrayList3.get(i) != z26Var.v1) {
                    z26Var.v1 = (ukc) arrayList3.get(i);
                    boolean z4 = view instanceof sj5;
                    if (z4) {
                        ((sj5) view).c(true, true);
                    } else if (view instanceof qoa) {
                        ((qoa) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = ovVar.getChildCount();
                    for (int i22 = 0; i22 < childCount; i22++) {
                        View childAt2 = ovVar.getChildAt(i22);
                        if (childAt2 != view) {
                            if (z4) {
                                ((sj5) childAt2).c(false, true);
                            } else if (view instanceof qoa) {
                                ((qoa) childAt2).b(false, true);
                            }
                        }
                    }
                    if (z26Var.u1 != 0) {
                        z26Var.C0(bxbVar, true);
                        break;
                    }
                }
                break;
            case 15:
                sr6 sr6Var = (sr6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = sr6Var.o0;
                if (i == sr6Var.U) {
                    k2d k2dVar3 = (k2d) hashMap.get(Long.valueOf(sr6Var.e.admin_id));
                    if (k2dVar3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", k2dVar3.id);
                        mk7.w1(t9f.w0).n4(k2dVar3, false, false);
                        sr6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == sr6Var.y) {
                    wc6 wc6Var = new wc6(0, sr6Var.n);
                    wc6Var.W = sr6Var.w0;
                    sr6Var.presentFragment(wc6Var);
                    break;
                } else {
                    int i23 = sr6Var.H;
                    if (i < i23 || i >= sr6Var.I) {
                        int i24 = sr6Var.L;
                        if (i < i24 || i >= sr6Var.M) {
                            if (i == sr6Var.R) {
                                if (!sr6Var.g0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(sr6Var.getParentActivity());
                                    alertDialog$Builder2.a.V = fj6.M0(2131751498, null);
                                    alertDialog$Builder2.a.X = fj6.M0(2131751499, null);
                                    alertDialog$Builder2.j(fj6.M0(2131751521, null), new kr6(sr6Var));
                                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                    sr6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i25 = sr6Var.Y;
                                if (i >= i25 && i < sr6Var.Z) {
                                    cxb cxbVar = (cxb) sr6Var.q0.get(i - i25);
                                    if (hashMap.containsKey(Long.valueOf(cxbVar.admin_id))) {
                                        sr6Var.getMessagesController().n4((k2d) hashMap.get(Long.valueOf(cxbVar.admin_id)), false, false);
                                    }
                                    sr6 sr6Var2 = new sr6(sr6Var.n, cxbVar.invites_count, cxbVar.admin_id);
                                    sr6Var2.u0(sr6Var.d, null);
                                    sr6Var.presentFragment(sr6Var2);
                                    break;
                                }
                            }
                        } else {
                            c06 c06Var = new c06(context2, (o2c) sr6Var.n0.get(i - i24), sr6Var.d, hashMap, sr6Var, sr6Var.n, false, sr6Var.h);
                            sr6Var.p0 = c06Var;
                            c06Var.show();
                            break;
                        }
                    } else {
                        c06 c06Var2 = new c06(context2, (o2c) sr6Var.m0.get(i - i23), sr6Var.d, hashMap, sr6Var, sr6Var.n, false, sr6Var.h);
                        sr6Var.p0 = c06Var2;
                        c06Var2.d2 = sr6Var.t0;
                        c06Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((vz7) this.b).m0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).K0((Context) this.c, view, i);
                break;
            case 20:
                kf9 kf9Var = (kf9) this.b;
                bxb bxbVar2 = (bxb) this.c;
                ArrayList arrayList4 = kf9Var.R1;
                if (view instanceof bda) {
                    bda bdaVar = (bda) view;
                    if (bdaVar.getBoost().cooldown_until_date > 0) {
                        new v41(kf9Var.c, kf9Var.K0).G(R.raw.chats_infotip, 5, nm.X2(fj6.G(mp0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(bdaVar.getBoost())) {
                            arrayList4.remove(bdaVar.getBoost());
                        } else {
                            arrayList4.add(bdaVar.getBoost());
                        }
                        bdaVar.c(arrayList4.contains(bdaVar.getBoost()), true);
                        kf9Var.U0(true);
                        kf9Var.V1.a(bxbVar2, arrayList4);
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
                e(i, view);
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
