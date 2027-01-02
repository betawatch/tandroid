// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pg1 extends e implements fq7 {
    public static int U0 = 10;
    public static final int[] V0 = {jq7.V, jq7.r, jq7.s, jq7.C, jq7.I0};
    public String A0;
    public xj6 B0;
    public final ep C0;
    public final HashMap D0;
    public HashMap E0;
    public boolean F0;
    public final gg1 G0;
    public ox6 H;
    public ig1 H0;
    public ng1 I;
    public final ArrayList I0;
    public TextView J;
    public final xj6 J0;
    public ru1 K;
    public eg1 K0;
    public FrameLayout L;
    public int L0;
    public x72 M;
    public ag1 M0;
    public LinearLayout N;
    public nb2 N0;
    public ImageView O;
    public int O0;
    public ac P;
    public final og1 P0;
    public pl1 Q;
    public long Q0;
    public t7 R;
    public int R0;
    public long S;
    public int S0;
    public boolean T;
    public final RectF T0;
    public boolean U;
    public AnimatorSet V;
    public boolean W;
    public final int[] X;
    public boolean Y;
    public boolean Z;
    public final p25 a;
    public xy1 a0;
    public final bn0 b;
    public hg1 b0;
    public final bn0 c;
    public n57 c0;
    public final kr3 d;
    public TLRPC.ChannelParticipant d0;
    public final int e;
    public FrameLayout e0;
    public final jlb f;
    public ImageView f0;
    public nka g0;
    public final ArrayList h;
    public ke h0;
    public my i0;
    public TextureView j0;
    private Path k0;
    public int l0;
    public int m0;
    public FrameLayout n;
    public boolean n0;
    public boolean o0;
    public final xj6 p0;
    public final xj6 q0;
    public View r;
    public final HashMap r0;
    public RadialProgressView s;
    public final ArrayList s0;
    public final ArrayList t0;
    public final HashSet u0;
    public boolean v0;
    public pv w;
    public boolean w0;
    public UndoView x;
    public boolean x0;
    public nt y;
    public ArrayList y0;
    public vkb z0;

    public pg1(jlb jlbVar) {
        super(null);
        this.h = new ArrayList();
        this.X = new int[]{2};
        this.l0 = -1;
        this.m0 = 0;
        this.n0 = true;
        this.o0 = false;
        this.p0 = new xj6();
        this.q0 = new xj6();
        this.r0 = new HashMap();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new HashSet();
        this.z0 = null;
        this.A0 = "";
        this.C0 = new ep(V0);
        this.D0 = new HashMap();
        this.G0 = new gg1(this);
        this.I0 = new ArrayList();
        this.J0 = new xj6();
        this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.P0 = new og1(this);
        this.R0 = -1;
        this.T0 = new RectF();
        n15 n15Var = this.glassEngine;
        n15Var.a = new xf1(this);
        p25 p25Var = new p25();
        this.a = p25Var;
        bn0 bn0Var = new bn0(p25Var, p25Var, p25Var);
        this.b = bn0Var;
        bn0Var.j = n15Var;
        if (Build.VERSION.SDK_INT < 31 || !yda.f()) {
            this.d = null;
            this.e = 0;
            bn0 bn0Var2 = new bn0(p25Var, p25Var, p25Var);
            this.c = bn0Var2;
            bn0Var2.j = this.glassEngine;
        } else {
            kr3 kr3Var = new kr3(false);
            this.d = kr3Var;
            this.glassEngine.a(kr3Var);
            o25 o25Var = new o25(p25Var);
            o25Var.d = kr3Var;
            o25Var.e = -3;
            o25Var.f = p25Var;
            if (a3i.e(262144)) {
                o25 o25Var2 = new o25(p25Var);
                o25Var2.d = kr3Var;
                o25Var2.e = -2;
                o25Var2.f = p25Var;
                bn0 bn0Var3 = new bn0(o25Var2, o25Var2, o25Var2);
                this.c = bn0Var3;
                bn0Var3.j = this.glassEngine;
                int M = a3i.e(262144) ? pm.M(8.0f) : pm.M(48.0f);
                bn0Var3.d = M;
                bn0Var3.e = M;
                bn0Var3.k = true;
                this.e = 0;
            } else {
                bn0 bn0Var4 = new bn0(o25Var, o25Var, o25Var);
                this.c = bn0Var4;
                bn0Var4.j = this.glassEngine;
                int M2 = a3i.e(262144) ? pm.M(8.0f) : pm.M(48.0f);
                bn0Var4.d = M2;
                bn0Var4.e = M2;
                this.e = pm.M(48.0f);
            }
        }
        this.f = jlbVar;
    }

    public static bu8 X0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (jm2 jm2Var : (jm2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), jm2.class)) {
            if (jm2Var != null) {
                Drawable drawable = jm2Var.c;
                if (drawable instanceof bu8) {
                    return (bu8) drawable;
                }
            }
        }
        return null;
    }

    public static void l1(int i, n57 n57Var) {
        if (n57Var == null) {
            return;
        }
        if (i <= 0) {
            rqc rqcVar = n57Var.k.reply_markup;
            if (rqcVar instanceof sqc) {
                ((sqc) rqcVar).rows.clear();
            }
            rqc rqcVar2 = n57Var.k.reply_markup;
            if (rqcVar2 instanceof xqc) {
                ((xqc) rqcVar2).rows.clear();
            }
        } else {
            sqc sqcVar = new sqc();
            n57Var.k.reply_markup = sqcVar;
            y7c y7cVar = new y7c();
            sqcVar.rows.add(y7cVar);
            c8c c8cVar = new c8c();
            c8cVar.text = md6.G(i, "EventLogExpandMore", new Object[0]);
            y7cVar.buttons.add(c8cVar);
        }
        n57Var.y5();
    }

    public static CharSequence n1(SpannableStringBuilder spannableStringBuilder) {
        int t = pm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            mu1.p();
            spannableStringBuilder.setSpan(mu1.g(pm.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final n57 Q0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        n57 n57Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t0;
            if (i >= arrayList2.size()) {
                n57Var = null;
                break;
            }
            n57Var = (n57) arrayList2.get(i);
            if (n57Var != null && n57Var.U == s92.b && n57Var.J0 == j) {
                break;
            }
            i++;
        }
        if (n57Var == null) {
            lgc lgcVar = new lgc();
            lgcVar.dialog_id = -this.f.id;
            lgcVar.id = -1;
            try {
                lgcVar.date = ((n57) arrayList.get(0)).k.date;
            } catch (Exception e) {
                xc4.g(e, true);
            }
            n57Var = new n57(this.currentAccount, lgcVar, false, false);
        }
        w8d b2 = getMessagesController().b2(Long.valueOf(j2));
        n57Var.U = s92.b;
        if (!z2 || arrayList.size() <= 1) {
            n57Var.J0 = -1L;
        } else {
            n57Var.J0 = j;
        }
        byte b3 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n57.T5(md6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new p10(b3)).distinct().map(new zf1(this, b)).filter(new of(b3)).limit(4L).toArray())), "un1", b2));
        if (z2 && arrayList.size() > 1) {
            bu8 X0 = X0(n57Var.v);
            if (X0 == null) {
                X0 = new bu8(md6.M0(z ? 2131750959 : 2131750958, null));
                Typeface o = pm.o();
                wo woVar = X0.a;
                woVar.x(o);
                woVar.w(pm.M(10.0f));
                if (X0.c != -1) {
                    X0.c = -1;
                    X0.invalidateSelf();
                }
                X0.a(503316480);
            } else {
                X0.a.t(md6.M0(z ? 2131750959 : 2131750958, null), false, true);
            }
            X0.setBounds(0, 0, X0.getIntrinsicWidth(), pm.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new jm2(0, X0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        n57Var.v = spannableStringBuilder;
        n57 n57Var2 = arrayList.size() > 0 ? (n57) b50.g(1, arrayList) : null;
        if (n57Var2 != null) {
            long j3 = n57Var2.T;
            xj6 xj6Var = this.J0;
            if (!xj6Var.d(j3)) {
                long j4 = n57Var2.T;
                int i2 = U0;
                U0 = i2 + 1;
                xj6Var.k(j4, Integer.valueOf(i2));
            }
            n57Var.m1 = ((Integer) xj6Var.f(n57Var2.T)).intValue();
        }
        return n57Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r6.putLong("ban_chat_id", r0.id);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(Bundle bundle, long j) {
        jlb jlbVar = this.f;
        if (!jlbVar.megagroup || this.y0 == null || !lc2.w(2, jlbVar)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.y0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.y0.get(i);
            if (n57.G1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void S0(n57 n57Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(R.string.AppName, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.j(md6.M0(2131747363, null), null);
        if (n57Var.D == 3) {
            bfVar.X = md6.M0(2131747714, null);
        } else {
            bfVar.X = md6.a0(null, null, 2131747741, n57Var.I0().mime_type);
        }
        showDialog(bfVar);
    }

    public final void T0(boolean z) {
        nt ntVar = this.y;
        if (ntVar == null || this.n0) {
            return;
        }
        int K0 = ntVar.K0();
        if ((K0 == -1 ? 0 : Math.abs(this.y.M0() - K0) + 1) > 0) {
            this.I.getClass();
            if (K0 > (z ? 4 : 1) || this.w0 || this.v0) {
                return;
            }
            f1(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (ut6.e0(r1.currentAccount).E0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (ut6.e0(r1.currentAccount).R.containsKey(r10.short_name) == false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean U0(View view, float f, float f2) {
        Integer num;
        Integer num2;
        char c;
        boolean z;
        String str;
        Integer num3;
        rib ribVar;
        Integer num4;
        String str2;
        a9c a9cVar;
        w8d b2;
        pg1 pg1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        n57 messageObject = view instanceof nb2 ? ((nb2) view).getMessageObject() : view instanceof pl1 ? ((pl1) view).getMessageObject() : null;
        if (messageObject == null) {
            return false;
        }
        rib ribVar2 = messageObject.L1;
        int i = messageObject.D;
        if (i != 6) {
            if (i == 10 || i == 11 || i == 16) {
                num = 5;
                num2 = 10;
                if (messageObject.j1() != 0) {
                    c = 1;
                }
            } else {
                if (n57.f5(messageObject.k)) {
                    num = 5;
                } else if (messageObject.G4() || messageObject.V2()) {
                    num = 5;
                    a5c o1 = n57.o1(messageObject.k);
                    if (o1 instanceof k5c) {
                        num2 = 10;
                    } else {
                        num2 = 10;
                        if (o1 instanceof m5c) {
                        }
                        c = 2;
                    }
                } else {
                    if (messageObject.u4()) {
                        if (messageObject.u4()) {
                            boolean z2 = i21.a;
                        }
                        if (messageObject.D != 12) {
                            num = 5;
                            num2 = 10;
                            c = '\b';
                        } else {
                            num = 5;
                            num2 = 10;
                            if (messageObject.T3()) {
                                c = 3;
                            }
                            c = 2;
                        }
                    }
                    if ((messageObject.k.media instanceof zec) || messageObject.I0() != null || messageObject.W3() || n57.Z4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            sc4 fileLoader = pg1Var.getFileLoader();
                            z = z3;
                            a9c a9cVar2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (sc4.P(a9cVar2, false, true).exists()) {
                                z = true;
                            }
                        }
                        if (z) {
                            if (messageObject.I0() != null && (str = messageObject.I0().mime_type) != null) {
                                if (messageObject.M0().toLowerCase().endsWith("attheme")) {
                                    num2 = 10;
                                    c = '\n';
                                } else if (str.endsWith("/xml")) {
                                    num2 = 10;
                                    c = 5;
                                } else if (str.endsWith("/png") || str.endsWith("/jpg") || str.endsWith("/jpeg")) {
                                    num2 = 10;
                                    c = 6;
                                }
                            }
                            num2 = 10;
                            c = 4;
                        }
                    }
                    if (messageObject.D != 12) {
                    }
                }
                num2 = 10;
                c = 2;
            }
            pg1Var.c0 = messageObject;
            if (pg1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            n57 n57Var = messageObject;
            jlb jlbVar = pg1Var.f;
            if (jlbVar == null || ribVar2 == null) {
                num3 = valueOf4;
            } else {
                sib sibVar = ribVar2.action;
                num3 = valueOf4;
                if (sibVar instanceof xjb) {
                    xjb xjbVar = (xjb) sibVar;
                    if (xjbVar.invite != null) {
                        ou5 ou5Var = new ou5(getParentActivity(), xjbVar.invite, getMessagesController().P0(jlbVar.id), null, this, jlbVar.id, false, lc2.V(jlbVar));
                        ou5Var.d2 = false;
                        ou5Var.show();
                        return true;
                    }
                }
                pg1Var = this;
            }
            if (ribVar2 != null) {
                num4 = 4;
                if ((!(ribVar2.action instanceof mjb) || ribVar2.user_id != pg1Var.getMessagesController().R3) && !(ribVar2.action instanceof kkb)) {
                    ribVar = ribVar2;
                } else {
                    if (view instanceof pl1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = pg1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(pg1Var.getThemedColor(eve.pj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, pm.M(10.0f), pm.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) md6.M0(2131750918, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) md6.M0(2131752454, null));
                        spannableStringBuilder.setSpan(new a41(pg1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        w31 I = d41.b0(pg1Var).I(R.raw.msg_antispam, md6.M0(2131752397, null), pm.L2(md6.M0(2131752398, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    ribVar = ribVar2;
                    b50.t(null, 2131745748, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                ribVar = ribVar2;
                num4 = 4;
            }
            n57 n57Var2 = pg1Var.c0;
            if (n57Var2.D == 0 || n57Var2.z != null) {
                b50.u(null, 2131751690, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                rib ribVar3 = pg1Var.c0.L1;
                if (ribVar3 != null) {
                    sib sibVar2 = ribVar3.action;
                    if (sibVar2 instanceof fjb) {
                        fjb fjbVar = (fjb) sibVar2;
                        a5c a5cVar = fjbVar.new_stickerset;
                        if (a5cVar == null || (a5cVar instanceof j5c)) {
                            a5cVar = fjbVar.prev_stickerset;
                        }
                        a5c a5cVar2 = a5cVar;
                        if (a5cVar2 != null) {
                            showDialog(new i2b(getParentActivity(), this, a5cVar2, null, null, null));
                            return true;
                        }
                    } else if (sibVar2 instanceof yib) {
                        gf5 gf5Var = new gf5(jlbVar.id, 0);
                        nlb P0 = pg1Var.getMessagesController().P0(jlbVar.id);
                        if (P0 != null) {
                            gf5Var.r0(P0);
                            pg1Var.presentFragment(gf5Var);
                        }
                    } else if ((sibVar2 instanceof zib) && lc2.y(13, jlbVar)) {
                        ki2 ki2Var = new ki2(pg1Var.getParentActivity(), jlbVar);
                        ki2Var.u1 = new t25(pg1Var);
                        pg1Var.showDialog(ki2Var);
                    }
                }
            } else if (c == 3) {
                fec fecVar = pg1Var.c0.k.media;
                if ((fecVar instanceof ifc) && n57.a4(fecVar.webpage.document)) {
                    b50.u(null, 2131745459, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    b50.t(null, 2131754170, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(md6.M0(2131745460, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(md6.M0(2131744982, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        b50.t(null, 2131754168, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(md6.M0(2131745460, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(md6.M0(2131744982, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        b50.u(null, 2131745458, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(md6.M0(2131745460, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(md6.M0(2131744982, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        a9c a9cVar3 = pg1Var.c0.k;
                        if (n57.s1(a9cVar3) == null || !n57.S3(n57.s1(a9cVar3).document)) {
                            arrayList.add(md6.M0(2131754362, null));
                        } else {
                            arrayList.add(md6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = pg1Var.c0.k.media.user_id;
                        w8d b22 = j != 0 ? rd7.w1(pg1Var.currentAccount).b2(Long.valueOf(j)) : null;
                        if (b22 != null && b22.id != yhf.h(pg1Var.currentAccount).e() && wu2.r(pg1Var.currentAccount).j0.get(Long.valueOf(b22.id)) == null) {
                            b50.t(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(pg1Var.c0.k.media.phone_number)) {
                            b50.u(null, 2131751690, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(md6.M0(2131752577, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (n57.Z4(pg1Var.c0.k)) {
                b50.u(null, 2131745458, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(md6.M0(2131744982, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (pg1Var.c0.W3()) {
                    b50.u(null, 2131745440, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(md6.M0(2131744982, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (pg1Var.c0.I0() != null) {
                        if (n57.a4(pg1Var.c0.I0())) {
                            str2 = null;
                            b50.u(null, 2131745459, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        b50.u(str2, 2131745460, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(md6.M0(2131744982, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        b50.u(null, 2131745458, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            rib ribVar4 = ribVar;
            bg1 bg1Var = new bg1(pg1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (lc2.w(2, jlbVar) && ribVar4 != null) {
                sib sibVar3 = ribVar4.action;
                if (((sibVar3 instanceof mjb) || (sibVar3 instanceof pjb) || (sibVar3 instanceof wjb) || (sibVar3 instanceof xjb) || (sibVar3 instanceof yjb)) && (a9cVar = n57Var.k) != null && a9cVar.from_id != null && (b2 = pg1Var.getMessagesController().b2(Long.valueOf(pg1Var.c0.k.from_id.user_id))) != null && !hif.D(b2)) {
                    pg1Var.getMessagesController().M0(jlbVar, b2, new jv0(pg1Var, arrayList, arrayList3, arrayList2, bg1Var, (byte) 2));
                    return true;
                }
            }
            bg1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        pg1Var.c0 = messageObject;
        if (pg1Var.getParentActivity() != null) {
        }
    }

    public final TextureView V0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.h0 == null) {
            ke keVar = new ke((byte) 8, (Context) getParentActivity(), (Object) this);
            this.h0 = keVar;
            keVar.setOutlineProvider(new jk((byte) 2));
            this.h0.setClipToOutline(true);
            this.h0.setWillNotDraw(false);
            this.h0.setVisibility(4);
            my myVar = new my(getParentActivity());
            this.i0 = myVar;
            myVar.setBackgroundColor(0);
            if (z) {
                this.h0.addView(this.i0, f2i.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.j0 = textureView;
            textureView.setOpaque(false);
            this.i0.addView(this.j0, f2i.c(-1.0f, -1));
        }
        if (this.h0.getParent() == null) {
            hg1 hg1Var = this.b0;
            ke keVar2 = this.h0;
            int i = pm.u;
            hg1Var.addView(keVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.h0.setVisibility(4);
        this.i0.setDrawingReady(false);
        return this.j0;
    }

    public final void W0() {
        ArrayList arrayList;
        rib ribVar;
        rib ribVar2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.I0.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList4 = this.s0;
            if (i >= arrayList4.size()) {
                ArrayList arrayList5 = this.t0;
                arrayList5.clear();
                arrayList5.addAll(arrayList2);
                return;
            }
            n57 n57Var = (n57) arrayList4.get(i);
            long j = (n57Var == null || (ribVar2 = n57Var.L1) == null || !(ribVar2.action instanceof mjb)) ? 0L : ribVar2.user_id;
            if (n57Var.m1 <= 0) {
                int i2 = U0;
                U0 = i2 + 1;
                n57Var.m1 = i2;
            }
            int i3 = i + 1;
            n57 n57Var2 = i3 < arrayList4.size() ? (n57) arrayList4.get(i3) : null;
            long j2 = (n57Var2 == null || (ribVar = n57Var2.L1) == null || !(ribVar.action instanceof mjb)) ? 0L : ribVar.user_id;
            if (j != 0) {
                arrayList3.add(n57Var);
            } else {
                arrayList2.add(n57Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                rqc rqcVar = n57Var.k.reply_markup;
                boolean z = (rqcVar instanceof sqc) && !((sqc) rqcVar).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((n57) arrayList3.get(size2)).U == s92.b; size2--) {
                    arrayList6.add((n57) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    n57 n57Var3 = (n57) b50.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.A0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(n57Var3.T);
                    HashSet hashSet = this.u0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            l1(0, (n57) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        l1(arrayList3.size() - 1, n57Var3);
                        arrayList2.add(n57Var3);
                    }
                    rqc rqcVar2 = n57Var3.k.reply_markup;
                    if (z != ((rqcVar2 instanceof sqc) && !((sqc) rqcVar2).rows.isEmpty())) {
                        n57Var3.M1 = true;
                        this.I.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.I.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = n57Var.T;
                    n57 Q0 = Q0(j3, n57Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(Q0);
                }
                if (!arrayList6.isEmpty()) {
                    n57 n57Var4 = (n57) b50.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(Q0(n57Var4.T, n57Var4.L1.user_id, arrayList6, true, false));
                }
                arrayList.clear();
            }
            i = i3;
            arrayList3 = arrayList;
        }
    }

    public final void Y0(boolean z) {
        if (this.Q.getTag() == null || this.T) {
            return;
        }
        if (!this.W || this.U) {
            this.Q.setTag(null);
            if (!z) {
                AnimatorSet animatorSet = this.V;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.V = null;
                }
                this.Q.setAlpha(0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.V = animatorSet2;
            animatorSet2.setDuration(150L);
            this.V.playTogether(ObjectAnimator.ofFloat(this.Q, "alpha", 0.0f));
            this.V.addListener(new cz0(this, (byte) 5));
            this.V.setStartDelay(500L);
            this.V.start();
        }
    }

    public final void Z0(int i) {
        kr3 kr3Var;
        if (Build.VERSION.SDK_INT < 31 || (kr3Var = this.d) == null) {
            return;
        }
        if (h3h.a(i, 4)) {
            x15 e = this.glassEngine.e();
            e.b(this.w.getY(), this.b0.getWidth(), this.w.getY() + this.w.getHeight());
            kr3Var.h(e);
        }
        hg1 hg1Var = this.b0;
        Objects.requireNonNull(hg1Var);
        kr3Var.e(new wc0(hg1Var, (byte) 3), this.b0.getWidth(), this.b0.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [n57, org.telegram.tgnet.TLRPC$ChannelParticipant] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(int i, ArrayList arrayList, Integer num) {
        jlb O0;
        File file;
        w8d b2;
        if (this.c0 == null || i >= arrayList.size()) {
            return;
        }
        int intValue = num.intValue();
        eg1 eg1Var = this.K0;
        if (eg1Var != null) {
            eg1Var.dismiss();
        }
        n57 n57Var = this.c0;
        if (n57Var != null) {
            ?? r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            if (intValue != 3) {
                if (intValue == 4) {
                    String str = n57Var.k.attachPath;
                    if (str != null && str.length() > 0 && !op1.u(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        sc4 fileLoader = getFileLoader();
                        a9c a9cVar = this.c0.k;
                        fileLoader.getClass();
                        str = sc4.P(a9cVar, false, true).toString();
                    }
                    int i2 = this.c0.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || i21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.c0 = null;
                            this.d0 = null;
                            return;
                        }
                        MediaController.b0(str, getParentActivity(), this.c0.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = n57Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.c0.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        sc4 fileLoader2 = getFileLoader();
                        a9c a9cVar2 = this.c0.k;
                        fileLoader2.getClass();
                        File P = sc4.P(a9cVar2, false, true);
                        if (P.exists()) {
                            file = P;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            nt ntVar = this.y;
                            if (ntVar != null) {
                                if (ntVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.l0 = K0;
                                    k79 k79Var = (k79) this.w.N(K0);
                                    if (k79Var != null) {
                                        this.m0 = k79Var.a.getTop();
                                    } else {
                                        this.l0 = -1;
                                    }
                                } else {
                                    this.l0 = -1;
                                }
                            }
                            dve r = eve.r(file, this.c0.M0(), null, true);
                            if (r != null) {
                                presentFragment(new oxe(r));
                            } else {
                                this.l0 = -1;
                                if (getParentActivity() == null) {
                                    this.c0 = null;
                                    this.d0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = md6.M0(R.string.AppName, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M0;
                                bfVar.X = md6.M0(2131748842, null);
                                alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                showDialog(bfVar);
                            }
                        } else if (md6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.c0 = null;
                                this.d0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M02 = md6.M0(R.string.AppName, null);
                            bf bfVar2 = alertDialog$Builder2.a;
                            bfVar2.V = M02;
                            bfVar2.X = md6.M0(2131748843, null);
                            alertDialog$Builder2.j(md6.M0(2131747363, null), null);
                            showDialog(bfVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = n57Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !op1.u(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        sc4 fileLoader3 = getFileLoader();
                        a9c a9cVar3 = this.c0.k;
                        fileLoader3.getClass();
                        str3 = sc4.P(a9cVar3, false, true).toString();
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType(this.c0.I0().mime_type);
                    if (Build.VERSION.SDK_INT >= 24) {
                        try {
                            Activity parentActivity = getParentActivity();
                            a.d();
                            intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", new File(str3)));
                            intent.setFlags(1);
                        } catch (Exception unused) {
                            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(str3)));
                        }
                    } else {
                        intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(str3)));
                    }
                    try {
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131744982, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new i2b(getParentActivity(), this, n57.o1(this.c0.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !i21.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String D = sc4.D(this.c0.I0());
                                if (TextUtils.isEmpty(D)) {
                                    D = this.c0.W0();
                                }
                                String str4 = D;
                                String str5 = this.c0.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !op1.u(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    sc4 fileLoader4 = getFileLoader();
                                    a9c a9cVar4 = this.c0.k;
                                    fileLoader4.getClass();
                                    str5 = sc4.P(a9cVar4, false, true).toString();
                                }
                                MediaController.b0(str5, getParentActivity(), this.c0.W3() ? 3 : 2, str4, this.c0.I0() != null ? this.c0.I0().mime_type : "", null);
                                break;
                            } else {
                                getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                this.c0 = null;
                                this.d0 = null;
                                return;
                            }
                            break;
                        case 11:
                            rd7.w1(this.currentAccount).J4(n57Var.I0(), this.c0);
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.c0.k.media.user_id);
                                    bundle.putString("phone", this.c0.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new pt2(bundle));
                                    break;
                                case 16:
                                    pm.g(n57Var.k.media.phone_number);
                                    d41.b0(this).i(md6.M0(2131746827, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.c0.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        xc4.g(e, true);
                                        break;
                                    }
                                default:
                                    jlb jlbVar = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.d0 != null) {
                                                w8d b22 = getMessagesController().b2(Long.valueOf(pth.n(this.d0.peer)));
                                                TLRPC.ChannelParticipant channelParticipant = this.d0;
                                                if (channelParticipant.banned_rights == null) {
                                                    channelParticipant.banned_rights = new mlb();
                                                }
                                                mlb mlbVar = this.d0.banned_rights;
                                                mlbVar.send_plain = true;
                                                mlbVar.send_messages = true;
                                                mlbVar.send_media = true;
                                                mlbVar.send_stickers = true;
                                                mlbVar.send_gifs = true;
                                                mlbVar.send_games = true;
                                                mlbVar.send_inline = true;
                                                mlbVar.send_polls = true;
                                                mlbVar.send_photos = true;
                                                mlbVar.send_videos = true;
                                                mlbVar.send_roundvideos = true;
                                                mlbVar.send_audios = true;
                                                mlbVar.send_voices = true;
                                                mlbVar.send_docs = true;
                                                mlbVar.send_reactions = true;
                                                getMessagesController().f5(jlbVar.id, b22, null, this.d0.banned_rights, true, getFragmentForAlert(1), new k11(this, b22, (byte) 21));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            j3e j3eVar = new j3e();
                                            j3eVar.channel = getMessagesController().j1(jlbVar.id);
                                            j3eVar.msg_id = this.c0.Q1();
                                            getConnectionsManager().sendRequest(j3eVar, new wf1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().d0(jlbVar.id, getMessagesController().p1(this.c0.k.from_id), false, new ag1(this, b));
                                            if ((this.c0.k.from_id instanceof umc) && d41.a(this) && (b2 = getMessagesController().b2(Long.valueOf(this.c0.k.from_id.user_id))) != null) {
                                                d41.D(this, b2, jlbVar.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = n57Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !op1.u(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        sc4 fileLoader5 = getFileLoader();
                        a9c a9cVar5 = this.c0.k;
                        fileLoader5.getClass();
                        str6 = sc4.P(a9cVar5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || i21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.c0 = null;
                        this.d0 = null;
                        return;
                    }
                    MediaController.b0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long d1 = n57Var.d1();
                if (0 != d1) {
                    if (d1 > 0) {
                        w8d b23 = rd7.w1(this.currentAccount).b2(Long.valueOf(d1));
                        if (b23 != null) {
                            spannableStringBuilder.append((CharSequence) wu2.m(0, b23.first_name, b23.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (d1 < 0 && (O0 = rd7.w1(this.currentAccount).O0(Long.valueOf(-d1))) != null) {
                        spannableStringBuilder.append((CharSequence) O0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(n57Var.v)) {
                    spannableStringBuilder.append((CharSequence) n57Var.k.message);
                } else {
                    spannableStringBuilder.append(n57Var.v);
                }
                pm.g(spannableStringBuilder);
                d41.b0(this).i(md6.M0(2131748195, null)).j();
            }
            this.c0 = r8;
            this.d0 = r8;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.qj));
        hashSet.add(Integer.valueOf(eve.pj));
        hashSet.add(Integer.valueOf(eve.oj));
        hashSet.add(Integer.valueOf(eve.qf));
        hashSet.add(Integer.valueOf(eve.pf));
        hashSet.add(Integer.valueOf(eve.Ac));
        hashSet.add(Integer.valueOf(eve.bf));
        hashSet.add(Integer.valueOf(eve.Cc));
        hashSet.add(Integer.valueOf(eve.Bc));
        hashSet.add(Integer.valueOf(eve.df));
        hashSet.add(Integer.valueOf(eve.cf));
        hashSet.add(Integer.valueOf(eve.gd));
        hashSet.add(Integer.valueOf(eve.Ue));
        hashSet.add(Integer.valueOf(eve.fd));
        hashSet.add(Integer.valueOf(eve.Te));
        hashSet.add(Integer.valueOf(eve.Bb));
        hashSet.add(Integer.valueOf(eve.zc));
        hashSet.add(Integer.valueOf(eve.Ab));
        hashSet.add(Integer.valueOf(eve.yc));
        hashSet.add(Integer.valueOf(eve.Lb));
        hashSet.add(Integer.valueOf(eve.Fd));
        hashSet.add(Integer.valueOf(eve.ve));
        hashSet.add(Integer.valueOf(eve.wc));
        hashSet.add(Integer.valueOf(eve.ue));
        hashSet.add(Integer.valueOf(eve.vc));
        hashSet.add(Integer.valueOf(eve.te));
        hashSet.add(Integer.valueOf(eve.uc));
        hashSet.add(Integer.valueOf(eve.se));
        hashSet.add(Integer.valueOf(eve.tc));
        hashSet.add(Integer.valueOf(eve.re));
        hashSet.add(Integer.valueOf(eve.sc));
        hashSet.add(Integer.valueOf(eve.qe));
        hashSet.add(Integer.valueOf(eve.rc));
        hashSet.add(Integer.valueOf(eve.pe));
        hashSet.add(Integer.valueOf(eve.qc));
        hashSet.add(Integer.valueOf(eve.oe));
        hashSet.add(Integer.valueOf(eve.pc));
        hashSet.add(Integer.valueOf(eve.ne));
        hashSet.add(Integer.valueOf(eve.oc));
        hashSet.add(Integer.valueOf(eve.me));
        hashSet.add(Integer.valueOf(eve.nc));
        hashSet.add(Integer.valueOf(eve.le));
        hashSet.add(Integer.valueOf(eve.mc));
        hashSet.add(Integer.valueOf(eve.ke));
        hashSet.add(Integer.valueOf(eve.lc));
        hashSet.add(Integer.valueOf(eve.je));
        hashSet.add(Integer.valueOf(eve.kc));
        hashSet.add(Integer.valueOf(eve.ge));
        hashSet.add(Integer.valueOf(eve.ie));
        hashSet.add(Integer.valueOf(eve.he));
        hashSet.add(Integer.valueOf(eve.fe));
        hashSet.add(Integer.valueOf(eve.gc));
        hashSet.add(Integer.valueOf(eve.ee));
        hashSet.add(Integer.valueOf(eve.fc));
        hashSet.add(Integer.valueOf(eve.de));
        hashSet.add(Integer.valueOf(eve.ec));
        hashSet.add(Integer.valueOf(eve.ce));
        hashSet.add(Integer.valueOf(eve.Wb));
        hashSet.add(Integer.valueOf(eve.ae));
        hashSet.add(Integer.valueOf(eve.Yb));
        hashSet.add(Integer.valueOf(eve.Zd));
        hashSet.add(Integer.valueOf(eve.dc));
        hashSet.add(Integer.valueOf(eve.Yd));
        hashSet.add(Integer.valueOf(eve.Vd));
        hashSet.add(Integer.valueOf(eve.cc));
        hashSet.add(Integer.valueOf(eve.Ud));
        hashSet.add(Integer.valueOf(eve.bc));
        hashSet.add(Integer.valueOf(eve.Td));
        hashSet.add(Integer.valueOf(eve.Sd));
        hashSet.add(Integer.valueOf(eve.Sb));
        hashSet.add(Integer.valueOf(eve.Od));
        hashSet.add(Integer.valueOf(eve.Rb));
        hashSet.add(Integer.valueOf(eve.Nd));
        hashSet.add(Integer.valueOf(eve.Md));
        hashSet.add(Integer.valueOf(eve.Qb));
        hashSet.add(Integer.valueOf(eve.Ld));
        hashSet.add(Integer.valueOf(eve.Pb));
        hashSet.add(Integer.valueOf(eve.Kd));
        hashSet.add(Integer.valueOf(eve.Ob));
        hashSet.add(Integer.valueOf(eve.Jd));
        hashSet.add(Integer.valueOf(eve.Id));
        hashSet.add(Integer.valueOf(eve.Gd));
        hashSet.add(Integer.valueOf(eve.Cd));
        hashSet.add(Integer.valueOf(eve.Kb));
        hashSet.add(Integer.valueOf(eve.Bd));
        hashSet.add(Integer.valueOf(eve.Jb));
        hashSet.add(Integer.valueOf(eve.zd));
        hashSet.add(Integer.valueOf(eve.yd));
        hashSet.add(Integer.valueOf(eve.xd));
        hashSet.add(Integer.valueOf(eve.wd));
        hashSet.add(Integer.valueOf(eve.Ib));
        hashSet.add(Integer.valueOf(eve.vd));
        hashSet.add(Integer.valueOf(eve.ud));
        hashSet.add(Integer.valueOf(eve.td));
        hashSet.add(Integer.valueOf(eve.rd));
        hashSet.add(Integer.valueOf(eve.qd));
        hashSet.add(Integer.valueOf(eve.ka));
        hashSet.add(Integer.valueOf(eve.l7));
        hashSet.add(Integer.valueOf(eve.tb));
        hashSet.add(Integer.valueOf(eve.pd));
        hashSet.add(Integer.valueOf(eve.od));
        hashSet.add(Integer.valueOf(eve.Hb));
        hashSet.add(Integer.valueOf(eve.Gb));
        hashSet.add(Integer.valueOf(eve.nd));
        hashSet.add(Integer.valueOf(eve.md));
        hashSet.add(Integer.valueOf(eve.ld));
        hashSet.add(Integer.valueOf(eve.Fb));
        hashSet.add(Integer.valueOf(eve.Eb));
        hashSet.add(Integer.valueOf(eve.kd));
        hashSet.add(Integer.valueOf(eve.jd));
        hashSet.add(Integer.valueOf(eve.id));
        hashSet.add(Integer.valueOf(eve.Db));
        hashSet.add(Integer.valueOf(eve.Cb));
        hashSet.add(Integer.valueOf(eve.dd));
        hashSet.add(Integer.valueOf(eve.xb));
        hashSet.add(Integer.valueOf(eve.wb));
        hashSet.add(Integer.valueOf(eve.vb));
        hashSet.add(Integer.valueOf(eve.ub));
        hashSet.add(Integer.valueOf(eve.Sc));
        hashSet.add(Integer.valueOf(eve.Rc));
        hashSet.add(Integer.valueOf(eve.Qc));
        hashSet.add(Integer.valueOf(eve.Pc));
        hashSet.add(Integer.valueOf(eve.Xc));
        hashSet.add(Integer.valueOf(eve.Wc));
        hashSet.add(Integer.valueOf(eve.Vc));
        hashSet.add(Integer.valueOf(eve.Uc));
        hashSet.add(Integer.valueOf(eve.mb));
        hashSet.add(Integer.valueOf(eve.qb));
        hashSet.add(Integer.valueOf(eve.pb));
        hashSet.add(Integer.valueOf(eve.ob));
        hashSet.add(Integer.valueOf(eve.lb));
        hashSet.add(Integer.valueOf(eve.nb));
        hashSet.add(Integer.valueOf(eve.na));
        hashSet.add(Integer.valueOf(eve.Oc));
        hashSet.add(Integer.valueOf(eve.la));
        hashSet.add(Integer.valueOf(eve.i8));
        hashSet.add(Integer.valueOf(eve.h8));
        hashSet.add(Integer.valueOf(eve.g8));
        hashSet.add(Integer.valueOf(eve.f8));
        hashSet.add(Integer.valueOf(eve.e8));
        hashSet.add(Integer.valueOf(eve.d8));
        hashSet.add(Integer.valueOf(eve.c8));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.v8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    public final void b1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        ArrayList arrayList4 = arrayList;
        if (arrayList4.isEmpty() || getParentActivity() == null) {
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, getResourceProvider(), getParentActivity());
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(pm.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        fwe.h(eve.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), f2i.o(-1, 8));
            } else {
                c8 c8Var = new c8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                c8Var.setMinimumWidth(pm.M(200.0f));
                c8Var.k((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    c8Var.d(getThemedColor(eve.k7), getThemedColor(eve.j7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8Var.setOnClickListener(new eh((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        dg1 dg1Var = new dg1(this, this.b0.getContext(), (byte) 0);
        dg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, f2i.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        dg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        eg1 eg1Var = new eg1(this, dg1Var);
        this.K0 = eg1Var;
        eg1Var.e = true;
        eg1Var.c = (short) 220;
        eg1Var.setOutsideTouchable(true);
        this.K0.setClippingEnabled(true);
        this.K0.setAnimationStyle(R.style.PopupContextAnimation);
        this.K0.setFocusable(true);
        dg1Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
        this.K0.setInputMethodMode(2);
        this.K0.setSoftInputMode(48);
        this.K0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - dg1Var.getMeasuredWidth()) + rect.left) - pm.M(28.0f);
        if (left < pm.M(6.0f)) {
            left = pm.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - pm.M(6.0f)) - dg1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - pm.M(6.0f)) - dg1Var.getMeasuredWidth();
        }
        if (pm.S1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.b0.getHeight();
        int M = pm.M(48.0f) + dg1Var.getMeasuredHeight();
        int J = this.b0.J();
        if (J > pm.M(20.0f)) {
            height += J;
        }
        if (M < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((M - rect.top) - rect.bottom > pm.M(240.0f)) {
                i += pm.M(240.0f) - M;
            }
            if (i < this.w.getY() + pm.M(24.0f)) {
                i = (int) (this.w.getY() + pm.M(24.0f));
            } else {
                int i3 = height - M;
                if (i > i3 - pm.M(8.0f)) {
                    i = i3 - pm.M(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : pm.m;
        }
        dg1Var.setMaxHeight(height - i);
        this.K0.showAtLocation(this.w, 51, left, i);
        this.K0.b();
    }

    public final void c1(bvb bvbVar, TLObject tLObject) {
        nlb P0;
        if (bvbVar == null) {
            mhd mhdVar = (mhd) tLObject;
            getMessagesController().o4(mhdVar.users, false);
            getMessagesController().h4(mhdVar.chats, false);
            this.y0 = mhdVar.participants;
            jlb jlbVar = this.f;
            if (jlbVar != null && (P0 = getMessagesController().P0(jlbVar.id)) != null && P0.antispam) {
                fg1 fg1Var = new fg1();
                fg1Var.user_id = getMessagesController().R3;
                fg1Var.peer = getMessagesController().C1(fg1Var.user_id);
                long j = getMessagesController().R3;
                if (getMessagesController().b2(Long.valueOf(j)) == null) {
                    wne wneVar = new wne();
                    h6c h6cVar = new h6c();
                    h6cVar.user_id = j;
                    wneVar.id.add(h6cVar);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(wneVar, new wf1(this, (byte) 1));
                }
                this.y0.add(0, fg1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof mb) {
                ((mb) dialog).V0(this.y0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new nb2(context, this.currentAccount));
            }
        }
        this.Y = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        eve.H(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!pm.S1());
        this.actionBar.setBackButtonDrawable(new ye0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        x72 x72Var = new x72(context, null, false, null);
        this.M = x72Var;
        ks1 ks1Var = x72Var.h;
        if (ks1Var != null) {
            ks1Var.setTextSizePx(pm.M(17.5f));
        }
        ks1 ks1Var2 = x72Var.r;
        if (ks1Var2 != null) {
            ks1Var2.setTextSizePx(pm.M(13.5f));
        }
        x72Var.p0 = true;
        this.M.setOccupyStatusBar(!pm.S1());
        this.actionBar.addView(this.M, 0, f2i.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.O();
        a.L = new m30(this, b2);
        this.R = a;
        a.setSearchFieldHint(md6.M0(2131745365, null));
        this.R.setSearchPaddingStart(7);
        this.M.setEnabled(false);
        x72 x72Var2 = this.M;
        jlb jlbVar = this.f;
        x72Var2.setTitle(jlbVar.title);
        this.M.setSubtitle(md6.M0(2131750997, null));
        this.M.setChatAvatar(jlbVar);
        hg1 hg1Var = new hg1(this, context);
        this.fragmentView = hg1Var;
        this.b0 = hg1Var;
        hg1Var.setOccupyStatusBar(!pm.S1());
        this.b0.O(eve.q0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        hn0 p = n3h.p(this.resourceProvider);
        bn0 bn0Var = this.c;
        aVar.U(bn0Var, p, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setVisibility(4);
        this.b0.addView(this.L, f2i.e(-1, -2, 17));
        this.L.setOnTouchListener(new s8((byte) 22));
        LinearLayout linearLayout = new LinearLayout(context);
        this.N = linearLayout;
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.O = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.O.setImageResource(R.drawable.large_log_actions);
        this.O.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.O.setVisibility(8);
        this.N.addView(this.O, f2i.t(54, 54, 17, 16, 20, 16, -4));
        this.P = new ac(context, (byte) 18);
        this.N.setBackground(eve.f0(pm.M(12.0f), this.P, this.b0, null));
        this.P.setTextSize(1, 14.0f);
        this.P.setGravity(17);
        ac acVar = this.P;
        int i2 = eve.Tc;
        fwe.X(acVar, i2, null);
        this.P.setPadding(pm.M(8.0f), pm.M(5.0f), pm.M(8.0f), pm.M(5.0f));
        this.N.addView(this.P, f2i.t(-2, -2, 17, 0, 0, 0, 0));
        this.L.addView(this.N, f2i.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        pv pvVar = new pv((byte) 5, context, (Object) this);
        this.w = pvVar;
        pvVar.setOnItemClickListener(new yhg(this, (byte) 15));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        pv pvVar2 = this.w;
        ng1 ng1Var = new ng1(this, context);
        this.I = ng1Var;
        pvVar2.setAdapter(ng1Var);
        this.w.setClipToPadding(false);
        pv pvVar3 = this.w;
        int i3 = pm.m;
        int i4 = this.e;
        pvVar3.setPadding(0, pm.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, pm.M(60.0f) + i4 + pm.n);
        pv pvVar4 = this.w;
        ig1 ig1Var = new ig1(this, this.w, this.resourceProvider);
        this.H0 = ig1Var;
        pvVar4.setItemAnimator(ig1Var);
        this.H0.Q = true;
        this.w.setLayoutAnimation(null);
        nt ntVar = new nt(this);
        this.y = ntVar;
        ntVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        ox6 ox6Var = new ox6(this.w, this.y);
        this.H = ox6Var;
        ox6Var.i = new xf1(this);
        ox6Var.d = this.P0;
        this.b0.addView(this.w, f2i.c(-1.0f, -1));
        this.w.setOnScrollListener(new x(this));
        this.glassEngine.b(this.w);
        int i5 = this.l0;
        if (i5 != -1) {
            this.y.g1(i5, this.m0);
            this.l0 = -1;
        }
        xy1 xy1Var = new xy1(context);
        this.a0 = xy1Var;
        xy1Var.setup(this.b);
        this.a0.setFadeZoneTop(pm.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pm.m);
        this.a0.setFadeHeightTop(pm.M(60.0f));
        this.a0.setFadeZoneBottom(pm.M(7.0f) + pm.M(44.0f) + pm.M(9.0f) + pm.n);
        this.a0.setFadeHeightBottom(pm.M(60.0f));
        this.b0.addView(this.a0, f2i.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.b0.addView(this.n, f2i.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(eve.f0(pm.M(18.0f), this.r, this.b0, null));
        this.n.addView(this.r, f2i.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(pm.M(28.0f));
        this.s.setProgressColor(eve.v0(null, i2, false));
        this.n.addView(this.s, f2i.e(32, 32, 17));
        pl1 pl1Var = new pl1(context);
        this.Q = pl1Var;
        pl1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.Q.setImportantForAccessibility(2);
        this.b0.addView(this.Q, f2i.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.b0.addView(this.actionBar);
        ave aveVar = this.resourceProvider;
        ru1 ru1Var = new ru1(context, aveVar, n3h.b(aveVar), bn0Var);
        this.K = ru1Var;
        ru1Var.setTotalVisibilityFactor(1.0f);
        this.K.setTranslationY(-pm.n);
        this.K.c(4, true, false);
        ru1 ru1Var2 = this.K;
        zm0 c = ru1Var2.n.c(ru1Var2, null, false);
        c.q(ru1Var2.r);
        qm8.s(c, pm.M(22.0f), 6.0f);
        ru1Var2.w = c;
        this.b0.addView(this.K, f2i.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.J = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: cg1
            public final /* synthetic */ pg1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                pg1 pg1Var = this.b;
                switch (b4) {
                    case 0:
                        if (pg1Var.getParentActivity() != null) {
                            mb mbVar = new mb(pg1Var, pg1Var.z0, pg1Var.B0, pg1Var.f.megagroup);
                            mbVar.V0(pg1Var.y0);
                            mbVar.a2 = new xf1(pg1Var);
                            pg1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pg1Var.getParentActivity());
                        boolean z = pg1Var.f.megagroup;
                        bf bfVar = alertDialog$Builder.a;
                        if (z) {
                            bfVar.X = pm.X2(md6.M0(2131750900, null));
                        } else {
                            bfVar.X = pm.X2(md6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                        bfVar.V = md6.M0(2131750898, null);
                        pg1Var.showDialog(bfVar);
                        break;
                    default:
                        if (pg1Var.getParentActivity() != null) {
                            pm.x1(pg1Var.R.getSearchField());
                            pg1Var.showDialog((ny0) sk.o(pg1Var.getParentActivity(), new vf1(pg1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        this.J.setTextSize(1, 15.0f);
        this.J.setTypeface(pm.o());
        fwe.X(this.J, eve.mf, null);
        this.J.setText(md6.M0(2131745512, null));
        this.J.setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
        this.K.getContainer().addView(this.J, f2i.e(-2, -2, 17));
        this.K.f.add(this.J);
        this.K.d(false);
        this.K.b[4] = new View.OnClickListener(this) { // from class: cg1
            public final /* synthetic */ pg1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                pg1 pg1Var = this.b;
                switch (b4) {
                    case 0:
                        if (pg1Var.getParentActivity() != null) {
                            mb mbVar = new mb(pg1Var, pg1Var.z0, pg1Var.B0, pg1Var.f.megagroup);
                            mbVar.V0(pg1Var.y0);
                            mbVar.a2 = new xf1(pg1Var);
                            pg1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pg1Var.getParentActivity());
                        boolean z = pg1Var.f.megagroup;
                        bf bfVar = alertDialog$Builder.a;
                        if (z) {
                            bfVar.X = pm.X2(md6.M0(2131750900, null));
                        } else {
                            bfVar.X = pm.X2(md6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                        bfVar.V = md6.M0(2131750898, null);
                        pg1Var.showDialog(bfVar);
                        break;
                    default:
                        if (pg1Var.getParentActivity() != null) {
                            pm.x1(pg1Var.R.getSearchField());
                            pg1Var.showDialog((ny0) sk.o(pg1Var.getParentActivity(), new vf1(pg1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        };
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e0 = frameLayout3;
        frameLayout3.setWillNotDraw(false);
        this.e0.setVisibility(4);
        this.e0.setFocusable(true);
        this.e0.setFocusableInTouchMode(true);
        this.e0.setClickable(true);
        this.e0.setPadding(0, pm.M(3.0f), 0, 0);
        this.b0.addView(this.e0, f2i.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.f0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.f0.setImageResource(R.drawable.msg_calendar);
        fwe.s(this.f0, eve.jf, null, PorterDuff.Mode.MULTIPLY);
        this.e0.addView(this.f0, f2i.e(48, 48, 53));
        this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: cg1
            public final /* synthetic */ pg1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                pg1 pg1Var = this.b;
                switch (b4) {
                    case 0:
                        if (pg1Var.getParentActivity() != null) {
                            mb mbVar = new mb(pg1Var, pg1Var.z0, pg1Var.B0, pg1Var.f.megagroup);
                            mbVar.V0(pg1Var.y0);
                            mbVar.a2 = new xf1(pg1Var);
                            pg1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pg1Var.getParentActivity());
                        boolean z = pg1Var.f.megagroup;
                        bf bfVar = alertDialog$Builder.a;
                        if (z) {
                            bfVar.X = pm.X2(md6.M0(2131750900, null));
                        } else {
                            bfVar.X = pm.X2(md6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                        bfVar.V = md6.M0(2131750898, null);
                        pg1Var.showDialog(bfVar);
                        break;
                    default:
                        if (pg1Var.getParentActivity() != null) {
                            pm.x1(pg1Var.R.getSearchField());
                            pg1Var.showDialog((ny0) sk.o(pg1Var.getParentActivity(), new vf1(pg1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        nka nkaVar = new nka(context);
        this.g0 = nkaVar;
        fwe.W(nkaVar, eve.kf, null);
        this.g0.setTextSize(15);
        this.g0.setTypeface(pm.o());
        this.e0.addView(this.g0, f2i.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.I.D(true);
        if (this.w0 && this.s0.isEmpty()) {
            pm.Y3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            pm.Y3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.L);
        }
        pv pvVar5 = this.w;
        pvVar5.a2 = true;
        pvVar5.b2 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(pm.M(51.0f));
        this.b0.addView(this.x, f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        o1();
        return this.fragmentView;
    }

    public final void d1(ihd ihdVar) {
        a9c a9cVar;
        agc agcVar;
        n57 n57Var;
        byte b = 0;
        this.H0.N = false;
        i1(false);
        rd7.w1(this.currentAccount).o4(ihdVar.users, false);
        rd7.w1(this.currentAccount).h4(ihdVar.chats, false);
        ArrayList arrayList = this.s0;
        boolean z = false;
        for (int i = 0; i < ihdVar.events.size(); i++) {
            rib ribVar = ihdVar.events.get(i);
            long j = ribVar.id;
            xj6 xj6Var = this.p0;
            if (xj6Var.h(j) < 0) {
                sib sibVar = ribVar.action;
                if (sibVar instanceof ckb) {
                    ckb ckbVar = (ckb) sibVar;
                    if ((ckbVar.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(ckbVar.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, ribVar.id);
                n57 n57Var2 = new n57(this.currentAccount, ribVar, arrayList, this.r0, this.f, this.X, false);
                if (n57Var2.U != s92.y) {
                    xj6Var.k(ribVar.id, n57Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            n57 n57Var3 = (n57) arrayList.get(size);
            if (n57Var3 != null && n57Var3.U != s92.a && n57Var3.Q1() >= 0) {
                this.q0.k(n57Var3.Q1(), n57Var3);
            }
            if (n57Var3 != null && (a9cVar = n57Var3.k) != null && (agcVar = a9cVar.reply_to) != null) {
                if (agcVar.reply_to_peer_id == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            n57Var = null;
                            break;
                        }
                        if (size != i2) {
                            n57Var = (n57) arrayList.get(i2);
                            if (n57Var.U != s92.b && n57Var.Q1() == agcVar.reply_to_msg_id) {
                                break;
                            }
                        }
                        i2++;
                    }
                    if (n57Var != null) {
                        n57Var3.C = n57Var;
                    }
                }
                arrayList2.add(n57Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            ut6.e0(this.currentAccount).a1(arrayList2, -this.f.id, 0, 0L, new ag1(this, b), getClassGuid(), null);
        }
        W0();
        this.w0 = false;
        if (!z) {
            this.v0 = true;
        }
        pm.Y3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.L);
        ng1 ng1Var = this.I;
        if (ng1Var != null) {
            ng1Var.f();
        }
        t7 t7Var = this.R;
        if (t7Var != null) {
            if (this.t0.isEmpty() && TextUtils.isEmpty(this.A0)) {
                b = 8;
            }
            t7Var.setVisibility(b);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nb2 nb2Var;
        n57 messageObject;
        nb2 nb2Var2;
        n57 messageObject2;
        nb2 nb2Var3;
        n57 messageObject3;
        boolean z;
        if (i == jq7.r4) {
            pv pvVar = this.w;
            if (pvVar != null) {
                pvVar.n1();
                return;
            }
            return;
        }
        if (i != jq7.j2) {
            if (i == jq7.h2 || i == jq7.i2) {
                pv pvVar2 = this.w;
                if (pvVar2 != null) {
                    int childCount = pvVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof nb2) && (messageObject = (nb2Var = (nb2) childAt).getMessageObject()) != null) {
                            if (n57.f5(messageObject.k) || messageObject.W3()) {
                                nb2Var.m4(false, true, false);
                            } else if (messageObject.u4() && !MediaController.x().H(messageObject)) {
                                nb2Var.o0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != jq7.g2) {
                if (i != jq7.I4 || this.fragmentView == null) {
                    return;
                }
                this.b0.O(eve.q0());
                this.r.invalidate();
                ac acVar = this.P;
                if (acVar != null) {
                    acVar.invalidate();
                }
                this.w.n1();
                return;
            }
            Integer num = (Integer) objArr[0];
            pv pvVar3 = this.w;
            if (pvVar3 != null) {
                int childCount2 = pvVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof nb2) && (messageObject2 = (nb2Var2 = (nb2) childAt2).getMessageObject()) != null && messageObject2.j1() == num.intValue()) {
                        n57 n57Var = MediaController.x().y0;
                        if (n57Var != null) {
                            messageObject2.b0 = n57Var.b0;
                            messageObject2.i0 = n57Var.i0;
                            messageObject2.j0 = n57Var.j0;
                            nb2Var2.s4();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((n57) objArr[0]).u4()) {
            MediaController.x().o0(V0(true), this.i0, this.h0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof nb2) {
                    nb2 nb2Var4 = (nb2) childAt3;
                    n57 messageObject4 = nb2Var4.getMessageObject();
                    if (this.h0 != null && messageObject4.u4() && MediaController.x().H(messageObject4)) {
                        ImageReceiver photoImage = nb2Var4.getPhotoImage();
                        this.h0.setTranslationX(photoImage.O0);
                        this.h0.setTranslationY(nb2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.P0);
                        this.fragmentView.invalidate();
                        this.h0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.h0 != null) {
                n57 n57Var2 = MediaController.x().y0;
                if (z) {
                    MediaController.x().i0(true);
                } else {
                    this.h0.setTranslationY((-pm.u) - 100);
                    this.fragmentView.invalidate();
                    if (n57Var2 != null && n57Var2.u4() && (this.Z || MediaController.x().L0 != null)) {
                        MediaController.x().i0(false);
                    }
                }
            }
        }
        pv pvVar4 = this.w;
        if (pvVar4 != null) {
            int childCount4 = pvVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof nb2) && (messageObject3 = (nb2Var3 = (nb2) childAt4).getMessageObject()) != null) {
                    if (n57.f5(messageObject3.k) || messageObject3.W3()) {
                        nb2Var3.m4(false, true, false);
                    } else if (messageObject3.u4()) {
                        nb2Var3.o0(null, false);
                        if (!MediaController.x().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.V5();
                            nb2Var3.invalidate();
                        }
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e1(ihd ihdVar) {
        rib ribVar;
        this.x0 = false;
        this.H0.N = false;
        i1(false);
        rd7.w1(this.currentAccount).o4(ihdVar.users, false);
        rd7.w1(this.currentAccount).h4(ihdVar.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < ihdVar.events.size(); i++) {
            rib ribVar2 = ihdVar.events.get(i);
            long j = ribVar2.id;
            xj6 xj6Var = this.p0;
            if (xj6Var.h(j) < 0) {
                sib sibVar = ribVar2.action;
                if (sibVar instanceof ckb) {
                    ckb ckbVar = (ckb) sibVar;
                    if ((ckbVar.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(ckbVar.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, ribVar2.id);
                n57 n57Var = new n57(this.currentAccount, ribVar2, arrayList, hashMap, this.f, this.X, false);
                if (n57Var.U != s92.y && (((ribVar = n57Var.L1) == null || !(ribVar.action instanceof mjb)) && !xj6Var.d(ribVar2.id))) {
                    this.s0.add(0, n57Var);
                    xj6Var.k(ribVar2.id, n57Var);
                    z = true;
                }
            }
        }
        if (this.I == null || !z) {
            return;
        }
        W0();
        this.I.f();
    }

    public final void f1(boolean z) {
        ng1 ng1Var;
        if (this.w0) {
            return;
        }
        ArrayList arrayList = this.s0;
        if (z) {
            this.S = Long.MAX_VALUE;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                pm.Y3(frameLayout, true, 0.3f, true, true);
                this.L.setVisibility(4);
                this.w.setEmptyView(null);
            }
            this.p0.b();
            arrayList.clear();
            this.r0.clear();
            W0();
        }
        this.w0 = true;
        t2e t2eVar = new t2e();
        t2eVar.channel = rd7.k1(this.f);
        t2eVar.q = this.A0;
        t2eVar.limit = 50;
        if (z || arrayList.isEmpty()) {
            t2eVar.max_id = 0L;
        } else {
            t2eVar.max_id = this.S;
        }
        t2eVar.min_id = 0L;
        vkb vkbVar = this.z0;
        if (vkbVar != null) {
            t2eVar.events_filter = vkbVar;
        }
        if (this.B0 != null) {
            t2eVar.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                t2eVar.admins.add(rd7.w1(this.currentAccount).u1((w8d) this.B0.n(i)));
            }
        }
        o1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(t2eVar, new wf1(this, (byte) 3));
        if (!z || (ng1Var = this.I) == null) {
            return;
        }
        ng1Var.f();
    }

    public final void g1() {
        if (this.w == null || this.s0.isEmpty()) {
            return;
        }
        this.y.g1(this.t0.size() - 1, (-100000) - this.w.getPaddingTop());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.ye));
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A8));
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.y8));
        arrayList.add(new hwe(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.z8));
        arrayList.add(new hwe(this.M.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.u8));
        arrayList.add(new hwe(this.w, 0, new Class[]{nb2.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Mb));
        arrayList.add(new hwe(this.w, 0, new Class[]{nb2.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Hd));
        arrayList.add(new hwe(this.w, 0, new Class[]{nb2.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Nb));
        arrayList.add(new hwe(this.w, 0, new Class[]{nb2.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Pd));
        arrayList.add(new hwe(this.w, 0, new Class[]{nb2.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Tb));
        arrayList.add(new hwe(this.w, 0, new Class[]{nb2.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Qd));
        arrayList.add(new hwe(this.w, 0, new Class[]{nb2.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Ub));
        arrayList.add(new hwe(this.w, 0, new Class[]{nb2.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.hc));
        arrayList.add(new hwe(this.w, 0, new Class[]{nb2.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.jc));
        arrayList.add(new hwe(this.w, 0, new Class[]{nb2.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.ic));
        arrayList.add(new hwe(this.w, 0, new Class[]{nb2.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.af));
        arrayList.add(new hwe(this.w, 131072, new Class[]{ne2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (gwe) null, eve.rf));
        View view = this.r;
        int i = eve.Wc;
        arrayList.add(new hwe(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.P, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        t2e t2eVar = new t2e();
        t2eVar.channel = rd7.k1(this.f);
        t2eVar.q = this.A0;
        t2eVar.limit = 10;
        t2eVar.max_id = 0L;
        t2eVar.min_id = 0L;
        vkb vkbVar = this.z0;
        if (vkbVar != null) {
            t2eVar.events_filter = vkbVar;
        }
        byte b = 0;
        if (this.B0 != null) {
            t2eVar.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                t2eVar.admins.add(rd7.w1(this.currentAccount).u1((w8d) this.B0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(t2eVar, new wf1(this, b));
    }

    public final void i1(boolean z) {
        pv pvVar = this.w;
        if (pvVar == null || this.y == null || pvVar.getChildCount() <= 0) {
            return;
        }
        int i = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : TLObject.FLAG_31;
        View view = null;
        int i2 = -1;
        for (int i3 = 0; i3 < this.w.getChildCount(); i3++) {
            View childAt = this.w.getChildAt(i3);
            this.w.getClass();
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                int top = childAt.getTop();
                if (z) {
                    if (top >= i) {
                    }
                    i = childAt.getTop();
                    view = childAt;
                    i2 = U;
                } else {
                    if (top <= i) {
                    }
                    i = childAt.getTop();
                    view = childAt;
                    i2 = U;
                }
            }
        }
        if (view != null) {
            this.Q0 = view instanceof nb2 ? ((nb2) view).getMessageObject().T : view instanceof pl1 ? ((pl1) view).getMessageObject().T : 0L;
            this.R0 = i2;
            this.S0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j1(n57 n57Var) {
        nb2 nb2Var = this.N0;
        if (nb2Var != null) {
            nb2Var.we = 0;
            nb2Var.xe = null;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0121 A[LOOP:1: B:31:0x0098->B:42:0x0121, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k1(n57 n57Var) {
        int i;
        int i2;
        int indexOf;
        int q0;
        n57 messageObject;
        ArrayList arrayList = this.t0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                ng1 ng1Var = this.I;
                int i3 = ng1Var.f;
                if (K0 >= i3 && K0 < ng1Var.h) {
                    n57 n57Var2 = (n57) arrayList.get(K0 - i3);
                    if (n57Var2.U != s92.b && n57Var2.Q1() != 0 && !n57Var2.E4()) {
                        i2 = K0 - this.I.f;
                        i = (n57Var2.Q1() < n57Var.Q1() ? 1 : 0) ^ 1;
                        this.H.b = i;
                        indexOf = arrayList.indexOf(n57Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.H.b = i;
                            }
                            ag1 ag1Var = this.M0;
                            if (ag1Var != null) {
                                pm.r(ag1Var);
                                this.M0 = null;
                            }
                            this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.L0 = n57Var.Q1();
                            int indexOf2 = arrayList.indexOf(n57Var) + this.I.f;
                            q1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof nb2) {
                                    n57 messageObject2 = ((nb2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.Q1() == n57Var.Q1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        j1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-pm.M(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
                                        int computeVerticalScrollRange = (this.w.computeVerticalScrollRange() - this.w.computeVerticalScrollOffset()) - this.w.computeVerticalScrollExtent();
                                        if (computeVerticalScrollRange < 0) {
                                            computeVerticalScrollRange = 0;
                                        }
                                        if (top > computeVerticalScrollRange) {
                                            top = computeVerticalScrollRange;
                                        }
                                        if (top != 0) {
                                            this.w.C0(0, top, null);
                                            this.w.setOverScrollMode(2);
                                        }
                                    }
                                } else {
                                    if ((childAt instanceof pl1) && (messageObject = ((pl1) childAt).getMessageObject()) != null && messageObject.Q1() == n57Var.Q1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        z = true;
                                    }
                                    if (z) {
                                    }
                                }
                            }
                            if (z) {
                                return;
                            }
                            if (getParentActivity() == null) {
                                q0 = 0;
                            } else {
                                nb2 nb2Var = this.N0;
                                if (nb2Var == null) {
                                    nb2Var = new nb2(getParentActivity(), this.currentAccount);
                                    this.N0 = nb2Var;
                                }
                                jlb jlbVar = this.f;
                                nb2Var.l6 = jlbVar != null;
                                nb2Var.q6 = lc2.T(jlbVar) && jlbVar.megagroup;
                                q0 = this.N0.q0(n57Var, null, false);
                            }
                            int max = Math.max(-pm.M(2.0f), (this.w.getMeasuredHeight() - q0) / 2);
                            j1(n57Var);
                            og1 og1Var = this.P0;
                            og1Var.a = n57Var;
                            og1Var.e = max;
                            ox6 ox6Var = this.H;
                            ox6Var.b = i;
                            og1Var.b = indexOf2;
                            og1Var.d = max;
                            og1Var.c = false;
                            ox6Var.g(indexOf2, max, false, false);
                            return;
                        }
                        return;
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        this.H.b = i;
        indexOf = arrayList.indexOf(n57Var);
        if (indexOf == -1) {
        }
    }

    public final void m1(xmd xmdVar, HashMap hashMap) {
        rd7 messagesController = getMessagesController();
        jlb jlbVar = this.f;
        nlb P0 = messagesController.P0(jlbVar.id);
        ou5 ou5Var = new ou5(this.b0.getContext(), xmdVar.invite, P0, hashMap, this, P0.id, false, lc2.T(jlbVar));
        ou5Var.c2 = new pk6(this, (byte) 14);
        ou5Var.show();
    }

    public final void o1() {
        if (this.P == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.A0)) {
            this.O.setVisibility(8);
            this.P.setPadding(pm.M(8.0f), pm.M(3.0f), pm.M(8.0f), pm.M(3.0f));
            this.P.setText(pm.X2(md6.M0(2131747737, null)));
            return;
        }
        if (this.B0 != null || this.z0 != null) {
            this.O.setVisibility(8);
            this.P.setPadding(pm.M(8.0f), pm.M(3.0f), pm.M(8.0f), pm.M(3.0f));
            this.P.setText(pm.X2(md6.M0(2131747736, null)));
            return;
        }
        this.O.setVisibility(0);
        this.P.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        boolean z = this.f.megagroup;
        ac acVar = this.P;
        if (z) {
            SpannableStringBuilder X2 = pm.X2(md6.M0(2131750935, null));
            n1(X2);
            acVar.setText(X2);
        } else {
            SpannableStringBuilder X22 = pm.X2(md6.M0(2131750934, null));
            n1(X22);
            acVar.setText(X22);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(true, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        jq7.e().b(this, jq7.r4);
        jq7.f(this.currentAccount).b(this, jq7.j2);
        jq7.f(this.currentAccount).b(this, jq7.i2);
        jq7.f(this.currentAccount).b(this, jq7.h2);
        jq7.f(this.currentAccount).b(this, jq7.g2);
        jq7.e().b(this, jq7.I4);
        f1(true);
        b3e b3eVar = new b3e();
        b3eVar.channel = rd7.k1(this.f);
        b3eVar.filter = new elb((byte) 0);
        b3eVar.offset = 0;
        b3eVar.limit = jq7.d3;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(b3eVar, new wf1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new j00((byte) 3));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.e().n(this, jq7.r4);
        jq7.f(this.currentAccount).n(this, jq7.j2);
        jq7.f(this.currentAccount).n(this, jq7.i2);
        jq7.f(this.currentAccount).n(this, jq7.h2);
        jq7.f(this.currentAccount).n(this, jq7.g2);
        jq7.e().n(this, jq7.I4);
        this.C0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hg1 hg1Var = this.b0;
        if (hg1Var != null) {
            u4g u4gVar = hg1Var.w;
            if (u4gVar != null) {
                u4gVar.b(false);
            }
            hg1Var.J = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(true, 0);
        }
        this.n0 = true;
        this.o0 = true;
        mi4 mi4Var = mi4.h;
        if (mi4Var == null || !mi4Var.b) {
            return;
        }
        mi4 G = mi4.G();
        if (G.b) {
            od0 od0Var = (od0) G.e;
            int i = xd0.J;
            od0Var.b(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRemoveFromParent() {
        MediaController.x().o0(this.j0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        hg1 hg1Var = this.b0;
        if (hg1Var != null) {
            u4g u4gVar = hg1Var.w;
            if (u4gVar != null) {
                u4gVar.b(true);
            }
            hg1Var.J = false;
        }
        this.n0 = false;
        T0(false);
        if (this.o0) {
            this.o0 = false;
            ng1 ng1Var = this.I;
            if (ng1Var != null) {
                ng1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(eve.v0(null, eve.Tc, false));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.C0.e();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        if (z) {
            this.C0.d();
        }
    }

    public final void p1() {
        pv pvVar = this.w;
        if (pvVar == null) {
            return;
        }
        int childCount = pvVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        boolean z = false;
        int i2 = Integer.MAX_VALUE;
        boolean z2 = false;
        View view = null;
        View view2 = null;
        View view3 = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = this.w.getChildAt(i3);
            if (childAt instanceof ub2) {
                ub2 ub2Var = (ub2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY();
                int backgroundSizeY = this.b0.getBackgroundSizeY();
                ub2Var.f = y;
                ub2Var.h = backgroundSizeY;
            } else if (childAt instanceof nb2) {
                nb2 nb2Var = (nb2) childAt;
                int top = nb2Var.getTop();
                nb2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = nb2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                nb2Var.X3(i4, measuredHeight2 - i4, (this.b0.getHeightWithKeyboard() - pm.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getMeasuredWidth(), this.b0.getBackgroundSizeY(), 0, 0, 0);
                n57 messageObject = nb2Var.getMessageObject();
                if (this.h0 != null && messageObject.u4() && MediaController.x().H(messageObject)) {
                    ImageReceiver photoImage = nb2Var.getPhotoImage();
                    this.h0.setTranslationX(photoImage.O0);
                    this.h0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.P0);
                    this.fragmentView.invalidate();
                    this.h0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof pl1) {
                pl1 pl1Var = (pl1) childAt;
                pl1Var.e0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getBackgroundSizeY());
                if (pl1Var.R()) {
                    pl1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof nb2) || (childAt instanceof pl1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                ig1 ig1Var = this.H0;
                if ((ig1Var == null || (!ig1Var.a0(childAt) && !this.H0.Z(childAt))) && (childAt instanceof pl1) && ((pl1) childAt).getMessageObject().l0) {
                    if (childAt.getAlpha() != 1.0f) {
                        childAt.setAlpha(1.0f);
                    }
                    if (bottom < i2) {
                        i2 = bottom;
                        view2 = childAt;
                    }
                }
            }
        }
        ke keVar = this.h0;
        if (keVar != null) {
            if (z2) {
                MediaController.x().i0(true);
            } else {
                keVar.setTranslationY((-pm.u) - 100);
                this.fragmentView.invalidate();
                n57 n57Var = MediaController.x().y0;
                if (n57Var != null && n57Var.u4() && this.Z) {
                    MediaController.x().i0(false);
                }
            }
        }
        if (view != null) {
            this.Q.Z((view instanceof nb2 ? ((nb2) view).getMessageObject() : ((pl1) view).getMessageObject()).k.date, false, true);
        }
        this.T = false;
        if (!(view3 instanceof nb2) && !(view3 instanceof pl1)) {
            z = true;
        }
        this.U = z;
        if (view2 == null) {
            Y0(true);
            this.Q.setTranslationY(0.0f);
            return;
        }
        if (view2.getTop() > this.w.getPaddingTop() || this.U) {
            if (view2.getAlpha() != 1.0f) {
                view2.setAlpha(1.0f);
            }
            Y0(!this.U);
        } else {
            if (view2.getAlpha() != 0.0f) {
                view2.setAlpha(0.0f);
            }
            AnimatorSet animatorSet = this.V;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.V = null;
            }
            if (this.Q.getTag() == null) {
                this.Q.setTag(1);
            }
            if (this.Q.getAlpha() != 1.0f) {
                this.Q.setAlpha(1.0f);
            }
            this.T = true;
        }
        int bottom2 = view2.getBottom() - this.w.getPaddingTop();
        if (bottom2 <= this.Q.getMeasuredHeight() || bottom2 >= (this.Q.getMeasuredHeight() << 1)) {
            this.Q.setTranslationY(0.0f);
        } else {
            this.Q.setTranslationY(((-r0.getMeasuredHeight()) << 1) + bottom2);
        }
    }

    public final void q1() {
        pv pvVar = this.w;
        if (pvVar != null) {
            int childCount = pvVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof nb2) {
                    nb2 nb2Var = (nb2) childAt;
                    n57 messageObject = nb2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.D()) {
                            nb2Var.setDrawSelectionBackground(false);
                            nb2Var.B3(false, true);
                            nb2Var.D3(false, false, true);
                        }
                        nb2Var.setHighlighted(this.L0 != Integer.MAX_VALUE && messageObject.Q1() == this.L0);
                        if (this.L0 != Integer.MAX_VALUE) {
                            ag1 ag1Var = this.M0;
                            if (ag1Var != null) {
                                pm.r(ag1Var);
                            }
                            ag1 ag1Var2 = new ag1(this, r5 ? (byte) 1 : (byte) 0);
                            this.M0 = ag1Var2;
                            pm.i3(ag1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.A0)) {
                            nb2Var.K3(null);
                        } else {
                            nb2Var.K3(this.A0);
                        }
                        nb2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof pl1) {
                    pl1 pl1Var = (pl1) childAt;
                    pl1Var.setMessageObject(pl1Var.getMessageObject());
                    pl1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                }
            }
        }
    }
}
