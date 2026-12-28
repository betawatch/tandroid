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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k0 implements ye9 {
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
        f87 f87Var = (f87) this.b;
        d87 d87Var = (d87) this.c;
        if (i == 0) {
            f87Var.getClass();
            return;
        }
        x77 adapter = f87Var.getAdapter();
        if (adapter.A0 == null || adapter.l0) {
            int i2 = i - 1;
            Object J = f87Var.getAdapter().J(i2);
            int i3 = f87Var.getAdapter().b0;
            int i4 = f87Var.getAdapter().c0;
            if (f87Var.getAdapter().J != null && i2 == 1) {
                tub tubVar = f87Var.getAdapter().p0;
                if (tubVar == null && f87Var.getAdapter().K0 != null) {
                    tubVar = f87Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(f87Var.getAdapter().J);
                if (tubVar != null) {
                    str = "@" + pe2.K(tubVar, false);
                } else {
                    str = "";
                }
                d87Var.w0(i3, i4, h50.k(sb, str, " "), false);
                return;
            }
            if (f87Var.getAdapter().J != null && i2 == 0) {
                d87Var.w0(i3, i4, h50.k(new StringBuilder(), f87Var.getAdapter().J, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof uab) {
                    ((uab) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                d87Var.f0(tL_document, xa7.V(tL_document), f87Var.getAdapter().L(i2));
            } else if (J instanceof tub) {
                String K = pe2.K((tub) J, false);
                if (K != null) {
                    d87Var.w0(i3, i4, ss6.o("@", K, " "), false);
                }
            } else if (J instanceof qzc) {
                qzc qzcVar = (qzc) J;
                if (n6f.p(qzcVar) != null) {
                    d87Var.w0(i3, i4, "@" + n6f.p(qzcVar) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(rh4.q(n6f.k(qzcVar, false), " "));
                    spannableString.setSpan(new k3f(String.valueOf(qzcVar.id), 3, null), 0, spannableString.length(), 33);
                    d87Var.w0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                d87Var.w0(i3, i4, J + " ", false);
            } else if (J instanceof oy6) {
                String str2 = ((oy6) J).a;
                d87Var.H0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        d87Var.w0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = d87Var.S();
                        } catch (Exception e) {
                            tg4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = cn.e(b6f.w0, parseLong);
                        SpannableString spannableString2 = new SpannableString(xa7.V(e2));
                        spannableString2.setSpan(e2 != null ? new nn(e2, fontMetricsInt) : new nn(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        d87Var.w0(i3, i4, spannableString2, false);
                        f87Var.o(false);
                    }
                }
                d87Var.w0(i3, i4, str2, true);
                f87Var.o(false);
            }
            if (J instanceof frb) {
                frb frbVar = (frb) J;
                if ((!frbVar.type.equals("photo") || (frbVar.photo == null && frbVar.content == null)) && ((!frbVar.type.equals("gif") || (frbVar.document == null && frbVar.content == null)) && (!frbVar.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || frbVar.document == null))) {
                    d87Var.r0(frbVar, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(f87Var.getAdapter().V);
                f87Var.U = arrayList;
                PhotoViewer.s0().U1(null, f87Var.h, f87Var.a);
                PhotoViewer.s0().p1(arrayList, f87Var.getAdapter().M(i2), 3, false, f87Var.V, null);
            }
        }
    }

    private final void b(int i, View view) {
        ir8 ir8Var = (ir8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = ir8Var.t1;
        dr8 dr8Var = ir8Var.l1;
        if (nm.G1(context)) {
            ArrayList arrayList = ir8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof tfe) {
                    int S = dr8Var.S(i) - 1;
                    int Q = dr8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    hr8 hr8Var = (hr8) ir8Var.v1.get(S);
                    if (Q != hr8Var.b() || hashSet.contains(hr8Var)) {
                        return;
                    }
                    if (hr8Var.e && hr8Var.f < hr8Var.b.size()) {
                        int min = Math.min(hr8Var.f + 50, hr8Var.b.size());
                        hr8Var.f = min;
                        if (min == hr8Var.b.size()) {
                            hr8Var.e = false;
                        }
                        ir8Var.z0(null);
                        dr8Var.X(true);
                        return;
                    }
                    hashSet.add(hr8Var);
                    mzd mzdVar = new mzd();
                    mzdVar.peer = ir8Var.s1;
                    mzdVar.id = ir8Var.q1.j1();
                    mzdVar.limit = 50;
                    mzdVar.option = hr8Var.d;
                    mzdVar.offset = hr8Var.c;
                    ConnectionsManager.getInstance(ir8Var.a).sendRequest(mzdVar, new eh7(ir8Var, hr8Var, (byte) 10));
                    return;
                }
                if (view instanceof PollVotesAlert$UserCell) {
                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) view;
                    if (pollVotesAlert$UserCell.h == null && pollVotesAlert$UserCell.n == null) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    qzc qzcVar = pollVotesAlert$UserCell.h;
                    if (qzcVar != null) {
                        bundle.putLong("user_id", qzcVar.id);
                    } else {
                        bundle.putLong("chat_id", pollVotesAlert$UserCell.n.id);
                    }
                    ir8Var.dismiss();
                    e T = LaunchActivity.T();
                    if (T != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (T instanceof yv1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                qzc i3 = ((yv1) T).i();
                                ir8Var.k1.getChildAt(0);
                                if (i3 != null && i3.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.V3(i2);
                            } else {
                                tub tubVar = ((yv1) T).e;
                                if (tubVar != null && tubVar.id == pollVotesAlert$UserCell.n.id) {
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
        cca ccaVar = (cca) this.b;
        qkb qkbVar = (qkb) this.c;
        e eVar = qkbVar.f;
        yba ybaVar = ccaVar.x;
        lba lbaVar = ccaVar.r;
        if (i < 0 || i >= ybaVar.c.size()) {
            return;
        }
        vba vbaVar = (vba) ybaVar.c.get(i);
        zrc zrcVar = vbaVar.b;
        TL_stories.StoryReaction storyReaction = vbaVar.c;
        if (zrcVar instanceof asc) {
            qkbVar.L(ProfileActivity.m3(zrcVar.user_id));
            return;
        }
        if (zrcVar instanceof csc) {
            eVar.createOverlayStoryViewer().J(ccaVar.getContext(), ((csc) vbaVar.b).story, leb.a(lbaVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            qkbVar.L(ProfileActivity.m3(fj3.n(storyReaction.peer_id)));
            return;
        }
        if (!(storyReaction instanceof TL_stories.TL_storyReactionPublicRepost)) {
            if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                message = storyReaction.message;
            } else if (!(zrcVar instanceof bsc)) {
                return;
            } else {
                message = zrcVar.message;
            }
            Bundle bundle = new Bundle();
            long n = fj3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            qkbVar.L(new yv1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        bca bcaVar = ccaVar.I;
        int i2 = 0;
        int i3 = -1;
        if (bcaVar != null) {
            int size = bcaVar.i.size();
            while (i2 < ccaVar.I.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) ccaVar.I.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = fj3.n(tL_storyReactionPublicRepost.peer_id);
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
                ccaVar.K = new ydb(ccaVar.w, arrayList);
                ccaVar.L = i2;
                bca bcaVar2 = ccaVar.I;
                qkb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                Context context = ccaVar.getContext();
                ydb ydbVar = ccaVar.K;
                leb a = leb.a(lbaVar);
                a.e = new saa(bcaVar2, b);
                createOverlayStoryViewer.G(context, i3, ydbVar, a);
                return;
            }
        }
        ccaVar.K = null;
        eVar.createOverlayStoryViewer().J(ccaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, leb.a(lbaVar));
    }

    private final void d(int i, View view) {
        nve nveVar = (nve) this.b;
        ft1 ft1Var = (ft1) this.c;
        EditText editText = nveVar.w;
        long a = ((jve) nveVar.s.c.get(i)).a();
        yv1 yv1Var = ft1Var.a;
        if (yv1Var.n8()) {
            yv1Var.Ja(a);
        } else {
            nwe nweVar = yv1Var.k2;
            if (nweVar != null) {
                nweVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        nveVar.d();
    }

    private final void e(int i, View view) {
        ize izeVar = (ize) this.b;
        wie wieVar = (wie) this.c;
        d3f G = izeVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = izeVar.W1;
                if (charSequence == null || izeVar.V1) {
                    return;
                }
                nm.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (b6f.h(izeVar.a).p()) {
                    gj7.w1(izeVar.a).o4.M(0L, !r4.C(0L));
                    izeVar.dismiss();
                } else if (LaunchActivity.T() != null) {
                    new lt8(13, wieVar, izeVar.getContext()).show();
                }
            }
        }
    }

    private final void g(int i, View view) {
        String a0;
        String str;
        e7f e7fVar = (e7f) this.b;
        d7f d7fVar = (d7f) this.c;
        d3f G = e7fVar.S1.G(i - 1);
        if (G == null || !G.J(c7f.class) || G.e) {
            return;
        }
        boolean z = d7fVar.p;
        String str2 = d7fVar.d;
        int i2 = d7fVar.b;
        if (z) {
            return;
        }
        Object obj = G.H;
        if (obj == null) {
            if (!c.F(i2).R()) {
                f7f.j(d7fVar.o, "WALLET_UNAVAILABLE");
                return;
            }
            if (d7fVar.p) {
                return;
            }
            d7fVar.p = true;
            qud qudVar = new qud();
            qudVar.username = str2;
            Pattern pattern = f7f.a;
            ze zeVar = new ze(3, d7fVar.f, d7fVar.a);
            zeVar.setOnCancelListener(new xu0(d7fVar, ConnectionsManager.getInstance(i2).sendRequest(qudVar, new ata(d7fVar, zeVar, (byte) 26), 1024), (byte) 10));
            zeVar.r(300L);
            return;
        }
        TLObject tLObject = (TLObject) obj;
        gj7 w1 = gj7.w1(i2);
        long j = d7fVar.j;
        TLObject b2 = j == 0 ? null : j > 0 ? w1.b2(Long.valueOf(j)) : w1.O0(Long.valueOf(-j));
        String i3 = h50.i("@", str2);
        if (b2 != null || d7fVar.e.is_assigned_to_my_wallet) {
            String M0 = ki6.M0(2131750399, null);
            a0 = ki6.a0(null, null, 2131750400, i3, f7f.h(i2, b2), f7f.h(i2, tLObject));
            str = M0;
        } else {
            str = ki6.M0(2131750430, null);
            a0 = ki6.a0(null, null, 2131750431, i3, f7f.h(i2, tLObject));
        }
        f7f.b(d7fVar, tLObject, str, a0, new joe((Object) d7fVar, (Object) tLObject, (byte) 27));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x07f5  */
    @Override // ye9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, View view) {
        fj2 fj2Var;
        d3f G;
        int i2;
        Object O;
        ex2 ex2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        fg2 fg2Var;
        ghb ghbVar;
        byte b = 15;
        byte b2 = 3;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                r0 r0Var = (r0) this.b;
                wie wieVar = (wie) this.c;
                d3f G2 = r0Var.h2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, r0Var.getContext());
                    alertDialog$Builder.a.V = ki6.M0(2131754995, null);
                    alertDialog$Builder.a.X = ki6.M0(2131754994, null);
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    alertDialog$Builder.j(ki6.M0(2131751521, null), new l0(r0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                yp0 yp0Var = (yp0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = yp0Var.X1;
                if (view instanceof tob) {
                    tob tobVar = (tob) view;
                    int type = tobVar.getType();
                    boolean z = tobVar.e.h;
                    boolean z2 = !z;
                    tobVar.setChecked(z2);
                    int i5 = tob.P;
                    if (type == 0) {
                        yp0Var.r2 = z2;
                        yp0Var.b1(false, false);
                    } else if (type == 1) {
                        tobVar.setDivider(z2);
                        yp0Var.q2 = z2;
                        yp0Var.b1(false, false);
                        ko0 ko0Var = yp0Var.a2;
                        int i6 = 0;
                        while (true) {
                            if (i6 < ko0Var.e.size()) {
                                jo0 jo0Var = (jo0) ko0Var.e.get(i6);
                                if (jo0Var.a == 15) {
                                    byte b3 = jo0Var.l;
                                    int i7 = tob.P;
                                    if (b3 == 1) {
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
                                fj2 fj2Var2 = yp0Var.l2;
                                if (fj2Var2 != null) {
                                    ((waa) fj2Var2.b).Y0(1, arrayList);
                                    ((bp0) fj2Var2.c).k1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                fj2 fj2Var3 = yp0Var.l2;
                                if (fj2Var3 != null) {
                                    ((waa) fj2Var3.b).Y0(1, arrayList);
                                    ((bp0) fj2Var3.c).k1.E(1);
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
                        kf9 kf9Var = yp0Var.m1;
                        if (gh0Var.b()) {
                            for (int i10 = 0; i10 < kf9Var.getChildCount(); i10++) {
                                View childAt = kf9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(gh0Var)) {
                                    ((gh0) childAt).c(childAt == gh0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof f78) {
                    int selectedType2 = ((f78) view).getSelectedType();
                    if (yp0Var.d2 == selectedType2 && (fj2Var = yp0Var.l2) != null) {
                        ((waa) fj2Var.b).Y0(3, yp0Var.Y1);
                        ((bp0) fj2Var.c).k1.E(1);
                    }
                    yp0Var.d2 = selectedType2;
                    yp0Var.b1(false, false);
                    break;
                } else if (view instanceof rv3) {
                    yp0Var.f2 = ((ckc) ((rv3) view).getGifCode()).months;
                    yp0Var.b1(false, false);
                    yp0Var.a2.G();
                    break;
                } else if (view instanceof eb3) {
                    Context context = eVar.getContext();
                    long j = yp0Var.g2;
                    qp0 qp0Var = new qp0(yp0Var);
                    wie wieVar2 = yp0Var.K0;
                    nk nkVar = new nk(wieVar2);
                    int i11 = nkVar.b;
                    i75 i75Var = new i75(context, wieVar2);
                    ((dz0) i75Var.b).x0 = false;
                    wy7 wy7Var = new wy7(context, wieVar2);
                    int i12 = nkVar.a;
                    wy7Var.setTextColor(i12);
                    wy7Var.setTextOffset(nm.M(10.0f));
                    wy7Var.setItemCount(5);
                    vo0 vo0Var = new vo0(context, wieVar2);
                    vo0Var.setWrapSelectorWheel(true);
                    vo0Var.setAllItemsCount(24);
                    vo0Var.setItemCount(5);
                    vo0Var.setTextColor(i12);
                    vo0Var.setTextOffset(-nm.M(10.0f));
                    vo0Var.setTag("HOUR");
                    wo0 wo0Var = new wo0(context, wieVar2);
                    wo0Var.setWrapSelectorWheel(true);
                    wo0Var.setAllItemsCount(60);
                    wo0Var.setItemCount(5);
                    wo0Var.setTextColor(i12);
                    wo0Var.setTextOffset(-nm.M(34.0f));
                    uj ujVar = new uj(context, nkVar, wy7Var, vo0Var, wo0Var);
                    ujVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    ujVar.addView(frameLayout, nqh.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(ki6.M0(2131753242, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    du2.t(textView, 1, 20.0f);
                    frameLayout.addView(textView, nqh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new q8((byte) 16));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ujVar.addView(linearLayout, nqh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    yb ybVar = new yb(context, (byte) 16);
                    long f = gj7.w1(b6f.w0).r4.O0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(wy7Var, nqh.l(0.5f, 0, yv7.s4));
                    wy7Var.setMinValue(0);
                    wy7Var.setMaxValue(i14 - 1);
                    wy7Var.setWrapSelectorWheel(false);
                    wy7Var.setTag("DAY");
                    wy7Var.setFormatter(new po0(currentTimeMillis, calendar, i13, (byte) 0));
                    qo0 qo0Var = new qo0(ujVar, vo0Var, wo0Var, i15, i16, wy7Var);
                    wy7Var.setOnValueChangedListener(qo0Var);
                    vo0Var.setMinValue(0);
                    vo0Var.setMaxValue(23);
                    linearLayout.addView(vo0Var, nqh.l(0.2f, 0, yv7.s4));
                    vo0Var.setFormatter(new pn0(c == true ? 1 : 0));
                    vo0Var.setOnValueChangedListener(qo0Var);
                    wo0Var.setMinValue(0);
                    wo0Var.setMaxValue(11);
                    wo0Var.setValue(0);
                    wo0Var.setFormatter(new pn0((byte) 2));
                    linearLayout.addView(wo0Var, nqh.l(0.3f, 0, yv7.s4));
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
                        wy7Var.setValue(timeInMillis);
                        wy7Var.getValue();
                        qo0Var.f(wy7Var, wy7Var.getValue());
                        vo0Var.getValue();
                        qo0Var.f(vo0Var, vo0Var.getValue());
                    }
                    ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    ybVar.setGravity(17);
                    ybVar.setTextColor(nkVar.g);
                    ybVar.setTextSize(1, 14.0f);
                    ybVar.setTypeface(nm.o());
                    ybVar.setBackground(sie.e(nkVar.h, 8.0f));
                    ybVar.setText(ki6.M0(2131753498, "BoostingConfirm"));
                    ujVar.addView(ybVar, nqh.t(-1, 48, 83, 16, 15, 16, 16));
                    ybVar.setOnClickListener(new oh(calendar, wy7Var, vo0Var, wo0Var, qp0Var, i75Var));
                    dz0 dz0Var = (dz0) i75Var.b;
                    dz0Var.Q = ujVar;
                    dz0Var.show();
                    dz0Var.p0(i11);
                    dz0Var.E(i11);
                    nm.q3(dz0Var, ro2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof pa) {
                    fj2 fj2Var4 = yp0Var.l2;
                    if (fj2Var4 != null) {
                        ((waa) fj2Var4.b).Y0(2, yp0Var.W1);
                        ((bp0) fj2Var4.c).k1.E(1);
                        break;
                    }
                } else if (view instanceof g3b) {
                    mqc option = ((g3b) view).getOption();
                    if (option != null) {
                        yp0Var.j2 = option.stars;
                        yp0Var.b1(true, true);
                        yp0Var.a1(true);
                        yp0Var.S0();
                        break;
                    }
                } else if (view instanceof b7b) {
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
                mg2 mg2Var = (mg2) this.c;
                o4f o4fVar = et0Var.T1;
                if (o4fVar != null && (G = o4fVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof a0f) {
                        mg2Var.a(((a0f) obj).a);
                        et0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((ai1) this.b).M0((Context) this.c, i);
                break;
            case 5:
                ((jj1) this.b).e1((vub) this.c, view, i);
                break;
            case 6:
                wi1 wi1Var = (wi1) this.b;
                aj1 aj1Var = (aj1) this.c;
                jj1 jj1Var = wi1Var.c;
                int i17 = aj1Var.d;
                qje qjeVar = aj1Var.b;
                l01 l01Var = gj7.w1(i17).K3;
                if (l01Var != null) {
                    ArrayList arrayList2 = (ArrayList) l01Var.d;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((xi7) arrayList2.get(i)).c;
                        jj1Var.f = i2;
                        jj1Var.m1(true);
                        jj1Var.p1(true);
                        jj1Var.q1();
                        if (view.getLeft() >= nm.M(24.0f) + qjeVar.getPaddingLeft()) {
                            qjeVar.C0(-((nm.M(48.0f) + qjeVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (qjeVar.getMeasuredWidth() - qjeVar.getPaddingRight()) - nm.M(24.0f)) {
                            qjeVar.C0(g59.f(48.0f, qjeVar.getMeasuredWidth() - qjeVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                jj1Var.f = i2;
                jj1Var.m1(true);
                jj1Var.p1(true);
                jj1Var.q1();
                if (view.getLeft() >= nm.M(24.0f) + qjeVar.getPaddingLeft()) {
                }
                break;
            case 7:
                yv1 yv1Var = (yv1) this.b;
                TLObject tLObject = (TLObject) ((ec7) this.c).c.get(i);
                if (tLObject != null) {
                    yv1Var.T5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof qzc) {
                        bundle.putLong("user_id", ((qzc) tLObject).id);
                    } else if (tLObject instanceof tub) {
                        bundle.putLong("chat_id", ((tub) tLObject).id);
                    }
                    yv1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                v22 v22Var = (v22) this.b;
                wie wieVar3 = (wie) this.c;
                t12 t12Var = v22Var.F2;
                j22[] j22VarArr = v22Var.I1;
                e eVar2 = v22Var.n1;
                e R = eVar2 == null ? LaunchActivity.R() : eVar2;
                if (R != null && R.getParentActivity() != null) {
                    if (view instanceof l22) {
                        Activity parentActivity = R.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (v22Var.S2 || v22Var.T2 || !v22Var.K()) {
                                if (!v22Var.S2 && !v22Var.T2) {
                                    i92 i92Var = new i92(1, v22Var, wieVar3, v22Var.getContext());
                                    v22Var.X0 = i92Var;
                                    v22Var.d1(i92Var);
                                }
                                v22Var.d1(v22Var.s1);
                            }
                        } else if (intValue == 17) {
                            if (v22Var.F1 == null && (eVar2 instanceof yv1)) {
                                qzc i18 = ((yv1) eVar2).i();
                                if (v22.z0(i18)) {
                                    m52 m52Var = new m52(v22Var, v22Var.getContext(), v22Var.Q2, i18, wieVar3);
                                    v22Var.F1 = m52Var;
                                    j22VarArr[11] = m52Var;
                                }
                            }
                            j22 j22Var = v22Var.F1;
                            if (j22Var != null) {
                                v22Var.d1(j22Var);
                            }
                        } else if (intValue == 3) {
                            if (v22Var.U2 || !v22Var.K()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    nm.X(v22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                v22Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (v22Var.R2 || !v22Var.K()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    nm.X(v22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                v22Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (v22Var.X2 || !v22Var.K()) {
                                if (v22Var.X2 && v22Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    nm.X(v22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    v22Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((v22Var.X2 || !v22Var.K()) && nm.L1(eVar2)) {
                                if (v22Var.X2) {
                                    if (v22Var.x1 == null) {
                                        a62 a62Var = new a62(v22Var, v22Var.getContext(), wieVar3, (v22Var.L0 || v22Var.Y2) ? false : true);
                                        v22Var.x1 = a62Var;
                                        j22VarArr[5] = a62Var;
                                        y52 y52Var = v22Var.y4;
                                        if (y52Var != null) {
                                            a62Var.setDelegate(y52Var);
                                        } else {
                                            a62Var.setDelegate(new b12(v22Var, b));
                                        }
                                    }
                                    v22Var.d1(v22Var.x1);
                                } else {
                                    i92 i92Var2 = new i92(6, v22Var, wieVar3, v22Var.getContext());
                                    v22Var.X0 = i92Var2;
                                    v22Var.d1(i92Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (v22Var.V2 || !v22Var.K()) {
                                if (v22Var.V2) {
                                    v22Var.f1(true, null);
                                } else {
                                    i92 i92Var3 = new i92(9, v22Var, wieVar3, v22Var.getContext());
                                    v22Var.X0 = i92Var3;
                                    v22Var.d1(i92Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (v22Var.B1 == null) {
                                t82 t82Var = new t82(v22Var, v22Var.a, v22Var.getContext());
                                v22Var.B1 = t82Var;
                                j22VarArr[7] = t82Var;
                                t82Var.setupBlurredSearchField(v22Var.N4);
                            }
                            v22Var.d1(v22Var.B1);
                        } else if (intValue == 12) {
                            if (v22Var.W2 || !v22Var.K()) {
                                if (v22Var.W2) {
                                    if (v22Var.w1 == null) {
                                        o82 o82Var = new o82(v22Var, v22Var.getContext(), true, wieVar3, null);
                                        v22Var.w1 = o82Var;
                                        j22VarArr[12] = o82Var;
                                        o82Var.setDelegate(new b12(v22Var, (byte) 16));
                                    }
                                    v22Var.d1(v22Var.w1);
                                } else {
                                    i92 i92Var4 = new i92(9, v22Var, wieVar3, v22Var.getContext());
                                    v22Var.X0 = i92Var4;
                                    v22Var.d1(i92Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (v22Var.D1 == null) {
                                c52 c52Var = new c52(v22Var, v22Var.getContext(), wieVar3, true);
                                v22Var.D1 = c52Var;
                                j22VarArr[8] = c52Var;
                                c52Var.setDelegate(v22Var.h3);
                            }
                            v22Var.d1(v22Var.D1);
                        } else if (intValue == 14) {
                            if (v22Var.C1 == null) {
                                c52 c52Var2 = new c52(v22Var, v22Var.getContext(), wieVar3, false);
                                v22Var.C1 = c52Var2;
                                j22VarArr[9] = c52Var2;
                                c52Var2.setDelegate(v22Var.h3);
                            }
                            v22Var.d1(v22Var.C1);
                        } else if (intValue == 16) {
                            h92 h92Var = v22Var.E1;
                            if (h92Var == null) {
                                h92Var = new h92(v22Var.Q2, v22Var, wieVar3, v22Var.getContext());
                                v22Var.E1 = h92Var;
                                j22VarArr[10] = h92Var;
                            }
                            v22Var.d1(h92Var);
                        } else if (view.getTag() instanceof Integer) {
                            v22Var.g3.r1(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, v22Var.w0(), false, 0L);
                        }
                    } else if (view instanceof k22) {
                        k22 k22Var = (k22) view;
                        ppb ppbVar = k22Var.c;
                        if (ppbVar == null) {
                            v22Var.g3.W(k22Var.b);
                            v22Var.dismiss();
                        } else if (ppbVar.inactive) {
                            wa7.U(v22Var.getContext(), new av1(v22Var, k22Var, b2), null);
                        } else {
                            v22Var.a1(ppbVar.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = nm.M(70.0f);
                    int i19 = left - M;
                    if (i19 < 0) {
                        t12Var.C0(i19, 0, null);
                        break;
                    } else {
                        int i20 = right + M;
                        if (i20 > t12Var.getMeasuredWidth()) {
                            t12Var.C0(i20 - t12Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                i42 i42Var = (i42) this.b;
                wie wieVar4 = (wie) this.c;
                c42 c42Var = i42Var.T;
                of9 adapter = i42Var.O.getAdapter();
                e42 e42Var = i42Var.U;
                if (adapter == e42Var) {
                    O = e42Var.E(i);
                } else {
                    int S = c42Var.S(i);
                    int Q = c42Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        O = c42Var.O(S, Q);
                    }
                }
                if (O != null) {
                    if (i42Var.Q.isEmpty()) {
                        if (O instanceof ex2) {
                            ex2 ex2Var2 = (ex2) O;
                            qzc qzcVar = ex2Var2.m;
                            if (qzcVar != null) {
                                str3 = qzcVar.first_name;
                                str4 = qzcVar.last_name;
                            } else {
                                str3 = ex2Var2.i;
                                str4 = ex2Var2.j;
                            }
                            ex2Var = ex2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            qzc qzcVar2 = (qzc) O;
                            ex2 ex2Var3 = new ex2();
                            String str7 = qzcVar2.first_name;
                            ex2Var3.i = str7;
                            String str8 = qzcVar2.last_name;
                            ex2Var3.j = str8;
                            ex2Var3.e.add(qzcVar2.phone);
                            ex2Var3.m = qzcVar2;
                            ex2Var = ex2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        zf8 zf8Var = new zf8(i42Var.d.n1, ex2Var, null, null, null, null, str, str2, wieVar4);
                        zf8Var.D1 = new u32(i42Var);
                        zf8Var.show();
                        break;
                    } else {
                        i42Var.e0((h42) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((lf2) this.b).r0((Context) this.c, view, i);
                break;
            case 11:
                uf3 uf3Var = (uf3) this.b;
                e eVar3 = (e) this.c;
                gg2 gg2Var = (gg2) uf3Var.c.d.get(i);
                zie j2 = gg2Var.a.j(uf3Var.r);
                hke hkeVar = gg2Var.a.c;
                if (hkeVar == null) {
                    str5 = null;
                } else {
                    str5 = hkeVar.b;
                    if (str5 == null) {
                        str5 = hkeVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    hke hkeVar2 = gg2Var.a.c;
                    if (hkeVar2 != null && (str6 = hkeVar2.b) == null) {
                        str6 = hkeVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (j2 == null) {
                            TLRPC.TL_theme tL_theme = ((w24) gg2Var.a.f.get(uf3Var.r)).b;
                            zie Q0 = aje.Q0(aje.p0(tL_theme.settings.get(((w24) gg2Var.a.f.get(uf3Var.r)).d)));
                            if (Q0 != null) {
                                yie yieVar = (yie) Q0.g0.get(tL_theme.id);
                                if (yieVar == null) {
                                    yieVar = Q0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = yieVar.a;
                                Q0.u(i3);
                            }
                            j2 = Q0;
                        }
                        aje.K1(j2, false, i3, view);
                        uf3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = uf3Var.c.d.size();
                            fg2Var = uf3Var.c;
                            if (i4 < size) {
                                fg2Var.E(uf3Var.h);
                                for (int i21 = 0; i21 < uf3Var.a.getChildCount(); i21++) {
                                    bme bmeVar = (bme) uf3Var.a.getChildAt(i21);
                                    if (bmeVar != view && (ghbVar = bmeVar.N) != null) {
                                        nm.r(ghbVar);
                                        bmeVar.N.run();
                                    }
                                }
                                ((bme) view).e();
                                if (j2 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((uf3Var.n == 1 || j2.o()) ? "lastDarkTheme" : "lastDayTheme", j2.k());
                                    edit.commit();
                                }
                                aje.M1(eVar3);
                                break;
                            } else {
                                ((gg2) fg2Var.d.get(i4)).d = i4 == uf3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((w24) gg2Var.a.f.get(uf3Var.r)).e;
                if (j2 == null) {
                }
                aje.K1(j2, false, i3, view);
                uf3Var.h = i;
                i4 = 0;
                while (true) {
                    size = uf3Var.c.d.size();
                    fg2Var = uf3Var.c;
                    if (i4 < size) {
                    }
                    ((gg2) fg2Var.d.get(i4)).d = i4 == uf3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((hy3) this.b).l0((Context) this.c, i);
                break;
            case 13:
                ((jj5) this.b).x0((Context) this.c, view, i);
                break;
            case 14:
                y26 y26Var = (y26) this.b;
                tub tubVar = (tub) this.c;
                ov ovVar = y26Var.o1;
                ArrayList arrayList3 = y26Var.r1;
                if (!y26Var.z1 && arrayList3.get(i) != y26Var.v1) {
                    y26Var.v1 = (cic) arrayList3.get(i);
                    boolean z4 = view instanceof qj5;
                    if (z4) {
                        ((qj5) view).c(true, true);
                    } else if (view instanceof uma) {
                        ((uma) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = ovVar.getChildCount();
                    for (int i22 = 0; i22 < childCount; i22++) {
                        View childAt2 = ovVar.getChildAt(i22);
                        if (childAt2 != view) {
                            if (z4) {
                                ((qj5) childAt2).c(false, true);
                            } else if (view instanceof uma) {
                                ((uma) childAt2).b(false, true);
                            }
                        }
                    }
                    if (y26Var.u1 != 0) {
                        y26Var.C0(tubVar, true);
                        break;
                    }
                }
                break;
            case 15:
                xq6 xq6Var = (xq6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = xq6Var.o0;
                if (i == xq6Var.U) {
                    qzc qzcVar3 = (qzc) hashMap.get(Long.valueOf(xq6Var.e.admin_id));
                    if (qzcVar3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", qzcVar3.id);
                        gj7.w1(b6f.w0).p4(qzcVar3, false, false);
                        xq6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == xq6Var.y) {
                    sc6 sc6Var = new sc6(0, xq6Var.n);
                    sc6Var.W = xq6Var.w0;
                    xq6Var.presentFragment(sc6Var);
                    break;
                } else {
                    int i23 = xq6Var.H;
                    if (i < i23 || i >= xq6Var.I) {
                        int i24 = xq6Var.L;
                        if (i < i24 || i >= xq6Var.M) {
                            if (i == xq6Var.R) {
                                if (!xq6Var.g0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xq6Var.getParentActivity());
                                    alertDialog$Builder2.a.V = ki6.M0(2131751498, null);
                                    alertDialog$Builder2.a.X = ki6.M0(2131751499, null);
                                    alertDialog$Builder2.j(ki6.M0(2131751521, null), new pq6(xq6Var));
                                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                    xq6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i25 = xq6Var.Y;
                                if (i >= i25 && i < xq6Var.Z) {
                                    uub uubVar = (uub) xq6Var.q0.get(i - i25);
                                    if (hashMap.containsKey(Long.valueOf(uubVar.admin_id))) {
                                        xq6Var.getMessagesController().p4((qzc) hashMap.get(Long.valueOf(uubVar.admin_id)), false, false);
                                    }
                                    xq6 xq6Var2 = new xq6(xq6Var.n, uubVar.invites_count, uubVar.admin_id);
                                    xq6Var2.u0(xq6Var.d, null);
                                    xq6Var.presentFragment(xq6Var2);
                                    break;
                                }
                            }
                        } else {
                            b06 b06Var = new b06(context2, (xzb) xq6Var.n0.get(i - i24), xq6Var.d, hashMap, xq6Var, xq6Var.n, false, xq6Var.h);
                            xq6Var.p0 = b06Var;
                            b06Var.show();
                            break;
                        }
                    } else {
                        b06 b06Var2 = new b06(context2, (xzb) xq6Var.m0.get(i - i23), xq6Var.d, hashMap, xq6Var, xq6Var.n, false, xq6Var.h);
                        xq6Var.p0 = b06Var2;
                        b06Var2.d2 = xq6Var.t0;
                        b06Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((py7) this.b).m0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).K0((Context) this.c, view, i);
                break;
            case 20:
                sd9 sd9Var = (sd9) this.b;
                tub tubVar2 = (tub) this.c;
                ArrayList arrayList4 = sd9Var.R1;
                if (view instanceof hba) {
                    hba hbaVar = (hba) view;
                    if (hbaVar.getBoost().cooldown_until_date > 0) {
                        new u41(sd9Var.c, sd9Var.K0).G(R.raw.chats_infotip, 5, nm.X2(ki6.G(mp0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(hbaVar.getBoost())) {
                            arrayList4.remove(hbaVar.getBoost());
                        } else {
                            arrayList4.add(hbaVar.getBoost());
                        }
                        hbaVar.c(arrayList4.contains(hbaVar.getBoost()), true);
                        sd9Var.U0(true);
                        sd9Var.V1.a(tubVar2, arrayList4);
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
